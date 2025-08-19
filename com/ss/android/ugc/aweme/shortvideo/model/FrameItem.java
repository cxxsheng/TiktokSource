package com.ss.android.ugc.aweme.shortvideo.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.creative.CreativeSuppressCheck;
import com.tt.miniapphost.AppbrandHostConstants;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class FrameItem implements Serializable {
    public static final Companion Companion = new Companion();

    @CreativeSuppressCheck
    public FrameItemCropInfo cropInfo;

    @CreativeSuppressCheck
    public final int index;

    @CreativeSuppressCheck
    public boolean isCropped;

    @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
    public final String path;

    @CreativeSuppressCheck
    public final Float rotate;

    @SerializedName("timeStamp")
    public long timeStamp;

    @CreativeSuppressCheck
    public final int type;

    public static final class Companion {
    }

    public final FrameItem copy(String path, int i, int i2, boolean z, FrameItemCropInfo frameItemCropInfo, Float f) {
        Intrinsics.checkNotNullParameter(path, "path");
        return new FrameItem(path, i, i2, z, frameItemCropInfo, f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FrameItem)) {
            return false;
        }
        FrameItem frameItem = (FrameItem) obj;
        return Intrinsics.areEqual(this.path, frameItem.path) && this.type == frameItem.type && this.index == frameItem.index && this.isCropped == frameItem.isCropped && Intrinsics.areEqual(this.cropInfo, frameItem.cropInfo) && Intrinsics.areEqual((Object) this.rotate, (Object) frameItem.rotate);
    }

    public int hashCode() {
        int iHashCode = ((((((this.path.hashCode() * 31) + this.type) * 31) + this.index) * 31) + (this.isCropped ? 1231 : 1237)) * 31;
        FrameItemCropInfo frameItemCropInfo = this.cropInfo;
        int iHashCode2 = (iHashCode + (frameItemCropInfo == null ? 0 : frameItemCropInfo.hashCode())) * 31;
        Float f = this.rotate;
        return iHashCode2 + (f != null ? f.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FrameItem(path=");
        sb.append(this.path);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", index=");
        sb.append(this.index);
        sb.append(", isCropped=");
        sb.append(this.isCropped);
        sb.append(", cropInfo=");
        sb.append(this.cropInfo);
        sb.append(", rotate=");
        sb.append(this.rotate);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final FrameItemCropInfo getCropInfo() {
        return this.cropInfo;
    }

    public final int getIndex() {
        return this.index;
    }

    public final String getPath() {
        return this.path;
    }

    public final Float getRotate() {
        return this.rotate;
    }

    public final long getTimeStamp() {
        return this.timeStamp;
    }

    public final int getType() {
        return this.type;
    }

    public final boolean isCropped() {
        return this.isCropped;
    }

    public final void setCropInfo(FrameItemCropInfo frameItemCropInfo) {
        this.cropInfo = frameItemCropInfo;
    }

    public final void setCropped(boolean z) {
        this.isCropped = z;
    }

    public final void setTimeStamp(long j) {
        this.timeStamp = j;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FrameItem(String path) {
        this(path, 1, -1, false, null, null);
        Intrinsics.checkNotNullParameter(path, "path");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FrameItem(String path, int i) {
        this(path, i, -1, false, null, null);
        Intrinsics.checkNotNullParameter(path, "path");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FrameItem(String path, int i, int i2) {
        this(path, i, i2, false, null, null);
        Intrinsics.checkNotNullParameter(path, "path");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FrameItem(String path, int i, int i2, boolean z) {
        this(path, i, i2, z, null, null);
        Intrinsics.checkNotNullParameter(path, "path");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FrameItem(String path, int i, int i2, boolean z, FrameItemCropInfo frameItemCropInfo) {
        this(path, i, i2, z, frameItemCropInfo, null);
        Intrinsics.checkNotNullParameter(path, "path");
    }

    public FrameItem(String path, int i, int i2, boolean z, FrameItemCropInfo frameItemCropInfo, Float f) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.path = path;
        this.type = i;
        this.index = i2;
        this.isCropped = z;
        this.cropInfo = frameItemCropInfo;
        this.rotate = f;
        this.timeStamp = -1L;
    }
}
