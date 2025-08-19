package com.ss.android.ugc.aweme.comment.commentlist.listcontainer.scrolltofirst;

import X.C08TW;
import X.C1037920d0V;
import X.C1038620d1d;
import X.C1047690dGG;
import X.C1047950dGg;
import com.ss.android.ugc.aweme.feed.api.GlobalApiKt;
import kotlin.jvm.internal.ALambdaS961S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ScrollToFirstViewModel extends C1038620d1d<C1037920d0V> {
    @Override // X.C1038620d1d, com.ss.android.ugc.aweme.arch.logic.StateViewModel
    public final void cl1(C08TW event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C1047950dGg) {
            kl1(event);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScrollToFirstViewModel(C1047690dGG cmtContext, C1037920d0V initialState) {
        super(initialState);
        Intrinsics.checkNotNullParameter(cmtContext, "cmtContext");
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        GlobalApiKt.ifNotNull(cmtContext.i, cmtContext.e, new ALambdaS961S0100000_24(this, 16));
    }
}
