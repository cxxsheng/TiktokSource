package com.bytedance.android.shopping.anchorv4.dto.base;

import X.C20974083l;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.shopping.anchorv4.monitor.ImageMonitorMeta;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ImageModel implements Serializable {

    @SerializedName("border")
    public final Border border;

    @SerializedName("gecko_model")
    public final C20974083l gecko;
    public ImageMonitorMeta imageMonitorMeta;

    @SerializedName("native_model")
    public final LocalImage local;

    @SerializedName("url_model")
    public final ECUrlModel remote;

    @SerializedName("round_corner")
    public final int roundCorner;

    @SerializedName("tint_color")
    public final String tintColor;

    public final ImageModel copy(ECUrlModel eCUrlModel, LocalImage localImage, C20974083l c20974083l, int i, String str, ImageMonitorMeta imageMonitorMeta, Border border) {
        return new ImageModel(eCUrlModel, localImage, c20974083l, i, str, imageMonitorMeta, border);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImageModel)) {
            return false;
        }
        ImageModel imageModel = (ImageModel) obj;
        return Intrinsics.areEqual(this.remote, imageModel.remote) && Intrinsics.areEqual(this.local, imageModel.local) && Intrinsics.areEqual(this.gecko, imageModel.gecko) && this.roundCorner == imageModel.roundCorner && Intrinsics.areEqual(this.tintColor, imageModel.tintColor) && Intrinsics.areEqual(this.imageMonitorMeta, imageModel.imageMonitorMeta) && Intrinsics.areEqual(this.border, imageModel.border);
    }

    public int hashCode() {
        ECUrlModel eCUrlModel = this.remote;
        int iHashCode = (eCUrlModel == null ? 0 : eCUrlModel.hashCode()) * 31;
        LocalImage localImage = this.local;
        int iHashCode2 = (iHashCode + (localImage == null ? 0 : localImage.hashCode())) * 31;
        C20974083l c20974083l = this.gecko;
        int iHashCode3 = (((iHashCode2 + (c20974083l == null ? 0 : c20974083l.hashCode())) * 31) + this.roundCorner) * 31;
        String str = this.tintColor;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        ImageMonitorMeta imageMonitorMeta = this.imageMonitorMeta;
        int iHashCode5 = (iHashCode4 + (imageMonitorMeta == null ? 0 : imageMonitorMeta.hashCode())) * 31;
        Border border = this.border;
        return iHashCode5 + (border != null ? border.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImageModel(remote=");
        sb.append(this.remote);
        sb.append(", local=");
        sb.append(this.local);
        sb.append(", gecko=");
        sb.append(this.gecko);
        sb.append(", roundCorner=");
        sb.append(this.roundCorner);
        sb.append(", tintColor=");
        sb.append(this.tintColor);
        sb.append(", imageMonitorMeta=");
        sb.append(this.imageMonitorMeta);
        sb.append(", border=");
        sb.append(this.border);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Border getBorder() {
        return this.border;
    }

    public final C20974083l getGecko() {
        return this.gecko;
    }

    public final ImageMonitorMeta getImageMonitorMeta() {
        return this.imageMonitorMeta;
    }

    public final LocalImage getLocal() {
        return this.local;
    }

    public final ECUrlModel getRemote() {
        return this.remote;
    }

    public final int getRoundCorner() {
        return this.roundCorner;
    }

    public final String getTintColor() {
        return this.tintColor;
    }

    public ImageModel() {
        this(null, null, null, 0, null, null, null);
    }

    public final void setImageMonitorMeta(ImageMonitorMeta imageMonitorMeta) {
        this.imageMonitorMeta = imageMonitorMeta;
    }

    public ImageModel(ECUrlModel eCUrlModel, LocalImage localImage, C20974083l c20974083l, int i, String str, ImageMonitorMeta imageMonitorMeta, Border border) {
        this.remote = eCUrlModel;
        this.local = localImage;
        this.gecko = c20974083l;
        this.roundCorner = i;
        this.tintColor = str;
        this.imageMonitorMeta = imageMonitorMeta;
        this.border = border;
    }
}
