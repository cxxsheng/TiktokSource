package com.bytedance.im.core.internal.utils;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.utils.IHostUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class SecurityUtils {
    static {
        new SecurityUtils();
    }

    @JvmStatic
    public static final void LIZ(IMSdkContext imSdkContext, String checkMsgStr, Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        Intrinsics.checkNotNullParameter(checkMsgStr, "checkMsgStr");
        Intrinsics.checkNotNullParameter(callback, "callback");
        IHostUtils hostUtils = imSdkContext.LJIIIZ.getBridge().getHostUtils();
        try {
            JsonObject jsonObject = (JsonObject) GsonUtil.getGson().fromJson(checkMsgStr, JsonObject.class);
            if (!hostUtils.needCheckSecurityVerify(jsonObject.get("status_code").getAsLong())) {
                return;
            }
            String asString = jsonObject.get("decision_conf").getAsString();
            Intrinsics.checkNotNull(asString);
            hostUtils.checkSecurityVerify(asString, callback);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.ut.sec30", "tropsec1ver", "java/lang/Exception", ProfileManager.VERSION);
            imSdkContext.getIMLogInternal().e(ExceptionsKt__ExceptionsKt.stackTraceToString(e));
        }
    }
}
