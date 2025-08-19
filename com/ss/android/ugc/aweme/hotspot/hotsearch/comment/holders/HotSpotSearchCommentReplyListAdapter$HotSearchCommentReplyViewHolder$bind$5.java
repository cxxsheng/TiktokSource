package com.ss.android.ugc.aweme.hotspot.hotsearch.comment.holders;

import X.C1067570dmK;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final /* synthetic */ class HotSpotSearchCommentReplyListAdapter$HotSearchCommentReplyViewHolder$bind$5 extends FunctionReferenceImpl implements Function2<String, HashMap<String, String>, Unit> {
    public HotSpotSearchCommentReplyListAdapter$HotSearchCommentReplyViewHolder$bind$5(Object obj) {
        super(2, obj, C1067570dmK.class, "sendMobEvent", "sendMobEvent(Ljava/lang/String;Ljava/util/HashMap;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(String str, HashMap<String, String> map) {
        invoke2(str, map);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p0, HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((C1067570dmK) this.receiver).i2(p0, map);
    }
}
