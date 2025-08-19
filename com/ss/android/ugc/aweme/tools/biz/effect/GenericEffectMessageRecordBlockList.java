package com.ss.android.ugc.aweme.tools.biz.effect;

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

@ABKey("tools_record_generic_effect_message_blocklist")
/* loaded from: classes.dex */
public final class GenericEffectMessageRecordBlockList {

    @Group("关闭")
    public static final String[] LIZ = new String[0];
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((GenericEffectMessageRecordBlockList$value$2) new Function0<String[]>() { // from class: com.ss.android.ugc.aweme.tools.biz.effect.GenericEffectMessageRecordBlockList$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String[] invoke() {
            Object objCreateFailure;
            try {
                ABManager aBManager = ABManager.getInstance();
                objCreateFailure = GenericEffectMessageRecordBlockList.LIZ;
                String[] strArr = (String[]) aBManager.getValueSafely(true, "tools_record_generic_effect_message_blocklist", 31744, objCreateFailure);
                if (strArr == null) {
                    String[] strArr2 = GenericEffectMessageRecordBlockList.LIZ;
                } else {
                    objCreateFailure = strArr;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.biz.ef.GenericEffectMessageRecordBlockList$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                String[] strArr3 = GenericEffectMessageRecordBlockList.LIZ;
                objCreateFailure = GenericEffectMessageRecordBlockList.LIZ;
            }
            return (String[]) objCreateFailure;
        }
    });
}
