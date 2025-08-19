package com.ss.android.ugc.aweme.shortvideo.ui;

import X.C0RW9;
import X.InterfaceC701290RWa;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class StickerPoi implements Serializable {
    public static final C0RW9 Companion = new Object() { // from class: X.0RW9
    };
    public final String doorplateLevelId;
    public final String id;
    public final boolean isDoorplateLevel;
    public final boolean isIop;

    public final Object[] LIZ() {
        return new Object[]{this.id, Boolean.valueOf(this.isIop)};
    }

    public final StickerPoi copy(String id, boolean z) {
        Intrinsics.checkNotNullParameter(id, "id");
        return new StickerPoi(id, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof StickerPoi) {
            return CheckNpe.checkEqual(((StickerPoi) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("StickerPoi:%s,%s", LIZ());
    }

    public final String getDoorplateLevelId() {
        return this.doorplateLevelId;
    }

    public final String getId() {
        return this.id;
    }

    public final boolean isDoorplateLevel() {
        return this.isDoorplateLevel;
    }

    public final boolean isIop() {
        return this.isIop;
    }

    @JvmStatic
    public static final void register(InterfaceC701290RWa mapping) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(mapping, "mapping");
        mapping.LIZ(StickerPoi.class, "extra_key_sticker_poi");
    }

    public StickerPoi(String id, boolean z) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.id = id;
        this.isIop = z;
        boolean z2 = false;
        if (z && id.length() > 0 && !Intrinsics.areEqual(id, "0")) {
            z2 = true;
        }
        this.isDoorplateLevel = z2;
        this.doorplateLevelId = z2 ? id : null;
    }
}
