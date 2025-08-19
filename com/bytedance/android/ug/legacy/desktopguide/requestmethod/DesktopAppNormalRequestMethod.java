package com.bytedance.android.ug.legacy.desktopguide.requestmethod;

import X.C1110030eso;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData;
import com.bytedance.android.ug.legacy.api.desktopguide.SceneStrategyData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class DesktopAppNormalRequestMethod {
    public final String LIZ;
    public final String LIZIZ;

    public DesktopAppNormalRequestMethod(String businessId) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        this.LIZ = businessId;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DesktopAppNormalRequestMethod_");
        sb.append(businessId);
        this.LIZIZ = StringBuilderCache.release(sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0133 A[Catch: Exception -> 0x0148, TryCatch #1 {Exception -> 0x0148, blocks: (B:39:0x012c, B:40:0x012f, B:42:0x0133, B:44:0x013a), top: B:54:0x012c }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x013a A[Catch: Exception -> 0x0148, TryCatch #1 {Exception -> 0x0148, blocks: (B:39:0x012c, B:40:0x012f, B:42:0x0133, B:44:0x013a), top: B:54:0x012c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData r20, kotlin.coroutines.Continuation<? super com.bytedance.android.ug.legacy.api.desktopguide.SceneStrategyData> r21) {
        /*
            Method dump skipped, instructions count: 359
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ug.legacy.desktopguide.requestmethod.DesktopAppNormalRequestMethod.LIZIZ(com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static void LIZ(String str, SceneStrategyData sceneStrategyData, DesktopRequestData desktopRequestData) {
        String jSONString;
        C1110030eso c1110030esoLIZ;
        String strLIZJ;
        if (str == null) {
            if (sceneStrategyData != null) {
                str = sceneStrategyData.LIZIZ();
            } else {
                str = null;
            }
        }
        String str2 = desktopRequestData.LIZ;
        String enterFrom = desktopRequestData.getEnterFrom();
        String str3 = desktopRequestData.LIZJ;
        String str4 = desktopRequestData.LIZLLL;
        if (sceneStrategyData == null || (c1110030esoLIZ = sceneStrategyData.LIZ()) == null || (strLIZJ = c1110030esoLIZ.LIZJ()) == null || (jSONString = FormatExtensionKtKt.toJSONString(strLIZJ)) == null) {
            jSONString = "";
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ug_desktop_app_guide_server_request", (Map<String, String>) MapsKt__MapsKt.mutableMapOf(TuplesKt.to("result", str), TuplesKt.to("pop_type", str3), TuplesKt.to("scene_name", str2), TuplesKt.to("enter_from", enterFrom), TuplesKt.to("pass_control_level", str4), TuplesKt.to(MiPushMessage.KEY_EXTRA, jSONString)), "com.bytedance.android.ug.legacy.desktopguide.mob.DesktopAppMob", "com.bytedance.android.ug.legacy.desktopguide.mob.DesktopAppMob", "logDesktopServerRequest", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
