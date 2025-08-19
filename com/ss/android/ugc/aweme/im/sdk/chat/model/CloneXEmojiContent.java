package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C1739600vGF;
import X.C1740710vI2;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.emoji.mob.EmojiBusinessMobHelper;
import com.ss.android.ugc.aweme.emoji.model.CloneXEmoji;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Lazy;

/* loaded from: classes29.dex */
public class CloneXEmojiContent extends EmojiContent {

    @SerializedName("sticker_id")
    public String cloneXEmojiId;

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent
    public UrlModel getLocalUrl(Message message) {
        return null;
    }

    public String getCloneXEmojiId() {
        return this.cloneXEmojiId;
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
    public CloneXEmojiContent copyWithoutRef() {
        CloneXEmojiContent cloneXEmojiContent = new CloneXEmojiContent();
        cloneXEmojiContent.type = this.type;
        cloneXEmojiContent.setUrl(this.url);
        cloneXEmojiContent.setImageId(getImageId());
        cloneXEmojiContent.setDisplayName(getDisplayName());
        cloneXEmojiContent.setImageType(getImageType());
        cloneXEmojiContent.setPackageId(getPackageId());
        cloneXEmojiContent.setVersion(getVersion());
        cloneXEmojiContent.emojiType = this.emojiType;
        cloneXEmojiContent.stickerType = this.stickerType;
        cloneXEmojiContent.setWidth(this.width);
        cloneXEmojiContent.setHeight(this.height);
        cloneXEmojiContent.setType(MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME);
        cloneXEmojiContent.setCloneXEmojiId(getCloneXEmojiId());
        return cloneXEmojiContent;
    }

    public void setCloneXEmojiId(String str) {
        this.cloneXEmojiId = str;
    }

    public static CloneXEmojiContent obtain(Emoji emoji) {
        CloneXEmojiContent cloneXEmojiContent = new CloneXEmojiContent();
        cloneXEmojiContent.setUrl(emoji.getAnimateUrl());
        cloneXEmojiContent.setImageId(emoji.getId());
        cloneXEmojiContent.setDisplayName(C1739600vGF.LIZIZ(emoji));
        cloneXEmojiContent.setImageType(emoji.getAnimateType());
        cloneXEmojiContent.setPackageId(emoji.getResourcesId());
        cloneXEmojiContent.setVersion(emoji.getVersion());
        Lazy lazy = EmojiBusinessMobHelper.LIZ;
        cloneXEmojiContent.emojiType = EmojiBusinessMobHelper.LJJIII(Integer.valueOf(emoji.getStickerType()));
        cloneXEmojiContent.stickerType = emoji.getStickerType();
        cloneXEmojiContent.setWidth(emoji.getWidth());
        cloneXEmojiContent.setHeight(emoji.getHeight());
        cloneXEmojiContent.setType(MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME);
        if (emoji instanceof CloneXEmoji) {
            cloneXEmojiContent.setCloneXEmojiId(((CloneXEmoji) emoji).getStickerId());
        }
        return cloneXEmojiContent;
    }
}
