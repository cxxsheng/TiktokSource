package com.bytedance.android.ug.expore.widget.desktopguide;

import X.AbstractC1113390eyE;
import X.AbstractC464440I3b;
import com.example.ug.explore.api.widget.template.BaseAppWidgetAction;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class DesktopIconMiniAppProvider extends AbstractC464440I3b {
    public final AbstractC1113390eyE LIZ;
    public AsyncContext _async_context;

    @Override // X.AbstractC464440I3b
    public final BaseAppWidgetAction LIZIZ() {
        return this.LIZ;
    }

    public DesktopIconMiniAppProvider() {
        this(DesktopIconMiniAppAction.g);
    }

    public DesktopIconMiniAppProvider(AbstractC1113390eyE action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.LIZ = action;
    }
}
