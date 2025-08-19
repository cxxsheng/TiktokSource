package com.bytedance.bdp.appbase.base.network;

import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.bdp.serviceapi.defaults.network.BdpMediaType;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.nio.charset.Charset;

/* loaded from: classes21.dex */
public abstract class BdpRequestBody {
    public long contentLength() {
        return -1L;
    }

    public abstract BdpMediaType contentType();

    public abstract byte[] toBytes();

    public static BdpRequestBody create(final BdpMediaType bdpMediaType, final byte[] bArr) {
        if (bArr != null) {
            return new BdpRequestBody() { // from class: com.bytedance.bdp.appbase.base.network.BdpRequestBody.1
                @Override // com.bytedance.bdp.appbase.base.network.BdpRequestBody
                public BdpMediaType contentType() {
                    return bdpMediaType;
                }

                @Override // com.bytedance.bdp.appbase.base.network.BdpRequestBody
                public byte[] toBytes() {
                    return bArr;
                }

                @Override // com.bytedance.bdp.appbase.base.network.BdpRequestBody
                public long contentLength() {
                    return bArr.length;
                }
            };
        }
        throw new NullPointerException("content == null");
    }

    public static BdpRequestBody create(final BdpMediaType bdpMediaType, final File file) {
        if (file != null) {
            return new BdpRequestBody() { // from class: com.bytedance.bdp.appbase.base.network.BdpRequestBody.3
                @Override // com.bytedance.bdp.appbase.base.network.BdpRequestBody
                public BdpMediaType contentType() {
                    return bdpMediaType;
                }

                @Override // com.bytedance.bdp.appbase.base.network.BdpRequestBody
                public long contentLength() {
                    return file.length();
                }

                @Override // com.bytedance.bdp.appbase.base.network.BdpRequestBody
                public byte[] toBytes() {
                    byte[] bytes = IOUtils.readBytes(file.getAbsolutePath());
                    if (bytes == null) {
                        return new byte[0];
                    }
                    return bytes;
                }
            };
        }
        throw new NullPointerException("content == null");
    }

    public static BdpRequestBody create(final BdpMediaType bdpMediaType, String str) {
        Charset charsetForName = Charset.forName("UTF-8");
        if (bdpMediaType != null && (charsetForName = bdpMediaType.charset()) == null) {
            charsetForName = Charset.forName("UTF-8");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(bdpMediaType);
            sb.append("; charset=utf-8");
            bdpMediaType = BdpMediaType.parse(StringBuilderCache.release(sb));
        }
        final byte[] bytes = str.getBytes(charsetForName);
        return new BdpRequestBody() { // from class: com.bytedance.bdp.appbase.base.network.BdpRequestBody.2
            @Override // com.bytedance.bdp.appbase.base.network.BdpRequestBody
            public BdpMediaType contentType() {
                return bdpMediaType;
            }

            @Override // com.bytedance.bdp.appbase.base.network.BdpRequestBody
            public byte[] toBytes() {
                return bytes;
            }

            @Override // com.bytedance.bdp.appbase.base.network.BdpRequestBody
            public long contentLength() {
                return bytes.length;
            }
        };
    }
}
