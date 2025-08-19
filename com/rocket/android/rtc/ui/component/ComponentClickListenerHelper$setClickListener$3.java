package com.rocket.android.rtc.ui.component;

import X.C1822560xQ3;
import android.view.View;
import com.bytedance.android.xr.log.XrRtcLogger;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes31.dex */
public final class ComponentClickListenerHelper$setClickListener$3 extends Lambda implements Function1<View, Unit> {
    public final /* synthetic */ ComponentClickListenerHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComponentClickListenerHelper$setClickListener$3(ComponentClickListenerHelper componentClickListenerHelper) {
        super(1);
        this.this$0 = componentClickListenerHelper;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(View view) {
        View it = view;
        Intrinsics.checkNotNullParameter(it, "it");
        ComponentClickListenerHelper componentClickListenerHelper = this.this$0;
        componentClickListenerHelper.getClass();
        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "ComponentClickListenerHelper", "onCloseClick. ", 1);
        componentClickListenerHelper.LIZJ.LJJ(it);
        return Unit.INSTANCE;
    }
}
