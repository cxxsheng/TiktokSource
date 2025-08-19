package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C0FEA;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMShareMsgHintV2OptExp;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ShareEmojiResourceContent extends BaseContent {
    public static final Companion Companion = new Companion();

    @SerializedName("cover_url")
    public String coverUrl;

    @SerializedName("desc")
    public String desc;

    @SerializedName("push_detail")
    public String pushDetail;

    @SerializedName("emoji_resource_id")
    public long resourceId;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    public final String getCoverUrl() {
        return this.coverUrl;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getPushDetail() {
        return this.pushDetail;
    }

    public final long getResourceId() {
        return this.resourceId;
    }

    public final String getTitle() {
        return this.title;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public SharePackage generateSharePackage() {
        SharePackage.Builder builder = new SharePackage.Builder();
        builder.itemType("emoji_resource");
        String str = this.title;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        builder.getClass();
        builder.LIZJ = str;
        String str3 = this.desc;
        if (str3 == null) {
            str3 = "";
        }
        builder.LIZLLL = str3;
        String str4 = this.coverUrl;
        if (str4 != null) {
            str2 = str4;
        }
        builder.LJ = str2;
        SharePackage sharePackage = new SharePackage(builder);
        sharePackage.getExtras().putLong("emoji_resource_id", this.resourceId);
        return sharePackage;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint() {
        if (IMShareMsgHintV2OptExp.LIZIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C0FEA.LIZ(R.string.__res_0x7f1149de));
            sb.append(' ');
            sb.append(this.title);
            return StringBuilderCache.release(sb);
        }
        if (IMShareMsgHintV2OptExp.LIZJ()) {
            return C0FEA.LIZ(R.string.__res_0x7f1149de);
        }
        return C0FEA.LIZIZ(R.string.__res_0x7f1149dd, this.title);
    }

    public final void setCoverUrl(String str) {
        this.coverUrl = str;
    }

    public final void setDesc(String str) {
        this.desc = str;
    }

    public final void setPushDetail(String str) {
        this.pushDetail = str;
    }

    public final void setResourceId(long j) {
        this.resourceId = j;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public static final class Companion {
        public final ShareEmojiResourceContent fromSharePackage(SharePackage sharePackage) {
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            ShareEmojiResourceContent shareEmojiResourceContent = new ShareEmojiResourceContent();
            shareEmojiResourceContent.setType(11200);
            shareEmojiResourceContent.setTitle(sharePackage.getTitle());
            shareEmojiResourceContent.setDesc(sharePackage.getDescription());
            shareEmojiResourceContent.setCoverUrl(sharePackage.getUrl());
            shareEmojiResourceContent.setPushDetail(sharePackage.getTitle());
            shareEmojiResourceContent.setResourceId(sharePackage.getExtras().getLong("emoji_resource_id"));
            return shareEmojiResourceContent;
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String wrapMsgHint(boolean z, boolean z2, String str, int i, Message message) {
        return getMsgHint();
    }
}
