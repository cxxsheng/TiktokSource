package com.ss.android.ugc.aweme.comment.adapter.vh.components;

import X.AbstractC1040350d4Q;
import X.C1037980d0b;
import X.C1038390d1G;
import X.C1038500d1R;
import X.C1038510d1S;
import X.C1040040d3v;
import X.C1041120d5f;
import X.C1041510d6I;
import X.C1041530d6K;
import X.C1044620dBJ;
import X.C1044770dBY;
import X.C1045080dC3;
import X.C1047160dFP;
import X.C1052020dNF;
import X.C1065250dia;
import X.C1068710doA;
import X.C10W6;
import X.C1748690vUu;
import X.C894803Ux;
import X.C961360b11;
import X.InterfaceC1039280d2h;
import X.InterfaceC1044810dBc;
import X.InterfaceC961310b0w;
import X.RunnableC1040060d3x;
import Y.ACListenerS61S0100000_24;
import Y.ARunnableS3S0202000_24;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.popover.DuxPopover;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.translate.TranslateEntranceComponent;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.experiment.CommentPublishComponentFixSettings;
import com.ss.android.ugc.aweme.comment.merge.CommentListMergeManager;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentImageStruct;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.model.CreateAwemeConfig;
import com.ss.android.ugc.aweme.comment.param.PublishGuideType;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.settings.CommentTranslateBtnShownFixSettings;
import com.ss.android.ugc.aweme.comment.ui.CommentBottomAreaLayout;
import com.ss.android.ugc.aweme.comment.ui.CommentViewDelegate;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentOrientationViewModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.ImagePublishConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class PublishComponent extends AbstractC1040350d4Q<C961360b11> {
    public static final /* synthetic */ int LJIILJJIL = 0;
    public TextView LJI;
    public Comment LJII;
    public CommentItemViewState LJIIIIZZ;
    public CommentBottomAreaLayout LJIIIZ;
    public DuxPopover LJIIJ;
    public RunnableC1040060d3x LJIIJJI;
    public boolean LJIIL;
    public C1041510d6I LJIILIIL;

    public final InterfaceC1044810dBc LJJI() {
        VHSharedDataComponent vHSharedDataComponentLIZIZ;
        InterfaceC1039280d2h interfaceC1039280d2h;
        Fragment fragment;
        if (!C1044770dBY.LIZ || (vHSharedDataComponentLIZIZ = C1038390d1G.LIZIZ(this)) == null || (interfaceC1039280d2h = vHSharedDataComponentLIZIZ.LJII) == null || (fragment = interfaceC1039280d2h.getFragment()) == null) {
            return null;
        }
        InterfaceC1044810dBc.J2.getClass();
        return C1041120d5f.LIZ(fragment);
    }

    public final CommentViewDelegate LJJIFFI() {
        VHSharedDataComponent vHSharedDataComponentLIZIZ;
        InterfaceC1039280d2h interfaceC1039280d2h;
        Fragment fragment;
        if (C1044770dBY.LIZ || (vHSharedDataComponentLIZIZ = C1038390d1G.LIZIZ(this)) == null || (interfaceC1039280d2h = vHSharedDataComponentLIZIZ.LJII) == null || (fragment = interfaceC1039280d2h.getFragment()) == null) {
            return null;
        }
        if (CommentPublishComponentFixSettings.LIZ() && fragment.getActivity() == null) {
            return null;
        }
        return C1037980d0b.LIZ(fragment).F;
    }

    public final void LJJ() {
        ViewParent parent;
        TextView textView = this.LJI;
        if (textView == null || textView.getVisibility() != 0 || this.LJIIL) {
            return;
        }
        this.LJIIL = true;
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 34, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        TextView textView2 = this.LJI;
        CommentBottomAreaLayout commentBottomAreaLayout = this.LJIIIZ;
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

    public final int LJJII() {
        CommentRoot<?> commentRootLJJIII;
        Comment comment;
        String string;
        CommentOrientationViewModel commentOrientationViewModel;
        String buttonText;
        CreateAwemeConfig createAwemeConfig;
        String buttonText2;
        CreateAwemeConfig createAwemeConfig2;
        VHSharedDataComponent vHSharedDataComponentLIZIZ = C1038390d1G.LIZIZ(this);
        String cid = null;
        if (vHSharedDataComponentLIZIZ != null) {
            commentRootLJJIII = vHSharedDataComponentLIZIZ.LJJIII();
        } else {
            commentRootLJJIII = null;
        }
        if (C1041530d6K.LIZ(commentRootLJJIII, C1044620dBJ.LJJIJIIJI(this.LJII))) {
            if (C1041530d6K.LIZJ(this.LJII)) {
                Comment comment2 = this.LJII;
                if (comment2 != null && (createAwemeConfig2 = comment2.getCreateAwemeConfig()) != null) {
                    buttonText2 = createAwemeConfig2.getButtonText();
                } else {
                    buttonText2 = null;
                }
                if (!C1748690vUu.LIZ(buttonText2)) {
                    return 8;
                }
            }
            if (C1041530d6K.LIZIZ(this.LJII)) {
                Comment comment3 = this.LJII;
                if (comment3 != null && (createAwemeConfig = comment3.getCreateAwemeConfig()) != null) {
                    buttonText = createAwemeConfig.getButtonText();
                } else {
                    buttonText = null;
                }
                if (!C1748690vUu.LIZ(buttonText)) {
                    return 8;
                }
            }
            if (!C1045080dC3.LIZ(LJIIIZ())) {
                Lazy lazy = CommentListMergeManager.LIZ;
                if (!CommentListMergeManager.LJ(this.LJII)) {
                    VHSharedDataComponent vHSharedDataComponentLIZIZ2 = C1038390d1G.LIZIZ(this);
                    if ((vHSharedDataComponentLIZIZ2 != null && (commentOrientationViewModel = vHSharedDataComponentLIZIZ2.LJIIJJI) != null && commentOrientationViewModel.dl1()) || !C1040040d3v.LIZ() || (comment = this.LJII) == null || !Intrinsics.areEqual(C1044620dBJ.LJIIIIZZ(comment), AccountProxyService.userService().getCurUserId())) {
                        return 8;
                    }
                    Comment comment4 = this.LJII;
                    if (comment4 != null) {
                        string = Integer.valueOf(comment4.getServiceId()).toString();
                    } else {
                        string = null;
                    }
                    if (!Intrinsics.areEqual(string, "0")) {
                        return 8;
                    }
                    Comment comment5 = this.LJII;
                    if (comment5 != null) {
                        cid = comment5.getCid();
                    }
                    if (StringExtKt.isNotNullOrEmpty(cid)) {
                        return 0;
                    }
                    return 8;
                }
                return 8;
            }
            return 8;
        }
        return 8;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0d3x, java.lang.Runnable] */
    public final void LJJIII(final boolean z) {
        Integer commentPanelGuide;
        TextView textView;
        RunnableC1040060d3x runnableC1040060d3x;
        ImagePublishConfig imagePublishConfig = C1040040d3v.LIZ;
        if (imagePublishConfig != null && (commentPanelGuide = imagePublishConfig.getCommentPanelGuide()) != null && commentPanelGuide.intValue() == 1 && !C1068710doA.LIZIZ() && (textView = this.LJI) != null && textView.getVisibility() == 0) {
            boolean z2 = C1044770dBY.LIZ;
            RecyclerView recyclerViewLJFF = C1044770dBY.LJFF(LJJI(), LJJIFFI());
            if (recyclerViewLJFF != null && recyclerViewLJFF.getScrollState() == 0) {
                if (CommentPublishComponentFixSettings.LIZ() && (runnableC1040060d3x = this.LJIIJJI) != null) {
                    ThreadUtils.LIZ(runnableC1040060d3x);
                }
                ?? r2 = new Runnable() { // from class: X.0d3x
                    public CallbackRunnable _d_p;

                    /* JADX WARN: Code restructure failed: missing block: B:127:0x0234, code lost:
                    
                        if (X.C1748690vUu.LIZ(r7) != false) goto L96;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:95:0x0197, code lost:
                    
                        if (X.C1748690vUu.LIZ(r7) != false) goto L96;
                     */
                    /* JADX WARN: Removed duplicated region for block: B:129:0x0238 A[PHI: r10
                      0x0238: PHI (r10v4 java.lang.String) = 
                      (r10v2 java.lang.String)
                      (r10v2 java.lang.String)
                      (r10v2 java.lang.String)
                      (r10v2 java.lang.String)
                      (r10v7 java.lang.String)
                     binds: [B:121:0x0222, B:123:0x0228, B:125:0x022e, B:127:0x0234, B:97:0x019a] A[DONT_GENERATE, DONT_INLINE]] */
                    /* JADX WARN: Removed duplicated region for block: B:19:0x004d  */
                    /* JADX WARN: Removed duplicated region for block: B:98:0x019c A[PHI: r10
                      0x019c: PHI (r10v6 java.lang.String) = (r10v2 java.lang.String), (r10v2 java.lang.String), (r10v2 java.lang.String), (r10v7 java.lang.String) binds: [B:91:0x018b, B:93:0x0191, B:95:0x0197, B:97:0x019a] A[DONT_GENERATE, DONT_INLINE]] */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void run() {
                        /*
                            Method dump skipped, instructions count: 620
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1040060d3x.run():void");
                    }
                };
                ThreadUtils.LIZJ(150L, r2);
                this.LJIIJJI = r2;
            }
        }
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILL(InterfaceC961310b0w interfaceC961310b0w) {
        boolean zLJII;
        Comment comment;
        CreateAwemeConfig createAwemeConfig;
        String buttonText;
        TextView textView;
        TranslateEntranceComponent translateEntranceComponent;
        Aweme awemeLIZIZ;
        String strLJJIIJ;
        String aid;
        String authorUid;
        String authorUid2;
        String str;
        Integer numValueOf;
        List<CommentImageStruct> imageList;
        String cid;
        CommentRoot<?> commentRootLJJIII;
        C961360b11 state = (C961360b11) interfaceC961310b0w;
        Intrinsics.checkNotNullParameter(state, "state");
        C961360b11 c961360b11 = (C961360b11) this.LIZLLL;
        boolean z = true;
        if (c961360b11 != null && c961360b11.LIZ == state.LIZ) {
            return;
        }
        TextView textView2 = this.LJI;
        if (textView2 != null) {
            textView2.setVisibility(state.LIZ);
        }
        CommentItemViewState commentItemViewState = this.LJIIIIZZ;
        if (commentItemViewState != null) {
            zLJII = commentItemViewState.LJII();
        } else {
            zLJII = false;
        }
        LJJIII(zLJII);
        CommentItemViewState commentItemViewState2 = this.LJIIIIZZ;
        if (commentItemViewState2 != null) {
            commentItemViewState2.LJJIZ(false);
        }
        TextView textView3 = this.LJI;
        if (textView3 != null && textView3.getVisibility() == 0) {
            Comment comment2 = this.LJII;
            VHSharedDataComponent vHSharedDataComponentLIZIZ = C1038390d1G.LIZIZ(this);
            CommentRoot<?> commentRootLJJIII2 = null;
            if (vHSharedDataComponentLIZIZ != null && (commentRootLJJIII = vHSharedDataComponentLIZIZ.LJJIII()) != null) {
                awemeLIZIZ = C1052020dNF.LIZIZ(commentRootLJJIII);
            } else {
                awemeLIZIZ = null;
            }
            VHSharedDataComponent vHSharedDataComponentLIZIZ2 = C1038390d1G.LIZIZ(this);
            String str2 = "";
            if (vHSharedDataComponentLIZIZ2 == null || (strLJJIIJ = vHSharedDataComponentLIZIZ2.LJJIIJ()) == null) {
                strLJJIIJ = "";
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", strLJJIIJ);
            if (awemeLIZIZ == null || (aid = awemeLIZIZ.getAid()) == null) {
                aid = "";
            }
            eventMapBuilderNewBuilder.appendParam("group_id", aid);
            if (awemeLIZIZ == null || (authorUid = awemeLIZIZ.getAuthorUid()) == null) {
                authorUid = "";
            }
            eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
            if (comment2 != null && (cid = comment2.getCid()) != null) {
                str2 = cid;
            }
            eventMapBuilderNewBuilder.appendParam("comment_id", str2);
            if (awemeLIZIZ != null) {
                authorUid2 = awemeLIZIZ.getAuthorUid();
            } else {
                authorUid2 = null;
            }
            boolean zLJJ = C10W6.LJJ(authorUid2);
            String str3 = ProfileManager.VERSION;
            if (!zLJJ) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            eventMapBuilderNewBuilder.appendParam("is_author", str);
            if (!C1044620dBJ.LJJIJIIJI(comment2)) {
                str3 = "0";
            }
            eventMapBuilderNewBuilder.appendParam("incl_picture", str3);
            if (comment2 != null && (imageList = comment2.getImageList()) != null) {
                numValueOf = Integer.valueOf(imageList.size());
            } else {
                numValueOf = null;
            }
            eventMapBuilderNewBuilder.appendParam("pic_num", numValueOf);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("comment_to_publish_btn_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentImagePublishStatistics", "com.ss.android.ugc.aweme.comment.statistics.CommentImagePublishStatistics", "mobCommentImagePublishItemShow", "(Lcom/ss/android/ugc/aweme/comment/model/Comment;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;)V", "0");
            Context contextLJIIIZ = LJIIIZ();
            Comment comment3 = this.LJII;
            VHSharedDataComponent vHSharedDataComponentLIZIZ3 = C1038390d1G.LIZIZ(this);
            if (vHSharedDataComponentLIZIZ3 != null) {
                commentRootLJJIII2 = vHSharedDataComponentLIZIZ3.LJJIII();
            }
            this.LJIILIIL = new C1041510d6I(contextLJIIIZ, comment3, commentRootLJJIII2, false);
            LJJ();
        }
        if ((C1041530d6K.LIZIZ(this.LJII) || C1041530d6K.LIZJ(this.LJII)) && (comment = this.LJII) != null && (createAwemeConfig = comment.getCreateAwemeConfig()) != null && (buttonText = createAwemeConfig.getButtonText()) != null && (textView = this.LJI) != null) {
            textView.setText(buttonText);
        }
        if (((Boolean) CommentTranslateBtnShownFixSettings.LIZ.getValue()).booleanValue()) {
            if (state.LIZ != 0 || (translateEntranceComponent = (TranslateEntranceComponent) LJIIIIZZ(TranslateEntranceComponent.class)) == null) {
                return;
            }
            translateEntranceComponent.LJIJ = true;
            return;
        }
        TranslateEntranceComponent translateEntranceComponent2 = (TranslateEntranceComponent) LJIIIIZZ(TranslateEntranceComponent.class);
        if (translateEntranceComponent2 == null) {
            return;
        }
        if (state.LIZ != 0) {
            z = false;
        }
        translateEntranceComponent2.LJIJ = z;
    }

    @Override // X.AbstractC1040350d4Q
    public final InterfaceC961310b0w LJIJJ(Object obj, Object obj2) {
        CommentItemViewState commentItemViewState;
        int iLJJII;
        Comment comment = null;
        if (obj instanceof CommentItemViewState) {
            commentItemViewState = (CommentItemViewState) obj;
        } else {
            commentItemViewState = null;
        }
        this.LJIIIIZZ = commentItemViewState;
        if (commentItemViewState != null) {
            comment = commentItemViewState.getComment();
        }
        this.LJII = comment;
        C1041510d6I c1041510d6I = this.LJIILIIL;
        if (c1041510d6I != null) {
            c1041510d6I.LIZIZ = comment;
            PublishGuideType publishGuideType = PublishGuideType.NO;
            Intrinsics.checkNotNullParameter(publishGuideType, "<set-?>");
            c1041510d6I.LJ = publishGuideType;
        }
        C1047160dFP c1047160dFP = C1047160dFP.LIZ;
        if ((!c1047160dFP.isDuringPosting(this.LJII) || !C1047160dFP.LJI(this.LJII)) && c1047160dFP.isDuringPosting(this.LJII)) {
            iLJJII = 8;
        } else {
            iLJJII = LJJII();
        }
        return new C961360b11(iLJJII);
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILJJIL(View itemView, RecyclerView.ViewHolder holder) {
        TextView textView;
        Object context;
        InterfaceC1039280d2h interfaceC1039280d2h;
        LifecycleOwner lifecycleOwner;
        InterfaceC1039280d2h interfaceC1039280d2h2;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.LJIILJJIL(itemView, holder);
        this.LJIIIZ = (CommentBottomAreaLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.d_t_res_0x7f0a1fe7);
        this.LJI = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.u5y);
        ALambdaS855S0100000_24 aLambdaS855S0100000_24 = new ALambdaS855S0100000_24(this, 224);
        CommentBottomAreaLayout commentBottomAreaLayout = this.LJIIIZ;
        if (commentBottomAreaLayout != null) {
            commentBottomAreaLayout.LIZ("publish", this.LJI, null, aLambdaS855S0100000_24, null);
        }
        LJJ();
        TextView textView2 = this.LJI;
        if (textView2 != null) {
            CommentColorMode commentColorModeLIZ = C1038390d1G.LIZ(this);
            Context contextLJIIIZ = LJIIIZ();
            if (commentColorModeLIZ == null) {
                commentColorModeLIZ = CommentColorMode.MODE_LIGHT;
            }
            textView2.setTextColor(CommentColorUtil.LIZ(contextLJIIIZ, R.color.__res_0x7f060198, commentColorModeLIZ));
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
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView4, new ACListenerS61S0100000_24(this, 24));
        }
        if (CommentPublishComponentFixSettings.LIZ()) {
            VHSharedDataComponent vHSharedDataComponentLIZIZ = C1038390d1G.LIZIZ(this);
            if (vHSharedDataComponentLIZIZ == null || (interfaceC1039280d2h2 = vHSharedDataComponentLIZIZ.LJII) == null || (context = interfaceC1039280d2h2.getFragment()) == null) {
                VHSharedDataComponent vHSharedDataComponentLIZIZ2 = C1038390d1G.LIZIZ(this);
                if (vHSharedDataComponentLIZIZ2 != null && (interfaceC1039280d2h = vHSharedDataComponentLIZIZ2.LJII) != null) {
                    context = interfaceC1039280d2h.getContext();
                } else {
                    context = null;
                }
            }
            if ((context instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) context) != null) {
                lifecycleOwner.getLifecycle().addObserver(new C894803Ux(lifecycleOwner, new ALambdaS855S0100000_24(this, 223)));
            }
        }
    }
}
