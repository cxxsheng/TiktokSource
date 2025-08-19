package com.bytedance.android.livesdkapi.depend.model.live.pay;

import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;
import java.util.Map;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes34.dex */
public interface ITicketData extends FlexModel<ITicketData> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    IImageModel getCover();

    String getExtra();

    IPaidLivePriceInfoV2 getFinalPriceInfo();

    long getOwnerId();

    String getOwnerIdStr();

    String getPaidConversionJumpUrl();

    long getParentTicketSessionId();

    String getParentTicketSessionIdStr();

    String getPrepayCashierJumpUrl();

    String getPrice();

    Map<Long, ? extends IPaidLivePriceInfoV2> getPriceMap();

    String getReleaseTime();

    int getSellStatus();

    List<? extends ITicketSkuDetail> getSkuDetails();

    int getStatus();

    List<String> getTags();

    int getTicketCategory();

    String getTicketCategoryLogStr();

    int getTicketExplanationCardLastDuration();

    int getTicketExplanationCardStatus();

    String getTicketExplanationCardUrl();

    long getTicketId();

    String getTicketPanelJumpUrl();

    String getTicketPanelJumpUrlV2();

    String getTicketPanelJumpUrlV3();

    String getTitle();
}
