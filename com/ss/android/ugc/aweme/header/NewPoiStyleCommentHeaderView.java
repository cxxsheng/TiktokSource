package com.ss.android.ugc.aweme.header;

import X.InterfaceC1057970dWq;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.ui.CommentPoiHeaderMinorLayout;
import com.ss.android.ugc.aweme.comment.widgets.header.TopBarBusinessType;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS399S0000000_41;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class NewPoiStyleCommentHeaderView extends AbsPoiCommentHeaderView {
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f10336t;
    public final Lazy u;
    public final Lazy v;
    public int w;
    public Drawable x;

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final int LJIIIIZZ() {
        return R.layout.__res_0x7f0d1f1d;
    }

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final TopBarBusinessType LJIIJ() {
        return TopBarBusinessType.POI;
    }

    public final CommentPoiHeaderMinorLayout LJJIJIIJIL() {
        return (CommentPoiHeaderMinorLayout) this.u.getValue();
    }

    public final DmtTextView LJJIJIL() {
        return (DmtTextView) this.r.getValue();
    }

    public final DmtTextView LJJIJL() {
        return (DmtTextView) this.f10336t.getValue();
    }

    public final DmtTextView LJJIJLIJ() {
        return (DmtTextView) this.q.getValue();
    }

    @Override // com.ss.android.ugc.aweme.header.AbsPoiCommentHeaderView, com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final void LJIJ() {
        super.LJIJ();
        PoiStruct poiStruct = LIZLLL().getPoiStruct();
        if (poiStruct == null) {
            return;
        }
        LJJIIZ(poiStruct, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ee  */
    /* JADX WARN: Type inference failed for: r0v75, types: [T, java.lang.String] */
    @Override // com.ss.android.ugc.aweme.header.AbsPoiCommentHeaderView, com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ() {
        /*
            Method dump skipped, instructions count: 1151
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.header.NewPoiStyleCommentHeaderView.LIZIZ():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewPoiStyleCommentHeaderView(Context context, ViewGroup viewGroup, InterfaceC1057970dWq interfaceC1057970dWq) {
        super(context, viewGroup, interfaceC1057970dWq);
        Intrinsics.checkNotNullParameter(context, "context");
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 234));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 233));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, ReportExperiment.MASK_REPORT));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 237));
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 235));
        this.f10336t = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 239));
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 236));
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 238));
        AFLambdaS399S0000000_41.get$arr$(32);
    }
}
