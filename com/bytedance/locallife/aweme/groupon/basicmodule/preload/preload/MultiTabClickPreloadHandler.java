package com.bytedance.locallife.aweme.groupon.basicmodule.preload.preload;

import X.AbstractC974560bMJ;
import X.AbstractC974570bMK;
import X.C1748690vUu;
import X.C781840Uex;
import X.C968030bBm;
import X.C968040bBn;
import X.C974280bLr;
import X.C974310bLu;
import X.C974340bLx;
import X.C974460bM9;
import X.C974760bMd;
import X.C978530bSi;
import X.RunnableC974630bMQ;
import android.content.Context;
import androidx.fragment.app.Fragment;
import com.bytedance.locallife.aweme.groupon.basicmodule.preload.ModuleName;
import com.bytedance.locallife.aweme.groupon.basicmodule.preload.TriggerAction;
import com.bytedance.locallife.aweme.groupon.basicmodule.preload.UtilsKt;
import com.bytedance.locallife.aweme.groupon.basicmodule.preload.precreate.PrecreateTriggerType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2LynxPreloadExp;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS297S0300000_23;
import kotlin.jvm.internal.Ref;

/* loaded from: classes17.dex */
public final class MultiTabClickPreloadHandler extends AbstractC974570bMK {
    public final NearbyPageType LJ;
    public final Fragment LJFF;
    public final String LJI;

    @Override // X.AbstractC974570bMK
    public final boolean LIZ() {
        C974760bMd c974760bMdLIZ;
        if (!this.LIZLLL || (c974760bMdLIZ = NearbyC2LynxPreloadExp.LIZ()) == null || c974760bMdLIZ.LJIILJJIL() != 1) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [T, java.util.Map] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.util.HashMap, java.util.LinkedHashMap] */
    @Override // X.AbstractC974570bMK
    public final void LIZIZ() {
        Context context;
        ArrayList arrayList;
        T tEmptyMap;
        List<C968040bBn> listLJJI;
        Fragment fragment = this.LJFF;
        if (fragment != null && (context = fragment.getContext()) != null) {
            if (UtilsKt.LIZLLL(this.LJ)) {
                NearbyPageType nearbyPageType = this.LJ;
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = MapsKt__MapsKt.emptyMap();
                PreloadedCachePool preloadedCachePool = C974340bLx.LIZLLL;
                synchronized (preloadedCachePool) {
                    Map<C974310bLu, Integer> mapLIZ = preloadedCachePool.LIZ(new C974280bLr(context, nearbyPageType));
                    if (mapLIZ != null) {
                        tEmptyMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(mapLIZ.size()));
                        for (Object obj : mapLIZ.entrySet()) {
                            tEmptyMap.put(((C974310bLu) ((Map.Entry) obj).getKey()).LIZ, ((Map.Entry) obj).getValue());
                        }
                    } else {
                        tEmptyMap = MapsKt__MapsKt.emptyMap();
                    }
                    objectRef.element = tEmptyMap;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("已经预加载的卡片有：");
                sb.append(objectRef.element);
                UtilsKt.LJFF(StringBuilderCache.release(sb));
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Iterator it = ((Map) objectRef.element).entrySet().iterator();
                while (true) {
                    int iIntValue = 0;
                    if (!it.hasNext()) {
                        break;
                    }
                    Map.Entry entry = (Map.Entry) it.next();
                    Object key = entry.getKey();
                    Integer num = (Integer) linkedHashMap.get(entry.getKey());
                    if (num != null) {
                        iIntValue = num.intValue();
                    }
                    linkedHashMap.put(key, Integer.valueOf(iIntValue + ((Number) entry.getValue()).intValue()));
                }
                if (!UtilsKt.LIZJ()) {
                    arrayList = new ArrayList();
                } else {
                    arrayList = new ArrayList();
                    C974340bLx c974340bLx = C974340bLx.LIZ;
                    C974760bMd c974760bMdLIZ = NearbyC2LynxPreloadExp.LIZ();
                    if (c974760bMdLIZ != null) {
                        listLJJI = c974760bMdLIZ.LJJI();
                    } else {
                        listLJJI = null;
                    }
                    List listLIZIZ = C974340bLx.LIZIZ(nearbyPageType, listLJJI);
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it2 = ((ArrayList) listLIZIZ).iterator();
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        List<String> listLIZLLL = ((C968030bBm) next).LIZLLL();
                        if (listLIZLLL != null && CollectionsKt___CollectionsKt.contains(listLIZLLL, this.LJI)) {
                            arrayList2.add(next);
                        }
                    }
                    Iterator it3 = arrayList2.iterator();
                    while (it3.hasNext()) {
                        arrayList.addAll(UtilsKt.LIZIZ(linkedHashMap, ModuleName.FEEDS, (C968030bBm) it3.next()));
                    }
                }
            } else {
                arrayList = new ArrayList();
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("点击tab需要预加载的卡片：");
            sb2.append(arrayList);
            UtilsKt.LJFF(StringBuilderCache.release(sb2));
            if (C1748690vUu.LIZIZ(arrayList)) {
                RunnableC974630bMQ runnableC974630bMQ = new RunnableC974630bMQ(context, this.LJ, arrayList, TriggerAction.INPAGE, C974340bLx.LIZLLL);
                PrecreateTriggerType precreateTriggerType = PrecreateTriggerType.BUTTON_CLICK;
                C781840Uex c781840Uex = new C781840Uex();
                c781840Uex.LIZIZ(NearbyPageType.class, this.LJ);
                c781840Uex.LIZIZ(Fragment.class, this.LJFF);
                c781840Uex.LIZIZ(List.class, arrayList);
                c781840Uex.LIZIZ(String.class, String.valueOf(this.LJI));
                AbstractC974560bMJ abstractC974560bMJLIZ = C974460bM9.LIZ(precreateTriggerType, c781840Uex);
                if (abstractC974560bMJLIZ.LIZ()) {
                    abstractC974560bMJLIZ.LIZIZ();
                }
                runnableC974630bMQ.LIZJ();
                C978530bSi c978530bSi = C978530bSi.LIZ;
                ALambdaS297S0300000_23 aLambdaS297S0300000_23 = new ALambdaS297S0300000_23(this, runnableC974630bMQ, context, 2);
                c978530bSi.getClass();
                C978530bSi.LIZJ(aLambdaS297S0300000_23);
            }
        }
    }

    public MultiTabClickPreloadHandler(C781840Uex c781840Uex) {
        Fragment fragment;
        NearbyPageType nearbyPageType;
        this.LJ = (c781840Uex == null || (nearbyPageType = (NearbyPageType) c781840Uex.LIZ(NearbyPageType.class)) == null) ? NearbyPageType.TAB_GROUP_BUY : nearbyPageType;
        if (c781840Uex != null) {
            fragment = (Fragment) c781840Uex.LIZ(Fragment.class);
        } else {
            fragment = null;
        }
        this.LJFF = fragment;
        this.LJI = c781840Uex != null ? (String) c781840Uex.LIZ(String.class) : null;
    }
}
