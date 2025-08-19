package com.ss.android.ugc.aweme.im.business.chatthemesettingpge;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.im.sdk.group.model.ChatTheme;
import java.util.List;

/* loaded from: classes6.dex */
public final class ChatThemeListResponse extends BaseResponse {

    @SerializedName("themes")
    public List<ChatTheme> a;

    public final List<ChatTheme> getList() {
        return this.a;
    }
}
