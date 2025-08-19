package com.ss.android.ugc.aweme.im.security.privicy;

import X.C0FQE;
import X.C1744200vNf;
import X.C1744220vNh;
import X.C1744240vNj;
import X.C1866710yZG;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.im.service.security.LinkScene;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS363S0000000_10;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

/* loaded from: classes29.dex */
public final class ImCheckerReporter {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZIZ(Throwable th) {
        if (th == null) {
            return null;
        }
        StackTraceElement[] stackTrace = th.getStackTrace();
        Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
        return CollectionsKt___CollectionsKt.joinToString$default(ArraysKt___ArraysKt.take(stackTrace, 10), Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS363S0000000_10.get$arr$(38), 30, null);
    }

    public static Map LIZ(C1744200vNf c1744200vNf) {
        String strName;
        String string;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        StringBuilder sb = StringBuilderCache.get();
        String str = c1744200vNf.LJI;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        sb.append(str);
        sb.append('%');
        String str3 = c1744200vNf.LJII;
        if (str3 != null) {
            str2 = str3;
        }
        sb.append(str2);
        sb.append('%');
        sb.append(c1744200vNf.LJFF);
        linkedHashMap.put("target_id", StringBuilderCache.release(sb));
        linkedHashMap.put("type", String.valueOf(c1744200vNf.LIZ));
        LinkScene linkScene = c1744200vNf.LIZIZ;
        String str4 = null;
        if (linkScene != null) {
            strName = linkScene.name();
        } else {
            strName = null;
        }
        linkedHashMap.put(Scene.SCENE_SERVICE, strName);
        linkedHashMap.put("stack_name", LIZIZ(c1744200vNf.LIZJ));
        linkedHashMap.put("checker", c1744200vNf.LIZLLL);
        linkedHashMap.put("conversation_id", c1744200vNf.LJ);
        linkedHashMap.put("enter_from", c1744200vNf.LJI);
        linkedHashMap.put("enter_method", c1744200vNf.LJII);
        Integer num = c1744200vNf.LJFF;
        if (num != null) {
            string = num.toString();
        } else {
            string = null;
        }
        linkedHashMap.put(PushMessageHelper.MESSAGE_TYPE, string);
        linkedHashMap.put("uid", C0FQE.LIZ());
        C1744240vNj c1744240vNj = (C1744240vNj) CollectionsKt___CollectionsKt.firstOrNull((List) C1744220vNh.LIZ);
        if (c1744240vNj != null) {
            str4 = c1744240vNj.LIZ;
        }
        linkedHashMap.put("top_room", str4);
        linkedHashMap.put("link_keys", c1744200vNf.LJIIIIZZ);
        return linkedHashMap;
    }

    public static void LIZJ(C1744200vNf event) {
        String strName;
        String string;
        Intrinsics.checkNotNullParameter(event, "event");
        if (ImAbSendMessageCheckExperimentConfig.LIZ().LIZJ() != 0.0d && Random.Default.nextDouble(0.0d, 1.0d) < ImAbSendMessageCheckExperimentConfig.LIZ().LIZJ()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("type", String.valueOf(event.LIZ));
            LinkScene linkScene = event.LIZIZ;
            String str = null;
            if (linkScene != null) {
                strName = linkScene.name();
            } else {
                strName = null;
            }
            linkedHashMap.put(Scene.SCENE_SERVICE, strName);
            linkedHashMap.put("stack_name", LIZIZ(event.LIZJ));
            linkedHashMap.put("checker", event.LIZLLL);
            linkedHashMap.put("cid", event.LJ);
            linkedHashMap.put("enter_from", event.LJI);
            linkedHashMap.put("enter_method", event.LJII);
            Integer num = event.LJFF;
            if (num != null) {
                string = num.toString();
            } else {
                string = null;
            }
            linkedHashMap.put("msgType", string);
            C1744240vNj c1744240vNj = (C1744240vNj) CollectionsKt___CollectionsKt.firstOrNull((List) C1744220vNh.LIZ);
            if (c1744240vNj != null) {
                str = c1744240vNj.LIZ;
            }
            linkedHashMap.put("top_room", str);
            linkedHashMap.put("link_keys", event.LJIIIIZZ);
            C1866710yZG.LJFF("im_send_msg_check_link_report", linkedHashMap);
        }
    }
}
