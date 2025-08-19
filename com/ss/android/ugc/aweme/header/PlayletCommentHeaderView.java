package com.ss.android.ugc.aweme.header;

import X.C941060aUH;
import X.InterfaceC1057970dWq;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView;
import com.ss.android.ugc.aweme.comment.widgets.header.TopBarBusinessType;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class PlayletCommentHeaderView extends AbsCommentHeaderView {
    public static final /* synthetic */ int p = 0;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f10338m;
    public final Lazy n;
    public final Lazy o;

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final int LJIIIIZZ() {
        return R.layout.__res_0x7f0d047f;
    }

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final boolean LJIILL(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final TopBarBusinessType LJIIJ() {
        return TopBarBusinessType.MEDIUM;
    }

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final void LJIJ() {
        super.LJIJ();
        C941060aUH.LIZ(LIZLLL(), LJI());
    }

    public final TextView LJJ() {
        return (TextView) this.o.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0060  */
    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ() {
        /*
            Method dump skipped, instructions count: 480
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.header.PlayletCommentHeaderView.LIZIZ():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayletCommentHeaderView(Context context, ViewGroup viewGroup, InterfaceC1057970dWq interfaceC1057970dWq) {
        super(context, viewGroup, interfaceC1057970dWq);
        Intrinsics.checkNotNullParameter(context, "context");
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 738));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 739));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 736));
        this.f10338m = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 741));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 737));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 740));
    }
}
