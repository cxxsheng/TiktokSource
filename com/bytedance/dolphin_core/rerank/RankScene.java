package com.bytedance.dolphin_core.rerank;

import X.C13F2;
import X.C13GA;
import X.C20022813Fv;
import com.bytedance.dolphin_api.rerank.model.BaseRankModel;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class RankScene<ORIGIN_MODEL> {
    public final Lazy LIZ;
    public final String LIZIZ;
    public final C20022813Fv<ORIGIN_MODEL> LIZJ;
    public final ConcurrentHashMap<String, C13GA<ORIGIN_MODEL>> LIZLLL;
    public final C13F2<BaseRankModel<ORIGIN_MODEL>> LJ;

    public final void LIZ() {
        Iterator<Map.Entry<String, C13GA<ORIGIN_MODEL>>> it = this.LIZLLL.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().LJ.LJFF = true;
        }
    }

    public RankScene(String sceneName, C20022813Fv<ORIGIN_MODEL> config, ConcurrentHashMap<String, C13GA<ORIGIN_MODEL>> taskMap, C13F2<BaseRankModel<ORIGIN_MODEL>> c13f2) {
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(taskMap, "taskMap");
        this.LIZIZ = sceneName;
        this.LIZJ = config;
        this.LIZLLL = taskMap;
        this.LJ = c13f2;
        this.LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(13));
    }
}
