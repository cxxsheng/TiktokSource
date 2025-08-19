package com.bytedance.android.livesdkapi.depend.model.share;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes.dex */
public class DegradeModel {

    @SerializedName("desc")
    public String desc;

    @SerializedName("weixin")
    public int weiXin;

    @SerializedName("weixin_timeline")
    public int weiXinMoment;

    public String getDesc() {
        return this.desc;
    }

    public int getWeiXin() {
        return this.weiXin;
    }

    public int getWeiXinMoment() {
        return this.weiXinMoment;
    }

    public boolean isWeixinDegrade() {
        if (this.weiXin == 1) {
            return true;
        }
        return false;
    }

    public boolean isWeixinTimelineDegrade() {
        if (this.weiXinMoment == 1) {
            return true;
        }
        return false;
    }

    public String toJsonString() {
        return "{\"weixin\":" + this.weiXin + ",\"weixin_timeline\":" + this.weiXinMoment + "}";
    }

    public void setDesc(String str) {
        this.desc = str;
    }

    public void setWeiXin(int i) {
        this.weiXin = i;
    }

    public void setWeiXinMoment(int i) {
        this.weiXinMoment = i;
    }
}
