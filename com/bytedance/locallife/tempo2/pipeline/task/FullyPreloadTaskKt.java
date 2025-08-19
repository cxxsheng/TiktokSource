package com.bytedance.locallife.tempo2.pipeline.task;

import X.C12ZY;
import X.C1868900ycn;
import X.C1869320ydT;
import X.C1869390yda;
import X.C1869430yde;
import X.C1869840yeJ;
import X.C1870220yev;
import X.C961590b1O;
import android.content.Context;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.tempo2.TempoTemplateCard;
import com.bytedance.locallife.tempo2.basic.PreloadMode;
import com.bytedance.locallife.tempo2.engine.TempoEngine;
import com.bytedance.locallife.tempo2.log.LogMonitor;
import com.bytedance.locallife.tempo2.pipeline.task.FullyPreloadTaskKt;
import com.bytedance.locallife.tempo2.utils.ContextReplaceUtilsKt;
import com.bytedance.locallife.tempo2.view.holder.NodeHolder;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.ALambdaS14S0002000_4;
import kotlin.jvm.internal.ALambdaS2S0002100_35;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes32.dex */
public final class FullyPreloadTaskKt {
    public static final boolean LIZIZ(C1869320ydT c1869320ydT, String str) {
        int iLIZIZ;
        int i;
        if (str == null) {
            return false;
        }
        TempoEngine tempoEngine = c1869320ydT.LIZ;
        tempoEngine.getClass();
        int iLIZIZ2 = tempoEngine.LIZIZ.LIZIZ(str);
        C1869840yeJ c1869840yeJ = tempoEngine.LIZ;
        if (c1869840yeJ != null) {
            iLIZIZ = c1869840yeJ.LIZIZ(str);
        } else {
            iLIZIZ = 0;
        }
        int i2 = iLIZIZ2 + iLIZIZ;
        C961590b1O c961590b1O = c1869320ydT.LJIIL;
        if (c961590b1O != null) {
            i = c961590b1O.LIZIZ;
        } else {
            i = 1;
        }
        C1869390yda.LIZ("FullPreloadLog", new ALambdaS14S0002000_4(i2, i, 4));
        if (i2 >= i) {
            return false;
        }
        return true;
    }

    public static final boolean LIZ(TempoTemplateCard tempoTemplateCard, C1869320ydT c1869320ydT, ConcurrentHashMap<String, NodeHolder> concurrentHashMap) {
        if (c1869320ydT == null || tempoTemplateCard == null || concurrentHashMap == null || c1869320ydT.LJIIJ != PreloadMode.FULL) {
            return false;
        }
        TempoEngine tempoEngine = c1869320ydT.LIZ;
        String templateUUID = tempoTemplateCard.LIZLLL.getUniqueID();
        tempoEngine.getClass();
        Intrinsics.checkNotNullParameter(templateUUID, "templateUUID");
        if (concurrentHashMap.keys().hasMoreElements()) {
            C1869840yeJ c1869840yeJ = tempoEngine.LIZIZ;
            c1869840yeJ.getClass();
            synchronized (c1869840yeJ.LIZIZ) {
                List<ConcurrentHashMap<String, NodeHolder>> arrayList = (List) ((LinkedHashMap) c1869840yeJ.LIZIZ).get(templateUUID);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    c1869840yeJ.LIZIZ.put(templateUUID, arrayList);
                }
                arrayList.add(concurrentHashMap);
            }
        }
        c1869320ydT.LJIIIIZZ.logLoadDebug(AFLambdaS335S0000000_37.get$arr$(283));
        C1869390yda.LIZ("FullPreloadLog", AFLambdaS335S0000000_37.get$arr$(284));
        return true;
    }

    public static final void LJ(ConcurrentHashMap<String, NodeHolder> concurrentHashMap, ConcurrentHashMap<String, NodeHolder> concurrentHashMap2, C1869320ydT c1869320ydT) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (C1870220yev.LIZLLL().LIZJ().LIZIZ.LIZIZ()) {
            for (Map.Entry<String, NodeHolder> entry : concurrentHashMap.entrySet()) {
                entry.getValue().LJIIL();
                if (!concurrentHashMap2.containsKey(entry.getKey())) {
                    concurrentHashMap2.put(entry.getKey(), entry.getValue());
                }
            }
        } else {
            concurrentHashMap2.putAll(concurrentHashMap);
        }
        c1869320ydT.LJFF.LJFF("reset_preload_view_cost", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    public static final void LIZJ(Context context, ConcurrentHashMap<String, NodeHolder> concurrentHashMap, C1869320ydT c1869320ydT) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList(concurrentHashMap.size());
        Iterator<Map.Entry<String, NodeHolder>> it = concurrentHashMap.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getValue());
        }
        Lazy lazy = ContextReplaceUtilsKt.LIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        boolean z = false;
        AtomicInteger atomicInteger = new AtomicInteger(0);
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            NodeHolder nodeHolder = (NodeHolder) it2.next();
            if (!Intrinsics.areEqual(nodeHolder.LIZ, context)) {
                nodeHolder.LIZ = context;
            }
            View viewLJIILL = nodeHolder.LJIILL();
            if (viewLJIILL != null) {
                if (!z && (viewLJIILL.getContext() instanceof C12ZY)) {
                    Context context2 = viewLJIILL.getContext();
                    Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type com.bytedance.locallife.tempo2.opt.preload.TempoContextWrapper");
                    C12ZY c12zy = (C12ZY) context2;
                    c12zy.getClass();
                    c12zy.LIZ = new WeakReference<>(context);
                    z = true;
                }
                ContextReplaceUtilsKt.LIZJ(viewLJIILL, context, linkedHashSet, atomicInteger);
            }
        }
        Pair pair = TuplesKt.to(Integer.valueOf(linkedHashSet.size()), Integer.valueOf(atomicInteger.get()));
        int iIntValue = ((Number) pair.getFirst()).intValue();
        int iIntValue2 = ((Number) pair.getSecond()).intValue();
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        c1869320ydT.LJFF.LJFF("replace_context_cost", String.valueOf(jCurrentTimeMillis2));
        c1869320ydT.LJFF.LJFF("rc_total_view_count", String.valueOf(iIntValue));
        c1869320ydT.LJFF.LJFF("rc_replaced_view_count", String.valueOf(iIntValue2));
        C1869390yda.LIZ("FullPreloadLog", new ALambdaS2S0002100_35(jCurrentTimeMillis2, iIntValue, iIntValue2, 1));
    }

    public static final C1869430yde LIZLLL(final Context context, final C1869320ydT c1869320ydT, String str, final ConcurrentHashMap<String, NodeHolder> concurrentHashMap) throws JSONException {
        String str2;
        Pair pair;
        ConcurrentHashMap<String, NodeHolder> concurrentHashMapLIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        if (str == null || concurrentHashMap == null) {
            return null;
        }
        PreloadMode preloadMode = c1869320ydT.LJIIJ;
        PreloadMode preloadMode2 = PreloadMode.FULL;
        if (preloadMode == preloadMode2) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        LogMonitor logMonitor = c1869320ydT.LJIIIIZZ;
        android.util.Pair<String, String> pair2 = new android.util.Pair<>("tempo_is_fully_preload", str2);
        boolean z = false;
        logMonitor.updateCommonInfo(pair2);
        C1868900ycn c1868900ycn = c1869320ydT.LJFF;
        PreloadMode preloadMode3 = c1869320ydT.LJIIJ;
        if (preloadMode3 == preloadMode2) {
            z = true;
        }
        c1868900ycn.LJIIIIZZ = z;
        if (preloadMode3 == preloadMode2) {
            return null;
        }
        TempoEngine tempoEngine = c1869320ydT.LIZ;
        tempoEngine.getClass();
        ConcurrentHashMap<String, NodeHolder> concurrentHashMapLIZ2 = tempoEngine.LIZIZ.LIZ(str);
        if (concurrentHashMapLIZ2 != null) {
            pair = new Pair(Boolean.TRUE, concurrentHashMapLIZ2);
        } else {
            Boolean bool = Boolean.FALSE;
            C1869840yeJ c1869840yeJ = tempoEngine.LIZ;
            if (c1869840yeJ != null) {
                concurrentHashMapLIZ = c1869840yeJ.LIZ(str);
            } else {
                concurrentHashMapLIZ = null;
            }
            pair = new Pair(bool, concurrentHashMapLIZ);
        }
        final ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) pair.getSecond();
        if (concurrentHashMap2 == null) {
            C1869390yda.LIZ("FullPreloadLog", AFLambdaS335S0000000_37.get$arr$(285));
            return null;
        }
        final C1869430yde c1869430yde = new C1869430yde();
        if (C1870220yev.LIZLLL().LIZJ().LIZIZ.LIZ()) {
            c1869430yde.LIZ = new CountDownLatch(1);
            final boolean z2 = !((Boolean) pair.getFirst()).booleanValue();
            c1869320ydT.LJIILLIIL = z2;
            c1869320ydT.LIZ.LJIILIIL.execute(new Runnable() { // from class: X.0ye6
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (z2) {
                        FullyPreloadTaskKt.LIZJ(context, concurrentHashMap2, c1869320ydT);
                    }
                    FullyPreloadTaskKt.LJ(concurrentHashMap2, concurrentHashMap, c1869320ydT);
                    CountDownLatch countDownLatch = c1869430yde.LIZ;
                    if (countDownLatch != null) {
                        countDownLatch.countDown();
                    }
                }
            });
        } else {
            if (!((Boolean) pair.getFirst()).booleanValue()) {
                c1869320ydT.LJIILLIIL = true;
                c1869430yde.LIZ = new CountDownLatch(1);
                c1869320ydT.LIZ.LJIILIIL.execute(new Runnable() { // from class: X.0ye7
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        FullyPreloadTaskKt.LIZJ(context, concurrentHashMap2, c1869320ydT);
                        CountDownLatch countDownLatch = c1869430yde.LIZ;
                        if (countDownLatch != null) {
                            countDownLatch.countDown();
                        }
                    }
                });
            }
            LJ(concurrentHashMap2, concurrentHashMap, c1869320ydT);
        }
        c1869320ydT.LJIIIIZZ.logLoadDebug(AFLambdaS335S0000000_37.get$arr$(286));
        C1869390yda.LIZ("FullPreloadLog", AFLambdaS335S0000000_37.get$arr$(287));
        c1869320ydT.LJFF.LJFF = 1;
        return c1869430yde;
    }
}
