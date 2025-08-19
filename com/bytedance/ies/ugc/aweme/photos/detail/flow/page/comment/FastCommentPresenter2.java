package com.bytedance.ies.ugc.aweme.photos.detail.flow.page.comment;

import X.AbstractC1054300dQv;
import X.AbstractC1055390dSg;
import X.AbstractC1071370dsS;
import X.AbstractC2309008uT;
import X.C03B7;
import X.C1048150dH0;
import X.C1054510dRG;
import X.C1060860dbV;
import X.C1060870dbW;
import X.C1068320dnX;
import X.C1071640dst;
import X.C1071660dsv;
import X.C1072200dtn;
import X.C1076210e0G;
import X.C10K4;
import X.C2227308hI;
import X.C2308808uR;
import X.C2308908uS;
import X.C506710JnG;
import X.C964050b5M;
import X.InterfaceC1051350dMA;
import X.InterfaceC1056080dTn;
import X.InterfaceC1068150dnG;
import Y.ACListenerS37S0200000_24;
import Y.AObjectS162S0100000_24;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.qcomponent.lifecycle.OwnerViewModelLazy;
import com.bytedance.ies.ugc.aweme.ab.PhotoDetailPageRelatedRecommendExperiment;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.comment.FastCommentPresenter2;
import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarImageView;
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
import com.ss.android.ugc.aweme.metrics.EnterPersonalDetailEvent;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.social.at.MentionEditText;
import com.xiaomi.camera.sdk.BuildConfig;
import java.lang.ref.SoftReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS549S0200000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes18.dex */
public final class FastCommentPresenter2 extends AbstractC1071370dsS {
    public static final int p = DuxUnitExtensionKt.dp2px(36);
    public MentionEditText k;
    public ICommentInputManager l;

    /* renamed from: m, reason: collision with root package name */
    public SmartAvatarImageView f7771m;
    public final OwnerViewModelLazy h = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1072200dtn.class), new ALambdaS855S0100000_24((InterfaceC1068150dnG) this, 123), null);
    public final OwnerViewModelLazy i = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1071640dst.class), new ALambdaS855S0100000_24((InterfaceC1068150dnG) this, 124), null);
    public final OwnerViewModelLazy j = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1071660dsv.class), new ALambdaS855S0100000_24(this, 122), null);
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 120));
    public final Lazy o = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, BuildConfig.VERSION_CODE));

    @Override // X.AbstractC1077990e38
    public final void LJJIJ() {
        AccountProxyService.get().removeLoginOrLogoutListener((C1068320dnX) this.n.getValue());
    }

    public final C1071660dsv LJJJIL() {
        return (C1071660dsv) this.j.getValue();
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIIJZLJL() {
        C964050b5M c964050b5M = PhotoDetailPageRelatedRecommendExperiment.LIZ;
        if (PhotoDetailPageRelatedRecommendExperiment.LIZ(LJJJIL().a)) {
            LJJJIL().A.LIZLLL(getOwner(), new C506710JnG(new ALambdaS908S0100000_24(this, 64)));
        } else {
            ((C1071640dst) this.i.getValue()).a.LIZLLL(getOwner(), new C506710JnG(new ALambdaS908S0100000_24(this, 65)));
        }
    }

    public final void LJJJ() {
        ViewExtensionsKt.LJIIIIZZ(LJJII(R.id.iac));
        View viewLJJII = LJJII(R.id.ct1);
        ViewExtensionsKt.LJIIIIZZ(viewLJJII);
        viewLJJII.setBackgroundResource(R.drawable.__res_0x7f085be9);
        SmartAvatarImageView smartAvatarImageView = (SmartAvatarImageView) LJJII(R.id.mgm);
        this.f7771m = smartAvatarImageView;
        SmartAvatarImageView smartAvatarImageView2 = null;
        if (smartAvatarImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivAvatar");
            smartAvatarImageView = null;
        }
        smartAvatarImageView.getHierarchy().setPlaceholderImage(R.drawable.__res_0x7f084bb2);
        LJJIZ(AccountProxyService.userService().getCurUser());
        SmartAvatarImageView smartAvatarImageView3 = this.f7771m;
        if (smartAvatarImageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivAvatar");
        } else {
            smartAvatarImageView2 = smartAvatarImageView3;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartAvatarImageView2, new ACListenerS37S0200000_24(this, smartAvatarImageView2, 6));
        LJJJIL().z.LIZLLL(getOwner(), new C506710JnG(new Function1<SoftReference<InterfaceC1056080dTn>, Unit>() { // from class: com.bytedance.ies.ugc.aweme.photos.detail.flow.page.comment.FastCommentPresenter2$doBind$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SoftReference<InterfaceC1056080dTn> softReference) {
                ICommentInputManager iCommentInputManagerLLJLLIL;
                SoftReference<InterfaceC1056080dTn> it = softReference;
                Intrinsics.checkNotNullParameter(it, "it");
                final FastCommentPresenter2 fastCommentPresenter2 = this.this$0;
                InterfaceC1056080dTn interfaceC1056080dTn = it.get();
                fastCommentPresenter2.getClass();
                if (interfaceC1056080dTn != null) {
                    iCommentInputManagerLLJLLIL = interfaceC1056080dTn.V9();
                } else {
                    iCommentInputManagerLLJLLIL = null;
                }
                final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                if (iCommentInputManagerLLJLLIL == null) {
                    booleanRef.element = true;
                    LifecycleOwner lifecycleOwnerLIZIZ = C1076210e0G.LIZIZ(fastCommentPresenter2.getOwner());
                    Intrinsics.checkNotNull(lifecycleOwnerLIZIZ, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
                    Fragment fragment = (Fragment) lifecycleOwnerLIZIZ;
                    CommentService.LIZ.getClass();
                    CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
                    fragment.hashCode();
                    iCommentInputManagerLLJLLIL = commentServiceLLLL.LLJLLIL(fragment, new AbstractC1055390dSg() { // from class: X.0dn7
                        @Override // X.AbstractC1055390dSg
                        public final Aweme LIZIZ() {
                            return fastCommentPresenter2.LJJIJLIJ();
                        }

                        @Override // X.AbstractC1055390dSg
                        public final Integer LIZJ() {
                            return 14;
                        }

                        @Override // X.AbstractC1055390dSg
                        public final InterfaceC1052840dOZ LIZ() {
                            return ((C1072200dtn) fastCommentPresenter2.h.getValue()).h;
                        }

                        @Override // X.AbstractC1055390dSg
                        public final String LJ() {
                            return fastCommentPresenter2.LJJIJL().getEventType();
                        }
                    }, CommentPublishScene.IMAGE_DETAIL, null);
                    iCommentInputManagerLLJLLIL.LJIILJJIL();
                }
                fastCommentPresenter2.l = iCommentInputManagerLLJLLIL;
                iCommentInputManagerLLJLLIL.LJIILL(new ICmtInputManagerParam() { // from class: com.bytedance.ies.ugc.aweme.photos.detail.flow.page.comment.FastCommentPresenter2$initCmtInputManager$3$1
                    @Override // com.ss.android.ugc.aweme.comment.services.ICmtInputManagerParam
                    public final void updateParam(CommentInputParam commentInputParam) {
                        if (commentInputParam == null) {
                            return;
                        }
                        commentInputParam.LJI.LIZ = false;
                        if (booleanRef.element) {
                            C1054510dRG c1054510dRG = commentInputParam.LJFF;
                            final FastCommentPresenter2 fastCommentPresenter22 = fastCommentPresenter2;
                            c1054510dRG.LIZ(new InterfaceC1051350dMA() { // from class: com.bytedance.ies.ugc.aweme.photos.detail.flow.page.comment.FastCommentPresenter2$initCmtInputManager$3$1$updateParam$1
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
                                    C1060860dbV c1060860dbVLIZ = C1060870dbW.LIZ(new ALambdaS549S0200000_24(params, fastCommentPresenter22, 13));
                                    c1060860dbVLIZ.LIZIZ = eventName;
                                    c1060860dbVLIZ.LIZ(SupportedCmtTrackChainEvents.POST_COMMENT);
                                }
                            });
                        }
                    }
                });
                if (booleanRef.element) {
                    iCommentInputManagerLLJLLIL.LIZJ(new OnKeyBoardService() { // from class: X.0dn9
                        @Override // com.ss.android.ugc.aweme.comment.services.OnKeyBoardService
                        public final void LJ(boolean z, CommentMobParameters commentMobParameters) {
                            FastCommentPresenter2 fastCommentPresenter22 = fastCommentPresenter2;
                            fastCommentPresenter22.getClass();
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder.appendParam("enter_from", fastCommentPresenter22.LJJIJL().getEventType());
                            eventMapBuilderNewBuilder.appendParam("enter_method", "click_bottombar_text");
                            C1044620dBJ.LIZ("graphic_detail_enter_method", fastCommentPresenter22.LJJJIL().y, eventMapBuilderNewBuilder);
                            C1068800doJ.LJFF(eventMapBuilderNewBuilder, fastCommentPresenter22.LJJIL(), CollectionsKt__CollectionsKt.emptyList());
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_text", eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.photos.detail.flow.page.comment.FastCommentPresenter2", "com.bytedance.ies.ugc.aweme.photos.detail.flow.page.comment.FastCommentPresenter2", "mobEnterText", "()V", "0");
                        }
                    });
                    iCommentInputManagerLLJLLIL.LIZJ(new AbstractC1054300dQv() { // from class: X.0dn5
                        @Override // X.AbstractC1054300dQv
                        public final void LJFF(CommentResponse commentResponse) {
                            DuxToast.showText(fastCommentPresenter2.getContext(), R.string.__res_0x7f111a1a);
                        }

                        @Override // X.AbstractC1054300dQv
                        public final void LIZIZ(PublishMobParam param) {
                            Intrinsics.checkNotNullParameter(param, "param");
                            param.LJIIJJI = fastCommentPresenter2.LJJIJL().getEventType();
                        }

                        @Override // X.AbstractC1054300dQv
                        public final void LIZLLL(Exception exc, int i, Comment comment) {
                            DuxToast.showText(fastCommentPresenter2.getContext(), R.string.__res_0x7f111649);
                        }
                    });
                    iCommentInputManagerLLJLLIL.build();
                }
                MentionEditText mentionEditText = (MentionEditText) fastCommentPresenter2.LJJII(R.id.hwk);
                mentionEditText.setMentionTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(mentionEditText.getContext(), R.color.__res_0x7f0603d9));
                mentionEditText.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(mentionEditText.getContext(), R.color.TextPrimary));
                mentionEditText.setHintTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(mentionEditText.getContext(), R.color.__res_0x7f060198));
                fastCommentPresenter2.k = mentionEditText;
                ImageView imageView = (ImageView) fastCommentPresenter2.LJJII(R.id.iv_image);
                imageView.setImageDrawable(imageView.getContext().getDrawable(R.drawable.__res_0x7f084bb7));
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(imageView, (View.OnTouchListener) fastCommentPresenter2.o.getValue());
                ImageView imageView2 = (ImageView) fastCommentPresenter2.LJJII(R.id.a56);
                imageView2.setImageDrawable(imageView2.getContext().getDrawable(R.drawable.__res_0x7f084bb5));
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(imageView2, (View.OnTouchListener) fastCommentPresenter2.o.getValue());
                ImageView imageView3 = (ImageView) fastCommentPresenter2.LJJII(R.id.mxm);
                imageView3.setImageDrawable(imageView3.getContext().getDrawable(R.drawable.__res_0x7f084bb6));
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(imageView3, (View.OnTouchListener) fastCommentPresenter2.o.getValue());
                iCommentInputManagerLLJLLIL.LJIIJ(fastCommentPresenter2.k, "commentInputManager_edit");
                iCommentInputManagerLLJLLIL.LJIIJ(imageView, "commentInputManager_image");
                iCommentInputManagerLLJLLIL.LJIIJ(imageView2, "commentInputManager_at");
                iCommentInputManagerLLJLLIL.LJIIJ(imageView3, "commentInputManager_emoji");
                iCommentInputManagerLLJLLIL.LJIIJJI("commentInputManager_edit");
                iCommentInputManagerLLJLLIL.LJIIJJI("commentInputManager_image");
                iCommentInputManagerLLJLLIL.LJIIJJI("commentInputManager_at");
                iCommentInputManagerLLJLLIL.LJIIJJI("commentInputManager_emoji");
                MentionEditText mentionEditText2 = fastCommentPresenter2.k;
                if (mentionEditText2 != null) {
                    mentionEditText2.setKeyListener(null);
                    mentionEditText2.setEllipsize(TextUtils.TruncateAt.END);
                    mentionEditText2.addTextChangedListener(new TextWatcher() { // from class: X.0dn8
                        @Override // android.text.TextWatcher
                        public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                        }

                        @Override // android.text.TextWatcher
                        public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                        }

                        @Override // android.text.TextWatcher
                        public final void afterTextChanged(Editable editable) {
                            if (editable == null) {
                                return;
                            }
                            C1071660dsv c1071660dsvLJJJIL = fastCommentPresenter2.LJJJIL();
                            c1071660dsvLJJJIL.getClass();
                            c1071660dsvLJJJIL.u.setValue(editable);
                        }
                    });
                    GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(mentionEditText2, (View.OnTouchListener) fastCommentPresenter2.o.getValue());
                    Editable value = fastCommentPresenter2.LJJJIL().u.getValue();
                    if (value != null) {
                        mentionEditText2.setText(value);
                    }
                }
                return Unit.INSTANCE;
            }
        }));
        CommentService.LIZ.getClass();
        CommentServiceImpl.LLLL().LLJ();
        C1048150dH0.LIZ.LIZJ(getOwner(), new AObjectS162S0100000_24(this, 5));
        AccountProxyService.get().addLoginOrLogoutListener((C1068320dnX) this.n.getValue());
    }

    public final void LJJJI() {
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser == null) {
            return;
        }
        C2308908uS c2308908uSLIZ = C2308808uR.LIZ(getContext(), curUser.getUid());
        String secUid = curUser.getSecUid();
        if (secUid == null) {
            secUid = "";
        }
        c2308908uSLIZ.LIZLLL(secUid);
        c2308908uSLIZ.LIZIZ(LJJIJL().getEventType(), "enter_from");
        c2308908uSLIZ.LIZIZ(LJJIJLIJ().getRequestId(), "enter_from_request_id");
        c2308908uSLIZ.LIZIZ(LJJIJLIJ().getAid(), "id");
        c2308908uSLIZ.LIZIZ(LJJIJLIJ().getAid(), "source_aid");
        c2308908uSLIZ.LIZIZ(Integer.valueOf(LJJIJLIJ().getAwemeType()), "extra_aweme_type");
        AbstractC2309008uT.LIZ(c2308908uSLIZ, null, 3);
        EnterPersonalDetailEvent enterPersonalDetailEvent = new EnterPersonalDetailEvent();
        enterPersonalDetailEvent.LJJJJLL(LJJIJL().getPageType(), LJJIJLIJ());
        enterPersonalDetailEvent.LJJJJIZL("click_head");
        enterPersonalDetailEvent.LJJLI = LJJIJLIJ().getAuthorUid();
        enterPersonalDetailEvent.LJIJJ(LJJIL(), new String[0]);
        enterPersonalDetailEvent.post();
    }

    public final void LJJIZ(User user) {
        if (user == null) {
            return;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(user.getAvatarThumb()));
        lightenImageRequestBuilderLoad.LIZLLL(C10K4.LIZ(100));
        int i = p;
        lightenImageRequestBuilderLoad.resize(i, i);
        lightenImageRequestBuilderLoad.LJJIZ = true;
        SmartAvatarImageView smartAvatarImageView = this.f7771m;
        if (smartAvatarImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivAvatar");
            smartAvatarImageView = null;
        }
        lightenImageRequestBuilderLoad.into(smartAvatarImageView);
        lightenImageRequestBuilderLoad.display();
    }
}
