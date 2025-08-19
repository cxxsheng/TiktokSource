package com.bytedance.android.livesdkapi.depend.model;

import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public interface IChargeDeal extends FlexModel<IChargeDeal> {

    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    /* loaded from: classes51.dex */
    public interface ICurrencyPrice extends FlexModel<ICurrencyPrice> {
        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castTo(Class cls);

        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

        String getCurrency();

        String getPrice();

        String getPriceShowForm();
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    List<ICurrencyPrice> getCurrencyPrice();

    String getDescribe();

    int getDiamondCount();

    String getDiamondSignInfo();

    int getDiscountPrice();

    int getExchangePrice();

    boolean getHideGivingCount();

    String getIapProductId();

    long getId();

    int getPrice();

    int getRewardDiamondCount();

    boolean isCustomizedDiamond();
}
