package com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.handler;

import X.C036U;
import X.C03RL;
import X.C03TO;
import X.C03TP;
import X.C03TT;
import X.RunnableC890203Td;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commercialize.feed.ThreadSafeLinkedHashMap;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.FirstFeedRequestSequenceConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.FirstFeedRequestSequenceData;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.ReadSequenceRecordInBackGroundConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.SingleColumnFeedSequenceListConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.bean.FixSizeThreadSafeLinkedHashMap;
import com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.handler.CommonReadSequenceHandler;
import com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.loader.KevaSequenceLoader;
import com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.utils.SequenceResultUtil;
import com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.utils.SequenceStatisticsCenter;
import com.ss.android.ugc.aweme.feed.service.ISingleColumnSequenceConfigProvider;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* loaded from: classes12.dex */
public abstract class CommonReadSequenceHandler extends CommonSequenceHandler<C03TT> implements C03RL {
    public final ConcurrentHashMap<String, ThreadSafeLinkedHashMap<String, C03TP>> LIZIZ = new ConcurrentHashMap<>();
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(435));
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(434));
    public Aweme LJ;
    public String LJFF;
    public long LJI;
    public long LJII;
    public long LJIIIIZZ;

    public void LIZJ(Aweme aweme, String tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
    }

    public void LJI(String tab, String awemeId) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.handler.CommonSequenceHandler
    public final CharSequence LJIIIZ() {
        return "read";
    }

    public Map<String, Object> LJIIJJI() {
        return null;
    }

    public abstract boolean LJIILIIL();

    public final KevaSequenceLoader LJIIL() {
        return (KevaSequenceLoader) this.LIZJ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.handler.CommonSequenceHandler
    public List<C03TT> LJII() {
        ArrayList arrayList = new ArrayList();
        ISingleColumnSequenceConfigProvider.LIZ.getClass();
        ServiceManager.get();
        Set setCom_ss_android_ugc_aweme_feed_service_ISingleColumnSequenceConfigProvider = MonsterSingleTon.com_ss_android_ugc_aweme_feed_service_ISingleColumnSequenceConfigProvider(true);
        if (setCom_ss_android_ugc_aweme_feed_service_ISingleColumnSequenceConfigProvider != null) {
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setCom_ss_android_ugc_aweme_feed_service_ISingleColumnSequenceConfigProvider, 10));
            Iterator it = setCom_ss_android_ugc_aweme_feed_service_ISingleColumnSequenceConfigProvider.iterator();
            while (it.hasNext()) {
                arrayList2.add(((ISingleColumnSequenceConfigProvider) it.next()).provideSequenceConfig());
            }
            arrayList.addAll(arrayList2);
        }
        arrayList.addAll(SingleColumnFeedSequenceListConfig.LIZ());
        return arrayList;
    }

    public final boolean LJIILL(Aweme aweme) {
        String aid;
        Aweme aweme2 = this.LJ;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        if (!TextUtils.equals(aid, aweme.getAid())) {
            if (this.LJI > 0) {
                this.LJII += System.currentTimeMillis() - this.LJI;
                this.LJI = 0L;
            }
            if (ReadSequenceRecordInBackGroundConfig.LIZ()) {
                ThreadPoolHelper.getBackgroundExecutor().submit(new Runnable() { // from class: X.03TV
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        CommonReadSequenceHandler commonReadSequenceHandler = this.a;
                        commonReadSequenceHandler.LJIIZILJ(commonReadSequenceHandler.LJIIIIZZ, commonReadSequenceHandler.LJII, commonReadSequenceHandler.LJ, commonReadSequenceHandler.LJFF);
                    }
                });
                return true;
            }
            LJIIZILJ(this.LJIIIIZZ, this.LJII, this.LJ, this.LJFF);
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC888103Si
    public final JSONArray LIZLLL(String key) {
        List listReversed;
        String aid;
        Intrinsics.checkNotNullParameter(key, "key");
        C03TT c03tt = LJIIIIZZ().get(key);
        if (c03tt == null) {
            return null;
        }
        if (c03tt.LJ > 0 && !LJIIL().LIZIZ(key) && ((FirstFeedRequestSequenceData) FirstFeedRequestSequenceConfig.LIZIZ.getValue()).getEnable()) {
            LJIIL().LIZJ(c03tt, this.LIZIZ);
        }
        ArrayList arrayList = new ArrayList();
        ThreadSafeLinkedHashMap<String, C03TP> threadSafeLinkedHashMap = this.LIZIZ.get(key);
        if (threadSafeLinkedHashMap != null && !threadSafeLinkedHashMap.isEmpty()) {
            Iterator it = new CopyOnWriteArrayList(threadSafeLinkedHashMap.keySet()).iterator();
            while (it.hasNext()) {
                C03TP c03tp = threadSafeLinkedHashMap.get(it.next());
                if (c03tp != null) {
                    if (!LJIILIIL()) {
                        String strLJ = c03tp.LJ();
                        Aweme aweme = this.LJ;
                        if (aweme != null) {
                            aid = aweme.getAid();
                        } else {
                            aid = null;
                        }
                        if (!TextUtils.equals(strLJ, aid)) {
                        }
                    }
                    arrayList.add(C03TP.LIZ(c03tp));
                    c03tp.LJIIJ();
                }
            }
            if (c03tt.LJ > 0) {
                KevaSequenceLoader kevaSequenceLoaderLJIIL = LJIIL();
                ConcurrentHashMap<String, ThreadSafeLinkedHashMap<String, C03TP>> map = this.LIZIZ;
                kevaSequenceLoaderLJIIL.getClass();
                Intrinsics.checkNotNullParameter(map, "map");
                ThreadPoolHelper.getBackgroundExecutor().submit(new RunnableC890203Td(c03tt, kevaSequenceLoaderLJIIL, map));
            }
        }
        Lazy lazy = SequenceResultUtil.LIZ;
        if (c03tt.LJIIJJI <= 0) {
            listReversed = CollectionsKt___CollectionsKt.toList(arrayList);
        } else {
            listReversed = CollectionsKt___CollectionsKt.reversed(arrayList);
        }
        return SequenceResultUtil.LIZIZ(listReversed, c03tt.LJIIIIZZ);
    }

    @Override // X.C03RL
    public final void LIZIZ(Aweme aweme, String tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (LJIILL(aweme)) {
            LJIJ(aweme, tab);
        } else {
            this.LJI = System.currentTimeMillis();
        }
    }

    @Override // X.C03RL
    public final void LJ(String tab, Aweme aweme) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        LJIILL(aweme);
        LJIJ(aweme, tab);
    }

    @Override // X.C03RL
    public final void LJIILJJIL(Aweme aweme, String tab) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        LJIILL(aweme);
        LJIJ(aweme, tab);
    }

    public final void LJIJ(Aweme aweme, String str) {
        this.LJFF = str;
        this.LJ = aweme;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.LJI = jCurrentTimeMillis;
        this.LJII = 0L;
        this.LJIIIIZZ = jCurrentTimeMillis;
    }

    @Override // X.C03RL
    public final void LIZ(Aweme aweme, String tab) {
        String aid;
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Aweme aweme2 = this.LJ;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        if (TextUtils.equals(aid, aweme.getAid()) && this.LJI > 0) {
            this.LJII += System.currentTimeMillis() - this.LJI;
            this.LJI = 0L;
        }
    }

    public final void LJIILLIIL(String lastTab, Aweme lastAweme, C03TP sequenceItemTobeAdd) {
        boolean z;
        Object objLIZIZ;
        Object objLIZIZ2;
        ThreadSafeLinkedHashMap<String, C03TP> threadSafeLinkedHashMap;
        Intrinsics.checkNotNullParameter(lastTab, "lastTab");
        Intrinsics.checkNotNullParameter(lastAweme, "lastAweme");
        Intrinsics.checkNotNullParameter(sequenceItemTobeAdd, "sequenceItemTobeAdd");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(lastTab);
        sb.append('-');
        sb.append(lastAweme.getAid());
        String strRelease = StringBuilderCache.release(sb);
        Set setKeySet = ((ThreadSafeLinkedHashMap) this.LIZLLL.getValue()).keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        int iIndexOf = CollectionsKt___CollectionsKt.indexOf(setKeySet, strRelease);
        if (iIndexOf > 0 && iIndexOf < ((ThreadSafeLinkedHashMap) this.LIZLLL.getValue()).keySet().size() - 1) {
            z = true;
        } else {
            z = false;
        }
        C03TP c03tp = (C03TP) ((ThreadSafeLinkedHashMap) this.LIZLLL.getValue()).get(strRelease);
        for (Map.Entry<String, C03TT> entry : LJIIIIZZ().entrySet()) {
            String key = entry.getKey();
            final C03TT value = entry.getValue();
            if (value.LJ > 0 && !LJIIL().LIZIZ(key)) {
                final KevaSequenceLoader kevaSequenceLoaderLJIIL = LJIIL();
                final ConcurrentHashMap<String, ThreadSafeLinkedHashMap<String, C03TP>> map = this.LIZIZ;
                kevaSequenceLoaderLJIIL.getClass();
                Intrinsics.checkNotNullParameter(map, "map");
                ThreadPoolHelper.getBackgroundExecutor().submit(new Runnable() { // from class: X.03TU
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        kevaSequenceLoaderLJIIL.LIZJ(value, map);
                    }
                });
            }
            if (value.LJFF.invoke(sequenceItemTobeAdd, lastTab, lastAweme, LJIIJJI()).booleanValue() || ((threadSafeLinkedHashMap = this.LIZIZ.get(key)) != null && threadSafeLinkedHashMap.containsKey(strRelease))) {
                C03TP c03tpLIZ = C03TP.LIZ(sequenceItemTobeAdd);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj : value.LJI) {
                    C036U c036u = SequenceStatisticsCenter.f.get(obj);
                    if (c036u != null && (objLIZIZ2 = c036u.LIZIZ(lastAweme, lastTab)) != null) {
                        linkedHashMap.put(obj, objLIZIZ2);
                    }
                }
                c03tpLIZ.LJIIIZ(linkedHashMap);
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Object obj2 : value.LJII) {
                    C036U c036u2 = SequenceStatisticsCenter.f.get(obj2);
                    if (c036u2 != null && (objLIZIZ = c036u2.LIZIZ(lastAweme, lastTab)) != null) {
                        linkedHashMap2.put(obj2, objLIZIZ);
                    }
                }
                c03tpLIZ.LJIIJJI(linkedHashMap2);
                ThreadSafeLinkedHashMap<String, C03TP> fixSizeThreadSafeLinkedHashMap = this.LIZIZ.get(key);
                if (fixSizeThreadSafeLinkedHashMap == null) {
                    fixSizeThreadSafeLinkedHashMap = new FixSizeThreadSafeLinkedHashMap<>(value.LIZLLL, 0.75f, false);
                }
                C03TP c03tp2 = fixSizeThreadSafeLinkedHashMap.get(strRelease);
                if (c03tp2 != null) {
                    c03tpLIZ = C03TO.LIZIZ(c03tp2, c03tpLIZ);
                } else if (z && c03tp != null) {
                    c03tpLIZ = C03TO.LIZIZ(c03tp, c03tpLIZ);
                }
                if (!value.LJFF.invoke(c03tpLIZ, lastTab, lastAweme, LJIIJJI()).booleanValue()) {
                    fixSizeThreadSafeLinkedHashMap.remove(strRelease);
                } else {
                    fixSizeThreadSafeLinkedHashMap.put(strRelease, c03tpLIZ);
                }
                this.LIZIZ.put(key, fixSizeThreadSafeLinkedHashMap);
                if (value.LJ > 0) {
                    KevaSequenceLoader kevaSequenceLoaderLJIIL2 = LJIIL();
                    ConcurrentHashMap<String, ThreadSafeLinkedHashMap<String, C03TP>> map2 = this.LIZIZ;
                    kevaSequenceLoaderLJIIL2.getClass();
                    Intrinsics.checkNotNullParameter(map2, "map");
                    ThreadPoolHelper.getBackgroundExecutor().submit(new RunnableC890203Td(value, kevaSequenceLoaderLJIIL2, map2));
                }
            }
        }
        ThreadSafeLinkedHashMap threadSafeLinkedHashMap2 = (ThreadSafeLinkedHashMap) this.LIZLLL.getValue();
        if (c03tp != null) {
            sequenceItemTobeAdd = C03TO.LIZIZ(c03tp, sequenceItemTobeAdd);
        }
        threadSafeLinkedHashMap2.put(strRelease, sequenceItemTobeAdd);
    }

    public final void LJIIZILJ(long j, long j2, Aweme aweme, String str) {
        if (str != null && str.length() != 0 && aweme != null) {
            String aid = aweme.getAid();
            if (aid == null) {
                aid = "";
            }
            LJIILLIIL(str, aweme, new C03TP(aid, j, j2, MapsKt__MapsKt.emptyMap(), 0, "", MapsKt__MapsKt.emptyMap()));
        }
    }
}
