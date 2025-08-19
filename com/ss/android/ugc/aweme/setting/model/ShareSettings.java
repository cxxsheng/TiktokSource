package com.ss.android.ugc.aweme.setting.model;

import X.C20670715nq;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.setting.ShareItemOrderBean;
import java.util.List;

/* loaded from: classes21.dex */
public class ShareSettings extends BaseResponse {

    @SerializedName("command_patterns")
    public List<String> commandPatterns;

    @SerializedName("is_overseas_user")
    public int isOverseasUser;

    @SerializedName("martian_text")
    public String martianText;

    @SerializedName("muted_share_platforms")
    public List<String> mutedSharePlatforms;

    @SerializedName("share_gif_platforms")
    public List<C20670715nq> shareGifPlatforms;

    @SerializedName("share_actions")
    public List<ShareItemOrderBean> shareOrderList;

    @SerializedName("share_platforms")
    public List<C20670715nq> sharePlatforms;

    public final List<String> LJJLIIIJLJLI() {
        return this.commandPatterns;
    }

    public final List<ShareItemOrderBean> LJJLIIIJLLLLLLLZ() {
        return this.shareOrderList;
    }

    public final List<C20670715nq> LJJLIIJ() {
        return this.sharePlatforms;
    }

    public final boolean LJJLJ() {
        if (this.isOverseasUser == 1) {
            return true;
        }
        return false;
    }
}
