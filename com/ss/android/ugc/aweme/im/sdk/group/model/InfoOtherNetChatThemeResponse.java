package com.ss.android.ugc.aweme.im.sdk.group.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes29.dex */
public final class InfoOtherNetChatThemeResponse extends BaseResponse {

    @SerializedName(alternate = {"theme"}, value = "updated_theme")
    public final ChatTheme a;

    @SerializedName("degrade_theme")
    public final ChatTheme b;

    public final ChatTheme LJJLIIIJLJLI() {
        return this.a;
    }

    public final ChatTheme LJJLIIIJLLLLLLLZ() {
        return this.b;
    }

    public InfoOtherNetChatThemeResponse() {
        this(null, null);
    }

    public InfoOtherNetChatThemeResponse(ChatTheme chatTheme, ChatTheme chatTheme2) {
        this.a = chatTheme;
        this.b = chatTheme2;
    }
}
