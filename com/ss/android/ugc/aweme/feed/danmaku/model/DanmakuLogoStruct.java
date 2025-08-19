package com.ss.android.ugc.aweme.feed.danmaku.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class DanmakuLogoStruct {

    @SerializedName("height")
    public final int height;

    @SerializedName("url")
    public final List<String> url;

    @SerializedName("width")
    public final int width;

    private Object[] getObjects() {
        return new Object[]{this.url, Integer.valueOf(this.width), Integer.valueOf(this.height)};
    }

    public final DanmakuLogoStruct copy(List<String> url, int i, int i2) {
        Intrinsics.checkNotNullParameter(url, "url");
        return new DanmakuLogoStruct(url, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DanmakuLogoStruct) {
            return CheckNpe.checkEqual(((DanmakuLogoStruct) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("DanmakuLogoStruct:%s,%s,%s", getObjects());
    }

    public final int getHeight() {
        return this.height;
    }

    public final List<String> getUrl() {
        return this.url;
    }

    public final int getWidth() {
        return this.width;
    }

    public DanmakuLogoStruct() {
        this(CollectionsKt__CollectionsKt.emptyList(), 1, 1);
    }

    public DanmakuLogoStruct(List<String> url, int i, int i2) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.url = url;
        this.width = i;
        this.height = i2;
    }
}
