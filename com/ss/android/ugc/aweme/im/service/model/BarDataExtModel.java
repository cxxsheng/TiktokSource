package com.ss.android.ugc.aweme.im.service.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class BarDataExtModel {

    @SerializedName("key")
    public final String key;

    @SerializedName("link")
    public final String link;

    @SerializedName("type")
    public final int placeHolderType;

    @SerializedName("value")
    public final String value;

    private Object[] getObjects() {
        return new Object[]{this.key, Integer.valueOf(this.placeHolderType), this.value, this.link};
    }

    public final BarDataExtModel copy(String key, int i, String value, String link) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(link, "link");
        return new BarDataExtModel(key, i, value, link);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BarDataExtModel) {
            return CheckNpe.checkEqual(((BarDataExtModel) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("BarDataExtModel:%s,%s,%s,%s", getObjects());
    }

    public final String getKey() {
        return this.key;
    }

    public final String getLink() {
        return this.link;
    }

    public final int getPlaceHolderType() {
        return this.placeHolderType;
    }

    public final String getValue() {
        return this.value;
    }

    public BarDataExtModel() {
        this("", 2, "", "");
    }

    public BarDataExtModel(String key, int i, String value, String link) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(link, "link");
        this.key = key;
        this.placeHolderType = i;
        this.value = value;
        this.link = link;
    }
}
