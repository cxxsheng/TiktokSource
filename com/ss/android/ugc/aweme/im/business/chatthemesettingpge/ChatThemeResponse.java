package com.ss.android.ugc.aweme.im.business.chatthemesettingpge;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.im.sdk.group.model.ChatTheme;

/* loaded from: classes6.dex */
public final class ChatThemeResponse extends BaseResponse {

    @SerializedName("theme")
    public final ChatTheme a;

    @SerializedName("degrade_theme")
    public final ChatTheme b;

    public final ChatTheme LJJLIIIJLJLI() {
        return this.a;
    }

    public final ChatTheme LJJLIIIJLLLLLLLZ() {
        return this.b;
    }

    public ChatThemeResponse() {
        this(null, null);
    }

    public ChatThemeResponse(ChatTheme chatTheme, ChatTheme chatTheme2) {
        this.a = chatTheme;
        this.b = chatTheme2;
    }
}
