package com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.celllogic;

import X.C05I4;
import X.C0FF8;
import X.C0FQE;
import X.C0MM5;
import X.C0MXR;
import X.C11A6;
import X.C1723450uqC;
import X.C1726060uuP;
import X.C1736770vBg;
import X.C1746200vQt;
import X.C1750870vYQ;
import X.C1854550yFe;
import X.C1854570yFg;
import X.C1854680yFr;
import X.C1855180yGf;
import X.C1855400yH1;
import X.C1855830yHi;
import X.C20433414qf;
import Y.ACListenerS16S0200000_2;
import Y.AObserverS264S0100000_34;
import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.scene.Scene;
import com.facebook.drawee.view.SimpleDraweeView;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.IncentiveChatServiceLogic;
import com.ss.android.ugc.aweme.im.incentive_chat.api.settings.AbImIncentiveTextFromServer;
import com.ss.android.ugc.aweme.im.incentive_chat.api.settings.IncentiveChatEntranceSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.IncentiveContent;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.utils.TimeUtils;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS884S0100000_53;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes50.dex */
public final class IncentiveChatPrivateReceiveCellUI extends BaseIncentiveInviteCellUI<IncentiveChatPrivateReceiveState> {
    public IncentiveContent content;
    public IncentiveContent currentContent;
    public Message currentMessage;
    public C1855830yHi currentRelationInfo;
    public boolean isSelfMessage;
    public C0MM5 itemData;
    public RemoteImageView leftAvatarImageView;
    public RemoteImageView rightAvatarImageView;
    public String cardStatus = "";
    public String expiredReason = "";
    public final Lazy incentiveService$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS884S0100000_53(this, 48));
    public Observer<C1855830yHi> observer = new AObserverS264S0100000_34(this, 12);
    public final Lazy toUserId$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS884S0100000_53(this, 49));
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
    }

    @Override // com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.celllogic.BaseIncentiveInviteCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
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

    private final C0MM5 getItem() {
        C0MXR<?> c0mxr;
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            c0mxr = cellInteractLIZ.b;
        } else {
            c0mxr = null;
        }
        Intrinsics.checkNotNull(c0mxr, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.IncentiveChatPrivateReceiveData");
        return (C0MM5) c0mxr;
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

    private final void bindEstablished() {
        bindDynamicUI("Approvecard_Approve");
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
        }
        this.expiredReason = "";
        checkAndMobShow("accepted", "Approvecard_Approve");
        this.cardStatus = "accepted";
    }

    private final void bindExit() {
        bindDynamicUI("Approvecard_Exit");
        DuxTextView applyState = getApplyState();
        if (applyState != null) {
            applyState.setBackgroundResource(R.drawable.im_incentive_chat_card_state_bg_white);
        }
        DuxTextView applyState2 = getApplyState();
        if (applyState2 != null) {
            applyState2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getItemView().getContext(), R.color.__res_0x7f060187));
        }
        DuxTextView applyState3 = getApplyState();
        if (applyState3 != null) {
            applyState3.setEnabled(false);
        }
        this.expiredReason = "expire";
        checkAndMobShow("invalid", "Approvecard_Exit");
        this.cardStatus = "invalid";
    }

    private final void bindNeedFollow() {
        bindDynamicUI("OutSite_NotFriend");
        DuxTextView applyState = getApplyState();
        if (applyState != null) {
            applyState.setBackgroundResource(R.drawable.im_incentive_chat_card_state_bg_white);
        }
        DuxTextView applyState2 = getApplyState();
        if (applyState2 != null) {
            applyState2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getItemView().getContext(), R.color.TextPrimary));
        }
        DuxTextView applyState3 = getApplyState();
        if (applyState3 != null) {
            applyState3.setEnabled(false);
        }
        this.expiredReason = "not_friend";
        checkAndMobShow("not_friend", "OutSite_NotFriend");
        this.cardStatus = "not_friend";
    }

    private final void bindNoQuoteMe() {
        bindDynamicUI("OutSite_SelfNoQuota");
        DuxTextView applyState = getApplyState();
        if (applyState != null) {
            applyState.setBackgroundResource(R.drawable.im_incentive_chat_card_state_bg_white);
        }
        DuxTextView applyState2 = getApplyState();
        if (applyState2 != null) {
            applyState2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getItemView().getContext(), R.color.__res_0x7f060187));
        }
        DuxTextView applyState3 = getApplyState();
        if (applyState3 != null) {
            applyState3.setEnabled(false);
        }
        this.expiredReason = "quota_limit";
        checkAndMobShow("invalid", "OutSite_SelfNoQuota");
        this.cardStatus = "invalid";
    }

    private final void bindNoQuoteOther() {
        bindDynamicUI("OutSite_PeerNoQuota");
        DuxTextView applyState = getApplyState();
        if (applyState != null) {
            applyState.setBackgroundResource(R.drawable.im_incentive_chat_card_state_bg_white);
        }
        DuxTextView applyState2 = getApplyState();
        if (applyState2 != null) {
            applyState2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getItemView().getContext(), R.color.__res_0x7f060187));
        }
        DuxTextView applyState3 = getApplyState();
        if (applyState3 != null) {
            applyState3.setEnabled(false);
        }
        this.expiredReason = "quota_limit";
        checkAndMobShow("invalid", "OutSite_PeerNoQuota");
        this.cardStatus = "invalid";
    }

    private final void bindTimeOut() {
        bindDynamicUI("OutSite_Expire");
        DuxTextView applyState = getApplyState();
        if (applyState != null) {
            applyState.setBackgroundResource(R.drawable.im_incentive_chat_card_state_bg_white);
        }
        DuxTextView applyState2 = getApplyState();
        if (applyState2 != null) {
            applyState2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getItemView().getContext(), R.color.__res_0x7f060187));
        }
        DuxTextView applyState3 = getApplyState();
        if (applyState3 != null) {
            applyState3.setEnabled(false);
        }
        this.expiredReason = "expire";
        checkAndMobShow("invalid", "OutSite_Expire");
        this.cardStatus = "invalid";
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

    private final void bindCover() {
        C1746200vQt c1746200vQt;
        C1746200vQt c1746200vQt2;
        RemoteImageView remoteImageView;
        RemoteImageView remoteImageView2;
        String uid;
        List<C1746200vQt> listLJIIJJI;
        List<C1746200vQt> listLJIIJJI2;
        C0MM5 c0mm5 = this.itemData;
        String secUid = null;
        if (c0mm5 != null && (listLJIIJJI2 = c0mm5.LJIIJJI()) != null) {
            c1746200vQt = (C1746200vQt) CollectionsKt___CollectionsKt.firstOrNull((List) listLJIIJJI2);
        } else {
            c1746200vQt = null;
        }
        C0MM5 c0mm52 = this.itemData;
        if (c0mm52 != null && (listLJIIJJI = c0mm52.LJIIJJI()) != null) {
            c1746200vQt2 = (C1746200vQt) CollectionsKt___CollectionsKt.getOrNull(listLJIIJJI, 1);
        } else {
            c1746200vQt2 = null;
        }
        if (this.isSelfMessage) {
            remoteImageView = this.leftAvatarImageView;
            remoteImageView2 = this.rightAvatarImageView;
        } else {
            remoteImageView = this.rightAvatarImageView;
            remoteImageView2 = this.leftAvatarImageView;
        }
        if (c1746200vQt != null) {
            ImFrescoHelper.LJIIIZ(c1746200vQt, remoteImageView, null, null, null, false);
        } else {
            String toUserId = getToUserId();
            Message message = this.currentMessage;
            if (message == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
                message = null;
            }
            bindAvatar(remoteImageView, toUserId, ConversationExtKt.LJIJI(message.getConversationId()));
        }
        if (c1746200vQt2 != null) {
            ImFrescoHelper.LJIIIZ(c1746200vQt2, remoteImageView2, null, null, null, false);
            return;
        }
        IMUser mMine = getMMine();
        if (mMine != null) {
            uid = mMine.getUid();
        } else {
            uid = null;
        }
        IMUser mMine2 = getMMine();
        if (mMine2 != null) {
            secUid = mMine2.getSecUid();
        }
        bindAvatar(remoteImageView2, uid, secUid);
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

    public final void gotoTaskPanel() {
        String str;
        String str2;
        String str3;
        C1855830yHi c1855830yHi = this.currentRelationInfo;
        if (c1855830yHi != null && c1855830yHi.LIZ == 2) {
            Message message = null;
            if (c1855830yHi != null && (str = c1855830yHi.LIZIZ) != null && str.length() != 0) {
                C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
                Message message2 = this.currentMessage;
                if (message2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
                } else {
                    message = message2;
                }
                Conversation conversationLJII = c20433414qfLIZ.LJII(message.getConversationId());
                if (conversationLJII == null) {
                    return;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("enter_from", "rule_button");
                C1855830yHi c1855830yHi2 = this.currentRelationInfo;
                if (c1855830yHi2 == null || (str2 = c1855830yHi2.LIZIZ) == null) {
                    str2 = "";
                }
                linkedHashMap.put("relation_id", str2);
                if (conversationLJII.isSingleChat()) {
                    str3 = ProfileManager.VERSION;
                } else {
                    str3 = "2";
                }
                linkedHashMap.put(Scene.SCENE_SERVICE, str3);
                linkedHashMap.put("conversation_short_id", String.valueOf(conversationLJII.getConversationShortId()));
                C1854680yFr.LIZ.LIZIZ(0, linkedHashMap);
                return;
            }
        }
        DuxToast.showText(getItemView().getContext(), R.string.__res_0x7f1142c5);
        IMLog.i("端上获取不到relationId，拦截点击事件");
    }

    public final void setUid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.uid = str;
    }

    @Override // com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.celllogic.BaseIncentiveInviteCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onSetClickListener(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onSetClickListener(parent);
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

    private final void bindInvitingCard(C1855830yHi c1855830yHi) {
        IMUser singleChatFromUser;
        SessionInfo mSessionInfo = getMSessionInfo();
        if (mSessionInfo != null) {
            singleChatFromUser = mSessionInfo.getSingleChatFromUser();
        } else {
            singleChatFromUser = null;
        }
        if (c1855830yHi.LJ) {
            bindNoQuoteMe();
            return;
        }
        if (c1855830yHi.LJFF) {
            bindNoQuoteOther();
        } else if (singleChatFromUser != null && singleChatFromUser.getFollowStatus() != 2) {
            bindNeedFollow();
        } else {
            bindEstablished();
        }
    }

    private final void bindFinalStatus(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode != 49) {
            if (iHashCode != 50) {
                if (iHashCode != 53) {
                    if (iHashCode == 54 && str.equals("6")) {
                        bindExit();
                        return;
                    }
                } else if (str.equals("5")) {
                    bindTimeOut();
                    return;
                }
            } else if (str.equals("2")) {
                bindTimeOut();
                return;
            }
        } else if (str.equals(ProfileManager.VERSION)) {
            bindEstablished();
            return;
        }
        bindExit();
    }

    @Override // com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.celllogic.BaseIncentiveInviteCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        View contentView = getMHolderContext().getContentView();
        if (contentView == null) {
            contentView = getItemView();
        }
        setValidCardView(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id._3_w_res_0x7f0ac454));
        this.leftAvatarImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.onc);
        this.rightAvatarImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.v_g_res_0x7f0a918d);
        setTitle((DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.a2s));
        setSubTitle((DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.a2r));
        setSubTitleArrow(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id._34__res_0x7f0ac348));
        setApplyState((DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.a2q));
        setInvalidTv((DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.l6f));
        setRivSpringBg((RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.v_4_res_0x7f0a9222));
    }

    @Override // com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.celllogic.BaseIncentiveInviteCellUI
    public void onSubTitleClick(String schema) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(schema, "schema");
        mobOnShowOrClick(false, this.cardStatus, null, "open_chat_panel");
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
        Uri.Builder builderBuildUpon = Uri.parse(schema).buildUpon();
        C1855830yHi c1855830yHi = this.currentRelationInfo;
        String str3 = "";
        if (c1855830yHi == null || (str = c1855830yHi.LIZIZ) == null) {
            str = "";
        }
        builderBuildUpon.appendQueryParameter("relation_id", str);
        if (conversationLJII.isSingleChat()) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "2";
        }
        builderBuildUpon.appendQueryParameter(Scene.SCENE_SERVICE, str2);
        builderBuildUpon.appendQueryParameter("conversation_short_id", String.valueOf(conversationLJII.getConversationShortId()));
        builderBuildUpon.appendQueryParameter("current_uid", C0FQE.LIZ());
        String strLJII = C11A6.LJII(conversationLJII);
        if (strLJII != null) {
            str3 = strLJII;
        }
        builderBuildUpon.appendQueryParameter("opposite_uid", str3);
        builderBuildUpon.appendQueryParameter("skip_app_hot", "true");
        builderBuildUpon.appendQueryParameter("device_platform", "android");
        builderBuildUpon.appendQueryParameter("server_time", String.valueOf(TimeUtils.getServerTimeMillis()));
        C1726060uuP.LIZIZ(builderBuildUpon.build().toString(), "jump_to_incentive_chat");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void updateByRelationData(C1855830yHi c1855830yHi) {
        C1855830yHi value;
        String str;
        Integer numValueOf;
        IncentiveContent incentiveContent;
        Long relationId;
        MutableLiveData<C1855830yHi> mutableLiveData;
        String string = null;
        if (c1855830yHi == null) {
            IncentiveChatServiceLogic incentiveService = getIncentiveService();
            if (incentiveService != null && (mutableLiveData = incentiveService.f) != null) {
                value = mutableLiveData.getValue();
            } else {
                value = null;
            }
        } else {
            value = c1855830yHi;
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
        if (value != null) {
            String str2 = value.LIZIZ;
            if (str2 != null) {
                C0MM5 c0mm5 = this.itemData;
                if (c0mm5 != null && (incentiveContent = (IncentiveContent) c0mm5.LIZIZ) != null && (relationId = incentiveContent.getRelationId()) != null) {
                    string = relationId.toString();
                }
                if (!Intrinsics.areEqual(str2, string)) {
                    bindExit();
                    return;
                }
            }
            if (value != null && (numValueOf = Integer.valueOf(value.LIZ)) != null) {
                if (numValueOf.intValue() == 2) {
                    bindEstablished();
                    return;
                }
                if (numValueOf.intValue() == 1) {
                    bindInvitingCard(value);
                    return;
                }
                if (numValueOf.intValue() == 4) {
                    bindExit();
                    updateCardFinalStatus("6");
                    return;
                } else if (numValueOf.intValue() == 3 || numValueOf.intValue() == 5) {
                    bindTimeOut();
                    updateCardFinalStatus("2");
                    return;
                }
            }
        }
        bindEstablished();
    }

    private final void checkAndMobShow(String str, String str2) {
        if (!Intrinsics.areEqual(this.cardStatus, str)) {
            mobOnShowOrClick(true, str, str2, "rule_introduction");
        }
    }

    @Override // com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.celllogic.BaseIncentiveInviteCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d196b, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.celllogic.BaseIncentiveInviteCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((IncentiveChatPrivateReceiveState) c05i4, i, (List<? extends Object>) list);
    }

    @Override // com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.celllogic.BaseIncentiveInviteCellUI
    public /* bridge */ /* synthetic */ void onBindState(BaseIncentiveInviteState baseIncentiveInviteState, int i, List list) {
        onBindState((IncentiveChatPrivateReceiveState) baseIncentiveInviteState, i, (List<? extends Object>) list);
    }

    private final void bindAvatar(SimpleDraweeView simpleDraweeView, String str, String str2) {
        C0FF8 c0ff8 = new C0FF8();
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LIZ = str;
        userRequestParam.LIZIZ = str2;
        UserRequestParam userRequestParam2 = c0ff8.LIZ;
        userRequestParam2.LJ = "IncentiveChatInviteViewHolder-bindAvatar";
        IMUserRepository.LJIILJJIL(userRequestParam2, new ALambdaS897S0100000_13(simpleDraweeView, 471));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onBindState(IncentiveChatPrivateReceiveState state, int i, List<? extends Object> payloads) {
        C0MXR<?> c0mxr;
        C0MM5 c0mm5;
        MutableLiveData<C1855830yHi> mutableLiveData;
        IncentiveChatServiceLogic incentiveService;
        MutableLiveData<C1855830yHi> mutableLiveData2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.onBindState((IncentiveChatPrivateReceiveCellUI) state, i, payloads);
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        C1855830yHi value = null;
        if (cellInteractLIZ != null) {
            c0mxr = cellInteractLIZ.b;
        } else {
            c0mxr = null;
        }
        if (c0mxr instanceof C0MM5) {
            c0mm5 = (C0MM5) c0mxr;
        } else {
            c0mm5 = null;
        }
        this.itemData = c0mm5;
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
        bindCover();
        DuxTextView applyState = getApplyState();
        if (applyState != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(applyState, new ACListenerS16S0200000_2(applyState, this, 683));
        }
        Context context = getItemView().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        LifecycleOwner lifecycleOwner = (LifecycleOwner) RipsDslKt.getRipsValue(context, LifecycleOwner.class, null, RipsScene.ChatRoom);
        if (lifecycleOwner != null && (incentiveService = getIncentiveService()) != null && (mutableLiveData2 = incentiveService.f) != null) {
            mutableLiveData2.observe(lifecycleOwner, this.observer);
        }
        IncentiveChatServiceLogic incentiveService2 = getIncentiveService();
        if (incentiveService2 != null && (mutableLiveData = incentiveService2.f) != null) {
            value = mutableLiveData.getValue();
        }
        updateByRelationData(value);
        bindSpringBg();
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
            C1854550yFe.LJLIIIL("accept", toUserId2, toUserId, status, str5, zAreEqual, !Intrinsics.areEqual(string2, str4));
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
        C1854550yFe.LJLI("accept", zAreEqual2, !Intrinsics.areEqual(string, str4), toUserId2, toUserId, status, str6, location);
    }
}
