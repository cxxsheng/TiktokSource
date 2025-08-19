package com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.celllogic;

import X.C05I4;
import X.C0CVV;
import X.C0FQE;
import X.C0MXR;
import X.C11A6;
import X.C1705200uMl;
import X.C1723450uqC;
import X.C1736770vBg;
import X.C1750870vYQ;
import X.C1754620veT;
import X.C1854550yFe;
import X.C1854570yFg;
import X.C1855070yGU;
import X.C1855180yGf;
import X.C1855400yH1;
import X.C1855830yHi;
import X.C1855860yHl;
import X.C1ILH;
import X.C20433414qf;
import X.InterfaceC1844340xzB;
import X.InterfaceC581920MlH;
import Y.AActionS610S0100000_52;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS139S0100000_52;
import Y.AObserverS264S0100000_34;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.bullet.service.router.RouterServiceKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.scene.Scene;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.AvatarCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.IncentiveChatServiceLogic;
import com.ss.android.ugc.aweme.im.incentive_chat.api.model.IncentiveInvalidReason;
import com.ss.android.ugc.aweme.im.incentive_chat.api.settings.AbImIncentiveTextFromServer;
import com.ss.android.ugc.aweme.im.incentive_chat.api.settings.IMIncentiveMangoControlSettings;
import com.ss.android.ugc.aweme.im.incentive_chat.api.settings.IncentiveChatEntranceSetting;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.settings.IMIncentiveApproveInviteOpt;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.IncentiveContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.utils.TimeUtils;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.ShareScene;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS34S0000100_36;
import kotlin.jvm.internal.ALambdaS60S0100100_36;
import kotlin.jvm.internal.ALambdaS884S0100000_53;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes50.dex */
public final class IncentiveChatPrivateInviteCellUI extends BaseIncentiveInviteCellUI<IncentiveChatPrivateInviteState> {
    public static final C1ILH Companion = new Object() { // from class: X.1ILH
    };
    public IncentiveContent content;
    public IncentiveContent currentContent;
    public Message currentMessage;
    public C1855830yHi currentRelationInfo;
    public Disposable disposable;
    public boolean isSelfMessage;
    public C1705200uMl itemData;
    public String cardStatus = "";
    public String expiredReason = "";
    public final Lazy incentiveService$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS884S0100000_53(this, 46));
    public Observer<C1855830yHi> observer = new AObserverS264S0100000_34(this, 11);
    public final Lazy toUserId$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS884S0100000_53(this, 47));
    public String uid = "";

    @Override // com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.celllogic.BaseIncentiveInviteCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    public final String getUid() {
        return this.uid;
    }

    @Override // com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.celllogic.BaseIncentiveInviteCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.celllogic.BaseIncentiveInviteCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EventBusWrapper.unregister(this);
    }

    private final IncentiveChatServiceLogic getIncentiveService() {
        return (IncentiveChatServiceLogic) this.incentiveService$delegate.getValue();
    }

    private final IMUser getMMine() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.y;
        }
        return null;
    }

    private final String getToUserId() {
        return (String) this.toUserId$delegate.getValue();
    }

    private final void bindExit() {
        bindDynamicUI("Invitecard_Exit");
        this.expiredReason = "expire";
        checkAndMobShow("invalid", "Invitecard_Exit");
        this.cardStatus = "invalid";
        setApplyEnable(false);
    }

    private final void bindFallback() {
        bindDynamicUI("Invitecard_Fallback");
        this.expiredReason = "expire";
        checkAndMobShow("invalid", "Invitecard_Fallback");
        this.cardStatus = "invalid";
        setApplyEnable(false);
    }

    private final void bindInviteCancel() {
        bindDynamicUI("Invitecard_Cancel");
        this.expiredReason = "cancel";
        checkAndMobShow("invalid", "Invitecard_Cancel");
        this.cardStatus = "invalid";
        setApplyEnable(false);
    }

    private final void bindNoQuoteMe() {
        bindDynamicUI("Invitecard_SelfNoQuota");
        this.expiredReason = getNoQuoteReason(true);
        checkAndMobShow("invalid", "Invitecard_SelfNoQuota");
        this.cardStatus = "invalid";
        setApplyEnable(false);
    }

    private final void bindNoQuoteOther() {
        bindDynamicUI("Invitecard_PeerNoQuota");
        this.expiredReason = getNoQuoteReason(false);
        checkAndMobShow("invalid", "Invitecard_PeerNoQuota");
        this.cardStatus = "invalid";
        setApplyEnable(false);
    }

    private final void bindReceiveCard() {
        bindDynamicUI("Invitecard_Approved");
        this.expiredReason = "";
        checkAndMobShow("accepted", "Invitecard_Approved");
        this.cardStatus = "accepted";
        setApplyEnable(false);
    }

    private final void bindTimeOut() {
        bindDynamicUI("Invitecard_Expire");
        this.expiredReason = "expire";
        checkAndMobShow("invalid", "Invitecard_Expire");
        this.cardStatus = "invalid";
        setApplyEnable(false);
    }

    private final C1705200uMl getItem() {
        C0MXR<?> c0mxr;
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            c0mxr = cellInteractLIZ.b;
        } else {
            c0mxr = null;
        }
        Intrinsics.checkNotNull(c0mxr, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.IncentiveChatPrivateInviteData");
        return (C1705200uMl) c0mxr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean backFlowStyle() {
        IncentiveContent incentiveContent;
        DmtTextView invalidTv;
        C1705200uMl c1705200uMl = this.itemData;
        if (c1705200uMl != null && (incentiveContent = (IncentiveContent) c1705200uMl.LIZIZ) != null && incentiveContent.fromBackFlow() && ((invalidTv = getInvalidTv()) == null || invalidTv.getVisibility() != 0)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.celllogic.BaseIncentiveInviteCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void unBind() {
        MutableLiveData<C1855830yHi> mutableLiveData;
        super.unBind();
        IncentiveChatServiceLogic incentiveService = getIncentiveService();
        if (incentiveService != null && (mutableLiveData = incentiveService.f) != null) {
            mutableLiveData.removeObserver(this.observer);
        }
    }

    private final void updateNightMode() {
        if (PlatformAbility.LIZIZ.getApplication().isNightMode()) {
            View validCardView = getValidCardView();
            if (validCardView != null) {
                validCardView.setBackgroundResource(R.drawable.im_close_friend_bg_msg_card);
                return;
            }
            return;
        }
        View validCardView2 = getValidCardView();
        if (validCardView2 == null) {
            return;
        }
        validCardView2.setBackgroundResource(R.drawable.im_bg_incentive_chat_card);
    }

    public final String getToUserIdIfSingleChat() {
        Conversation conversationLJJIJLIJ;
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null && (conversationLJJIJLIJ = cellInteractLIZ.LJJIJLIJ()) != null) {
            long jLJJ = ConversationExtKt.LJJ(conversationLJJIJLIJ);
            if (jLJJ > 0) {
                return String.valueOf(jLJJ);
            }
            return "";
        }
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void bindNeedInvite() {
        boolean z;
        IncentiveContent incentiveContent;
        C1705200uMl c1705200uMl = this.itemData;
        if (c1705200uMl != null && (incentiveContent = (IncentiveContent) c1705200uMl.LIZIZ) != null && incentiveContent.getInviteCanCancel()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            bindDynamicUI("Invitecard_Inviting_Cancel");
        } else {
            bindDynamicUI("Invitecard_Inviting");
        }
        this.expiredReason = "";
        Message message = this.currentMessage;
        if (message == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
            message = null;
        }
        if (message.isSelf()) {
            checkAndMobShow("to_be_accepted", "Invitecard_Inviting");
            this.cardStatus = "to_be_accepted";
            setApplyEnable(false);
        } else {
            checkAndMobShow("to_accept", "Invitecard_Inviting");
            this.cardStatus = "to_accept";
            setApplyEnable(true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean checkAndShowDefaultUI() {
        if (!IncentiveChatEntranceSetting.LIZLLL()) {
            DmtTextView invalidTv = getInvalidTv();
            if (invalidTv != null) {
                invalidTv.setVisibility(0);
            }
            View validCardView = getValidCardView();
            if (validCardView != null) {
                validCardView.setVisibility(8);
            }
            return true;
        }
        C1750870vYQ c1750870vYQ = (C1750870vYQ) C1855400yH1.LIZ.LJJIIJ.getValue();
        if (c1750870vYQ != null) {
            C1855180yGf c1855180yGf = c1750870vYQ.LJ;
            if (!c1750870vYQ.LIZIZ(false) && c1855180yGf != null && c1855180yGf.LJI() != 0) {
                DmtTextView invalidTv2 = getInvalidTv();
                if (invalidTv2 != null) {
                    invalidTv2.setVisibility(8);
                }
                updateNightMode();
                View validCardView2 = getValidCardView();
                if (validCardView2 != null) {
                    validCardView2.setVisibility(0);
                }
                return false;
            }
        }
        DmtTextView invalidTv3 = getInvalidTv();
        if (invalidTv3 != null) {
            invalidTv3.setVisibility(0);
        }
        View validCardView3 = getValidCardView();
        if (validCardView3 != null) {
            validCardView3.setVisibility(8);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void approveInvite() {
        IMUser singleChatFromUser;
        String string;
        String strValueOf;
        Integer numValueOf;
        Observable observableObserveOn;
        Observable observableSubscribeOn;
        Observable observableDoFinally;
        IncentiveContent incentiveContent;
        Long relationId;
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        Disposable disposableSubscribe = null;
        if (!NetworkUtils.isNetworkAvailable(platformAbility.getApplication().getApplicationContext())) {
            DuxToast.showToast(platformAbility.getApplication().getApplicationContext(), "当前无网络，请稍后重试", (Drawable) null);
            return;
        }
        if (this.currentRelationInfo == null) {
            DuxToast.showToast(platformAbility.getApplication().getApplicationContext(), "暂无法接受", (Drawable) null);
            mobOnShowOrClick(false, this.cardStatus, null, "accepted_button");
            return;
        }
        Disposable disposable = this.disposable;
        if (disposable != null) {
            disposable.dispose();
        }
        mobOnShowOrClick(false, this.cardStatus, null, "accepted_button");
        Message message = this.currentMessage;
        if (message == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
            message = null;
        }
        long jLJ = C1754620veT.LJ(message.getConversationId());
        SessionInfo mSessionInfo = getMSessionInfo();
        if (mSessionInfo != null) {
            singleChatFromUser = mSessionInfo.getSingleChatFromUser();
        } else {
            singleChatFromUser = null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        InterfaceC1844340xzB interfaceC1844340xzBLJFF = C1855070yGU.LIZIZ.LJFF();
        if (interfaceC1844340xzBLJFF != null) {
            String strValueOf2 = String.valueOf(jLJ);
            String curUserId = platformAbility.getAccount().getCurUserId();
            C1705200uMl c1705200uMl = this.itemData;
            if (c1705200uMl != null && (incentiveContent = (IncentiveContent) c1705200uMl.LIZIZ) != null && (relationId = incentiveContent.getRelationId()) != null) {
                string = relationId.toString();
            } else {
                string = null;
            }
            if (((Boolean) IMIncentiveApproveInviteOpt.LIZ.getValue()).booleanValue()) {
                Message message2 = this.currentMessage;
                if (message2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
                    message2 = null;
                }
                strValueOf = String.valueOf(message2.getConversationShortId());
            } else {
                strValueOf = String.valueOf(C1754620veT.LIZLLL(jLJ));
            }
            int value = ShareScene.PRIVATE.getValue();
            C1855860yHl c1855860yHl = IncentiveChatServiceLogic.g;
            if (singleChatFromUser != null) {
                numValueOf = Integer.valueOf(singleChatFromUser.getFollowStatus());
            } else {
                numValueOf = null;
            }
            c1855860yHl.getClass();
            Observable observableLJJIIJ = interfaceC1844340xzBLJFF.LJJIIJ(strValueOf2, false, curUserId, string, Integer.valueOf(C1855860yHl.LIZJ(numValueOf)), strValueOf, "card", value);
            if (observableLJJIIJ != null && (observableObserveOn = observableLJJIIJ.observeOn(AndroidSchedulers.mainThread())) != null && (observableSubscribeOn = observableObserveOn.subscribeOn(Schedulers.io())) != null && (observableDoFinally = observableSubscribeOn.doFinally(new AActionS610S0100000_52(this, 3))) != null) {
                disposableSubscribe = observableDoFinally.subscribe(new AConsumerS139S0100000_52((Function1) new ALambdaS60S0100100_36(this, jCurrentTimeMillis, 40), 22), new AConsumerS139S0100000_52((Function1) new ALambdaS34S0000100_36(jCurrentTimeMillis, 13), 22));
            }
        }
        this.disposable = disposableSubscribe;
    }

    public final void setUid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.uid = str;
    }

    private final void bindInvitingCard(C1855830yHi c1855830yHi) {
        if (c1855830yHi.LJ) {
            bindNoQuoteMe();
            return;
        }
        if (c1855830yHi.LJFF) {
            bindNoQuoteOther();
        } else if (c1855830yHi.LIZLLL == 2) {
            bindReceiveCard();
        } else {
            bindNeedInvite();
        }
    }

    private final String getNoQuoteReason(boolean z) {
        Message message;
        C1705200uMl c1705200uMl = this.itemData;
        boolean z2 = false;
        if (c1705200uMl != null && (message = c1705200uMl.LIZ) != null && message.isSelf()) {
            z2 = true;
        }
        if (z2) {
            if (!z) {
                return "receiver_quota_limit";
            }
        } else if (z) {
            return "receiver_quota_limit";
        }
        return "quota_limit";
    }

    private final void updateCardFinalStatus(String str) {
        Message message = this.currentMessage;
        if (message == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
            message = null;
        }
        message.addLocalExt("card_final_status", str);
        C1736770vBg.LJJII(message);
    }

    private final void updateContentBg(Message message) {
        View contentView = getMHolderContext().getContentView();
        if (contentView != null) {
            contentView.setBackgroundResource(R.drawable.im_close_friend_bg_msg_card);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.celllogic.BaseIncentiveInviteCellUI
    public void handleFallback(String status) {
        Intrinsics.checkNotNullParameter(status, "status");
        if (Intrinsics.areEqual("7", status)) {
            bindInviteCancel();
        } else {
            bindFallback();
        }
        updateCardFinalStatus(status);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe
    public final void onInviteCancelEvent(C0CVV c0cvv) {
        String string;
        IncentiveContent incentiveContent;
        Long relationId;
        if (c0cvv == null) {
            return;
        }
        String str = c0cvv.LIZ;
        C1705200uMl c1705200uMl = this.itemData;
        if (c1705200uMl != null && (incentiveContent = (IncentiveContent) c1705200uMl.LIZIZ) != null && (relationId = incentiveContent.getRelationId()) != null) {
            string = relationId.toString();
        } else {
            string = null;
        }
        if (Intrinsics.areEqual(str, string)) {
            bindInviteCancel();
            updateCardFinalStatus("7");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0uVW] */
    @Override // com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.celllogic.BaseIncentiveInviteCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onSetClickListener(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onSetClickListener(parent);
        getMHolderContext().setLongClickListener(new View.OnLongClickListener() { // from class: X.0BDe
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, ViewOnLongClickListenerC288710BDe.class.getName());
                return LIZ(this, view);
            }

            /* JADX WARN: Removed duplicated region for block: B:24:0x0084  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public static boolean LIZ(X.ViewOnLongClickListenerC288710BDe r5, android.view.View r6) {
                /*
                    X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L4f
                    boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L4f
                    if (r0 == 0) goto L5b
                    X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L4f
                    boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L4f
                    if (r0 == 0) goto L5b
                    java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> L4f
                    java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L4f
                    r2.<init>()     // Catch: java.lang.Exception -> L4f
                    long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L4f
                    r2.append(r0)     // Catch: java.lang.Exception -> L4f
                    java.lang.String r0 = ",3,"
                    r2.append(r0)     // Catch: java.lang.Exception -> L4f
                    java.lang.String r0 = r5.toString()     // Catch: java.lang.Exception -> L4f
                    r2.append(r0)     // Catch: java.lang.Exception -> L4f
                    r1 = 44
                    r2.append(r1)     // Catch: java.lang.Exception -> L4f
                    if (r6 == 0) goto L32
                    goto L34
                L32:
                    r0 = 0
                    goto L3c
                L34:
                    java.lang.Class r0 = r6.getClass()     // Catch: java.lang.Exception -> L4f
                    java.lang.String r0 = r0.getSimpleName()     // Catch: java.lang.Exception -> L4f
                L3c:
                    r2.append(r0)     // Catch: java.lang.Exception -> L4f
                    r2.append(r1)     // Catch: java.lang.Exception -> L4f
                    r2.append(r3)     // Catch: java.lang.Exception -> L4f
                    java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> L4f
                    X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> L4f
                    r0.LIZ(r1)     // Catch: java.lang.Exception -> L4f
                    goto L5b
                L4f:
                    r4 = move-exception
                    java.lang.String r3 = "c.s.a.u.aw.i.incentive_chat.im.vie.celllogic.IncentiveChatPrivateInviteCellUI$onSetClickListener$1"
                    java.lang.String r2 = "com_ss_android_ugc_aweme_im_incentive_chat_impl_viewholder_celllogic_IncentiveChatPrivateInviteCellUI$onSetClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick"
                    java.lang.String r1 = "java/lang/Exception"
                    java.lang.String r0 = "1"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                L5b:
                    com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.celllogic.IncentiveChatPrivateInviteCellUI r0 = r5.a
                    boolean r0 = r0.backFlowStyle()
                    if (r0 != 0) goto L84
                    com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.celllogic.IncentiveChatPrivateInviteCellUI r0 = r5.a
                    X.0MlK r0 = r0.getMHolderContext()
                    com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract r0 = r0.LIZ()
                    if (r0 == 0) goto L84
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
                    boolean r0 = r0.LJJJLL(r6)
                    r1 = 1
                    if (r0 != r1) goto L84
                L79:
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
                    if (r0 == 0) goto L86
                    boolean r0 = r0.booleanValue()
                    return r0
                L84:
                    r1 = 0
                    goto L79
                L86:
                    java.lang.NullPointerException r1 = new java.lang.NullPointerException
                    java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
                    r1.<init>(r0)
                    throw r1
                */
                throw new UnsupportedOperationException("Method not decompiled: X.ViewOnLongClickListenerC288710BDe.LIZ(X.0BDe, android.view.View):boolean");
            }
        });
        getMHolderContext().LJI(new InterfaceC581920MlH() { // from class: X.0uVW
            @Override // X.InterfaceC581920MlH
            public final boolean onDoubleTap(MotionEvent it) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (!this.LIZ.backFlowStyle()) {
                    CellInteract cellInteractLIZ = this.LIZ.getMHolderContext().LIZ();
                    if (cellInteractLIZ != null) {
                        cellInteractLIZ.LJJIIZI(it);
                    } else {
                        return false;
                    }
                }
                return true;
            }
        });
    }

    public final boolean refreshAndCheckValidChange(C1855830yHi c1855830yHi) {
        boolean z;
        boolean z2;
        IMIncentiveMangoControlSettings iMIncentiveMangoControlSettings = IMIncentiveMangoControlSettings.LIZ;
        if (IMIncentiveMangoControlSettings.LIZ().LJ()) {
            DmtTextView invalidTv = getInvalidTv();
            if (invalidTv != null && invalidTv.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            updateByRelationData(c1855830yHi);
            DmtTextView invalidTv2 = getInvalidTv();
            if (invalidTv2 != null && invalidTv2.getVisibility() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z == z2) {
                return false;
            }
            return true;
        }
        updateByRelationData(c1855830yHi);
        return false;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    private final void bindFinalStatus(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode != -359771092) {
            if (iHashCode != 49) {
                if (iHashCode != 50) {
                    switch (iHashCode) {
                        case 52:
                            if (str.equals("4")) {
                                bindNoQuoteMe();
                                return;
                            }
                            break;
                        case 53:
                            if (str.equals("5")) {
                                bindTimeOut();
                                return;
                            }
                            break;
                        case 54:
                            if (str.equals("6")) {
                                bindExit();
                                return;
                            }
                            break;
                        case 55:
                            if (str.equals("7")) {
                                bindInviteCancel();
                                return;
                            }
                            break;
                    }
                } else if (str.equals("2")) {
                    bindTimeOut();
                    return;
                }
            } else if (str.equals(ProfileManager.VERSION)) {
                bindReceiveCard();
                return;
            }
        } else if (str.equals("2147483647")) {
            bindFallback();
            return;
        }
        bindExit();
    }

    private final void setApplyEnable(boolean z) {
        if (z) {
            DuxTextView applyState = getApplyState();
            if (applyState != null) {
                applyState.setTextColor(-1);
            }
            DuxTextView applyState2 = getApplyState();
            if (applyState2 != null) {
                applyState2.setBackgroundResource(R.drawable.im_incentive_chat_card_state_bg);
            }
            DuxTextView applyState3 = getApplyState();
            if (applyState3 != null) {
                applyState3.setEnabled(true);
                return;
            }
            return;
        }
        DuxTextView applyState4 = getApplyState();
        if (applyState4 != null) {
            applyState4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getItemView().getContext(), R.color.__res_0x7f060187));
        }
        DuxTextView applyState5 = getApplyState();
        if (applyState5 != null) {
            applyState5.setBackgroundResource(R.drawable.im_incentive_chat_card_state_bg_white);
        }
        DuxTextView applyState6 = getApplyState();
        if (applyState6 == null) {
            return;
        }
        applyState6.setEnabled(false);
    }

    @Override // com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.celllogic.BaseIncentiveInviteCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        setValidCardView(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id._3_w_res_0x7f0ac454));
        setTitle((DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.a2s));
        setSubTitle((DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.a2r));
        setSubTitleArrow(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id._34__res_0x7f0ac348));
        setApplyState((DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.a2q));
        setInvalidTv((DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.l6f));
        setRivSpringBg((RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.v_4_res_0x7f0a9222));
        setCenterIcon((RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.mpa));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void updateByRelationData(C1855830yHi c1855830yHi) {
        String str;
        String string;
        IncentiveContent incentiveContent;
        Long relationId;
        MutableLiveData<C1855830yHi> mutableLiveData;
        Integer numValueOf = null;
        if (c1855830yHi == null) {
            IncentiveChatServiceLogic incentiveService = getIncentiveService();
            if (incentiveService != null && (mutableLiveData = incentiveService.f) != null) {
                c1855830yHi = mutableLiveData.getValue();
            } else {
                c1855830yHi = null;
            }
        } else {
            IMModuleTag iMModuleTag = IMModuleTag.INCENTIVE_CHAT;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("IncentiveChatPrivateInviteViewHolder updateByRelationData: relationId=");
            sb.append(c1855830yHi.LIZIZ);
            sb.append(", relationStatus=");
            sb.append(c1855830yHi.LIZ);
            sb.append(", selfNoQuote=");
            sb.append(c1855830yHi.LJ);
            sb.append(", otherNoQuote=");
            sb.append(c1855830yHi.LJFF);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        }
        this.currentRelationInfo = c1855830yHi;
        if (checkAndShowDefaultUI()) {
            return;
        }
        Message message = this.currentMessage;
        if (message == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
            message = null;
        }
        Map<String, String> localExt = message.getLocalExt();
        if (localExt != null) {
            str = localExt.get("card_final_status");
        } else {
            str = null;
        }
        if (str != null && str.length() > 0) {
            bindFinalStatus(str);
            return;
        }
        if (c1855830yHi != null) {
            String str2 = c1855830yHi.LIZIZ;
            if (str2 != null) {
                C1705200uMl c1705200uMl = this.itemData;
                if (c1705200uMl != null && (incentiveContent = (IncentiveContent) c1705200uMl.LIZIZ) != null && (relationId = incentiveContent.getRelationId()) != null) {
                    string = relationId.toString();
                } else {
                    string = null;
                }
                if (!Intrinsics.areEqual(str2, string)) {
                    bindTimeOut();
                    return;
                }
            }
            if (c1855830yHi != null && (numValueOf = Integer.valueOf(c1855830yHi.LIZ)) != null) {
                if (numValueOf.intValue() == 2) {
                    bindReceiveCard();
                    return;
                } else if (numValueOf.intValue() == 4) {
                    bindExit();
                    updateCardFinalStatus("6");
                    return;
                }
            }
        }
        if (numValueOf != null) {
            if (numValueOf.intValue() == 3) {
                if (IncentiveInvalidReason.INVITE_CANCEL.getKey() == c1855830yHi.LJIIIZ) {
                    bindInviteCancel();
                    updateCardFinalStatus("7");
                    return;
                } else {
                    bindTimeOut();
                    updateCardFinalStatus("2");
                    return;
                }
            }
            if (numValueOf.intValue() == 5) {
                bindTimeOut();
                updateCardFinalStatus("2");
                return;
            } else if (numValueOf.intValue() == 1) {
                bindInvitingCard(c1855830yHi);
                return;
            } else if (numValueOf.intValue() == 0) {
                bindNeedInvite();
                return;
            }
        }
        bindNeedInvite();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.celllogic.BaseIncentiveInviteCellUI
    public void onSubTitleClick(String schema) {
        String str;
        String str2;
        String string;
        String str3;
        String string2;
        IncentiveContent incentiveContent;
        Long relationId;
        IncentiveContent incentiveContent2;
        Long relationId2;
        Intrinsics.checkNotNullParameter(schema, "schema");
        Uri uri = Uri.parse(schema);
        String str4 = this.cardStatus;
        Intrinsics.checkNotNull(uri);
        String queryParameterSafely = RouterServiceKt.getQueryParameterSafely(uri, "click_location");
        if (queryParameterSafely == null) {
            queryParameterSafely = "open_chat_panel";
        }
        mobOnShowOrClick(false, str4, null, queryParameterSafely);
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        Message message = this.currentMessage;
        if (message == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
            message = null;
        }
        Conversation conversationLJII = c20433414qfLIZ.LJII(message.getConversationId());
        if (conversationLJII == null) {
            return;
        }
        Uri.Builder builderBuildUpon = uri.buildUpon();
        C1855830yHi c1855830yHi = this.currentRelationInfo;
        String str5 = "";
        if (c1855830yHi == null || (str = c1855830yHi.LIZIZ) == null) {
            str = "";
        }
        builderBuildUpon.appendQueryParameter("relation_id", str);
        String str6 = "2";
        if (!conversationLJII.isSingleChat()) {
            str2 = "2";
        } else {
            str2 = ProfileManager.VERSION;
        }
        builderBuildUpon.appendQueryParameter(Scene.SCENE_SERVICE, str2);
        builderBuildUpon.appendQueryParameter("conversation_short_id", String.valueOf(conversationLJII.getConversationShortId()));
        builderBuildUpon.appendQueryParameter("current_uid", C0FQE.LIZ());
        String strLJII = C11A6.LJII(conversationLJII);
        if (strLJII == null) {
            strLJII = "";
        }
        builderBuildUpon.appendQueryParameter("opposite_uid", strLJII);
        C1705200uMl c1705200uMl = this.itemData;
        if (c1705200uMl == null || (incentiveContent2 = (IncentiveContent) c1705200uMl.LIZIZ) == null || (relationId2 = incentiveContent2.getRelationId()) == null || (string = relationId2.toString()) == null) {
            string = "";
        }
        builderBuildUpon.appendQueryParameter("cur_relation_id", string);
        builderBuildUpon.appendQueryParameter("skip_app_hot", "true");
        builderBuildUpon.appendQueryParameter("device_platform", "android");
        builderBuildUpon.appendQueryParameter("server_time", String.valueOf(TimeUtils.getServerTimeMillis()));
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(getItemView().getContext(), builderBuildUpon.build().toString());
        C1855830yHi c1855830yHi2 = this.currentRelationInfo;
        if (c1855830yHi2 == null || (str3 = c1855830yHi2.LIZIZ) == null) {
            str3 = "";
        }
        smartRouteBuildRoute.withParam("relation_id", str3);
        C1705200uMl c1705200uMl2 = this.itemData;
        if (c1705200uMl2 == null || (incentiveContent = (IncentiveContent) c1705200uMl2.LIZIZ) == null || (relationId = incentiveContent.getRelationId()) == null || (string2 = relationId.toString()) == null) {
            string2 = "";
        }
        smartRouteBuildRoute.withParam("cur_relation_id", string2);
        if (conversationLJII.isSingleChat()) {
            str6 = ProfileManager.VERSION;
        }
        smartRouteBuildRoute.withParam(Scene.SCENE_SERVICE, str6);
        smartRouteBuildRoute.withParam("conversation_short_id", String.valueOf(conversationLJII.getConversationShortId()));
        smartRouteBuildRoute.withParam("current_uid", C0FQE.LIZ());
        String strLJII2 = C11A6.LJII(conversationLJII);
        if (strLJII2 != null) {
            str5 = strLJII2;
        }
        smartRouteBuildRoute.withParam("opposite_uid", str5);
        smartRouteBuildRoute.withParam("skip_app_hot", "true");
        smartRouteBuildRoute.withParam("device_platform", "android");
        smartRouteBuildRoute.withParam("server_time", String.valueOf(TimeUtils.getServerTimeMillis()));
        smartRouteBuildRoute.open();
    }

    private final void checkAndMobShow(String str, String str2) {
        if (!Intrinsics.areEqual(this.cardStatus, str)) {
            mobOnShowOrClick(true, str, str2, "accepted_button");
        }
    }

    @Override // com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.celllogic.BaseIncentiveInviteCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d196a, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.celllogic.BaseIncentiveInviteCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((IncentiveChatPrivateInviteState) c05i4, i, (List<? extends Object>) list);
    }

    @Override // com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.celllogic.BaseIncentiveInviteCellUI
    public /* bridge */ /* synthetic */ void onBindState(BaseIncentiveInviteState baseIncentiveInviteState, int i, List list) {
        onBindState((IncentiveChatPrivateInviteState) baseIncentiveInviteState, i, (List<? extends Object>) list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onBindState(IncentiveChatPrivateInviteState state, int i, List<? extends Object> payloads) {
        C0MXR<?> c0mxr;
        C1705200uMl c1705200uMl;
        CellInteract cellInteractLIZ;
        AvatarCellLogic avatarCellLogic;
        IncentiveChatServiceLogic incentiveService;
        MutableLiveData<C1855830yHi> mutableLiveData;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.onBindState((IncentiveChatPrivateInviteCellUI) state, i, payloads);
        CellInteract cellInteractLIZ2 = getMHolderContext().LIZ();
        if (cellInteractLIZ2 != null) {
            c0mxr = cellInteractLIZ2.b;
        } else {
            c0mxr = null;
        }
        if (c0mxr instanceof C1705200uMl) {
            c1705200uMl = (C1705200uMl) c0mxr;
        } else {
            c1705200uMl = null;
        }
        this.itemData = c1705200uMl;
        Message msg = state.getMsg();
        Intrinsics.checkNotNull(msg);
        this.currentMessage = msg;
        this.content = state.getContent();
        Message message = this.currentMessage;
        if (message == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
            message = null;
        }
        this.isSelfMessage = message.isSelf();
        Message message2 = this.currentMessage;
        if (message2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
            message2 = null;
        }
        this.uid = String.valueOf(message2.getSender());
        Message message3 = this.currentMessage;
        if (message3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
            message3 = null;
        }
        updateContentBg(message3);
        IncentiveContent incentiveContent = (IncentiveContent) getItem().LIZIZ;
        if (incentiveContent == null) {
            return;
        }
        this.currentContent = incentiveContent;
        DuxTextView applyState = getApplyState();
        if (applyState != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(applyState, new ACListenerS40S0100000_2(this, 2633));
        }
        refreshAndCheckValidChange(null);
        bindSpringBg();
        Context context = getItemView().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        LifecycleOwner lifecycleOwner = (LifecycleOwner) RipsDslKt.getRipsValue(context, LifecycleOwner.class, null, RipsScene.ChatRoom);
        if (lifecycleOwner != null && (incentiveService = getIncentiveService()) != null && (mutableLiveData = incentiveService.f) != null) {
            mutableLiveData.observe(lifecycleOwner, this.observer);
        }
        if (backFlowStyle() && (cellInteractLIZ = getMHolderContext().LIZ()) != null && (avatarCellLogic = (AvatarCellLogic) cellInteractLIZ.LJIJI(AvatarCellLogic.class)) != null) {
            avatarCellLogic.hideAvatar();
        }
    }

    public final void mobOnShowOrClick(boolean z, String status, String str, String location) {
        String toUserId;
        String str2;
        String string;
        Long relationId;
        String str3;
        String string2;
        Long relationId2;
        C1854570yFg c1854570yFg;
        Map<String, C1854570yFg> singleIncentiveCardConfig;
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(location, "location");
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        String curUserId = platformAbility.getAccount().getCurUserId();
        String toUserId2 = getToUserId();
        Message message = this.currentMessage;
        String str4 = null;
        if (message == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
            message = null;
        }
        if (!message.isSelf()) {
            toUserId2 = platformAbility.getAccount().getCurUserId();
            toUserId = getToUserId();
        } else {
            toUserId = curUserId;
        }
        if (z) {
            if (AbImIncentiveTextFromServer.LIZ() && str != null) {
                IncentiveContent incentiveContent = this.content;
                if ((incentiveContent instanceof IncentiveContent) && incentiveContent != null && (singleIncentiveCardConfig = incentiveContent.getSingleIncentiveCardConfig()) != null) {
                    c1854570yFg = singleIncentiveCardConfig.get(str);
                } else {
                    c1854570yFg = null;
                }
                C1854550yFe.LJLIIL(str, c1854570yFg);
            }
            String str5 = this.expiredReason;
            C1855830yHi c1855830yHi = this.currentRelationInfo;
            if (c1855830yHi != null) {
                str3 = c1855830yHi.LJI;
            } else {
                str3 = null;
            }
            boolean zAreEqual = Intrinsics.areEqual(str3, curUserId);
            IncentiveContent incentiveContent2 = this.currentContent;
            if (incentiveContent2 != null && (relationId2 = incentiveContent2.getRelationId()) != null) {
                string2 = relationId2.toString();
            } else {
                string2 = null;
            }
            C1855830yHi c1855830yHi2 = this.currentRelationInfo;
            if (c1855830yHi2 != null) {
                str4 = c1855830yHi2.LIZIZ;
            }
            C1854550yFe.LJLIIIL("invite", toUserId2, toUserId, status, str5, zAreEqual, !Intrinsics.areEqual(string2, str4));
            return;
        }
        String str6 = this.expiredReason;
        C1855830yHi c1855830yHi3 = this.currentRelationInfo;
        if (c1855830yHi3 != null) {
            str2 = c1855830yHi3.LJI;
        } else {
            str2 = null;
        }
        boolean zAreEqual2 = Intrinsics.areEqual(str2, curUserId);
        IncentiveContent incentiveContent3 = this.currentContent;
        if (incentiveContent3 != null && (relationId = incentiveContent3.getRelationId()) != null) {
            string = relationId.toString();
        } else {
            string = null;
        }
        C1855830yHi c1855830yHi4 = this.currentRelationInfo;
        if (c1855830yHi4 != null) {
            str4 = c1855830yHi4.LIZIZ;
        }
        C1854550yFe.LJLI("invite", zAreEqual2, !Intrinsics.areEqual(string, str4), toUserId2, toUserId, status, str6, location);
    }
}
