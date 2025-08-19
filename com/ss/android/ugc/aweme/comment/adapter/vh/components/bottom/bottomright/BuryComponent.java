package com.ss.android.ugc.aweme.comment.adapter.vh.components.bottom.bottomright;

import X.AbstractC1038310d18;
import X.C1038030d0g;
import X.C1038060d0j;
import X.C1038080d0l;
import X.C1038110d0o;
import X.C1038120d0p;
import X.C1038390d1G;
import X.C1047100dFJ;
import X.C960060ayv;
import X.InterfaceC1035860cxB;
import X.InterfaceC1038010d0e;
import X.InterfaceC1038040d0h;
import X.InterfaceC1038070d0k;
import X.InterfaceC1038090d0m;
import X.InterfaceC961310b0w;
import Y.ACListenerS61S0100000_24;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.VHSharedDataComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.base.ElementComponentType;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.merge.CommentListMergeManager;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.param.CommentListPanelConfig;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.ui.diggbury.view.BuryView2;
import com.ss.android.ugc.aweme.experiment.CommentFeatureSettingsForCommentMerge;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class BuryComponent extends AbstractC1038310d18<C1038080d0l> implements InterfaceC1038040d0h {
    public BuryView2 LJI;
    public InterfaceC1038010d0e LJII;
    public InterfaceC1038090d0m LJIIIIZZ;
    public Comment LJIIIZ;
    public boolean LJIIJ;
    public VideoCommentPageParam LJIIJJI;
    public CommentRoot<?> LJIIL;
    public CommentItemViewState LJIILIIL;
    public final Lazy LJIILJJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 233));

    @Override // X.AbstractC1038310d18
    public final ElementComponentType LJJI() {
        return ElementComponentType.BURY;
    }

    @Override // X.AbstractC1040350d4Q
    public final InterfaceC961310b0w LJIJI(Object obj) {
        C1038060d0j c1038060d0j;
        if (!(obj instanceof C1038060d0j) || (c1038060d0j = (C1038060d0j) obj) == null) {
            return null;
        }
        return new C1038080d0l(c1038060d0j.LIZ, c1038060d0j.LIZJ, c1038060d0j.LIZIZ, c1038060d0j.LIZLLL, c1038060d0j.LJ, c1038060d0j.LJFF);
    }

    @Override // X.InterfaceC1038040d0h
    public final void LJI(int i) {
        Boolean bool;
        C960060ayv c960060ayvConfig;
        BuryView2 buryView2 = null;
        if (LJIIIIZZ(C1038030d0g.class) != null) {
            bool = Boolean.FALSE;
        } else {
            bool = null;
        }
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            BuryView2 buryView22 = this.LJI;
            if (buryView22 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("buryNewView");
                buryView22 = null;
            }
            if (buryView22.getVisibility() == 8 && i == 0) {
                return;
            }
        }
        if (CommentFeatureSettingsForCommentMerge.LIZ()) {
            Lazy lazy = CommentListMergeManager.LIZ;
            InterfaceC1035860cxB interfaceC1035860cxBLIZIZ = CommentListMergeManager.LIZIZ(this.LJIIIZ);
            Comment comment = this.LJIIIZ;
            if (comment != null && interfaceC1035860cxBLIZIZ != null && interfaceC1035860cxBLIZIZ.LIZJ(comment) && (c960060ayvConfig = interfaceC1035860cxBLIZIZ.config()) != null && !c960060ayvConfig.LIZ) {
                i = 8;
            }
        }
        BuryView2 buryView23 = this.LJI;
        if (buryView23 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("buryNewView");
        } else {
            buryView2 = buryView23;
        }
        buryView2.setVisibility(i);
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILL(InterfaceC961310b0w interfaceC961310b0w) {
        Comment comment;
        VHSharedDataComponent vHSharedDataComponentLIZIZ;
        VideoCommentPageParam videoCommentPageParamLJJIIZI;
        CommentListPanelConfig commentListPanelConfig;
        C1038060d0j state = (C1038060d0j) interfaceC961310b0w;
        Intrinsics.checkNotNullParameter(state, "state");
        this.LJIIL = state.LIZIZ;
        this.LJIIJJI = state.LIZJ;
        CommentItemViewState commentItemViewState = state.LIZ;
        BuryView2 buryView2 = null;
        if (commentItemViewState != null) {
            comment = commentItemViewState.getComment();
        } else {
            comment = null;
        }
        this.LJIIIZ = comment;
        this.LJIIJ = state.LIZLLL;
        this.LJIILIIL = state.LIZ;
        BuryView2 buryView22 = this.LJI;
        if (buryView22 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("buryNewView");
            buryView22 = null;
        }
        boolean z = state.LIZLLL;
        boolean z2 = state.LJ;
        buryView22.c = z;
        buryView22.e = z2;
        Comment comment2 = this.LJIIIZ;
        if (comment2 != null) {
            BuryView2 buryView23 = this.LJI;
            if (buryView23 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("buryNewView");
            } else {
                buryView2 = buryView23;
            }
            buryView2.LIZJ(0L, comment2.getUserBuried(), false);
            if (C1047100dFJ.LJII(this.LJIIL) || ((vHSharedDataComponentLIZIZ = C1038390d1G.LIZIZ(this)) != null && (videoCommentPageParamLJJIIZI = vHSharedDataComponentLIZIZ.LJJIIZI()) != null && (commentListPanelConfig = videoCommentPageParamLJJIIZI.getCommentListPanelConfig()) != null && !commentListPanelConfig.isHasItemBury())) {
                LJI(8);
            } else {
                LJI(0);
            }
        }
    }

    @Override // X.AbstractC1038310d18
    public final View LJJ(View itemView, RecyclerView.ViewHolder holder) {
        C1038120d0p c1038120d0pB9;
        C1038110d0o c1038110d0oC9;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(holder, "holder");
        Context context = LJIIIZ();
        Intrinsics.checkNotNullParameter(context, "context");
        BuryView2 buryView2 = new BuryView2(context, null);
        this.LJI = buryView2;
        buryView2.setClipChildren(false);
        BuryView2 buryView22 = this.LJI;
        if (buryView22 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("buryNewView");
            buryView22 = null;
        }
        double d = 6;
        buryView22.setPadding(UnitUtils.dp2px(d), 0, UnitUtils.dp2px(d), 0);
        BuryView2 buryView23 = this.LJI;
        if (buryView23 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("buryNewView");
            buryView23 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(buryView23, new ViewGroup.LayoutParams(UnitUtils.dp2px(42), UnitUtils.dp2px(32)));
        CommentColorMode commentColorModeLIZ = C1038390d1G.LIZ(this);
        if (commentColorModeLIZ != null) {
            BuryView2 buryView24 = this.LJI;
            if (buryView24 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("buryNewView");
                buryView24 = null;
            }
            buryView24.setColorMode(commentColorModeLIZ);
        }
        InterfaceC1038070d0k interfaceC1038070d0k = (InterfaceC1038070d0k) LJIILIIL(InterfaceC1038070d0k.class);
        if (interfaceC1038070d0k != null) {
            c1038120d0pB9 = interfaceC1038070d0k.b9();
        } else {
            c1038120d0pB9 = null;
        }
        this.LJII = c1038120d0pB9;
        InterfaceC1038070d0k interfaceC1038070d0k2 = (InterfaceC1038070d0k) LJIILIIL(InterfaceC1038070d0k.class);
        if (interfaceC1038070d0k2 != null) {
            c1038110d0oC9 = interfaceC1038070d0k2.c9();
        } else {
            c1038110d0oC9 = null;
        }
        this.LJIIIIZZ = c1038110d0oC9;
        BuryView2 buryView25 = this.LJI;
        if (buryView25 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("buryNewView");
            buryView25 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(buryView25, new ACListenerS61S0100000_24(this, 27));
        BuryView2 buryView26 = this.LJI;
        if (buryView26 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("buryNewView");
            return null;
        }
        return buryView26;
    }
}
