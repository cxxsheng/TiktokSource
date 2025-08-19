package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.live.base.model.data.IAudienceOrderSongChatContent;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdkapi.message.Text;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes51.dex */
public class AudienceOrderSongChatContent implements IAudienceOrderSongChatContent {

    @SerializedName("display_user_role")
    public boolean LIZ;

    @SerializedName("display_text")
    public Text displayText;

    @SerializedName("user")
    public IBaseUser userInfo;

    @Override // com.bytedance.android.live.base.model.data.IAudienceOrderSongChatContent
    public final IText getDisplayText() {
        return this.displayText;
    }

    @Override // com.bytedance.android.live.base.model.data.IAudienceOrderSongChatContent
    public final boolean getDisplayUserRole() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.live.base.model.data.IAudienceOrderSongChatContent
    public IBaseUser getUserInfo() {
        return this.userInfo;
    }
}
