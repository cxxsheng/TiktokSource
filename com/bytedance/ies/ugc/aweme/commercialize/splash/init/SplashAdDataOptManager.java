package com.bytedance.ies.ugc.aweme.commercialize.splash.init;

import X.AnonymousClass1980;
import X.C1241150iII;
import X.C1276150jCk;
import X.C18QT;
import X.C18TA;
import X.C18TH;
import X.C18WR;
import X.C21342218Xh;
import X.C21342318Xi;
import X.C490401op;
import X.InterfaceC1569450qpo;
import X.InterfaceC21332618Tp;
import Y.ACallableS137S0200000_44;
import android.content.Context;
import android.content.SharedPreferences;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ad.splash.unit.resource.ComplianceStyleResourceManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.io.FilesKt__FileTreeWalkKt;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.ALambdaS60S1000000_9;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class SplashAdDataOptManager implements InterfaceC21332618Tp {
    public static final long LJII;
    public static final long LJIIIIZZ;
    public InterfaceC1569450qpo LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(586));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(73));
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(99));
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 30));
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 73));
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 31));

    @Override // X.InterfaceC21332618Tp
    public final void LJ() {
    }

    @Override // X.InterfaceC21332618Tp
    public final InterfaceC1569450qpo LJIIL() {
        return this.LIZ;
    }

    public final C18QT LJIJI() {
        return (C18QT) this.LJ.getValue();
    }

    public final SplashMetaInfoCache LJIJJ() {
        return (SplashMetaInfoCache) this.LIZLLL.getValue();
    }

    public final SplashVideoCache LJIJJLI() {
        return (SplashVideoCache) this.LJI.getValue();
    }

    static {
        TimeUnit timeUnit = TimeUnit.DAYS;
        LJII = timeUnit.toMillis(3L);
        LJIIIIZZ = timeUnit.toMillis(14L);
    }

    @Override // X.InterfaceC21332618Tp
    public final void LIZLLL() {
        C1276150jCk.LIZJ = true;
        C1276150jCk.LIZ.add("SCENE_COMMERCE_SPLASH");
        SplashVideoCache splashVideoCacheLJIJJLI = LJIJJLI();
        ((Keva) splashVideoCacheLJIJJLI.LIZIZ.getValue()).clear();
        ((Keva) splashVideoCacheLJIJJLI.LIZJ.getValue()).clear();
        File[] fileArrListFiles = new File(splashVideoCacheLJIJJLI.LIZ).listFiles();
        if (fileArrListFiles != null) {
            Iterator it = ArrayIteratorKt.iterator(fileArrListFiles);
            while (it.hasNext()) {
                File file = (File) it.next();
                if (file.exists() && file.isFile()) {
                    SplashAdLogger splashAdLogger = SplashAdLogger.PICK;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("force clean video file name = ");
                    sb.append(file.getName());
                    splashAdLogger.d("winter_splash_json", StringBuilderCache.release(sb));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                }
            }
        }
        if (splashVideoCacheLJIJJLI.LIZLLL) {
            splashVideoCacheLJIJJLI.LIZ().clear();
            splashVideoCacheLJIJJLI.LIZLLL = false;
        }
        C1276150jCk.LIZJ = true;
        C1276150jCk.LIZ.remove("SCENE_COMMERCE_SPLASH");
    }

    @Override // X.InterfaceC21332618Tp
    public final void LJI() {
        List listEmptyList;
        ArrayList arrayList;
        long j = ((SharedPreferences) this.LIZJ.getValue()).getLong("awesome_splash_last_clean_time", 0L);
        if (j == 0 || System.currentTimeMillis() - j >= LJII) {
            ((SharedPreferences) this.LIZJ.getValue()).edit().putLong("awesome_splash_last_clean_time", System.currentTimeMillis()).apply();
            ConcurrentHashMap<String, C18TA> concurrentHashMapLIZ = LJIJJ().LIZ();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, C18TA> entry : concurrentHashMapLIZ.entrySet()) {
                if (entry.getValue().LIZLLL >= System.currentTimeMillis() / 1000) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            ArrayList arrayList2 = new ArrayList(linkedHashMap.size());
            Iterator it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                arrayList2.add(((C18TA) ((Map.Entry) it.next()).getValue()).LIZ);
            }
            List list = CollectionsKt___CollectionsKt.toList(arrayList2);
            ConcurrentHashMap<String, C18TA> concurrentHashMapLIZ2 = LJIJJ().LIZ();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry<String, C18TA> entry2 : concurrentHashMapLIZ2.entrySet()) {
                if (entry2.getValue().LIZLLL >= System.currentTimeMillis() / 1000) {
                    linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                }
            }
            List<String> list2 = CollectionsKt___CollectionsKt.toList(linkedHashMap2.keySet());
            SplashVideoCache splashVideoCacheLJIJJLI = LJIJJLI();
            long j2 = LJIIIIZZ;
            splashVideoCacheLJIJJLI.getClass();
            C1241150iII.LIZIZ(j2, splashVideoCacheLJIJJLI.LIZ, list);
            C18QT c18qtLJIJI = LJIJI();
            c18qtLJIJI.getClass();
            String absolutePath = new File(c18qtLJIJI.LIZ, "awemeOpt").getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            C1241150iII.LIZ(j2, absolutePath);
            List listListOf = CollectionsKt__CollectionsJVMKt.listOf(c18qtLJIJI.LIZLLL);
            if (list2 != null) {
                listEmptyList = list2;
            } else {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            C1241150iII.LIZIZ(j2, c18qtLJIJI.LIZIZ, CollectionsKt___CollectionsKt.plus((Collection) listListOf, (Iterable) listEmptyList));
            if (list2 != null) {
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                for (String str : list2) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append("_infos");
                    arrayList.add(StringBuilderCache.release(sb));
                }
            } else {
                arrayList = null;
            }
            C1241150iII.LIZIZ(j2, c18qtLJIJI.LIZJ, arrayList);
            try {
                C1241150iII.LIZJ(new File(c18qtLJIJI.LIZIZ, c18qtLJIJI.LIZLLL));
                C1241150iII.LIZJ(new File(c18qtLJIJI.LIZJ));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.com1.spl.ini.spl38", "checkAndForceClean", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
            }
            SplashResourceCache splashResourceCache = (SplashResourceCache) this.LJFF.getValue();
            long j3 = LJIIIIZZ;
            splashResourceCache.getClass();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(splashResourceCache.LIZ());
            sb2.append("/shake/imageInfo/");
            C1241150iII.LIZ(j3, StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(splashResourceCache.LIZ());
            sb3.append("/shake/shakeImage/");
            C1241150iII.LIZ(j3, StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(splashResourceCache.LIZ());
            sb4.append("/cny/pendant/icon/");
            C1241150iII.LIZ(j3, StringBuilderCache.release(sb4));
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(splashResourceCache.LIZ());
            sb5.append("/cny/turnarounds/image/");
            C1241150iII.LIZ(j3, StringBuilderCache.release(sb5));
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(splashResourceCache.LIZ());
            sb6.append("/cny/turnarounds/sound/");
            C1241150iII.LIZ(j3, StringBuilderCache.release(sb6));
        }
        ConcurrentHashMap<String, C18TA> concurrentHashMapLIZ3 = LJIJJ().LIZ();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Map.Entry<String, C18TA> entry3 : concurrentHashMapLIZ3.entrySet()) {
            if (entry3.getValue().LIZLLL < System.currentTimeMillis() / 1000) {
                linkedHashMap3.put(entry3.getKey(), entry3.getValue());
            }
        }
        ArrayList arrayList3 = new ArrayList(linkedHashMap3.size());
        for (Map.Entry entry4 : linkedHashMap3.entrySet()) {
            arrayList3.add(TuplesKt.to(entry4.getKey(), ((C18TA) entry4.getValue()).LIZ));
        }
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            Pair pair = (Pair) it2.next();
            String splashId = (String) pair.getFirst();
            String awemeId = (String) pair.getSecond();
            C18QT c18qtLJIJI2 = LJIJI();
            c18qtLJIJI2.getClass();
            Intrinsics.checkNotNullParameter(splashId, "splashId");
            Lazy lazy = SplashAwemeCacheOptHelper.LIZ;
            String parent = c18qtLJIJI2.LIZIZ;
            Intrinsics.checkNotNullParameter(parent, "parent");
            for (File file : SequencesKt___SequencesKt.filter(FilesKt__FileTreeWalkKt.walk$default(new File(parent), null, 1, null).maxDepth(1), new ALambdaS60S1000000_9(splashId, 0))) {
                try {
                    SplashAdLogger.COMMON.d("SplashAwemeCache", "delete " + file.getCanonicalPath());
                    Result.m1866constructorimpl(Boolean.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file)));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.com1.spl.ini.spl4", "del", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append(c18qtLJIJI2.LIZIZ);
            sb7.append(splashId);
            sb7.append(".json");
            if (new File(StringBuilderCache.release(sb7)).exists()) {
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append(c18qtLJIJI2.LIZIZ);
                sb8.append(splashId);
                sb8.append(".json");
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(StringBuilderCache.release(sb8)))) {
                    c18qtLJIJI2.LJ.remove(splashId);
                }
            }
            SplashMetaInfoCache splashMetaInfoCacheLJIJJ = LJIJJ();
            splashMetaInfoCacheLJIJJ.getClass();
            if (splashMetaInfoCacheLJIJJ.LIZIZ) {
                splashMetaInfoCacheLJIJJ.LIZ().remove(splashId);
            }
            splashMetaInfoCacheLJIJJ.LIZLLL.remove(splashId);
            ((Keva) splashMetaInfoCacheLJIJJ.LIZ.getValue()).erase(splashId);
            SplashVideoCache splashVideoCacheLJIJJLI2 = LJIJJLI();
            splashVideoCacheLJIJJLI2.getClass();
            C18TH c18thLIZJ = splashVideoCacheLJIJJLI2.LIZJ(splashId);
            if (c18thLIZJ != null) {
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append(splashVideoCacheLJIJJLI2.LIZ);
                sb9.append(c18thLIZJ.LIZJ);
                File file2 = new File(StringBuilderCache.release(sb9));
                if (file2.exists() && file2.isFile() && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2)) {
                    SplashAdLogger splashAdLogger = SplashAdLogger.COMMON;
                    StringBuilder sb10 = StringBuilderCache.get();
                    sb10.append("delete: ");
                    sb10.append(c18thLIZJ.LIZJ);
                    sb10.append(' ');
                    sb10.append(splashId);
                    sb10.append(' ');
                    sb10.append(c18thLIZJ.LIZ);
                    splashAdLogger.i("SplashVideoCache", StringBuilderCache.release(sb10));
                    ((Keva) splashVideoCacheLJIJJLI2.LIZIZ.getValue()).erase(c18thLIZJ.LIZ);
                    ((Keva) splashVideoCacheLJIJJLI2.LIZJ.getValue()).erase(splashId);
                    if (splashVideoCacheLJIJJLI2.LIZLLL) {
                        splashVideoCacheLJIJJLI2.LIZ().remove(c18thLIZJ.LIZ);
                    }
                }
            }
            SplashResourceCache splashResourceCache2 = (SplashResourceCache) this.LJFF.getValue();
            splashResourceCache2.getClass();
            Intrinsics.checkNotNullParameter(awemeId, "awemeId");
            String str2 = splashResourceCache2.LIZ() + "/shake/";
            String str3 = str2 + "shakeImage/" + awemeId;
            File file3 = new File(str2 + "imageInfo/" + awemeId);
            File file4 = new File(str3);
            if (file3.exists() && file3.isFile()) {
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file3);
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.ie.u.aw.com1.spl.ini.spl27", "del4awshares2", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e2);
                }
            }
            if (file4.exists() && file4.isFile()) {
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file4);
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.b.ie.u.aw.com1.spl.ini.spl27", "del4awshares2", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e3);
                }
            }
            SplashResourceMarker splashResourceMarker = (SplashResourceMarker) splashResourceCache2.LIZIZ.getValue();
            splashResourceMarker.getClass();
            ((Keva) splashResourceMarker.LIZ.getValue()).erase(splashId);
            C490401op.LJ.LIZ(splashId);
        }
    }

    @Override // X.InterfaceC21332618Tp
    public final void LJIILL(InterfaceC1569450qpo interfaceC1569450qpo) {
        this.LIZ = interfaceC1569450qpo;
    }

    @Override // X.InterfaceC21332618Tp
    public final boolean LIZ(String splashAdId) {
        Intrinsics.checkNotNullParameter(splashAdId, "splashAdId");
        return LJIJJLI().LIZLLL(splashAdId);
    }

    @Override // X.InterfaceC21332618Tp
    public final C18TA LJFF(String splashAdId) {
        Intrinsics.checkNotNullParameter(splashAdId, "splashAdId");
        return LJIJJ().LIZIZ(splashAdId);
    }

    @Override // X.InterfaceC21332618Tp
    public final Pair LJIIIZ(String splashAdId) {
        Intrinsics.checkNotNullParameter(splashAdId, "splashAdId");
        return new Pair(null, null);
    }

    @Override // X.InterfaceC21332618Tp
    public final Long LIZIZ(String str) {
        C18TA c18taLIZIZ;
        if (str == null || (c18taLIZIZ = LJIJJ().LIZIZ(str)) == null || !c18taLIZIZ.LJFF) {
            return null;
        }
        return Long.valueOf(c18taLIZIZ.LIZJ);
    }

    @Override // X.InterfaceC21332618Tp
    public final String LIZJ(VideoUrlModel videoUrlModel) {
        boolean z;
        SplashVideoCache splashVideoCacheLJIJJLI = LJIJJLI();
        splashVideoCacheLJIJJLI.getClass();
        String sourceId = videoUrlModel.getSourceId();
        String aKVar = videoUrlModel.getaK();
        if (aKVar != null && aKVar.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        return splashVideoCacheLJIJJLI.LIZIZ(sourceId, videoUrlModel.getUri(), videoUrlModel.getOriginUri(), !z);
    }

    @Override // X.InterfaceC21332618Tp
    public final void LJII(final String splashAdId) {
        Intrinsics.checkNotNullParameter(splashAdId, "splashAdId");
        SplashAdLogger splashAdLogger = SplashAdLogger.COMMON;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preloadAweme:");
        sb.append(splashAdId);
        splashAdLogger.i("SplashAdDataOptManager", StringBuilderCache.release(sb));
        ThreadMethodProxy.start(new TransmitThread(new Runnable() { // from class: X.18TB
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJIJI().LIZ(splashAdId, false);
            }
        }));
    }

    @Override // X.InterfaceC21332618Tp
    public final String LJIIJ(JSONObject jSONObject) {
        this.LJFF.getValue().getClass();
        ComplianceStyleResourceManager value = ComplianceStyleResourceManager.LIZ.getValue();
        C21342218Xh c21342218XhLIZ = C21342218Xh.LIZ(jSONObject);
        value.getClass();
        if (c21342218XhLIZ != null && c21342218XhLIZ.LIZJ() && C21342318Xi.LJIL(c21342218XhLIZ.LIZLLL, C18WR.LJII())) {
            return String.valueOf(C21342318Xi.LJIILLIIL(c21342218XhLIZ));
        }
        return "";
    }

    /* JADX WARN: Removed duplicated region for block: B:14:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025 A[RETURN] */
    @Override // X.InterfaceC21332618Tp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIILJJIL(java.lang.String r4) {
        /*
            r3 = this;
            java.lang.String r0 = "splashAdId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            com.bytedance.ies.ugc.aweme.commercialize.splash.init.SplashMetaInfoCache r2 = r3.LJIJJ()
            r2.getClass()
            boolean r0 = r2.LIZIZ
            r1 = 1
            if (r0 == 0) goto L26
            java.util.concurrent.ConcurrentHashMap r0 = r2.LIZ()
            boolean r0 = r0.containsKey(r4)
        L19:
            if (r0 == 0) goto L3b
        L1b:
            com.bytedance.ies.ugc.aweme.commercialize.splash.init.SplashVideoCache r0 = r3.LJIJJLI()
            boolean r0 = r0.LIZLLL(r4)
            if (r0 == 0) goto L3b
            return r1
        L26:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, X.18TA> r0 = r2.LIZLLL
            boolean r0 = r0.containsKey(r4)
            if (r0 != 0) goto L1b
            kotlin.Lazy r0 = r2.LIZ
            java.lang.Object r0 = r0.getValue()
            com.bytedance.keva.Keva r0 = (com.bytedance.keva.Keva) r0
            boolean r0 = r0.contains(r4)
            goto L19
        L3b:
            r1 = 0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.commercialize.splash.init.SplashAdDataOptManager.LJIILJJIL(java.lang.String):boolean");
    }

    @Override // X.InterfaceC21332618Tp
    public final List<String> LJIILLIIL(List<String> list) {
        boolean z;
        List<String> mutableList;
        if (list.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (z || (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list)) == null || mutableList.isEmpty()) {
            return null;
        }
        Set<String> setKeySet = LJIJJ().LIZ().keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        mutableList.retainAll(CollectionsKt___CollectionsKt.toList(setKeySet));
        return mutableList;
    }

    @Override // X.InterfaceC21332618Tp
    public final void preload(List<? extends Aweme> awesomeSplashAds) {
        Intrinsics.checkNotNullParameter(awesomeSplashAds, "awesomeSplashAds");
        SplashAdLogger splashAdLogger = SplashAdLogger.PICK;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preload() awesomeSplashAds ");
        sb.append(awesomeSplashAds.size());
        splashAdLogger.i("SplashAdDataOptManager", StringBuilderCache.release(sb));
        Task.callInBackground(new ACallableS137S0200000_44(this, awesomeSplashAds, 5));
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x026b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJ(final com.ss.android.ugc.aweme.feed.model.Aweme r19) {
        /*
            Method dump skipped, instructions count: 1238
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.commercialize.splash.init.SplashAdDataOptManager.LJIJ(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    @Override // X.InterfaceC21332618Tp
    public final Aweme LJIILIIL(String str, boolean z) {
        boolean z2;
        if (str != null && str.length() != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2 || LJIJJ().LIZIZ(str) == null) {
            return null;
        }
        return LJIJI().LIZ(str, z);
    }

    @Override // X.InterfaceC21332618Tp
    public final boolean LJIIIIZZ(String str, List<String> list) {
        if (str != null && !list.isEmpty()) {
            SplashResourceCache splashResourceCache = (SplashResourceCache) this.LJFF.getValue();
            splashResourceCache.getClass();
            SplashResourceMarker splashResourceMarker = (SplashResourceMarker) splashResourceCache.LIZIZ.getValue();
            splashResourceMarker.getClass();
            String string = ((Keva) splashResourceMarker.LIZ.getValue()).getString(str, "");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            if (CollectionsKt___CollectionsKt.toSet(StringsKt__StringsKt.split$default((CharSequence) string, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)).containsAll(list)) {
                return true;
            }
        }
        return false;
    }

    @Override // X.InterfaceC21332618Tp
    public final void LJIIZILJ(Context context, List<String> splashIds) {
        Aweme awemeLIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(splashIds, "splashIds");
        for (String str : splashIds) {
            C18TA c18taLIZIZ = LJIJJ().LIZIZ(str);
            if (c18taLIZIZ != null && c18taLIZIZ.LIZLLL >= System.currentTimeMillis() / 1000 && (awemeLIZ = LJIJI().LIZ(str, false)) != null) {
                AnonymousClass1980.onRawAdEvent(context, "download_video_count_splash_sdk", awemeLIZ, AnonymousClass1980.LJIIL(context, awemeLIZ));
                LJIJ(awemeLIZ);
            }
        }
    }

    @Override // X.InterfaceC21332618Tp
    public final String LJIIJJI(String str, String str2, String str3, boolean z) {
        return LJIJJLI().LIZIZ(str, str2, str3, z);
    }
}
