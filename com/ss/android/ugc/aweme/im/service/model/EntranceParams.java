package com.ss.android.ugc.aweme.im.service.model;

import android.view.View;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes31.dex */
public final class EntranceParams {
    public final List<EnterRelationEntrance> LIZ;
    public final List<Pair<View, Integer>> LIZIZ;
    public final boolean LIZJ;

    public EntranceParams() {
        this(null, null, false, 7, null);
    }

    public EntranceParams(List list, List list2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        list = (i & 1) != 0 ? null : list;
        list2 = (i & 2) != 0 ? null : list2;
        z = (i & 4) != 0 ? false : z;
        this.LIZ = list;
        this.LIZIZ = list2;
        this.LIZJ = z;
    }
}
