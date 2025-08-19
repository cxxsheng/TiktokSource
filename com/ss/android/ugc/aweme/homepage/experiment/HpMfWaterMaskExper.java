package com.ss.android.ugc.aweme.homepage.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@ABKey("hp_channel_show_invisible_water_mark_list")
/* loaded from: classes.dex */
public final class HpMfWaterMaskExper {

    @Group(isDefault = true, value = "默认关闭")
    public static final String[] LIZ = new String[0];
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((HpMfWaterMaskExper$enableList$2) new Function0<String[]>() { // from class: com.ss.android.ugc.aweme.homepage.experiment.HpMfWaterMaskExper$enableList$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String[] invoke() {
            Object objCreateFailure;
            try {
                ABManager aBManager = ABManager.getInstance();
                objCreateFailure = HpMfWaterMaskExper.LIZ;
                String[] strArr = (String[]) aBManager.getValueSafely(true, "hp_channel_show_invisible_water_mark_list", 31744, objCreateFailure);
                if (strArr == null) {
                    String[] strArr2 = HpMfWaterMaskExper.LIZ;
                } else {
                    objCreateFailure = strArr;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.ex.HpMfWaterMaskExper$enableList$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                String[] strArr3 = HpMfWaterMaskExper.LIZ;
                objCreateFailure = HpMfWaterMaskExper.LIZ;
            }
            return (String[]) objCreateFailure;
        }
    });
}
