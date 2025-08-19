package com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.celllogic;

import X.C05I4;
import X.C0FF8;
import X.C0FQE;
import X.C0MM7;
import X.C0MXR;
import X.C1736770vBg;
import X.C1746200vQt;
import X.C1750870vYQ;
import X.C1849320y7D;
import X.C1855180yGf;
import X.C1855400yH1;
import X.C1855830yHi;
import X.C2384051IEe;
import X.C2396841IlT;
import X.C2396861IlV;
import X.InterfaceC1866720yZH;
import Y.ACListenerS48S0200000_36;
import Y.AObserverS279S0100000_53;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.IncentiveChatServiceLogic;
import com.ss.android.ugc.aweme.im.incentive_chat.api.settings.IncentiveChatEntranceSetting;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.settings.IMIncentiveCardSettings;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.IncentiveReceiveCardStatus;
import com.ss.android.ugc.aweme.im.sdk.chat.model.IncentiveContent;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.RelationIdentity;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS161S1100000_36;
import kotlin.jvm.internal.ALambdaS884S0100000_53;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes50.dex */
public final class IncentiveChatGroupReceiveCellUI extends BaseIncentiveInviteCellUI<IncentiveChatGroupReceiveState> {
    public static final C2396841IlT Companion = new Object() { // from class: X.1IlT
    };
    public IncentiveContent content;
    public Message currentMessage;
    public C1855830yHi currentRelationInfo;
    public Disposable disposable;
    public boolean isSelfMessage;
    public C0MM7 itemData;
    public RemoteImageView leftAvatarImageView;
    public RemoteImageView rightAvatarImageView;
    public String userPerspective = "";
    public final Lazy incentiveService$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS884S0100000_53(this, 45));
    public IncentiveReceiveCardStatus currentCardStatus = IncentiveReceiveCardStatus.DEFAULT;
    public Observer<C1855830yHi> observer = new AObserverS279S0100000_53(this, 2);
    public String cardStatus = "";
    public String expiredReason = "";
    public boolean isFirstBind = true;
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

    private final C0MM7 getItem() {
        C0MXR<?> c0mxr;
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            c0mxr = cellInteractLIZ.b;
        } else {
            c0mxr = null;
        }
        Intrinsics.checkNotNull(c0mxr, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.IncentiveChatGroupReceiveData");
        return (C0MM7) c0mxr;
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

    private final void bindCanAccept() {
        this.currentCardStatus = IncentiveReceiveCardStatus.ACCEPT;
        C2396861IlV c2396861IlV = IMIncentiveCardSettings.LIZ;
        IncentiveContent incentiveContent = this.content;
        C2396861IlV groupIncentiveCardConfig = null;
        if ((incentiveContent instanceof IncentiveContent) && incentiveContent != null) {
            groupIncentiveCardConfig = incentiveContent.getGroupIncentiveCardConfig();
        }
        C2384051IEe c2384051IEeLIZIZ = IMIncentiveCardSettings.LIZIZ(groupIncentiveCardConfig);
        bindTitle(c2384051IEeLIZIZ.LIZJ());
        DuxTextView subTitle = getSubTitle();
        if (subTitle != null) {
            subTitle.setText(c2384051IEeLIZIZ.LIZIZ());
        }
        DuxTextView applyState = getApplyState();
        if (applyState != null) {
            applyState.setText(c2384051IEeLIZIZ.LIZ());
        }
        DuxTextView applyState2 = getApplyState();
        if (applyState2 != null) {
            applyState2.setTextColor(-1);
        }
        DuxTextView applyState3 = getApplyState();
        if (applyState3 != null) {
            applyState3.setBackgroundResource(R.drawable.im_incentive_chat_card_state_bg);
        }
        DuxTextView applyState4 = getApplyState();
        if (applyState4 != null) {
            applyState4.setEnabled(true);
        }
    }

    private final void bindDefaultCard() {
        C2396861IlV c2396861IlV = IMIncentiveCardSettings.LIZ;
        IncentiveContent incentiveContent = this.content;
        C2396861IlV groupIncentiveCardConfig = null;
        if ((incentiveContent instanceof IncentiveContent) && incentiveContent != null) {
            groupIncentiveCardConfig = incentiveContent.getGroupIncentiveCardConfig();
        }
        C2384051IEe c2384051IEeLIZLLL = IMIncentiveCardSettings.LIZLLL(groupIncentiveCardConfig);
        DuxTextView title = getTitle();
        if (title != null) {
            title.setText(c2384051IEeLIZLLL.LIZJ());
        }
        DuxTextView subTitle = getSubTitle();
        if (subTitle != null) {
            subTitle.setText(c2384051IEeLIZLLL.LIZIZ());
        }
        DuxTextView applyState = getApplyState();
        if (applyState != null) {
            applyState.setText(c2384051IEeLIZLLL.LIZ());
        }
        DuxTextView applyState2 = getApplyState();
        if (applyState2 != null) {
            applyState2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getItemView().getContext(), R.color.__res_0x7f060187));
        }
        DuxTextView applyState3 = getApplyState();
        if (applyState3 != null) {
            applyState3.setBackgroundResource(R.drawable.im_incentive_chat_card_state_bg_white);
        }
        DuxTextView applyState4 = getApplyState();
        if (applyState4 != null) {
            applyState4.setEnabled(false);
        }
    }

    private final void bindExit() {
        this.currentCardStatus = IncentiveReceiveCardStatus.EXIT;
        C2396861IlV c2396861IlV = IMIncentiveCardSettings.LIZ;
        IncentiveContent incentiveContent = this.content;
        C2396861IlV groupIncentiveCardConfig = null;
        if ((incentiveContent instanceof IncentiveContent) && incentiveContent != null) {
            groupIncentiveCardConfig = incentiveContent.getGroupIncentiveCardConfig();
        }
        C2384051IEe c2384051IEeLJFF = IMIncentiveCardSettings.LJFF(groupIncentiveCardConfig);
        DuxTextView title = getTitle();
        if (title != null) {
            title.setText(c2384051IEeLJFF.LIZJ());
        }
        DuxTextView subTitle = getSubTitle();
        if (subTitle != null) {
            subTitle.setText(c2384051IEeLJFF.LIZIZ());
        }
        DuxTextView applyState = getApplyState();
        if (applyState != null) {
            applyState.setText(c2384051IEeLJFF.LIZ());
        }
        DuxTextView applyState2 = getApplyState();
        if (applyState2 != null) {
            applyState2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getItemView().getContext(), R.color.__res_0x7f060187));
        }
        DuxTextView applyState3 = getApplyState();
        if (applyState3 != null) {
            applyState3.setBackgroundResource(R.drawable.im_incentive_chat_card_state_bg_white);
        }
        DuxTextView applyState4 = getApplyState();
        if (applyState4 != null) {
            applyState4.setEnabled(false);
        }
    }

    private final void bindFallback() {
        this.currentCardStatus = IncentiveReceiveCardStatus.FALLBACK;
        C2396861IlV c2396861IlV = IMIncentiveCardSettings.LIZ;
        IncentiveContent incentiveContent = this.content;
        C2396861IlV groupIncentiveCardConfig = null;
        if ((incentiveContent instanceof IncentiveContent) && incentiveContent != null) {
            groupIncentiveCardConfig = incentiveContent.getGroupIncentiveCardConfig();
        }
        C2384051IEe c2384051IEeLJIIJ = IMIncentiveCardSettings.LJIIJ(groupIncentiveCardConfig);
        DuxTextView title = getTitle();
        if (title != null) {
            title.setText(c2384051IEeLJIIJ.LIZJ());
        }
        DuxTextView subTitle = getSubTitle();
        if (subTitle != null) {
            subTitle.setText(c2384051IEeLJIIJ.LIZIZ());
        }
        DuxTextView applyState = getApplyState();
        if (applyState != null) {
            applyState.setText(c2384051IEeLJIIJ.LIZ());
        }
        DuxTextView applyState2 = getApplyState();
        if (applyState2 != null) {
            applyState2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getItemView().getContext(), R.color.__res_0x7f060187));
        }
        DuxTextView applyState3 = getApplyState();
        if (applyState3 != null) {
            applyState3.setBackgroundResource(R.drawable.im_incentive_chat_card_state_bg_white);
        }
        DuxTextView applyState4 = getApplyState();
        if (applyState4 != null) {
            applyState4.setEnabled(false);
        }
    }

    private final void bindRule() {
        this.currentCardStatus = IncentiveReceiveCardStatus.RULE;
        C2396861IlV c2396861IlV = IMIncentiveCardSettings.LIZ;
        IncentiveContent incentiveContent = this.content;
        C2396861IlV groupIncentiveCardConfig = null;
        if ((incentiveContent instanceof IncentiveContent) && incentiveContent != null) {
            groupIncentiveCardConfig = incentiveContent.getGroupIncentiveCardConfig();
        }
        C2384051IEe c2384051IEeLJIIJJI = IMIncentiveCardSettings.LJIIJJI(groupIncentiveCardConfig);
        bindTitle(c2384051IEeLJIIJJI.LIZJ());
        DuxTextView subTitle = getSubTitle();
        if (subTitle != null) {
            subTitle.setText(c2384051IEeLJIIJJI.LIZIZ());
        }
        DuxTextView applyState = getApplyState();
        if (applyState != null) {
            applyState.setText(c2384051IEeLJIIJJI.LIZ());
        }
        DuxTextView applyState2 = getApplyState();
        if (applyState2 != null) {
            applyState2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getItemView().getContext(), R.color.TextPrimary));
        }
        DuxTextView applyState3 = getApplyState();
        if (applyState3 != null) {
            applyState3.setBackgroundResource(R.drawable.im_incentive_chat_card_state_bg_white);
        }
        DuxTextView applyState4 = getApplyState();
        if (applyState4 != null) {
            applyState4.setEnabled(true);
        }
    }

    private final void bindSelfAccept() {
        this.currentCardStatus = IncentiveReceiveCardStatus.SELF_ACCEPT;
        C2396861IlV c2396861IlV = IMIncentiveCardSettings.LIZ;
        IncentiveContent incentiveContent = this.content;
        C2396861IlV groupIncentiveCardConfig = null;
        if ((incentiveContent instanceof IncentiveContent) && incentiveContent != null) {
            groupIncentiveCardConfig = incentiveContent.getGroupIncentiveCardConfig();
        }
        C2384051IEe c2384051IEeLJIIIIZZ = IMIncentiveCardSettings.LJIIIIZZ(groupIncentiveCardConfig);
        DuxTextView title = getTitle();
        if (title != null) {
            title.setText(c2384051IEeLJIIIIZZ.LIZJ());
        }
        DuxTextView subTitle = getSubTitle();
        if (subTitle != null) {
            subTitle.setText(c2384051IEeLJIIIIZZ.LIZIZ());
        }
        DuxTextView applyState = getApplyState();
        if (applyState != null) {
            applyState.setText(c2384051IEeLJIIIIZZ.LIZ());
        }
        DuxTextView applyState2 = getApplyState();
        if (applyState2 != null) {
            applyState2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getItemView().getContext(), R.color.__res_0x7f060187));
        }
        DuxTextView applyState3 = getApplyState();
        if (applyState3 != null) {
            applyState3.setBackgroundResource(R.drawable.im_incentive_chat_card_state_bg_white);
        }
        DuxTextView applyState4 = getApplyState();
        if (applyState4 != null) {
            applyState4.setEnabled(true);
        }
    }

    private final void bindSelfNoQuota() {
        this.currentCardStatus = IncentiveReceiveCardStatus.SELF_NO_QUOTA;
        C2396861IlV c2396861IlV = IMIncentiveCardSettings.LIZ;
        IncentiveContent incentiveContent = this.content;
        C2396861IlV groupIncentiveCardConfig = null;
        if ((incentiveContent instanceof IncentiveContent) && incentiveContent != null) {
            groupIncentiveCardConfig = incentiveContent.getGroupIncentiveCardConfig();
        }
        C2384051IEe c2384051IEeLJIILIIL = IMIncentiveCardSettings.LJIILIIL(groupIncentiveCardConfig);
        bindTitle(c2384051IEeLJIILIIL.LIZJ());
        DuxTextView subTitle = getSubTitle();
        if (subTitle != null) {
            subTitle.setText(c2384051IEeLJIILIIL.LIZIZ());
        }
        DuxTextView applyState = getApplyState();
        if (applyState != null) {
            applyState.setText(c2384051IEeLJIILIIL.LIZ());
        }
        DuxTextView applyState2 = getApplyState();
        if (applyState2 != null) {
            applyState2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getItemView().getContext(), R.color.__res_0x7f060187));
        }
        DuxTextView applyState3 = getApplyState();
        if (applyState3 != null) {
            applyState3.setBackgroundResource(R.drawable.im_incentive_chat_card_state_bg_white);
        }
        DuxTextView applyState4 = getApplyState();
        if (applyState4 != null) {
            applyState4.setEnabled(false);
        }
    }

    private final void bindTimeOut() {
        this.currentCardStatus = IncentiveReceiveCardStatus.INVALID;
        C2396861IlV c2396861IlV = IMIncentiveCardSettings.LIZ;
        IncentiveContent incentiveContent = this.content;
        C2396861IlV groupIncentiveCardConfig = null;
        if ((incentiveContent instanceof IncentiveContent) && incentiveContent != null) {
            groupIncentiveCardConfig = incentiveContent.getGroupIncentiveCardConfig();
        }
        C2384051IEe c2384051IEeLJIILJJIL = IMIncentiveCardSettings.LJIILJJIL(groupIncentiveCardConfig);
        DuxTextView title = getTitle();
        if (title != null) {
            title.setText(c2384051IEeLJIILJJIL.LIZJ());
        }
        DuxTextView subTitle = getSubTitle();
        if (subTitle != null) {
            subTitle.setText(c2384051IEeLJIILJJIL.LIZIZ());
        }
        DuxTextView applyState = getApplyState();
        if (applyState != null) {
            applyState.setText(c2384051IEeLJIILJJIL.LIZ());
        }
        DuxTextView applyState2 = getApplyState();
        if (applyState2 != null) {
            applyState2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getItemView().getContext(), R.color.__res_0x7f060187));
        }
        DuxTextView applyState3 = getApplyState();
        if (applyState3 != null) {
            applyState3.setBackgroundResource(R.drawable.im_incentive_chat_card_state_bg_white);
        }
        DuxTextView applyState4 = getApplyState();
        if (applyState4 != null) {
            applyState4.setEnabled(false);
        }
    }

    private final void calcuPerspective() {
        String str;
        C1855830yHi c1855830yHi = this.currentRelationInfo;
        ArrayList arrayList = null;
        if (c1855830yHi != null) {
            str = c1855830yHi.LJI;
            List<RelationIdentity> list = c1855830yHi.LJIIIIZZ;
            if (list != null) {
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((RelationIdentity) it.next()).getIdentityId());
                }
            }
        } else {
            str = null;
        }
        String strLIZ = C0FQE.LIZ();
        if (Intrinsics.areEqual(str, strLIZ)) {
            this.userPerspective = "inviter";
        } else if (arrayList != null && arrayList.contains(strLIZ)) {
            this.userPerspective = "receiver";
        } else {
            this.userPerspective = "other";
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
            if (!c1750870vYQ.LIZIZ(true) && c1855180yGf != null && c1855180yGf.LJI() != 0) {
                DmtTextView invalidTv2 = getInvalidTv();
                if (invalidTv2 != null) {
                    invalidTv2.setVisibility(8);
                }
                View validCardView2 = getValidCardView();
                if (validCardView2 != null) {
                    validCardView2.setVisibility(0);
                }
                updateNightMode();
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

    @Override // com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.celllogic.BaseIncentiveInviteCellUI
    public void handleFallback(String status) {
        Intrinsics.checkNotNullParameter(status, "status");
        super.handleFallback(status);
        bindFallback();
        updateCardFinalStatus("2147483647");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void checkAndMobShow(String str) {
        String string;
        String str2;
        IncentiveContent incentiveContent;
        Long relationId;
        if (!Intrinsics.areEqual(this.cardStatus, str)) {
            C0MM7 c0mm7 = this.itemData;
            Message message = null;
            if (c0mm7 != null && (incentiveContent = (IncentiveContent) c0mm7.LIZIZ) != null && (relationId = incentiveContent.getRelationId()) != null) {
                string = relationId.toString();
            } else {
                string = null;
            }
            C1855830yHi c1855830yHi = this.currentRelationInfo;
            if (c1855830yHi != null) {
                str2 = c1855830yHi.LIZIZ;
            } else {
                str2 = null;
            }
            boolean zAreEqual = Intrinsics.areEqual(string, str2);
            Message message2 = this.currentMessage;
            if (message2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
            } else {
                message = message2;
            }
            logGroupIncentiveCardShow(zAreEqual, message.getConversationId(), str);
        }
    }

    public final String checkLength(String str) {
        if (str == null) {
            return "";
        }
        if (str.length() > 5) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append((Object) str.subSequence(0, 4));
            sb.append("...");
            return StringBuilderCache.release(sb);
        }
        return str;
    }

    private final void bindCover(String str) {
        String uid;
        String secUid;
        List<C1746200vQt> listLJIIJJI;
        C1746200vQt c1746200vQt;
        this.isFirstBind = false;
        C0MM7 c0mm7 = this.itemData;
        if (c0mm7 != null && (listLJIIJJI = c0mm7.LJIIJJI()) != null && (c1746200vQt = (C1746200vQt) CollectionsKt___CollectionsKt.getOrNull(listLJIIJJI, 0)) != null) {
            ImFrescoHelper.LJIIIZ(c1746200vQt, this.rightAvatarImageView, null, null, null, false);
        } else {
            RemoteImageView remoteImageView = this.rightAvatarImageView;
            IMUser mMine = getMMine();
            if (mMine != null) {
                uid = mMine.getUid();
            } else {
                uid = null;
            }
            IMUser mMine2 = getMMine();
            if (mMine2 != null) {
                secUid = mMine2.getSecUid();
            } else {
                secUid = null;
            }
            bindAvatar(remoteImageView, uid, secUid);
        }
        bindAvatar(this.leftAvatarImageView, str, null);
    }

    private final void bindFinalStatus(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode != -359771092) {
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
        } else if (str.equals("2147483647")) {
            bindFallback();
            return;
        }
        bindTimeOut();
    }

    private final void bindTitle(String str) {
        Message message;
        String conversationId;
        Message message2 = this.currentMessage;
        if (message2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
            message2 = null;
        }
        long sender = message2.getSender();
        C0MM7 c0mm7 = this.itemData;
        if (c0mm7 != null && (message = c0mm7.LIZ) != null && (conversationId = message.getConversationId()) != null) {
            try {
                GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
                GroupMemberManager.LJIILL(sender, new ALambdaS161S1100000_36(this, str, 13), conversationId, "incentive_receive_card");
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.incentive_chat.im.vie.celllogic.IncentiveChatGroupReceiveCellUI", "bitit", "java/lang/Exception", ProfileManager.VERSION);
                DuxTextView title = getTitle();
                if (title != null) {
                    title.setText(str);
                    return;
                }
                return;
            }
        }
        DuxTextView title2 = getTitle();
        if (title2 != null) {
            title2.setText(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.celllogic.BaseIncentiveInviteCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        View contentView = getMHolderContext().getContentView();
        if (contentView == null) {
            contentView = getItemView();
        }
        this.leftAvatarImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.onc);
        this.rightAvatarImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.v_g_res_0x7f0a918d);
        setTitle((DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.a2s));
        setSubTitle((DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.a2r));
        setApplyState((DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.a2q));
        setValidCardView(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id._3_w_res_0x7f0ac454));
        setInvalidTv((DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.l6f));
        setRivSpringBg((RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.v_4_res_0x7f0a9222));
    }

    private final void bindXParticipant(int i) {
        DuxTextView applyState;
        String str;
        this.currentCardStatus = IncentiveReceiveCardStatus.X_ACCEPT;
        C2396861IlV c2396861IlV = IMIncentiveCardSettings.LIZ;
        IncentiveContent incentiveContent = this.content;
        C2396861IlV groupIncentiveCardConfig = null;
        if ((incentiveContent instanceof IncentiveContent) && incentiveContent != null) {
            groupIncentiveCardConfig = incentiveContent.getGroupIncentiveCardConfig();
        }
        C2384051IEe c2384051IEeLJIJI = IMIncentiveCardSettings.LJIJI(groupIncentiveCardConfig);
        bindTitle(c2384051IEeLJIJI.LIZJ());
        DuxTextView subTitle = getSubTitle();
        if (subTitle != null) {
            subTitle.setText(c2384051IEeLJIJI.LIZIZ());
        }
        String strLIZ = c2384051IEeLJIJI.LIZ();
        if (strLIZ != null && (applyState = getApplyState()) != null) {
            try {
                str = String.format(strLIZ, Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.incentive_chat.im.vie.celllogic.IncentiveChatGroupReceiveCellUI", "bixpar28", "java/lang/Exception", ProfileManager.VERSION);
                str = "已接受";
            }
            applyState.setText(str);
        }
        DuxTextView applyState2 = getApplyState();
        if (applyState2 != null) {
            applyState2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getItemView().getContext(), R.color.__res_0x7f060187));
        }
        DuxTextView applyState3 = getApplyState();
        if (applyState3 != null) {
            applyState3.setBackgroundResource(R.drawable.im_incentive_chat_card_state_bg_white);
        }
        DuxTextView applyState4 = getApplyState();
        if (applyState4 != null) {
            applyState4.setEnabled(false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateByRelationData(X.C1855830yHi r11) {
        /*
            Method dump skipped, instructions count: 346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.celllogic.IncentiveChatGroupReceiveCellUI.updateByRelationData(X.0yHi):void");
    }

    @Override // com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.celllogic.BaseIncentiveInviteCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1969, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.celllogic.BaseIncentiveInviteCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((IncentiveChatGroupReceiveState) c05i4, i, (List<? extends Object>) list);
    }

    @Override // com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.celllogic.BaseIncentiveInviteCellUI
    public /* bridge */ /* synthetic */ void onBindState(BaseIncentiveInviteState baseIncentiveInviteState, int i, List list) {
        onBindState((IncentiveChatGroupReceiveState) baseIncentiveInviteState, i, (List<? extends Object>) list);
    }

    private final void bindAvatar(SimpleDraweeView simpleDraweeView, String str, String str2) {
        C0FF8 c0ff8 = new C0FF8();
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LIZ = str;
        userRequestParam.LIZIZ = str2;
        UserRequestParam userRequestParam2 = c0ff8.LIZ;
        userRequestParam2.LJ = "IncentiveChatInviteViewHolder-bindAvatar";
        IMUserRepository.LJIILJJIL(userRequestParam2, new ALambdaS897S0100000_13(simpleDraweeView, 470));
    }

    private final void logGroupIncentiveCardShow(boolean z, String str, String str2) {
        String str3;
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        InterfaceC1866720yZH mobEvent = platformAbility.getMobEvent();
        C1849320y7D c1849320y7DLJI = platformAbility.getMobEvent().LJI();
        c1849320y7DLJI.LJJIFFI("enter_from", "group_chat");
        c1849320y7DLJI.LJJIFFI("conversation_id", str);
        c1849320y7DLJI.LJJIFFI("card_type", "accept");
        c1849320y7DLJI.LJJIFFI("card_status", str2);
        c1849320y7DLJI.LJJIFFI("invalid_reason", this.expiredReason);
        c1849320y7DLJI.LJJIFFI("user_perspective", this.userPerspective);
        if (z) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        c1849320y7DLJI.LJJIFFI("is_relation_exit", str3);
        mobEvent.onEventV3("invite_chat_group_card_show", c1849320y7DLJI.builder());
    }

    public final void logGroupIncentiveCardClick(boolean z, String str, String str2) {
        String str3;
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        InterfaceC1866720yZH mobEvent = platformAbility.getMobEvent();
        C1849320y7D c1849320y7DLJI = platformAbility.getMobEvent().LJI();
        c1849320y7DLJI.LJJIFFI("enter_from", "group_chat");
        c1849320y7DLJI.LJJIFFI("conversation_id", str);
        c1849320y7DLJI.LJJIFFI("card_type", "accept");
        c1849320y7DLJI.LJJIFFI("card_status", this.cardStatus);
        c1849320y7DLJI.LJJIFFI("click_location", str2);
        c1849320y7DLJI.LJJIFFI("invalid_reason", this.expiredReason);
        c1849320y7DLJI.LJJIFFI("user_perspective", this.userPerspective);
        if (z) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        c1849320y7DLJI.LJJIFFI("is_relation_exit", str3);
        mobEvent.onEventV3("invite_chat_group_card_click", c1849320y7DLJI.builder());
    }

    public void onBindState(IncentiveChatGroupReceiveState state, int i, List<? extends Object> payloads) {
        C0MXR<?> c0mxr;
        C0MM7 c0mm7;
        MutableLiveData<C1855830yHi> mutableLiveData;
        String str;
        IncentiveChatServiceLogic incentiveService;
        MutableLiveData<C1855830yHi> mutableLiveData2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.onBindState((IncentiveChatGroupReceiveCellUI) state, i, payloads);
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        C1855830yHi value = null;
        if (cellInteractLIZ != null) {
            c0mxr = cellInteractLIZ.b;
        } else {
            c0mxr = null;
        }
        if (c0mxr instanceof C0MM7) {
            c0mm7 = (C0MM7) c0mxr;
        } else {
            c0mm7 = null;
        }
        this.itemData = c0mm7;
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
        if (getItem().LIZIZ == 0) {
            return;
        }
        Context context = getItemView().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        LifecycleOwner lifecycleOwner = (LifecycleOwner) RipsDslKt.getRipsValue(context, LifecycleOwner.class, null, RipsScene.ChatRoom);
        if (lifecycleOwner != null && (incentiveService = getIncentiveService()) != null && (mutableLiveData2 = incentiveService.f) != null) {
            mutableLiveData2.observe(lifecycleOwner, this.observer);
        }
        Message message4 = this.currentMessage;
        if (message4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
            message4 = null;
        }
        Map<String, String> localExt = message4.getLocalExt();
        if (localExt != null && (str = localExt.get("card_invite_uid")) != null) {
            this.isFirstBind = false;
            bindCover(str);
        }
        IncentiveChatServiceLogic incentiveService2 = getIncentiveService();
        if (incentiveService2 != null && (mutableLiveData = incentiveService2.f) != null) {
            value = mutableLiveData.getValue();
        }
        updateByRelationData(value);
        bindSpringBg();
        DuxTextView applyState = getApplyState();
        if (applyState != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(applyState, new ACListenerS48S0200000_36(applyState, this, 13));
        }
    }
}
