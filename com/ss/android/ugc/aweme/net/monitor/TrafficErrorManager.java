package com.ss.android.ugc.aweme.net.monitor;

import X.C0ITO;
import X.C2178331A6y;
import X.C2220321BoR;
import X.C2372461HnF;
import X.C2372471HnG;
import X.RunnableC2372451HnE;
import android.os.Handler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.net.monitor.TrafficErrorManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.clientreport.data.Config;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS343S0000000_45;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes49.dex */
public final class TrafficErrorManager {
    public static long LIZIZ;
    public static long LIZJ;
    public static long LIZLLL;
    public static long LJ;
    public static long LJFF;
    public static long LJI;
    public static long LJII;
    public static long LJIIIIZZ;
    public static final TrafficErrorManager LIZ = new TrafficErrorManager();
    public static boolean LJIIIZ = true;
    public static final Lazy LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS343S0000000_45.get$arr$(13));
    public static final Lazy LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS350S0000000_52.get$arr$(375));
    public static final RunnableC2372451HnE LJIIL = new Runnable() { // from class: X.1HnE
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() throws JSONException {
            int iLJ;
            String str;
            TrafficErrorManager trafficErrorManager = TrafficErrorManager.LIZ;
            long j = TrafficErrorManager.LIZIZ - TrafficErrorManager.LIZJ;
            if (TrafficErrorManager.LJFF > 0) {
                iLJ = TrafficErrorManager.LIZ().LIZLLL();
            } else if (TrafficErrorManager.LJ > 0) {
                iLJ = TrafficErrorManager.LIZ().LJFF();
            } else {
                iLJ = TrafficErrorManager.LIZ().LJ();
            }
            long j2 = iLJ * Config.DEFAULT_MAX_FILE_LENGTH;
            boolean zIsWifi = NetworkUtils.isWifi(AppContextManager.INSTANCE.getApplicationContext());
            if (j >= j2 && !zIsWifi && C1261570ipE.LIZIZ()) {
                JSONArray jSONArray = new JSONArray();
                Iterator<C2372471HnG> it = ((C2220321BoR) TrafficErrorManager.LJIIJJI.getValue()).LIZIZ.iterator();
                while (it.hasNext()) {
                    C2372471HnG next = it.next();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("type", next.LIZ);
                    jSONObject.put("source_id", next.LIZIZ);
                    jSONObject.put("traffic_size", next.LIZJ);
                    jSONObject.put("timestamp", next.LIZLLL);
                    if (AppMonitor.INSTANCE.isAppBackground()) {
                        str = ProfileManager.VERSION;
                    } else {
                        str = "0";
                    }
                    jSONObject.put("is_background", str);
                    jSONArray.put(jSONObject);
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("traffic_list", jSONArray);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("live", String.valueOf(TrafficErrorManager.LJFF - TrafficErrorManager.LJIIIIZZ));
                linkedHashMap.put(UGCMonitor.TYPE_VIDEO, String.valueOf(TrafficErrorManager.LJ - TrafficErrorManager.LJII));
                linkedHashMap.put("ttnet", String.valueOf(TrafficErrorManager.LIZLLL - TrafficErrorManager.LJI));
                C1261570ipE.LIZLLL(C1282220jMX.LJJJJI, System.currentTimeMillis(), jSONObject2, linkedHashMap);
            }
            TrafficErrorManager.LIZJ = TrafficErrorManager.LIZIZ;
            TrafficErrorManager.LJI = TrafficErrorManager.LIZLLL;
            TrafficErrorManager.LJII = TrafficErrorManager.LJ;
            TrafficErrorManager.LJIIIIZZ = TrafficErrorManager.LJFF;
            Handler handlerLIZ = C0ITO.LIZ.LIZ();
            TrafficErrorManager trafficErrorManager2 = TrafficErrorManager.LIZ;
            handlerLIZ.postDelayed(this, TrafficErrorManager.LIZ().LIZJ() * 60000);
        }
    };

    public static C2372461HnF LIZ() {
        return (C2372461HnF) LJIIJ.getValue();
    }

    public final synchronized void LIZIZ(long j, String str, String business) {
        String str2 = str;
        synchronized (this) {
            Intrinsics.checkNotNullParameter(business, "business");
            if (!C2178331A6y.LIZIZ()) {
                return;
            }
            LIZIZ += j;
            if (j > LIZ().LIZ() * 1024) {
                C2220321BoR c2220321BoR = (C2220321BoR) LJIIJJI.getValue();
                if (str2 == null) {
                    str2 = "null";
                }
                c2220321BoR.LIZ(new C2372471HnG(business, str2, j, System.currentTimeMillis()));
            }
            if (business.equals(UGCMonitor.TYPE_VIDEO)) {
                LJ += j;
            } else if (business.equals("live")) {
                LJFF += j;
            } else {
                LIZLLL += j;
            }
            if (LJIIIZ) {
                LJIIIZ = false;
                C0ITO.LIZ.LIZ().postDelayed(LJIIL, LIZ().LIZJ() * 60000);
            }
        }
    }
}
