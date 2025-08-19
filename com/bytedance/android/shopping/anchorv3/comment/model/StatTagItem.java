package com.bytedance.android.shopping.anchorv3.comment.model;

import X.C20563915Ry;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class StatTagItem implements Serializable {
    public static final C20563915Ry Companion = new C20563915Ry();
    public final long count;
    public final long id;
    public boolean isStat;
    public final String name;
    public final String originName;
    public final long sentiment;
    public final String tagName;
    public long tagVersion;

    public final StatTagItem copy(long j, long j2, String name, String tagName, long j3, boolean z, String originName, long j4) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(tagName, "tagName");
        Intrinsics.checkNotNullParameter(originName, "originName");
        return new StatTagItem(j, j2, name, tagName, j3, z, originName, j4);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StatTagItem(id=");
        sb.append(this.id);
        sb.append(", count=");
        sb.append(this.count);
        sb.append(", name=");
        sb.append(this.name);
        sb.append(", tagName=");
        sb.append(this.tagName);
        sb.append(", sentiment=");
        sb.append(this.sentiment);
        sb.append(", isStat=");
        sb.append(this.isStat);
        sb.append(", originName=");
        sb.append(this.originName);
        sb.append(", tagVersion=");
        sb.append(this.tagVersion);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long getCount() {
        return this.count;
    }

    public final long getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getOriginName() {
        return this.originName;
    }

    public final long getSentiment() {
        return this.sentiment;
    }

    public final String getTagName() {
        return this.tagName;
    }

    public final long getTagVersion() {
        return this.tagVersion;
    }

    public final boolean isStat() {
        return this.isStat;
    }

    public StatTagItem() {
        this(-1L, -1L, "", "", -2L, true, "", 0L);
    }

    public int hashCode() {
        int i;
        long j = this.id;
        int i2 = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.count;
        int iHashCode = (((((i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.name.hashCode()) * 31) + this.tagName.hashCode()) * 31;
        long j3 = this.sentiment;
        int i3 = (iHashCode + ((int) ((j3 >>> 32) ^ j3))) * 31;
        if (this.isStat) {
            i = 1231;
        } else {
            i = 1237;
        }
        return ((i3 + i) * 31) + this.originName.hashCode();
    }

    public final void setStat(boolean z) {
        this.isStat = z;
    }

    public final void setTagVersion(long j) {
        this.tagVersion = j;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof StatTagItem) || this != obj) {
            return false;
        }
        StatTagItem statTagItem = (StatTagItem) obj;
        if (this.id != statTagItem.id || this.count != statTagItem.count || !Intrinsics.areEqual(this.name, statTagItem.name) || !Intrinsics.areEqual(this.tagName, statTagItem.tagName) || this.sentiment != statTagItem.sentiment || this.isStat != statTagItem.isStat || !Intrinsics.areEqual(this.originName, statTagItem.originName)) {
            return false;
        }
        return true;
    }

    public StatTagItem(long j, long j2, String name, String tagName, long j3, boolean z, String originName, long j4) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(tagName, "tagName");
        Intrinsics.checkNotNullParameter(originName, "originName");
        this.id = j;
        this.count = j2;
        this.name = name;
        this.tagName = tagName;
        this.sentiment = j3;
        this.isStat = z;
        this.originName = originName;
        this.tagVersion = j4;
    }
}
