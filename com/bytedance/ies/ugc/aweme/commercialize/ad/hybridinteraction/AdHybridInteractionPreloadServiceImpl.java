package com.bytedance.ies.ugc.aweme.commercialize.ad.hybridinteraction;

import X.C1532120prb;
import X.C1532150pre;
import X.C1544500qBZ;
import X.C1561480qcx;
import X.C1567480qmd;
import X.C1570200qr1;
import X.C1572920qvP;
import X.C1572940qvR;
import android.util.Pair;
import com.bytedance.common.utility.Logger;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.GeckoConfig;
import com.bytedance.geckox.listener.GeckoUpdateListener;
import com.bytedance.geckox.model.CheckRequestBodyModel;
import com.bytedance.geckox.model.LocalPackageModel;
import com.bytedance.geckox.model.UpdatePackage;
import com.bytedance.geckox.net.INetWork;
import com.bytedance.ies.android.base.runtime.depend.IThreadPoolExecutorDepend;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.commercialize.ad.hybridinteraction.AdHybridInteractionPreloadServiceImpl;
import com.bytedance.ies.ugc.aweme.commercialize.ad.hybridinteraction.api.IAdHybridInteractionPreloadService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.ugc.aweme.commercialize.model.feed.model.AdLynxContainerModel;
import com.ss.android.ugc.aweme.commercialize.model.feed.model.AdLynxGeckoInfo;
import com.ss.android.ugc.aweme.gecko.GeckoXNetImpl;
import com.ss.android.ugc.aweme.language.RegionHelper;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class AdHybridInteractionPreloadServiceImpl implements IAdHybridInteractionPreloadService {
    public static volatile AdHybridInteractionPreloadServiceImpl LIZIZ;
    public final HashMap<String, C1561480qcx> LIZ = new HashMap<>();

    public static AdHybridInteractionPreloadServiceImpl LIZJ() {
        if (LIZIZ == null) {
            synchronized (AdHybridInteractionPreloadServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new AdHybridInteractionPreloadServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.ad.hybridinteraction.api.IAdHybridInteractionPreloadService
    public final List<C1561480qcx> LIZ(List<String> list) {
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                C1561480qcx c1561480qcx = this.LIZ.get(it.next());
                if (c1561480qcx != null) {
                    arrayList.add(c1561480qcx);
                }
            }
            return arrayList;
        }
        return new ArrayList();
    }

    public final void LJ(long j, String str) {
        if (this.LIZ.containsKey(str)) {
            StringBuilder sb = StringBuilderCache.get();
            C1532150pre c1532150pre = C1532150pre.LJ;
            sb.append(c1532150pre.LJI().getAbsolutePath());
            sb.append('/');
            sb.append(c1532150pre.LIZ());
            sb.append('/');
            sb.append(str);
            sb.append('/');
            sb.append(j);
            sb.append("/res");
            String strRelease = StringBuilderCache.release(sb);
            C1561480qcx c1561480qcx = this.LIZ.get(str);
            if (c1561480qcx != null) {
                c1561480qcx.LIZJ = strRelease;
            }
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.ad.hybridinteraction.api.IAdHybridInteractionPreloadService
    public final void LIZIZ(List list, final C1572920qvP logModel) {
        AdLynxContainerModel adLynxContainerModelLIZIZ;
        List<AdLynxGeckoInfo> geckoInfoList;
        ExecutorService normalThreadExecutor;
        Intrinsics.checkNotNullParameter(logModel, "logModel");
        if (C1567480qmd.LIZIZ(list) != null && (adLynxContainerModelLIZIZ = C1567480qmd.LIZIZ(list)) != null && (geckoInfoList = adLynxContainerModelLIZIZ.getGeckoInfoList()) != null && !geckoInfoList.isEmpty()) {
            for (AdLynxGeckoInfo adLynxGeckoInfo : geckoInfoList) {
                String channel = adLynxGeckoInfo.getChannel();
                if (channel != null) {
                    this.LIZ.put(channel, new C1561480qcx(adLynxGeckoInfo.getCanvasType(), adLynxGeckoInfo.getChannel(), null));
                }
            }
            C1532150pre c1532150pre = C1532150pre.LJ;
            String strLIZ = c1532150pre.LIZ();
            Intrinsics.checkNotNull(strLIZ);
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            GeckoConfig.Builder builder = new GeckoConfig.Builder(appContextManager.getApplicationContext());
            String str = C1532120prb.LIZ;
            builder.host("gecko.zijieapi.com");
            appContextManager.getApplicationContext();
            builder.netStack((INetWork) new GeckoXNetImpl());
            builder.statisticMonitor(GeckoUtils.getStatisticMonitor());
            builder.needServerMonitor(GeckoUtils.isNeedServerMonitor());
            builder.appId(appContextManager.getAppId());
            builder.appVersion(appContextManager.getBussinessVersionName());
            builder.allLocalAccessKeys(strLIZ);
            builder.region(RegionHelper.LIZIZ());
            builder.accessKey(strLIZ);
            builder.deviceId(TeaAgent.getServerDeviceId());
            builder.resRootDir(c1532150pre.LJI());
            final GeckoClient geckoClientCreate = GeckoClient.create(builder.build());
            Intrinsics.checkNotNullExpressionValue(geckoClientCreate, "create(...)");
            final HashMap map = new HashMap();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(geckoInfoList, 10));
            Iterator<T> it = geckoInfoList.iterator();
            while (it.hasNext()) {
                arrayList.add(new CheckRequestBodyModel.TargetChannel(((AdLynxGeckoInfo) it.next()).getChannel()));
            }
            map.put(strLIZ, arrayList);
            C1570200qr1 c1570200qr1LIZ = C1572940qvR.LIZ(C1572920qvP.LIZ(logModel, "preload_start"));
            c1570200qr1LIZ.LJIILIIL.LIZJ("gecko", "preload_type");
            c1570200qr1LIZ.LIZIZ();
            final long jCurrentTimeMillis = System.currentTimeMillis();
            IThreadPoolExecutorDepend iThreadPoolExecutorDepend = C1544500qBZ.LJFF;
            if (iThreadPoolExecutorDepend != null && (normalThreadExecutor = iThreadPoolExecutorDepend.getNormalThreadExecutor()) != null) {
                normalThreadExecutor.execute(new Runnable() { // from class: X.0q5T
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        geckoClientCreate.checkUpdateMulti(map, new GeckoUpdateListener(this, logModel, jCurrentTimeMillis) { // from class: X.0q5S
                            public final C1572920qvP LIZ;
                            public final long LIZIZ;
                            public final /* synthetic */ AdHybridInteractionPreloadServiceImpl LIZJ;

                            @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                            public final void onUpdateFinish() {
                                super.onUpdateFinish();
                            }

                            @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                            public final void onUpdating(String str2) {
                                super.onUpdating(str2);
                            }

                            @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                            public final void onActivateSuccess(UpdatePackage updatePackage) {
                                String channel2;
                                super.onActivateSuccess(updatePackage);
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("onActivateSuccess:: updatePackage=");
                                if (updatePackage != null) {
                                    channel2 = updatePackage.getChannel();
                                } else {
                                    channel2 = null;
                                }
                                sb.append(channel2);
                                Logger.d("AdHybridInteractionPreloadService", StringBuilderCache.release(sb));
                            }

                            @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                            public final void onUpdateStart(UpdatePackage updatePackage) {
                                String channel2;
                                super.onUpdateStart(updatePackage);
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("onUpdateStart:: ");
                                if (updatePackage != null) {
                                    channel2 = updatePackage.getChannel();
                                } else {
                                    channel2 = null;
                                }
                                sb.append(channel2);
                                Logger.d("AdHybridInteractionPreloadService", StringBuilderCache.release(sb));
                            }

                            @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                            public final void onLocalNewestVersion(LocalPackageModel localPackageModel) {
                                String channel2;
                                long latestVersion;
                                super.onLocalNewestVersion(localPackageModel);
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("onLocalNewestVersion:: localPackage=");
                                String channel3 = null;
                                if (localPackageModel != null) {
                                    channel2 = localPackageModel.getChannel();
                                } else {
                                    channel2 = null;
                                }
                                sb.append(channel2);
                                Logger.d("AdHybridInteractionPreloadService", StringBuilderCache.release(sb));
                                AdHybridInteractionPreloadServiceImpl adHybridInteractionPreloadServiceImpl = this.LIZJ;
                                if (localPackageModel != null) {
                                    channel3 = localPackageModel.getChannel();
                                    latestVersion = localPackageModel.getLatestVersion();
                                } else {
                                    latestVersion = 0;
                                }
                                adHybridInteractionPreloadServiceImpl.LJ(latestVersion, channel3);
                                AdHybridInteractionPreloadServiceImpl adHybridInteractionPreloadServiceImpl2 = this.LIZJ;
                                C1572920qvP c1572920qvP = this.LIZ;
                                long jCurrentTimeMillis2 = System.currentTimeMillis() - this.LIZIZ;
                                adHybridInteractionPreloadServiceImpl2.getClass();
                                AdHybridInteractionPreloadServiceImpl.LIZLLL(c1572920qvP, true, null, null, jCurrentTimeMillis2);
                            }

                            @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                            public final void onCheckServerVersionSuccess(Map<String, List<Pair<String, Long>>> map2, Map<String, List<UpdatePackage>> map3) {
                                super.onCheckServerVersionSuccess(map2, map3);
                            }

                            @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                            public final void onActivateFail(UpdatePackage updatePackage, Throwable th) {
                                String message;
                                super.onActivateFail(updatePackage, th);
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("onActivateFail:: ");
                                if (th != null) {
                                    message = th.getMessage();
                                } else {
                                    message = null;
                                }
                                sb.append(message);
                                Logger.d("AdHybridInteractionPreloadService", StringBuilderCache.release(sb));
                            }

                            @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                            public final void onCheckServerVersionFail(Map<String, List<Pair<String, Long>>> map2, Throwable th) {
                                String message;
                                super.onCheckServerVersionFail(map2, th);
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("onCheckServerVersionFail:: ");
                                if (th != null) {
                                    message = th.getMessage();
                                } else {
                                    message = null;
                                }
                                sb.append(message);
                                Logger.d("AdHybridInteractionPreloadService", StringBuilderCache.release(sb));
                                AdHybridInteractionPreloadServiceImpl adHybridInteractionPreloadServiceImpl = this.LIZJ;
                                C1572920qvP c1572920qvP = this.LIZ;
                                long jCurrentTimeMillis2 = System.currentTimeMillis() - this.LIZIZ;
                                adHybridInteractionPreloadServiceImpl.getClass();
                                AdHybridInteractionPreloadServiceImpl.LIZLLL(c1572920qvP, false, 2921, "onCheckServerVersionFail", jCurrentTimeMillis2);
                            }

                            @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                            public final void onDownloadFail(UpdatePackage updatePackage, Throwable th) {
                                String message;
                                super.onDownloadFail(updatePackage, th);
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("onDownloadFail:: ");
                                if (th != null) {
                                    message = th.getMessage();
                                } else {
                                    message = null;
                                }
                                sb.append(message);
                                Logger.d("AdHybridInteractionPreloadService", StringBuilderCache.release(sb));
                            }

                            @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                            public final void onUpdateFailed(UpdatePackage updatePackage, Throwable th) {
                                String message;
                                super.onUpdateFailed(updatePackage, th);
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("onUpdateFailed:: ");
                                if (th != null) {
                                    message = th.getMessage();
                                } else {
                                    message = null;
                                }
                                sb.append(message);
                                Logger.d("AdHybridInteractionPreloadService", StringBuilderCache.release(sb));
                                AdHybridInteractionPreloadServiceImpl adHybridInteractionPreloadServiceImpl = this.LIZJ;
                                C1572920qvP c1572920qvP = this.LIZ;
                                long jCurrentTimeMillis2 = System.currentTimeMillis() - this.LIZIZ;
                                adHybridInteractionPreloadServiceImpl.getClass();
                                AdHybridInteractionPreloadServiceImpl.LIZLLL(c1572920qvP, false, 2921, "onUpdateFailed", jCurrentTimeMillis2);
                            }

                            @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                            public final void onUpdateSuccess(UpdatePackage updatePackage, long j) {
                                String channel2;
                                long version;
                                super.onUpdateSuccess(updatePackage, j);
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("onUpdateSuccess:: ");
                                String channel3 = null;
                                if (updatePackage != null) {
                                    channel2 = updatePackage.getChannel();
                                } else {
                                    channel2 = null;
                                }
                                sb.append(channel2);
                                Logger.d("AdHybridInteractionPreloadService", StringBuilderCache.release(sb));
                                AdHybridInteractionPreloadServiceImpl adHybridInteractionPreloadServiceImpl = this.LIZJ;
                                if (updatePackage != null) {
                                    channel3 = updatePackage.getChannel();
                                    version = updatePackage.getVersion();
                                } else {
                                    version = 0;
                                }
                                adHybridInteractionPreloadServiceImpl.LJ(version, channel3);
                                AdHybridInteractionPreloadServiceImpl adHybridInteractionPreloadServiceImpl2 = this.LIZJ;
                                C1572920qvP c1572920qvP = this.LIZ;
                                long jCurrentTimeMillis2 = System.currentTimeMillis() - this.LIZIZ;
                                adHybridInteractionPreloadServiceImpl2.getClass();
                                AdHybridInteractionPreloadServiceImpl.LIZLLL(c1572920qvP, true, null, null, jCurrentTimeMillis2);
                            }

                            {
                                Intrinsics.checkNotNullParameter(logModel, "logModel");
                                this.LIZ = logModel;
                                this.LIZIZ = j;
                            }
                        });
                    }
                });
            }
        }
    }

    public static void LIZLLL(C1572920qvP c1572920qvP, boolean z, Integer num, String str, long j) {
        C1570200qr1 c1570200qr1LIZ = C1572940qvR.LIZ(C1572920qvP.LIZ(c1572920qvP, "preload_result"));
        c1570200qr1LIZ.LJII = Integer.valueOf(!z ? 1 : 0);
        c1570200qr1LIZ.LJIIIIZZ = num;
        c1570200qr1LIZ.LJIIIZ = str;
        c1570200qr1LIZ.LJIIJ = Long.valueOf(j);
        c1570200qr1LIZ.LJIILIIL.LIZJ("gecko", "preload_type");
        c1570200qr1LIZ.LIZIZ();
    }
}
