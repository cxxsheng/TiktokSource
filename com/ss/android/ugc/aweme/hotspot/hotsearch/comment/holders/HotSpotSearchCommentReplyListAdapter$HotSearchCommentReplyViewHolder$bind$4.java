package com.ss.android.ugc.aweme.hotspot.hotsearch.comment.holders;

import X.C1067570dmK;
import X.C859310Xgc;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final /* synthetic */ class HotSpotSearchCommentReplyListAdapter$HotSearchCommentReplyViewHolder$bind$4 extends FunctionReferenceImpl implements Function0<HashMap<String, String>> {
    public HotSpotSearchCommentReplyListAdapter$HotSearchCommentReplyViewHolder$bind$4(Object obj) {
        super(0, obj, C1067570dmK.class, "getMobEvent", "getMobEvent()Ljava/util/HashMap;", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final HashMap<String, String> invoke() {
        C1067570dmK c1067570dmK = (C1067570dmK) this.receiver;
        c1067570dmK.getClass();
        HashMap<String, String> map = new HashMap<>(c1067570dmK.j);
        C859310Xgc c859310Xgc = c1067570dmK.k;
        if (c859310Xgc == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c859310Xgc = null;
        }
        Map<String, String> map2 = c859310Xgc.g;
        if (map2 != null) {
            map.putAll(map2);
        }
        return map;
    }
}
