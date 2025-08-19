package com.ss.android.ugc.aweme.header;

import X.C1IUN;
import X.InterfaceC1057970dWq;
import X.RunnableC20847616bH;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView;
import com.ss.android.ugc.aweme.comment.widgets.header.TopBarBusinessType;
import com.ss.android.ugc.aweme.search.abtest.experiment.CommentSearchTopHotExpandExp;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchTopWordHotZoneFixSeetings;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public final class RelatedSearchCommentHeaderView extends AbsCommentHeaderView {
    public static final /* synthetic */ int k = 0;
    public final Lazy j;

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final int LJIIIIZZ() {
        return R.layout.__res_0x7f0d1f25;
    }

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final void LJIILJJIL() {
    }

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final boolean LJIILL(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final TopBarBusinessType LJIIJ() {
        return TopBarBusinessType.RELATED_SEARCH;
    }

    public final LinearLayout LJJ() {
        return (LinearLayout) this.j.getValue();
    }

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final void LJIILLIIL() {
        TimonTransmit.android_view_View_post(LJJ(), new RunnableC20847616bH(this));
        C1IUN.LIZJ.LLZZZZ(LJJ(), LIZLLL(), LJIIIZ());
    }

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final void LJIIZILJ() {
        C1IUN.LIZJ.A(LJJ(), LIZLLL(), LJIIIZ());
    }

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final void LJIJ() {
        super.LJIJ();
        TimonTransmit.android_view_View_post(LJJ(), new RunnableC20847616bH(this));
        if (SearchTopWordHotZoneFixSeetings.INSTANCE.notHit() && CommentSearchTopHotExpandExp.INSTANCE.enable()) {
            LIZIZ();
        }
        C1IUN.LIZJ.LLFFF(LJJ(), LIZLLL(), LJIIIZ());
    }

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final void LIZIZ() {
        LJIJJ(0);
        CommentService.LIZ.getClass();
        CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
        if (commentServiceLLLL != null) {
            commentServiceLLLL.LLJJL();
            ViewGroup.LayoutParams layoutParams = LJJ().getLayoutParams();
            layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 42, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LJJ(), layoutParams);
        }
        ViewGroup.LayoutParams layoutParams2 = LJJ().getLayoutParams();
        if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin = UnitUtils.dp2px(12);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LJJ(), layoutParams2);
        }
        C1IUN.LIZJ.LLZLL(LJJ(), LIZLLL(), LJIIIZ());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RelatedSearchCommentHeaderView(Context context, ViewGroup viewGroup, InterfaceC1057970dWq interfaceC1057970dWq) {
        super(context, viewGroup, interfaceC1057970dWq);
        Intrinsics.checkNotNullParameter(context, "context");
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 281));
    }
}
