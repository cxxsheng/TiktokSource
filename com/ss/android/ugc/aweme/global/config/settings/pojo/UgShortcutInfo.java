package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.bytedance.ies.NullValueException;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes17.dex */
public class UgShortcutInfo {

    @SerializedName("h5_link")
    public String h5Link;

    @SerializedName("money_symbol")
    public String moneySymbol;

    @SerializedName("will_get_most")
    public String willGetMost;

    @SerializedName("withdrawal_req_interval")
    public int withdrawalReqInterval;

    public int getWithdrawalReqInterval() {
        return this.withdrawalReqInterval;
    }

    public String getH5Link() throws NullValueException {
        String str = this.h5Link;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }

    public String getMoneySymbol() throws NullValueException {
        String str = this.moneySymbol;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }

    public String getWillGetMost() throws NullValueException {
        String str = this.willGetMost;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }
}
