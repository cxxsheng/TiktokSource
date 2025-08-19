package com.bytedance.android.ug.expore.widget.desktopguide;

import X.AbstractC464440I3b;
import com.example.ug.explore.api.widget.template.BaseAppWidgetAction;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class DesktopIconPlayletCenterProvider extends AbstractC464440I3b {
    public final BaseAppWidgetAction LIZ;
    public AsyncContext _async_context;

    @Override // X.AbstractC464440I3b
    public final BaseAppWidgetAction LIZIZ() {
        return this.LIZ;
    }

    public DesktopIconPlayletCenterProvider() {
        this(DesktopIconPlayletCenterAction.g);
    }

    public DesktopIconPlayletCenterProvider(BaseAppWidgetAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.LIZ = action;
    }
}
