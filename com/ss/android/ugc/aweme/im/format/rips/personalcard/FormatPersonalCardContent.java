package com.ss.android.ugc.aweme.im.format.rips.personalcard;

import X.C1707510uQU;
import X.C1740710vI2;
import com.bytedance.im.core.model.Message;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class FormatPersonalCardContent extends BaseContent {

    @SerializedName("avatar_url")
    public UrlModel avatarUrl;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content;

    @SerializedName("nickname")
    public String nickName;

    @SerializedName("tag")
    public List<String> tag;

    @SerializedName("tag_list")
    public List<C1707510uQU> tagList;

    public final UrlModel getAvatarUrl() {
        return this.avatarUrl;
    }

    public final String getContent() {
        return this.content;
    }

    public final String getNickName() {
        return this.nickName;
    }

    public final List<String> getTag() {
        return this.tag;
    }

    public final List<C1707510uQU> getTagList() {
        return this.tagList;
    }

    public final void setAvatarUrl(UrlModel urlModel) {
        this.avatarUrl = urlModel;
    }

    public final void setContent(String str) {
        this.content = str;
    }

    public final void setNickName(String str) {
        this.nickName = str;
    }

    public final void setTag(List<String> list) {
        this.tag = list;
    }

    public final void setTagList(List<C1707510uQU> list) {
        this.tagList = list;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String wrapMsgHint(boolean z, boolean z2, String str, int i, Message message) {
        String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f1132f0);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
