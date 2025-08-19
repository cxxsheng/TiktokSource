package com.bytedance.creationkit.domainservice.model;

import com.bytedance.ilasdk.jni.AEFlipMode;
import com.bytedance.ilasdk.jni.AEPixelFormat;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class ILAImageBuffer {
    public final byte[] data;
    public final AEFlipMode flipMode;
    public final AEPixelFormat format;
    public final long frame;
    public final int height;
    public final boolean isLastFrame;
    public final boolean isSpecialFrame;
    public final int rotate;
    public final int width;

    public final ILAImageBuffer copy(int i, int i2, long j, AEPixelFormat format, int i3, AEFlipMode flipMode, byte[] bArr, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(flipMode, "flipMode");
        return new ILAImageBuffer(i, i2, j, format, i3, flipMode, bArr, z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ILAImageBuffer)) {
            return false;
        }
        ILAImageBuffer iLAImageBuffer = (ILAImageBuffer) obj;
        return this.width == iLAImageBuffer.width && this.height == iLAImageBuffer.height && this.frame == iLAImageBuffer.frame && this.format == iLAImageBuffer.format && this.rotate == iLAImageBuffer.rotate && this.flipMode == iLAImageBuffer.flipMode && Intrinsics.areEqual(this.data, iLAImageBuffer.data) && this.isSpecialFrame == iLAImageBuffer.isSpecialFrame && this.isLastFrame == iLAImageBuffer.isLastFrame;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int i = ((this.width * 31) + this.height) * 31;
        long j = this.frame;
        int iHashCode = (((((((i + ((int) (j ^ (j >>> 32)))) * 31) + this.format.hashCode()) * 31) + this.rotate) * 31) + this.flipMode.hashCode()) * 31;
        byte[] bArr = this.data;
        int iHashCode2 = (iHashCode + (bArr == null ? 0 : Arrays.hashCode(bArr))) * 31;
        boolean z = this.isSpecialFrame;
        int i2 = z;
        if (z != 0) {
            i2 = 1;
        }
        return ((iHashCode2 + i2) * 31) + (this.isLastFrame ? 1 : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ILAImageBuffer(width=");
        sb.append(this.width);
        sb.append(", height=");
        sb.append(this.height);
        sb.append(", frame=");
        sb.append(this.frame);
        sb.append(", format=");
        sb.append(this.format);
        sb.append(", rotate=");
        sb.append(this.rotate);
        sb.append(", flipMode=");
        sb.append(this.flipMode);
        sb.append(", data=");
        sb.append(Arrays.toString(this.data));
        sb.append(", isSpecialFrame=");
        sb.append(this.isSpecialFrame);
        sb.append(", isLastFrame=");
        sb.append(this.isLastFrame);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final byte[] getData() {
        return this.data;
    }

    public final AEFlipMode getFlipMode() {
        return this.flipMode;
    }

    public final AEPixelFormat getFormat() {
        return this.format;
    }

    public final long getFrame() {
        return this.frame;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getRotate() {
        return this.rotate;
    }

    public final int getWidth() {
        return this.width;
    }

    public final boolean isLastFrame() {
        return this.isLastFrame;
    }

    public final boolean isSpecialFrame() {
        return this.isSpecialFrame;
    }

    public ILAImageBuffer() {
        this(0, 0, 0L, AEPixelFormat.RGBA8UNORM, 0, AEFlipMode.FLIP_NONE, null, false, false);
    }

    public final String getSimpleInfo() {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pts:");
        sb.append(this.frame);
        sb.append(",width:");
        sb.append(this.width);
        sb.append(",height:");
        sb.append(this.height);
        sb.append(",rotate:");
        sb.append(this.rotate);
        sb.append(",byteDataSize:");
        byte[] bArr = this.data;
        if (bArr == null) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(bArr.length);
        }
        sb.append(numValueOf);
        sb.append(",isSpecialFrame:");
        sb.append(this.isSpecialFrame);
        sb.append(",isLastFrame:");
        sb.append(this.isLastFrame);
        return StringBuilderCache.release(sb);
    }

    public ILAImageBuffer(int i, int i2, long j, AEPixelFormat format, int i3, AEFlipMode flipMode, byte[] bArr, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(flipMode, "flipMode");
        this.width = i;
        this.height = i2;
        this.frame = j;
        this.format = format;
        this.rotate = i3;
        this.flipMode = flipMode;
        this.data = bArr;
        this.isSpecialFrame = z;
        this.isLastFrame = z2;
    }
}
