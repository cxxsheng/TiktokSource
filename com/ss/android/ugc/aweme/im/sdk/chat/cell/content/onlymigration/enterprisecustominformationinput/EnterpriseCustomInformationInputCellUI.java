package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisecustominformationinput;

import X.C05I4;
import X.C0MXR;
import X.C1704680uLv;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.enterprise.messagecard.model.EnterpriseMessageCardType;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisemessagecardbase.EnterpriseCustomerServiceBaseCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisemessagecardbase.EnterpriseCustomerServiceBaseState;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisemessagecardbase.EnterpriseMessageCardBaseState;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EnterpriseIMCustomerServiceContent;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class EnterpriseCustomInformationInputCellUI extends EnterpriseCustomerServiceBaseCellUI<EnterpriseCustomInformationInputState> {
    public EnterpriseIMCustomerServiceContent content;
    public Message currentMessage;
    public boolean isSelfMessage;
    public C1704680uLv itemData;

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisemessagecardbase.EnterpriseCustomerServiceBaseCellUI, com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisemessagecardbase.EnterpriseMessageCardBaseCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisemessagecardbase.EnterpriseMessageCardBaseCellUI
    public EnterpriseMessageCardType getEnterpriseMessageCardType() {
        return EnterpriseMessageCardType.CUSTOM_INFORMATION_INPUT;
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

    private final C1704680uLv getItem() {
        C0MXR<?> c0mxr;
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            c0mxr = cellInteractLIZ.b;
        } else {
            c0mxr = null;
        }
        Intrinsics.checkNotNull(c0mxr, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.enterprise.customerservice.EnterpriseCustomInformationInputData");
        return (C1704680uLv) c0mxr;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisemessagecardbase.EnterpriseMessageCardBaseCellUI
    public SessionInfo getMSessionInfo() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.LJJJJIZL(EnterpriseCustomInformationInputCellLogic.class);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisemessagecardbase.EnterpriseMessageCardBaseCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onSetClickListener(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onSetClickListener(parent);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisemessagecardbase.EnterpriseCustomerServiceBaseCellUI, com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisemessagecardbase.EnterpriseMessageCardBaseCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisemessagecardbase.EnterpriseCustomerServiceBaseCellUI, com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisemessagecardbase.EnterpriseMessageCardBaseCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1953, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisemessagecardbase.EnterpriseCustomerServiceBaseCellUI
    public /* bridge */ /* synthetic */ void onBindState(EnterpriseCustomerServiceBaseState enterpriseCustomerServiceBaseState, int i, List list) {
        onBindState((EnterpriseCustomInformationInputState) enterpriseCustomerServiceBaseState, i, (List<? extends Object>) list);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisemessagecardbase.EnterpriseCustomerServiceBaseCellUI, com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisemessagecardbase.EnterpriseMessageCardBaseCellUI
    public /* bridge */ /* synthetic */ void onBindState(EnterpriseMessageCardBaseState enterpriseMessageCardBaseState, int i, List list) {
        onBindState((EnterpriseCustomInformationInputState) enterpriseMessageCardBaseState, i, (List<? extends Object>) list);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisemessagecardbase.EnterpriseCustomerServiceBaseCellUI, com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisemessagecardbase.EnterpriseMessageCardBaseCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((EnterpriseCustomInformationInputState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(EnterpriseCustomInformationInputState state, int i, List<? extends Object> payloads) {
        C0MXR<?> c0mxr;
        C1704680uLv c1704680uLv;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.onBindState((EnterpriseCustomInformationInputCellUI) state, i, payloads);
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        Message message = null;
        if (cellInteractLIZ != null) {
            c0mxr = cellInteractLIZ.b;
        } else {
            c0mxr = null;
        }
        if (c0mxr instanceof C1704680uLv) {
            c1704680uLv = (C1704680uLv) c0mxr;
        } else {
            c1704680uLv = null;
        }
        this.itemData = c1704680uLv;
        Message msg = state.getMsg();
        Intrinsics.checkNotNull(msg);
        this.currentMessage = msg;
        this.content = state.getContent();
        Message message2 = this.currentMessage;
        if (message2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
        } else {
            message = message2;
        }
        this.isSelfMessage = message.isSelf();
    }
}
