package defpackage;

import X.InterfaceC1444130nZg;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.broadcast.widget.PreviewToolAreaWidget;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class BroadcastPreviewToolsService {
    public AbsPreviewWidget getPreviewToolAreaWidget(WidgetManager widgetManager) {
        Intrinsics.checkNotNullParameter(widgetManager, "widgetManager");
        PreviewToolAreaWidget previewToolAreaWidget = new PreviewToolAreaWidget();
        previewToolAreaWidget.A = widgetManager;
        return previewToolAreaWidget;
    }

    public void setTopBoundaryChangeListener(AbsPreviewWidget toolAreaWidget, InterfaceC1444130nZg listener) {
        Intrinsics.checkNotNullParameter(toolAreaWidget, "toolAreaWidget");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (toolAreaWidget instanceof PreviewToolAreaWidget) {
            ((PreviewToolAreaWidget) toolAreaWidget).B = listener;
        }
    }
}
