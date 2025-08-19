package com.bytedance.android.shopping.store.tabkit.brandmall;

import X.AbstractC1633080sUR;
import X.C337620D5h;
import X.C603140NeP;
import X.C603170NeS;
import X.C603180NeT;
import X.C603190NeU;
import X.C603210NeW;
import X.C603240NeZ;
import X.C603490Ney;
import X.C680502eO;
import Y.AFunctionS447S0100000_14;
import android.net.Uri;
import com.bytedance.android.ec.core.hybrid.prefetch.NativePrefetchUtil;
import com.bytedance.android.ec.store.prefetch.PrefetchJobKey;
import com.bytedance.android.ec.store.prefetch.PrefetchScene;
import com.bytedance.android.shopping.store.tabkit.monitor.TabkitFirstFramePref;
import com.bytedance.android.shopping.store.tabkit.monitor.TabkitFramePref;
import com.bytedance.android.shopping.store.tabkit.router.TabKitRouterParams;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.ReplaySubject;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class TabkitPrefetch {
    public static final Map<String, Long> LIZ = new LinkedHashMap();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(83));

    public static void LIZLLL(String str) {
        C603190NeU c603190NeU;
        List<String> listLIZIZ;
        Map map = (Map) LIZIZ.getValue();
        if (map != null && (c603190NeU = (C603190NeU) map.get(str)) != null && (listLIZIZ = c603190NeU.LIZIZ()) != null) {
            for (String str2 : listLIZIZ) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                Map<String, Long> map2 = LIZ;
                if (jCurrentTimeMillis - C337620D5h.LJII((Long) ((LinkedHashMap) map2).get(str2)) > 90000) {
                    map2.put(str2, Long.valueOf(System.currentTimeMillis()));
                    C680502eO.LIZ(str2);
                }
            }
        }
    }

    public static TabkitPrefetchJobKey LIZJ(TabKitRouterParams routerParams, long j) {
        Observable<C603490Ney> observableFetchCustomTab;
        Observable<C603490Ney> observableSubscribeOn;
        ObservableSource map;
        Intrinsics.checkNotNullParameter(routerParams, "routerParams");
        String apiUrl = routerParams.getApiUrl();
        if (apiUrl == null) {
            return null;
        }
        ReplaySubject replaySubjectCreate = ReplaySubject.create();
        Intrinsics.checkNotNullExpressionValue(replaySubjectCreate, "create(...)");
        TabkitFirstFramePref tabkitFirstFramePrefLIZ = C603240NeZ.LIZ(j);
        if (tabkitFirstFramePrefLIZ != null) {
            TabkitFramePref.recordTime$default(tabkitFirstFramePrefLIZ, "t_request_start", null, 2, null);
        }
        TabKitApi.LIZ.getClass();
        TabKitApi tabKitApi = C603170NeS.LIZIZ;
        if (tabKitApi != null && (observableFetchCustomTab = tabKitApi.fetchCustomTab(apiUrl, C603180NeT.LIZ(routerParams))) != null && (observableSubscribeOn = observableFetchCustomTab.subscribeOn(Schedulers.io())) != null && (map = observableSubscribeOn.map(new AFunctionS447S0100000_14(new ALambdaS898S0100000_14(tabkitFirstFramePrefLIZ, 349), 9))) != null) {
            map.subscribe(replaySubjectCreate);
        }
        TabkitPrefetchJobKey tabkitPrefetchJobKey = new TabkitPrefetchJobKey();
        PrefetchScene scene = PrefetchScene.TABKIT;
        Intrinsics.checkNotNullParameter(scene, "scene");
        ConcurrentHashMap<PrefetchScene, ConcurrentHashMap<PrefetchJobKey<?>, AbstractC1633080sUR<?>>> concurrentHashMap = C603140NeP.LIZ;
        ConcurrentHashMap<PrefetchJobKey<?>, AbstractC1633080sUR<?>> concurrentHashMap2 = concurrentHashMap.get(scene);
        if (concurrentHashMap2 == null) {
            concurrentHashMap2 = new ConcurrentHashMap<>();
            concurrentHashMap.put(scene, concurrentHashMap2);
        }
        concurrentHashMap2.put(tabkitPrefetchJobKey, replaySubjectCreate);
        return tabkitPrefetchJobKey;
    }

    public static C603210NeW LIZ(String url, String str, JSONObject jSONObject, boolean z, boolean z2, boolean z3) {
        Object objCreateFailure;
        Set<String> setKeySet;
        boolean z4;
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            String queryParameter = Uri.parse(url).getQueryParameter("ec_request_id");
            if (queryParameter != null && queryParameter.length() != 0) {
                z4 = false;
            } else {
                z4 = true;
            }
            objCreateFailure = Boolean.valueOf(z4);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.tab1.bra.tab49", "shopre3", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Boolean bool = Boolean.TRUE;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = bool;
        }
        if (((Boolean) objCreateFailure).booleanValue()) {
            NativePrefetchUtil.INSTANCE.getClass();
            if (NativePrefetchUtil.LIZ(url, false, true)) {
                if (z) {
                    return new C603210NeW(NativePrefetchUtil.LJIIL(url, new JSONObject(), str, z2, z3, false, jSONObject), null);
                }
                HashMap mapLJIILL = NativePrefetchUtil.LJIILL(url, str, new JSONObject());
                StringBuilder sb = new StringBuilder(url);
                if (mapLJIILL != null && (setKeySet = mapLJIILL.keySet()) != null) {
                    for (String str2 : setKeySet) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append('&');
                        sb2.append(str2);
                        sb2.append('=');
                        sb2.append((String) mapLJIILL.get(str2));
                        sb.append(StringBuilderCache.release(sb2));
                    }
                }
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                return new C603210NeW(string, mapLJIILL);
            }
        }
        return new C603210NeW(url, null);
    }
}
