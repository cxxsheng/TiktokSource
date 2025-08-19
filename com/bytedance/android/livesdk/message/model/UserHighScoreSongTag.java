package com.bytedance.android.livesdk.message.model;

import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class UserHighScoreSongTag extends FlexModelBase<IUserHighScoreSongTag> implements IUserHighScoreSongTag {

    @SerializedName("bg_color")
    public List<String> bgColor;

    @SerializedName("high_score_song_count")
    public String highScoreSongCount;

    @SerializedName("icon")
    public String icon;

    @Override // com.bytedance.android.livesdk.message.model.IUserHighScoreSongTag
    public List<String> getBgColor() {
        return this.bgColor;
    }

    @Override // com.bytedance.android.livesdk.message.model.IUserHighScoreSongTag
    public String getHighScoreSongCount() {
        return this.highScoreSongCount;
    }

    @Override // com.bytedance.android.livesdk.message.model.IUserHighScoreSongTag
    public String getIcon() {
        return this.icon;
    }

    public UserHighScoreSongTag() {
        super(IUserHighScoreSongTag.class);
        this.highScoreSongCount = "";
        this.icon = "";
        this.bgColor = new ArrayList();
    }
}
