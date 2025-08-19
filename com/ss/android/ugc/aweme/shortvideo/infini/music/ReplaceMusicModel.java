package com.ss.android.ugc.aweme.shortvideo.infini.music;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class ReplaceMusicModel implements Serializable {
    public final String awemeCover;
    public final String awemeId;
    public final Integer awemeType;
    public final String enterMethod;
    public final Boolean goToMainAfterChange;
    public final Boolean isImageBeat;
    public final String originMusicId;
    public final String videoId;
    public final String voiceVid;

    public final ReplaceMusicModel copy(String str, String str2, String str3, String str4, Integer num, String str5, Boolean bool, Boolean bool2, String str6) {
        return new ReplaceMusicModel(str, str2, str3, str4, num, str5, bool, bool2, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReplaceMusicModel)) {
            return false;
        }
        ReplaceMusicModel replaceMusicModel = (ReplaceMusicModel) obj;
        return Intrinsics.areEqual(this.awemeId, replaceMusicModel.awemeId) && Intrinsics.areEqual(this.videoId, replaceMusicModel.videoId) && Intrinsics.areEqual(this.awemeCover, replaceMusicModel.awemeCover) && Intrinsics.areEqual(this.voiceVid, replaceMusicModel.voiceVid) && Intrinsics.areEqual(this.awemeType, replaceMusicModel.awemeType) && Intrinsics.areEqual(this.originMusicId, replaceMusicModel.originMusicId) && Intrinsics.areEqual(this.goToMainAfterChange, replaceMusicModel.goToMainAfterChange) && Intrinsics.areEqual(this.isImageBeat, replaceMusicModel.isImageBeat) && Intrinsics.areEqual(this.enterMethod, replaceMusicModel.enterMethod);
    }

    public int hashCode() {
        String str = this.awemeId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.videoId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.awemeCover;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.voiceVid;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.awemeType;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        String str5 = this.originMusicId;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Boolean bool = this.goToMainAfterChange;
        int iHashCode7 = (iHashCode6 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.isImageBeat;
        int iHashCode8 = (iHashCode7 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str6 = this.enterMethod;
        return iHashCode8 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReplaceMusicModel(awemeId=");
        sb.append(this.awemeId);
        sb.append(", videoId=");
        sb.append(this.videoId);
        sb.append(", awemeCover=");
        sb.append(this.awemeCover);
        sb.append(", voiceVid=");
        sb.append(this.voiceVid);
        sb.append(", awemeType=");
        sb.append(this.awemeType);
        sb.append(", originMusicId=");
        sb.append(this.originMusicId);
        sb.append(", goToMainAfterChange=");
        sb.append(this.goToMainAfterChange);
        sb.append(", isImageBeat=");
        sb.append(this.isImageBeat);
        sb.append(", enterMethod=");
        sb.append(this.enterMethod);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAwemeCover() {
        return this.awemeCover;
    }

    public final String getAwemeId() {
        return this.awemeId;
    }

    public final Integer getAwemeType() {
        return this.awemeType;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final Boolean getGoToMainAfterChange() {
        return this.goToMainAfterChange;
    }

    public final String getOriginMusicId() {
        return this.originMusicId;
    }

    public final String getVideoId() {
        return this.videoId;
    }

    public final String getVoiceVid() {
        return this.voiceVid;
    }

    public final Boolean isImageBeat() {
        return this.isImageBeat;
    }

    public ReplaceMusicModel() {
        this(null, null, null, null, null, null, null, null, null);
    }

    public ReplaceMusicModel(String str, String str2, String str3, String str4, Integer num, String str5, Boolean bool, Boolean bool2, String str6) {
        this.awemeId = str;
        this.videoId = str2;
        this.awemeCover = str3;
        this.voiceVid = str4;
        this.awemeType = num;
        this.originMusicId = str5;
        this.goToMainAfterChange = bool;
        this.isImageBeat = bool2;
        this.enterMethod = str6;
    }
}
