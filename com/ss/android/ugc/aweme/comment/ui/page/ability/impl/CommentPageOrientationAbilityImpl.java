package com.ss.android.ugc.aweme.comment.ui.page.ability.impl;

import X.InterfaceC1044400dAx;
import com.ss.android.ugc.aweme.comment.ui.CommentListPageFragment;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentPageOrientationAbilityImpl implements InterfaceC1044400dAx {
    public final CommentListPageFragment a;
    public final Lazy b;

    public CommentPageOrientationAbilityImpl(CommentListPageFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 380));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0091  */
    @Override // X.InterfaceC1044400dAx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Triple<java.lang.Integer, java.lang.Integer, java.lang.Boolean> Wo(androidx.fragment.app.FragmentActivity r7, com.ss.android.ugc.aweme.comment.root.CommentRoot<?> r8, com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam r9, int r10) throws android.content.res.Resources.NotFoundException {
        /*
            r6 = this;
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "videoCommentPageParam"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            com.ss.android.ugc.aweme.comment.ui.CommentListPageFragment r0 = r6.a
            com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam r0 = r0.f
            java.lang.String r1 = r0.getGroupId()
            if (r1 != 0) goto L16
            java.lang.String r1 = ""
        L16:
            r3 = 0
            if (r8 == 0) goto L93
            java.lang.String r0 = r8.LIZ
        L1b:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r2 = 0
            r4 = 1
            if (r0 == 0) goto L7d
            X.0dHO r1 = X.InterfaceC1048380dHN.j2
            com.ss.android.ugc.aweme.comment.ui.CommentListPageFragment r0 = r6.a
            r1.getClass()
            X.0dHN r0 = X.C1048390dHO.LIZ(r0)
            if (r0 == 0) goto L38
            int r0 = r0.GS0()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
        L38:
            int r0 = X.C0G0D.LJI(r3)
            if (r0 <= r4) goto L91
        L3e:
            r4 = 0
        L3f:
            X.1IlR r0 = X.C2396821IlR.LIZIZ
            boolean r0 = r0.LJIJ()
            if (r0 == 0) goto L74
            com.ss.android.ugc.aweme.comment.viewmodel.CommentOrientationViewModel r0 = X.C1041300d5x.LIZ(r7)
            r0.getClass()
            android.content.res.Resources r1 = r7.getResources()
            r0 = 2131165665(0x7f0701e1, float:1.7945554E38)
            int r5 = r1.getDimensionPixelSize(r0)
            if (r4 == 0) goto L61
            r0 = 4630826316843712512(0x4044000000000000, double:40.0)
            int r2 = com.ss.android.ugc.aweme.base.utils.UnitUtils.dp2px(r0)
        L61:
            int r5 = r5 + r2
        L62:
            kotlin.Triple r3 = new kotlin.Triple
            java.lang.Integer r2 = java.lang.Integer.valueOf(r10)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r4)
            r3.<init>(r2, r1, r0)
            return r3
        L74:
            com.ss.android.ugc.aweme.comment.viewmodel.CommentOrientationViewModel r0 = X.C1041300d5x.LIZ(r7)
            int r5 = r0.bl1(r7, r4)
            goto L62
        L7d:
            X.0dHO r1 = X.InterfaceC1048380dHN.j2
            com.ss.android.ugc.aweme.comment.ui.CommentListPageFragment r0 = r6.a
            r1.getClass()
            X.0dHN r0 = X.C1048390dHO.LIZ(r0)
            if (r0 == 0) goto L91
            int r0 = r0.oM(r9, r8)
            if (r0 <= r4) goto L91
            goto L3e
        L91:
            r10 = 0
            goto L3f
        L93:
            r0 = r3
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.ui.page.ability.impl.CommentPageOrientationAbilityImpl.Wo(androidx.fragment.app.FragmentActivity, com.ss.android.ugc.aweme.comment.root.CommentRoot, com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam, int):kotlin.Triple");
    }
}
