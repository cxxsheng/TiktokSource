package com.bytedance.android.livesdkapi.depend.message;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.RoomUserSeqMessage.Contributor")
/* loaded from: classes51.dex */
public class Contributor {

    @SerializedName("exactly_score")
    public String exactlyScore;

    @SerializedName("is_hidden")
    public boolean isHidden;

    @SerializedName("delta")
    public long mDelta;

    @SerializedName("rank")
    public long mRank;

    @SerializedName("score")
    public long mScore;

    @SerializedName("user")
    public User mUser;

    @SerializedName("score_description")
    public String scoreDescription;
}
