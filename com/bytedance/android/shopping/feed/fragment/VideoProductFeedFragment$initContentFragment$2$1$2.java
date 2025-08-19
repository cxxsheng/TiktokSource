package com.bytedance.android.shopping.feed.fragment;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes53.dex */
public /* synthetic */ class VideoProductFeedFragment$initContentFragment$2$1$2 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    public VideoProductFeedFragment$initContentFragment$2$1$2(Object obj) {
        super(1, obj, VideoProductFeedFragment.class, "setInflowState", "setInflowState(I)V", 0);
    }

    public final void invoke(int i) {
        ((VideoProductFeedFragment) this.receiver).setInflowState(i);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }
}
