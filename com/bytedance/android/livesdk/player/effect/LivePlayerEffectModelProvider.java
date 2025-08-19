package com.bytedance.android.livesdk.player.effect;

import X.C908240ZdL;
import X.C908250ZdM;
import X.C908270ZdO;
import Y.AConsumerS109S0100000_22;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.player.effect.LivePlayerEffectModelProvider;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.DownloadableModelSupport;
import com.ss.android.ugc.effectmanager.DownloadableModelSupportResourceFinder;
import com.ss.android.ugc.effectmanager.IFetchResourceListener;
import io.reactivex.Observable;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LivePlayerEffectModelProvider {
    public static boolean LIZIZ;
    public static final LivePlayerEffectModelProvider LIZ = new LivePlayerEffectModelProvider();
    public static final ConcurrentHashMap<String, C908270ZdO> LIZJ = new ConcurrentHashMap<>();

    public final void LIZIZ() {
        List<String> listLIZJ;
        C908250ZdM value = C908240ZdL.LIZ.getValue();
        if (value.LIZIZ() && value.LIZ() > 0 && (listLIZJ = value.LIZJ()) != null && (!listLIZJ.isEmpty())) {
            Observable.just(value.LIZJ()).delay(value.LIZ(), TimeUnit.MILLISECONDS).subscribe(new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(122), 114));
        }
    }

    public static void LIZJ(List list) {
        int i;
        for (Object obj : list) {
            Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
            String str = (String) obj;
            String strFindResourceUri = DownloadableModelSupportResourceFinder.findResourceUri(null, str);
            if (!Intrinsics.areEqual(strFindResourceUri, "asset://md5_error") && !Intrinsics.areEqual(strFindResourceUri, "asset://not_found")) {
                i = 1;
            } else {
                i = 0;
            }
            String path = URI.create(strFindResourceUri).getPath();
            ConcurrentHashMap<String, C908270ZdO> concurrentHashMap = LIZJ;
            C908270ZdO c908270ZdO = concurrentHashMap.get(str);
            if (c908270ZdO == null) {
                Intrinsics.checkNotNull(path);
                c908270ZdO = new C908270ZdO(i, path);
            } else {
                c908270ZdO.LIZ = i;
                Intrinsics.checkNotNull(path);
                Intrinsics.checkNotNullParameter(path, "<set-?>");
                c908270ZdO.LIZIZ = path;
                c908270ZdO.LIZJ++;
            }
            concurrentHashMap.put(str, c908270ZdO);
            ALogger.i("LivePlayerEffectModelProvider", "fetch result:" + c908270ZdO);
        }
    }

    public static void LIZ(String str, List list) {
        C908270ZdO c908270ZdO;
        C908270ZdO c908270ZdO2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchModels request ");
        sb.append(str);
        sb.append(' ');
        sb.append(list);
        ALogger.i("LivePlayerEffectModelProvider", StringBuilderCache.release(sb));
        if (!LIZIZ) {
            final ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                ConcurrentHashMap<String, C908270ZdO> concurrentHashMap = LIZJ;
                if (!concurrentHashMap.containsKey(obj) || ((c908270ZdO = concurrentHashMap.get(obj)) != null && c908270ZdO.LIZ == 0 && ((c908270ZdO2 = concurrentHashMap.get(obj)) == null || c908270ZdO2.LIZJ < 3))) {
                    arrayList.add(obj);
                }
            }
            if (!arrayList.isEmpty()) {
                if (DownloadableModelSupport.isInitialized()) {
                    DownloadableModelSupport downloadableModelSupport = DownloadableModelSupport.getInstance();
                    if (downloadableModelSupport != null) {
                        LIZIZ = true;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("fetchModels begin ");
                        sb2.append(list);
                        ALogger.i("LivePlayerEffectModelProvider", StringBuilderCache.release(sb2));
                        downloadableModelSupport.fetchResourcesByRequirementsAndModelNames(new String[]{""}, MapsKt__MapsJVMKt.mapOf(new Pair("models", arrayList)), new IFetchResourceListener() { // from class: X.0ZdP
                            @Override // com.ss.android.ugc.effectmanager.IFetchResourceListener
                            public final void onSuccess(long j) {
                                ALogger.i("LivePlayerEffectModelProvider", "fetchModelsSuccess");
                                LivePlayerEffectModelProvider.LIZJ(arrayList);
                                LivePlayerEffectModelProvider.LIZIZ = false;
                            }

                            @Override // com.ss.android.ugc.effectmanager.IFetchResourceListener
                            public final void onFailure(Exception exception) {
                                Intrinsics.checkNotNullParameter(exception, "exception");
                                ALogger.i("LivePlayerEffectModelProvider", "fetchModelsFailed");
                                LivePlayerEffectModelProvider.LIZJ(arrayList);
                                LivePlayerEffectModelProvider.LIZIZ = false;
                            }
                        });
                        return;
                    }
                    return;
                }
                ALogger.i("LivePlayerEffectModelProvider", "not initialize");
            }
        }
    }
}
