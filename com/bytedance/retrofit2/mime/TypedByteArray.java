package com.bytedance.retrofit2.mime;

import android.text.TextUtils;
import com.bytedance.frameworks.encryptor.EncryptorUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.mime.TTRequestCompressManager;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Arrays;

/* loaded from: classes21.dex */
public class TypedByteArray extends AbsTypedOutput implements TypedInput {
    public byte[] bytes;
    public final String fakeFileName;
    public final String mimeType;

    public byte[] getBytes() {
        return this.bytes;
    }

    @Override // com.bytedance.retrofit2.mime.AbsTypedOutput, com.bytedance.retrofit2.mime.TypedOutput, com.bytedance.retrofit2.mime.TypedInput
    public String mimeType() {
        return this.mimeType;
    }

    @Override // com.bytedance.retrofit2.mime.TypedInput
    public InputStream in() {
        return new ByteArrayInputStream(this.bytes);
    }

    @Override // com.bytedance.retrofit2.mime.AbsTypedOutput, com.bytedance.retrofit2.mime.TypedOutput
    public long length() {
        return this.bytes.length;
    }

    @Override // com.bytedance.retrofit2.mime.AbsTypedOutput, com.bytedance.retrofit2.mime.TypedOutput
    public String fileName() {
        if (TextUtils.isEmpty(this.fakeFileName)) {
            return null;
        }
        return this.fakeFileName;
    }

    @Override // com.bytedance.retrofit2.mime.AbsTypedOutput
    public byte[] getOriginBody() {
        return TTRequestCompressManager.decompressDataByType(this.bytes, this.mType, this.mOriginBodySize);
    }

    public int hashCode() {
        return (this.mimeType.hashCode() * 31) + Arrays.hashCode(this.bytes);
    }

    @Override // com.bytedance.retrofit2.mime.AbsTypedOutput, com.bytedance.retrofit2.mime.TypedOutput
    public String md5Stub() {
        byte[] bArr = this.bytes;
        if (bArr == null) {
            return null;
        }
        this.mBodyMd5Stub = DigestUtil.md5Hex(bArr);
        return this.mBodyMd5Stub;
    }

    @Override // com.bytedance.retrofit2.mime.AbsTypedOutput
    public boolean interceptRequestBody() {
        byte[] bArrLIZ;
        byte[] bArr = this.bytes;
        if (bArr == null || bArr.length > 102400 || (bArrLIZ = EncryptorUtil.LIZ(bArr, bArr.length)) == null) {
            return false;
        }
        this.bytes = bArrLIZ;
        this.mIsBodyEncrypted = true;
        return true;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TypedByteArray[length=");
        sb.append(length());
        sb.append("]");
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.retrofit2.mime.AbsTypedOutput, com.bytedance.retrofit2.mime.TypedOutput
    public void writeTo(OutputStream outputStream) throws IOException {
        outputStream.write(this.bytes);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        TypedByteArray typedByteArray = (TypedByteArray) obj;
        if (Arrays.equals(this.bytes, typedByteArray.bytes) && this.mimeType.equals(typedByteArray.mimeType)) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.retrofit2.mime.AbsTypedOutput
    public TTRequestCompressManager.CompressData compressRequestBody(String str, String str2, boolean z) {
        byte[] bArr = this.bytes;
        if (bArr == null) {
            return null;
        }
        TTRequestCompressManager.CompressData compressDataCompressBody = TTRequestCompressManager.compressBody(bArr, bArr.length, str, str2, z);
        if (compressDataCompressBody != null && compressDataCompressBody.data != null) {
            this.mOriginBodySize = this.bytes.length;
            this.bytes = compressDataCompressBody.data;
            this.mType = compressDataCompressBody.contentEncoding;
        }
        return compressDataCompressBody;
    }

    public TypedByteArray(String str, byte[] bArr, String... strArr) {
        String str2;
        if (strArr != null && strArr.length > 0) {
            str2 = strArr[0];
        } else {
            str2 = null;
        }
        if (str == null) {
            if (TextUtils.isEmpty(str2)) {
                str = "application/unknown";
            } else {
                str = "application/octet-stream";
            }
        }
        if (bArr != null) {
            this.mimeType = str;
            this.bytes = bArr;
            this.fakeFileName = str2;
            return;
        }
        throw new NullPointerException("bytes null");
    }
}
