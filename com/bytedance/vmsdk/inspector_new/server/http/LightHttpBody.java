package com.bytedance.vmsdk.inspector_new.server.http;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;

/* loaded from: classes40.dex */
public abstract class LightHttpBody {
    public abstract int contentLength();

    public abstract String contentType();

    public abstract void writeTo(OutputStream outputStream);

    public static LightHttpBody create(final byte[] bArr, final String str) {
        return new LightHttpBody() { // from class: com.bytedance.vmsdk.inspector_new.server.http.LightHttpBody.1
            @Override // com.bytedance.vmsdk.inspector_new.server.http.LightHttpBody
            public int contentLength() {
                return bArr.length;
            }

            @Override // com.bytedance.vmsdk.inspector_new.server.http.LightHttpBody
            public String contentType() {
                return str;
            }

            @Override // com.bytedance.vmsdk.inspector_new.server.http.LightHttpBody
            public void writeTo(OutputStream outputStream) throws IOException {
                outputStream.write(bArr);
            }
        };
    }

    public static LightHttpBody create(String str, String str2) {
        try {
            return create(str.getBytes("UTF-8"), str2);
        } catch (UnsupportedEncodingException e) {
            CatcherTrace.reportThrowable(e, "c.b.vms.ins15.ser4.ht.LightHttpBody", "c", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }
}
