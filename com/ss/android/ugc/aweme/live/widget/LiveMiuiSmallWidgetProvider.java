package com.ss.android.ugc.aweme.live.widget;

import X.AbstractC464440I3b;
import X.C1113470eyM;
import com.example.ug.explore.api.widget.template.BaseAppWidgetAction;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class LiveMiuiSmallWidgetProvider extends AbstractC464440I3b {
    public final BaseAppWidgetAction LIZ;
    public AsyncContext _async_context;

    @Override // X.AbstractC464440I3b
    public final BaseAppWidgetAction LIZIZ() {
        return this.LIZ;
    }

    public LiveMiuiSmallWidgetProvider() {
        this(C1113470eyM.f);
    }

    public LiveMiuiSmallWidgetProvider(BaseAppWidgetAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.LIZ = action;
    }
}
