package com.ss.android.ugc.aweme.im.business.chatthemesettingpge;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.im.sdk.group.model.ChatTheme;

/* loaded from: classes6.dex */
public final class SetChatThemeResponse extends BaseResponse {

    @SerializedName("theme")
    public final ChatTheme a;

    public SetChatThemeResponse() {
        this(null);
    }

    public SetChatThemeResponse(ChatTheme chatTheme) {
        this.a = chatTheme;
    }
}
