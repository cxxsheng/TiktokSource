package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import java.util.Map;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public interface IItemDetail extends FlexModel<IItemDetail> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getDescription();

    IImageModel getItemIcon();

    String getItemIconUri();

    String getItemId();

    int getItemSaleType();

    String getItemTitle();

    int getItemType();

    IMarkDetail getMarkInfo();

    int getOrderType();

    Map<Integer, ? extends IPriceInfo> getPlatformPriceList();

    String getSkuId();
}
