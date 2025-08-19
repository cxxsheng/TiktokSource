package com.ss.android.ugc.aweme.poi.model;

import X.C19905812nl;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class PoiSpuDisplayInfoStruct implements Serializable {
    public static final C19905812nl PoiSpuDisplayType = new Object() { // from class: X.12nl
    };

    @SerializedName("display_title")
    public final String display_title;

    @SerializedName("display_type")
    public final int display_type;

    public final PoiSpuDisplayInfoStruct copy(String str, int i) {
        return new PoiSpuDisplayInfoStruct(str, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiSpuDisplayInfoStruct)) {
            return false;
        }
        PoiSpuDisplayInfoStruct poiSpuDisplayInfoStruct = (PoiSpuDisplayInfoStruct) obj;
        return Intrinsics.areEqual(this.display_title, poiSpuDisplayInfoStruct.display_title) && this.display_type == poiSpuDisplayInfoStruct.display_type;
    }

    public int hashCode() {
        String str = this.display_title;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.display_type;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiSpuDisplayInfoStruct(display_title=");
        sb.append(this.display_title);
        sb.append(", display_type=");
        sb.append(this.display_type);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getDisplay_title() {
        return this.display_title;
    }

    public final int getDisplay_type() {
        return this.display_type;
    }

    public PoiSpuDisplayInfoStruct() {
        this(null, 0);
    }

    public PoiSpuDisplayInfoStruct(String str, int i) {
        this.display_title = str;
        this.display_type = i;
    }
}
