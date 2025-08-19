package com.ss.android.ugc.aweme.poi.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class PoiCouponActivityStruct implements Serializable {

    @SerializedName("id")
    public final String id;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final Object[] LIZ() {
        return new Object[]{this.id, this.title};
    }

    public final PoiCouponActivityStruct copy(String id, String title) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        return new PoiCouponActivityStruct(id, title);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PoiCouponActivityStruct) {
            return CheckNpe.checkEqual(((PoiCouponActivityStruct) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PoiCouponActivityStruct:%s,%s", LIZ());
    }

    public final String getId() {
        return this.id;
    }

    public final String getTitle() {
        return this.title;
    }

    public PoiCouponActivityStruct(String id, String title) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        this.id = id;
        this.title = title;
    }
}
