package com.ss.android.ugc.aweme.services.publish;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class PublishOutput {
    public final String creationId;
    public final String filePath;
    public final boolean isCommercialMusic;
    public final boolean isOriginalSound;
    public final String microAppId;
    public final String musicId;
    public final String mvThemeId;
    public final String savedLocation;
    public final String stickersId;
    public final String topIdsByVideo;

    @Deprecated(message = "Try to use creationId instead")
    public static /* synthetic */ void getFilePath$annotations() {
    }

    public final PublishOutput copy(String str, String str2, String str3, boolean z, boolean z2, String str4, String str5, String str6, String str7, String str8) {
        return new PublishOutput(str, str2, str3, z, z2, str4, str5, str6, str7, str8);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PublishOutput)) {
            return false;
        }
        PublishOutput publishOutput = (PublishOutput) obj;
        return Intrinsics.areEqual(this.creationId, publishOutput.creationId) && Intrinsics.areEqual(this.filePath, publishOutput.filePath) && Intrinsics.areEqual(this.musicId, publishOutput.musicId) && this.isCommercialMusic == publishOutput.isCommercialMusic && this.isOriginalSound == publishOutput.isOriginalSound && Intrinsics.areEqual(this.stickersId, publishOutput.stickersId) && Intrinsics.areEqual(this.mvThemeId, publishOutput.mvThemeId) && Intrinsics.areEqual(this.topIdsByVideo, publishOutput.topIdsByVideo) && Intrinsics.areEqual(this.savedLocation, publishOutput.savedLocation) && Intrinsics.areEqual(this.microAppId, publishOutput.microAppId);
    }

    public int hashCode() {
        String str = this.creationId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.filePath;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.musicId;
        int iHashCode3 = (((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + (this.isCommercialMusic ? 1231 : 1237)) * 31) + (this.isOriginalSound ? 1231 : 1237)) * 31;
        String str4 = this.stickersId;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.mvThemeId;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.topIdsByVideo;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.savedLocation;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.microAppId;
        return iHashCode7 + (str8 != null ? str8.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PublishOutput(creationId=");
        sb.append(this.creationId);
        sb.append(", filePath=");
        sb.append(this.filePath);
        sb.append(", musicId=");
        sb.append(this.musicId);
        sb.append(", isCommercialMusic=");
        sb.append(this.isCommercialMusic);
        sb.append(", isOriginalSound=");
        sb.append(this.isOriginalSound);
        sb.append(", stickersId=");
        sb.append(this.stickersId);
        sb.append(", mvThemeId=");
        sb.append(this.mvThemeId);
        sb.append(", topIdsByVideo=");
        sb.append(this.topIdsByVideo);
        sb.append(", savedLocation=");
        sb.append(this.savedLocation);
        sb.append(", microAppId=");
        sb.append(this.microAppId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCreationId() {
        return this.creationId;
    }

    public final String getFilePath() {
        return this.filePath;
    }

    public final String getMicroAppId() {
        return this.microAppId;
    }

    public final String getMusicId() {
        return this.musicId;
    }

    public final String getMvThemeId() {
        return this.mvThemeId;
    }

    public final String getSavedLocation() {
        return this.savedLocation;
    }

    public final String getStickersId() {
        return this.stickersId;
    }

    public final String getTopIdsByVideo() {
        return this.topIdsByVideo;
    }

    public final boolean isCommercialMusic() {
        return this.isCommercialMusic;
    }

    public final boolean isOriginalSound() {
        return this.isOriginalSound;
    }

    public PublishOutput(String str, String str2, String str3, boolean z, boolean z2, String str4, String str5, String str6, String str7, String str8) {
        this.creationId = str;
        this.filePath = str2;
        this.musicId = str3;
        this.isCommercialMusic = z;
        this.isOriginalSound = z2;
        this.stickersId = str4;
        this.mvThemeId = str5;
        this.topIdsByVideo = str6;
        this.savedLocation = str7;
        this.microAppId = str8;
    }
}
