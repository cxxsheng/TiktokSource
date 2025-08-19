package com.bytedance.retrofit2.mime;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.UnsupportedEncodingException;

/* loaded from: classes3.dex */
public class TypedString extends TypedByteArray {
    @Override // com.bytedance.retrofit2.mime.TypedByteArray
    public String toString() {
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("TypedString[");
            sb.append(new String(getBytes(), "UTF-8"));
            sb.append("]");
            return StringBuilderCache.release(sb);
        } catch (UnsupportedEncodingException e) {
            CatcherTrace.reportThrowable(e, "c.b.ret.mim.TypedString", "tstr", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
            throw new AssertionError("Must be able to decode UTF-8");
        }
    }

    public TypedString(String str) {
        super("text/plain; charset=UTF-8", convertToBytes(str), new String[0]);
    }

    public static byte[] convertToBytes(String str) {
        try {
            return str.getBytes("UTF-8");
        } catch (UnsupportedEncodingException e) {
            CatcherTrace.reportThrowable(e, "c.b.ret.mim.TypedString", "con1tbyt1", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }
}
