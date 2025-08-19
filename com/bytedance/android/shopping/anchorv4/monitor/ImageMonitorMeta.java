package com.bytedance.android.shopping.anchorv4.monitor;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ImageMonitorMeta implements Serializable {
    public final String imageBiz;
    public final String imageScene;

    public final Object[] LIZ() {
        return new Object[]{this.imageBiz, this.imageScene};
    }

    public final ImageMonitorMeta copy(String imageBiz, String imageScene) {
        Intrinsics.checkNotNullParameter(imageBiz, "imageBiz");
        Intrinsics.checkNotNullParameter(imageScene, "imageScene");
        return new ImageMonitorMeta(imageBiz, imageScene);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ImageMonitorMeta) {
            return CheckNpe.checkEqual(((ImageMonitorMeta) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ImageMonitorMeta:%s,%s", LIZ());
    }

    public final String getImageBiz() {
        return this.imageBiz;
    }

    public final String getImageScene() {
        return this.imageScene;
    }

    public ImageMonitorMeta(String imageBiz, String imageScene) {
        Intrinsics.checkNotNullParameter(imageBiz, "imageBiz");
        Intrinsics.checkNotNullParameter(imageScene, "imageScene");
        this.imageBiz = imageBiz;
        this.imageScene = imageScene;
    }
}
