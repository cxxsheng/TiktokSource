package com.ss.android.ugc.aweme.dsp.collect.lunaAlbum;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LunaMyArtistStateStruct implements Serializable {

    @SerializedName("is_collected")
    public Boolean isCollected;

    public final LunaMyArtistStateStruct copy(Boolean bool) {
        return new LunaMyArtistStateStruct(bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LunaMyArtistStateStruct) && Intrinsics.areEqual(this.isCollected, ((LunaMyArtistStateStruct) obj).isCollected);
    }

    public int hashCode() {
        Boolean bool = this.isCollected;
        if (bool == null) {
            return 0;
        }
        return bool.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LunaMyArtistStateStruct(isCollected=");
        sb.append(this.isCollected);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean isCollected() {
        return this.isCollected;
    }

    public LunaMyArtistStateStruct() {
        this(null);
    }

    public final void setCollected(Boolean bool) {
        this.isCollected = bool;
    }

    public LunaMyArtistStateStruct(Boolean bool) {
        this.isCollected = bool;
    }
}
