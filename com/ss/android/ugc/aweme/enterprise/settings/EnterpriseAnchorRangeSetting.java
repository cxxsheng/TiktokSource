package com.ss.android.ugc.aweme.enterprise.settings;

import com.byted.cast.common.CommonOptionConstants;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("enterprise_anchor_range")
/* loaded from: classes.dex */
public final class EnterpriseAnchorRangeSetting {

    @Group(isDefault = true)
    public static final int[] LIZ = {10005, 10006, 10007, 10008, 10009, 10010, 10015, 10016, 10017, 10018, 10019, 10021, CommonOptionConstants.OPTION_SET_FILE_LOG_ENABLED, 10023, 10024, 10025, 10026};
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((EnterpriseAnchorRangeSetting$range$2) new Function0<int[]>() { // from class: com.ss.android.ugc.aweme.enterprise.settings.EnterpriseAnchorRangeSetting$range$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ int[] invoke() {
            Object objCreateFailure;
            try {
                SettingsManager settingsManager = SettingsManager.getInstance();
                objCreateFailure = EnterpriseAnchorRangeSetting.LIZ;
                int[] iArr = (int[]) settingsManager.getValueSafely("enterprise_anchor_range", int[].class, objCreateFailure);
                if (iArr == null) {
                    int[] iArr2 = EnterpriseAnchorRangeSetting.LIZ;
                } else {
                    objCreateFailure = iArr;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.en.set1.EnterpriseAnchorRangeSetting$range$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                int[] iArr3 = EnterpriseAnchorRangeSetting.LIZ;
                objCreateFailure = EnterpriseAnchorRangeSetting.LIZ;
            }
            return (int[]) objCreateFailure;
        }
    });

    public static boolean LIZ(int i) {
        return ArraysKt___ArraysKt.contains((int[]) LIZIZ.getValue(), i);
    }
}
