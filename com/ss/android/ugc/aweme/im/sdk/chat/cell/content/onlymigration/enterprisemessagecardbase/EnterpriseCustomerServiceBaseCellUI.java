package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisemessagecardbase;

import X.C05I4;
import X.C0MXR;
import X.C1865790yXm;
import X.C577040MdP;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisemessagecardbase.EnterpriseCustomerServiceBaseState;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EnterpriseIMCustomerServiceContent;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public abstract class EnterpriseCustomerServiceBaseCellUI<S extends EnterpriseCustomerServiceBaseState> extends EnterpriseMessageCardBaseCellUI<S> {
    public EnterpriseIMCustomerServiceContent content;
    public Message currentMessage;
    public boolean isSelfMessage;
    public C577040MdP<? extends EnterpriseIMCustomerServiceContent> itemData;

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisemessagecardbase.EnterpriseMessageCardBaseCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisemessagecardbase.EnterpriseMessageCardBaseCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public abstract View onCreateView(Context context, ViewGroup viewGroup);

    private final IMUser getMMine() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.y;
        }
        return null;
    }

    private final C577040MdP<? extends EnterpriseIMCustomerServiceContent> getItem() {
        C0MXR<?> c0mxr;
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            c0mxr = cellInteractLIZ.b;
        } else {
            c0mxr = null;
        }
        Intrinsics.checkNotNull(c0mxr, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.msgcell.BaseData<out com.ss.android.ugc.aweme.im.sdk.chat.model.EnterpriseIMCustomerServiceContent>");
        return (C577040MdP) c0mxr;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisemessagecardbase.EnterpriseMessageCardBaseCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
    }

    private final void updateContentBg(Message message) {
        if (C1865790yXm.LJIILJJIL()) {
            View contentView = getMHolderContext().getContentView();
            if (contentView != null) {
                contentView.setBackgroundResource(R.drawable.im_bg_msg_exp1_card);
                return;
            }
            return;
        }
        View contentView2 = getMHolderContext().getContentView();
        if (contentView2 != null) {
            contentView2.setBackgroundResource(MessageCellStyleHelper.LIZ(false).LJIIJ);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisemessagecardbase.EnterpriseMessageCardBaseCellUI, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((EnterpriseCustomerServiceBaseCellUI<S>) c05i4, i, (List<? extends Object>) list);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisemessagecardbase.EnterpriseMessageCardBaseCellUI
    public /* bridge */ /* synthetic */ void onBindState(EnterpriseMessageCardBaseState enterpriseMessageCardBaseState, int i, List list) {
        onBindState((EnterpriseCustomerServiceBaseCellUI<S>) enterpriseMessageCardBaseState, i, (List<? extends Object>) list);
    }

    public void onBindState(S state, int i, List<? extends Object> payloads) {
        C0MXR<?> c0mxr;
        C577040MdP<? extends EnterpriseIMCustomerServiceContent> c577040MdP;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.onBindState((EnterpriseCustomerServiceBaseCellUI<S>) state, i, payloads);
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        Message message = null;
        if (cellInteractLIZ != null) {
            c0mxr = cellInteractLIZ.b;
        } else {
            c0mxr = null;
        }
        if (c0mxr instanceof C577040MdP) {
            c577040MdP = (C577040MdP) c0mxr;
        } else {
            c577040MdP = null;
        }
        this.itemData = c577040MdP;
        Message msg = state.getMsg();
        Intrinsics.checkNotNull(msg);
        this.currentMessage = msg;
        this.content = state.getContent();
        Message message2 = this.currentMessage;
        if (message2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
            message2 = null;
        }
        this.isSelfMessage = message2.isSelf();
        Message message3 = this.currentMessage;
        if (message3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
        } else {
            message = message3;
        }
        updateContentBg(message);
    }
}
