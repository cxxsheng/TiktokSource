package com.bytedance.bdp.appbase.network.mime;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.network.BdpRequestHelper;
import com.bytedance.bdp.appbase.network.DigestUtil;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.bdp.serviceapi.defaults.network.BdpRequestBody;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS564S0200000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public class MultipartRequestBody extends BdpRequestBody {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final LinkedList<MimePart> LIZLLL;
    public final byte[] LJ;
    public long LJFF;

    @Override // com.bytedance.bdp.serviceapi.defaults.network.BdpRequestBody
    public final String fileName() {
        return null;
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.network.BdpRequestBody
    public final long length() {
        return this.LJFF;
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.network.BdpRequestBody
    public final String contentType() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("multipart/form-data; boundary=");
        sb.append(this.LIZ);
        return StringBuilderCache.release(sb);
    }

    public MultipartRequestBody() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
        this.LIZ = string;
        this.LIZIZ = "MultipartRequestBody";
        this.LIZJ = "binary";
        this.LIZLLL = new LinkedList<>();
        this.LJ = LIZ(string, false, true);
        this.LJFF = r0.length;
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.network.BdpRequestBody
    public final String md5() throws IOException {
        ByteArrayOutputStream byteArrayOutputStream;
        String strMd5Hex = null;
        if (this.LJFF < 0) {
            return null;
        }
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                writeTo(byteArrayOutputStream);
                strMd5Hex = DigestUtil.INSTANCE.md5Hex(byteArrayOutputStream.toByteArray());
            } catch (Throwable th) {
                th = th;
                try {
                    CatcherTrace.reportThrowable(th, "c.b.bd.app.n.mim.mul28", "md", "java/lang/Throwable", ProfileManager.VERSION);
                    BdpLogger.e(this.LIZIZ, th);
                    return strMd5Hex;
                } finally {
                    IOUtils.close(byteArrayOutputStream);
                }
            }
        } catch (Throwable th2) {
            th = th2;
            byteArrayOutputStream = null;
        }
        return strMd5Hex;
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.network.BdpRequestBody
    public final void writeTo(OutputStream output) throws IOException {
        Intrinsics.checkNotNullParameter(output, "output");
        Iterator<MimePart> it = this.LIZLLL.iterator();
        while (it.hasNext()) {
            MimePart next = it.next();
            next.getClass();
            output.write((byte[]) next.LJFF.getValue());
            output.write((byte[]) next.LJI.getValue());
            next.LIZJ.writeTo(output);
        }
        output.write(this.LJ);
    }

    public final void addPart(String name, String value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        addPart(name, new ByteArrayRequestBody("", BdpRequestHelper.INSTANCE.convertToBytes(value), null));
    }

    public final void addPart(String name, BdpRequestBody body) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(body, "body");
        String transferEncoding = this.LIZJ;
        Intrinsics.checkNotNullParameter(transferEncoding, "transferEncoding");
        MimePart mimePart = new MimePart(this, name, transferEncoding, body, this.LIZ, this.LIZLLL.isEmpty());
        this.LIZLLL.add(mimePart);
        if (mimePart.LIZJ.length() > -1) {
            long length = ((byte[]) mimePart.LJI.getValue()).length + mimePart.LIZJ.length() + ((byte[]) mimePart.LJFF.getValue()).length;
            if (length != -1) {
                long j = this.LJFF;
                if (j != -1) {
                    this.LJFF = j + length;
                    return;
                }
                return;
            }
        }
        this.LJFF = -1L;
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
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "sb.toString()");
            Charset charsetForName = Charset.forName("UTF-8");
            Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
            byte[] bytes = string.getBytes(charsetForName);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            return bytes;
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.app.n.mim.mul28", "bubou2", "java/io/IOException", ProfileManager.VERSION);
            throw new RuntimeException("Unable to write multipart boundary", e);
        }
    }

    public final class MimePart {
        public final String LIZ;
        public final String LIZIZ;
        public final BdpRequestBody LIZJ;
        public final String LIZLLL;
        public final boolean LJ;
        public final Lazy LJFF;
        public final Lazy LJI;

        public MimePart(MultipartRequestBody multipartRequestBody, String name, String transferEncoding, BdpRequestBody body, String boundary, boolean z) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(transferEncoding, "transferEncoding");
            Intrinsics.checkNotNullParameter(body, "body");
            Intrinsics.checkNotNullParameter(boundary, "boundary");
            this.LIZ = name;
            this.LIZIZ = transferEncoding;
            this.LIZJ = body;
            this.LIZLLL = boundary;
            this.LJ = z;
            this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS564S0200000_39(multipartRequestBody, this, 49));
            this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS564S0200000_39(multipartRequestBody, this, 50));
        }
    }
}
