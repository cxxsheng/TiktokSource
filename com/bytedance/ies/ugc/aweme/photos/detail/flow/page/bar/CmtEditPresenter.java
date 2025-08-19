package com.bytedance.ies.ugc.aweme.photos.detail.flow.page.bar;

import X.AbstractC1054300dQv;
import X.AbstractC1055390dSg;
import X.AbstractC1071590dso;
import X.C03B7;
import X.C1054510dRG;
import X.C1060860dbV;
import X.C1060870dbW;
import X.C1071660dsv;
import X.C1072200dtn;
import X.C506670JnC;
import X.InterfaceC1051350dMA;
import X.InterfaceC1056080dTn;
import X.InterfaceC1068150dnG;
import Y.ATListenerS630S0100000_24;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.qcomponent.lifecycle.OwnerViewModelLazy;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.bar.CmtEditPresenter;
import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.input.ICommentInputManager;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentResponse;
import com.ss.android.ugc.aweme.comment.param.CommentInputParam;
import com.ss.android.ugc.aweme.comment.param.CommentPublishScene;
import com.ss.android.ugc.aweme.comment.param.PublishMobParam;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.services.ICmtInputManagerParam;
import com.ss.android.ugc.aweme.comment.services.OnKeyBoardService;
import com.ss.android.ugc.aweme.comment.statistics.CommentMobParameters;
import com.ss.android.ugc.aweme.comment.statistics.SupportedCmtTrackChainEvents;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.social.at.MentionEditText;
import java.lang.ref.SoftReference;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS549S0200000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes18.dex */
public final class CmtEditPresenter extends AbstractC1071590dso {
    public final OwnerViewModelLazy i = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1072200dtn.class), new ALambdaS855S0100000_24((InterfaceC1068150dnG) this, 98), null);
    public final OwnerViewModelLazy j = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1071660dsv.class), new ALambdaS855S0100000_24(this, 97), null);
    public MentionEditText k;

    public final C1071660dsv LJJJJ() {
        return (C1071660dsv) this.j.getValue();
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIIJZLJL() {
        MentionEditText mentionEditText = (MentionEditText) LJJII(R.id.fpt);
        mentionEditText.setMentionTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(mentionEditText.getContext(), R.color.TextPrimary));
        this.k = mentionEditText;
        LJJJJ().z.LIZLLL(getOwner(), new C506670JnC(new Function1<SoftReference<InterfaceC1056080dTn>, Unit>() { // from class: com.bytedance.ies.ugc.aweme.photos.detail.flow.page.bar.CmtEditPresenter$onBind$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SoftReference<InterfaceC1056080dTn> softReference) {
                ICommentInputManager iCommentInputManagerLLJLLIL;
                SoftReference<InterfaceC1056080dTn> it = softReference;
                Intrinsics.checkNotNullParameter(it, "it");
                final CmtEditPresenter cmtEditPresenter = this.this$0;
                InterfaceC1056080dTn interfaceC1056080dTn = it.get();
                cmtEditPresenter.getClass();
                if (interfaceC1056080dTn != null) {
                    iCommentInputManagerLLJLLIL = interfaceC1056080dTn.V9();
                } else {
                    iCommentInputManagerLLJLLIL = null;
                }
                final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                if (iCommentInputManagerLLJLLIL == null) {
                    booleanRef.element = true;
                    LifecycleOwner lifecycleOwnerLJJJ = cmtEditPresenter.LJJJ();
                    Intrinsics.checkNotNull(lifecycleOwnerLJJJ, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
                    Fragment fragment = (Fragment) lifecycleOwnerLJJJ;
                    CommentService.LIZ.getClass();
                    CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
                    fragment.hashCode();
                    iCommentInputManagerLLJLLIL = commentServiceLLLL.LLJLLIL(fragment, new AbstractC1055390dSg() { // from class: X.0dnC
                        @Override // X.AbstractC1055390dSg
                        public final Aweme LIZIZ() {
                            return cmtEditPresenter.LJJIJLIJ();
                        }

                        @Override // X.AbstractC1055390dSg
                        public final Integer LIZJ() {
                            return 14;
                        }

                        @Override // X.AbstractC1055390dSg
                        public final InterfaceC1052840dOZ LIZ() {
                            return ((C1072200dtn) cmtEditPresenter.i.getValue()).h;
                        }

                        @Override // X.AbstractC1055390dSg
                        public final String LJ() {
                            return cmtEditPresenter.LJJIJL().getEventType();
                        }
                    }, CommentPublishScene.IMAGE_DETAIL, null);
                    iCommentInputManagerLLJLLIL.LJIILJJIL();
                }
                iCommentInputManagerLLJLLIL.LJIILL(new ICmtInputManagerParam() { // from class: com.bytedance.ies.ugc.aweme.photos.detail.flow.page.bar.CmtEditPresenter$initCmtInputManager$3$1
                    @Override // com.ss.android.ugc.aweme.comment.services.ICmtInputManagerParam
                    public final void updateParam(CommentInputParam commentInputParam) {
                        if (commentInputParam == null) {
                            return;
                        }
                        commentInputParam.LJI.LIZ = false;
                        if (booleanRef.element) {
                            C1054510dRG c1054510dRG = commentInputParam.LJFF;
                            final CmtEditPresenter cmtEditPresenter2 = cmtEditPresenter;
                            c1054510dRG.LIZ(new InterfaceC1051350dMA() { // from class: com.bytedance.ies.ugc.aweme.photos.detail.flow.page.bar.CmtEditPresenter$initCmtInputManager$3$1$updateParam$1
                                @Override // X.InterfaceC1051350dMA
                                public final InterfaceC1051350dMA SE() {
                                    return null;
                                }

                                @Override // X.InterfaceC1051350dMA
                                public final ITrackContext mh() {
                                    return null;
                                }

                                @Override // X.InterfaceC1051350dMA
                                public final InterfaceC1051350dMA referrerTrackNode() {
                                    return null;
                                }

                                @Override // X.InterfaceC1051350dMA
                                public final void nh(C03B7 params, String eventName) {
                                    Intrinsics.checkNotNullParameter(params, "params");
                                    Intrinsics.checkNotNullParameter(eventName, "eventName");
                                    C1060860dbV c1060860dbVLIZ = C1060870dbW.LIZ(new ALambdaS549S0200000_24(params, cmtEditPresenter2, 9));
                                    c1060860dbVLIZ.LIZIZ = eventName;
                                    c1060860dbVLIZ.LIZ(SupportedCmtTrackChainEvents.POST_COMMENT);
                                }
                            });
                        }
                    }
                });
                MentionEditText mentionEditText2 = cmtEditPresenter.k;
                if (mentionEditText2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("editText");
                    mentionEditText2 = null;
                }
                iCommentInputManagerLLJLLIL.LJIIJ(mentionEditText2, "commentInputManager_edit");
                if (booleanRef.element) {
                    iCommentInputManagerLLJLLIL.LIZJ(new OnKeyBoardService() { // from class: X.0dnB
                        @Override // com.ss.android.ugc.aweme.comment.services.OnKeyBoardService
                        public final void LJ(boolean z, CommentMobParameters commentMobParameters) {
                            CmtEditPresenter cmtEditPresenter2 = cmtEditPresenter;
                            cmtEditPresenter2.getClass();
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder.appendParam("enter_from", cmtEditPresenter2.LJJIJL().getEventType());
                            eventMapBuilderNewBuilder.appendParam("enter_method", "click_bottombar_text");
                            C1044620dBJ.LIZ("graphic_detail_enter_method", cmtEditPresenter2.LJJJJ().y, eventMapBuilderNewBuilder);
                            C1068800doJ.LJFF(eventMapBuilderNewBuilder, cmtEditPresenter2.LJJIL(), CollectionsKt__CollectionsKt.emptyList());
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_text", eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.photos.detail.flow.page.bar.CmtEditPresenter", "com.bytedance.ies.ugc.aweme.photos.detail.flow.page.bar.CmtEditPresenter", "mobEnterText", "()V", "0");
                        }
                    });
                    iCommentInputManagerLLJLLIL.LIZJ(new AbstractC1054300dQv() { // from class: X.0dn3
                        @Override // X.AbstractC1054300dQv
                        public final void LJFF(CommentResponse commentResponse) {
                            DuxToast.showText(cmtEditPresenter.getContext(), R.string.__res_0x7f111a1a);
                        }

                        @Override // X.AbstractC1054300dQv
                        public final void LIZIZ(PublishMobParam param) {
                            Intrinsics.checkNotNullParameter(param, "param");
                            param.LJIIJJI = cmtEditPresenter.LJJIJL().getEventType();
                        }

                        @Override // X.AbstractC1054300dQv
                        public final void LIZLLL(Exception exc, int i, Comment comment) {
                            DuxToast.showText(cmtEditPresenter.getContext(), R.string.__res_0x7f111649);
                        }
                    });
                    iCommentInputManagerLLJLLIL.build();
                } else {
                    iCommentInputManagerLLJLLIL.LJIIJJI("commentInputManager_edit");
                }
                MentionEditText mentionEditText3 = cmtEditPresenter.k;
                if (mentionEditText3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("editText");
                    mentionEditText3 = null;
                }
                mentionEditText3.setKeyListener(null);
                mentionEditText3.setEllipsize(TextUtils.TruncateAt.END);
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(mentionEditText3, new ATListenerS630S0100000_24(cmtEditPresenter, 3));
                return Unit.INSTANCE;
            }
        }));
        LJJJJ().u.LJFF(getOwner(), new C506670JnC(new ALambdaS908S0100000_24(this, 45)));
        LJJJJ().v.LJFF(getOwner(), new C506670JnC(new ALambdaS908S0100000_24(this, 46)));
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIIZ() {
        View viewLJJIII = LJJIII(R.id.fpt);
        if (viewLJJIII != null) {
            ViewGroup.LayoutParams layoutParams = viewLJJIII.getLayoutParams();
            if (layoutParams != null) {
                ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
                ((ViewGroup.MarginLayoutParams) layoutParams2).width = 0;
                layoutParams2.endToStart = R.id.tbk;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLJJIII, layoutParams2);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
        }
        View viewLJJIII2 = LJJIII(R.id.tbk);
        if (viewLJJIII2 != null) {
            ViewGroup.LayoutParams layoutParams3 = viewLJJIII2.getLayoutParams();
            if (layoutParams3 != null) {
                ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams3;
                ((ViewGroup.MarginLayoutParams) layoutParams4).width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 212, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                layoutParams4.startToEnd = -1;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLJJIII2, layoutParams4);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
    }
}
