package com.ss.android.ecom.pigeon.depend.http.typedoutput;

import X.C19888512ky;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.IOException;
import java.io.OutputStream;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;

/* loaded from: classes35.dex */
public final class MultipartTypedOutput implements TypedOutput {
    public final List<C19888512ky> LIZ;
    public final byte[] LIZIZ;
    public final String LIZJ;
    public long LIZLLL;

    @Override // com.ss.android.ecom.pigeon.depend.http.typedoutput.TypedOutput
    public final String fileName() {
        return null;
    }

    @Override // com.ss.android.ecom.pigeon.depend.http.typedoutput.TypedOutput
    public final long length() {
        return this.LIZLLL;
    }

    @Override // com.ss.android.ecom.pigeon.depend.http.typedoutput.TypedOutput
    public String mimeType() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("multipart/form-data; boundary=");
        sb.append(this.LIZJ);
        return StringBuilderCache.release(sb);
    }

    public MultipartTypedOutput() {
        String string = UUID.randomUUID().toString();
        this.LIZ = new LinkedList();
        this.LIZJ = string;
        this.LIZIZ = LIZ(string, false, true);
        this.LIZLLL = r0.length;
    }

    @Override // com.ss.android.ecom.pigeon.depend.http.typedoutput.TypedOutput
    public void writeTo(OutputStream outputStream) throws IOException {
        for (C19888512ky c19888512ky : this.LIZ) {
            c19888512ky.LIZ();
            outputStream.write(c19888512ky.LJFF);
            outputStream.write(c19888512ky.LJI);
            c19888512ky.LIZ.writeTo(outputStream);
        }
        outputStream.write(this.LIZIZ);
    }

    public void addPart(String str, TypedOutput typedOutput) {
        if (str != null) {
            if (typedOutput != null) {
                C19888512ky c19888512ky = new C19888512ky(str, typedOutput, this.LIZJ, this.LIZ.isEmpty());
                ((LinkedList) this.LIZ).add(c19888512ky);
                c19888512ky.LIZ();
                if (typedOutput.length() > -1) {
                    long length = typedOutput.length() + c19888512ky.LJFF.length + c19888512ky.LJI.length;
                    if (length != -1) {
                        long j = this.LIZLLL;
                        if (j != -1) {
                            this.LIZLLL = j + length;
                            return;
                        }
                        return;
                    }
                }
                this.LIZLLL = -1L;
                return;
            }
            throw new NullPointerException("Part body must not be null.");
        }
        throw new NullPointerException("Part name must not be null.");
    }

    public static byte[] LIZ(String str, boolean z, boolean z2) {
        try {
            StringBuilder sb = new StringBuilder(str.length() + 8);
            if (!z) {
                sb.append("\r\n");
            }
            sb.append("--");
            sb.append(str);
            if (z2) {
                sb.append("--");
            }
            sb.append("\r\n");
            return sb.toString().getBytes("UTF-8");
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.dep.ht.typedoutput.MultipartTypedOutput", "bubou2", "java/io/IOException", ProfileManager.VERSION);
            throw new RuntimeException("Unable to write multipart boundary", e);
        }
    }
}
