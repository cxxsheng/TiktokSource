package com.ss.android.ugc.aweme.comment.adapter.vh.components.translate;

import X.AbstractC1040350d4Q;
import X.C1037980d0b;
import X.C1038390d1G;
import X.C1040210d4C;
import X.C1040220d4D;
import X.C1042140d7J;
import X.C1044620dBJ;
import X.C1044770dBY;
import X.C1052020dNF;
import X.C1056400dUJ;
import X.C1570550qra;
import X.InterfaceC1038020d0f;
import X.InterfaceC1039280d2h;
import X.InterfaceC1040200d4B;
import X.InterfaceC1040230d4E;
import X.InterfaceC1044930dBo;
import X.InterfaceC961310b0w;
import Y.ACListenerS37S0200000_24;
import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.FoldableViewComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.VHSharedDataComponent;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentListVMData;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.model.TranslateConfig;
import com.ss.android.ugc.aweme.comment.model.TranslateStatus;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.ui.CommentViewDelegate;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.api.GlobalApiKt;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.AFLambdaS382S0000000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.ALambdaS961S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class TranslateStateComponent extends AbstractC1040350d4Q<C1040210d4C> implements InterfaceC1038020d0f {
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(68));
    public Comment LJII;
    public View LJIIIIZZ;
    public View LJIIIZ;
    public TextView LJIIJ;
    public ProgressBar LJIIJJI;
    public ImageView LJIIL;
    public CommentViewDelegate LJIILIIL;

    @Override // X.AbstractC1040350d4Q
    public final void LJIJJLI() {
        LJIJ(AFLambdaS382S0000000_24.get$arr$(26));
    }

    public final InterfaceC1044930dBo LJJI() {
        VHSharedDataComponent vHSharedDataComponentLIZIZ;
        InterfaceC1039280d2h interfaceC1039280d2h;
        Fragment fragment;
        if (!C1044770dBY.LIZ || (vHSharedDataComponentLIZIZ = C1038390d1G.LIZIZ(this)) == null || (interfaceC1039280d2h = vHSharedDataComponentLIZIZ.LJII) == null || (fragment = interfaceC1039280d2h.getFragment()) == null) {
            return null;
        }
        return (InterfaceC1044930dBo) C1056400dUJ.LIZ(InterfaceC1044930dBo.class, fragment);
    }

    @Deprecated(message = "后续会移除，如果要使用，请用相关的Ability")
    public final CommentViewDelegate LJJIFFI() {
        InterfaceC1039280d2h interfaceC1039280d2h;
        Fragment fragment;
        if (C1044770dBY.LIZ) {
            return null;
        }
        CommentViewDelegate commentViewDelegate = this.LJIILIIL;
        if (commentViewDelegate != null) {
            return commentViewDelegate;
        }
        VHSharedDataComponent vHSharedDataComponentLIZIZ = C1038390d1G.LIZIZ(this);
        if (vHSharedDataComponentLIZIZ == null || (interfaceC1039280d2h = vHSharedDataComponentLIZIZ.LJII) == null || (fragment = interfaceC1039280d2h.getFragment()) == null) {
            return null;
        }
        CommentViewDelegate commentViewDelegate2 = C1037980d0b.LIZ(fragment).F;
        this.LJIILIIL = commentViewDelegate2;
        return commentViewDelegate2;
    }

    public final void LJJ() {
        ProgressBar progressBar;
        TextView textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewInflate;
        ViewStub viewStub;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIL(), R.id._053_res_0x7f0ab083);
        this.LJIIIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        ImageView imageView = null;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 instanceof ViewStub) {
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 instanceof ViewStub) && (viewStub = (ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2) != null) {
                viewInflate = viewStub.inflate();
            } else {
                viewInflate = null;
            }
            this.LJIIIZ = viewInflate;
        }
        FoldableViewComponent foldableViewComponent = (FoldableViewComponent) LJIIIIZZ(FoldableViewComponent.class);
        if (foldableViewComponent != null) {
            foldableViewComponent.LJJ(this.LJIIIZ);
        }
        View view = this.LJIIIZ;
        if (view != null) {
            view.setVisibility(0);
        }
        if (this.LJIIIIZZ == null) {
            View view2 = this.LJIIIZ;
            if (view2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._05y_res_0x7f0ab07e);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            this.LJIIIIZZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                Context contextLJIIIZ = LJIIIZ();
                CommentColorMode commentColorModeLIZ = C1038390d1G.LIZ(this);
                if (commentColorModeLIZ == null) {
                    commentColorModeLIZ = CommentColorMode.MODE_LIGHT;
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(CommentColorUtil.LIZ(contextLJIIIZ, R.color.__res_0x7f060040, commentColorModeLIZ));
            }
        }
        if (this.LJIIJ == null) {
            View view3 = this.LJIIIZ;
            if (view3 != null) {
                textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id._052_res_0x7f0ab082);
            } else {
                textView = null;
            }
            this.LJIIJ = textView;
        }
        if (this.LJIIJJI == null) {
            View view4 = this.LJIIIZ;
            if (view4 != null) {
                progressBar = (ProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id._051_res_0x7f0ab081);
            } else {
                progressBar = null;
            }
            this.LJIIJJI = progressBar;
        }
        if (this.LJIIL == null) {
            View view5 = this.LJIIIZ;
            if (view5 != null) {
                imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id._050_res_0x7f0ab080);
            }
            this.LJIIL = imageView;
        }
    }

    @Override // X.InterfaceC1038020d0f
    public final void LIZLLL(CommentItemViewState commentItemViewState) {
        if (C1042140d7J.LJIL(commentItemViewState, TranslateStatus.TRANSLATED_SHOW)) {
            TranslateStatus translateStatus = TranslateStatus.TRANSLATED_HIDE;
            C1042140d7J.LJJI(commentItemViewState, translateStatus);
            LJJII(translateStatus, this.LJII);
        } else {
            if (C1042140d7J.LJIL(commentItemViewState, TranslateStatus.TRANSLATE_ERROR)) {
                TranslateStatus translateStatus2 = TranslateStatus.NOT_TRANSLATE;
                C1042140d7J.LJJI(commentItemViewState, translateStatus2);
                LJJII(translateStatus2, this.LJII);
                return;
            }
            GlobalApiKt.ifNotNull(this.LJII, commentItemViewState, new ALambdaS961S0100000_24(this, 12));
        }
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILL(InterfaceC961310b0w interfaceC961310b0w) {
        TranslateStatus translateStatus;
        String strLJJJJZ;
        TranslateConfig translateConfig;
        Comment comment;
        View view;
        String strLJJJJZ2;
        TranslateConfig translateConfig2;
        View view2;
        Comment comment2;
        CommentItemViewState commentItemViewState;
        C1040210d4C state = (C1040210d4C) interfaceC961310b0w;
        Intrinsics.checkNotNullParameter(state, "state");
        C1040210d4C c1040210d4C = (C1040210d4C) this.LIZLLL;
        if (c1040210d4C != null) {
            translateStatus = c1040210d4C.LIZ;
        } else {
            translateStatus = null;
        }
        if (translateStatus == state.LIZ) {
            if (c1040210d4C != null) {
                commentItemViewState = c1040210d4C.LIZIZ;
            } else {
                commentItemViewState = null;
            }
            if (Intrinsics.areEqual(commentItemViewState, state.LIZIZ)) {
                return;
            }
        }
        TranslateStatus translateStatus2 = state.LIZ;
        CommentItemViewState commentItemViewState2 = state.LIZIZ;
        int i = C1040220d4D.LIZ[translateStatus2.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (translateStatus2 != TranslateStatus.TRANSLATED_HIDE && translateStatus2 != TranslateStatus.NOT_TRANSLATE && translateStatus2 != TranslateStatus.NONE) {
                    if ((commentItemViewState2 == null || (comment2 = commentItemViewState2.getComment()) == null || !comment2.getUserBuried()) && (view2 = this.LJIIIIZZ) != null) {
                        view2.setVisibility(0);
                    }
                } else {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIL(), R.id._053_res_0x7f0ab083);
                    this.LJIIIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                    }
                    View view3 = this.LJIIIIZZ;
                    if (view3 != null) {
                        view3.setVisibility(8);
                    }
                }
                TextView textView = this.LJIIJ;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ProgressBar progressBar = this.LJIIJJI;
                if (progressBar != null) {
                    progressBar.setVisibility(8);
                }
                ImageView imageView = this.LJIIL;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    return;
                }
                return;
            }
            LJJ();
            TextView textView2 = this.LJIIJ;
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
            TextView textView3 = this.LJIIJ;
            if (textView3 != null) {
                boolean z = C1044770dBY.LIZ;
                CommentListVMData commentListVMDataLIZJ = C1044770dBY.LIZJ(LJJI(), LJJIFFI());
                if (commentListVMDataLIZJ == null || (translateConfig2 = commentListVMDataLIZJ.LJIILJJIL) == null || (strLJJJJZ2 = translateConfig2.getFailLabel()) == null) {
                    strLJJJJZ2 = C1044620dBJ.LJJJJZ(R.string.__res_0x7f110a8b);
                }
                textView3.setText(strLJJJJZ2);
            }
            TextView textView4 = this.LJIIJ;
            if (textView4 != null) {
                Context contextLJIIIZ = LJIIIZ();
                CommentColorMode commentColorModeLIZ = C1038390d1G.LIZ(this);
                if (commentColorModeLIZ == null) {
                    commentColorModeLIZ = CommentColorMode.MODE_LIGHT;
                }
                textView4.setTextColor(CommentColorUtil.LIZ(contextLJIIIZ, R.color.__res_0x7f060156, commentColorModeLIZ));
            }
            ACListenerS37S0200000_24 aCListenerS37S0200000_24 = new ACListenerS37S0200000_24(commentItemViewState2, this, 19);
            TextView textView5 = this.LJIIJ;
            if (textView5 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView5, aCListenerS37S0200000_24);
            }
            ImageView imageView2 = this.LJIIL;
            if (imageView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, aCListenerS37S0200000_24);
            }
            View view4 = this.LJIIIIZZ;
            if (view4 != null) {
                view4.setVisibility(0);
            }
            ProgressBar progressBar2 = this.LJIIJJI;
            if (progressBar2 != null) {
                progressBar2.setVisibility(8);
            }
            ImageView imageView3 = this.LJIIL;
            if (imageView3 != null) {
                imageView3.setVisibility(0);
            }
            ImageView imageView4 = this.LJIIL;
            if (imageView4 != null) {
                Context contextLJIIIZ2 = LJIIIZ();
                CommentColorMode commentColorModeLIZ2 = C1038390d1G.LIZ(this);
                if (commentColorModeLIZ2 == null) {
                    commentColorModeLIZ2 = CommentColorMode.MODE_LIGHT;
                }
                imageView4.setImageDrawable(CommentColorUtil.tintDrawable(contextLJIIIZ2, R.drawable.__res_0x7f082ac8, R.color.__res_0x7f060156, commentColorModeLIZ2));
            }
            if (commentItemViewState2 == null || (comment = commentItemViewState2.getComment()) == null || !comment.getUserBuried() || (view = this.LJIIIZ) == null) {
                return;
            }
            view.setVisibility(8);
            return;
        }
        LJJ();
        TextView textView6 = this.LJIIJ;
        if (textView6 != null) {
            textView6.setVisibility(0);
        }
        TextView textView7 = this.LJIIJ;
        if (textView7 != null) {
            boolean z2 = C1044770dBY.LIZ;
            CommentListVMData commentListVMDataLIZJ2 = C1044770dBY.LIZJ(LJJI(), LJJIFFI());
            if (commentListVMDataLIZJ2 == null || (translateConfig = commentListVMDataLIZJ2.LJIILJJIL) == null || (strLJJJJZ = translateConfig.getWaitingLabel()) == null) {
                strLJJJJZ = C1044620dBJ.LJJJJZ(R.string.__res_0x7f110a8e);
            }
            textView7.setText(strLJJJJZ);
        }
        TextView textView8 = this.LJIIJ;
        if (textView8 != null) {
            Context contextLJIIIZ3 = LJIIIZ();
            CommentColorMode commentColorModeLIZ3 = C1038390d1G.LIZ(this);
            if (commentColorModeLIZ3 == null) {
                commentColorModeLIZ3 = CommentColorMode.MODE_LIGHT;
            }
            textView8.setTextColor(CommentColorUtil.LIZ(contextLJIIIZ3, R.color.__res_0x7f060198, commentColorModeLIZ3));
        }
        TextView textView9 = this.LJIIJ;
        if (textView9 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView9, null);
        }
        ProgressBar progressBar3 = this.LJIIJJI;
        if (progressBar3 != null) {
            Context contextLJIIIZ4 = LJIIIZ();
            CommentColorMode commentColorModeLIZ4 = C1038390d1G.LIZ(this);
            if (commentColorModeLIZ4 == null) {
                commentColorModeLIZ4 = CommentColorMode.MODE_LIGHT;
            }
            progressBar3.setIndeterminateTintList(ColorStateList.valueOf(CommentColorUtil.LIZ(contextLJIIIZ4, R.color.__res_0x7f060187, commentColorModeLIZ4)));
        }
        View view5 = this.LJIIIIZZ;
        if (view5 != null) {
            view5.setVisibility(0);
        }
        ProgressBar progressBar4 = this.LJIIJJI;
        if (progressBar4 != null) {
            progressBar4.setVisibility(0);
        }
        ImageView imageView5 = this.LJIIL;
        if (imageView5 == null) {
            return;
        }
        imageView5.setVisibility(8);
    }

    @Override // X.AbstractC1040350d4Q
    public final InterfaceC961310b0w LJIJJ(Object obj, Object obj2) {
        CommentItemViewState commentItemViewState;
        Comment comment = null;
        if (obj instanceof CommentItemViewState) {
            commentItemViewState = (CommentItemViewState) obj;
            if (commentItemViewState != null) {
                comment = commentItemViewState.getComment();
            }
        } else {
            commentItemViewState = null;
        }
        this.LJII = comment;
        if (comment != null && comment.getCanTranslate()) {
            TranslateStatus translateStatusLJIILLIIL = C1042140d7J.LJIILLIIL(commentItemViewState);
            if (translateStatusLJIILLIIL == null) {
                translateStatusLJIILLIIL = TranslateStatus.NONE;
            }
            return new C1040210d4C(commentItemViewState, translateStatusLJIILLIIL);
        }
        return new C1040210d4C(commentItemViewState, TranslateStatus.NONE);
    }

    public final void LJJII(TranslateStatus translateStatus, Comment comment) {
        String cid;
        String cid2;
        String enterFrom;
        String str;
        String cid3;
        CommentRoot<?> commentRootLJJIII;
        String uid;
        User user;
        CommentRoot<?> commentRootLJJIII2;
        VideoCommentPageParam videoCommentPageParamLJJIIZI;
        CommentRoot<?> commentRootLJJIII3 = null;
        if (comment != null) {
            cid = comment.getCid();
        } else {
            cid = null;
        }
        Comment comment2 = this.LJII;
        if (comment2 != null) {
            cid2 = comment2.getCid();
        } else {
            cid2 = null;
        }
        if (!Intrinsics.areEqual(cid, cid2)) {
            return;
        }
        LJIJ(new ALambdaS908S0100000_24(translateStatus, 154));
        if (translateStatus == TranslateStatus.TRANSLATE_ERROR) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("action_type", "show");
            VHSharedDataComponent vHSharedDataComponentLIZIZ = C1038390d1G.LIZIZ(this);
            if (vHSharedDataComponentLIZIZ != null && (videoCommentPageParamLJJIIZI = vHSharedDataComponentLIZIZ.LJJIIZI()) != null) {
                enterFrom = videoCommentPageParamLJJIIZI.getEnterFrom();
            } else {
                enterFrom = null;
            }
            eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
            VHSharedDataComponent vHSharedDataComponentLIZIZ2 = C1038390d1G.LIZIZ(this);
            if (vHSharedDataComponentLIZIZ2 != null && (commentRootLJJIII2 = vHSharedDataComponentLIZIZ2.LJJIII()) != null) {
                str = commentRootLJJIII2.LIZ;
            } else {
                str = null;
            }
            eventMapBuilderNewBuilder.appendParam("group_id", str);
            eventMapBuilderNewBuilder.appendParam("language", C1570550qra.LIZ());
            Comment comment3 = this.LJII;
            if (comment3 != null) {
                cid3 = comment3.getCid();
            } else {
                cid3 = null;
            }
            eventMapBuilderNewBuilder.appendParam("comment_id", cid3);
            VHSharedDataComponent vHSharedDataComponentLIZIZ3 = C1038390d1G.LIZIZ(this);
            if (vHSharedDataComponentLIZIZ3 != null) {
                commentRootLJJIII = vHSharedDataComponentLIZIZ3.LJJIII();
            } else {
                commentRootLJJIII = null;
            }
            eventMapBuilderNewBuilder.appendParam("author_id", C1052020dNF.LIZ(commentRootLJJIII));
            Comment comment4 = this.LJII;
            if (comment4 != null && (user = comment4.getUser()) != null) {
                uid = user.getUid();
            } else {
                uid = null;
            }
            VHSharedDataComponent vHSharedDataComponentLIZIZ4 = C1038390d1G.LIZIZ(this);
            if (vHSharedDataComponentLIZIZ4 != null) {
                commentRootLJJIII3 = vHSharedDataComponentLIZIZ4.LJJIII();
            }
            eventMapBuilderNewBuilder.appendParam("is_author", Intrinsics.areEqual(uid, C1052020dNF.LIZ(commentRootLJJIII3)) ? 1 : 0);
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("translate_comment_fail", mapBuilder, "com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsKt", "com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsKt", "mobTranslateFail", "(Ljava/util/Map;)V", "0");
        }
        InterfaceC1040230d4E interfaceC1040230d4E = (InterfaceC1040230d4E) LJIILIIL(InterfaceC1040230d4E.class);
        if (interfaceC1040230d4E != null) {
            interfaceC1040230d4E.LIZ();
        }
        InterfaceC1040200d4B interfaceC1040200d4B = (InterfaceC1040200d4B) LJIILIIL(InterfaceC1040200d4B.class);
        if (interfaceC1040200d4B != null) {
            interfaceC1040200d4B.LIZIZ();
        }
    }
}
