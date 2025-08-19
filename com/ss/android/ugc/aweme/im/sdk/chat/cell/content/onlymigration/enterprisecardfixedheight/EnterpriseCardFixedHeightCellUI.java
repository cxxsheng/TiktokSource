package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisecardfixedheight;

import X.C05I4;
import X.C0MXR;
import X.C1704310uLK;
import X.C1704760uM3;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.enterprise.messagecard.model.EnterpriseMessageCardType;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisemessagecardbase.EnterpriseMessageCardBaseCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisemessagecardbase.EnterpriseMessageCardBaseState;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EnterpriseCustomizedCardWithFixedHeightContent;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.widget.EnterpriseRoundFrameLayout;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class EnterpriseCardFixedHeightCellUI extends EnterpriseMessageCardBaseCellUI<EnterpriseCardFixedHeightState> {
    public static final C1704760uM3 Companion = new Object() { // from class: X.0uM3
    };
    public EnterpriseCustomizedCardWithFixedHeightContent content;
    public Message currentMessage;
    public boolean isSelfMessage;
    public C1704310uLK itemData;

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisemessagecardbase.EnterpriseMessageCardBaseCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisemessagecardbase.EnterpriseMessageCardBaseCellUI
    public EnterpriseMessageCardType getEnterpriseMessageCardType() {
        return EnterpriseMessageCardType.CUSTOMIZED_CARD_WITH_FIXED_HEIGHT;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisemessagecardbase.EnterpriseMessageCardBaseCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisemessagecardbase.EnterpriseMessageCardBaseCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisemessagecardbase.EnterpriseMessageCardBaseCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void unBind() {
        super.unBind();
    }

    private final IMUser getMMine() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.y;
        }
        return null;
    }

    private final C1704310uLK getItem() {
        C0MXR<?> c0mxr;
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            c0mxr = cellInteractLIZ.b;
        } else {
            c0mxr = null;
        }
        Intrinsics.checkNotNull(c0mxr, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.enterprise.lynx.EnterpriseCardFixedHeightData");
        return (C1704310uLK) c0mxr;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisemessagecardbase.EnterpriseMessageCardBaseCellUI
    public SessionInfo getMSessionInfo() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.LJJJJIZL(EnterpriseCardFixedHeightCellLogic.class);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisemessagecardbase.EnterpriseMessageCardBaseCellUI
    public Bundle createBundle() {
        String string;
        String str;
        IMUser singleChatFromUser;
        Bundle bundle = new Bundle();
        bundle.putBoolean("is_single_session_info", getMSessionInfo() instanceof SingleSessionInfo);
        SessionInfo mSessionInfo = getMSessionInfo();
        if (mSessionInfo != null && (singleChatFromUser = mSessionInfo.getSingleChatFromUser()) != null) {
            string = Integer.valueOf(singleChatFromUser.getFollowStatus()).toString();
        } else {
            string = null;
        }
        bundle.putString("follow_status", string);
        SessionInfo mSessionInfo2 = getMSessionInfo();
        if (mSessionInfo2 != null && mSessionInfo2.isGroupChat()) {
            str = "2";
        } else {
            str = ProfileManager.VERSION;
        }
        bundle.putString("conversation_type", str);
        if (getMSessionInfo() instanceof SingleSessionInfo) {
            SessionInfo mSessionInfo3 = getMSessionInfo();
            Intrinsics.checkNotNull(mSessionInfo3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo");
            bundle.putSerializable("im_ad_log", ((SingleSessionInfo) mSessionInfo3).getImAdLog());
        }
        return bundle;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisemessagecardbase.EnterpriseMessageCardBaseCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onSetClickListener(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onSetClickListener(parent);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisemessagecardbase.EnterpriseMessageCardBaseCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
    }

    public final boolean isGroupChat(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (message.getConversationType() == IMEnum.ConversationType.GROUP_CHAT) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, java.lang.Integer] */
    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisemessagecardbase.EnterpriseMessageCardBaseCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Integer.valueOf(R.layout.__res_0x7f0d18f8);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), ((Number) callScope.getCallResult().value).intValue(), itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisemessagecardbase.EnterpriseMessageCardBaseCellUI
    public /* bridge */ /* synthetic */ void onBindState(EnterpriseMessageCardBaseState enterpriseMessageCardBaseState, int i, List list) {
        onBindState((EnterpriseCardFixedHeightState) enterpriseMessageCardBaseState, i, (List<? extends Object>) list);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisemessagecardbase.EnterpriseMessageCardBaseCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((EnterpriseCardFixedHeightState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(EnterpriseCardFixedHeightState state, int i, List<? extends Object> payloads) {
        C0MXR<?> c0mxr;
        C1704310uLK c1704310uLK;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.onBindState((EnterpriseCardFixedHeightCellUI) state, i, payloads);
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        EnterpriseRoundFrameLayout enterpriseRoundFrameLayout = null;
        if (cellInteractLIZ != null) {
            c0mxr = cellInteractLIZ.b;
        } else {
            c0mxr = null;
        }
        if (c0mxr instanceof C1704310uLK) {
            c1704310uLK = (C1704310uLK) c0mxr;
        } else {
            c1704310uLK = null;
        }
        this.itemData = c1704310uLK;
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
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.hr2);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof EnterpriseRoundFrameLayout) {
            enterpriseRoundFrameLayout = (EnterpriseRoundFrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        }
        if (this.isSelfMessage) {
            if (enterpriseRoundFrameLayout != null) {
                enterpriseRoundFrameLayout.setInterceptTouch(true);
                enterpriseRoundFrameLayout.setEnableLongClickCheck(false);
                return;
            }
            return;
        }
        if (enterpriseRoundFrameLayout == null) {
            return;
        }
        enterpriseRoundFrameLayout.setInterceptTouch(false);
        enterpriseRoundFrameLayout.setEnableLongClickCheck(true);
    }
}
