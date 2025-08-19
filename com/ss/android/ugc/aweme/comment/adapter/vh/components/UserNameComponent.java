package com.ss.android.ugc.aweme.comment.adapter.vh.components;

import X.AbstractC1033910cu2;
import X.AbstractC1040350d4Q;
import X.C0O3W;
import X.C1035680cwt;
import X.C1038390d1G;
import X.C1039400d2t;
import X.C1039410d2u;
import X.C1039440d2x;
import X.C1039470d30;
import X.C1039590d3C;
import X.C1041840d6p;
import X.C1041850d6q;
import X.C1043930dAC;
import X.C1065250dia;
import X.InterfaceC1051350dMA;
import X.InterfaceC961310b0w;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.Constants;
import com.ss.android.ugc.aweme.comment.experiment.CommentListQualityOptExp;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.List;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes18.dex */
public final class UserNameComponent extends AbstractC1040350d4Q<C1039400d2t> {
    public TextView LJI;
    public Comment LJII;
    public final C1039410d2u LJIIIIZZ = new AbstractC1033910cu2() { // from class: X.0d2u
        @Override // X.AbstractC1033910cu2
        public final void LIZLLL(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            this.a.LJJ(view);
        }
    };

    @Override // X.AbstractC1040350d4Q
    public final void LJIJJLI() {
        LJIJ(new ALambdaS908S0100000_24(this, 150));
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILL(InterfaceC961310b0w interfaceC961310b0w) {
        String str;
        C1039400d2t state = (C1039400d2t) interfaceC961310b0w;
        Intrinsics.checkNotNullParameter(state, "state");
        C1039400d2t c1039400d2t = (C1039400d2t) this.LIZLLL;
        TextView textView = null;
        if (c1039400d2t != null) {
            str = c1039400d2t.LIZ;
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, state.LIZ)) {
            TextView textView2 = this.LJI;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleView");
                textView2 = null;
            }
            textView2.setText(state.LIZ);
        }
        C1039400d2t c1039400d2t2 = (C1039400d2t) this.LIZLLL;
        if (c1039400d2t2 != null && c1039400d2t2.LIZIZ == state.LIZIZ) {
            return;
        }
        TextView textView3 = this.LJI;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleView");
        } else {
            textView = textView3;
        }
        textView.setVisibility(state.LIZIZ);
    }

    public final void LJJ(View view) {
        boolean z;
        VideoCommentPageParam videoCommentPageParamLJJIIZI;
        CommentRoot<?> commentRootLJJIII;
        CommentRoot<?> commentRootLJJIII2;
        VideoCommentPageParam videoCommentPageParamLJJIIZI2;
        String strLJJIIJ;
        Comment comment = this.LJII;
        if (comment != null && !comment.getBlockAvatar()) {
            z = true;
        } else {
            z = false;
        }
        InterfaceC1051350dMA commentTrackNode = null;
        if (z) {
            if (SettingsManager.getInstance().getIntValue("ai_clone_comment_guide_settings", 1) != 1 && C1039590d3C.LIZ(this.LJII) && C1039590d3C.LIZJ(this.LJII)) {
                VHSharedDataComponent vHSharedDataComponentLIZIZ = C1038390d1G.LIZIZ(this);
                if (vHSharedDataComponentLIZIZ != null) {
                    Comment comment2 = this.LJII;
                    VHSharedDataComponent vHSharedDataComponentLIZIZ2 = C1038390d1G.LIZIZ(this);
                    if (vHSharedDataComponentLIZIZ2 != null) {
                        strLJJIIJ = vHSharedDataComponentLIZIZ2.LJJIIJ();
                    } else {
                        strLJJIIJ = null;
                    }
                    vHSharedDataComponentLIZIZ.LJJIJIIJI(view, comment2, new C1039440d2x(2, false, strLJJIIJ));
                }
            } else {
                VHSharedDataComponent vHSharedDataComponentLIZIZ3 = C1038390d1G.LIZIZ(this);
                if (vHSharedDataComponentLIZIZ3 != null) {
                    Comment comment3 = this.LJII;
                    List<Integer> list = VHSharedDataComponent.LJIILJJIL;
                    vHSharedDataComponentLIZIZ3.LJJIJIIJIL(view, comment3, 2, "click_comment_name", false, true);
                }
            }
        }
        Comment comment4 = this.LJII;
        VHSharedDataComponent vHSharedDataComponentLIZIZ4 = C1038390d1G.LIZIZ(this);
        if (vHSharedDataComponentLIZIZ4 != null) {
            videoCommentPageParamLJJIIZI = vHSharedDataComponentLIZIZ4.LJJIIZI();
        } else {
            videoCommentPageParamLJJIIZI = null;
        }
        VHSharedDataComponent vHSharedDataComponentLIZIZ5 = C1038390d1G.LIZIZ(this);
        if (vHSharedDataComponentLIZIZ5 != null) {
            commentRootLJJIII = vHSharedDataComponentLIZIZ5.LJJIII();
        } else {
            commentRootLJJIII = null;
        }
        C1035680cwt.LIZ(comment4, videoCommentPageParamLJJIIZI, commentRootLJJIII, "user_info");
        String strLIZ = C0O3W.LIZ(LJIIL());
        VHSharedDataComponent vHSharedDataComponentLIZIZ6 = C1038390d1G.LIZIZ(this);
        if (vHSharedDataComponentLIZIZ6 != null) {
            commentRootLJJIII2 = vHSharedDataComponentLIZIZ6.LJJIII();
        } else {
            commentRootLJJIII2 = null;
        }
        C1041850d6q c1041850d6q = new C1041850d6q("cell_name_tap", strLIZ, commentRootLJJIII2, this.LJII, true, 96);
        VHSharedDataComponent vHSharedDataComponentLIZIZ7 = C1038390d1G.LIZIZ(this);
        if (vHSharedDataComponentLIZIZ7 != null && (videoCommentPageParamLJJIIZI2 = vHSharedDataComponentLIZIZ7.LJJIIZI()) != null) {
            commentTrackNode = videoCommentPageParamLJJIIZI2.getCommentTrackNode();
        }
        C1041840d6p.LIZ(c1041850d6q, commentTrackNode);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0033, code lost:
    
        if (r1 == null) goto L20;
     */
    @Override // X.AbstractC1040350d4Q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.InterfaceC961310b0w LJIJJ(java.lang.Object r7, java.lang.Object r8) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.ss.android.ugc.aweme.comment.model.CommentItemViewState
            r3 = 0
            if (r0 == 0) goto L38
            com.ss.android.ugc.aweme.comment.model.CommentItemViewState r7 = (com.ss.android.ugc.aweme.comment.model.CommentItemViewState) r7
            if (r7 == 0) goto L38
            com.ss.android.ugc.aweme.comment.model.Comment r0 = r7.getComment()
        Ld:
            r6.LJII = r0
            if (r0 == 0) goto L35
            com.ss.android.ugc.aweme.profile.model.User r1 = r0.getUser()
            r5 = 1
            r4 = 0
            if (r1 == 0) goto L35
            boolean r0 = r1.isAdFake()
            if (r0 != r5) goto L3a
            com.ss.android.ugc.aweme.comment.adapter.vh.components.VHSharedDataComponent r0 = X.C1038390d1G.LIZIZ(r6)
            if (r0 == 0) goto L36
            java.lang.String r0 = r0.LJJIIJZLJL()
        L29:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = X.C1039460d2z.LIZ(r0)
            if (r0 == 0) goto L33
            com.ss.android.ugc.aweme.profile.model.User r1 = r0.getAuthor()
        L33:
            if (r1 != 0) goto L3a
        L35:
            return r3
        L36:
            r0 = r3
            goto L29
        L38:
            r0 = r3
            goto Ld
        L3a:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            java.lang.String r0 = r1.getUserDisplayName()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L75
            java.lang.String r0 = ""
            java.lang.String r2 = com.ss.android.ugc.aweme.userservice.api.UserNameUtils.LIZIZ(r1, r0)
        L4d:
            com.ss.android.ugc.aweme.comment.adapter.vh.components.VHSharedDataComponent r0 = X.C1038390d1G.LIZIZ(r6)
            if (r0 == 0) goto L6c
            X.0d2h r1 = r0.LJII
            if (r1 == 0) goto L6c
            com.ss.android.ugc.aweme.comment.model.Comment r0 = r6.LJII
            boolean r0 = r1.LIZIZ(r0)
            if (r0 != r5) goto L6c
            java.util.List<java.lang.Integer> r0 = com.ss.android.ugc.aweme.comment.adapter.vh.components.VHSharedDataComponent.LJIILJJIL
            androidx.recyclerview.widget.RecyclerView$ViewHolder r0 = r6.LJIIJJI()
            boolean r0 = X.C1039470d30.LIZLLL(r0)
            if (r0 != 0) goto L6c
            r4 = 4
        L6c:
            X.0d2t r0 = new X.0d2t
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            r0.<init>(r2, r4, r3, r3)
            return r0
        L75:
            java.lang.String r2 = r1.getUserDisplayName()
            goto L4d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.adapter.vh.components.UserNameComponent.LJIJJ(java.lang.Object, java.lang.Object):X.0b0w");
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILJJIL(View itemView, RecyclerView.ViewHolder holder) {
        int i;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.LJIILJJIL(itemView, holder);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.title);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.LJI = textView;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleView");
            textView = null;
        }
        C1065250dia.LJ(textView);
        TextView textView3 = this.LJI;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleView");
            textView3 = null;
        }
        textView3.setTextSize(1, LargeFontModeService.LIZ().getSpecialDipSize(13.0f, UGCMonitor.EVENT_COMMENT));
        Context context = itemView.getContext();
        if (C1038390d1G.LJ(this)) {
            TextView textView4 = this.LJI;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleView");
                textView4 = null;
            }
            textView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060198));
        } else if (C1038390d1G.LIZLLL(this)) {
            TextView textView5 = this.LJI;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleView");
                textView5 = null;
            }
            textView5.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060097));
        }
        List<Integer> list = VHSharedDataComponent.LJIILJJIL;
        if (C1039470d30.LIZJ(LJIIJJI())) {
            TextView textView6 = this.LJI;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleView");
                textView6 = null;
            }
            ViewGroup.LayoutParams layoutParams = textView6.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.setMargins(Constants.LJII, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
                TextView textView7 = this.LJI;
                if (textView7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("titleView");
                    textView7 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView7, layoutParams);
            }
        }
        TextView textView8 = this.LJI;
        if (textView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleView");
            textView8 = null;
        }
        C1043930dAC.LJ(textView8, C1038390d1G.LIZ(this));
        if (CommentListQualityOptExp.LIZIZ()) {
            TextView textView9 = this.LJI;
            if (textView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleView");
                textView9 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView9, new ACListenerS40S0100000_2(this, 1606));
        } else {
            TextView textView10 = this.LJI;
            if (textView10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleView");
                textView10 = null;
            }
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(textView10, this.LJIIIIZZ);
        }
        TextView textView11 = this.LJI;
        if (textView11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleView");
            textView11 = null;
        }
        ViewGroup.LayoutParams layoutParams2 = textView11.getLayoutParams();
        if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
            i = ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin;
        } else {
            i = 0;
        }
        int i2 = -i;
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 30, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        TextView textView12 = this.LJI;
        if (textView12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleView");
        } else {
            textView2 = textView12;
        }
        C1065250dia.LIZ(textView2, i2, iRoundToInt, 0, 0);
    }
}
