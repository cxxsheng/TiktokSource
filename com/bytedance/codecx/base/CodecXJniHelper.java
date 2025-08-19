package com.bytedance.codecx.base;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.UnsupportedEncodingException;
import java.util.Map;

/* loaded from: classes.dex */
public class CodecXJniHelper {
    public static Object getStringClass() {
        return String.class;
    }

    public static Object getKey(Map.Entry entry) {
        return entry.getKey();
    }

    public static Object getValue(Map.Entry entry) {
        return entry.getValue();
    }

    public static byte[] getStringBytes(String str) {
        try {
            return str.getBytes("utf-8");
        } catch (UnsupportedEncodingException e) {
            CatcherTrace.reportThrowable(e, "c.b.codecx.ba.CodecXJniHelper", "getStringBytes", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
            throw new RuntimeException("utf-8 is unsupported");
        }
    }
}
