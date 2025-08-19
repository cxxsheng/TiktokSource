package com.bytedance.bdp.appbase.network.mime;

import com.bytedance.bdp.appbase.network.DigestUtil;
import com.bytedance.bdp.serviceapi.defaults.network.BdpRequestBody;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;
import java.io.OutputStream;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public class ByteArrayRequestBody extends BdpRequestBody {
    public final byte[] LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    @Override // com.bytedance.bdp.serviceapi.defaults.network.BdpRequestBody
    public final String contentType() {
        return this.LIZJ;
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.network.BdpRequestBody
    public final String fileName() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.network.BdpRequestBody
    public final long length() {
        return this.LIZ.length;
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.network.BdpRequestBody
    public final String md5() {
        return DigestUtil.INSTANCE.md5Hex(this.LIZ);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ByteArrayRequestBody(bytes=");
        sb.append(this.LIZ.length);
        sb.append(", fileName=");
        sb.append(this.LIZIZ);
        sb.append(", realContentType='");
        sb.append(this.LIZJ);
        sb.append("')");
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.network.BdpRequestBody
    public final void writeTo(OutputStream output) throws IOException {
        Intrinsics.checkNotNullParameter(output, "output");
        output.write(this.LIZ);
    }

    public ByteArrayRequestBody(String str, byte[] bytes, String str2) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        this.LIZ = bytes;
        this.LIZIZ = str2;
        if (str == null) {
            if (str2 != null && str2.length() != 0) {
                str = "application/octet-stream";
            } else {
                str = "application/unknown";
            }
        }
        this.LIZJ = str;
    }
}
