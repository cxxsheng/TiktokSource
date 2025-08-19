package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C1739600vGF;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.emoji.mob.EmojiBusinessMobHelper;
import com.ss.android.ugc.aweme.emoji.model.AudioEmoji;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.model.IMUrlModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Lazy;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class AudioEmojiContent extends EmojiContent {
    public static final Companion Companion = new Companion();

    @SerializedName("is_ugc")
    public int isUgc;

    @SerializedName("voice_duration")
    public long voiceDuration;

    @SerializedName("voice_file_type")
    public String voiceFileType;

    @SerializedName("voice_md5")
    public String voiceMd5;

    @SerializedName("voice_url")
    public IMUrlModel voiceUrl;

    @JvmStatic
    public static final AudioEmojiContent obtain(Emoji emoji) {
        return Companion.obtain(emoji);
    }

    public final long getVoiceDuration() {
        return this.voiceDuration;
    }

    public final String getVoiceFileType() {
        return this.voiceFileType;
    }

    public final String getVoiceMd5() {
        return this.voiceMd5;
    }

    public final IMUrlModel getVoiceUrl() {
        return this.voiceUrl;
    }

    public final int isUgc() {
        return this.isUgc;
    }

    public final boolean isUgcType() {
        if (this.isUgc == 1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public boolean isValid() {
        String str;
        if (this.voiceUrl == null || (str = this.voiceMd5) == null || str.length() == 0) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioEmojiContent(voiceUrl=");
        sb.append(this.voiceUrl);
        sb.append(", voiceMd5=");
        sb.append(this.voiceMd5);
        sb.append(", voiceDuration=");
        sb.append(this.voiceDuration);
        sb.append(", isUgc=");
        sb.append(this.isUgc);
        sb.append(", voiceFileType=");
        sb.append(this.voiceFileType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public AudioEmojiContent copyWithoutRef() {
        AudioEmojiContent audioEmojiContent = new AudioEmojiContent();
        audioEmojiContent.type = this.type;
        audioEmojiContent.setUrl(this.url);
        audioEmojiContent.setImageId(getImageId());
        audioEmojiContent.setEmojiId(getEmojiId());
        audioEmojiContent.setDisplayName(getDisplayName());
        audioEmojiContent.setImageType(getImageType());
        audioEmojiContent.setPackageId(getPackageId());
        audioEmojiContent.setVersion(getVersion());
        audioEmojiContent.emojiType = this.emojiType;
        audioEmojiContent.stickerType = this.stickerType;
        audioEmojiContent.setWidth(this.width);
        audioEmojiContent.setHeight(this.height);
        audioEmojiContent.setType(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE);
        audioEmojiContent.voiceDuration = this.voiceDuration;
        audioEmojiContent.voiceMd5 = this.voiceMd5;
        audioEmojiContent.voiceUrl = this.voiceUrl;
        audioEmojiContent.isUgc = this.isUgc;
        audioEmojiContent.voiceFileType = this.voiceFileType;
        return audioEmojiContent;
    }

    public final void setUgc(int i) {
        this.isUgc = i;
    }

    public final void setVoiceDuration(long j) {
        this.voiceDuration = j;
    }

    public final void setVoiceFileType(String str) {
        this.voiceFileType = str;
    }

    public final void setVoiceMd5(String str) {
        this.voiceMd5 = str;
    }

    public final void setVoiceUrl(IMUrlModel iMUrlModel) {
        this.voiceUrl = iMUrlModel;
    }

    public static final class Companion {
        @JvmStatic
        public final AudioEmojiContent obtain(Emoji emoji) {
            long jLongValue;
            Intrinsics.checkNotNullParameter(emoji, "emoji");
            AudioEmojiContent audioEmojiContent = new AudioEmojiContent();
            audioEmojiContent.setUrl(emoji.getAnimateUrl());
            audioEmojiContent.setImageId(emoji.getId());
            audioEmojiContent.setEmojiId(String.valueOf(emoji.getId()));
            audioEmojiContent.setDisplayName(C1739600vGF.LIZIZ(emoji));
            audioEmojiContent.setImageType(emoji.getAnimateType());
            audioEmojiContent.setPackageId(emoji.getResourcesId());
            audioEmojiContent.setVersion(emoji.getVersion());
            Lazy lazy = EmojiBusinessMobHelper.LIZ;
            audioEmojiContent.emojiType = EmojiBusinessMobHelper.LJJIII(Integer.valueOf(emoji.getStickerType()));
            audioEmojiContent.stickerType = emoji.getStickerType();
            audioEmojiContent.setWidth(emoji.getWidth());
            audioEmojiContent.setHeight(emoji.getHeight());
            audioEmojiContent.setType(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE);
            if (emoji instanceof AudioEmoji) {
                AudioEmoji audioEmoji = (AudioEmoji) emoji;
                Long voiceDuration = audioEmoji.getVoiceDuration();
                if (voiceDuration != null) {
                    jLongValue = voiceDuration.longValue();
                } else {
                    jLongValue = 0;
                }
                audioEmojiContent.setVoiceDuration(jLongValue);
                audioEmojiContent.setVoiceMd5(audioEmoji.getVoiceMd5());
                audioEmojiContent.setVoiceUrl(audioEmoji.getVoiceUrl());
                audioEmojiContent.setUgc(audioEmoji.isUgc());
                audioEmojiContent.setVoiceFileType(audioEmoji.getVoiceFileType());
                return audioEmojiContent;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("detailEmoji not audioEmoji, ");
            sb.append(emoji);
            IMLog.LIZJ(StringBuilderCache.release(sb));
            return audioEmojiContent;
        }
    }
}
