package com.bytedane.aweme.map.api.data;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class MapStyle {
    public static final Companion Companion = new Companion();
    public static final MapStyle NEARBY_MAP_MODE = new MapStyle(true, "map_mode_style/style.data", "map_mode_style/style_extra.data");
    public final boolean isAssetsPath;
    public final String styleData;
    public final String styleExtra;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.isAssetsPath), this.styleData, this.styleExtra};
    }

    public final MapStyle copy(boolean z, String styleData, String styleExtra) {
        Intrinsics.checkNotNullParameter(styleData, "styleData");
        Intrinsics.checkNotNullParameter(styleExtra, "styleExtra");
        return new MapStyle(z, styleData, styleExtra);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MapStyle) {
            return CheckNpe.checkEqual(((MapStyle) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("MapStyle:%s,%s,%s", getObjects());
    }

    public static final class Companion {
        public final MapStyle getNEARBY_MAP_MODE() {
            return MapStyle.NEARBY_MAP_MODE;
        }
    }

    public final String getStyleData() {
        return this.styleData;
    }

    public final String getStyleExtra() {
        return this.styleExtra;
    }

    public final boolean isAssetsPath() {
        return this.isAssetsPath;
    }

    public MapStyle(boolean z, String styleData, String styleExtra) {
        Intrinsics.checkNotNullParameter(styleData, "styleData");
        Intrinsics.checkNotNullParameter(styleExtra, "styleExtra");
        this.isAssetsPath = z;
        this.styleData = styleData;
        this.styleExtra = styleExtra;
    }
}
