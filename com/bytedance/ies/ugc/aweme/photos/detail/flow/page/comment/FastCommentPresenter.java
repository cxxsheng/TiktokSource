package com.bytedance.ies.ugc.aweme.photos.detail.flow.page.comment;

import X.AbstractC1054300dQv;
import X.AbstractC1055390dSg;
import X.AbstractC1071370dsS;
import X.AbstractC2309008uT;
import X.C03B7;
import X.C08RF;
import X.C0G0D;
import X.C1048150dH0;
import X.C1054510dRG;
import X.C1055880dTT;
import X.C1060860dbV;
import X.C1060870dbW;
import X.C1068310dnW;
import X.C1071640dst;
import X.C1071660dsv;
import X.C1072200dtn;
import X.C1076210e0G;
import X.C10K4;
import X.C2227308hI;
import X.C2308808uR;
import X.C2308908uS;
import X.C506700JnF;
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
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.qcomponent.lifecycle.OwnerViewModelLazy;
import com.bytedance.ies.ugc.aweme.ab.PhotoDetailPageRelatedRecommendExperiment;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.comment.FastCommentPresenter;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.vm.LargeScreenPageVM;
import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarImageView;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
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
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.metrics.EnterPersonalDetailEvent;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.social.at.MentionEditText;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import java.lang.ref.SoftReference;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.ALambdaS549S0200000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes18.dex */
public final class FastCommentPresenter extends AbstractC1071370dsS {
    public static final int s = DuxUnitExtensionKt.dp2px(36);
    public MentionEditText l;

    /* renamed from: m, reason: collision with root package name */
    public ICommentInputManager f7770m;
    public SmartAvatarImageView n;
    public Boolean o;
    public Boolean r;
    public final OwnerViewModelLazy h = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1072200dtn.class), new ALambdaS855S0100000_24((InterfaceC1068150dnG) this, 118), null);
    public final OwnerViewModelLazy i = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1071640dst.class), new ALambdaS855S0100000_24((InterfaceC1068150dnG) this, 119), null);
    public final OwnerViewModelLazy j = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1071660dsv.class), new ALambdaS855S0100000_24(this, 117), null);
    public final OwnerViewModelLazy k = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(LargeScreenPageVM.class), new ALambdaS855S0100000_24(this, 114), null);
    public final Lazy p = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 115));
    public final Lazy q = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 116));

    public final C1071660dsv LJJJIL() {
        return (C1071660dsv) this.j.getValue();
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIJ() {
        this.o = null;
        AccountProxyService.get().removeLoginOrLogoutListener((C1068310dnW) this.p.getValue());
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIIJZLJL() {
        C964050b5M c964050b5M = PhotoDetailPageRelatedRecommendExperiment.LIZ;
        if (PhotoDetailPageRelatedRecommendExperiment.LIZ(LJJJIL().a)) {
            LJJJIL().A.LIZLLL(getOwner(), new C506700JnF(new ALambdaS908S0100000_24(this, 62)));
        } else {
            ((C1071640dst) this.i.getValue()).a.LIZLLL(getOwner(), new C506700JnF(new ALambdaS908S0100000_24(this, 63)));
        }
    }

    public final void LJJJ() {
        View viewLIZ;
        ViewExtensionsKt.LJIIIIZZ(LJJII(R.id.iac));
        SmartAvatarImageView smartAvatarImageView = (SmartAvatarImageView) LJJII(R.id.mgm);
        this.n = smartAvatarImageView;
        Long lValueOf = null;
        if (smartAvatarImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivAvatar");
            smartAvatarImageView = null;
        }
        smartAvatarImageView.getHierarchy().setPlaceholderImage(R.drawable.__res_0x7f084bb2);
        LJJIZ(AccountProxyService.userService().getCurUser());
        SmartAvatarImageView smartAvatarImageView2 = this.n;
        if (smartAvatarImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivAvatar");
            smartAvatarImageView2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartAvatarImageView2, new ACListenerS37S0200000_24(this, smartAvatarImageView2, 5));
        CommentService.LIZ.getClass();
        C1055880dTT c1055880dTTLLLIIIIL = CommentServiceImpl.LLLL().LLLIIIIL(getContext());
        if (c1055880dTTLLLIIIIL != null && (viewLIZ = c1055880dTTLLLIIIIL.LIZ(LJJIJLIJ(), true, false)) != null) {
            c1055880dTTLLLIIIIL.LIZIZ(new C08RF() { // from class: X.0dnD
                @Override // X.C08RF
                public final void LIZ(int i, String emojiText, List emojiList, boolean z) {
                    String string;
                    ICommentInputManager iCommentInputManager;
                    Editable text;
                    Intrinsics.checkNotNullParameter(emojiList, "emojiList");
                    Intrinsics.checkNotNullParameter(emojiText, "emojiText");
                    FastCommentPresenter fastCommentPresenter = this.LIZ;
                    fastCommentPresenter.getClass();
                    Editable.Factory factory = Editable.Factory.getInstance();
                    StringBuilder sb = StringBuilderCache.get();
                    MentionEditText mentionEditText = fastCommentPresenter.l;
                    if (mentionEditText != null && (text = mentionEditText.getText()) != null) {
                        string = text.toString();
                    } else {
                        string = null;
                    }
                    sb.append(string);
                    sb.append(emojiText);
                    Editable editableNewEditable = factory.newEditable(StringBuilderCache.release(sb));
                    if (editableNewEditable != null && (iCommentInputManager = fastCommentPresenter.f7770m) != null) {
                        iCommentInputManager.LJIILIIL(editableNewEditable);
                    }
                    CommentService.LIZ.getClass();
                    CommentServiceImpl.LLLL().LLFII(fastCommentPresenter.l, CommentColorMode.MODE_DARK);
                    fastCommentPresenter.LJJJIL().y = "click_zero_comment_text_bar";
                    fastCommentPresenter.LJJJIL().v.setValue(Unit.INSTANCE);
                }
            });
            ViewGroup viewGroup = (ViewGroup) LJJII(R.id.hlf);
            viewGroup.addView(viewLIZ);
            ((LargeScreenPageVM) this.k.getValue()).e.LIZLLL(getOwner(), new C506700JnF(new ALambdaS497S0200000_24(viewGroup, this, 2)));
        }
        LJJJIL().z.LIZLLL(getOwner(), new C506700JnF(new Function1<SoftReference<InterfaceC1056080dTn>, Unit>() { // from class: com.bytedance.ies.ugc.aweme.photos.detail.flow.page.comment.FastCommentPresenter$doBind$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SoftReference<InterfaceC1056080dTn> softReference) {
                ICommentInputManager iCommentInputManagerLLJLLIL;
                SoftReference<InterfaceC1056080dTn> it = softReference;
                Intrinsics.checkNotNullParameter(it, "it");
                final FastCommentPresenter fastCommentPresenter = this.this$0;
                InterfaceC1056080dTn interfaceC1056080dTn = it.get();
                fastCommentPresenter.getClass();
                if (interfaceC1056080dTn != null) {
                    iCommentInputManagerLLJLLIL = interfaceC1056080dTn.V9();
                } else {
                    iCommentInputManagerLLJLLIL = null;
                }
                final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                if (iCommentInputManagerLLJLLIL == null) {
                    booleanRef.element = true;
                    LifecycleOwner lifecycleOwnerLIZIZ = C1076210e0G.LIZIZ(fastCommentPresenter.getOwner());
                    Intrinsics.checkNotNull(lifecycleOwnerLIZIZ, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
                    Fragment fragment = (Fragment) lifecycleOwnerLIZIZ;
                    CommentService.LIZ.getClass();
                    CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
                    fragment.hashCode();
                    iCommentInputManagerLLJLLIL = commentServiceLLLL.LLJLLIL(fragment, new AbstractC1055390dSg() { // from class: X.0dn6
                        @Override // X.AbstractC1055390dSg
                        public final Aweme LIZIZ() {
                            return fastCommentPresenter.LJJIJLIJ();
                        }

                        @Override // X.AbstractC1055390dSg
                        public final Integer LIZJ() {
                            return 14;
                        }

                        @Override // X.AbstractC1055390dSg
                        public final InterfaceC1052840dOZ LIZ() {
                            return ((C1072200dtn) fastCommentPresenter.h.getValue()).h;
                        }

                        @Override // X.AbstractC1055390dSg
                        public final String LJ() {
                            return fastCommentPresenter.LJJIJL().getEventType();
                        }
                    }, CommentPublishScene.IMAGE_DETAIL, null);
                    iCommentInputManagerLLJLLIL.LJIILJJIL();
                }
                fastCommentPresenter.f7770m = iCommentInputManagerLLJLLIL;
                iCommentInputManagerLLJLLIL.LJIILL(new ICmtInputManagerParam() { // from class: com.bytedance.ies.ugc.aweme.photos.detail.flow.page.comment.FastCommentPresenter$initCmtInputManager$3$1
                    @Override // com.ss.android.ugc.aweme.comment.services.ICmtInputManagerParam
                    public final void updateParam(CommentInputParam commentInputParam) {
                        if (commentInputParam == null) {
                            return;
                        }
                        commentInputParam.LJI.LIZ = false;
                        if (booleanRef.element) {
                            C1054510dRG c1054510dRG = commentInputParam.LJFF;
                            final FastCommentPresenter fastCommentPresenter2 = fastCommentPresenter;
                            c1054510dRG.LIZ(new InterfaceC1051350dMA() { // from class: com.bytedance.ies.ugc.aweme.photos.detail.flow.page.comment.FastCommentPresenter$initCmtInputManager$3$1$updateParam$1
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
                                    C1060860dbV c1060860dbVLIZ = C1060870dbW.LIZ(new ALambdaS549S0200000_24(params, fastCommentPresenter2, 12));
                                    c1060860dbVLIZ.LIZIZ = eventName;
                                    c1060860dbVLIZ.LIZ(SupportedCmtTrackChainEvents.POST_COMMENT);
                                }
                            });
                        }
                    }
                });
                if (booleanRef.element) {
                    iCommentInputManagerLLJLLIL.LIZJ(new OnKeyBoardService() { // from class: X.0dnA
                        @Override // com.ss.android.ugc.aweme.comment.services.OnKeyBoardService
                        public final void LJ(boolean z, CommentMobParameters commentMobParameters) {
                            FastCommentPresenter fastCommentPresenter2 = fastCommentPresenter;
                            fastCommentPresenter2.getClass();
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder.appendParam("enter_from", fastCommentPresenter2.LJJIJL().getEventType());
                            eventMapBuilderNewBuilder.appendParam("enter_method", "click_bottombar_text");
                            C1044620dBJ.LIZ("graphic_detail_enter_method", fastCommentPresenter2.LJJJIL().y, eventMapBuilderNewBuilder);
                            C1068800doJ.LJFF(eventMapBuilderNewBuilder, fastCommentPresenter2.LJJIL(), CollectionsKt__CollectionsKt.emptyList());
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_text", eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.photos.detail.flow.page.comment.FastCommentPresenter", "com.bytedance.ies.ugc.aweme.photos.detail.flow.page.comment.FastCommentPresenter", "mobEnterText", "()V", "0");
                        }
                    });
                    iCommentInputManagerLLJLLIL.LIZJ(new AbstractC1054300dQv() { // from class: X.0dn4
                        @Override // X.AbstractC1054300dQv
                        public final void LJFF(CommentResponse commentResponse) {
                            DuxToast.showText(fastCommentPresenter.getContext(), R.string.__res_0x7f111a1a);
                        }

                        @Override // X.AbstractC1054300dQv
                        public final void LIZIZ(PublishMobParam param) {
                            Intrinsics.checkNotNullParameter(param, "param");
                            param.LJIIJJI = fastCommentPresenter.LJJIJL().getEventType();
                        }

                        @Override // X.AbstractC1054300dQv
                        public final void LIZLLL(Exception exc, int i, Comment comment) {
                            DuxToast.showText(fastCommentPresenter.getContext(), R.string.__res_0x7f111649);
                        }
                    });
                    iCommentInputManagerLLJLLIL.build();
                }
                Boolean bool = fastCommentPresenter.r;
                if (bool != null) {
                    fastCommentPresenter.LJJJJI(bool.booleanValue());
                    fastCommentPresenter.r = null;
                }
                return Unit.INSTANCE;
            }
        }));
        CommentServiceImpl.LLLL().LLJ();
        C1048150dH0.LIZ.LIZJ(getOwner(), new AObjectS162S0100000_24(this, 4));
        AccountProxyService.get().addLoginOrLogoutListener((C1068310dnW) this.p.getValue());
        AwemeStatistics statistics = LJJIJLIJ().getStatistics();
        if (statistics != null) {
            lValueOf = Long.valueOf(statistics.getCommentCount());
        }
        LJJJJ(C0G0D.LJII(lValueOf));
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
        int i = s;
        lightenImageRequestBuilderLoad.resize(i, i);
        lightenImageRequestBuilderLoad.LJJIZ = true;
        SmartAvatarImageView smartAvatarImageView = this.n;
        if (smartAvatarImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivAvatar");
            smartAvatarImageView = null;
        }
        lightenImageRequestBuilderLoad.into(smartAvatarImageView);
        lightenImageRequestBuilderLoad.display();
    }

    public final void LJJJJ(long j) {
        boolean z;
        if (j <= 0) {
            z = true;
        } else {
            z = false;
        }
        if (Intrinsics.areEqual(Boolean.valueOf(z), this.o)) {
            return;
        }
        ViewExtentionKt.LIZIZ(LJJII(R.id.hwl), z);
        ViewExtentionKt.LIZIZ(LJJII(R.id.hlf), z);
        ViewExtentionKt.LIZIZ(LJJII(R.id.ct1), !z);
        LJJJJI(z);
        this.o = Boolean.valueOf(z);
    }

    public final void LJJJJI(boolean z) {
        ICommentInputManager iCommentInputManager = this.f7770m;
        if (iCommentInputManager == null) {
            this.r = Boolean.valueOf(z);
            return;
        }
        this.r = null;
        if (z) {
            MentionEditText mentionEditText = (MentionEditText) LJJII(R.id.hwl);
            mentionEditText.setMentionTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(mentionEditText.getContext(), R.color.__res_0x7f0603d9));
            this.l = mentionEditText;
            iCommentInputManager.LJIIJ(mentionEditText, "commentInputManager_edit");
            iCommentInputManager.LJIIJ(null, "commentInputManager_image");
            iCommentInputManager.LJIIJ(null, "commentInputManager_at");
            iCommentInputManager.LJIIJ(null, "commentInputManager_emoji");
            iCommentInputManager.LJIIJJI("commentInputManager_edit");
        } else {
            MentionEditText mentionEditText2 = (MentionEditText) LJJII(R.id.hwk);
            mentionEditText2.setMentionTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(mentionEditText2.getContext(), R.color.__res_0x7f0603d9));
            this.l = mentionEditText2;
            View viewLJJII = LJJII(R.id.iv_image);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewLJJII, (View.OnTouchListener) this.q.getValue());
            View viewLJJII2 = LJJII(R.id.a56);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewLJJII2, (View.OnTouchListener) this.q.getValue());
            View viewLJJII3 = LJJII(R.id.mxm);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewLJJII3, (View.OnTouchListener) this.q.getValue());
            iCommentInputManager.LJIIJ(this.l, "commentInputManager_edit");
            iCommentInputManager.LJIIJ(viewLJJII, "commentInputManager_image");
            iCommentInputManager.LJIIJ(viewLJJII2, "commentInputManager_at");
            iCommentInputManager.LJIIJ(viewLJJII3, "commentInputManager_emoji");
            iCommentInputManager.LJIIJJI("commentInputManager_edit");
            iCommentInputManager.LJIIJJI("commentInputManager_image");
            iCommentInputManager.LJIIJJI("commentInputManager_at");
            iCommentInputManager.LJIIJJI("commentInputManager_emoji");
        }
        MentionEditText mentionEditText3 = this.l;
        if (mentionEditText3 != null) {
            mentionEditText3.setKeyListener(null);
            mentionEditText3.setEllipsize(TextUtils.TruncateAt.END);
            mentionEditText3.addTextChangedListener(new TextWatcher() { // from class: X.0dnE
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
                    C1071660dsv c1071660dsvLJJJIL = this.a.LJJJIL();
                    c1071660dsvLJJJIL.getClass();
                    c1071660dsvLJJJIL.u.setValue(editable);
                }
            });
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(mentionEditText3, (View.OnTouchListener) this.q.getValue());
            Editable value = LJJJIL().u.getValue();
            if (value != null) {
                mentionEditText3.setText(value);
            }
        }
    }
}
