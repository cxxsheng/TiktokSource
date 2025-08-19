package com.ss.android.ugc.aweme.frontier.ws.connect;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class WsPingDetectManager {
    public static final WsPingDetectManager INSTANCE = new WsPingDetectManager();

    public final void ping(String[] urls, int i, final WsPingCallback callback) {
        Intrinsics.checkNotNullParameter(urls, "urls");
        Intrinsics.checkNotNullParameter(callback, "callback");
        NetDetectManager.Companion.getInstance().tryStartNetDetect(urls, i, 2, new TTNetDetectListener() { // from class: com.ss.android.ugc.aweme.frontier.ws.connect.WsPingDetectManager.ping.1
            @Override // com.ss.android.ugc.aweme.frontier.ws.connect.TTNetDetectListener
            public void onTTNetDetectResult(String jsonResult) {
                boolean z;
                Intrinsics.checkNotNullParameter(jsonResult, "jsonResult");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onTTNetDetectResult: ");
                sb.append(jsonResult);
                IMLog.LIZIZ("[aweme-frontier][WsConnectionLog]|ConnectionReport", StringBuilderCache.release(sb));
                if (TextUtils.isEmpty(jsonResult)) {
                    callback.onWsPingResult(CollectionsKt__CollectionsKt.emptyList());
                    return;
                }
                try {
                    ArrayList arrayList = new ArrayList();
                    JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(new JSONObject(jsonResult), "result");
                    int length = jSONArray.length();
                    for (int i2 = 0; i2 < length; i2++) {
                        Object obj = jSONArray.get(i2);
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type org.json.JSONObject");
                        JSONObject jSONObject = (JSONObject) obj;
                        int iOptInt = jSONObject.optInt("error");
                        String strOptString = jSONObject.optString("host");
                        long jOptLong = jSONObject.optLong("avg_cost");
                        String strOptString2 = jSONObject.optString("ip");
                        Intrinsics.checkNotNull(strOptString);
                        if (iOptInt == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        Intrinsics.checkNotNull(strOptString2);
                        arrayList.add(new WsPingResult(strOptString, z, iOptInt, jOptLong, strOptString2));
                    }
                    callback.onWsPingResult(arrayList);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fro.ws.connect.WsPingDetectManager$ping$1", "ottnet1det1res", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    callback.onWsPingResult(CollectionsKt__CollectionsKt.emptyList());
                }
            }
        });
    }
}
