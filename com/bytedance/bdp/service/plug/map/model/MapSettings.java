package com.bytedance.bdp.service.plug.map.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes4.dex */
public final class MapSettings {
    public final boolean hideMapLogo;
    public final boolean useTextureMap;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.useTextureMap), Boolean.valueOf(this.hideMapLogo)};
    }

    public final MapSettings copy(boolean z, boolean z2) {
        return new MapSettings(z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MapSettings) {
            return CheckNpe.checkEqual(((MapSettings) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("MapSettings:%s,%s", getObjects());
    }

    public final boolean getHideMapLogo() {
        return this.hideMapLogo;
    }

    public final boolean getUseTextureMap() {
        return this.useTextureMap;
    }

    public MapSettings() {
        this(false, true);
    }

    public MapSettings(boolean z, boolean z2) {
        this.useTextureMap = z;
        this.hideMapLogo = z2;
    }
}
