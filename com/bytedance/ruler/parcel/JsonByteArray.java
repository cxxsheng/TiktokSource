package com.bytedance.ruler.parcel;

import com.google.gson.JsonElement;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class JsonByteArray extends JsonElement {
    public final byte[] a;

    @Override // com.google.gson.JsonElement
    public final String toString() {
        return "JsonByteArray";
    }

    @Override // com.google.gson.JsonElement
    public final JsonElement deepCopy() {
        byte[] bArr = this.a;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        Intrinsics.checkExpressionValueIsNotNull(bArrCopyOf, "java.util.Arrays.copyOf(this, newSize)");
        return new JsonByteArray(bArrCopyOf);
    }

    public JsonByteArray(byte[] bArr) {
        this.a = bArr;
    }
}
