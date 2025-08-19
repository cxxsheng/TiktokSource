package com.minigame.merge.miniapp.mix.loading.entity;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class MaterialConfig {
    public final String backgroundImage;
    public final String backgroundVideo;
    public final String iconImage;

    private Object[] getObjects() {
        return new Object[]{this.backgroundImage, this.backgroundVideo, this.iconImage};
    }

    public final MaterialConfig copy(String backgroundImage, String backgroundVideo, String iconImage) {
        Intrinsics.checkNotNullParameter(backgroundImage, "backgroundImage");
        Intrinsics.checkNotNullParameter(backgroundVideo, "backgroundVideo");
        Intrinsics.checkNotNullParameter(iconImage, "iconImage");
        return new MaterialConfig(backgroundImage, backgroundVideo, iconImage);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MaterialConfig) {
            return CheckNpe.checkEqual(((MaterialConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("MaterialConfig:%s,%s,%s", getObjects());
    }

    public final String getBackgroundImage() {
        return this.backgroundImage;
    }

    public final String getBackgroundVideo() {
        return this.backgroundVideo;
    }

    public final String getIconImage() {
        return this.iconImage;
    }

    public MaterialConfig(String backgroundImage, String backgroundVideo, String iconImage) {
        Intrinsics.checkNotNullParameter(backgroundImage, "backgroundImage");
        Intrinsics.checkNotNullParameter(backgroundVideo, "backgroundVideo");
        Intrinsics.checkNotNullParameter(iconImage, "iconImage");
        this.backgroundImage = backgroundImage;
        this.backgroundVideo = backgroundVideo;
        this.iconImage = iconImage;
    }
}
