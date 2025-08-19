package com.ss.android.ugc.aweme.bizmodule.c2feed.dislike.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class NearbyDislikeDimension {

    @SerializedName("entities")
    public final List<NearbyDislikeEntity> entities;

    @SerializedName("text")
    public final String text;

    public final NearbyDislikeDimension copy(String str, List<NearbyDislikeEntity> list) {
        return new NearbyDislikeDimension(str, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NearbyDislikeDimension)) {
            return false;
        }
        NearbyDislikeDimension nearbyDislikeDimension = (NearbyDislikeDimension) obj;
        return Intrinsics.areEqual(this.text, nearbyDislikeDimension.text) && Intrinsics.areEqual(this.entities, nearbyDislikeDimension.entities);
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<NearbyDislikeEntity> list = this.entities;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyDislikeDimension(text=");
        sb.append(this.text);
        sb.append(", entities=");
        sb.append(this.entities);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<NearbyDislikeEntity> getEntities() {
        return this.entities;
    }

    public final String getText() {
        return this.text;
    }

    public NearbyDislikeDimension() {
        this("", CollectionsKt__CollectionsKt.emptyList());
    }

    public NearbyDislikeDimension(String str, List<NearbyDislikeEntity> list) {
        this.text = str;
        this.entities = list;
    }
}
