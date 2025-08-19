package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C0MIH;
import X.C1740710vI2;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes6.dex */
public class CommandShareContent extends BaseContent {

    @SerializedName("author_name")
    public String authorName;

    @SerializedName("cover_url")
    public UrlModel coverUrl;
    public boolean isSendMsg;

    @SerializedName("itemId")
    public String itemId;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    public String getAuthorName() {
        return this.authorName;
    }

    public UrlModel getCoverUrl() {
        return this.coverUrl;
    }

    public String getItemId() {
        return this.itemId;
    }

    public String getTitle() {
        return this.title;
    }

    public boolean isSendMsg() {
        return this.isSendMsg;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint() {
        if (this.isSendMsg) {
            return C1740710vI2.LIZJ().getString(R.string.__res_0x7f113d5a);
        }
        return C1740710vI2.LIZJ().getString(R.string.__res_0x7f113d58);
    }

    public void setAuthorName(String str) {
        this.authorName = str;
    }

    public void setCoverUrl(UrlModel urlModel) {
        this.coverUrl = urlModel;
    }

    public void setItemId(String str) {
        this.itemId = str;
    }

    public void setSendMsg(boolean z) {
        this.isSendMsg = z;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public static CommandShareContent obtain(C0MIH c0mih) {
        new CommandShareContent();
        throw null;
    }
}
