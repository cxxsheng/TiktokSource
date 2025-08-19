package com.bytedance.common.wschannel.channel.impl.ok.ws;

import com.bytedance.memoryx.StringBuilderCache;
import okio.Buffer;
import okio.ByteString;

/* loaded from: classes47.dex */
public final class WebSocketProtocol {
    public WebSocketProtocol() {
        throw new AssertionError("No instances.");
    }

    public static void validateCloseCode(int i) {
        String strCloseCodeExceptionMessage = closeCodeExceptionMessage(i);
        if (strCloseCodeExceptionMessage == null) {
        } else {
            throw new IllegalArgumentException(strCloseCodeExceptionMessage);
        }
    }

    public static String acceptHeader(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("258EAFA5-E914-47DA-95CA-C5AB0DC85B11");
        return ByteString.encodeUtf8(StringBuilderCache.release(sb)).sha1().base64();
    }

    public static String closeCodeExceptionMessage(int i) {
        if (i >= 1000 && i < 5000) {
            if (i >= 1004) {
                if (i <= 1006 || (i >= 1012 && i <= 2999)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Code ");
                    sb.append(i);
                    sb.append(" is reserved and may not be used.");
                    return StringBuilderCache.release(sb);
                }
                return null;
            }
            return null;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Code must be in range [1000,5000): ");
        sb2.append(i);
        return StringBuilderCache.release(sb2);
    }

    public static void toggleMask(Buffer.UnsafeCursor unsafeCursor, byte[] bArr) {
        int length = bArr.length;
        int i = 0;
        do {
            byte[] bArr2 = unsafeCursor.data;
            int i2 = unsafeCursor.start;
            int i3 = unsafeCursor.end;
            while (i2 < i3) {
                int i4 = i % length;
                bArr2[i2] = (byte) (bArr2[i2] ^ bArr[i4]);
                i2++;
                i = i4 + 1;
            }
        } while (unsafeCursor.next() != -1);
    }
}
