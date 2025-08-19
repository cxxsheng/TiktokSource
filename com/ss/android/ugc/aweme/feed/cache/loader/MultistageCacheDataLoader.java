package com.ss.android.ugc.aweme.feed.cache.loader;

import O.O;
import X.C1022820cc9;
import X.C1240410iH6;
import X.C1972707hK;
import X.C20224513y4;
import X.C503130JhU;
import X.C793202wZ;
import X.C882420Ycn;
import X.InterfaceC1240020iGT;
import X.InterfaceC1240210iGm;
import X.InterfaceC1240340iGz;
import X.InterfaceC1240360iH1;
import X.InterfaceC1240400iH5;
import X.InterfaceC1240420iH7;
import X.InterfaceC1240460iHB;
import X.InterfaceC794202wj;
import X.InterfaceC794302wk;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.dislike.filter.auto.FeedCacheFromNetFeedFilter;
import com.ss.android.ugc.aweme.experiment.FeedCacheTimeoutPortraitExp;
import com.ss.android.ugc.aweme.feed.cache.evaluator.CacheEvaluator;
import com.ss.android.ugc.aweme.feed.cache.experiment.FeedCacheConfigItem;
import com.ss.android.ugc.aweme.feed.cache.experiment.FeedCacheLoadMoreConfig;
import com.ss.android.ugc.aweme.feed.cache.experiment.FeedCacheLoadMoreExp;
import com.ss.android.ugc.aweme.feed.cache.experiment.FeedCacheRefactorAB;
import com.ss.android.ugc.aweme.feed.cache.experiment.FeedCacheSyncTimeoutAB;
import com.ss.android.ugc.aweme.feed.cache.experiment.FeedMultistageConfig;
import com.ss.android.ugc.aweme.feed.cache.info.FeedCacheInfoExt;
import com.ss.android.ugc.aweme.feed.cache.loader.store.DataDepository$extraRepo$2;
import com.ss.android.ugc.aweme.feed.cache.loader.store.DataDepository$requestIdRepo$2;
import com.ss.android.ugc.aweme.feed.cache.loader.store.FeedCacheDataMaintainer;
import com.ss.android.ugc.aweme.feed.cache.loader.store.inspector.CombineDataInspector;
import com.ss.android.ugc.aweme.feed.cache.loader.store.inspector.MDLDownloadRecorder;
import com.ss.android.ugc.aweme.feed.cache.loader.store.provider.FeedCacheProvider;
import com.ss.android.ugc.aweme.feed.cache.loader.store.provider.FollowDataProvider;
import com.ss.android.ugc.aweme.feed.cache.loader.store.provider.ProviderDataChannel;
import com.ss.android.ugc.aweme.feed.cache.loader.store.provider.RestoreDataProvider;
import com.ss.android.ugc.aweme.feed.cache.loader.store.provider.UnreadCacheProvider;
import com.ss.android.ugc.aweme.feed.cache.loader.store.provider.UnreadCacheProviderV2;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.feedinsert.OfflineModeDataProvider;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.feedinsert.OfflineModeInsertToRecommend;
import com.ss.android.ugc.aweme.feed.experiment.FeedCacheLogPbUploadExp;
import com.ss.android.ugc.aweme.feed.experiment.FeedRestoreConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.UnconsumedFeedCacheMultiFeedsConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.UnreadCacheChooseFirst;
import com.ss.android.ugc.aweme.feed.plato.business.experience.cache.FirstUnreadFeedHolder;
import com.ss.android.ugc.aweme.feed.plato.business.experience.restore.bean.RestoreScene;
import com.ss.android.ugc.aweme.feed.plato.business.experience.restore.impl.RecommendFeedRestoreService;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.aweme.utils.Logger;
import com.ss.android.ugc.aweme.utils.PlaytimeEvaluatorHelper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS385S0000000_27;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class MultistageCacheDataLoader implements InterfaceC1240460iHB {
    public final List<InterfaceC1240400iH5> LIZ;
    public final List<InterfaceC1240420iH7> LIZIZ;
    public final List<InterfaceC1240400iH5> LIZJ;
    public final Map<String, ProviderDataChannel> LIZLLL = new LinkedHashMap();
    public final C503130JhU LJ;
    public volatile InterfaceC1240400iH5 LJFF;
    public volatile String LJI;
    public volatile long LJII;
    public volatile String LJIIIIZZ;
    public final AtomicInteger LJIIIZ;

    @Override // X.InterfaceC1240460iHB
    public final void LJIIJJI() {
    }

    @Override // X.InterfaceC1240460iHB
    public final String LJII() {
        return this.LJIIIIZZ;
    }

    @Override // X.InterfaceC1240460iHB
    public final String LJIIIIZZ() {
        return LJIILL();
    }

    @Override // X.InterfaceC1240460iHB
    public final List<String> LIZ() {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            arrayList.addAll(((InterfaceC1240420iH7) it.next()).LIZ());
        }
        return arrayList;
    }

    @Override // X.InterfaceC1240460iHB
    public final void LIZIZ() {
        Iterator<T> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            ((InterfaceC1240420iH7) it.next()).LIZIZ();
        }
    }

    @Override // X.InterfaceC1240460iHB
    public final void LIZJ() {
        Iterator<T> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            ((InterfaceC1240420iH7) it.next()).LIZJ();
        }
    }

    @Override // X.InterfaceC1240460iHB
    public final void LJJJJLL() {
        C503130JhU c503130JhU = this.LJ;
        Object objLIZIZ = c503130JhU.LIZIZ(2);
        synchronized (objLIZIZ) {
            synchronized (c503130JhU) {
                c503130JhU.LIZ = 2 | c503130JhU.LIZ;
            }
            objLIZIZ.notifyAll();
        }
    }

    @Override // X.InterfaceC1240460iHB
    public final boolean LIZLLL() {
        List<InterfaceC1240400iH5> list = this.LIZ;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<InterfaceC1240400iH5> it = list.iterator();
            while (it.hasNext()) {
                if (it.next().LIZLLL()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // X.InterfaceC1240460iHB
    public final void LJIIIZ() {
        if (!this.LJIIIZ.compareAndSet(0, this.LIZIZ.size())) {
            return;
        }
        Iterator<T> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            ((InterfaceC1240420iH7) it.next()).LIZLLL(new ALambdaS858S0100000_27(this, 142));
        }
    }

    public final FeedItemList LJIILIIL() {
        Object next;
        int size;
        List<String> listLJIIJJI;
        int iIntValue = ((Number) FeedCacheLoadMoreExp.LIZ.getValue()).intValue() % 10;
        FeedItemList feedItemListLJIIJ = null;
        if (iIntValue > 0) {
            Iterator it = ((ArrayList) this.LIZJ).iterator();
            int i = 0;
            while (it.hasNext()) {
                InterfaceC1240400iH5 interfaceC1240400iH5 = (InterfaceC1240400iH5) it.next();
                if ((interfaceC1240400iH5 instanceof InterfaceC1240360iH1) && (listLJIIJJI = ((InterfaceC1240360iH1) interfaceC1240400iH5).LJIIJJI()) != null) {
                    size = listLJIIJJI.size();
                } else {
                    size = 0;
                }
                i += size;
            }
            if (i <= iIntValue) {
                return null;
            }
        }
        Iterator it2 = ((ArrayList) this.LIZJ).iterator();
        String strLJIIL = null;
        while (true) {
            if (it2.hasNext()) {
                next = it2.next();
                strLJIIL = ((InterfaceC1240400iH5) next).LJIIL();
                if (strLJIIL != null) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        InterfaceC1240400iH5 interfaceC1240400iH52 = (InterfaceC1240400iH5) next;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadMore: ");
        sb.append(strLJIIL);
        StringBuilderCache.release(sb);
        if (interfaceC1240400iH52 != null) {
            feedItemListLJIIJ = interfaceC1240400iH52.LJIIJ(strLJIIL);
        }
        LJIILJJIL(feedItemListLJIIJ, interfaceC1240400iH52);
        return feedItemListLJIIJ;
    }

    public final String LJIILL() {
        InterfaceC1240400iH5 next;
        if (this.LJII > 0 && SystemClock.uptimeMillis() - this.LJII < 20000) {
            return this.LJI;
        }
        this.LJII = SystemClock.uptimeMillis();
        Iterator<InterfaceC1240400iH5> it = this.LIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                this.LJI = next.LJIIL();
                if (this.LJI != null) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        this.LJFF = next;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("peekCacheOnce: ");
        sb.append(this.LJI);
        StringBuilderCache.release(sb);
        return this.LJI;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v6, types: [X.0iGu] */
    /* JADX WARN: Type inference failed for: r6v0, types: [X.02i2] */
    public MultistageCacheDataLoader() {
        ArrayList arrayList;
        InterfaceC1240360iH1 unreadCacheProvider;
        Object objCreateFailure;
        FollowDataProvider followDataProvider;
        InterfaceC1240400iH5 interfaceC1240400iH5;
        long jLIZ;
        ?? r6 = new InterfaceC1240340iGz(new CombineDataInspector()) { // from class: X.02i2
            public final C02AJ LIZ;
            public final Lazy LIZIZ;
            public final Lazy LIZJ;
            public final Gson LIZLLL;

            @Override // X.InterfaceC1240340iGz
            public final String LIZ(String str) {
                if (str == null) {
                    return null;
                }
                return ((Keva) this.LIZIZ.getValue()).getString(str, null);
            }

            {
                Intrinsics.checkNotNullParameter(dataInspector, "dataInspector");
                this.LIZ = dataInspector;
                this.LIZIZ = LazyKt__LazyJVMKt.lazy((DataDepository$requestIdRepo$2) new Function0<Keva>() { // from class: com.ss.android.ugc.aweme.feed.cache.loader.store.DataDepository$requestIdRepo$2
                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Keva invoke() {
                        return Keva.getRepo("feed_cache_request_id");
                    }
                });
                this.LIZJ = LazyKt__LazyJVMKt.lazy((DataDepository$extraRepo$2) new Function0<Keva>() { // from class: com.ss.android.ugc.aweme.feed.cache.loader.store.DataDepository$extraRepo$2
                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Keva invoke() {
                        return Keva.getRepo("feed_cache_extra_repo");
                    }
                });
                this.LIZLLL = new Gson();
            }

            /* JADX WARN: Removed duplicated region for block: B:12:0x0038  */
            /* JADX WARN: Removed duplicated region for block: B:17:0x0053  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public static java.lang.String LIZLLL(boolean r6) {
                /*
                    com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
                    android.content.Context r0 = r0.getApplicationContext()
                    java.io.File r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(r0)
                    java.lang.String r3 = r0.getAbsolutePath()
                    r5 = 0
                    if (r3 != 0) goto L12
                    return r5
                L12:
                    java.lang.StringBuilder r0 = new java.lang.StringBuilder
                    r0.<init>()
                    java.lang.String r2 = java.io.File.separator
                    java.lang.String r1 = "feedCache"
                    java.lang.String r0 = "items"
                    java.lang.String r2 = O.O.C(r3, r2, r1, r2, r0)
                    java.io.File r1 = new java.io.File
                    r1.<init>(r2)
                    boolean r0 = r1.exists()     // Catch: java.lang.Throwable -> L3a
                    if (r0 != 0) goto L34
                    if (r6 == 0) goto L38
                    boolean r0 = r1.mkdirs()     // Catch: java.lang.Throwable -> L3a
                    if (r0 == 0) goto L38
                L34:
                    kotlin.Result.m1866constructorimpl(r2)     // Catch: java.lang.Throwable -> L3a
                    goto L4d
                L38:
                    r2 = r5
                    goto L34
                L3a:
                    r4 = move-exception
                    java.lang.String r3 = "c.s.a.u.aw.f.ca.loa.sto.dat8"
                    java.lang.String r2 = "gcaitdirpat"
                    java.lang.String r1 = "java/lang/Throwable"
                    java.lang.String r0 = "1"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                    java.lang.Object r2 = kotlin.ResultKt.createFailure(r4)
                    kotlin.Result.m1866constructorimpl(r2)
                L4d:
                    boolean r0 = kotlin.Result.m1872isFailureimpl(r2)
                    if (r0 != 0) goto L54
                    r5 = r2
                L54:
                    java.lang.String r5 = (java.lang.String) r5
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C703102i2.LIZLLL(boolean):java.lang.String");
            }

            @Override // X.InterfaceC1240340iGz
            public final Map<String, Object> LIZJ(String str) {
                String string;
                Object objCreateFailure2;
                Object obj = null;
                if (str == null || (string = ((Keva) this.LIZJ.getValue()).getString(str, null)) == null) {
                    return null;
                }
                try {
                    objCreateFailure2 = (Map) this.LIZLLL.fromJson(string, new TypeToken<Map<String, ? extends Object>>() { // from class: X.01Th
                    }.getType());
                    Result.m1866constructorimpl(objCreateFailure2);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ca.loa.sto.dat8", "finex", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure2 = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure2);
                }
                if (!Result.m1872isFailureimpl(objCreateFailure2)) {
                    obj = objCreateFailure2;
                }
                return (Map) obj;
            }

            @Override // X.InterfaceC1240340iGz
            public final Aweme LJFF(String str) {
                FileInputStream fileInputStream;
                String strLIZLLL = LIZLLL(false);
                if (strLIZLLL == null) {
                    return null;
                }
                new StringBuilder();
                File file = new File(O.C(strLIZLLL, File.separator, str, ".pb"));
                if (file.exists()) {
                    try {
                        fileInputStream = new FileInputStream(file);
                        try {
                            Aweme awemeDecode = Aweme.ADAPTER.decode(fileInputStream);
                            if (awemeDecode != null) {
                                return awemeDecode;
                            }
                        } catch (Throwable th) {
                            th = th;
                            try {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ca.loa.sto.dat8", "obtd", "java/lang/Throwable", ProfileManager.VERSION);
                                return null;
                            } finally {
                                FileUtils.LIZIZ(fileInputStream);
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        fileInputStream = null;
                    }
                }
                return null;
            }

            @Override // X.InterfaceC1240210iGm
            public final void LJIIIIZZ(List<String> keepRosters) {
                File[] fileArrListFiles;
                File[] fileArrListFiles2;
                Intrinsics.checkNotNullParameter(keepRosters, "keepRosters");
                try {
                    Keva keva = (Keva) this.LIZIZ.getValue();
                    Intrinsics.checkNotNullExpressionValue(keva, "<get-requestIdRepo>(...)");
                    LIZIZ(keva, keepRosters);
                    Keva keva2 = (Keva) this.LIZJ.getValue();
                    Intrinsics.checkNotNullExpressionValue(keva2, "<get-extraRepo>(...)");
                    LIZIZ(keva2, keepRosters);
                    String strLIZLLL = LIZLLL(false);
                    if (strLIZLLL != null) {
                        File file = new File(strLIZLLL);
                        if (file.exists() && (fileArrListFiles2 = file.listFiles()) != null) {
                            for (File file2 : fileArrListFiles2) {
                                String name = file2.getName();
                                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                                if (!((ArrayList) keepRosters).contains(StringsKt__StringsJVMKt.replace$default(name, ".pb", "", false, 4, (Object) null))) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                                }
                            }
                        }
                    }
                    String absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(AppContextManager.INSTANCE.getApplicationContext()).getAbsolutePath();
                    if (absolutePath == null) {
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(absolutePath);
                    sb.append(File.separator);
                    sb.append("feedCache");
                    File file3 = new File(StringBuilderCache.release(sb));
                    if (file3.exists() && (fileArrListFiles = file3.listFiles()) != null) {
                        for (File file4 : fileArrListFiles) {
                            if (!((ArrayList) keepRosters).contains(file4.getName()) && !file4.isDirectory()) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file4);
                            }
                        }
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ca.loa.sto.dat8", "cleal", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }

            @Override // X.InterfaceC1240340iGz
            public final boolean LJII(String str, boolean z) {
                String strLIZLLL = LIZLLL(false);
                if (strLIZLLL == null) {
                    return false;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strLIZLLL);
                sb.append(File.separator);
                sb.append(str);
                sb.append(".pb");
                if (!new File(StringBuilderCache.release(sb)).exists()) {
                    return false;
                }
                if (!z && !this.LIZ.LIZ(str)) {
                    return false;
                }
                return true;
            }

            public static void LIZIZ(Keva keva, List list) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    String string = keva.getString(str, null);
                    if (string != null) {
                        linkedHashMap.put(str, string);
                    }
                }
                keva.clear();
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    keva.storeString((String) entry.getKey(), (String) entry.getValue());
                }
            }

            @Override // X.InterfaceC1240340iGz
            public final void LJI(String str, Aweme aweme, Map map) throws IOException {
                FileOutputStream fileOutputStream;
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                String strLIZLLL = LIZLLL(true);
                if (strLIZLLL == null) {
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strLIZLLL);
                sb.append(File.separator);
                String aid = aweme.getAid();
                Intrinsics.checkNotNull(aid);
                sb.append(aid);
                sb.append(".temp");
                File file = new File(StringBuilderCache.release(sb));
                if (!file.exists()) {
                    try {
                        file.createNewFile();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ca.loa.fee98", "cfi", "java/lang/Exception", ProfileManager.VERSION);
                        return;
                    }
                }
                try {
                    fileOutputStream = new FileOutputStream(file);
                    try {
                        Aweme.ADAPTER.encode((OutputStream) fileOutputStream, (FileOutputStream) aweme);
                        ((Keva) this.LIZIZ.getValue()).storeString(aweme.getAid(), str);
                        if (map != null) {
                            ((Keva) this.LIZJ.getValue()).storeString(aweme.getAid(), this.LIZLLL.toJson(map));
                        }
                        String absolutePath = file.getAbsolutePath();
                        StringBuilder sb2 = StringBuilderCache.get();
                        Intrinsics.checkNotNull(absolutePath);
                        String strSubstring = absolutePath.substring(0, absolutePath.length() - 4);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        sb2.append(strSubstring);
                        sb2.append("pb");
                        FileHelper.LJIL(absolutePath, StringBuilderCache.release(sb2));
                    } catch (Throwable th) {
                        th = th;
                        try {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ca.loa.sto.dat8", "war5", "java/lang/Throwable", ProfileManager.VERSION);
                        } finally {
                            FileUtils.LIZIZ(fileOutputStream);
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream = null;
                }
            }
        };
        ((Number) FeedCacheRefactorAB.LIZ.getValue()).intValue();
        FeedMultistageConfig feedMultistageConfig = C1240410iH6.LIZ;
        FeedMultistageConfig feedMultistageConfig2 = C1240410iH6.LIZIZ;
        List<FeedCacheConfigItem> configs = (feedMultistageConfig2 == null ? C1240410iH6.LIZ : feedMultistageConfig2).getConfigs();
        if (configs != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(configs, 10));
            int i = 0;
            for (Object obj : configs) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                FeedCacheConfigItem feedCacheConfigItem = (FeedCacheConfigItem) obj;
                String depName = feedCacheConfigItem.getDepName();
                int maxSize = feedCacheConfigItem.getMaxSize();
                Lazy lazy = FeedCacheSyncTimeoutAB.LIZ;
                long expireTime = feedCacheConfigItem.getExpireTime();
                if (!((Boolean) FeedCacheSyncTimeoutAB.LIZ.getValue()).booleanValue()) {
                    jLIZ = FeedCacheTimeoutPortraitExp.LIZ(expireTime);
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("sync timeout: ");
                    sb.append(expireTime);
                    sb.append("  ");
                    Lazy lazy2 = FeedCacheSyncTimeoutAB.LIZIZ;
                    sb.append(((Number) lazy2.getValue()).longValue());
                    StringBuilderCache.release(sb);
                    Lazy lazy3 = FeedCacheTimeoutPortraitExp.LIZ;
                    jLIZ = FeedCacheTimeoutPortraitExp.LIZ(RangesKt___RangesKt.coerceAtLeast(expireTime, ((Number) lazy2.getValue()).longValue()));
                }
                final FeedCacheProvider feedCacheProvider = new FeedCacheProvider(depName, maxSize, jLIZ, feedCacheConfigItem.getProvider(), r6);
                ((ArrayList) FeedCacheInfoExt.LIZIZ).add(new InterfaceC794202wj() { // from class: X.03CX
                    @Override // X.InterfaceC794202wj
                    public final List<C03B8> LIZ() {
                        String[] strArrLIZJ = feedCacheProvider.LIZJ();
                        if (strArrLIZJ != null) {
                            ArrayList arrayList2 = new ArrayList(strArrLIZJ.length);
                            for (String str : strArrLIZJ) {
                                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null);
                                arrayList2.add(new C03B8((String) listSplit$default.get(0), Long.parseLong((String) listSplit$default.get(1)), null));
                            }
                            return arrayList2;
                        }
                        return CollectionsKt__CollectionsKt.emptyList();
                    }
                });
                List<InterfaceC1240360iH1> list = UnconsumedVideoDownloader.LIZ;
                ((ArrayList) UnconsumedVideoDownloader.LIZ).add(feedCacheProvider);
                ((ArrayList) FeedCacheFromNetFeedFilter.LIZ).add(new InterfaceC794302wk(feedCacheProvider) { // from class: X.0iGy
                    public final InterfaceC1240020iGT LIZ;

                    @Override // X.InterfaceC794302wk
                    public final List<Aweme> LIZ() {
                        return this.LIZ.LLIIII();
                    }

                    {
                        Intrinsics.checkNotNullParameter(feedCacheProvider, "distributor");
                        this.LIZ = feedCacheProvider;
                    }
                });
                arrayList.add(feedCacheProvider);
                i = i2;
            }
        } else {
            arrayList = null;
        }
        ArrayList arrayList2 = new ArrayList();
        if (arrayList != null) {
            arrayList2.addAll(arrayList);
        }
        if (UnconsumedFeedCacheMultiFeedsConfig.LIZJ) {
            final UnreadCacheProvider unreadCacheProvider2 = new UnreadCacheProvider();
            final UnreadCacheProviderV2 unreadCacheProviderV2 = new UnreadCacheProviderV2();
            unreadCacheProvider = new InterfaceC1240360iH1(unreadCacheProvider2, unreadCacheProviderV2) { // from class: X.0iH4
                public final InterfaceC1240360iH1 LIZ;
                public final InterfaceC1240360iH1 LIZIZ;
                public final Set<String> LIZJ;

                @Override // X.InterfaceC1240400iH5
                public final void LJIILIIL(String str) {
                }

                @Override // X.InterfaceC1240400iH5
                public final String LIZIZ() {
                    return this.LIZIZ.LIZIZ();
                }

                @Override // X.InterfaceC1240400iH5
                public final ProviderDataChannel LJIIIZ() {
                    return this.LIZIZ.LJIIIZ();
                }

                @Override // X.InterfaceC1240400iH5
                public final boolean LIZLLL() {
                    if (!this.LIZIZ.LIZLLL() && !this.LIZ.LIZLLL()) {
                        return false;
                    }
                    return true;
                }

                @Override // X.InterfaceC1240400iH5
                public final String LJIIL() {
                    String strLJIIL = this.LIZIZ.LJIIL();
                    if (strLJIIL != null && strLJIIL.length() > 0) {
                        return strLJIIL;
                    }
                    String strLJIIL2 = this.LIZ.LJIIL();
                    if (strLJIIL2 != null) {
                        this.LIZJ.add(strLJIIL2);
                        return strLJIIL2;
                    }
                    return null;
                }

                @Override // X.InterfaceC1240360iH1
                public final List<String> LJIIJJI() {
                    List<String> listLJIIJJI = this.LIZIZ.LJIIJJI();
                    if (listLJIIJJI != null && (!listLJIIJJI.isEmpty())) {
                        return listLJIIJJI;
                    }
                    List<String> listLJIIJJI2 = this.LIZ.LJIIJJI();
                    if (listLJIIJJI2 != null) {
                        this.LIZJ.addAll(listLJIIJJI2);
                        return listLJIIJJI2;
                    }
                    return null;
                }

                @Override // X.InterfaceC1240400iH5
                public final FeedItemList LJIIJ(String str) {
                    if (str == null) {
                        return null;
                    }
                    if (this.LIZJ.contains(str)) {
                        return this.LIZ.LJIIJ(str);
                    }
                    return this.LIZIZ.LJIIJ(str);
                }

                {
                    Intrinsics.checkNotNullParameter(unreadCacheProvider2, "oldProvider");
                    Intrinsics.checkNotNullParameter(unreadCacheProviderV2, "newProvider");
                    this.LIZ = unreadCacheProvider2;
                    this.LIZIZ = unreadCacheProviderV2;
                    this.LIZJ = new LinkedHashSet();
                }
            };
        } else if (UnconsumedFeedCacheMultiFeedsConfig.LIZIZ) {
            unreadCacheProvider = new UnreadCacheProviderV2();
        } else {
            unreadCacheProvider = new UnreadCacheProvider();
        }
        arrayList2.add(unreadCacheProvider);
        Lazy lazy4 = FeedCacheRefactorAB.LIZ;
        try {
            objCreateFailure = StringsKt__StringsKt.split$default((CharSequence) FeedCacheRefactorAB.LIZJ, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ca.ex.fee96", "sorlay1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        List list2 = (List) (Result.m1872isFailureimpl(objCreateFailure) ? null : objCreateFailure);
        if (list2 != null) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : list2) {
                Iterator it = arrayList2.iterator();
                while (true) {
                    if (it.hasNext()) {
                        Object next = it.next();
                        if (Intrinsics.areEqual(((InterfaceC1240400iH5) next).LIZIZ(), obj2)) {
                            if (next != null) {
                                arrayList3.add(next);
                            }
                        }
                    }
                }
            }
            if (!FeedCacheRefactorAB.LIZIZ) {
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    InterfaceC1240400iH5 interfaceC1240400iH52 = (InterfaceC1240400iH5) it2.next();
                    if (!CollectionsKt___CollectionsKt.contains(list2, interfaceC1240400iH52.LIZIZ())) {
                        arrayList3.add(interfaceC1240400iH52);
                    }
                }
            }
            arrayList2 = arrayList3;
        }
        ArrayList arrayList4 = new ArrayList();
        this.LIZ = arrayList4;
        arrayList4.add(new RestoreDataProvider());
        if (FeedCacheRefactorAB.LJFF <= 0) {
            followDataProvider = null;
        } else {
            ArrayList arrayList5 = new ArrayList();
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                Object next2 = it3.next();
                if ((next2 instanceof InterfaceC1240360iH1) && (next2 instanceof InterfaceC1240020iGT) && next2 != null) {
                    arrayList5.add(next2);
                }
            }
            followDataProvider = new FollowDataProvider(arrayList5, FeedCacheRefactorAB.LJFF);
        }
        C20224513y4.LIZIZ(this.LIZ, followDataProvider);
        if (((Boolean) UnreadCacheChooseFirst.LIZ.getValue()).booleanValue()) {
            C20224513y4.LIZIZ(this.LIZ, new InterfaceC1240400iH5() { // from class: X.0iH9
                @Override // X.InterfaceC1240400iH5
                public final String LIZIZ() {
                    return "first_unread";
                }

                @Override // X.InterfaceC1240400iH5
                public final void LJIILIIL(String str) {
                }

                @Override // X.InterfaceC1240400iH5
                public final ProviderDataChannel LJIIIZ() {
                    return ProviderDataChannel.UNCONSUMED_DATA;
                }

                @Override // X.InterfaceC1240400iH5
                public final String LJIIL() {
                    if (LIZLLL()) {
                        return (String) ((C02E8) FirstUnreadFeedHolder.LIZ.getValue()).LIZ(String.class, "id");
                    }
                    return null;
                }

                @Override // X.InterfaceC1240400iH5
                public final boolean LIZLLL() {
                    long jLongValue;
                    Lazy lazy5 = FirstUnreadFeedHolder.LIZ;
                    if (StringExtKt.isNotNullOrEmpty((String) ((C02E8) lazy5.getValue()).LIZ(String.class, "id"))) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        Long l = (Long) ((C02E8) lazy5.getValue()).LIZ(Long.TYPE, "save_time");
                        if (l != null) {
                            jLongValue = l.longValue();
                        } else {
                            jLongValue = 0;
                        }
                        if (jCurrentTimeMillis - jLongValue < FeedRestoreConfig.LIZIZ("first_unread_feed") * 60 * 1000 && ((C1240590iHO) FirstUnreadFeedHolder.LIZIZ.getValue()).LIZLLL()) {
                            return true;
                        }
                        return false;
                    }
                    return false;
                }

                @Override // X.InterfaceC1240400iH5
                public final FeedItemList LJIIJ(String str) {
                    String aid;
                    List<Aweme> items;
                    Aweme aweme;
                    FeedItemList feedItemListLIZJ = ((C1240590iHO) FirstUnreadFeedHolder.LIZIZ.getValue()).LIZJ();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("get:");
                    if (feedItemListLIZJ == null || (items = feedItemListLIZJ.getItems()) == null || (aweme = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) items)) == null || (aid = aweme.getAid()) == null) {
                        aid = "";
                    }
                    sb2.append(aid);
                    Logger.d("first_unread_holder", StringBuilderCache.release(sb2));
                    return feedItemListLIZJ;
                }
            });
        }
        final int i3 = FeedCacheRefactorAB.LJ;
        if (i3 > -1) {
            final ArrayList arrayList6 = new ArrayList();
            Iterator it4 = arrayList2.iterator();
            while (it4.hasNext()) {
                InterfaceC1240400iH5 interfaceC1240400iH53 = (InterfaceC1240400iH5) it4.next();
                if ((interfaceC1240400iH53 instanceof InterfaceC1240360iH1) && interfaceC1240400iH53 != null) {
                    arrayList6.add(interfaceC1240400iH53);
                }
            }
            final CacheEvaluator cacheEvaluator = CacheEvaluator.LIZ;
            interfaceC1240400iH5 = new InterfaceC1240400iH5(arrayList6, cacheEvaluator, i3) { // from class: X.0iH3
                public final List<InterfaceC1240360iH1> LIZ;
                public final InterfaceC1240000iGR LIZIZ;
                public final int LIZJ;
                public InterfaceC1240360iH1 LIZLLL;
                public Integer LJ;
                public Boolean LJFF;

                @Override // X.InterfaceC1240400iH5
                public final boolean LIZLLL() {
                    return false;
                }

                @Override // X.InterfaceC1240400iH5
                public final String LIZIZ() {
                    String strLIZIZ;
                    InterfaceC1240360iH1 interfaceC1240360iH1 = this.LIZLLL;
                    if (interfaceC1240360iH1 == null || (strLIZIZ = interfaceC1240360iH1.LIZIZ()) == null) {
                        return "ContentPickProvider";
                    }
                    return strLIZIZ;
                }

                @Override // X.InterfaceC1240400iH5
                public final ProviderDataChannel LJIIIZ() {
                    ProviderDataChannel providerDataChannelLJIIIZ;
                    InterfaceC1240360iH1 interfaceC1240360iH1 = this.LIZLLL;
                    if (interfaceC1240360iH1 == null || (providerDataChannelLJIIIZ = interfaceC1240360iH1.LJIIIZ()) == null) {
                        return ProviderDataChannel.UNKNOWN;
                    }
                    return providerDataChannelLJIIIZ;
                }

                @Override // X.InterfaceC1240400iH5
                public final String LJIIL() {
                    boolean z;
                    int iLIZIZ;
                    this.LIZLLL = null;
                    int i4 = this.LIZJ;
                    if (RecommendFeedRestoreService.LJII().LIZJ() == RestoreScene.SCENE_CHOOSE_FIRST_FEED_REMOTE) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.LJFF = Boolean.valueOf(z);
                    InterfaceC1240360iH1 interfaceC1240360iH1 = null;
                    String str = null;
                    for (InterfaceC1240360iH1 interfaceC1240360iH12 : this.LIZ) {
                        List<String> listLJIIJJI = interfaceC1240360iH12.LJIIJJI();
                        if (listLJIIJJI != null) {
                            for (String str2 : listLJIIJJI) {
                                if (str2.length() == 0) {
                                    iLIZIZ = this.LIZJ;
                                } else if (Intrinsics.areEqual(this.LJFF, Boolean.TRUE)) {
                                    iLIZIZ = this.LIZIZ.LIZIZ(str2, "server");
                                } else {
                                    iLIZIZ = this.LIZIZ.LIZIZ(str2, "local");
                                }
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("getScore score: ");
                                sb2.append(iLIZIZ);
                                sb2.append(' ');
                                sb2.append(str2);
                                sb2.append(' ');
                                sb2.append(this.LJFF);
                                StringBuilderCache.release(sb2);
                                if (iLIZIZ > i4) {
                                    interfaceC1240360iH1 = interfaceC1240360iH12;
                                    str = str2;
                                    i4 = iLIZIZ;
                                }
                            }
                        }
                    }
                    if (i4 <= this.LIZJ) {
                        return null;
                    }
                    this.LJ = Integer.valueOf(i4);
                    this.LIZLLL = interfaceC1240360iH1;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("winProvider: ");
                    sb3.append(this.LIZLLL);
                    sb3.append(", highestScore: ");
                    sb3.append(i4);
                    sb3.append(", passingScore: ");
                    sb3.append(this.LIZJ);
                    sb3.append(",useServerScore: ");
                    sb3.append(this.LJFF);
                    StringBuilderCache.release(sb3);
                    return str;
                }

                @Override // X.InterfaceC1240400iH5
                public final FeedItemList LJIIJ(String str) {
                    InterfaceC1240360iH1 interfaceC1240360iH1 = this.LIZLLL;
                    if (interfaceC1240360iH1 != null) {
                        return interfaceC1240360iH1.LJIIJ(str);
                    }
                    return null;
                }

                @Override // X.InterfaceC1240400iH5
                public final void LJIILIIL(String str) {
                    InterfaceC1240360iH1 interfaceC1240360iH1 = this.LIZLLL;
                    if (interfaceC1240360iH1 != null) {
                        interfaceC1240360iH1.LJIILIIL(str);
                    }
                    if (this.LJ != null) {
                        C1259950imc c1259950imc = C997103oM.LIZ;
                        c1259950imc.LIZIZ("use_server_score", Integer.valueOf(Intrinsics.areEqual(this.LJFF, Boolean.TRUE) ? 1 : 0));
                        c1259950imc.LIZIZ("final_content_score", this.LJ);
                    }
                }

                {
                    Intrinsics.checkNotNullParameter(arrayList6, "providers");
                    Intrinsics.checkNotNullParameter(cacheEvaluator, "evaluator");
                    this.LIZ = arrayList6;
                    this.LIZIZ = cacheEvaluator;
                    this.LIZJ = i3;
                }
            };
            ((ArrayList) this.LIZ).add(interfaceC1240400iH5);
        } else {
            interfaceC1240400iH5 = null;
        }
        ((ArrayList) this.LIZ).addAll(arrayList2);
        if (C793202wZ.LIZ && ((Boolean) OfflineModeInsertToRecommend.LIZ.getValue()).booleanValue()) {
            ((ArrayList) this.LIZ).add(new OfflineModeDataProvider());
        }
        Lazy lazy5 = FeedCacheRefactorAB.LIZ;
        List<InterfaceC1240400iH5> providers = this.LIZ;
        Intrinsics.checkNotNullParameter(providers, "providers");
        if (FeedCacheRefactorAB.LIZLLL.length() != 0) {
            int i4 = 0;
            for (Object obj3 : StringsKt__StringsKt.split$default((CharSequence) FeedCacheRefactorAB.LIZLLL, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) {
                Iterator<InterfaceC1240400iH5> it5 = providers.iterator();
                while (true) {
                    if (it5.hasNext()) {
                        InterfaceC1240400iH5 next3 = it5.next();
                        if (Intrinsics.areEqual(obj3, next3.LIZIZ())) {
                            if (next3 != null) {
                                ArrayList arrayList7 = (ArrayList) providers;
                                arrayList7.remove(next3);
                                arrayList7.add(i4, next3);
                                i4++;
                            }
                        }
                    }
                }
            }
        }
        CollectionsKt___CollectionsKt.joinToString$default(this.LIZ, null, null, null, 0, null, AFLambdaS385S0000000_27.get$arr$(61), 31, null);
        ArrayList arrayList8 = new ArrayList();
        if (arrayList != null) {
            Iterator it6 = arrayList.iterator();
            while (it6.hasNext()) {
                arrayList8.add(it6.next());
            }
        }
        this.LIZIZ = CollectionsKt__CollectionsJVMKt.listOf(new FeedCacheDataMaintainer(arrayList8, new InterfaceC1240210iGm(CollectionsKt__CollectionsKt.listOfNotNull((Object[]) new InterfaceC1240210iGm[]{r6, MDLDownloadRecorder.LIZ, followDataProvider, new InterfaceC1240210iGm() { // from class: X.029m
            @Override // X.InterfaceC1240210iGm
            public final void LJIIIIZZ(final List<String> keepRosters) {
                Intrinsics.checkNotNullParameter(keepRosters, "keepRosters");
                AtomicBoolean atomicBoolean = PlaytimeEvaluatorHelper.LIZ;
                if (C5836029f.LIZ() && !((ArrayList) keepRosters).isEmpty()) {
                    ((ExecutorService) PlaytimeEvaluatorHelper.LJFF.getValue()).submit(new Runnable() { // from class: X.029i
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Map<String, ?> all = PlaytimeEvaluatorHelper.LIZJ().getAll();
                            all.remove("version");
                            Intrinsics.checkNotNull(all);
                            if (!all.isEmpty()) {
                                Set<String> setKeySet = all.keySet();
                                setKeySet.removeAll(CollectionsKt___CollectionsKt.toSet(keepRosters));
                                Iterator<String> it7 = setKeySet.iterator();
                                while (it7.hasNext()) {
                                    PlaytimeEvaluatorHelper.LIZJ().erase(it7.next());
                                }
                            }
                        }
                    });
                }
            }
        }})) { // from class: X.0iGu
            public final List<InterfaceC1240210iGm> LIZ;

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(caches, "caches");
                this.LIZ = caches;
            }

            @Override // X.InterfaceC1240210iGm
            public final void LJIIIIZZ(List<String> keepRosters) {
                Intrinsics.checkNotNullParameter(keepRosters, "keepRosters");
                Iterator<T> it7 = this.LIZ.iterator();
                while (it7.hasNext()) {
                    ((InterfaceC1240210iGm) it7.next()).LJIIIIZZ(keepRosters);
                }
            }
        }, CollectionsKt__CollectionsKt.listOfNotNull(followDataProvider)));
        ArrayList arrayList9 = new ArrayList();
        if ((((Number) FeedCacheLoadMoreConfig.LIZ.getValue()).intValue() & 1) == 1) {
            C20224513y4.LIZIZ(arrayList9, interfaceC1240400iH5);
        }
        arrayList9.addAll(arrayList2);
        this.LIZJ = arrayList9;
        this.LJ = new C503130JhU();
        this.LJIIIZ = new AtomicInteger(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01b9 A[Catch: all -> 0x01cc, TryCatch #4 {all -> 0x01cc, blocks: (B:83:0x01a0, B:85:0x01b9, B:86:0x01bd), top: B:129:0x01a0 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01f4 A[LOOP:0: B:94:0x01ee->B:96:0x01f4, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.feed.model.FeedItemList LJIIL() {
        /*
            Method dump skipped, instructions count: 597
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.cache.loader.MultistageCacheDataLoader.LJIIL():com.ss.android.ugc.aweme.feed.model.FeedItemList");
    }

    @Override // X.InterfaceC1240460iHB
    public final boolean LJFF(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return this.LIZLLL.containsKey(id);
    }

    @Override // X.InterfaceC1240460iHB
    public final ProviderDataChannel LJIIJ(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return (ProviderDataChannel) ((LinkedHashMap) this.LIZLLL).get(id);
    }

    @Override // X.InterfaceC1240460iHB
    public final void clearCache(String str) {
        Iterator<T> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            ((InterfaceC1240420iH7) it.next()).clearCache(str);
        }
    }

    @Override // X.InterfaceC1240460iHB
    public final FeedItemList LJ(boolean z) {
        if (!this.LJIIIZ.compareAndSet(0, 1)) {
            C1022820cc9.LIZ("feed_cache_miss_code", 6);
            return null;
        }
        try {
            if (z) {
                return LJIIL();
            }
            return LJIILIIL();
        } finally {
            this.LJIIIZ.set(0);
        }
    }

    @Override // X.InterfaceC1240460iHB
    public final void LJI(long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ensureCacheLoaded: ");
        sb.append(j);
        StringBuilderCache.release(sb);
        C503130JhU c503130JhU = this.LJ;
        if ((c503130JhU.LIZ & 2) != 2) {
            Object objLIZIZ = c503130JhU.LIZIZ(2);
            synchronized (objLIZIZ) {
                if ((c503130JhU.LIZ & 2) == 2) {
                    return;
                }
                objLIZIZ.wait(j);
            }
        }
    }

    public final void LJIILJJIL(FeedItemList feedItemList, InterfaceC1240400iH5 interfaceC1240400iH5) {
        Object objCreateFailure;
        String requestId;
        String aid;
        ProviderDataChannel providerDataChannelLJIIIZ;
        Lazy lazy = FeedCacheLogPbUploadExp.LIZ;
        ((Boolean) lazy.getValue()).booleanValue();
        if (!((Boolean) lazy.getValue()).booleanValue()) {
            if (feedItemList == null) {
                return;
            }
        } else if (feedItemList != null) {
            List<Aweme> items = feedItemList.getItems();
            if (items != null) {
                for (Aweme aweme : items) {
                    String requestId2 = feedItemList.getRequestId();
                    if (requestId2 != null && requestId2.length() > 0) {
                        requestId = feedItemList.getRequestId();
                    } else {
                        try {
                            objCreateFailure = JSONObjectProtectorUtils.getString(new JSONObject(JSONObjectProtectorUtils.getString(aweme.getExtraInfoJson(), "item_pitaya_param")), "req_id");
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ex.fee253", "res39lpb", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        if (Result.m1872isFailureimpl(objCreateFailure)) {
                            objCreateFailure = null;
                        }
                        requestId = (String) objCreateFailure;
                        if (requestId != null) {
                            feedItemList.setRequestId(requestId);
                        } else {
                            requestId = null;
                        }
                    }
                    if (StringExtKt.isNotNullOrEmpty(requestId)) {
                        C882420Ycn c882420Ycn = C1972707hK.LIZ;
                        LogPbBean logPbBean = new LogPbBean();
                        logPbBean.setImprId(requestId);
                        c882420Ycn.LJII(logPbBean, requestId);
                    }
                }
            }
        } else {
            return;
        }
        List<Aweme> items2 = feedItemList.getItems();
        if (items2 != null) {
            for (Aweme aweme2 : items2) {
                if (aweme2 != null && (aid = aweme2.getAid()) != null && aid.length() > 0) {
                    Map<String, ProviderDataChannel> map = this.LIZLLL;
                    String aid2 = aweme2.getAid();
                    Intrinsics.checkNotNull(aid2);
                    if (interfaceC1240400iH5 != null) {
                        providerDataChannelLJIIIZ = interfaceC1240400iH5.LJIIIZ();
                    } else {
                        providerDataChannelLJIIIZ = null;
                    }
                    map.put(aid2, providerDataChannelLJIIIZ);
                }
            }
        }
    }
}
