package com.ss.android.ugc.aweme.setting;

import X.C530450KkS;
import android.content.Context;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.legoImp.task.publishtest.PublishDrillServiceImpl;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class EffectRigConfigKt {
    public static final void useRigForEffect(Context context, String str, String extra, String str2, String str3) {
        Object objCreateFailure;
        int i;
        String strConcat;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Log.INSTANCE.d("useRigForEffect", "id:" + str + " fromId:" + str2 + " extra: " + extra);
        if (!ToolsLokiRigEffectConfig.getEnable() || extra.length() == 0) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(extra);
            if (StringExtKt.isNotNullOrEmpty(str) && Intrinsics.areEqual(str, str2)) {
                i = 1;
            } else {
                i = 0;
            }
            String strOptString = jSONObject.optString("customerFilters");
            if (strOptString != null && strOptString.length() != 0) {
                strConcat = strOptString + ",camera_follow:" + i;
            } else {
                strConcat = "camera_follow:" + i;
            }
            if (str3 != null) {
                if (strConcat != null && strConcat.length() != 0) {
                    strConcat = strConcat + ",scene:" + str3;
                } else {
                    strConcat = "scene:".concat(str3);
                }
            }
            jSONObject.put("customerFilters", strConcat);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            ToolsLogUtil.i(C530450KkS.LIZIZ, "useRigForEffect toSDK success extra:" + strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString + ' ');
            PublishDrillServiceImpl.LIZJ().LIZ(context, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.EffectRigConfigKt", "useRigForEffect", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            ToolsLogUtil.i(C530450KkS.LIZIZ, "useRigForEffect toSDK fail error:" + thM1869exceptionOrNullimpl.getMessage());
        }
    }
}
