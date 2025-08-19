package com.ss.android.ugc.aweme.comment.adapter.vh.components;

import X.AbstractC1040350d4Q;
import X.C1038390d1G;
import X.C1038510d1S;
import X.C1039380d2r;
import X.C1039430d2w;
import X.C1039470d30;
import X.C1044550dBC;
import X.C1047160dFP;
import X.C777090UTo;
import X.InterfaceC961310b0w;
import Y.ACListenerS61S0100000_24;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.ui.CommentBottomAreaLayout;
import com.ss.android.ugc.aweme.comment.ui.CommentBottomAreaPriority;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class TimeComponent extends AbstractC1040350d4Q<C1039380d2r> {
    public CommentBottomAreaLayout LJI;
    public TextView LJII;
    public Comment LJIIIIZZ;
    public String LJIIIZ;

    @Override // X.AbstractC1040350d4Q
    public final void LJIJJLI() {
        LJIJ(new ALambdaS908S0100000_24(this, 149));
    }

    public final int LJJ() {
        int i;
        Context contextLJIIIZ = LJIIIZ();
        if (C1038390d1G.LJ(this)) {
            i = R.color.__res_0x7f060187;
        } else if (C1038390d1G.LIZLLL(this)) {
            i = R.color.__res_0x7f060098;
        } else {
            i = R.color.__res_0x7f060192;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(contextLJIIIZ, i);
    }

    public final boolean LJJI() {
        if (C1047160dFP.LJ(this.LJIIIIZZ) && C1047160dFP.LJI(this.LJIIIIZZ) && !C1044550dBC.LIZIZ(this.LJIIIIZZ)) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILL(InterfaceC961310b0w interfaceC961310b0w) {
        TextView textView;
        String str;
        TextView textView2;
        TextView textView3;
        TextView textView4;
        C1039380d2r state = (C1039380d2r) interfaceC961310b0w;
        Intrinsics.checkNotNullParameter(state, "state");
        C1039380d2r c1039380d2r = (C1039380d2r) this.LIZLLL;
        if ((c1039380d2r == null || c1039380d2r.LIZJ != state.LIZJ) && (textView = this.LJII) != null) {
            textView.setTextColor(state.LIZJ);
        }
        C1039380d2r c1039380d2r2 = (C1039380d2r) this.LIZLLL;
        if (c1039380d2r2 != null) {
            str = c1039380d2r2.LIZ;
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, state.LIZ) && (textView4 = this.LJII) != null) {
            textView4.setText(state.LIZ);
        }
        C1039380d2r c1039380d2r3 = (C1039380d2r) this.LIZLLL;
        if (c1039380d2r3 == null || c1039380d2r3.LIZIZ != state.LIZIZ || (textView3 = this.LJII) == null || state.LIZIZ != textView3.getVisibility()) {
            TextView textView5 = this.LJII;
            if (textView5 != null) {
                textView5.setVisibility(state.LIZIZ);
            }
            CommentBottomAreaLayout commentBottomAreaLayout = this.LJI;
            if (commentBottomAreaLayout != null) {
                commentBottomAreaLayout.setKeepLayout(false);
            }
        }
        if (C1039430d2w.LIZ && (textView2 = this.LJII) != null) {
            textView2.setClickable(LJJI());
        }
        CommentBottomAreaLayout commentBottomAreaLayout2 = this.LJI;
        if (commentBottomAreaLayout2 != null) {
            commentBottomAreaLayout2.setVisibility(0);
        }
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILJJIL(View itemView, RecyclerView.ViewHolder holder) {
        TextView textView;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.LJIILJJIL(itemView, holder);
        this.LJI = (CommentBottomAreaLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.d_t_res_0x7f0a1fe7);
        this.LJII = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.edv);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C777090UTo(CommentBottomAreaPriority.TIME_SHRINK.getValue(), new ALambdaS855S0100000_24(this, 230)));
        arrayList.add(new C777090UTo(CommentBottomAreaPriority.TIME_GONE.getValue(), new ALambdaS855S0100000_24(this, 229)));
        CommentBottomAreaLayout commentBottomAreaLayout = this.LJI;
        if (commentBottomAreaLayout != null) {
            commentBottomAreaLayout.LIZ("time", this.LJII, arrayList, null, null);
        }
        TextView textView2 = this.LJII;
        if (textView2 != null) {
            textView2.setTextSize(1, C1038510d1S.LIZIZ(13.0f, 1.15f));
            textView2.setPadding(textView2.getPaddingStart(), 0, textView2.getPaddingEnd(), textView2.getPaddingBottom());
            textView2.setTextColor(LJJ());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS61S0100000_24(this, 34));
        }
        List<Integer> list = VHSharedDataComponent.LJIILJJIL;
        if (C1039470d30.LIZJ(LJIIJJI())) {
            if (C1038390d1G.LJ(this)) {
                TextView textView3 = this.LJII;
                if (textView3 != null) {
                    textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LJIIIZ(), R.color.__res_0x7f060187));
                    return;
                }
                return;
            }
            if (!C1038390d1G.LIZLLL(this) || (textView = this.LJII) == null) {
                return;
            }
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LJIIIZ(), R.color.__res_0x7f060098));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0016  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0072 A[PHI: r1
      0x0072: PHI (r1v6 java.lang.String) = (r1v2 java.lang.String), (r1v7 java.lang.String) binds: [B:27:0x0056, B:32:0x005f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00aa  */
    @Override // X.AbstractC1040350d4Q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.InterfaceC961310b0w LJIJJ(java.lang.Object r6, java.lang.Object r7) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.ss.android.ugc.aweme.comment.model.CommentItemViewState
            r4 = 0
            if (r0 == 0) goto Lad
            if (r6 == 0) goto Lad
            r0 = r6
            com.ss.android.ugc.aweme.comment.model.CommentItemViewState r0 = (com.ss.android.ugc.aweme.comment.model.CommentItemViewState) r0
            if (r0 == 0) goto Lb6
            com.ss.android.ugc.aweme.comment.model.Comment r0 = r0.getComment()
        L10:
            r5.LJIIIIZZ = r0
            java.lang.String r1 = r5.LJIIIZ
            if (r0 == 0) goto Laa
            java.lang.String r0 = r0.getCid()
        L1a:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r1 = 0
            if (r0 != 0) goto L32
            com.ss.android.ugc.aweme.comment.model.Comment r0 = r5.LJIIIIZZ
            if (r0 == 0) goto La8
            java.lang.String r0 = r0.getCid()
        L29:
            r5.LJIIIZ = r0
            com.ss.android.ugc.aweme.comment.ui.CommentBottomAreaLayout r0 = r5.LJI
            if (r0 == 0) goto L32
            r0.setKeepLayout(r1)
        L32:
            X.0dFP r2 = X.C1047160dFP.LIZ
            com.ss.android.ugc.aweme.comment.model.Comment r0 = r5.LJIIIIZZ
            boolean r0 = r2.isDuringPosting(r0)
            java.lang.String r1 = ""
            if (r0 == 0) goto L79
            com.ss.android.ugc.aweme.comment.model.Comment r0 = r5.LJIIIIZZ
            boolean r0 = X.C1047160dFP.LJI(r0)
            if (r0 == 0) goto L79
            com.ss.android.ugc.aweme.comment.model.Comment r3 = r5.LJIIIIZZ
            android.content.Context r2 = r5.LJIIIZ()
            boolean r0 = r2 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L77
            androidx.fragment.app.FragmentActivity r2 = (androidx.fragment.app.FragmentActivity) r2
        L52:
            X.0b62 r2 = X.C1047160dFP.LIZIZ(r2, r3)
            if (r2 == 0) goto L72
            java.lang.String r0 = r2.LIZJ
            if (r0 == 0) goto L5d
            r1 = r0
        L5d:
            java.lang.Integer r0 = r2.LIZIZ
            if (r0 == 0) goto L72
            int r0 = r0.intValue()
        L65:
            r3 = 0
        L66:
            X.0d2r r2 = new X.0d2r
            r2.<init>(r1, r3, r0)
            boolean r0 = r6 instanceof X.C359101Kw
            if (r0 == 0) goto Lb9
            if (r6 == 0) goto Lb9
            return r2
        L72:
            int r0 = r5.LJJ()
            goto L65
        L77:
            r2 = r4
            goto L52
        L79:
            com.ss.android.ugc.aweme.comment.model.Comment r0 = r5.LJIIIIZZ
            boolean r0 = r2.isDuringPosting(r0)
            if (r0 == 0) goto L88
            int r0 = r5.LJJ()
            r3 = 8
            goto L66
        L88:
            com.ss.android.ugc.aweme.comment.model.Comment r0 = r5.LJIIIIZZ
            android.content.Context r4 = r5.LJIIIZ()
            if (r0 == 0) goto La5
            long r2 = r0.getCreateTime()
        L94:
            r0 = 1000(0x3e8, double:4.94E-321)
            long r2 = r2 * r0
            java.lang.String r1 = X.C207520162h.LIZ(r2, r4)
            java.lang.String r0 = "formatCommentCreateTimeDesc(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            int r0 = r5.LJJ()
            goto L65
        La5:
            r2 = 0
            goto L94
        La8:
            r0 = r4
            goto L29
        Laa:
            r0 = r4
            goto L1a
        Lad:
            boolean r0 = r6 instanceof X.C359101Kw
            if (r0 == 0) goto Lb6
            if (r6 == 0) goto Lb6
            r6.getClass()
        Lb6:
            r0 = r4
            goto L10
        Lb9:
            r5.LJIL(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.adapter.vh.components.TimeComponent.LJIJJ(java.lang.Object, java.lang.Object):X.0b0w");
    }
}
