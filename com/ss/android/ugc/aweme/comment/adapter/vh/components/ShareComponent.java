package com.ss.android.ugc.aweme.comment.adapter.vh.components;

import X.AbstractC1040350d4Q;
import X.C1035750cx0;
import X.C1038390d1G;
import X.C1038500d1R;
import X.C1038510d1S;
import X.C1040040d3v;
import X.C1041530d6K;
import X.C1044620dBJ;
import X.C1045080dC3;
import X.C1047100dFJ;
import X.C1047160dFP;
import X.C1052020dNF;
import X.C1065250dia;
import X.C1093580eSH;
import X.C961400b15;
import X.InterfaceC1067360dlz;
import X.InterfaceC961310b0w;
import Y.ACListenerS61S0100000_24;
import Y.ARunnableS3S0202000_24;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.translate.TranslateEntranceComponent;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.experiment.CommentListQualityOptExp;
import com.ss.android.ugc.aweme.comment.merge.CommentListMergeManager;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.model.CreateAwemeConfig;
import com.ss.android.ugc.aweme.comment.param.CommentListPanelConfig;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.ui.CommentBottomAreaLayout;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentOrientationViewModel;
import com.ss.android.ugc.aweme.experiment.CommentXiguaToFeedExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class ShareComponent extends AbstractC1040350d4Q<C961400b15> {
    public TextView LJI;
    public Comment LJII;
    public CommentBottomAreaLayout LJIIIIZZ;
    public boolean LJIIIZ;
    public final Lazy LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(219));

    @Override // X.AbstractC1040350d4Q
    public final void LJIJJLI() {
        LJIJ(new ALambdaS908S0100000_24(this, 148));
    }

    public final void LJJ() {
        ViewParent parent;
        TextView textView = this.LJI;
        if (textView == null || textView.getVisibility() != 0 || this.LJIIIZ) {
            return;
        }
        this.LJIIIZ = true;
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 34, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        TextView textView2 = this.LJI;
        CommentBottomAreaLayout commentBottomAreaLayout = this.LJIIIIZZ;
        ViewGroup viewGroup = null;
        if (commentBottomAreaLayout != null) {
            parent = commentBottomAreaLayout.getParent();
        } else {
            parent = null;
        }
        if (parent instanceof ViewGroup) {
            viewGroup = (ViewGroup) parent;
        }
        int i = C1065250dia.LIZ;
        if (textView2 != null && viewGroup != null) {
            TimonTransmit.android_view_View_post(viewGroup, new ARunnableS3S0202000_24(iRoundToInt2, iRoundToInt, textView2, viewGroup, 1));
        }
    }

    public final int LJJI() {
        boolean z;
        CommentListPanelConfig commentListPanelConfigLJJII;
        CommentRoot<?> commentRootLJJIII;
        Comment comment;
        CreateAwemeConfig createAwemeConfig;
        String buttonText;
        Comment comment2;
        CreateAwemeConfig createAwemeConfig2;
        String buttonText2;
        CommentOrientationViewModel commentOrientationViewModel;
        String cid;
        Comment comment3;
        CommentRoot<?> commentRootLJJIII2;
        CommentOrientationViewModel commentOrientationViewModel2;
        VHSharedDataComponent vHSharedDataComponentLIZIZ = C1038390d1G.LIZIZ(this);
        if (vHSharedDataComponentLIZIZ != null && (commentOrientationViewModel2 = vHSharedDataComponentLIZIZ.LJIIJJI) != null && commentOrientationViewModel2.dl1()) {
            z = true;
        } else {
            z = false;
        }
        Aweme awemeLIZIZ = null;
        if (CommentXiguaToFeedExperiment.LIZ(z)) {
            VHSharedDataComponent vHSharedDataComponentLIZIZ2 = C1038390d1G.LIZIZ(this);
            if (vHSharedDataComponentLIZIZ2 != null) {
                commentRootLJJIII2 = vHSharedDataComponentLIZIZ2.LJJIII();
            } else {
                commentRootLJJIII2 = null;
            }
            if (C1047100dFJ.LJII(commentRootLJJIII2)) {
                return 8;
            }
        }
        VHSharedDataComponent vHSharedDataComponentLIZIZ3 = C1038390d1G.LIZIZ(this);
        if (vHSharedDataComponentLIZIZ3 == null || (commentListPanelConfigLJJII = vHSharedDataComponentLIZIZ3.LJJII()) == null || !commentListPanelConfigLJJII.isHasItemReplyButton()) {
            return 8;
        }
        if (CommentListQualityOptExp.LIZJ()) {
            Comment comment4 = this.LJII;
            if (comment4 != null) {
                cid = comment4.getCid();
            } else {
                cid = null;
            }
            if (!StringExtKt.isNotNullOrEmpty(cid) || (comment3 = this.LJII) == null || !Intrinsics.areEqual(C1044620dBJ.LJIIIIZZ(comment3), this.LJIIJ.getValue())) {
                return 8;
            }
        }
        if (C1045080dC3.LIZ(LJIIIZ())) {
            return 8;
        }
        Lazy lazy = CommentListMergeManager.LIZ;
        if (CommentListMergeManager.LJ(this.LJII)) {
            return 8;
        }
        VHSharedDataComponent vHSharedDataComponentLIZIZ4 = C1038390d1G.LIZIZ(this);
        if (vHSharedDataComponentLIZIZ4 != null && (commentOrientationViewModel = vHSharedDataComponentLIZIZ4.LJIIJJI) != null && commentOrientationViewModel.dl1()) {
            return 8;
        }
        if (C1040040d3v.LIZ() && C1044620dBJ.LJJIJIIJI(this.LJII)) {
            return 8;
        }
        if (C1041530d6K.LIZIZ(this.LJII) && (comment2 = this.LJII) != null && (createAwemeConfig2 = comment2.getCreateAwemeConfig()) != null && (buttonText2 = createAwemeConfig2.getButtonText()) != null && buttonText2.length() != 0) {
            return 8;
        }
        if (C1041530d6K.LIZJ(this.LJII) && (comment = this.LJII) != null && (createAwemeConfig = comment.getCreateAwemeConfig()) != null && (buttonText = createAwemeConfig.getButtonText()) != null && buttonText.length() != 0) {
            return 8;
        }
        InterfaceC1067360dlz interfaceC1067360dlzLIZJ = C1093580eSH.LIZIZ.LIZJ();
        VHSharedDataComponent vHSharedDataComponentLIZIZ5 = C1038390d1G.LIZIZ(this);
        if (vHSharedDataComponentLIZIZ5 != null && (commentRootLJJIII = vHSharedDataComponentLIZIZ5.LJJIII()) != null) {
            awemeLIZIZ = C1052020dNF.LIZIZ(commentRootLJJIII);
        }
        if (interfaceC1067360dlzLIZJ.LIZIZ(awemeLIZIZ, this.LJII)) {
            return 0;
        }
        return 8;
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILL(InterfaceC961310b0w interfaceC961310b0w) {
        String strLJJIIJ;
        Aweme awemeLIZIZ;
        CommentRoot<?> commentRootLJJIII;
        C961400b15 state = (C961400b15) interfaceC961310b0w;
        Intrinsics.checkNotNullParameter(state, "state");
        C961400b15 c961400b15 = (C961400b15) this.LIZLLL;
        boolean z = true;
        if (c961400b15 != null && c961400b15.LIZ == state.LIZ) {
            return;
        }
        TextView textView = this.LJI;
        if (textView != null) {
            textView.setVisibility(state.LIZ);
        }
        TextView textView2 = this.LJI;
        if (textView2 != null && textView2.getVisibility() == 0) {
            VHSharedDataComponent vHSharedDataComponentLIZIZ = C1038390d1G.LIZIZ(this);
            if (vHSharedDataComponentLIZIZ == null || (strLJJIIJ = vHSharedDataComponentLIZIZ.LJJIIJ()) == null) {
                strLJJIIJ = "";
            }
            Comment comment = this.LJII;
            VHSharedDataComponent vHSharedDataComponentLIZIZ2 = C1038390d1G.LIZIZ(this);
            if (vHSharedDataComponentLIZIZ2 != null && (commentRootLJJIII = vHSharedDataComponentLIZIZ2.LJJIII()) != null) {
                awemeLIZIZ = C1052020dNF.LIZIZ(commentRootLJJIII);
            } else {
                awemeLIZIZ = null;
            }
            C1035750cx0.LIZ("show", comment, awemeLIZIZ, strLJJIIJ);
            LJJ();
        }
        TranslateEntranceComponent translateEntranceComponent = (TranslateEntranceComponent) LJIIIIZZ(TranslateEntranceComponent.class);
        if (translateEntranceComponent == null) {
            return;
        }
        if (state.LIZ != 0) {
            z = false;
        }
        translateEntranceComponent.LJIJ = z;
    }

    @Override // X.AbstractC1040350d4Q
    public final InterfaceC961310b0w LJIJJ(Object obj, Object obj2) {
        int iLJJI;
        CommentItemViewState commentItemViewState;
        Comment comment = null;
        if ((obj instanceof CommentItemViewState) && (commentItemViewState = (CommentItemViewState) obj) != null) {
            comment = commentItemViewState.getComment();
        }
        this.LJII = comment;
        C1047160dFP c1047160dFP = C1047160dFP.LIZ;
        if ((!c1047160dFP.isDuringPosting(comment) || !C1047160dFP.LJI(this.LJII)) && c1047160dFP.isDuringPosting(this.LJII)) {
            iLJJI = 8;
        } else {
            iLJJI = LJJI();
        }
        return new C961400b15(iLJJI);
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILJJIL(View itemView, RecyclerView.ViewHolder holder) {
        TextView textView;
        TextView textView2;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.LJIILJJIL(itemView, holder);
        this.LJIIIIZZ = (CommentBottomAreaLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.d_t_res_0x7f0a1fe7);
        this.LJI = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.x6x);
        ALambdaS855S0100000_24 aLambdaS855S0100000_24 = new ALambdaS855S0100000_24(this, 228);
        CommentBottomAreaLayout commentBottomAreaLayout = this.LJIIIIZZ;
        if (commentBottomAreaLayout != null) {
            commentBottomAreaLayout.LIZ("share", this.LJI, null, aLambdaS855S0100000_24, null);
        }
        LJJ();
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
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView4, new ACListenerS61S0100000_24(this, 26));
        }
    }
}
