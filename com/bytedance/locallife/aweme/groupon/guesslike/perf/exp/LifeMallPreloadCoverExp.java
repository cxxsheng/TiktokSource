package com.bytedance.locallife.aweme.groupon.guesslike.perf.exp;

import O.O;
import X.C021T;
import X.C2227308hI;
import X.C422801dv;
import X.C423701e4;
import X.C969100bDV;
import X.C975320bNX;
import X.C982580bZF;
import X.C982600bZH;
import X.C996910bwM;
import android.graphics.Bitmap;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.locallife.aweme.groupon.guesslike.data.ditoprotocol.GuessLikeNode;
import com.bytedance.locallife.aweme.groupon.guesslike.perf.exp.LifeMallPreloadCoverExp;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.executors.UiThreadImmediateExecutorService;
import com.facebook.datasource.BaseDataSubscriber;
import com.facebook.datasource.DataSource;
import com.google.gson.JsonElement;
import com.google.gson.reflect.TypeToken;
import com.lynx.fresco.FrescoImagePrefetchHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.Logger;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class LifeMallPreloadCoverExp {
    public static final C969100bDV<LifeMallPreloadCoverExp> LIZJ = new C969100bDV<>(AFLambdaS381S0000000_23.get$arr$(94));
    public final String LIZ;
    public final Lazy LIZIZ;

    public final C982580bZF LIZIZ() {
        return (C982580bZF) this.LIZIZ.getValue();
    }

    public final boolean LIZ() {
        Integer numLIZ;
        C982580bZF c982580bZFLIZIZ = LIZIZ();
        if (c982580bZFLIZIZ == null || (numLIZ = c982580bZFLIZIZ.LIZ()) == null || numLIZ.intValue() != 1) {
            return false;
        }
        return true;
    }

    public LifeMallPreloadCoverExp(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = scene;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new Function0<C982580bZF>() { // from class: com.bytedance.locallife.aweme.groupon.guesslike.perf.exp.LifeMallPreloadCoverExp$config$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C982580bZF invoke() {
                C982580bZF c982580bZF;
                C422801dv c422801dv = C422801dv.LIZ;
                String str = this.this$0.LIZ;
                try {
                    C422801dv.LIZ.getClass();
                    Map<C423701e4, Object> map = C422801dv.LIZJ;
                    if (map.containsKey(new C423701e4(str, "life_mall_preload_cover_config"))) {
                        Object obj = ((LinkedHashMap) map).get(new C423701e4(str, "life_mall_preload_cover_config"));
                        if (!(obj instanceof C982580bZF)) {
                            obj = null;
                        }
                        return (C982580bZF) obj;
                    }
                    JsonElement jsonElementLIZ = C422801dv.LIZ(str, "life_mall_preload_cover_config");
                    if (jsonElementLIZ != null) {
                        Object objFromJson = C021T.LIZIZ().fromJson(jsonElementLIZ, new TypeToken<C982580bZF>() { // from class: X.01ea
                        }.getType());
                        if (!(objFromJson instanceof C982580bZF)) {
                            objFromJson = null;
                        }
                        c982580bZF = (C982580bZF) objFromJson;
                    } else {
                        c982580bZF = null;
                    }
                    map.put(new C423701e4(str, "life_mall_preload_cover_config"), c982580bZF);
                    return c982580bZF;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.gue.per1.exp1.LifeMallPreloadCoverExp$config$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    Object objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        Ensure.ensureNotReachHere(thM1869exceptionOrNullimpl);
                        return null;
                    }
                    throw new KotlinNothingValueException();
                }
            }
        });
    }

    public final boolean LJ(boolean z) {
        C982580bZF c982580bZFLIZIZ;
        Integer numLIZLLL;
        Integer numLIZLLL2;
        Integer numLIZLLL3;
        Integer numLIZLLL4;
        Integer numLIZLLL5;
        if (!LIZ() || ((c982580bZFLIZIZ = LIZIZ()) != null && (numLIZLLL5 = c982580bZFLIZIZ.LIZLLL()) != null && numLIZLLL5.intValue() == 0)) {
            return false;
        }
        if (z) {
            C982580bZF c982580bZFLIZIZ2 = LIZIZ();
            if (c982580bZFLIZIZ2 != null && (numLIZLLL4 = c982580bZFLIZIZ2.LIZLLL()) != null && numLIZLLL4.intValue() == 1) {
                return true;
            }
            C982580bZF c982580bZFLIZIZ3 = LIZIZ();
            if (c982580bZFLIZIZ3 != null && (numLIZLLL3 = c982580bZFLIZIZ3.LIZLLL()) != null && numLIZLLL3.intValue() == 3) {
                return true;
            }
        } else {
            C982580bZF c982580bZFLIZIZ4 = LIZIZ();
            if (c982580bZFLIZIZ4 != null && (numLIZLLL2 = c982580bZFLIZIZ4.LIZLLL()) != null && numLIZLLL2.intValue() == 2) {
                return true;
            }
            C982580bZF c982580bZFLIZIZ5 = LIZIZ();
            if (c982580bZFLIZIZ5 != null && (numLIZLLL = c982580bZFLIZIZ5.LIZLLL()) != null && numLIZLLL.intValue() == 3) {
                return true;
            }
        }
        return false;
    }

    public final void LIZLLL(List<? extends UrlModel> preloadCovers, boolean z) {
        List<String> urlList;
        C982580bZF c982580bZFLIZIZ;
        Integer numLIZIZ;
        String str;
        List<String> urlList2;
        Intrinsics.checkNotNullParameter(preloadCovers, "preloadCovers");
        for (UrlModel urlModel : preloadCovers) {
            try {
                if (!C996910bwM.LIZ(urlModel)) {
                    String str2 = null;
                    if (LJ(z)) {
                        if (urlModel == null || (urlList2 = urlModel.getUrlList()) == null) {
                            str = null;
                        } else {
                            str = urlList2.get(0);
                        }
                        DataSource<Void> dataSourcePrefetchImageToBitmapCache = FrescoImagePrefetchHelper.prefetchImageToBitmapCache(str, Bitmap.Config.ARGB_8888, null);
                        if (dataSourcePrefetchImageToBitmapCache != null) {
                            dataSourcePrefetchImageToBitmapCache.subscribe(new BaseDataSubscriber<Void>() { // from class: X.0bzQ
                                @Override // com.facebook.datasource.BaseDataSubscriber
                                public final void onNewResultImpl(DataSource<Void> dataSource) {
                                    C441201gt.LIZ("feed_cover_memory_preload", ProfileManager.VERSION, "");
                                }

                                @Override // com.facebook.datasource.BaseDataSubscriber
                                public final void onFailureImpl(DataSource<Void> dataSource) {
                                    String message;
                                    Throwable failureCause;
                                    if (dataSource == null || (failureCause = dataSource.getFailureCause()) == null || (message = failureCause.getMessage()) == null) {
                                        message = "";
                                    }
                                    C441201gt.LIZ("feed_cover_memory_preload", "0", message);
                                }
                            }, UiThreadImmediateExecutorService.getInstance());
                        }
                    } else if (z || (LIZ() && (c982580bZFLIZIZ = LIZIZ()) != null && (numLIZIZ = c982580bZFLIZIZ.LIZIZ()) != null && numLIZIZ.intValue() == 1)) {
                        new StringBuilder();
                        if (urlModel != null && (urlList = urlModel.getUrlList()) != null) {
                            str2 = urlList.get(0);
                        }
                        Logger.d("LifeMallPreloadCover", O.C("磁盘缓存，feed Lynx封面: ", str2));
                        Lighten.load(C2227308hI.LIZ(urlModel)).loadBitmap(new C982600bZH() { // from class: X.0bZG
                            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                            public final void onCompleted(Bitmap bitmap) {
                                C441201gt.LIZ("feed_cover_disk_preload", ProfileManager.VERSION, "");
                            }

                            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                            public final void onFailed(Throwable th) {
                                String message;
                                if (th == null || (message = th.getMessage()) == null) {
                                    message = "";
                                }
                                C441201gt.LIZ("feed_cover_disk_preload", "0", message);
                            }
                        });
                    }
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.gue.per1.exp1.lif15", "prelycov", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    public final void LIZJ(final C975320bNX c975320bNX, final boolean z, final boolean z2) {
        C982580bZF c982580bZFLIZIZ;
        Integer numLIZJ;
        if (c975320bNX == null) {
            return;
        }
        if (!z2 || ((c982580bZFLIZIZ = LIZIZ()) != null && (numLIZJ = c982580bZFLIZIZ.LIZJ()) != null && numLIZJ.intValue() == 1)) {
            ThreadPoolHelper.getDefaultExecutor().execute(new Runnable() { // from class: X.0bNV
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Collection<GuessLikeNode> collectionValues;
                    List<String> listLIZIZ;
                    List listTake;
                    System.currentTimeMillis();
                    ArrayList arrayList = new ArrayList();
                    if (z2) {
                        List listLIZIZ2 = C975310bNW.LIZIZ(c975320bNX);
                        if (listLIZIZ2 != null && (listTake = CollectionsKt___CollectionsKt.take(listLIZIZ2, 2)) != null) {
                            Iterator it = listTake.iterator();
                            while (it.hasNext()) {
                                arrayList.add(it.next());
                            }
                        }
                    } else {
                        Map<String, GuessLikeNode> mapLIZIZ = c975320bNX.LIZIZ();
                        if (mapLIZIZ != null && (collectionValues = mapLIZIZ.values()) != null) {
                            ArrayList arrayList2 = new ArrayList();
                            for (Object obj : collectionValues) {
                                if (((GuessLikeNode) obj).LJIIIZ()) {
                                    arrayList2.add(obj);
                                }
                            }
                            Iterator it2 = arrayList2.iterator();
                            while (it2.hasNext()) {
                                arrayList.add(it2.next());
                            }
                        }
                    }
                    LifeMallPreloadCoverExp lifeMallPreloadCoverExp = this;
                    boolean z3 = z;
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        GuessLikeNode guessLikeNode = (GuessLikeNode) it3.next();
                        C319570CXw c319570CXwLIZ = guessLikeNode.LIZ();
                        if (c319570CXwLIZ != null && (listLIZIZ = c319570CXwLIZ.LIZIZ()) != null) {
                            if (Intrinsics.areEqual(guessLikeNode.LJ(), "feed_lynx_card")) {
                                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZIZ, 10));
                                for (Object obj2 : listLIZIZ) {
                                    UrlModel urlModel = new UrlModel();
                                    urlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(obj2));
                                    arrayList3.add(urlModel);
                                }
                                lifeMallPreloadCoverExp.LIZLLL(arrayList3, z3);
                            } else {
                                for (String url : listLIZIZ) {
                                    if (C1009520cGh.LIZ(url)) {
                                        Intrinsics.checkNotNull(url);
                                        Intrinsics.checkNotNullParameter(url, "url");
                                        Lighten.load(url).LIZIZ();
                                    }
                                }
                            }
                        }
                    }
                }
            });
        }
    }
}
