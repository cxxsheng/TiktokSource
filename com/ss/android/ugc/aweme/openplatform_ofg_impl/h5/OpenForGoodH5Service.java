package com.ss.android.ugc.aweme.openplatform_ofg_impl.h5;

import X.C489201od;
import X.C656402aV;
import X.C656602aX;
import X.C656702aY;
import X.C657002ab;
import X.C703202i3;
import X.C703402i5;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ConfigurationCallbacks;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.openplatform_ofg_api.h5.IOpenForGoodH5Service;
import com.ss.android.ugc.aweme.openplatform_ofg_impl.h5.OpenForGoodH5Service;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class OpenForGoodH5Service implements IOpenForGoodH5Service, ConfigurationCallbacks {
    public static final C489201od f = new C489201od();
    public static volatile OpenForGoodH5Service g;
    public final TransmitHandler a;
    public boolean b;
    public Map<String, C489201od> c;
    public Map<String, C489201od> d;
    public Set<String> e;

    public static OpenForGoodH5Service LJFF() {
        if (g == null) {
            synchronized (OpenForGoodH5Service.class) {
                if (g == null) {
                    g = new OpenForGoodH5Service();
                }
            }
        }
        return g;
    }

    public OpenForGoodH5Service() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "OpenForGoodH5Service_<init>_mainHandler");
        this.a = transmitHandler;
        new ConcurrentHashMap();
    }

    @Override // com.ss.android.ugc.aweme.openplatform_ofg_api.h5.IOpenForGoodH5Service
    public final void LIZ() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        final Map[] mapArrLIZLLL = LIZLLL(C703202i3.LIZ.LIZ());
        final Set setLJ = LJ(C656402aV.LIZ());
        AsyncStackHandler.postAtFrontOfQueue(this.a, new Runnable() { // from class: X.02aW
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                OpenForGoodH5Service openForGoodH5Service = this.a;
                Map<String, C489201od>[] mapArr = mapArrLIZLLL;
                Map<String, C489201od> map = mapArr[0];
                Map<String, C489201od> map2 = mapArr[1];
                Set<String> set = setLJ;
                if (!openForGoodH5Service.b) {
                    SettingsManager.getInstance().registerConfigurationCallbacks(openForGoodH5Service);
                    openForGoodH5Service.LJI(map, map2, set);
                    openForGoodH5Service.b = true;
                }
            }
        });
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preload domain config, duration: ");
        sb.append(SystemClock.uptimeMillis() - jUptimeMillis);
        C703402i5.LIZJ("OpenForGoodH5Service", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.ies.abmock.ConfigurationCallbacks
    public final void onChanged() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        Map<String, C489201od>[] mapArrLIZLLL = LIZLLL(C703202i3.LIZ.LIZ());
        LJI(mapArrLIZLLL[0], mapArrLIZLLL[1], LJ(C656402aV.LIZ()));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("on settings changed, update config, duration: ");
        sb.append(SystemClock.uptimeMillis() - jUptimeMillis);
        C703402i5.LIZJ("OpenForGoodH5Service", StringBuilderCache.release(sb));
    }

    public static Map[] LIZLLL(C656602aX c656602aX) {
        JsonObject jsonObjectLIZ;
        JsonObject jsonObjectLIZIZ;
        Map[] mapArr = new Map[2];
        int i = 0;
        while (true) {
            jsonObjectLIZ = null;
            if (i >= 2) {
                break;
            }
            mapArr[i] = null;
            i++;
        }
        if (c656602aX != null) {
            jsonObjectLIZIZ = c656602aX.LIZIZ();
        } else {
            jsonObjectLIZIZ = null;
        }
        mapArr[0] = LIZJ(jsonObjectLIZIZ);
        if (c656602aX != null) {
            jsonObjectLIZ = c656602aX.LIZ();
        }
        mapArr[1] = LIZJ(jsonObjectLIZ);
        return mapArr;
    }

    public static Set LJ(C656702aY c656702aY) {
        C657002ab[] c657002abArrLIZIZ;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (c656702aY != null && (c657002abArrLIZIZ = c656702aY.LIZIZ()) != null) {
            for (C657002ab c657002ab : c657002abArrLIZIZ) {
                String[] strArrLIZJ = c657002ab.LIZJ();
                if (strArrLIZJ != null && strArrLIZJ.length != 0) {
                    CollectionsKt__MutableCollectionsKt.addAll(linkedHashSet, strArrLIZJ);
                }
            }
        }
        return linkedHashSet;
    }

    public static Map LIZJ(JsonObject jsonObject) {
        Set<Map.Entry<String, JsonElement>> setEntrySet;
        Object objCreateFailure;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (jsonObject != null && (setEntrySet = jsonObject.entrySet()) != null) {
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Object key = entry.getKey();
                Object obj = null;
                try {
                    JsonObject asJsonObject = ((JsonElement) entry.getValue()).getAsJsonObject();
                    if (asJsonObject.size() != 0) {
                        objCreateFailure = (C489201od) GsonUtil.getGson().fromJson((JsonElement) asJsonObject, C489201od.class);
                    } else {
                        objCreateFailure = null;
                    }
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ope5.h5.ope117", "bufirpar11domconma", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (!Result.m1872isFailureimpl(objCreateFailure)) {
                    obj = objCreateFailure;
                }
                if (obj == null) {
                    obj = f;
                }
                linkedHashMap.put(key, obj);
            }
        }
        return linkedHashMap;
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x00e5, code lost:
    
        r5 = "";
     */
    @Override // com.ss.android.ugc.aweme.openplatform_ofg_api.h5.IOpenForGoodH5Service
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LIZIZ(final java.lang.String r16) {
        /*
            Method dump skipped, instructions count: 246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.openplatform_ofg_impl.h5.OpenForGoodH5Service.LIZIZ(java.lang.String):int");
    }

    public final void LJI(Map<String, C489201od> map, Map<String, C489201od> map2, Set<String> set) {
        if (!Intrinsics.areEqual(this.c, map)) {
            this.c = map;
        }
        if (!Intrinsics.areEqual(this.d, map2)) {
            this.d = map2;
        }
        if (!Intrinsics.areEqual(this.e, set)) {
            this.e = set;
        }
    }
}
