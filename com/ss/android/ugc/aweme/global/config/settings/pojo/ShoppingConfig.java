package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.bytedance.ies.NullValueException;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes49.dex */
public class ShoppingConfig {

    @SerializedName("card_show_duration")
    public Integer cardShowDuration;

    @SerializedName("disable_card")
    public Boolean disableCard;

    @SerializedName("disable_want")
    public Boolean disableWant;

    @SerializedName("enable")
    public Boolean enable;

    @SerializedName("enable_float_video")
    public Boolean enableFloatVideo;

    @SerializedName("enable_user")
    public Boolean enableUser;

    @SerializedName("law_window")
    public Boolean lawWindow;

    @SerializedName("live")
    public ShoppingLiveConfig live;

    @SerializedName("newbie_help")
    public ShoppingNewbieHelp newbieHelp;

    @SerializedName("order_share_intro_url")
    public String orderShareIntroUrl;

    @SerializedName("preload_data_wait_duration")
    public Integer preloadDataWaitDuration = 3;

    public Integer getPreloadDataWaitDuration() {
        return this.preloadDataWaitDuration;
    }

    public Integer getCardShowDuration() throws NullValueException {
        Integer num = this.cardShowDuration;
        if (num != null) {
            return num;
        }
        throw new NullValueException();
    }

    public Boolean getDisableCard() throws NullValueException {
        Boolean bool = this.disableCard;
        if (bool != null) {
            return bool;
        }
        throw new NullValueException();
    }

    public Boolean getDisableWant() throws NullValueException {
        Boolean bool = this.disableWant;
        if (bool != null) {
            return bool;
        }
        throw new NullValueException();
    }

    public Boolean getEnable() throws NullValueException {
        Boolean bool = this.enable;
        if (bool != null) {
            return bool;
        }
        throw new NullValueException();
    }

    public Boolean getEnableFloatVideo() throws NullValueException {
        Boolean bool = this.enableFloatVideo;
        if (bool != null) {
            return bool;
        }
        throw new NullValueException();
    }

    public Boolean getEnableUser() throws NullValueException {
        Boolean bool = this.enableUser;
        if (bool != null) {
            return bool;
        }
        throw new NullValueException();
    }

    public Boolean getLawWindow() throws NullValueException {
        Boolean bool = this.lawWindow;
        if (bool != null) {
            return bool;
        }
        throw new NullValueException();
    }

    public ShoppingLiveConfig getLive() throws NullValueException {
        ShoppingLiveConfig shoppingLiveConfig = this.live;
        if (shoppingLiveConfig != null) {
            return shoppingLiveConfig;
        }
        throw new NullValueException();
    }

    public ShoppingNewbieHelp getNewbieHelp() throws NullValueException {
        ShoppingNewbieHelp shoppingNewbieHelp = this.newbieHelp;
        if (shoppingNewbieHelp != null) {
            return shoppingNewbieHelp;
        }
        throw new NullValueException();
    }

    public String getOrderShareIntroUrl() throws NullValueException {
        String str = this.orderShareIntroUrl;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }
}
