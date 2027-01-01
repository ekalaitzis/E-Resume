package dev.manos.E_Resume.views;

import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.orderedlayout.Scroller;
import com.vaadin.flow.component.tabs.TabSheet;
import dev.manos.E_Resume.views.upload.UploadView;
import org.junit.jupiter.api.Test;

import java.lang.ref.Reference;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MainLayoutTest {

    @Test
    void keepsNavigationOutsideTheScrollableView() {
        UI previous = UI.getCurrent();
        UI ui = new UI();
        try {
            UI.setCurrent(ui);
            MainLayout layout = new MainLayout();
            UploadView upload = new UploadView("http://localhost");

            layout.showRouterLayoutContent(upload);

            Scroller scroller = assertInstanceOf(Scroller.class, upload.getParent().orElseThrow());
            assertSame(upload, scroller.getContent());
            assertTrue(scroller.getParent().orElseThrow().getChildren().anyMatch(TabSheet.class::isInstance));
        } finally {
            // Vaadin holds the current UI weakly while the sidebar creates its icons.
            Reference.reachabilityFence(ui);
            UI.setCurrent(previous);
        }
    }
}
