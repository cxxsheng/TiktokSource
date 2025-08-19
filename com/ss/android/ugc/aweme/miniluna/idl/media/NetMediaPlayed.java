package com.ss.android.ugc.aweme.miniluna.idl.media;

import X.C403630FlO;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class NetMediaPlayed {
    public static final C403630FlO Companion = new Object() { // from class: X.0FlO
    };

    @SerializedName("duration")
    public int duration;

    @SerializedName("media_id")
    public String mediaID;

    @SerializedName("played_mills")
    public int playedMills;

    @SerializedName("type")
    public String type;

    public final NetMediaPlayed copy(int i, String mediaID, String str, int i2) {
        Intrinsics.checkNotNullParameter(mediaID, "mediaID");
        return new NetMediaPlayed(i, mediaID, str, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NetMediaPlayed)) {
            return false;
        }
        NetMediaPlayed netMediaPlayed = (NetMediaPlayed) obj;
        return this.playedMills == netMediaPlayed.playedMills && Intrinsics.areEqual(this.mediaID, netMediaPlayed.mediaID) && Intrinsics.areEqual(this.type, netMediaPlayed.type) && this.duration == netMediaPlayed.duration;
    }

    public int hashCode() {
        int iHashCode = ((this.playedMills * 31) + this.mediaID.hashCode()) * 31;
        String str = this.type;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.duration;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NetMediaPlayed(playedMills=");
        sb.append(this.playedMills);
        sb.append(", mediaID=");
        sb.append(this.mediaID);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", duration=");
        sb.append(this.duration);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getDuration() {
        return this.duration;
    }

    public final String getMediaID() {
        return this.mediaID;
    }

    public final int getPlayedMills() {
        return this.playedMills;
    }

    public final String getType() {
        return this.type;
    }

    public NetMediaPlayed() {
        this(-1, "", "", 0);
    }

    public final void setDuration(int i) {
        this.duration = i;
    }

    public final void setPlayedMills(int i) {
        this.playedMills = i;
    }

    public final void setType(String str) {
        this.type = str;
    }

    public final void setMediaID(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mediaID = str;
    }

    public NetMediaPlayed(int i, String mediaID, String str, int i2) {
        Intrinsics.checkNotNullParameter(mediaID, "mediaID");
        this.playedMills = i;
        this.mediaID = mediaID;
        this.type = str;
        this.duration = i2;
    }
}
