package com.bytedance.bdp.app.miniapp.business.net.cookie;

import X.C1280670jK2;
import X.C2228541C4b;
import android.content.Context;
import android.net.Uri;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpPoolUtils;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.monitor.BdpAppMonitor;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS406S0000000_47;
import kotlin.jvm.internal.ALambdaS572S0200000_47;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class MiniAppCookieJar {
    public static final Companion Companion = new Companion();
    public static final ConcurrentHashMap<String, MiniAppCookieJar> LIZJ = new ConcurrentHashMap<>();
    public final String LIZ;
    public final Lazy LIZIZ;

    public final MiniAppCookieStore LIZIZ() {
        return (MiniAppCookieStore) this.LIZIZ.getValue();
    }

    public final boolean clearCookies() {
        MiniAppCookieStore miniAppCookieStoreLIZIZ = LIZIZ();
        synchronized (miniAppCookieStoreLIZIZ) {
            miniAppCookieStoreLIZIZ.LIZIZ.clear();
            BdpPool.execute(BdpTask.TaskType.IO, new ALambdaS878S0100000_47(miniAppCookieStoreLIZIZ, 31));
        }
        return true;
    }

    public final Set<C2228541C4b> getCookiesSet() {
        HashSet hashSet;
        MiniAppCookieStore miniAppCookieStoreLIZIZ = LIZIZ();
        synchronized (miniAppCookieStoreLIZIZ) {
            hashSet = new HashSet(miniAppCookieStoreLIZIZ.LIZIZ);
        }
        return hashSet;
    }

    public static final class Companion {
        @JvmStatic
        public final MiniAppCookieJar with(BdpAppContext appContext) {
            Intrinsics.checkNotNullParameter(appContext, "appContext");
            String appId = appContext.getAppInfo().getAppId();
            if (appId == null) {
                return null;
            }
            return LIZ(appContext.getApplicationContext(), appId);
        }

        @JvmStatic
        public static MiniAppCookieJar LIZ(Context context, String appId) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(appId, "appId");
            ConcurrentHashMap<String, MiniAppCookieJar> concurrentHashMap = MiniAppCookieJar.LIZJ;
            MiniAppCookieJar miniAppCookieJar = concurrentHashMap.get(appId);
            if (miniAppCookieJar != null) {
                return miniAppCookieJar;
            }
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
            MiniAppCookieJar miniAppCookieJar2 = new MiniAppCookieJar(applicationContext, appId);
            MiniAppCookieJar miniAppCookieJarPutIfAbsent = concurrentHashMap.putIfAbsent(appId, miniAppCookieJar2);
            if (miniAppCookieJarPutIfAbsent != null) {
                return miniAppCookieJarPutIfAbsent;
            }
            return miniAppCookieJar2;
        }
    }

    public final String LIZ(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            Uri uri = Uri.parse(url);
            MiniAppCookieStore miniAppCookieStoreLIZIZ = LIZIZ();
            Intrinsics.checkNotNullExpressionValue(uri, "uri");
            String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(miniAppCookieStoreLIZIZ.LIZ(uri), ";", null, null, 0, null, AFLambdaS406S0000000_47.get$arr$(4), 30, null);
            BdpLogger.i("cjs123", "getCookieString", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            LIZJ(System.currentTimeMillis() - jCurrentTimeMillis, "mp_cookie_store_get");
            return strJoinToString$default;
        } catch (Throwable th) {
            BdpLogger.i("cjs123", "getCookieString", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            LIZJ(System.currentTimeMillis() - jCurrentTimeMillis, "mp_cookie_store_get");
            throw th;
        }
    }

    public static void LIZJ(final long j, final String str) {
        BdpPoolUtils.postEventTask(new Runnable() { // from class: X.0wbz
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("duration", j);
                BdpAppMonitor.event(null, str, new JSONObject(), jSONObject, new JSONObject());
                BdpLogger.i("MiniAppCookieJar", "monitorCookieMetric", str, jSONObject);
            }
        });
    }

    public MiniAppCookieJar(Context context, String appId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        this.LIZ = appId;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS572S0200000_47(context, this, 3));
    }

    public final boolean LIZLLL(Uri uri, String url, List setCookies) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(setCookies, "setCookies");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (setCookies.isEmpty()) {
            return true;
        }
        if (uri == null) {
            try {
                uri = Uri.parse(url);
            } finally {
                LIZJ(System.currentTimeMillis() - jCurrentTimeMillis, "mp_cookie_store_set");
            }
        }
        MiniAppCookieStore miniAppCookieStoreLIZIZ = LIZIZ();
        Character[] chArr = C1280670jK2.LIZ;
        Intrinsics.checkNotNullExpressionValue(uri, "uri");
        return miniAppCookieStoreLIZIZ.LIZIZ(C1280670jK2.LIZIZ(uri, setCookies));
    }
}
