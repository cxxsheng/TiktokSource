package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C0MPM;
import X.C1739600vGF;
import X.C1740710vI2;
import android.os.Bundle;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.model.XEmoji;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;

/* loaded from: classes29.dex */
public class StickerEmojiContent extends EmojiContent {

    @SerializedName("xmoji_id")
    public String xmojiId;

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent
    public UrlModel getLocalUrl(Message message) {
        return null;
    }

    public String getXmojiId() {
        return this.xmojiId;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public SharePackage generateSharePackage() {
        SharePackage sharePackageLIZ = C0MPM.LIZ("gif");
        Bundle extras = sharePackageLIZ.getExtras();
        extras.putSerializable("video_cover", getUrl());
        extras.putInt("aweme_type", getType());
        return sharePackageLIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[");
        sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113e99));
        sb.append("]");
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public StickerEmojiContent copyWithoutRef() {
        StickerEmojiContent stickerEmojiContent = new StickerEmojiContent();
        stickerEmojiContent.setUrl(this.url);
        stickerEmojiContent.setImageId(getImageId());
        stickerEmojiContent.setDisplayName(getDisplayName());
        stickerEmojiContent.setImageType(getImageType());
        stickerEmojiContent.setPackageId(getPackageId());
        stickerEmojiContent.setVersion(getVersion());
        stickerEmojiContent.setWidth(getWidth());
        stickerEmojiContent.setHeight(getHeight());
        stickerEmojiContent.setType(5101);
        stickerEmojiContent.setStickerType(getStickerType());
        stickerEmojiContent.setXmojiId(getXmojiId());
        return stickerEmojiContent;
    }

    public void setXmojiId(String str) {
        this.xmojiId = str;
    }

    public static StickerEmojiContent obtain(Emoji emoji) {
        StickerEmojiContent stickerEmojiContent = new StickerEmojiContent();
        stickerEmojiContent.setUrl(emoji.getAnimateUrl());
        stickerEmojiContent.setImageId(emoji.getId());
        stickerEmojiContent.setDisplayName(C1739600vGF.LIZIZ(emoji));
        stickerEmojiContent.setImageType(emoji.getAnimateType());
        stickerEmojiContent.setPackageId(emoji.getResourcesId());
        stickerEmojiContent.setVersion(emoji.getVersion());
        stickerEmojiContent.setWidth(emoji.getWidth());
        stickerEmojiContent.setHeight(emoji.getHeight());
        stickerEmojiContent.setType(5101);
        stickerEmojiContent.setStickerType(emoji.getStickerType());
        if (emoji instanceof XEmoji) {
            stickerEmojiContent.setXmojiId(((XEmoji) emoji).getXmojiId());
        }
        return stickerEmojiContent;
    }
}
