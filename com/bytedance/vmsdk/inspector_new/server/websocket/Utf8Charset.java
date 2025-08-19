package com.bytedance.vmsdk.inspector_new.server.websocket;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
public class Utf8Charset {
    public static final Charset INSTANCE = Charset.forName("UTF-8");

    public static String decodeUTF8(byte[] bArr) {
        return new String(bArr, INSTANCE);
    }

    public static byte[] encodeUTF8(String str) {
        try {
            return str.getBytes("UTF-8");
        } catch (UnsupportedEncodingException e) {
            CatcherTrace.reportThrowable(e, "c.b.vms.ins15.ser4.web3.Utf8Charset", "encodeUTF8", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }
}
