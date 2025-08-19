package com.bytedance.bdp.appbase.meta.impl.pkgloader.ttapkgdecoder.utils;

import X.InterfaceC1291780jbx;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import okio.Buffer;
import okio.BufferedSource;
import okio.ForwardingSource;
import okio.GzipSource;
import okio.Okio;
import okio.Source;

/* loaded from: classes21.dex */
public final class OkioTools {
    public static void LIZ(BufferedSource bufferedSource) throws IOException {
        if (bufferedSource != null) {
            try {
                bufferedSource.close();
            } catch (RuntimeException e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.app.met3.im.pkg.tta1.ut.oki", "cloqui1", "java/lang/RuntimeException", ProfileManager.VERSION);
                throw e;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.bd.app.met3.im.pkg.tta1.ut.oki", "cloqui1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public static String decodeGzip(byte[] bArr) throws IOException {
        BufferedSource bufferedSourceBuffer = null;
        try {
            try {
                bufferedSourceBuffer = Okio.buffer(new GzipSource(Okio.source(new ByteArrayInputStream(bArr))));
                return bufferedSourceBuffer.readUtf8();
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.app.met3.im.pkg.tta1.ut.oki", "decgz", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                LIZ(bufferedSourceBuffer);
                return "";
            }
        } finally {
            LIZ(bufferedSourceBuffer);
        }
    }

    public static Source progressListenSource(final Source source, InterfaceC1291780jbx interfaceC1291780jbx) {
        if (interfaceC1291780jbx == null) {
            return source;
        }
        return new ForwardingSource(source) { // from class: X.12ju
            @Override // okio.ForwardingSource, okio.Source
            public final long read(Buffer buffer, long j) {
                long j2 = super.read(buffer, j);
                if (j2 <= 0) {
                    return j2;
                }
                throw null;
            }
        };
    }
}
