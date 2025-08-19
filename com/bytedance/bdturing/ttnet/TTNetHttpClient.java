package com.bytedance.bdturing.ttnet;

import X.C0HI3;
import X.C0HQO;
import X.C444390HNy;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.mime.DigestUtil;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.retrofit2.mime.TypedOutput;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Map;

/* loaded from: classes3.dex */
public class TTNetHttpClient implements C0HQO {
    public Context context;

    public TTNetHttpClient(Context context) {
        this.context = context;
    }

    @Override // X.C0HQO
    public byte[] get(String str, Map<String, String> map) throws IOException {
        C0HI3.LIZ(this.context, str, map);
        try {
            SsResponse<TypedInput> ssResponseExecute = C444390HNy.LIZ(str).doGet(true, str, null, C444390HNy.LIZIZ(map)).execute();
            if (ssResponseExecute.code() == 200) {
                InputStream inputStreamIn = ssResponseExecute.body().in();
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr = new byte[1024];
                while (true) {
                    int i = inputStreamIn.read(bArr);
                    if (i != -1) {
                        byteArrayOutputStream.write(bArr, 0, i);
                    } else {
                        return byteArrayOutputStream.toByteArray();
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.ttn.TTNetUtil", "exeg", "java/lang/Exception", ProfileManager.VERSION);
        }
        return new byte[0];
    }

    @Override // X.C0HQO
    public byte[] post(String str, Map<String, String> map, final byte[] bArr) throws IOException {
        C0HI3.LIZ(this.context, str, map);
        try {
            SsResponse<TypedInput> ssResponseExecute = C444390HNy.LIZ(str).doPost(str, null, new TypedOutput() { // from class: X.0HNz
                @Override // com.bytedance.retrofit2.mime.TypedOutput
                public final String fileName() {
                    return null;
                }

                @Override // com.bytedance.retrofit2.mime.TypedOutput, com.bytedance.retrofit2.mime.TypedInput
                public final String mimeType() {
                    return null;
                }

                @Override // com.bytedance.retrofit2.mime.TypedOutput
                public final long length() {
                    return bArr.length;
                }

                @Override // com.bytedance.retrofit2.mime.TypedOutput
                public final String md5Stub() {
                    byte[] bArr2 = bArr;
                    if (bArr2 == null) {
                        return null;
                    }
                    return DigestUtil.md5Hex(bArr2);
                }

                @Override // com.bytedance.retrofit2.mime.TypedOutput
                public final void writeTo(OutputStream outputStream) throws IOException {
                    outputStream.write(bArr);
                }
            }, C444390HNy.LIZIZ(map)).execute();
            if (ssResponseExecute.code() == 200) {
                InputStream inputStreamIn = ssResponseExecute.body().in();
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr2 = new byte[1024];
                while (true) {
                    int i = inputStreamIn.read(bArr2);
                    if (i != -1) {
                        byteArrayOutputStream.write(bArr2, 0, i);
                    } else {
                        return byteArrayOutputStream.toByteArray();
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.ttn.TTNetUtil", "exepo", "java/lang/Exception", ProfileManager.VERSION);
        }
        return new byte[0];
    }
}
