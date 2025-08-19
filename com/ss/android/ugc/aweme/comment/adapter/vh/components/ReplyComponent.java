package com.ss.android.ugc.aweme.comment.adapter.vh.components;

import X.AbstractC1040350d4Q;
import X.C1038390d1G;
import X.C1038500d1R;
import X.C1038510d1S;
import X.C1065250dia;
import X.C961390b14;
import X.InterfaceC961310b0w;
import Y.ACListenerS61S0100000_24;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.Constants;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.ui.CommentBottomAreaLayout;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.ss.ttm.player.MediaPlayer;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ReplyComponent extends AbstractC1040350d4Q<C961390b14> {
    public TextView LJI;
    public Comment LJII;
    public CommentBottomAreaLayout LJIIIIZZ;

    @Override // X.AbstractC1040350d4Q
    public final void LJIJJLI() {
        LJIJ(new ALambdaS908S0100000_24(this, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJJ() {
        /*
            r3 = this;
            com.ss.android.ugc.aweme.comment.adapter.vh.components.VHSharedDataComponent r0 = X.C1038390d1G.LIZIZ(r3)
            r2 = 0
            if (r0 == 0) goto L40
            com.ss.android.ugc.aweme.comment.viewmodel.CommentOrientationViewModel r0 = r0.LJIIJJI
            if (r0 == 0) goto L40
            boolean r1 = r0.dl1()
            r0 = 1
            if (r1 != r0) goto L40
        L12:
            boolean r0 = com.ss.android.ugc.aweme.experiment.CommentXiguaToFeedExperiment.LIZ(r0)
            if (r0 == 0) goto L2d
            com.ss.android.ugc.aweme.comment.adapter.vh.components.VHSharedDataComponent r0 = X.C1038390d1G.LIZIZ(r3)
            if (r0 == 0) goto L2b
            com.ss.android.ugc.aweme.comment.root.CommentRoot r0 = r0.LJJIII()
        L22:
            boolean r0 = X.C1047100dFJ.LJII(r0)
            if (r0 == 0) goto L2d
        L28:
            r2 = 8
            return r2
        L2b:
            r0 = 0
            goto L22
        L2d:
            com.ss.android.ugc.aweme.comment.adapter.vh.components.VHSharedDataComponent r0 = X.C1038390d1G.LIZIZ(r3)
            if (r0 == 0) goto L28
            com.ss.android.ugc.aweme.comment.param.CommentListPanelConfig r0 = r0.LJJII()
            if (r0 == 0) goto L28
            boolean r0 = r0.isHasItemReplyButton()
            if (r0 == 0) goto L28
            return r2
        L40:
            r0 = 0
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.adapter.vh.components.ReplyComponent.LJJ():int");
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILL(InterfaceC961310b0w interfaceC961310b0w) {
        TextView textView;
        C961390b14 state = (C961390b14) interfaceC961310b0w;
        Intrinsics.checkNotNullParameter(state, "state");
        C961390b14 c961390b14 = (C961390b14) this.LIZLLL;
        if ((c961390b14 != null && c961390b14.LIZ == state.LIZ) || (textView = this.LJI) == null) {
            return;
        }
        textView.setVisibility(state.LIZ);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003e  */
    @Override // X.AbstractC1040350d4Q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.InterfaceC961310b0w LJIJJ(java.lang.Object r3, java.lang.Object r4) {
        /*
            r2 = this;
            boolean r1 = r3 instanceof com.ss.android.ugc.aweme.comment.model.CommentItemViewState
            r0 = 0
            if (r1 == 0) goto Ld
            com.ss.android.ugc.aweme.comment.model.CommentItemViewState r3 = (com.ss.android.ugc.aweme.comment.model.CommentItemViewState) r3
            if (r3 == 0) goto Ld
            com.ss.android.ugc.aweme.comment.model.Comment r0 = r3.getComment()
        Ld:
            r2.LJII = r0
            X.0dFP r1 = X.C1047160dFP.LIZ
            boolean r0 = r1.isDuringPosting(r0)
            if (r0 == 0) goto L31
            com.ss.android.ugc.aweme.comment.model.Comment r0 = r2.LJII
            boolean r0 = X.C1047160dFP.LJI(r0)
            if (r0 == 0) goto L31
            com.ss.android.ugc.aweme.comment.model.Comment r0 = r2.LJII
            boolean r0 = X.C1044550dBC.LIZIZ(r0)
            if (r0 != 0) goto L3e
            int r1 = r2.LJJ()
        L2b:
            X.0b14 r0 = new X.0b14
            r0.<init>(r1)
            return r0
        L31:
            com.ss.android.ugc.aweme.comment.model.Comment r0 = r2.LJII
            boolean r0 = r1.isDuringPosting(r0)
            if (r0 != 0) goto L3e
            int r1 = r2.LJJ()
            goto L2b
        L3e:
            r1 = 8
            goto L2b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.adapter.vh.components.ReplyComponent.LJIJJ(java.lang.Object, java.lang.Object):X.0b0w");
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILJJIL(View itemView, RecyclerView.ViewHolder holder) {
        TextView textView;
        TextView textView2;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.LJIILJJIL(itemView, holder);
        this.LJIIIIZZ = (CommentBottomAreaLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.d_t_res_0x7f0a1fe7);
        this.LJI = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.v2v);
        ALambdaS855S0100000_24 aLambdaS855S0100000_24 = new ALambdaS855S0100000_24(this, 226);
        CommentBottomAreaLayout commentBottomAreaLayout = this.LJIIIIZZ;
        if (commentBottomAreaLayout != null) {
            commentBottomAreaLayout.LIZ("reply", this.LJI, null, aLambdaS855S0100000_24, null);
        }
        C1065250dia.LIZIZ(Constants.LJIIZILJ, Constants.LJIILJJIL, this.LJI);
        CommentColorMode commentColorModeLIZ = C1038390d1G.LIZ(this);
        if (commentColorModeLIZ != null && (textView2 = this.LJI) != null) {
            textView2.setTextColor(CommentColorUtil.LIZ(LJIIIZ(), R.color.__res_0x7f060198, commentColorModeLIZ));
        }
        if (C1038510d1S.LIZJ()) {
            TextView textView3 = this.LJI;
            if (textView3 != null) {
                textView3.setTextSize(1, C1038510d1S.LIZIZ(13.0f, 1.15f));
            }
        } else if (C1038500d1R.LIZ() && (textView = this.LJI) != null) {
            textView.setTextSize(1, C1038500d1R.LIZIZ(13.0f));
        }
        TextView textView4 = this.LJI;
        if (textView4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView4, new ACListenerS61S0100000_24(this, 25));
        }
    }
}
