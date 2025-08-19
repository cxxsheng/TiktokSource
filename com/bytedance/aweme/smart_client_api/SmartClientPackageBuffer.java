package com.bytedance.aweme.smart_client_api;

import android.graphics.Bitmap;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class SmartClientPackageBuffer {
    public final Bitmap bitmap;
    public final byte[] bytes;
    public final String descriptionJson;
    public final ByteBuffer directBuffer;
    public final boolean readonly;
    public final int size;

    public final Bitmap getBitmap() {
        return this.bitmap;
    }

    public final byte[] getBytes() {
        return this.bytes;
    }

    public final String getDescriptionJson() {
        return this.descriptionJson;
    }

    public final ByteBuffer getDirectBuffer() {
        return this.directBuffer;
    }

    public final boolean getReadonly() {
        return this.readonly;
    }

    public final int getSize() {
        return this.size;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SmartClientPackageBuffer(byte[] bArr, ByteBuffer byteBuffer, int i, boolean z, String descriptionJson) {
        this(bArr, byteBuffer, null, i, z, descriptionJson);
        Intrinsics.checkNotNullParameter(descriptionJson, "descriptionJson");
    }

    public SmartClientPackageBuffer(byte[] bArr, ByteBuffer byteBuffer, Bitmap bitmap, int i, boolean z, String descriptionJson) {
        Intrinsics.checkNotNullParameter(descriptionJson, "descriptionJson");
        this.bytes = bArr;
        this.directBuffer = byteBuffer;
        this.bitmap = bitmap;
        this.size = i;
        this.readonly = z;
        this.descriptionJson = descriptionJson;
    }
}
