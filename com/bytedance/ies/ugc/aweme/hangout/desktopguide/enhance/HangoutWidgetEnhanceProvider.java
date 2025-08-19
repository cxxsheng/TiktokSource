package com.bytedance.ies.ugc.aweme.hangout.desktopguide.enhance;

import X.AbstractC464440I3b;
import com.example.ug.explore.api.widget.template.BaseAppWidgetAction;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class HangoutWidgetEnhanceProvider extends AbstractC464440I3b {
    public final BaseAppWidgetAction LIZ;
    public AsyncContext _async_context;

    @Override // X.AbstractC464440I3b
    public final BaseAppWidgetAction LIZIZ() {
        return this.LIZ;
    }

    public HangoutWidgetEnhanceProvider() {
        this(HangoutWidget22Action.l);
    }

    public HangoutWidgetEnhanceProvider(BaseAppWidgetAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.LIZ = action;
    }
}
