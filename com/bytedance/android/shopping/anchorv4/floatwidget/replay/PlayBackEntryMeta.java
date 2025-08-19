package com.bytedance.android.shopping.anchorv4.floatwidget.replay;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PlayBackEntryMeta implements Serializable {

    @SerializedName("business_meta")
    public final PlayBackBusinessExtra businessMeta;

    @SerializedName("track_meta")
    public final Map<String, String> trackMeta;

    public final PlayBackEntryMeta copy(Map<String, String> map, PlayBackBusinessExtra playBackBusinessExtra) {
        return new PlayBackEntryMeta(map, playBackBusinessExtra);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PlayBackEntryMeta)) {
            return false;
        }
        PlayBackEntryMeta playBackEntryMeta = (PlayBackEntryMeta) obj;
        return Intrinsics.areEqual(this.trackMeta, playBackEntryMeta.trackMeta) && Intrinsics.areEqual(this.businessMeta, playBackEntryMeta.businessMeta);
    }

    public int hashCode() {
        Map<String, String> map = this.trackMeta;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        PlayBackBusinessExtra playBackBusinessExtra = this.businessMeta;
        return iHashCode + (playBackBusinessExtra != null ? playBackBusinessExtra.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayBackEntryMeta(trackMeta=");
        sb.append(this.trackMeta);
        sb.append(", businessMeta=");
        sb.append(this.businessMeta);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final PlayBackBusinessExtra getBusinessMeta() {
        return this.businessMeta;
    }

    public final Map<String, String> getTrackMeta() {
        return this.trackMeta;
    }

    public PlayBackEntryMeta() {
        this(null, null);
    }

    public PlayBackEntryMeta(Map<String, String> map, PlayBackBusinessExtra playBackBusinessExtra) {
        this.trackMeta = map;
        this.businessMeta = playBackBusinessExtra;
    }
}
