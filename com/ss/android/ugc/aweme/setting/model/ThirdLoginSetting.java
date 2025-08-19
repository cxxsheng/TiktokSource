package com.ss.android.ugc.aweme.setting.model;

import X.C02TQ;
import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.login.LoginType;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes.dex */
public class ThirdLoginSetting {

    @SerializedName("show_num")
    public int directShowNumber;

    @SerializedName("order")
    public String order;

    public Class getGsonSetClass() {
        return ThirdLoginSetting.class;
    }

    public void setGsonField(String str, Object obj) {
        int iHashCode = str.hashCode();
        if (iHashCode == -338497724) {
            if (str.equals("show_num")) {
                this.directShowNumber = C02TQ.LIZLLL(obj);
            }
        } else if (iHashCode == 106006350 && str.equals("order")) {
            this.order = C02TQ.LJI(obj);
        }
    }

    public int getDirectShowNumber() {
        return this.directShowNumber;
    }

    public LoginType[] getOrder() {
        if (TextUtils.isEmpty(this.order)) {
            return null;
        }
        String[] strArrSplit = this.order.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
        LoginType[] loginTypeArr = new LoginType[strArrSplit.length];
        for (int i = 0; i < strArrSplit.length; i++) {
            loginTypeArr[i] = LoginType.valueOf(strArrSplit[i].toUpperCase());
        }
        return loginTypeArr;
    }
}
