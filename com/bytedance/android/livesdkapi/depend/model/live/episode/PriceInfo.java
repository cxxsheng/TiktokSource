package com.bytedance.android.livesdkapi.depend.model.live.episode;

import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class PriceInfo extends FlexModelBase<IPriceInfo> implements IPriceInfo {

    @SerializedName("priceList")
    public List<StandardMoney> priceList;

    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class StandardMoney extends FlexModelBase<IStandardMoney> implements IStandardMoney {

        @SerializedName("currency_name")
        public String currencyName;

        @SerializedName("money")
        public long money;

        @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IStandardMoney
        public String getCurrencyName() {
            return this.currencyName;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IStandardMoney
        public long getMoney() {
            return this.money;
        }

        public StandardMoney() {
            super(IStandardMoney.class);
        }
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IPriceInfo
    public List<StandardMoney> getPriceList() {
        return this.priceList;
    }

    public PriceInfo() {
        super(IPriceInfo.class);
    }
}
