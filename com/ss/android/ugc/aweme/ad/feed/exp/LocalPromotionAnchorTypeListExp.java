package com.ss.android.ugc.aweme.ad.feed.exp;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("local_promotion_anchor_type_list")
/* loaded from: classes.dex */
public final class LocalPromotionAnchorTypeListExp {

    @Group(isDefault = true, value = "默认值")
    public static final int[] LIZ = {13010};
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((LocalPromotionAnchorTypeListExp$range$2) new Function0<int[]>() { // from class: com.ss.android.ugc.aweme.ad.feed.exp.LocalPromotionAnchorTypeListExp$range$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ int[] invoke() {
            Object objCreateFailure;
            try {
                SettingsManager settingsManager = SettingsManager.getInstance();
                objCreateFailure = LocalPromotionAnchorTypeListExp.LIZ;
                int[] iArr = (int[]) settingsManager.getValueSafely("local_promotion_anchor_type_list", int[].class, objCreateFailure);
                if (iArr != null) {
                    objCreateFailure = iArr;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.f.exp1.LocalPromotionAnchorTypeListExp$range$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                objCreateFailure = LocalPromotionAnchorTypeListExp.LIZ;
            }
            return (int[]) objCreateFailure;
        }
    });
}
