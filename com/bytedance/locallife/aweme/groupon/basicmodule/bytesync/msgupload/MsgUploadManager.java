package com.bytedance.locallife.aweme.groupon.basicmodule.bytesync.msgupload;

import X.C0LSV;
import X.C0LSW;
import X.C547560LSt;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class MsgUploadManager {
    public static final MsgUploadManager LIZ = new MsgUploadManager();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(38));

    public final void LIZIZ(Context context, String str) {
        Integer numValueOf;
        JsonElement jsonElement;
        JsonElement jsonElement2;
        Intrinsics.checkNotNullParameter(context, "context");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("uploadDiamondMsg: ");
        sb.append(str);
        CrashlyticsWrapper.log("MsgUploadManager", StringBuilderCache.release(sb));
        if (str != null && str.length() != 0) {
            try {
                JsonObject asJsonObject = new JsonParser().parse(str).getAsJsonObject();
                String asString = "";
                if (asJsonObject != null && (jsonElement2 = asJsonObject.get("upload_message_type")) != null) {
                    numValueOf = Integer.valueOf(jsonElement2.getAsInt());
                } else {
                    numValueOf = null;
                }
                int iLIZIZ = C547560LSt.LIZIZ(0, numValueOf);
                if (asJsonObject != null && (jsonElement = asJsonObject.get("data")) != null) {
                    asString = jsonElement.getAsString();
                    Intrinsics.checkNotNullExpressionValue(asString, "getAsString(...)");
                }
                LIZ(this, context, iLIZIZ, asString, null, null, 24);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bas2.byt3.msg4.msg20", "upimp2ms", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("parse diamond msg error: ");
                sb2.append(e.getMessage());
                CrashlyticsWrapper.log("MsgUploadManager", StringBuilderCache.release(sb2));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(MsgUploadManager msgUploadManager, Context context, int i, String data, String logId, Map map, int i2) {
        if ((i2 & 4) != 0) {
            data = "";
        }
        if ((i2 & 8) != 0) {
            logId = "";
        }
        if ((i2 & 16) != 0) {
            map = null;
        }
        msgUploadManager.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(logId, "logId");
        ((C0LSW) LIZIZ.getValue()).LIZJ(context, new C0LSV(i, data, logId), map);
    }
}
