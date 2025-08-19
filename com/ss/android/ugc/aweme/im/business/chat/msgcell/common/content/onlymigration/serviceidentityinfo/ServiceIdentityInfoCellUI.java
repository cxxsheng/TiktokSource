package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.serviceidentityinfo;

import X.AnonymousClass1636;
import X.AnonymousClass1639;
import X.C05I4;
import X.C0FF8;
import X.C0MON;
import X.C0MOR;
import X.C0MP8;
import X.C0MXR;
import X.C112N;
import X.C1866710yZG;
import X.InterpolatorC827910WTa;
import Y.ACListenerS26S0200000_13;
import Y.ACListenerS50S0100000_13;
import Y.AObjectS151S0100000_13;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.business.chat.feature.follow.FollowTopBarApi;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.serviceidentityinfo.ServiceIdentityInfoCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.creator.OfficialIdentityInfoContent;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.creator.ServiceInfoViewStub;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomStateServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.config.PrivateConfigManager;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.servicechat.ServiceChatManager;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.views.MaxLinesEllipsizeEndTextView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS1000S0100000_13;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes6.dex */
public class ServiceIdentityInfoCellUI extends AbsCellUI<ServiceIdentityInfoState> implements Observer<ChatRoomState> {
    public AvatarImageView avatarIv;
    public OfficialIdentityInfoContent content;
    public Message currentMessage;
    public AnonymousClass1636 firstTags;
    public DuxImageView followIv;
    public IMUser imUser;
    public ServiceInfoViewStub infos;
    public boolean isFollowAnimation;
    public Boolean isFollowSuccess;
    public boolean isSelfMessage;
    public C0MON itemData;
    public DmtTextView nameTv;
    public DuxImageView roleIv;
    public Long roleType;
    public AnonymousClass1636 secondTags;
    public final Lazy followApi$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 360));
    public final Observer<Boolean> observer = new AObjectS151S0100000_13(this, 63);

    private final void onChatRoomStateChange(ChatRoomState chatRoomState) {
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.hng;
    }

    public final OfficialIdentityInfoContent getContent() {
        return this.content;
    }

    public final IMUser getImUser() {
        return this.imUser;
    }

    public final Long getRoleType() {
        return this.roleType;
    }

    private final FollowTopBarApi getFollowApi() {
        return (FollowTopBarApi) this.followApi$delegate.getValue();
    }

    private final IMUser getMMine() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.y;
        }
        return null;
    }

    public final Message getCurrentMessage() {
        Message message = this.currentMessage;
        if (message != null) {
            return message;
        }
        Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
        return null;
    }

    public final DuxImageView getFollowIv() {
        DuxImageView duxImageView = this.followIv;
        if (duxImageView != null) {
            return duxImageView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("followIv");
        return null;
    }

    public void showRoleVerify() {
        ServiceChatManager.LIZIZ(this.imUser, new ALambdaS1000S0100000_13(this, 3));
    }

    public final SessionInfo getMSessionInfo() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.LJJJJIZL(ServiceIdentityInfoCellLogic.class);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        MutableLiveData<Boolean> mutableLiveDataCanShowFollowBtn;
        super.onDetachedFromWindow();
        FollowTopBarApi followApi = getFollowApi();
        if (followApi != null && (mutableLiveDataCanShowFollowBtn = followApi.canShowFollowBtn()) != null) {
            mutableLiveDataCanShowFollowBtn.removeObserver(this.observer);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void unBind() {
        super.unBind();
        ChatRoomStateServiceLogic chatRoomStateServiceLogic = (ChatRoomStateServiceLogic) RipsDslKt.getRipsService(getMHolderContext().getContext(), ChatRoomStateServiceLogic.class, RipsScene.ChatRoom);
        if (chatRoomStateServiceLogic != null) {
            chatRoomStateServiceLogic.LJIJJLI(this);
        }
    }

    public final void checkShowFollow() {
        if (!this.isFollowAnimation && Intrinsics.areEqual(this.isFollowSuccess, Boolean.FALSE)) {
            getFollowIv().setVisibility(0);
            getFollowIv().setBackground(ContextCompat.getDrawable(getItemView().getContext(), R.drawable.im_icon_service_follow));
            getFollowIv().setAlpha(1.0f);
        }
    }

    public final void followOther() {
        this.isFollowSuccess = null;
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        C0MP8 followRelation = platformAbility.getFollowRelation();
        String strValueOf = String.valueOf(getCurrentMessage().getSender());
        String secSender = getCurrentMessage().getSecSender();
        platformAbility.getRelation().LJJIJIIJI();
        platformAbility.getRelation().LJJ();
        followRelation.LIZLLL(strValueOf, secSender, 149, 27, new C112N() { // from class: X.0MOS
            @Override // X.C112N
            public final void onFollowSuccess(FollowStatus followStatus) {
                if (followStatus != null && (followStatus.getFollowStatus() == -1 || followStatus.getFollowStatus() == 0)) {
                    this.LIZ.isFollowSuccess = Boolean.FALSE;
                } else {
                    this.LIZ.isFollowSuccess = Boolean.TRUE;
                }
                this.LIZ.checkShowFollow();
            }

            @Override // X.C112N
            public final void onFollowFailed(Exception exc) throws JSONException {
                ServiceIdentityInfoCellUI serviceIdentityInfoCellUI = this.LIZ;
                serviceIdentityInfoCellUI.isFollowSuccess = Boolean.FALSE;
                serviceIdentityInfoCellUI.checkShowFollow();
                String string = this.LIZ.getItemView().getContext().getString(R.string.__res_0x7f113eeb);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                PlatformAbility platformAbility2 = PlatformAbility.LIZIZ;
                if (!platformAbility2.getNetwork().LJIIJJI(this.LIZ.getItemView().getContext())) {
                    string = this.LIZ.getItemView().getContext().getString(R.string.__res_0x7f11ba1f);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                }
                if (platformAbility2.getLegacy().LJJJJI(exc) instanceof ApiServerException) {
                    platformAbility2.getLegacy().LJJIIJZLJL(this.LIZ.getItemView().getContext(), exc, R.string.__res_0x7f114be8);
                } else {
                    C1745020vOz.LJIIIIZZ(this.LIZ.getItemView().getContext(), string, 0, 12);
                }
                if (exc != null) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("service", "follow_failed");
                        jSONObject.put("error", exc.toString());
                        MonitorUtils.monitorCommonLog("im_event", jSONObject);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.onlymigration.serviceidentityinfo.ServiceIdentityInfoCellUI$followOther$1", "onFollowFailed", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
        });
    }

    public final void followAnimation() {
        this.isFollowAnimation = true;
        ObjectAnimator duration = ObjectAnimator.ofFloat(getFollowIv(), "alpha", 1.0f, 0.0f).setDuration(200L);
        Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
        duration.setInterpolator(new InterpolatorC827910WTa(0.65f, 0.0f, 0.35f, 1.0f));
        TimonTransmit.android_animation_Animator_addListener(duration, new Animator.AnimatorListener() { // from class: X.0MOI
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                this.a.getFollowIv().setBackground(ContextCompat.getDrawable(this.a.getItemView().getContext(), R.drawable.im_icon_service_following));
                AnimatorSet animatorSet = new AnimatorSet();
                ObjectAnimator duration2 = ObjectAnimator.ofFloat(this.a.getFollowIv(), "alpha", 0.0f, 1.0f).setDuration(100L);
                Intrinsics.checkNotNullExpressionValue(duration2, "setDuration(...)");
                ObjectAnimator duration3 = ObjectAnimator.ofFloat(this.a.getFollowIv(), "scaleX", 1.2f, 1.0f).setDuration(320L);
                Intrinsics.checkNotNullExpressionValue(duration3, "setDuration(...)");
                ObjectAnimator duration4 = ObjectAnimator.ofFloat(this.a.getFollowIv(), "scaleY", 1.2f, 1.0f).setDuration(320L);
                Intrinsics.checkNotNullExpressionValue(duration4, "setDuration(...)");
                animatorSet.playTogether(duration2, duration3, duration4);
                AnimatorSet animatorSet2 = new AnimatorSet();
                ObjectAnimator duration5 = ObjectAnimator.ofFloat(this.a.getFollowIv(), "scaleX", 1.0f, 1.2f).setDuration(200L);
                Intrinsics.checkNotNullExpressionValue(duration5, "setDuration(...)");
                ObjectAnimator duration6 = ObjectAnimator.ofFloat(this.a.getFollowIv(), "scaleY", 1.0f, 1.2f).setDuration(200L);
                Intrinsics.checkNotNullExpressionValue(duration6, "setDuration(...)");
                animatorSet2.playTogether(duration5, duration6);
                AnimatorSet animatorSet3 = new AnimatorSet();
                final ServiceIdentityInfoCellUI serviceIdentityInfoCellUI = this.a;
                TimonTransmit.android_animation_Animator_addListener(animatorSet3, new Animator.AnimatorListener() { // from class: X.0MOJ
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator2) {
                        Intrinsics.checkNotNullParameter(animator2, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animator2) {
                        Intrinsics.checkNotNullParameter(animator2, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator2) {
                        Intrinsics.checkNotNullParameter(animator2, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator2) {
                        Intrinsics.checkNotNullParameter(animator2, "animator");
                        DuxImageView followIv = serviceIdentityInfoCellUI.getFollowIv();
                        final ServiceIdentityInfoCellUI serviceIdentityInfoCellUI2 = serviceIdentityInfoCellUI;
                        TimonTransmit.android_view_View_postDelayed(followIv, new Runnable() { // from class: X.0MOK
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                ObjectAnimator duration7 = ObjectAnimator.ofFloat(serviceIdentityInfoCellUI2.getFollowIv(), "alpha", 1.0f, 0.0f).setDuration(200L);
                                Intrinsics.checkNotNullExpressionValue(duration7, "setDuration(...)");
                                final ServiceIdentityInfoCellUI serviceIdentityInfoCellUI3 = serviceIdentityInfoCellUI2;
                                TimonTransmit.android_animation_Animator_addListener(duration7, new Animator.AnimatorListener() { // from class: X.0MOQ
                                    public DelegateAnimatorListener _d_p;

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationRepeat(Animator animator3) {
                                        Intrinsics.checkNotNullParameter(animator3, "animator");
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationStart(Animator animator3) {
                                        Intrinsics.checkNotNullParameter(animator3, "animator");
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationCancel(Animator animator3) {
                                        Intrinsics.checkNotNullParameter(animator3, "animator");
                                        ServiceIdentityInfoCellUI serviceIdentityInfoCellUI4 = serviceIdentityInfoCellUI3;
                                        serviceIdentityInfoCellUI4.isFollowAnimation = false;
                                        serviceIdentityInfoCellUI4.checkShowFollow();
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationEnd(Animator animator3) {
                                        Intrinsics.checkNotNullParameter(animator3, "animator");
                                        ServiceIdentityInfoCellUI serviceIdentityInfoCellUI4 = serviceIdentityInfoCellUI3;
                                        serviceIdentityInfoCellUI4.isFollowAnimation = false;
                                        serviceIdentityInfoCellUI4.checkShowFollow();
                                    }
                                });
                                duration7.start();
                            }
                        }, 1000L);
                    }
                });
                animatorSet3.playSequentially(animatorSet, animatorSet2);
                animatorSet3.start();
            }
        });
        duration.start();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        String str;
        List<Long> roleIds;
        MaxLinesEllipsizeEndTextView maxLinesEllipsizeEndTextView;
        MutableLiveData<Boolean> mutableLiveDataCanShowFollowBtn;
        super.onAttachedToWindow();
        FollowTopBarApi followApi = getFollowApi();
        if (followApi != null && (mutableLiveDataCanShowFollowBtn = followApi.canShowFollowBtn()) != null) {
            mutableLiveDataCanShowFollowBtn.observeForever(this.observer);
        }
        ServiceInfoViewStub serviceInfoViewStub = this.infos;
        if (serviceInfoViewStub != null && serviceInfoViewStub.getVisibility() == 0 && (maxLinesEllipsizeEndTextView = serviceInfoViewStub.a) != null && maxLinesEllipsizeEndTextView.getMisLongDesc()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        C1866710yZG.LJFF("im_c2b_brandinfo_show", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("is_button", str)));
        IMUser iMUser = this.imUser;
        if (iMUser != null) {
            roleIds = iMUser.getRoleIds();
        } else {
            roleIds = null;
        }
        C1866710yZG.LJFF("C_normal_card_show", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("to_role_ids", String.valueOf(roleIds))));
    }

    public final void setContent(OfficialIdentityInfoContent officialIdentityInfoContent) {
        this.content = officialIdentityInfoContent;
    }

    public final void setImUser(IMUser iMUser) {
        this.imUser = iMUser;
    }

    public final void setRoleType(Long l) {
        this.roleType = l;
    }

    public final void setCurrentMessage(Message message) {
        Intrinsics.checkNotNullParameter(message, "<set-?>");
        this.currentMessage = message;
    }

    public final void setFollowIv(DuxImageView duxImageView) {
        Intrinsics.checkNotNullParameter(duxImageView, "<set-?>");
        this.followIv = duxImageView;
    }

    @Override // androidx.lifecycle.Observer
    public void onChanged(ChatRoomState t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
        onChatRoomStateChange(t2);
    }

    private final void bindClickListener(C0MON c0mon) {
        AvatarImageView avatarImageView = this.avatarIv;
        DuxImageView duxImageView = null;
        if (avatarImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("avatarIv");
            avatarImageView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(avatarImageView, new ACListenerS26S0200000_13(this, c0mon, 33));
        DuxImageView duxImageView2 = this.roleIv;
        if (duxImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("roleIv");
        } else {
            duxImageView = duxImageView2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ACListenerS50S0100000_13(this, 116));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getFollowIv(), new ACListenerS50S0100000_13(this, 117));
    }

    public void showFollowIv(IMUser iMUser) {
        getFollowIv().setBackground(ContextCompat.getDrawable(getItemView().getContext(), R.drawable.im_icon_service_follow));
        if (iMUser != null && iMUser.getFollowStatus() == 0 && !iMUser.isBlock() && PrivateConfigManager.LJIILL(getMSessionInfo())) {
            getFollowIv().setVisibility(0);
            getFollowIv().setAlpha(1.0f);
        } else {
            getFollowIv().setVisibility(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.sg__res_0x7f0a7a16);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.avatarIv = (AvatarImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.jcn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        setFollowIv((DuxImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.shb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        DmtTextView dmtTextView = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.nameTv = dmtTextView;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nameTv");
            dmtTextView = null;
        }
        dmtTextView.setFontType("medium");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.shc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.roleIv = (DuxImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.xuu);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.infos = new ServiceInfoViewStub((ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.ish);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.firstTags = new AnonymousClass1636((ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.xk0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.secondTags = new AnonymousClass1636((ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d19aa, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((ServiceIdentityInfoState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(ServiceIdentityInfoState state, int i, List<? extends Object> payloads) {
        C0MXR<?> c0mxr;
        C0MON c0mon;
        IMUser singleChatFromUser;
        UrlModel avatarThumb;
        List<AnonymousClass1639> listLIZIZ;
        List<AnonymousClass1639> listLIZ;
        String str;
        List<String> listLIZJ;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        C0MXR<?> c0mxr2 = null;
        if (cellInteractLIZ != null) {
            c0mxr = cellInteractLIZ.b;
        } else {
            c0mxr = null;
        }
        if (c0mxr instanceof C0MON) {
            c0mon = (C0MON) c0mxr;
        } else {
            c0mon = null;
        }
        this.itemData = c0mon;
        Message msg$im_chatroom_base_release = state.getMsg$im_chatroom_base_release();
        Intrinsics.checkNotNull(msg$im_chatroom_base_release);
        setCurrentMessage(msg$im_chatroom_base_release);
        this.content = state.getContent$im_chatroom_base_release();
        this.isSelfMessage = getCurrentMessage().isSelf();
        ChatRoomStateServiceLogic chatRoomStateServiceLogic = (ChatRoomStateServiceLogic) RipsDslKt.getRipsService(getMHolderContext().getContext(), ChatRoomStateServiceLogic.class, RipsScene.ChatRoom);
        if (chatRoomStateServiceLogic != null) {
            chatRoomStateServiceLogic.LJIILLIIL(this);
        }
        SessionInfo mSessionInfo = getMSessionInfo();
        if (mSessionInfo != null) {
            singleChatFromUser = mSessionInfo.getSingleChatFromUser();
        } else {
            singleChatFromUser = null;
        }
        this.imUser = singleChatFromUser;
        AvatarImageView avatarImageView = this.avatarIv;
        if (avatarImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("avatarIv");
            avatarImageView = null;
        }
        IMUser iMUser = this.imUser;
        if (iMUser != null) {
            avatarThumb = iMUser.getAvatarThumb();
        } else {
            avatarThumb = null;
        }
        ImFrescoHelper.LJFF(avatarImageView, avatarThumb, ContextCompat.getDrawable(getItemView().getContext(), R.drawable.im_ic_img_signin_defaultavatar), "ImFrescoHelper.bindAvatarWithFailure1");
        C0FF8 c0ff8 = new C0FF8();
        String strValueOf = String.valueOf(getCurrentMessage().getSender());
        if (strValueOf == null) {
            strValueOf = "";
        }
        c0ff8.LIZ.LIZ = strValueOf;
        c0ff8.LIZ.LIZIZ = getCurrentMessage().getSecSender();
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB_NET);
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LJ = "OfficialIdentityInfoViewHolder-bindCommon";
        IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS897S0100000_13(this, 292));
        OfficialIdentityInfoContent officialIdentityInfoContent = this.content;
        if (officialIdentityInfoContent != null) {
            ServiceInfoViewStub serviceInfoViewStub = this.infos;
            if (serviceInfoViewStub != null) {
                long msgId = getCurrentMessage().getMsgId();
                C0MOR expression = officialIdentityInfoContent.getExpression();
                if (expression != null && (listLIZJ = expression.LIZJ()) != null) {
                    str = listLIZJ.get(0);
                } else {
                    str = null;
                }
                serviceInfoViewStub.LIZJ(msgId, str);
            }
            AnonymousClass1636 anonymousClass1636 = this.firstTags;
            if (anonymousClass1636 != null) {
                C0MOR expression2 = officialIdentityInfoContent.getExpression();
                if (expression2 != null) {
                    listLIZ = expression2.LIZ();
                } else {
                    listLIZ = null;
                }
                anonymousClass1636.LIZJ(listLIZ);
            }
            AnonymousClass1636 anonymousClass16362 = this.secondTags;
            if (anonymousClass16362 != null) {
                C0MOR expression3 = officialIdentityInfoContent.getExpression();
                if (expression3 != null) {
                    listLIZIZ = expression3.LIZIZ();
                } else {
                    listLIZIZ = null;
                }
                anonymousClass16362.LIZJ(listLIZIZ);
            }
        }
        CellInteract cellInteractLIZ2 = getMHolderContext().LIZ();
        if (cellInteractLIZ2 != null) {
            c0mxr2 = cellInteractLIZ2.b;
        }
        Intrinsics.checkNotNull(c0mxr2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.creator.ServiceIdentityInfoData");
        bindClickListener((C0MON) c0mxr2);
    }
}
