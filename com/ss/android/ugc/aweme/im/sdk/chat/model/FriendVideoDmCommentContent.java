package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C0IFD;
import X.C1740710vI2;
import android.content.res.Resources;
import com.bytedance.im.core.model.Message;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class FriendVideoDmCommentContent extends BaseContent {

    @SerializedName("aweme_id")
    public String awemeId;

    @SerializedName("cover_url")
    public UrlModel coverUrl;

    @SerializedName("default_content")
    public String defaultContent;

    @SerializedName("display_content")
    public String displayContent;

    @SerializedName("media_type")
    public int mediaType;

    @SerializedName("receiver_hint_cn")
    public String receiverHintCN;

    @SerializedName("receiver_hint_en")
    public String receiverHintEN;

    @SerializedName("replace1_cn")
    public String replace1CN;

    @SerializedName("replace1_en")
    public String replace1EN;

    @SerializedName("sender_hint_cn")
    public String senderHintCN;

    @SerializedName("sender_hint_en")
    public String senderHintEN;

    @SerializedName("uid_list")
    public ArrayList<Object> uidList;
    public int version;

    public final String getAwemeId() {
        return this.awemeId;
    }

    public final UrlModel getCoverUrl() {
        return this.coverUrl;
    }

    public final String getDefaultContent() {
        return this.defaultContent;
    }

    public final String getDisplayContent() {
        return this.displayContent;
    }

    public final int getMediaType() {
        return this.mediaType;
    }

    public final String getReceiverHintCN() {
        return this.receiverHintCN;
    }

    public final String getReceiverHintEN() {
        return this.receiverHintEN;
    }

    public final String getReplace1CN() {
        return this.replace1CN;
    }

    public final String getReplace1EN() {
        return this.replace1EN;
    }

    public final String getSenderHintCN() {
        return this.senderHintCN;
    }

    public final String getSenderHintEN() {
        return this.senderHintEN;
    }

    public final ArrayList<Object> getUidList() {
        return this.uidList;
    }

    public final int getVersion() {
        return this.version;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint() throws Resources.NotFoundException {
        String str = this.senderHintCN;
        if (str == null) {
            String string = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f11496b);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        return str;
    }

    public final void setAwemeId(String str) {
        this.awemeId = str;
    }

    public final void setCoverUrl(UrlModel urlModel) {
        this.coverUrl = urlModel;
    }

    public final void setDefaultContent(String str) {
        this.defaultContent = str;
    }

    public final void setDisplayContent(String str) {
        this.displayContent = str;
    }

    public final void setMediaType(int i) {
        this.mediaType = i;
    }

    public final void setReceiverHintCN(String str) {
        this.receiverHintCN = str;
    }

    public final void setReceiverHintEN(String str) {
        this.receiverHintEN = str;
    }

    public final void setReplace1CN(String str) {
        this.replace1CN = str;
    }

    public final void setReplace1EN(String str) {
        this.replace1EN = str;
    }

    public final void setSenderHintCN(String str) {
        this.senderHintCN = str;
    }

    public final void setSenderHintEN(String str) {
        this.senderHintEN = str;
    }

    public final void setUidList(ArrayList<Object> arrayList) {
        this.uidList = arrayList;
    }

    public final void setVersion(int i) {
        this.version = i;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String wrapMsgHint(boolean z, boolean z2, String str, int i, Message message) {
        String str2;
        if (z) {
            if (C0IFD.LIZIZ()) {
                str2 = this.receiverHintCN;
            } else {
                str2 = this.replace1EN;
            }
        } else if (C0IFD.LIZIZ()) {
            str2 = this.senderHintCN;
        } else {
            str2 = this.senderHintEN;
        }
        if (str2 == null) {
            return "";
        }
        return str2;
    }
}
