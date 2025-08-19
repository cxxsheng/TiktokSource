package com.ss.android.ugc.aweme.header;

import X.C1027220cjF;
import X.C19L0;
import X.InterfaceC1029490cmu;
import X.InterfaceC1057970dWq;
import android.content.Context;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView;
import com.ss.android.ugc.aweme.comment.widgets.header.TopBarBusinessType;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ECommerceCommentHeaderView extends AbsCommentHeaderView {
    public InterfaceC1029490cmu j;

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final TopBarBusinessType LJIIJ() {
        return TopBarBusinessType.PRODUCT_ENTRANCE;
    }

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final int LJIIIIZZ() {
        return C1027220cjF.LIZIZ().getCommentHeaderAnchorLayoutID();
    }

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final void LJIIJJI() {
        super.LJIIJJI();
        KeyEvent.Callback callbackLJFF = LJFF();
        Intrinsics.checkNotNull(callbackLJFF, "null cannot be cast to non-null type com.ss.android.ugc.aweme.commerce.service.comment.ICommentHeader");
        this.j = (InterfaceC1029490cmu) callbackLJFF;
    }

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final void LJIJ() {
        super.LJIJ();
        InterfaceC1029490cmu interfaceC1029490cmu = this.j;
        if (interfaceC1029490cmu == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commentHeader");
            interfaceC1029490cmu = null;
        }
        interfaceC1029490cmu.onShow();
    }

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final void LIZIZ() {
        if (!LJIIL()) {
            return;
        }
        InterfaceC1029490cmu interfaceC1029490cmu = this.j;
        if (interfaceC1029490cmu == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commentHeader");
            interfaceC1029490cmu = null;
        }
        interfaceC1029490cmu.LIZIZ(LIZLLL(), LJII(), LJI(), LJIIIZ().getMobExtra());
    }

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final boolean LJIILL(View v) {
        AwemeRawAd awemeRawAdLIZIZ;
        Intrinsics.checkNotNullParameter(v, "v");
        if (!LJIIL() || LIZLLL().getAuthor() == null) {
            return false;
        }
        InterfaceC1029490cmu interfaceC1029490cmu = this.j;
        String str = null;
        if (interfaceC1029490cmu == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commentHeader");
            interfaceC1029490cmu = null;
        }
        interfaceC1029490cmu.LIZ(v, new ALambdaS855S0100000_24(this, 568));
        if (LJ().LIZJ(LIZLLL())) {
            C19L0 c19l0LJ = LJ();
            Context context = this.a;
            Aweme awemeLIZLLL = LIZLLL();
            if (TextUtils.equals(LJI(), "general_search")) {
                str = "comment_first_ad";
            }
            c19l0LJ.LJIILIIL(context, awemeLIZLLL, str);
        } else {
            if (CommonAdDataBaseUtils.LJJJJJL(LJII()) && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(LIZLLL())) != null && awemeRawAdLIZIZ.getStock_type() == 1) {
                LJJ("click", "", true);
                return true;
            }
            if (CommonAdDataBaseUtils.LJJJJ(LIZLLL())) {
                LJJ("click", "comment_ad", true);
                return true;
            }
            if (LJ().LJIIIIZZ(LIZLLL()) || LJ().LJIJ(LIZLLL())) {
                LJ().LJIL(this.a, LIZLLL());
                return true;
            }
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECommerceCommentHeaderView(Context context, ViewGroup viewGroup, InterfaceC1057970dWq interfaceC1057970dWq) {
        super(context, viewGroup, interfaceC1057970dWq);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJ(java.lang.String r11, java.lang.String r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 303
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.header.ECommerceCommentHeaderView.LJJ(java.lang.String, java.lang.String, boolean):void");
    }
}
