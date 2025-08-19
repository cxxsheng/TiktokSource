package com.bytedance.locallife.aweme.groupon.guesslike.perf.preload;

import X.AbstractC977160bQV;
import X.C1002310c54;
import X.C967850bBU;
import X.C968010bBk;
import X.C968020bBl;
import X.C968050bBo;
import X.C973900bLF;
import X.C974340bLx;
import X.C977220bQb;
import X.C991430bnW;
import X.InterfaceC973870bLC;
import X.InterfaceC985750beM;
import X.RunnableC973880bLD;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.keva.Keva;
import com.bytedance.locallife.aweme.groupon.guesslike.perf.GuessLikePerfManager;
import com.bytedance.locallife.aweme.groupon.guesslike.perf.preload.PreloadAbility;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.bizmodule.diamond.preload.TriggerAction;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.ALambdaS496S0200000_23;
import kotlin.jvm.internal.ALambdaS960S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class PreloadAbility extends AbstractC977160bQV {
    public static final List<String> LJFF = new ArrayList();
    public final C967850bBU LIZIZ;
    public final Map<String, Integer> LIZJ;
    public final Map<C968050bBo, List<C973900bLF>> LIZLLL;
    public final RunnableC973880bLD LJ;

    public final void LJIIIIZZ() {
        synchronized (this.LIZJ) {
            ((LinkedHashMap) this.LIZJ).clear();
        }
    }

    @Override // X.AbstractC977160bQV
    public final void LIZ() {
        RunnableC973880bLD runnableC973880bLD = this.LJ;
        if (runnableC973880bLD != null) {
            synchronized (runnableC973880bLD.c) {
                if (!runnableC973880bLD.c.isEmpty()) {
                    runnableC973880bLD.f.schedule(runnableC973880bLD, 0L, TimeUnit.SECONDS);
                }
            }
        }
    }

    @Override // X.AbstractC977160bQV
    public final void LIZIZ() {
        RunnableC973880bLD runnableC973880bLD = this.LJ;
        if (runnableC973880bLD != null) {
            runnableC973880bLD.h = true;
        }
        synchronized (this.LIZLLL) {
            Collection collectionValues = ((LinkedHashMap) this.LIZLLL).values();
            if (collectionValues != null) {
                Iterator it = collectionValues.iterator();
                while (it.hasNext()) {
                    Iterator it2 = ((List) it.next()).iterator();
                    while (it2.hasNext()) {
                        InterfaceC973870bLC interfaceC973870bLC = ((C973900bLF) it2.next()).LIZ;
                        if (interfaceC973870bLC != null) {
                            interfaceC973870bLC.LJIILLIIL();
                        }
                    }
                }
            }
        }
        LJIIIIZZ();
    }

    public static List LJ(PreloadAbility preloadAbility) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        preloadAbility.getClass();
        ArrayList arrayList = new ArrayList();
        ALambdaS496S0200000_23 aLambdaS496S0200000_23 = new ALambdaS496S0200000_23(linkedHashMap, (Map<String, Integer>) arrayList, (List<C968010bBk>) 21);
        List<C968020bBl> listLIZ = preloadAbility.LIZIZ.LIZ();
        if (listLIZ != null) {
            Iterator<T> it = listLIZ.iterator();
            while (it.hasNext()) {
                aLambdaS496S0200000_23.invoke(it.next());
            }
        }
        return arrayList;
    }

    public final void LJII(String str) {
        int iIntValue;
        synchronized (this.LIZJ) {
            Map<String, Integer> map = this.LIZJ;
            Integer num = (Integer) ((LinkedHashMap) map).get(str);
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            map.put(str, Integer.valueOf(iIntValue + 1));
        }
    }

    public final void LJIIJ(final String schema, final String str) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        if (str == null || this.LIZIZ.LIZIZ() != 1) {
            return;
        }
        List<String> list = LJFF;
        synchronized (list) {
            if (((ArrayList) list).contains(schema)) {
                return;
            }
            ((ArrayList) list).add(schema);
            Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0bLB
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    PreloadAbility preloadAbility = this.a;
                    String str2 = schema;
                    String str3 = str;
                    try {
                        Keva repo = Keva.getRepo("keva_repo_life_feeds_preload_record");
                        StringBuilder sb = new StringBuilder("card_data_cache_");
                        sb.append(preloadAbility.LIZ.LIZIZ);
                        sb.append('_');
                        int length = str2.length();
                        int i = 0;
                        if (length > 0) {
                            int iCharAt = 0;
                            do {
                                iCharAt = (iCharAt * 31) + str2.charAt(i);
                                i++;
                            } while (i < length);
                            i = iCharAt;
                        }
                        sb.append(i);
                        repo.storeString(sb.toString(), str3);
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.gue.per1.pre1.PreloadAbility$saveCardCacheData$2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreloadAbility(C977220bQb pagePerfContext, C967850bBU config) {
        Object objCreateFailure;
        super(pagePerfContext);
        Intrinsics.checkNotNullParameter(pagePerfContext, "pagePerfContext");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZIZ = config;
        this.LIZJ = new LinkedHashMap();
        this.LIZLLL = new LinkedHashMap();
        if (config.LIZIZ() == 1) {
            String str = pagePerfContext.LIZIZ;
            GuessLikePerfManager guessLikePerfManager = GuessLikePerfManager.LIZ;
            if (!Intrinsics.areEqual(str, GuessLikePerfManager.LIZIZ())) {
                try {
                    this.LJ = new RunnableC973880bLD(pagePerfContext.LIZ, pagePerfContext, pagePerfContext.LIZIZ, LJ(this), TriggerAction.INPAGE, new ALambdaS960S0100000_23(this, 5));
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.gue.per1.pre1.pre129", "<i", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    Ensure.ensureNotReachHere(thM1869exceptionOrNullimpl);
                }
            }
        }
    }

    public final void LJI(C968050bBo c968050bBo, C973900bLF c973900bLF) {
        synchronized (this.LIZLLL) {
            if (c973900bLF == null) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("预加载产物放入缓存池，对应的scene为");
            sb.append(this.LIZ.LIZIZ);
            sb.append(",key为");
            sb.append(c968050bBo);
            sb.append(",预加载产物为");
            sb.append(c973900bLF);
            String msg = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullParameter(msg, "msg");
            List list = (List) ((LinkedHashMap) this.LIZLLL).get(c968050bBo);
            if (list == null) {
                this.LIZLLL.put(c968050bBo, CollectionsKt__CollectionsKt.mutableListOf(c973900bLF));
            } else {
                list.add(c973900bLF);
            }
        }
    }

    public final InterfaceC973870bLC LJFF(C991430bnW c991430bnW, String url) {
        InterfaceC985750beM interfaceC985750beM;
        NearbyPageType pageType;
        Intrinsics.checkNotNullParameter(url, "url");
        if (c991430bnW != null && (interfaceC985750beM = c991430bnW.h) != null && (pageType = interfaceC985750beM.getPageType()) != null) {
            C974340bLx c974340bLx = C974340bLx.LIZ;
            InterfaceC973870bLC interfaceC973870bLCLJ = C974340bLx.LJ(this.LIZ.LIZ, pageType, url);
            if (interfaceC973870bLCLJ != null) {
                return interfaceC973870bLCLJ;
            }
        }
        if (this.LIZIZ.LIZIZ() != 1) {
            LJIIIZ(url, -1, null);
            return null;
        }
        LJII(url);
        synchronized (this.LIZLLL) {
            List list = (List) ((LinkedHashMap) this.LIZLLL).get(new C968050bBo(url));
            if (list != null && !list.isEmpty()) {
                C973900bLF c973900bLF = (C973900bLF) list.remove(0);
                InterfaceC973870bLC interfaceC973870bLC = c973900bLF.LIZ;
                if (interfaceC973870bLC == null) {
                    LJIIIZ(url, -4, null);
                    return null;
                }
                if (!interfaceC973870bLC.isPreloadSuccess()) {
                    LJIIIZ(url, -5, null);
                    return null;
                }
                InterfaceC973870bLC interfaceC973870bLC2 = c973900bLF.LIZ;
                LJIIIZ(url, 1, c973900bLF.LIZIZ);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("触发了获取缓存，对应的scene为");
                sb.append(this.LIZ.LIZIZ);
                sb.append(",url为");
                sb.append(url);
                sb.append(",预加载产物为");
                sb.append(interfaceC973870bLC2);
                String msg = StringBuilderCache.release(sb);
                Intrinsics.checkNotNullParameter(msg, "msg");
                return interfaceC973870bLC2;
            }
            LJIIIZ(url, -3, null);
            return null;
        }
    }

    public final void LJIIIZ(final String str, final int i, final TriggerAction triggerAction) {
        int iLIZ;
        int iIntValue;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("获取预加载容器，code:");
        sb.append(i);
        sb.append(",url:");
        sb.append(str);
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
        List<C968020bBl> listLIZ = this.LIZIZ.LIZ();
        if (listLIZ != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLIZ) {
                if (Intrinsics.areEqual(((C968020bBl) obj).LIZIZ(), str)) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            iLIZ = 0;
            while (it.hasNext()) {
                iLIZ += ((C968020bBl) it.next()).LIZ();
            }
        } else {
            iLIZ = 0;
        }
        synchronized (this.LIZJ) {
            Integer num = (Integer) ((LinkedHashMap) this.LIZJ).get(str);
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            if (iIntValue > iLIZ) {
                return;
            }
            ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: com.bytedance.locallife.aweme.groupon.guesslike.perf.preload.PreloadAbility$reportPreloadContainerGetResult$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("result", String.valueOf(i)), TuplesKt.to(Scene.SCENE_SERVICE, this.LIZ.LIZIZ), TuplesKt.to("load_url", str));
                    TriggerAction triggerAction2 = triggerAction;
                    int i2 = i;
                    PreloadAbility preloadAbility = this;
                    if (triggerAction2 != null) {
                        mapMutableMapOf.put("trigger_action", triggerAction2.name());
                    }
                    if (i2 != 1) {
                        synchronized (preloadAbility.LIZLLL) {
                            mapMutableMapOf.put("preload_urls", CollectionsKt___CollectionsKt.joinToString$default(((LinkedHashMap) preloadAbility.LIZLLL).keySet(), null, null, null, 0, null, AFLambdaS381S0000000_23.get$arr$(95), 31, null));
                        }
                    }
                    C1002310c54.LIZJ("life_mall_lynx_preload_result", mapMutableMapOf);
                }
            });
        }
    }
}
