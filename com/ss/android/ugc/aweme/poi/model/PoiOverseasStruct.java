package com.ss.android.ugc.aweme.poi.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PoiOverseasStruct implements Serializable {

    @SerializedName("is_overseas_user")
    public Boolean isOverseasUser;

    public final PoiOverseasStruct copy(Boolean bool) {
        return new PoiOverseasStruct(bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PoiOverseasStruct) && Intrinsics.areEqual(this.isOverseasUser, ((PoiOverseasStruct) obj).isOverseasUser);
    }

    public int hashCode() {
        Boolean bool = this.isOverseasUser;
        if (bool == null) {
            return 0;
        }
        return bool.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiOverseasStruct(isOverseasUser=");
        sb.append(this.isOverseasUser);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean isOverseasUser() {
        return this.isOverseasUser;
    }

    public PoiOverseasStruct() {
        this(null);
    }

    public final void setOverseasUser(Boolean bool) {
        this.isOverseasUser = bool;
    }

    public PoiOverseasStruct(Boolean bool) {
        this.isOverseasUser = bool;
    }
}
