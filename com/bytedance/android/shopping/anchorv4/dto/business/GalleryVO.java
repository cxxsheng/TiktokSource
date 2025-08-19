package com.bytedance.android.shopping.anchorv4.dto.business;

import X.C326600CkR;
import X.C329160CoZ;
import com.coremedia.iso.boxes.MetaBox;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS838S0100000_7;

/* loaded from: classes53.dex */
public final class GalleryVO implements Serializable {
    public static final C326600CkR Companion = new Object() { // from class: X.0CkR
    };

    @SerializedName("bottom")
    public final GalleryBottom bottom;

    @SerializedName("config")
    public final GalleryConfig config;
    public final Lazy hasBottomButton$delegate;
    public final Lazy hasSkuPreview$delegate;

    @SerializedName(MetaBox.TYPE)
    public final C329160CoZ meta;

    @SerializedName("pendants")
    public final GalleryPendants pendants;

    public final GalleryBottom getBottom() {
        return this.bottom;
    }

    public final GalleryConfig getConfig() {
        return this.config;
    }

    public final C329160CoZ getMeta() {
        return this.meta;
    }

    public final GalleryPendants getPendants() {
        return this.pendants;
    }

    public GalleryVO() {
        this(null, null, null, null);
    }

    public final boolean getHasBottomButton() {
        return ((Boolean) this.hasBottomButton$delegate.getValue()).booleanValue();
    }

    public final boolean getHasSkuPreview() {
        return ((Boolean) this.hasSkuPreview$delegate.getValue()).booleanValue();
    }

    public GalleryVO(GalleryBottom galleryBottom, GalleryPendants galleryPendants, GalleryConfig galleryConfig, C329160CoZ c329160CoZ) {
        this.bottom = galleryBottom;
        this.pendants = galleryPendants;
        this.config = galleryConfig;
        this.meta = c329160CoZ;
        this.hasSkuPreview$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 383));
        this.hasBottomButton$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 382));
    }
}
