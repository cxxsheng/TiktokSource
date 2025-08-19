package com.ss.android.ugc.aweme.ad.base.component;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("ad_select_delay_ignore_top_view")
/* loaded from: classes.dex */
public final class AdSelectDelayIgnoreTopView {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((AdSelectDelayIgnoreTopView$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.ad.base.component.AdSelectDelayIgnoreTopView$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue = true;
            try {
                booleanValue = ABManager.getInstance().getBooleanValue(true, "ad_select_delay_ignore_top_view", 31744, true);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.ba.com3.AdSelectDelayIgnoreTopView$enable$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Lazy lazy = AdSelectDelayIgnoreTopView.LIZ;
            }
            return Boolean.valueOf(booleanValue);
        }
    });
}
