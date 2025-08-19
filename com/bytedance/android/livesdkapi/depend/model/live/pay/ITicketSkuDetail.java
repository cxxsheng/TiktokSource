package com.bytedance.android.livesdkapi.depend.model.live.pay;

import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes34.dex */
public interface ITicketSkuDetail extends FlexModel<ITicketSkuDetail> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    long getClosingSellTime();

    IPaidLivePriceInfoV2 getDouPriceInfo();

    IPaidLivePriceInfoV2 getPriceInfo();

    int getSellStatus();

    long getSkuId();

    long getStartSellTime();

    String getTicketName();

    int getTicketType();
}
