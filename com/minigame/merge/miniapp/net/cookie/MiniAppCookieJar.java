package com.minigame.merge.miniapp.net.cookie;

import X.C1280680jK3;
import android.content.Context;
import android.net.Uri;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.monitor.BdpAppMonitor;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS221S1100000_47;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class MiniAppCookieJar {
    public static final ConcurrentHashMap<String, MiniAppCookieJar> LIZIZ = new ConcurrentHashMap<>();
    public final Lazy LIZ;

    public static void LIZ(final long j, final String str) {
        BdpPool.execute(BdpTask.TaskType.IO, new Function0<Unit>() { // from class: com.minigame.merge.miniapp.net.cookie.MiniAppCookieJar$monitorCookieMetric$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("duration", j);
                BdpAppMonitor.event(null, str, new JSONObject(), jSONObject, new JSONObject());
                BdpLogger.i("MiniAppCookieJar", "monitorCookieMetric", str, jSONObject);
                return Unit.INSTANCE;
            }
        });
    }

    public MiniAppCookieJar(Context context, String appId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        this.LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS221S1100000_47(context, appId, 10));
    }

    public final void LIZIZ(String url, List setCookies) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(setCookies, "setCookies");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (setCookies.isEmpty()) {
            return;
        }
        try {
            Uri uri = Uri.parse(url);
            MiniAppCookieStore miniAppCookieStore = (MiniAppCookieStore) this.LIZ.getValue();
            Character[] chArr = C1280680jK3.LIZ;
            Intrinsics.checkNotNullExpressionValue(uri, "uri");
            miniAppCookieStore.LIZIZ(C1280680jK3.LIZIZ(uri, setCookies));
        } finally {
            LIZ(System.currentTimeMillis() - jCurrentTimeMillis, "mp_cookie_store_set");
        }
    }
}
