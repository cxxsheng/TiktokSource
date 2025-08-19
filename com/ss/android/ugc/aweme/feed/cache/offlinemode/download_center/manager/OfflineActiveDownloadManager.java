package com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.manager;

import X.C08D0;
import X.C1022720cbz;
import X.C1240950iHy;
import X.C13J7;
import X.C13S7;
import X.C13SR;
import X.C13SU;
import X.C13SW;
import X.C1499605nD;
import X.C1500905nQ;
import X.C1510205ov;
import X.C1510505oy;
import X.C169400e9;
import X.C1699130uCy;
import X.C1865690yXc;
import X.C20201113uI;
import X.C2376081Ht5;
import X.C799302xY;
import X.C799502xa;
import X.InterfaceC20032613Jp;
import X.RunnableC1503705ns;
import Y.AActionS579S0100000_15;
import Y.ACallableS414S0100000_27;
import Y.ACallableS427S0100000_40;
import Y.AComparatorS56S0000000_2;
import Y.AConsumerS114S0100000_27;
import android.app.Activity;
import android.content.Context;
import android.net.ConnectivityManager;
import android.os.Build;
import android.text.TextUtils;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.squareup.wire.ProtoAdapter;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineKevaUtils;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflinePlayedCheckManager;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.DownLoadUtils;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.OfflineDownloadCenterActivity;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.manager.OfflineActiveDownloadManager;
import com.ss.android.ugc.aweme.feed.helper.SafetyControlManager;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BitRate;
import com.ss.android.ugc.aweme.feed.model.DashVideoInfo;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import com.ss.ugc.aweme.BitrateAudioStruct;
import com.ss.ugc.aweme.BitrateMetaStruct;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS385S0000000_27;
import kotlin.jvm.internal.AFLambdaS398S0000000_40;
import kotlin.jvm.internal.ALambdaS165S1100000_40;
import kotlin.jvm.internal.ALambdaS203S1100000_27;
import kotlin.jvm.internal.ALambdaS552S0200000_27;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class OfflineActiveDownloadManager {
    public static Disposable LJIIJ;
    public static int LJIIJJI;
    public static boolean LJIIL;
    public static Disposable LJIIZILJ;
    public static long LJIJI;
    public static final OfflineActiveDownloadManager LIZ = new OfflineActiveDownloadManager();
    public static final ConcurrentHashSet<String> LIZIZ = new ConcurrentHashSet<>();
    public static final ConcurrentHashSet<Aweme> LIZJ = new ConcurrentHashSet<>();
    public static final ConcurrentHashSet<Aweme> LIZLLL = new ConcurrentHashSet<>();
    public static final ConcurrentHashSet<Aweme> LJ = new ConcurrentHashSet<>();
    public static final ConcurrentHashMap<String, Integer> LJFF = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, Long> LJI = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, Long> LJII = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, SimVideoUrlModel> LJIIIIZZ = new ConcurrentHashMap<>();
    public static final AtomicBoolean LJIIIZ = new AtomicBoolean(false);
    public static final ConcurrentHashMap<String, Pair<Long, Long>> LJIILIIL = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, Long> LJIILJJIL = new ConcurrentHashMap<>();
    public static final Lazy LJIILL = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(349));
    public static int LJIILLIIL = Keva.getRepo("OFFLINE_ACTIVE_DOWNLOAD").getInt("recall_toast_num", 0);
    public static final ConcurrentHashSet<Aweme> LJIJ = new ConcurrentHashSet<>();
    public static String LJIJJ = AccountProxyService.userService().getCurUserId();

    public static void LJIIIZ() {
        LJIJJLI(4);
        AhaUtil.Companion.getClass();
        MapModeKtxKt.runOnUiThread(new C1865690yXc(), 0L, AFLambdaS297S0000000_1.get$arr$(289));
        C1240950iHy.LIZIZ.info("OfflineDownloadManager", "没有网络连接");
        EventBusWrapper.post(new C1510205ov(-1));
    }

    public static String LJIILL() {
        StringBuilder sb = StringBuilderCache.get();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(AppContextManager.INSTANCE.getApplicationContext()).getAbsolutePath());
        String str = File.separator;
        sb2.append(str);
        sb2.append("offline_download_cache");
        sb.append(StringBuilderCache.release(sb2));
        sb.append(str);
        sb.append(LJIJJ);
        return StringBuilderCache.release(sb);
    }

    public static String LJIJI() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(AppContextManager.INSTANCE.getApplicationContext()).getAbsolutePath());
        sb.append(File.separator);
        sb.append("offline-active-mode");
        return StringBuilderCache.release(sb);
    }

    public static boolean LJIJJ() {
        LIZ();
        ConcurrentHashSet<Aweme> concurrentHashSet = LIZJ;
        if (concurrentHashSet.isEmpty() && LIZLLL.isEmpty()) {
            concurrentHashSet.addAll(LJIJ());
        }
        if ((!concurrentHashSet.isEmpty()) || (!LIZLLL.isEmpty())) {
            return true;
        }
        return false;
    }

    public static void LJJIFFI() {
        AtomicBoolean atomicBoolean = LJIIIZ;
        if (atomicBoolean.get()) {
            return;
        }
        atomicBoolean.set(true);
        C1240950iHy.LIZIZ.info("OfflineDownloadManager", "RegisterNetWorkListeners: 网络监听注册");
        if (C1499605nD.LIZ) {
            Task.callInBackground(new Callable() { // from class: X.13SS
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    OfflineActiveDownloadManager.LJJII();
                    return Unit.INSTANCE;
                }
            });
        } else {
            LJJII();
        }
    }

    public static void LIZ() {
        if (!Intrinsics.areEqual(LJIJJ, AccountProxyService.userService().getCurUserId())) {
            LIZJ.clear();
            LIZLLL.clear();
            LJ.clear();
            LJFF.clear();
            LJI.clear();
            LJII.clear();
            LJIIIIZZ.clear();
            LIZIZ.clear();
            LJIILJJIL.clear();
            LJIJJ = AccountProxyService.userService().getCurUserId();
        }
    }

    public static List LJIIZILJ() {
        LIZ();
        ConcurrentHashSet<Aweme> concurrentHashSet = LJ;
        if (concurrentHashSet.isEmpty()) {
            List<Aweme> listLJIILJJIL = LJIILJJIL("downloaded_pb_cache");
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIILJJIL, 10));
            for (Aweme aweme : listLJIILJJIL) {
                aweme.setOfflineCacheFromDisk(true);
                arrayList.add(aweme);
            }
            concurrentHashSet.addAll(arrayList);
        }
        List<Aweme> listSortedWith = CollectionsKt___CollectionsKt.sortedWith(LJ, new Comparator() { // from class: X.02Hf
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t2, T t3) {
                return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((Aweme) t3).getOfflineCacheTime()), Long.valueOf(((Aweme) t2).getOfflineCacheTime()));
            }
        });
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSortedWith, 10));
        for (Aweme aweme2 : listSortedWith) {
            aweme2.setOfflineType(1);
            arrayList2.add(aweme2);
        }
        return arrayList2;
    }

    public static final void LJJII() {
        int i;
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        if (NetworkUtils.LJ(appContextManager.getApplicationContext())) {
            i = 1;
        } else if (NetworkUtils.LJFF(appContextManager.getApplicationContext())) {
            i = 0;
        } else {
            i = -1;
        }
        LJIIJJI = i;
        try {
            ConnectivityManager connectivityManager = C13SR.LIZ;
            C13SR.LIZ(appContextManager.getApplicationContext());
            AFLambdaS398S0000000_40 listener = AFLambdaS398S0000000_40.get$arr$(41);
            Intrinsics.checkNotNullParameter(listener, "listener");
            ((ArrayList) C13SR.LIZJ).add(listener);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ca.of.dow3.man.off2", "registerNetWorkListeners$doRegister", "java/lang/Exception", ProfileManager.VERSION);
            LJIIIZ.set(false);
            C1240950iHy c1240950iHy = C1240950iHy.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("register: failed -> ");
            sb.append(e.getMessage());
            c1240950iHy.error("OfflineDownloadManager", StringBuilderCache.release(sb), null);
        }
    }

    public static void LJJIJIL() {
        AtomicBoolean atomicBoolean = LJIIIZ;
        if (!atomicBoolean.get()) {
            return;
        }
        atomicBoolean.set(false);
        C1240950iHy.LIZIZ.debug("OfflineDownloadManager", "unRegisterNetWorkListeners: 取消网络监听注册");
        ConnectivityManager connectivityManager = C13SR.LIZ;
        Context context = AppContextManager.INSTANCE.getApplicationContext();
        Intrinsics.checkNotNullParameter(context, "context");
        if (Build.VERSION.SDK_INT >= 24) {
            try {
                C13SW c13sw = C13SR.LJFF;
                if (c13sw != null) {
                    ConnectivityManager connectivityManager2 = C13SR.LIZ;
                    if (connectivityManager2 != null) {
                        connectivityManager2.unregisterNetworkCallback(c13sw);
                    }
                    ((ArrayList) C13SR.LIZJ).clear();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ca.of.dow3.man.net38", "unr1", "java/lang/Exception", ProfileManager.VERSION);
            }
            C13SR.LJFF = null;
        } else {
            try {
                C13SU c13su = C13SR.LJI;
                if (c13su != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(context, c13su);
                    ((ArrayList) C13SR.LIZJ).clear();
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.ca.of.dow3.man.net38", "unr1", "java/lang/Exception", ProfileManager.VERSION);
            }
            C13SR.LJI = null;
        }
        C13SR.LIZ = null;
    }

    public static void LJJIIZI() {
        if (!NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
            return;
        }
        Set linkedHashSet = (Set) OfflineKevaUtils.LIZJ().get(LJIJJ);
        if (linkedHashSet == null) {
            linkedHashSet = new LinkedHashSet();
        }
        if (linkedHashSet.isEmpty()) {
            return;
        }
        OfflinePlayedCheckManager.PlayedCheckApi playedCheckApi = OfflinePlayedCheckManager.LIZ;
        OfflinePlayedCheckManager.LIZIZ(CollectionsKt___CollectionsKt.joinToString$default(linkedHashSet, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        OfflineKevaUtils.LJIILL(MapsKt__MapsKt.mutableMapOf(TuplesKt.to(LJIJJ, new LinkedHashSet())));
        Observable.intervalRange(0L, r2.size(), 0L, 1L, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new AConsumerS114S0100000_27((Function1) new ALambdaS926S0100000_42(CollectionsKt___CollectionsKt.chunked(linkedHashSet, 3), (List<? extends List<String>>) 224), 42), new AConsumerS114S0100000_27((Function1) AFLambdaS383S0000000_25.get$arr$(328), 42), new AActionS579S0100000_15(linkedHashSet, 9));
    }

    public static void LJJIJIIJIL() {
        Disposable disposable = LJIIZILJ;
        if (disposable != null) {
            disposable.dispose();
        }
        if (C1499605nD.LIZ) {
            LJIIZILJ = Observable.interval(0L, 30L, TimeUnit.MINUTES).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new AConsumerS114S0100000_27((Function1) AFLambdaS385S0000000_27.get$arr$(66), 42), new AConsumerS114S0100000_27((Function1) AFLambdaS383S0000000_25.get$arr$(329), 42));
        } else {
            LJIIZILJ = Observable.interval(0L, 30L, TimeUnit.MINUTES).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS114S0100000_27((Function1) AFLambdaS385S0000000_27.get$arr$(67), 42), new AConsumerS114S0100000_27((Function1) AFLambdaS383S0000000_25.get$arr$(330), 42));
        }
    }

    public static List LJIJ() {
        LIZ();
        ConcurrentHashSet<Aweme> concurrentHashSet = LIZJ;
        if (concurrentHashSet.isEmpty() && LIZLLL.isEmpty()) {
            concurrentHashSet.addAll(LJIILJJIL("downloading_pb_cache"));
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.addAll(LIZLLL);
        linkedHashSet.addAll(concurrentHashSet);
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (hashSet.add(((Aweme) next).getAid())) {
                arrayList.add(next);
            }
        }
        List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: X.02Hg
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t2, T t3) {
                return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((Aweme) t2).getOfflineCacheTime()), Long.valueOf(((Aweme) t3).getOfflineCacheTime()));
            }
        });
        Iterator it2 = listSortedWith.iterator();
        while (true) {
            String originUri = null;
            if (!it2.hasNext()) {
                break;
            }
            Aweme aweme = (Aweme) it2.next();
            SimVideoUrlModel simVideoUrlModelLIZJ = C13S7.LIZJ(null, aweme);
            if (simVideoUrlModelLIZJ != null) {
                originUri = simVideoUrlModelLIZJ.getOriginUri();
            }
            if (originUri != null && originUri.length() != 0) {
                ConcurrentHashMap<String, Long> concurrentHashMap = LJII;
                if (!concurrentHashMap.containsKey(originUri)) {
                    concurrentHashMap.put(originUri, Long.valueOf(LJIILIIL(aweme)));
                }
            }
            String aid = aweme.getAid();
            if (aid != null) {
                DownLoadUtils.LIZ.getClass();
                if (!DownLoadUtils.LIZJ().containsKey(aid)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("offline_authorize_");
                    sb.append(AccountProxyService.userService().getCurUserId());
                    sb.append(aid);
                    String aid2 = StringBuilderCache.release(sb);
                    Lazy lazy = OfflineKevaUtils.LIZ;
                    Intrinsics.checkNotNullParameter(aid2, "aid");
                    DownLoadUtils.LIZJ().put(aid, Boolean.valueOf(Keva.getRepo("offline_mode_keva").getBoolean(aid2, false)));
                }
            }
        }
        if ((!listSortedWith.isEmpty()) && !LJIIIZ.get()) {
            LJJIFFI();
        }
        if ((!listSortedWith.isEmpty()) && LJIIJ == null) {
            LJIIJ = AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS114S0100000_27((Function1) AFLambdaS354S0000000_2.get$arr$(122), 42));
        }
        if (listSortedWith.isEmpty()) {
            LJJIJIL();
            Disposable disposable = LJIIJ;
            if (disposable != null) {
                disposable.dispose();
            }
            LJIIJ = null;
        }
        return listSortedWith;
    }

    public static void LIZJ() {
        FileInputStream fileInputStream;
        Throwable th;
        boolean z = false;
        if (C1499605nD.LIZ) {
            if (System.currentTimeMillis() - LJIJI >= TimeUnit.SECONDS.toMillis(5L)) {
                ArrayList arrayList = new ArrayList();
                Set set = (Set) OfflineKevaUtils.LIZ().get(LJIJJ);
                if (set != null) {
                    Iterator it = set.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new C20201113uI((String) it.next(), 0, 0, 0, null, null));
                    }
                }
                SafetyControlManager.LIZ.getClass();
                ArrayList<C08D0> arrayListLIZIZ = SafetyControlManager.LJ("feed_disaster_recovery", arrayList).LIZIZ();
                if (arrayListLIZIZ != null) {
                    ArrayList arrayList2 = new ArrayList();
                    Iterator<C08D0> it2 = arrayListLIZIZ.iterator();
                    while (it2.hasNext()) {
                        C08D0 next = it2.next();
                        C08D0 c08d0 = next;
                        String strLIZ = c08d0.LIZ();
                        if (strLIZ != null && strLIZ.length() != 0 && c08d0.LIZIZ()) {
                            arrayList2.add(next);
                        }
                    }
                    ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                    Iterator it3 = arrayList2.iterator();
                    while (it3.hasNext()) {
                        arrayList3.add(((C08D0) it3.next()).LIZJ());
                    }
                    if (!arrayList3.isEmpty()) {
                        Activity[] activityStack = ActivityStack.getActivityStack();
                        Intrinsics.checkNotNullExpressionValue(activityStack, "getActivityStack(...)");
                        int length = activityStack.length;
                        int i = 0;
                        while (true) {
                            if (i >= length) {
                                break;
                            }
                            if (activityStack[i] instanceof OfflineDownloadCenterActivity) {
                                z = true;
                                break;
                            }
                            i++;
                        }
                        boolean z2 = !z;
                        StringBuilder sb = StringBuilderCache.get();
                        OfflineActiveDownloadManager offlineActiveDownloadManager = LIZ;
                        sb.append(LJIILL());
                        String str = File.separator;
                        sb.append(str);
                        sb.append("downloading_pb_cache");
                        String strRelease = StringBuilderCache.release(sb);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(LJIILL());
                        sb2.append(str);
                        sb2.append("downloaded_pb_cache");
                        String strRelease2 = StringBuilderCache.release(sb2);
                        ArrayList arrayList4 = new ArrayList();
                        Iterator it4 = arrayList3.iterator();
                        while (it4.hasNext()) {
                            String str2 = (String) it4.next();
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(strRelease2);
                            String str3 = File.separator;
                            sb3.append(str3);
                            sb3.append(str2);
                            sb3.append(".pb");
                            File file = new File(StringBuilderCache.release(sb3));
                            if (!file.exists()) {
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append(strRelease);
                                sb4.append(str3);
                                sb4.append(str2);
                                sb4.append(".pb");
                                file = new File(StringBuilderCache.release(sb4));
                            }
                            if (file.exists()) {
                                try {
                                    fileInputStream = new FileInputStream(file);
                                    try {
                                        Aweme awemeDecode = Aweme.ADAPTER.decode(fileInputStream);
                                        if (awemeDecode != null) {
                                            arrayList4.add(awemeDecode);
                                        }
                                    } catch (Exception e) {
                                        e = e;
                                        try {
                                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ca.of.dow3.man.off2", "checkVideoSafety2", "java/lang/Exception", ProfileManager.VERSION);
                                            C1240950iHy c1240950iHy = C1240950iHy.LIZIZ;
                                            StringBuilder sb5 = StringBuilderCache.get();
                                            sb5.append("checkVideoSafety2(), decodeAweme failed: ");
                                            sb5.append(e.getMessage());
                                            c1240950iHy.error("OfflineDownloadManager", StringBuilderCache.release(sb5), null);
                                            if (fileInputStream != null) {
                                                fileInputStream.close();
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            if (fileInputStream == null) {
                                                throw th;
                                            }
                                            fileInputStream.close();
                                            throw th;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        fileInputStream.close();
                                        throw th;
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    fileInputStream = null;
                                }
                                fileInputStream.close();
                            }
                        }
                        offlineActiveDownloadManager.LJJIJL(arrayList4, z2);
                        int size = LJIILLIIL + arrayList3.size();
                        LJIILLIIL = size;
                        Schedulers.io().scheduleDirect(new RunnableC1503705ns(size));
                        LJIJI = System.currentTimeMillis();
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        LIZ();
        ConcurrentHashSet<Aweme> concurrentHashSet = LJ;
        if (concurrentHashSet.isEmpty()) {
            concurrentHashSet.addAll(LJIIZILJ());
        }
        if ((!concurrentHashSet.isEmpty()) || LJIJJ()) {
            Activity[] activityStack2 = ActivityStack.getActivityStack();
            Intrinsics.checkNotNullExpressionValue(activityStack2, "getActivityStack(...)");
            int length2 = activityStack2.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length2) {
                    break;
                }
                if (activityStack2[i2] instanceof OfflineDownloadCenterActivity) {
                    z = true;
                    break;
                }
                i2++;
            }
            final boolean z3 = !z;
            if (NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext()) && System.currentTimeMillis() - LJIJI >= TimeUnit.SECONDS.toMillis(5L)) {
                final List<Aweme> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) LJIIZILJ());
                mutableList.addAll(LJIJ());
                FeedItemList feedItemList = new FeedItemList();
                feedItemList.setItems(mutableList);
                SafetyControlManager safetyControlManager = SafetyControlManager.LIZ;
                Aweme aweme = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) mutableList);
                InterfaceC20032613Jp interfaceC20032613Jp = new InterfaceC20032613Jp() { // from class: X.13Jq
                    @Override // X.InterfaceC20032613Jp
                    public final void LIZ(ArrayList<String> aid, C08E3 resp) {
                        Intrinsics.checkNotNullParameter(aid, "aid");
                        Intrinsics.checkNotNullParameter(resp, "resp");
                        List<Aweme> list = mutableList;
                        ArrayList arrayList5 = new ArrayList();
                        for (Object obj : list) {
                            if (CollectionsKt___CollectionsKt.contains(aid, ((Aweme) obj).getAid())) {
                                arrayList5.add(obj);
                            }
                        }
                        OfflineActiveDownloadManager.LIZ.LJJIJL(arrayList5, z3);
                        int size2 = OfflineActiveDownloadManager.LJIILLIIL + arrayList5.size();
                        OfflineActiveDownloadManager.LJIILLIIL = size2;
                        OfflineActiveDownloadManager.LJIILLIIL = size2;
                        Schedulers.io().scheduleDirect(new RunnableC1503705ns(size2));
                        OfflineActiveDownloadManager.LJIJI = System.currentTimeMillis();
                    }
                };
                safetyControlManager.getClass();
                SafetyControlManager.LJIILIIL(aweme, "offline_center", feedItemList, true, interfaceC20032613Jp);
            }
        }
    }

    public static Integer LJIILLIIL(String str) {
        if (str == null) {
            return null;
        }
        return LJFF.get(str);
    }

    public static Object LIZIZ(Object obj) throws IOException {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            objectOutputStream.writeObject(obj);
            objectOutputStream.flush();
            return new ObjectInputStream(new ByteArrayInputStream(byteArrayOutputStream.toByteArray())).readObject();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ca.of.dow3.man.off2", "deecop", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static void LJIIL(List awemeList) {
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
        if (awemeList.isEmpty()) {
            return;
        }
        Iterator it = awemeList.iterator();
        while (it.hasNext()) {
            LJIIJJI((Aweme) it.next());
        }
    }

    public static void LJIJJLI(int i) {
        Iterator<Aweme> it = LIZLLL.iterator();
        while (it.hasNext()) {
            Aweme next = it.next();
            Intrinsics.checkNotNull(next);
            LJII(i, next);
        }
        ConcurrentHashSet<Aweme> concurrentHashSet = LIZJ;
        ConcurrentHashSet<Aweme> concurrentHashSet2 = LIZLLL;
        concurrentHashSet.addAll(concurrentHashSet2);
        concurrentHashSet2.clear();
        Iterator<Aweme> it2 = concurrentHashSet.iterator();
        while (it2.hasNext()) {
            Aweme next2 = it2.next();
            Intrinsics.checkNotNull(next2);
            LJII(i, next2);
        }
        LIZ();
    }

    public static void LJFF(Aweme aweme) {
        if (aweme == null) {
            return;
        }
        String aid = aweme.getAid();
        if (aid != null && aid.length() != 0) {
            LIZLLL.add(aweme);
            ALambdaS165S1100000_40 aLambdaS165S1100000_40 = new ALambdaS165S1100000_40(aweme, aid, 13);
            if (C169400e9.LIZ) {
                aLambdaS165S1100000_40.invoke(Boolean.FALSE);
                return;
            }
            ALambdaS552S0200000_27 aLambdaS552S0200000_27 = new ALambdaS552S0200000_27(aweme, (Aweme) aLambdaS165S1100000_40, (Function1<? super Boolean, Unit>) 31);
            if (C1499605nD.LIZ) {
                Task.callInBackground(new ACallableS427S0100000_40((Function0) aLambdaS552S0200000_27, 6));
                return;
            } else {
                aLambdaS552S0200000_27.invoke();
                return;
            }
        }
        C1240950iHy.LIZIZ.error("OfflineDownloadManager", "downloadVideo: aweme aid is null or empty", null);
    }

    public static void LJIIJ(List exceptState) {
        Intrinsics.checkNotNullParameter(exceptState, "exceptState");
        LIZ();
        for (Aweme aweme : LJIJ()) {
            final String aid = aweme.getAid();
            if (aid != null) {
                ConcurrentHashMap<String, Integer> concurrentHashMap = LJFF;
                if (!CollectionsKt___CollectionsKt.contains(exceptState, concurrentHashMap.get(aid))) {
                    if (LIZLLL.size() >= 3) {
                        EventBusWrapper.post(new C1510505oy(aweme, 1));
                        concurrentHashMap.put(aid, 1);
                    } else {
                        CollectionsKt__MutableCollectionsKt.removeAll(LIZJ, new Function1<Aweme, Boolean>() { // from class: com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.manager.OfflineActiveDownloadManager$downloadAll$1$1$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Boolean invoke(Aweme aweme2) {
                                return Boolean.valueOf(Intrinsics.areEqual(aweme2.getAid(), aid));
                            }
                        });
                        LJFF(aweme);
                    }
                }
            }
        }
    }

    public static void LJJIII(boolean z) {
        if (!z) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            linkedHashSet.addAll(LIZLLL);
            linkedHashSet.addAll(LIZJ);
            OfflineReportEvent.LJIIL(linkedHashSet);
        }
        Iterator<Aweme> it = LIZJ.iterator();
        while (it.hasNext()) {
            Aweme next = it.next();
            Intrinsics.checkNotNull(next);
            LJJIIJZLJL(next, true);
        }
        Iterator<Aweme> it2 = LIZLLL.iterator();
        while (it2.hasNext()) {
            Aweme next2 = it2.next();
            Intrinsics.checkNotNull(next2);
            LJJIIJZLJL(next2, true);
        }
        LIZJ.clear();
        LIZLLL.clear();
        LJJIJIL();
    }

    public static void LJJIJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        final String aid = aweme.getAid();
        if (aid != null) {
            LJFF.get(aid);
            ConcurrentHashSet<Aweme> concurrentHashSet = LIZLLL;
            if (concurrentHashSet.size() >= 3) {
                Aweme aweme2 = (Aweme) CollectionsKt___CollectionsKt.firstOrNull(concurrentHashSet);
                if (aweme2 != null) {
                    LJII(4, aweme2);
                    concurrentHashSet.remove(aweme2);
                    ConcurrentHashSet<Aweme> concurrentHashSet2 = LIZJ;
                    CollectionsKt__MutableCollectionsKt.removeAll(concurrentHashSet2, new Function1<Aweme, Boolean>() { // from class: com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.manager.OfflineActiveDownloadManager$resumeDownload$1$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Boolean invoke(Aweme aweme3) {
                            return Boolean.valueOf(Intrinsics.areEqual(aweme3.getAid(), aid));
                        }
                    });
                    concurrentHashSet2.add(aweme2);
                }
                LJFF(aweme);
                return;
            }
            CollectionsKt__MutableCollectionsKt.removeAll(LIZJ, new Function1<Aweme, Boolean>() { // from class: com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.manager.OfflineActiveDownloadManager$resumeDownload$1$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(Aweme aweme3) {
                    return Boolean.valueOf(Intrinsics.areEqual(aweme3.getAid(), aid));
                }
            });
            LJFF(aweme);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List LJIILJJIL(java.lang.String r11) throws java.lang.Throwable {
        /*
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = LJIILL()
            r1.append(r0)
            java.lang.String r0 = java.io.File.separator
            r1.append(r0)
            r1.append(r11)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.io.File r1 = new java.io.File
            r1.<init>(r0)
            boolean r0 = r1.exists()
            if (r0 != 0) goto L27
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
            return r0
        L27:
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            java.io.File[] r9 = r1.listFiles()
            if (r9 == 0) goto La4
            int r8 = r9.length
            r7 = 0
            r6 = 0
        L35:
            if (r6 >= r8) goto La4
            r3 = r9[r6]
            boolean r0 = r3.isFile()
            if (r0 == 0) goto L94
            java.lang.String r2 = r3.getName()
            java.lang.String r0 = "getName(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            java.lang.String r1 = ".pb"
            r0 = 2
            r5 = 0
            boolean r0 = kotlin.text.StringsKt.endsWith$default(r2, r1, r7, r0, r5)
            if (r0 == 0) goto L94
            java.io.FileInputStream r4 = new java.io.FileInputStream     // Catch: java.lang.Exception -> L67 java.lang.Throwable -> L99
            r4.<init>(r3)     // Catch: java.lang.Exception -> L67 java.lang.Throwable -> L99
            com.squareup.wire.ProtoAdapter<com.ss.android.ugc.aweme.feed.model.Aweme> r0 = com.ss.android.ugc.aweme.feed.model.Aweme.ADAPTER     // Catch: java.lang.Exception -> L65 java.lang.Throwable -> L97
            java.lang.Object r0 = r0.decode(r4)     // Catch: java.lang.Exception -> L65 java.lang.Throwable -> L97
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0     // Catch: java.lang.Exception -> L65 java.lang.Throwable -> L97
            if (r0 == 0) goto L91
            r10.add(r0)     // Catch: java.lang.Exception -> L65 java.lang.Throwable -> L97
            goto L91
        L65:
            r11 = move-exception
            goto L69
        L67:
            r11 = move-exception
            r4 = r5
        L69:
            java.lang.String r3 = "c.s.a.u.aw.f.ca.of.dow3.man.off2"
            java.lang.String r2 = "gcur1usawli"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r11, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L9b
            X.0iHy r3 = X.C1240950iHy.LIZIZ     // Catch: java.lang.Throwable -> L9b
            java.lang.String r2 = "OfflineDownloadManager"
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L9b
            java.lang.String r0 = "getCurUserAwemeList(), decodeAweme failed: "
            r1.append(r0)     // Catch: java.lang.Throwable -> L9b
            java.lang.String r0 = r11.getMessage()     // Catch: java.lang.Throwable -> L9b
            r1.append(r0)     // Catch: java.lang.Throwable -> L9b
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L9b
            r3.error(r2, r0, r5)     // Catch: java.lang.Throwable -> L9b
            if (r4 == 0) goto L94
        L91:
            r4.close()
        L94:
            int r6 = r6 + 1
            goto L35
        L97:
            r0 = move-exception
            goto L9e
        L99:
            r0 = move-exception
            goto L9d
        L9b:
            r0 = move-exception
            r5 = r4
        L9d:
            r4 = r5
        L9e:
            if (r4 == 0) goto La3
            r4.close()
        La3:
            throw r0
        La4:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.manager.OfflineActiveDownloadManager.LJIILJJIL(java.lang.String):java.util.List");
    }

    public static void LJIIJJI(Aweme aweme) {
        boolean z;
        String str;
        boolean z2;
        String originUri;
        String videoModelStrDirectly;
        if (aweme == null) {
            return;
        }
        if (C799302xY.LIZ) {
            ProtoAdapter<Aweme> protoAdapter = Aweme.ADAPTER;
            aweme = protoAdapter.decode(protoAdapter.encode(aweme));
        }
        String aid = aweme.getAid();
        if (aid != null && aid.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            C1240950iHy.LIZIZ.error("OfflineDownloadManager", "downloadVideo: aweme aid is null or empty", null);
            return;
        }
        C1240950iHy c1240950iHy = C1240950iHy.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("downloadVideo: video format = ");
        Video video = aweme.getVideo();
        if (video != null) {
            str = video.format;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(", videoModel isNullOrEmpty = ");
        Video video2 = aweme.getVideo();
        if (video2 != null && (videoModelStrDirectly = video2.getVideoModelStrDirectly()) != null && videoModelStrDirectly.length() != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        sb.append(z2);
        c1240950iHy.debug("OfflineDownloadManager", StringBuilderCache.release(sb));
        LIZ();
        Iterator<Aweme> it = LIZLLL.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Aweme next = it.next();
            if (Intrinsics.areEqual(next.getAid(), aweme.getAid())) {
                if (next != null) {
                    return;
                }
            }
        }
        Iterator<Aweme> it2 = LIZJ.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Aweme next2 = it2.next();
            if (Intrinsics.areEqual(next2.getAid(), aweme.getAid())) {
                if (next2 != null) {
                    return;
                }
            }
        }
        DownLoadUtils.LIZ.getClass();
        if (DownLoadUtils.LIZLLL(aweme)) {
            return;
        }
        aweme.setOfflineCacheTime(System.currentTimeMillis());
        Intrinsics.checkNotNull(aweme);
        LJJIIZ(aweme);
        LJJIJIIJI(aweme, "downloading_pb_cache");
        String aid2 = aweme.getAid();
        if (aid2 != null) {
            Map mapLIZ = OfflineKevaUtils.LIZ();
            Set linkedHashSet = (Set) mapLIZ.get(LJIJJ);
            if (linkedHashSet == null) {
                linkedHashSet = new LinkedHashSet();
            }
            linkedHashSet.add(aid2);
            mapLIZ.put(LJIJJ, linkedHashSet);
            OfflineKevaUtils.LJIILIIL(mapLIZ);
        }
        SimVideoUrlModel simVideoUrlModelLIZJ = C13S7.LIZJ(null, aweme);
        if (simVideoUrlModelLIZJ != null && (originUri = simVideoUrlModelLIZJ.getOriginUri()) != null && originUri.length() != 0) {
            ConcurrentHashMap<String, Long> concurrentHashMap = LJII;
            if (!concurrentHashMap.containsKey(originUri)) {
                concurrentHashMap.put(originUri, Long.valueOf(LJIILIIL(aweme)));
            }
        }
        if (!LJIIIZ.get()) {
            LJJIFFI();
        }
        if (LJIIJ == null) {
            LJIIJ = AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS114S0100000_27((Function1) AFLambdaS354S0000000_2.get$arr$(122), 42));
        }
        Lazy lazy = OfflineKevaUtils.LIZ;
        Intrinsics.checkNotNullParameter(aid, "aid");
        Keva repo = Keva.getRepo("offline_mode_keva");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("offline_active_start_time_aid");
        sb2.append(AccountProxyService.userService().getCurUserId());
        sb2.append(aid);
        repo.storeLong(StringBuilderCache.release(sb2), System.currentTimeMillis());
        ConcurrentHashSet<Aweme> concurrentHashSet = LIZLLL;
        if (concurrentHashSet.size() >= 3) {
            LIZJ.add(aweme);
            EventBusWrapper.post(new C1510505oy(aweme, 1));
            LJFF.put(aid, 1);
        } else {
            LJFF(aweme);
        }
        EventBusWrapper.post(new C1500905nQ(concurrentHashSet.size() + LIZJ.size(), 0));
        C1022720cbz.LIZ(aweme);
    }

    public static long LJIILIIL(Aweme aweme) {
        String videoModelStrDirectly;
        long size;
        List<BitrateAudioStruct> list;
        BitrateAudioStruct bitrateAudioStruct;
        BitrateMetaStruct bitrateMetaStruct;
        List<BitRate> rawBitRate;
        BitRate bitRate;
        UrlModel playAddr;
        DashVideoInfo dashVideoInfo;
        String videoModelStrDirectly2;
        JSONArray jSONArrayOptJSONArray;
        JSONArray jSONArrayOptJSONArray2;
        Object objOpt;
        JSONObject jSONObject;
        Object objOpt2;
        JSONObject jSONObject2;
        List<BitRate> rawBitRate2;
        List<BitrateAudioStruct> list2;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        String aid = aweme.getAid();
        long jOptLong = 0;
        if (aid == null) {
            return 0L;
        }
        ConcurrentHashMap<String, Long> concurrentHashMap = LJIILJJIL;
        Long l = concurrentHashMap.get(aid);
        if (l != null) {
            return l.longValue();
        }
        List<BitRate> arrayList = new ArrayList<>();
        List<BitrateAudioStruct> arrayList2 = new ArrayList<>();
        boolean z = C799302xY.LIZ;
        if (!z) {
            Video video = aweme.getVideo();
            if (video != null) {
                rawBitRate2 = video.getRawBitRate();
            } else {
                rawBitRate2 = null;
            }
            arrayList = (List) LIZIZ(rawBitRate2);
            Video video2 = aweme.getVideo();
            if (video2 != null) {
                list2 = video2.bitRateAudio;
            } else {
                list2 = null;
            }
            arrayList2 = (List) LIZIZ(list2);
            Video video3 = aweme.getVideo();
            if (video3 != null) {
                videoModelStrDirectly = video3.getVideoModelStrDirectly();
            } else {
                videoModelStrDirectly = null;
            }
        } else {
            videoModelStrDirectly = "";
        }
        LJJIIZ(aweme);
        Video video4 = aweme.getVideo();
        if (video4 != null && (videoModelStrDirectly2 = video4.getVideoModelStrDirectly()) != null && videoModelStrDirectly2.length() != 0) {
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(videoModelStrDirectly2).optJSONObject("dynamic_video");
                if (jSONObjectOptJSONObject != null) {
                    jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("dynamic_video_list");
                    jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("dynamic_audio_list");
                } else {
                    jSONArrayOptJSONArray = null;
                    jSONArrayOptJSONArray2 = null;
                }
                if (jSONArrayOptJSONArray == null) {
                    objOpt = null;
                } else {
                    objOpt = jSONArrayOptJSONArray.opt(0);
                }
                if (objOpt instanceof JSONObject) {
                    jSONObject = (JSONObject) objOpt;
                } else {
                    jSONObject = null;
                }
                if (jSONObject != null) {
                    size = jSONObject.optLong("size");
                } else {
                    size = 0;
                }
                if (jSONArrayOptJSONArray2 == null) {
                    objOpt2 = null;
                } else {
                    objOpt2 = jSONArrayOptJSONArray2.opt(0);
                }
                if ((objOpt2 instanceof JSONObject) && (jSONObject2 = (JSONObject) objOpt2) != null) {
                    jOptLong = jSONObject2.optLong("size");
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ca.of.dow3.man.off2", "gawsi", "java/lang/Exception", ProfileManager.VERSION);
                C1240950iHy c1240950iHy = C1240950iHy.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getAwemeSize: error, ");
                sb.append(e.getMessage());
                c1240950iHy.error("OfflineDownloadManager", StringBuilderCache.release(sb), null);
                return jOptLong;
            }
        } else {
            Video video5 = aweme.getVideo();
            if (video5 != null && (rawBitRate = video5.getRawBitRate()) != null && (bitRate = (BitRate) CollectionsKt___CollectionsKt.firstOrNull((List) rawBitRate)) != null && (playAddr = bitRate.getPlayAddr()) != null) {
                size = playAddr.getSize();
            } else {
                size = 0;
            }
            Video video6 = aweme.getVideo();
            if (video6 != null && (list = video6.bitRateAudio) != null && (bitrateAudioStruct = (BitrateAudioStruct) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null && (bitrateMetaStruct = bitrateAudioStruct.audioMeta) != null) {
                jOptLong = bitrateMetaStruct.size;
            }
        }
        if (!z) {
            Video video7 = aweme.getVideo();
            if (video7 != null) {
                video7.setBitRate(arrayList);
            }
            Video video8 = aweme.getVideo();
            if (video8 != null) {
                video8.bitRateAudio = arrayList2;
            }
            Video video9 = aweme.getVideo();
            if (video9 != null) {
                video9.setVideoModelStr(videoModelStrDirectly);
            }
            Video video10 = aweme.getVideo();
            if (video10 != null && (dashVideoInfo = video10.getDashVideoInfo()) != null) {
                dashVideoInfo.setVideoModelStrDirectly(videoModelStrDirectly);
            }
        }
        long j = size + jOptLong;
        concurrentHashMap.put(aid, Long.valueOf(j));
        return j;
    }

    public static Aweme LJJ(boolean z) throws Throwable {
        Aweme awemeLJJI;
        Aweme awemeLJJI2;
        FileInputStream fileInputStream;
        Throwable th;
        Aweme aweme = null;
        try {
            Set linkedHashSet = (Set) OfflineKevaUtils.LIZIZ().get(LJIJJ);
            if (linkedHashSet == null) {
                linkedHashSet = new LinkedHashSet();
            }
            Set linkedHashSet2 = (Set) OfflineKevaUtils.LIZJ().get(LJIJJ);
            if (linkedHashSet2 == null) {
                linkedHashSet2 = new LinkedHashSet();
            }
            if (C799502xa.LIZ) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                C1240950iHy.LIZIZ.debug("OfflineDownloadManager", "OfflineActiveDownloadManager.pickFirstAvailableAweme(), opt start");
                LIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(LJIILL());
                sb.append(File.separator);
                sb.append("downloaded_pb_cache");
                File file = new File(StringBuilderCache.release(sb));
                if (!file.exists()) {
                    return null;
                }
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles != null) {
                    for (File file2 : fileArrListFiles) {
                        if (file2.isFile()) {
                            String name = file2.getName();
                            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                            FileInputStream fileInputStream2 = null;
                            if (StringsKt__StringsJVMKt.endsWith$default(name, ".pb", false, 2, null)) {
                                try {
                                    fileInputStream = new FileInputStream(file2);
                                    try {
                                        try {
                                            awemeLJJI2 = Aweme.ADAPTER.decode(fileInputStream);
                                            if (awemeLJJI2 != null) {
                                                try {
                                                    if (!linkedHashSet.isEmpty()) {
                                                        String mixId = awemeLJJI2.getMixId();
                                                        if (!CollectionsKt___CollectionsKt.contains(linkedHashSet, awemeLJJI2.getAid()) && !LIZIZ.contains(mixId) && !((ConcurrentHashSet) LJIILL.getValue()).contains(awemeLJJI2.getAid())) {
                                                            awemeLJJI2.setOfflineType(1);
                                                        }
                                                    } else {
                                                        awemeLJJI2.setOfflineType(1);
                                                    }
                                                    fileInputStream.close();
                                                    break;
                                                } catch (Exception e) {
                                                    e = e;
                                                    fileInputStream2 = fileInputStream;
                                                    aweme = awemeLJJI2;
                                                    try {
                                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ca.of.dow3.man.off2", "pic2firavaaw", "java/lang/Exception", ProfileManager.VERSION);
                                                        C1240950iHy c1240950iHy = C1240950iHy.LIZIZ;
                                                        StringBuilder sb2 = StringBuilderCache.get();
                                                        sb2.append("pickFirstAvailableAweme failed: ");
                                                        sb2.append(e.getMessage());
                                                        c1240950iHy.error("OfflineDownloadManager", StringBuilderCache.release(sb2), null);
                                                        if (fileInputStream2 != null) {
                                                            fileInputStream = fileInputStream2;
                                                            fileInputStream.close();
                                                        }
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        if (fileInputStream2 == null) {
                                                            throw th;
                                                        }
                                                        fileInputStream2.close();
                                                        throw th;
                                                    }
                                                }
                                            }
                                        } catch (Exception e2) {
                                            e = e2;
                                            fileInputStream2 = fileInputStream;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        fileInputStream2 = fileInputStream;
                                        fileInputStream2.close();
                                        throw th;
                                    }
                                } catch (Exception e3) {
                                    e = e3;
                                } catch (Throwable th4) {
                                    throw th4;
                                }
                                fileInputStream.close();
                            } else {
                                continue;
                            }
                        }
                    }
                } else {
                    aweme = null;
                }
                awemeLJJI2 = aweme;
                if (C1699130uCy.LJIIIIZZ(awemeLJJI2)) {
                    awemeLJJI2 = LJJI(awemeLJJI2, LJIIZILJ(), linkedHashSet);
                }
                if (!z) {
                    LJI(awemeLJJI2, linkedHashSet, linkedHashSet2);
                }
                C1240950iHy.LIZIZ.debug("OfflineDownloadManager", "OfflineActiveDownloadManager.pickFirstAvailableAweme(), opt end, cost = " + (System.currentTimeMillis() - jCurrentTimeMillis));
                return awemeLJJI2;
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            C1240950iHy c1240950iHy2 = C1240950iHy.LIZIZ;
            c1240950iHy2.debug("OfflineDownloadManager", "OfflineActiveDownloadManager.pickFirstAvailableAweme(), normal start");
            List listLJIIZILJ = LJIIZILJ();
            if (!linkedHashSet.isEmpty()) {
                Iterator it = ((ArrayList) listLJIIZILJ).iterator();
                while (true) {
                    if (it.hasNext()) {
                        awemeLJJI = (Aweme) it.next();
                        String mixId2 = awemeLJJI.getMixId();
                        if (!CollectionsKt___CollectionsKt.contains(linkedHashSet, awemeLJJI.getAid()) && !LIZIZ.contains(mixId2) && !((ConcurrentHashSet) LJIILL.getValue()).contains(awemeLJJI.getAid())) {
                            break;
                        }
                    } else {
                        awemeLJJI = null;
                        break;
                    }
                }
                if (C1699130uCy.LJIIIIZZ(awemeLJJI)) {
                    awemeLJJI = LJJI(awemeLJJI, listLJIIZILJ, linkedHashSet);
                }
                if (!z) {
                    LJI(awemeLJJI, linkedHashSet, linkedHashSet2);
                }
                C1240950iHy c1240950iHy3 = C1240950iHy.LIZIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("OfflineActiveDownloadManager.pickFirstAvailableAweme(), normal end, has playerIds, cost = ");
                sb3.append(System.currentTimeMillis() - jCurrentTimeMillis2);
                c1240950iHy3.debug("OfflineDownloadManager", StringBuilderCache.release(sb3));
                return awemeLJJI;
            }
            Object objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) listLJIIZILJ);
            if (C1699130uCy.LJIIIIZZ((Aweme) objFirstOrNull)) {
                objFirstOrNull = LJJI((Aweme) objFirstOrNull, listLJIIZILJ, linkedHashSet);
            }
            if (!z) {
                LJI((Aweme) objFirstOrNull, linkedHashSet, linkedHashSet2);
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("OfflineActiveDownloadManager.pickFirstAvailableAweme(), normal end, no playerIds, cost = ");
            sb4.append(System.currentTimeMillis() - jCurrentTimeMillis2);
            c1240950iHy2.debug("OfflineDownloadManager", StringBuilderCache.release(sb4));
            return (Aweme) objFirstOrNull;
        } catch (Exception e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.f.ca.of.dow3.man.off2", "pic2firavaaw", "java/lang/Exception", ProfileManager.VERSION);
            C1240950iHy c1240950iHy4 = C1240950iHy.LIZIZ;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("pickFirstAvailableAweme: error, \n");
            sb5.append(e4);
            c1240950iHy4.error("OfflineDownloadManager", StringBuilderCache.release(sb5), null);
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x01f6, code lost:
    
        r1 = r22.getVideo();
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x01fa, code lost:
    
        if (r1 == null) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x01fc, code lost:
    
        r1.bitRateAudio = kotlin.collections.CollectionsKt__CollectionsKt.mutableListOf(r2);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v86, types: [com.ss.android.ugc.aweme.feed.model.BitRate[], java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r1v19, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r1v20, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11, types: [com.ss.android.ugc.aweme.feed.model.BitRate, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJJIIZ(com.ss.android.ugc.aweme.feed.model.Aweme r22) {
        /*
            Method dump skipped, instructions count: 879
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.manager.OfflineActiveDownloadManager.LJJIIZ(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    public static void LJJIJIIJI(Aweme aweme, String str) {
        ALambdaS203S1100000_27 aLambdaS203S1100000_27 = new ALambdaS203S1100000_27(str, aweme, 10);
        if (C1499605nD.LIZ) {
            Task.callInBackground(new ACallableS427S0100000_40((Function0) aLambdaS203S1100000_27, 6));
        } else {
            Task.call(new ACallableS427S0100000_40((Function0) aLambdaS203S1100000_27, 6));
        }
    }

    public static void LJIL(final Aweme aweme, List list) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        LJII(3, aweme);
        CollectionsKt__MutableCollectionsKt.removeAll(LIZLLL, new Function1<Aweme, Boolean>() { // from class: com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.manager.OfflineActiveDownloadManager$pauseAndStartNext$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Aweme aweme2) {
                return Boolean.valueOf(Intrinsics.areEqual(aweme2.getAid(), aweme.getAid()));
            }
        });
        ConcurrentHashSet<Aweme> concurrentHashSet = LIZJ;
        concurrentHashSet.add(aweme);
        DownLoadUtils.LIZ.getClass();
        if (NetworkStateManager.getInstance().LIZJ() && NetworkStateManager.getInstance().LIZ()) {
            Iterator<Aweme> it = concurrentHashSet.iterator();
            while (it.hasNext()) {
                Aweme next = it.next();
                String aid = next.getAid();
                if (aid != null) {
                    Integer num = LJFF.get(aid);
                    if (list == null || !CollectionsKt___CollectionsKt.contains(list, num)) {
                        if (num != null && (num.intValue() == 1 || num.intValue() == 6 || num.intValue() == 7)) {
                            LIZJ.remove(next);
                            LJFF(next);
                            return;
                        }
                    }
                }
            }
        }
    }

    public static void LJJIIJZLJL(final Aweme aweme, final boolean z) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        LJII(3, aweme);
        String aid = aweme.getAid();
        if (aid != null) {
            LJFF.remove(aid);
            LJIIIIZZ.remove(aid);
        }
        ConcurrentHashSet<Aweme> concurrentHashSet = LIZJ;
        CollectionsKt__MutableCollectionsKt.removeAll(concurrentHashSet, new Function1<Aweme, Boolean>() { // from class: com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.manager.OfflineActiveDownloadManager$removeDownloadingAweme$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Aweme aweme2) {
                return Boolean.valueOf(Intrinsics.areEqual(aweme2.getAid(), aweme.getAid()));
            }
        });
        ConcurrentHashSet<Aweme> concurrentHashSet2 = LIZLLL;
        CollectionsKt__MutableCollectionsKt.removeAll(concurrentHashSet2, new Function1<Aweme, Boolean>() { // from class: com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.manager.OfflineActiveDownloadManager$removeDownloadingAweme$3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Aweme aweme2) {
                return Boolean.valueOf(Intrinsics.areEqual(aweme2.getAid(), aweme.getAid()));
            }
        });
        EventBusWrapper.post(new C1500905nQ(concurrentHashSet2.size() + concurrentHashSet.size(), 0));
        Task.call(new Callable() { // from class: X.0jiB
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String originUri;
                try {
                    OfflineActiveDownloadManager offlineActiveDownloadManager = OfflineActiveDownloadManager.LIZ;
                    OfflineActiveDownloadManager.LJIIIIZZ(aweme, "downloading_pb_cache", true);
                    if (!z) {
                        OfflineReportEvent.LJIIJJI(1, aweme);
                    }
                    if (C1699130uCy.LJIIIIZZ(aweme)) {
                        EventBusWrapper.post(new C1510505oy(aweme, 0));
                    }
                    SimVideoUrlModel simVideoUrlModelLIZJ = C13S7.LIZJ(null, aweme);
                    if (simVideoUrlModelLIZJ == null || (originUri = simVideoUrlModelLIZJ.getOriginUri()) == null) {
                        return null;
                    }
                    C13J7.LIZ().LJJI(originUri);
                    return originUri;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ca.of.dow3.man.OfflineActiveDownloadManager$removeDownloadingAweme$4", "cal", "java/lang/Exception", ProfileManager.VERSION);
                    C1240950iHy c1240950iHy = C1240950iHy.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("removeAweme: error, ");
                    sb.append(e.getMessage());
                    c1240950iHy.error("OfflineDownloadManager", StringBuilderCache.release(sb), null);
                    return Unit.INSTANCE;
                }
            }
        });
    }

    public final void LJJIJL(List<? extends Aweme> list, boolean z) {
        ArrayList arrayList = (ArrayList) list;
        if (arrayList.isEmpty()) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Aweme aweme = (Aweme) it.next();
            aweme.setAwemeType(-1);
            aweme.canCacheToLocal = false;
            if (z) {
                LJJIIJ(this, aweme, false, true, 2);
                LJJIIJZLJL(aweme, false);
            } else {
                LJIJ.add(aweme);
                String aid = aweme.getAid();
                if (aid != null) {
                    ((ConcurrentHashSet) LJIILL.getValue()).add(aid);
                }
            }
        }
        Schedulers.io().scheduleDirect(new Runnable() { // from class: X.13Jr
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Keva repo = Keva.getRepo("OFFLINE_ACTIVE_DOWNLOAD");
                OfflineActiveDownloadManager offlineActiveDownloadManager = OfflineActiveDownloadManager.LIZ;
                repo.storeStringSet("recall_aid", (ConcurrentHashSet) OfflineActiveDownloadManager.LJIILL.getValue());
            }
        });
    }

    public static void LJII(int i, Aweme aweme) {
        ConcurrentHashMap<String, Integer> concurrentHashMap;
        Integer num;
        Integer num2;
        C1240950iHy c1240950iHy = C1240950iHy.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doPause(), aweme = ");
        sb.append(aweme.getAid());
        sb.append(", ");
        sb.append(aweme.getDesc());
        c1240950iHy.debug("OfflineDownloadManager", StringBuilderCache.release(sb));
        EventBusWrapper.post(new C1510505oy(aweme, i));
        String aid = aweme.getAid();
        if (aid != null) {
            if (i == 3) {
                LJFF.put(aid, 3);
            } else if (i == 4) {
                ConcurrentHashMap<String, Integer> concurrentHashMap2 = LJFF;
                Integer num3 = concurrentHashMap2.get(aid);
                if (num3 == null || num3.intValue() != 3) {
                    concurrentHashMap2.put(aid, 4);
                }
            } else if (i == 8 && (((num = (concurrentHashMap = LJFF).get(aid)) == null || num.intValue() != 3) && ((num2 = concurrentHashMap.get(aid)) == null || num2.intValue() != 4))) {
                concurrentHashMap.put(aid, 8);
            }
            SimVideoUrlModel simVideoUrlModel = LJIIIIZZ.get(aid);
            if (simVideoUrlModel != null) {
                C13J7.LIZ().LJJIFFI(simVideoUrlModel);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0068, code lost:
    
        if (new java.io.File(com.bytedance.memoryx.StringBuilderCache.release(r2)).exists() != false) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(com.ss.android.ugc.aweme.feed.model.Aweme r14, java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 1099
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.manager.OfflineActiveDownloadManager.LIZLLL(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String):void");
    }

    public static final void LJ(File file, String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LJIJI());
        sb.append(File.separator);
        sb.append(str);
        sb.append(".mdl");
        File file2 = new File(StringBuilderCache.release(sb));
        AhaUtil.Companion.getClass();
        C2376081Ht5.LIZ(file, file2);
        C1240950iHy c1240950iHy = C1240950iHy.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("doCopyFile: after copy , dest file isExist = ");
        sb2.append(file2.exists());
        sb2.append(", file size = ");
        sb2.append(file2.length());
        sb2.append(", source = ");
        sb2.append(str2);
        c1240950iHy.info("OfflineDownloadManager", StringBuilderCache.release(sb2));
    }

    public static void LJI(Aweme aweme, Set set, Set set2) {
        if (aweme == null) {
            return;
        }
        String aid = aweme.getAid();
        if (aid != null) {
            set.add(aid);
            set2.add(aid);
        }
        String mixId = aweme.getMixId();
        if (!TextUtils.isEmpty(mixId)) {
            LIZIZ.add(mixId);
        }
        Lazy lazy = OfflineKevaUtils.LIZ;
        OfflineKevaUtils.LJIILJJIL(MapsKt__MapsKt.mutableMapOf(TuplesKt.to(LJIJJ, set)));
        OfflineKevaUtils.LJIILL(MapsKt__MapsKt.mutableMapOf(TuplesKt.to(LJIJJ, set2)));
    }

    public static final Aweme LJJI(Aweme aweme, List<? extends Aweme> list, Set<String> set) {
        Object mixId;
        ArrayList arrayList = new ArrayList();
        Iterator<? extends Aweme> it = list.iterator();
        while (true) {
            mixId = null;
            if (!it.hasNext()) {
                break;
            }
            Aweme next = it.next();
            String mixId2 = next.getMixId();
            if (aweme != null) {
                mixId = aweme.getMixId();
            }
            if (Intrinsics.areEqual(mixId2, mixId)) {
                arrayList.add(next);
            }
        }
        Iterator it2 = CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS56S0000000_2(6)).iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next2 = it2.next();
            Aweme aweme2 = (Aweme) next2;
            if (!CollectionsKt___CollectionsKt.contains(set, aweme2.getAid()) && !((ConcurrentHashSet) LJIILL.getValue()).contains(aweme2.getAid())) {
                mixId = next2;
                break;
            }
        }
        return (Aweme) mixId;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x01f2 A[Catch: Exception -> 0x026d, TryCatch #0 {Exception -> 0x026d, blocks: (B:25:0x00d4, B:27:0x00da, B:29:0x00e0, B:38:0x00f0, B:40:0x00ff, B:45:0x0113, B:46:0x0117, B:48:0x011b, B:52:0x0123, B:56:0x012c, B:57:0x0130, B:59:0x0134, B:61:0x0138, B:87:0x0188, B:89:0x01bd, B:91:0x01c3, B:106:0x01f2, B:108:0x01f6, B:115:0x0204, B:117:0x020a, B:119:0x0218, B:121:0x0233, B:123:0x0239, B:125:0x023f, B:127:0x024f, B:128:0x0268, B:64:0x0140, B:66:0x0146, B:67:0x0148, B:69:0x0150, B:71:0x0158, B:73:0x015e, B:75:0x0166, B:77:0x016c, B:78:0x0170, B:80:0x0176, B:82:0x017a, B:84:0x0182, B:86:0x0186, B:94:0x01ca, B:96:0x01d2, B:98:0x01d8, B:100:0x01e0, B:102:0x01e6), top: B:149:0x00d4 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00f0 A[Catch: Exception -> 0x026d, TRY_ENTER, TryCatch #0 {Exception -> 0x026d, blocks: (B:25:0x00d4, B:27:0x00da, B:29:0x00e0, B:38:0x00f0, B:40:0x00ff, B:45:0x0113, B:46:0x0117, B:48:0x011b, B:52:0x0123, B:56:0x012c, B:57:0x0130, B:59:0x0134, B:61:0x0138, B:87:0x0188, B:89:0x01bd, B:91:0x01c3, B:106:0x01f2, B:108:0x01f6, B:115:0x0204, B:117:0x020a, B:119:0x0218, B:121:0x0233, B:123:0x0239, B:125:0x023f, B:127:0x024f, B:128:0x0268, B:64:0x0140, B:66:0x0146, B:67:0x0148, B:69:0x0150, B:71:0x0158, B:73:0x015e, B:75:0x0166, B:77:0x016c, B:78:0x0170, B:80:0x0176, B:82:0x017a, B:84:0x0182, B:86:0x0186, B:94:0x01ca, B:96:0x01d2, B:98:0x01d8, B:100:0x01e0, B:102:0x01e6), top: B:149:0x00d4 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0140 A[Catch: Exception -> 0x026d, TryCatch #0 {Exception -> 0x026d, blocks: (B:25:0x00d4, B:27:0x00da, B:29:0x00e0, B:38:0x00f0, B:40:0x00ff, B:45:0x0113, B:46:0x0117, B:48:0x011b, B:52:0x0123, B:56:0x012c, B:57:0x0130, B:59:0x0134, B:61:0x0138, B:87:0x0188, B:89:0x01bd, B:91:0x01c3, B:106:0x01f2, B:108:0x01f6, B:115:0x0204, B:117:0x020a, B:119:0x0218, B:121:0x0233, B:123:0x0239, B:125:0x023f, B:127:0x024f, B:128:0x0268, B:64:0x0140, B:66:0x0146, B:67:0x0148, B:69:0x0150, B:71:0x0158, B:73:0x015e, B:75:0x0166, B:77:0x016c, B:78:0x0170, B:80:0x0176, B:82:0x017a, B:84:0x0182, B:86:0x0186, B:94:0x01ca, B:96:0x01d2, B:98:0x01d8, B:100:0x01e0, B:102:0x01e6), top: B:149:0x00d4 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIIIZZ(com.ss.android.ugc.aweme.feed.model.Aweme r15, java.lang.String r16, boolean r17) {
        /*
            Method dump skipped, instructions count: 839
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.manager.OfflineActiveDownloadManager.LJIIIIZZ(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, boolean):void");
    }

    public static void LJJIIJ(OfflineActiveDownloadManager offlineActiveDownloadManager, final Aweme aweme, boolean z, boolean z2, int i) {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        offlineActiveDownloadManager.getClass();
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (C1699130uCy.LJIIIIZZ(aweme) && !z2) {
            ConcurrentHashSet<Aweme> concurrentHashSet = LJ;
            ArrayList arrayList = new ArrayList();
            Iterator<Aweme> it = concurrentHashSet.iterator();
            while (it.hasNext()) {
                Aweme next = it.next();
                if (Intrinsics.areEqual(next.getMixId(), aweme.getMixId())) {
                    arrayList.add(next);
                }
            }
            CollectionsKt__MutableCollectionsKt.removeAll(LJ, new ALambdaS888S0100000_4(aweme, 197));
            if (!z) {
                OfflineReportEvent.LJIIJJI(arrayList.size(), aweme);
            }
            Task.call(new ACallableS414S0100000_27(arrayList, 11));
            return;
        }
        CollectionsKt__MutableCollectionsKt.removeAll(LJ, new Function1<Aweme, Boolean>() { // from class: com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.manager.OfflineActiveDownloadManager$removeDownloadedAweme$3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Aweme aweme2) {
                return Boolean.valueOf(Intrinsics.areEqual(aweme2.getAid(), aweme.getAid()));
            }
        });
        if (!z) {
            OfflineReportEvent.LJIIJJI(1, aweme);
        }
        Task.call(new ACallableS414S0100000_27(aweme, 12));
    }
}
