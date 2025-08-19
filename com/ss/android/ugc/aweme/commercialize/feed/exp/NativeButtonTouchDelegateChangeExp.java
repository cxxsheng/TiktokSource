package com.ss.android.ugc.aweme.commercialize.feed.exp;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("feed_ad_button_delegate_change_position")
/* loaded from: classes.dex */
public final class NativeButtonTouchDelegateChangeExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((NativeButtonTouchDelegateChangeExp$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.commercialize.feed.exp.NativeButtonTouchDelegateChangeExp$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue = false;
            try {
                booleanValue = ABManager.getInstance().getBooleanValue(true, "feed_ad_button_delegate_change_position", 31744, false);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.f.exp1.NativeButtonTouchDelegateChangeExp$enable$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                Lazy lazy = NativeButtonTouchDelegateChangeExp.LIZ;
            }
            return Boolean.valueOf(booleanValue);
        }
    });
}
