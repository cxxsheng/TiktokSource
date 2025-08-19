package com.ss.android.ugc.aweme.shortvideo.douplus;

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
import kotlin.jvm.functions.Function0;

@SettingsKey("dou_plus_publish_conflict_anchor_list")
/* loaded from: classes.dex */
public final class DouPlusPublishConflictAnchorSetting {

    @Group(isDefault = true)
    public static final int[] LIZ = {3, CommonOptionConstants.OPTION_SET_FILE_LOG_ENABLED, 10026, 10027, 13010, 13012, 13023, 13025, 13029, 13031, 13032, 13033, 13034, 13040, 200002};
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((DouPlusPublishConflictAnchorSetting$anchorList$2) new Function0<int[]>() { // from class: com.ss.android.ugc.aweme.shortvideo.douplus.DouPlusPublishConflictAnchorSetting$anchorList$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ int[] invoke() {
            Object objCreateFailure;
            try {
                SettingsManager settingsManager = SettingsManager.getInstance();
                objCreateFailure = DouPlusPublishConflictAnchorSetting.LIZ;
                int[] iArr = (int[]) settingsManager.getValueSafely("dou_plus_publish_conflict_anchor_list", int[].class, objCreateFailure);
                if (iArr == null) {
                    int[] iArr2 = DouPlusPublishConflictAnchorSetting.LIZ;
                } else {
                    objCreateFailure = iArr;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.dou1.DouPlusPublishConflictAnchorSetting$anchorList$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                int[] iArr3 = DouPlusPublishConflictAnchorSetting.LIZ;
                objCreateFailure = DouPlusPublishConflictAnchorSetting.LIZ;
            }
            return (int[]) objCreateFailure;
        }
    });
}
