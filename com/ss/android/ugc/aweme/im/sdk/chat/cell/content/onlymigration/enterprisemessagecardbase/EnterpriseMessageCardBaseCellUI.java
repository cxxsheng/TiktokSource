package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisemessagecardbase;

import X.AbstractC1707290uQ8;
import X.AbstractC575740MbJ;
import X.C05I4;
import X.C0MXR;
import X.C577040MdP;
import X.InterfaceC1028630clW;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.enterprise.messagecard.model.EnterpriseMessageCardType;
import com.ss.android.ugc.aweme.enterprise.messagecard.service.EnterpriseMessageCardServiceImpl;
import com.ss.android.ugc.aweme.enterprise.messagecard.service.IEnterpriseMessageCardService;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.report.ChatLinearLayoutManager;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisemessagecardbase.EnterpriseMessageCardBaseCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.enterprisemessagecardbase.EnterpriseMessageCardBaseState;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EnterpriseIMBaseContent;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public abstract class EnterpriseMessageCardBaseCellUI<S extends EnterpriseMessageCardBaseState> extends AbsCellUI<S> {
    public EnterpriseIMBaseContent content;
    public Message currentMessage;
    public AbstractC1707290uQ8 enterpriseMessageCardView;
    public boolean isSelfMessage;
    public C577040MdP<? extends EnterpriseIMBaseContent> itemData;
    public final Lazy recyclerView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 832));

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    public abstract EnterpriseMessageCardType getEnterpriseMessageCardType();

    public abstract SessionInfo getMSessionInfo();

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public abstract View onCreateView(Context context, ViewGroup viewGroup);

    public void operateGlobalView() {
    }

    public final AbstractC1707290uQ8 getEnterpriseMessageCardView() {
        return this.enterpriseMessageCardView;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void unBind() {
        super.unBind();
    }

    public Bundle createBundle() {
        return new Bundle();
    }

    private final IMUser getMMine() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.y;
        }
        return null;
    }

    public final RecyclerView getRecyclerView() {
        return (RecyclerView) this.recyclerView$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C577040MdP<? extends EnterpriseIMBaseContent> getItem() {
        C0MXR<?> c0mxr;
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            c0mxr = cellInteractLIZ.b;
        } else {
            c0mxr = null;
        }
        Intrinsics.checkNotNull(c0mxr, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.msgcell.BaseData<out com.ss.android.ugc.aweme.im.sdk.chat.model.EnterpriseIMBaseContent>");
        return (C577040MdP) c0mxr;
    }

    public final void setEnterpriseMessageCardView(AbstractC1707290uQ8 abstractC1707290uQ8) {
        this.enterpriseMessageCardView = abstractC1707290uQ8;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onSetClickListener(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onSetClickListener(parent);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        IEnterpriseMessageCardService iEnterpriseMessageCardServiceLIZIZ;
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.hr2);
        if (viewGroup != null) {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IEnterpriseMessageCardService.class, false);
            if (serviceFromMap != null) {
                iEnterpriseMessageCardServiceLIZIZ = (IEnterpriseMessageCardService) serviceFromMap;
            } else {
                iEnterpriseMessageCardServiceLIZIZ = EnterpriseMessageCardServiceImpl.LIZIZ();
            }
            EnterpriseMessageCardType enterpriseMessageCardType = getEnterpriseMessageCardType();
            Context contextLJIIIIZZ = ZoomUtils.LJIIIIZZ(viewGroup.getContext());
            Intrinsics.checkNotNull(contextLJIIIIZZ);
            AbstractC1707290uQ8 abstractC1707290uQ8LIZ = iEnterpriseMessageCardServiceLIZIZ.LIZ(enterpriseMessageCardType, contextLJIIIIZZ);
            this.enterpriseMessageCardView = abstractC1707290uQ8LIZ;
            viewGroup.addView(abstractC1707290uQ8LIZ);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((EnterpriseMessageCardBaseCellUI<S>) c05i4, i, (List<? extends Object>) list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onBindState(S state, final int i, List<? extends Object> payloads) {
        C0MXR<?> c0mxr;
        C577040MdP<? extends EnterpriseIMBaseContent> c577040MdP;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        AbstractC575740MbJ abstractC575740MbJFromIMContent = null;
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
        Message message = this.currentMessage;
        if (message == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
            message = null;
        }
        this.isSelfMessage = message.isSelf();
        Bundle bundleCreateBundle = createBundle();
        AbstractC1707290uQ8 abstractC1707290uQ8 = this.enterpriseMessageCardView;
        if (abstractC1707290uQ8 != null) {
            Message message2 = getItem().LIZ;
            EnterpriseIMBaseContent enterpriseIMBaseContent = (EnterpriseIMBaseContent) getItem().LIZIZ;
            if (enterpriseIMBaseContent != null) {
                abstractC575740MbJFromIMContent = enterpriseIMBaseContent.fromIMContent();
            }
            abstractC1707290uQ8.E1(message2, i, abstractC575740MbJFromIMContent, bundleCreateBundle, new InterfaceC1028630clW(this) { // from class: X.0uMW
                public final /* synthetic */ EnterpriseMessageCardBaseCellUI<S> LIZ;

                @Override // X.InterfaceC1028630clW
                public final void LIZIZ() {
                    LinearLayoutManager linearLayoutManager;
                    RecyclerView recyclerView = this.LIZ.getRecyclerView();
                    RecyclerView.LayoutManager layoutManager = null;
                    if (recyclerView != null) {
                        layoutManager = recyclerView.getLayoutManager();
                    }
                    if (!(layoutManager instanceof ChatLinearLayoutManager) || (linearLayoutManager = (LinearLayoutManager) layoutManager) == null || i <= linearLayoutManager.findLastCompletelyVisibleItemPosition()) {
                        return;
                    }
                    int i2 = i;
                    RecyclerView recyclerView2 = this.LIZ.getRecyclerView();
                    Intrinsics.checkNotNull(recyclerView2);
                    linearLayoutManager.scrollToPositionWithOffset(i2, recyclerView2.getMeasuredHeight() - this.LIZ.getItemView().getMeasuredHeight());
                }

                @Override // X.InterfaceC1028630clW
                public final void LIZ(HashMap<String, String> extraParams) {
                    Intrinsics.checkNotNullParameter(extraParams, "extraParams");
                    C571090MLg.LJI(this.LIZ.getItem().LIZ, "enterprise_click_company_message", extraParams, null, 8);
                }

                {
                    this.LIZ = this;
                }
            });
        }
        operateGlobalView();
    }
}
