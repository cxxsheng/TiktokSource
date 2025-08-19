package com.bytedance.ies.ugc.aweme.evil.pipeline.task;

import X.C1868540ycD;
import X.C1869100yd7;
import android.util.Pair;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.evil.Card;
import com.bytedance.ies.ugc.aweme.evil.cache.CacheController;
import com.bytedance.ies.ugc.aweme.evil.engine.EvilEngine;
import com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder;
import com.facebook.yoga.YogaNode;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class FullyPreloadTaskKt {
    public static final void LIZ(Card card, C1868540ycD c1868540ycD, ConcurrentHashMap<String, NodeHolder> concurrentHashMap) {
        NodeHolder nodeHolder;
        View viewLJIL;
        YogaNode yogaNode;
        if (c1868540ycD != null && card != null && concurrentHashMap != null && (nodeHolder = concurrentHashMap.get(card.LJ().getRootId())) != null && (viewLJIL = nodeHolder.LJIL()) != null && c1868540ycD.LJIILL) {
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(10, 1073741824);
            NodeHolder nodeHolder2 = concurrentHashMap.get(card.LJ().getRootId());
            if (nodeHolder2 != null) {
                yogaNode = nodeHolder2.LIZJ;
            } else {
                yogaNode = null;
            }
            card.LJIIJ(iMakeMeasureSpec, iMakeMeasureSpec, yogaNode);
            viewLJIL.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            viewLJIL.layout(0, 0, 10, 10);
            EvilEngine evilEngine = c1868540ycD.LJFF;
            String uniqueID = card.LJIIJJI.getUniqueID();
            evilEngine.getClass();
            Intrinsics.checkNotNullParameter(uniqueID, "uniqueID");
            if (concurrentHashMap.keys().hasMoreElements()) {
                CacheController cacheController = evilEngine.LIZ;
                cacheController.getClass();
                cacheController.LIZIZ.put(uniqueID, concurrentHashMap);
            }
            c1868540ycD.LJIIL.logLoadDebug(AFLambdaS335S0000000_37.get$arr$(136));
        }
    }

    public static final void LIZIZ(C1868540ycD c1868540ycD, C1869100yd7 c1869100yd7, ConcurrentHashMap<String, NodeHolder> concurrentHashMap) {
        String str;
        if (c1869100yd7 != null && concurrentHashMap != null && c1868540ycD != null) {
            if (c1868540ycD.LJIILL) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            c1868540ycD.LJIIL.updateCommonInfo(new Pair<>("tempo_is_fully_preload", str));
            c1868540ycD.LJIIIZ.LIZLLL("tempo_is_fully_preload", str);
            EvilEngine evilEngine = c1868540ycD.LJFF;
            String str2 = c1869100yd7.LIZ;
            CacheController cacheController = evilEngine.LIZ;
            if (str2 != null) {
                ConcurrentHashMap<String, NodeHolder> concurrentHashMapRemove = cacheController.LIZIZ.remove(str2);
                if (concurrentHashMapRemove != null) {
                    concurrentHashMap.putAll(concurrentHashMapRemove);
                    c1868540ycD.LJIIL.logLoadDebug(AFLambdaS335S0000000_37.get$arr$(137));
                    c1868540ycD.LJIIIZ.LJFF = 1;
                    return;
                }
                return;
            }
            cacheController.getClass();
        }
    }
}
