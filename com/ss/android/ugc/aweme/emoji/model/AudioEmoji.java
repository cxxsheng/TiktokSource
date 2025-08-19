package com.ss.android.ugc.aweme.emoji.model;

import X.C1734800v8V;
import X.C1746540vRR;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class AudioEmoji extends Emoji {
    public static final C1734800v8V Companion = new Object() { // from class: X.0v8V
    };

    @SerializedName("is_ugc")
    public int isUgc;

    @SerializedName("voice_md5")
    public Long voiceDuration;

    @SerializedName("voice_file_type")
    public String voiceFileType;

    @SerializedName("voice_duration")
    public String voiceMd5;

    @SerializedName("voice_url")
    public IMUrlModel voiceUrl;

    public final Long getVoiceDuration() {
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

    public final String findPlayUUid() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getId());
        sb.append('-');
        sb.append(this.voiceMd5);
        return StringBuilderCache.release(sb);
    }

    public final void setUgc(int i) {
        this.isUgc = i;
    }

    public final void setVoiceDuration(Long l) {
        this.voiceDuration = l;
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

    @Override // com.ss.android.ugc.aweme.emoji.model.Emoji
    public boolean isSameItem(Emoji emoji) {
        if (emoji == null || !(emoji instanceof AudioEmoji)) {
            return false;
        }
        AudioEmoji audioEmoji = (AudioEmoji) emoji;
        if (audioEmoji.getId() != getId() || !Intrinsics.areEqual(audioEmoji.voiceMd5, this.voiceMd5) || !Intrinsics.areEqual(audioEmoji.getStaticUrl(), getStaticUrl())) {
            return false;
        }
        return true;
    }

    public final C1746540vRR toPlaySource(String uuid, String from, int i) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(from, "from");
        IMUrlModel iMUrlModel = this.voiceUrl;
        Intrinsics.checkNotNull(iMUrlModel);
        return new C1746540vRR(i, this.voiceMd5, uuid, from, this.voiceDuration, iMUrlModel);
    }
}
