package com.ss.android.ugc.aweme.live.multitab;

import X.C858630XfW;
import com.bytedance.ies.utility.SharedPrefHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes14.dex */
public final /* synthetic */ class MultiTabGuideUtils$initViewModel$4 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public MultiTabGuideUtils$initViewModel$4(Object obj) {
        super(1, obj, MultiTabGuideUtils.class, "cleanGuideUse", "cleanGuideUse(Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        MultiTabGuideUtils multiTabGuideUtils = (MultiTabGuideUtils) this.receiver;
        multiTabGuideUtils.getClass();
        MultiTabGuideUtils.LIZ().storeBoolean("key_slide_guide", false);
        MultiTabGuideUtils.LIZ().storeBoolean("key_clear_screen", false);
        SharedPrefHelper sharedPrefHelperLIZIZ = SharedPrefHelper.LIZIZ(multiTabGuideUtils.LIZ);
        sharedPrefHelperLIZIZ.LJIIIZ(Boolean.TRUE, "live.pref.SHOW_SCROLL_TIPS");
        sharedPrefHelperLIZIZ.LJIIJ(-1, "live.pref.PREF_SINGLE_TAP_CLEARSCREEN_ENTRANCE_GUIDE");
        C858630XfW.LIZIZ("清除成功");
    }
}
