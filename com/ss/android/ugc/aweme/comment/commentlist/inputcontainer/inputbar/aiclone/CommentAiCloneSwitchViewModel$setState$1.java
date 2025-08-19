package com.ss.android.ugc.aweme.comment.commentlist.inputcontainer.inputbar.aiclone;

import X.C1061440dcR;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes18.dex */
public final class CommentAiCloneSwitchViewModel$setState$1 extends Lambda implements Function1<C1061440dcR, C1061440dcR> {
    public final /* synthetic */ boolean $awemeAiCloneEnable;
    public final /* synthetic */ boolean $showPopupGuide;
    public final /* synthetic */ boolean $userAiCloneEnable;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentAiCloneSwitchViewModel$setState$1(boolean z, boolean z2, boolean z3) {
        super(1);
        this.$userAiCloneEnable = z;
        this.$awemeAiCloneEnable = z2;
        this.$showPopupGuide = z3;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ C1061440dcR invoke(C1061440dcR c1061440dcR) {
        int i;
        C1061440dcR updateViewState = c1061440dcR;
        Intrinsics.checkNotNullParameter(updateViewState, "$this$updateViewState");
        if (this.$userAiCloneEnable) {
            i = 0;
        } else {
            i = 8;
        }
        boolean z = this.$awemeAiCloneEnable;
        boolean z2 = this.$showPopupGuide;
        updateViewState.getClass();
        return new C1061440dcR(i, z, z2);
    }
}
