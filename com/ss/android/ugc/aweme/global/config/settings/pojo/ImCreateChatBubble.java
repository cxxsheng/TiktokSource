package com.ss.android.ugc.aweme.global.config.settings.pojo;

import X.C02TQ;
import com.bytedance.ies.NullValueException;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes40.dex */
public class ImCreateChatBubble {

    @SerializedName("show_flag")
    public Integer showFlag;

    @SerializedName("time_interval")
    public Integer timeInterval;

    public Class getGsonSetClass() {
        return ImCreateChatBubble.class;
    }

    public void setGsonField(String str, Object obj) {
        int iHashCode = str.hashCode();
        if (iHashCode == -1903742098) {
            if (str.equals("show_flag")) {
                this.showFlag = C02TQ.LJ(obj);
            }
        } else if (iHashCode == 687512055 && str.equals("time_interval")) {
            this.timeInterval = C02TQ.LJ(obj);
        }
    }

    public Integer getShowFlag() throws NullValueException {
        Integer num = this.showFlag;
        if (num != null) {
            return num;
        }
        throw new NullValueException();
    }

    public Integer getTimeInterval() throws NullValueException {
        Integer num = this.timeInterval;
        if (num != null) {
            return num;
        }
        throw new NullValueException();
    }
}
