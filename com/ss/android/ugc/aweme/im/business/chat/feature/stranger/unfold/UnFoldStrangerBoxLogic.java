package com.ss.android.ugc.aweme.im.business.chat.feature.stranger.unfold;

import X.C0FQE;
import X.C1710510uVK;
import X.C1711300uWb;
import X.C1720170uku;
import X.C1723450uqC;
import X.C1750190vXK;
import X.C1849320y7D;
import X.C1866710yZG;
import Y.AConsumerS121S0100000_34;
import android.content.Context;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ConversationInfoServiceLogic;
import com.ss.android.ugc.aweme.im.compatible.CommonNetApiUtil;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.profile.model.CommercePermissionStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.model.UserCertInfo;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.PriorityLogic;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class UnFoldStrangerBoxLogic extends PriorityLogic<C1711300uWb> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty conversationInfoServiceLogic$delegate;
    public Observer<C1710510uVK> conversationUpdateLiveData;
    public final SessionInfo currentSessionInfo;
    public final SessionInfo mSessionInfo;

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onResume() {
        super.onResume();
        requstShowOrHide();
    }

    private final ConversationInfoServiceLogic getConversationInfoServiceLogic() {
        return (ConversationInfoServiceLogic) this.conversationInfoServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final void requstShowOrHide() {
        if (shouldShow()) {
            requestToShow();
        } else {
            requestToHide();
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public void performHide() {
        postState(AFLambdaS392S0000000_34.get$arr$(114));
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public void performShow() {
        postState(AFLambdaS392S0000000_34.get$arr$(115));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(UnFoldStrangerBoxLogic.class, "conversationInfoServiceLogic", "getConversationInfoServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ConversationInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    private final boolean isInStrangerBox() {
        String conversationId;
        Conversation conversationLJII;
        SessionInfo sessionInfo = this.currentSessionInfo;
        if ((sessionInfo instanceof SingleSessionInfo) && sessionInfo != null && (conversationId = sessionInfo.getConversationId()) != null && (conversationLJII = C1723450uqC.LIZ().LJII(conversationId)) != null) {
            return ConversationExtKt.LLJJIJI(conversationLJII);
        }
        return false;
    }

    private final boolean isMeetShowTime() {
        String singleChatFromUserId;
        IMKevaConfig.Companion.getClass();
        IMKevaConfig iMKevaConfigLIZ = C1750190vXK.LIZ();
        SessionInfo sessionInfo = this.currentSessionInfo;
        if (sessionInfo != null) {
            singleChatFromUserId = sessionInfo.getSingleChatFromUserId();
        } else {
            singleChatFromUserId = null;
        }
        if (System.currentTimeMillis() - iMKevaConfigLIZ.getUnfoldStrangerTopbarLastShowTime(singleChatFromUserId) > C1720170uku.LIZJ * 1000 * 60 * 60 * 24) {
            return true;
        }
        return false;
    }

    public final void clickClose() {
        String singleChatFromUserId;
        requestToHide();
        mob("close");
        SessionInfo sessionInfo = this.currentSessionInfo;
        if (sessionInfo != null && (singleChatFromUserId = sessionInfo.getSingleChatFromUserId()) != null) {
            IMKevaConfig.Companion.getClass();
            C1750190vXK.LIZ().setUnfoldStrangerTopbarLastShowTime(singleChatFromUserId, System.currentTimeMillis());
        }
    }

    public final void clickUnfold() {
        String conversationId;
        Conversation conversationLJII;
        SessionInfo sessionInfo = this.currentSessionInfo;
        if (!(sessionInfo instanceof SingleSessionInfo) || sessionInfo == null || (conversationId = sessionInfo.getConversationId()) == null || (conversationLJII = C1723450uqC.LIZ().LJII(conversationId)) == null || CommonNetApiUtil.LIZ.getUnfoldConversation(conversationLJII.getConversationShortId()).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS121S0100000_34(new ALambdaS918S0100000_34(this, 439), 40), new AConsumerS121S0100000_34(new ALambdaS918S0100000_34(this, 440), 40)) == null) {
            IMLog2.LIZJ(IMModuleTag.TOP_ONLINE, "UnFoldStrangerBox click conversation not found");
            UIUtils.displayToast((Context) getInjectionAware().get(Context.class, null), R.string.__res_0x7f114c59);
        }
        mob("unfold");
    }

    private final boolean shouldShow() {
        CommercePermissionStruct commercePermission;
        List<Long> roleIds;
        boolean z;
        String enterpriseVerifyReason;
        boolean z2;
        UserCertInfo certInfo;
        Integer numIsBizAccount;
        Integer numIsBizAccount2;
        User userLIZIZ = C0FQE.LIZIZ();
        UserCertInfo accountCertInfoStruct = userLIZIZ.getAccountCertInfoStruct();
        if ((accountCertInfoStruct != null && (numIsBizAccount2 = accountCertInfoStruct.isBizAccount()) != null && numIsBizAccount2.intValue() == 1) || (((commercePermission = userLIZIZ.getCommercePermission()) != null && commercePermission.enterprise == 1) || ((userLIZIZ.getCommerceUserLevel() > 0 && (enterpriseVerifyReason = userLIZIZ.getEnterpriseVerifyReason()) != null && enterpriseVerifyReason.length() != 0) || ((roleIds = userLIZIZ.getRoleIds()) != null && roleIds.contains(1001L))))) {
            z = true;
        } else {
            z = false;
        }
        IMUser singleChatFromUser = this.mSessionInfo.getSingleChatFromUser();
        if (singleChatFromUser != null && (((certInfo = singleChatFromUser.getCertInfo()) != null && (numIsBizAccount = certInfo.isBizAccount()) != null && numIsBizAccount.intValue() == 1) || singleChatFromUser.isEnterprise())) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 && !z) {
            if (!isInStrangerBox()) {
                IMLog2.LJIIJ(IMModuleTag.CHAT_ROOM_TOP_BAR, " current session not in stranger box ", null);
                return false;
            }
            if (isMeetShowTime()) {
                return true;
            }
            IMLog2.LJIIJ(IMModuleTag.CHAT_ROOM_TOP_BAR, " showtime internal is ", null);
            return false;
        }
        IMModuleTag iMModuleTag = IMModuleTag.CHAT_ROOM_TOP_BAR;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" account info is fault, cur is B:");
        sb.append(z);
        sb.append(", to is B:");
        sb.append(z2);
        sb.append(' ');
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnFoldStrangerBoxLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.mSessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.currentSessionInfo = (SessionInfo) getInjectionAware().LIZ(SessionInfo.class, null);
        this.conversationInfoServiceLogic$delegate = getInjectionAware().LJIIIZ(this, ConversationInfoServiceLogic.class, null);
    }

    public final void mob(String actionType) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("action_type", actionType);
        c1849320y7D.LJJIFFI("to_user_id", this.mSessionInfo.getSingleChatFromUserId());
        C1866710yZG.LJFF("unfold_button_bar", c1849320y7D.builder());
    }
}
