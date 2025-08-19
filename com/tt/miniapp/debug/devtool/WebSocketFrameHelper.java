package com.tt.miniapp.debug.devtool;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* loaded from: classes40.dex */
public final class WebSocketFrameHelper {
    public static final WebSocketFrameHelper INSTANCE = new WebSocketFrameHelper();

    public final WebSocketFrame createBinaryFrame(byte[] payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        return createSimpleFrame((byte) 2, payload);
    }

    public final WebSocketFrame createTextFrame(String payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        byte[] bytes = payload.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return createSimpleFrame((byte) 1, bytes);
    }

    private final WebSocketFrame createSimpleFrame(byte b, byte[] bArr) {
        return createSimpleFrame(b, bArr, bArr.length);
    }

    public final WebSocketFrame createPingFrame(byte[] payload, int i) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        return createSimpleFrame((byte) 9, payload, i);
    }

    public final WebSocketFrame createPongFrame(byte[] payload, int i) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        return createSimpleFrame((byte) 10, payload, i);
    }

    public final WebSocketFrame createCloseFrame(int i, String str) {
        byte[] bytes;
        int length;
        if (str != null) {
            bytes = str.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            length = bytes.length + 2;
        } else {
            bytes = null;
            length = 2;
        }
        byte[] bArr = new byte[length];
        bArr[0] = (byte) ((i >> 8) & 255);
        bArr[1] = (byte) (i & 255);
        if (bytes != null) {
            System.arraycopy(bytes, 0, bArr, 2, bytes.length);
        }
        return createSimpleFrame((byte) 8, bArr);
    }

    private final WebSocketFrame createSimpleFrame(byte b, byte[] bArr, int i) {
        WebSocketFrame webSocketFrame = new WebSocketFrame();
        webSocketFrame.fin = true;
        webSocketFrame.hasMask = false;
        webSocketFrame.opcode = b;
        webSocketFrame.payloadLen = i;
        webSocketFrame.payloadData = bArr;
        return webSocketFrame;
    }
}
