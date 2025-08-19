package com.ss.android.ugc.aweme.im.sdk.chat.model;

import android.os.Bundle;
import com.bytedance.im.core.model.Message;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class ModularNoticeReplyContent extends BaseContent {
    public static final Companion Companion = new Companion();

    @SerializedName("light_replace_name")
    public String lightReplaceName;

    @SerializedName("light_replace_notice_type")
    public int lightReplaceNoticeType;

    @SerializedName("light_replace_ref_content_text")
    public String lightReplaceRefContentText;

    @SerializedName("ref_text")
    public String refText;

    @SerializedName("gd_label")
    public String schema;

    @SerializedName("text")
    public String text;

    public final String getLightReplaceName() {
        return this.lightReplaceName;
    }

    public final int getLightReplaceNoticeType() {
        return this.lightReplaceNoticeType;
    }

    public final String getLightReplaceRefContentText() {
        return this.lightReplaceRefContentText;
    }

    public final String getRefText() {
        return this.refText;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getText() {
        return this.text;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public SharePackage generateSharePackage() {
        SharePackage.Builder builder = new SharePackage.Builder();
        builder.itemType("");
        builder.getClass();
        return new SharePackage(builder);
    }

    public final void setLightReplaceName(String str) {
        this.lightReplaceName = str;
    }

    public final void setLightReplaceNoticeType(int i) {
        this.lightReplaceNoticeType = i;
    }

    public final void setLightReplaceRefContentText(String str) {
        this.lightReplaceRefContentText = str;
    }

    public final void setRefText(String str) {
        this.refText = str;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public static final class Companion {
        public final ModularNoticeReplyContent obtain(Bundle bundle, String messageText) {
            String string;
            String string2;
            String string3;
            Intrinsics.checkNotNullParameter(messageText, "messageText");
            ModularNoticeReplyContent modularNoticeReplyContent = new ModularNoticeReplyContent();
            String string4 = null;
            if (bundle != null) {
                string = bundle.getString("ref_text");
            } else {
                string = null;
            }
            modularNoticeReplyContent.setRefText(string);
            modularNoticeReplyContent.setText(messageText);
            if (bundle != null) {
                string2 = bundle.getString("schema");
            } else {
                string2 = null;
            }
            modularNoticeReplyContent.setSchema(string2);
            if (bundle != null) {
                string3 = bundle.getString("light_replace_name");
            } else {
                string3 = null;
            }
            modularNoticeReplyContent.setLightReplaceName(string3);
            if (bundle != null) {
                string4 = bundle.getString("light_replace_ref_content_text");
            }
            modularNoticeReplyContent.setLightReplaceRefContentText(string4);
            int i = 0;
            if (bundle != null) {
                i = bundle.getInt("light_replace_notice_type", 0);
            }
            modularNoticeReplyContent.setLightReplaceNoticeType(i);
            modularNoticeReplyContent.type = 13400;
            return modularNoticeReplyContent;
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String wrapMsgHint(boolean z, boolean z2, String str, int i, Message message) {
        String str2 = this.text;
        this.msgHint = str2;
        if (str2 == null) {
            return "";
        }
        return str2;
    }
}
