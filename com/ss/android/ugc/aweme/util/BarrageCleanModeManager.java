package com.ss.android.ugc.aweme.util;

import X.C0WJ0;
import X.C11I4;
import X.C197307121m;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS30S1400000_39;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class BarrageCleanModeManager {
    public final Map<Integer, C197307121m> LIZ = new LinkedHashMap();

    public final void LIZ(ViewGroup target) {
        Intrinsics.checkNotNullParameter(target, "target");
        this.LIZ.put(Integer.valueOf(target.hashCode()), new C197307121m(false, new C11I4()));
    }

    public final void LIZIZ(List list, ViewGroup target) {
        Intrinsics.checkNotNullParameter(target, "target");
        C197307121m c197307121m = (C197307121m) ((LinkedHashMap) this.LIZ).get(Integer.valueOf(target.hashCode()));
        if (c197307121m == null || !c197307121m.LIZ) {
            return;
        }
        C197307121m c197307121m2 = new C197307121m(false, c197307121m.LIZIZ);
        this.LIZ.put(Integer.valueOf(target.hashCode()), c197307121m2);
        C0WJ0.LIZ(target, new ALambdaS512S0200000_39(list, (List<Integer>) c197307121m2, (C197307121m) 180));
    }

    public final void LIZJ(ViewGroup target, List<Integer> list, Aweme aweme, String str, IFeedViewHolder iFeedViewHolder) {
        Intrinsics.checkNotNullParameter(target, "target");
        C197307121m c197307121m = (C197307121m) ((LinkedHashMap) this.LIZ).get(Integer.valueOf(target.hashCode()));
        if (c197307121m == null) {
            c197307121m = new C197307121m(false, new C11I4());
        }
        C197307121m c197307121m2 = new C197307121m(true, c197307121m.LIZIZ);
        ((LinkedHashMap) c197307121m2.LIZIZ.LIZ).clear();
        this.LIZ.put(Integer.valueOf(target.hashCode()), c197307121m2);
        C0WJ0.LIZ(target, new ALambdaS30S1400000_39(aweme, (Aweme) str, (String) iFeedViewHolder, (IFeedViewHolder) c197307121m2, (C197307121m) list, (List<Integer>) 1));
    }
}
