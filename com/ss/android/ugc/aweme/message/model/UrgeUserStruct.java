package com.ss.android.ugc.aweme.message.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;

/* loaded from: classes18.dex */
public class UrgeUserStruct {

    @SerializedName("gift_list")
    public List<Gift> giftList;
    public boolean isDividerType;

    @SerializedName("label_text")
    public String labelText;

    @SerializedName("send_gift_result_text")
    public String sendGiftResultText;

    @SerializedName("urge_result_text")
    public String urgeResultText;

    @SerializedName("urge_result_type")
    public int urgeResultType;

    @SerializedName("urge_time")
    public long urgeTime;

    @SerializedName("extra_urge_type")
    public List<String> urgeTypeList;

    @SerializedName("urge_user")
    public User urgeUser;

    @SerializedName("user_type")
    public int userType;

    public final List<Gift> LIZ() {
        return this.giftList;
    }

    public final String LIZIZ() {
        return this.labelText;
    }

    public final String LIZJ() {
        return this.urgeResultText;
    }

    public final int LIZLLL() {
        return this.urgeResultType;
    }

    public final long LJ() {
        return this.urgeTime;
    }

    public final List<String> LJFF() {
        return this.urgeTypeList;
    }

    public final User LJI() {
        return this.urgeUser;
    }
}
