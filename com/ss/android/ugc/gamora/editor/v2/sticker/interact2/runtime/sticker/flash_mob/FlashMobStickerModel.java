package com.ss.android.ugc.gamora.editor.v2.sticker.interact2.runtime.sticker.flash_mob;

import X.C733290Siq;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class FlashMobStickerModel {
    public FlashMobInfoStruct bizModel;
    public final C733290Siq uiConfig;

    private Object[] getObjects() {
        return new Object[]{this.uiConfig, this.bizModel};
    }

    public final FlashMobStickerModel copy(C733290Siq uiConfig, FlashMobInfoStruct bizModel) {
        Intrinsics.checkNotNullParameter(uiConfig, "uiConfig");
        Intrinsics.checkNotNullParameter(bizModel, "bizModel");
        return new FlashMobStickerModel(uiConfig, bizModel);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FlashMobStickerModel) {
            return CheckNpe.checkEqual(((FlashMobStickerModel) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("FlashMobStickerModel:%s,%s", getObjects());
    }

    public final FlashMobInfoStruct getBizModel() {
        return this.bizModel;
    }

    public final C733290Siq getUiConfig() {
        return this.uiConfig;
    }

    public FlashMobStickerModel() {
        this(new C733290Siq(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0, 0, false, false, false, false, false, false, false, false, false, false, false, false, null, null, false, 0L, false, false, false, false, 0, -1, 2047), new FlashMobInfoStruct());
    }

    public final void setBizModel(FlashMobInfoStruct flashMobInfoStruct) {
        Intrinsics.checkNotNullParameter(flashMobInfoStruct, "<set-?>");
        this.bizModel = flashMobInfoStruct;
    }

    public FlashMobStickerModel(C733290Siq uiConfig, FlashMobInfoStruct bizModel) {
        Intrinsics.checkNotNullParameter(uiConfig, "uiConfig");
        Intrinsics.checkNotNullParameter(bizModel, "bizModel");
        this.uiConfig = uiConfig;
        this.bizModel = bizModel;
    }
}
