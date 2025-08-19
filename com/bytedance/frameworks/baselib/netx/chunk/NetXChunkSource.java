package com.bytedance.frameworks.baselib.netx.chunk;

import X.C1291410jbM;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.parser.StreamParser;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.mime.TypedInput;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public class NetXChunkSource implements INetXChunkSource {
    public boolean a;
    public final Map<String, Object> b;
    public final TypedInput c;

    @Override // com.bytedance.frameworks.baselib.netx.chunk.INetXChunkSource
    public void enable() {
        this.a = false;
    }

    @Override // com.bytedance.frameworks.baselib.netx.chunk.INetXChunkSource
    public Map<String, Object> getExtra() {
        return this.b;
    }

    @Override // com.bytedance.frameworks.baselib.netx.chunk.INetXChunkSource
    public void downgrade(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.a = true;
    }

    public NetXChunkSource(TypedInput value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.c = value;
        this.a = true;
        this.b = new LinkedHashMap();
    }

    @Override // com.bytedance.frameworks.baselib.netx.chunk.INetXChunkSource
    public <T extends NetXChunk> void subscribe(NetXChunkObserver<T> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (this.a) {
            InputStream inputStreamIn = this.c.in();
            Intrinsics.checkNotNullExpressionValue(inputStreamIn, "value.`in`()");
            observer.onDowngrade(observer.createChunk(0, inputStreamIn, this.c.mimeType(), getExtra()));
            observer.onComplete();
            return;
        }
        C1291410jbM c1291410jbM = new C1291410jbM(this.c.in());
        String strMimeType = this.c.mimeType();
        Map<String, Object> extra = getExtra();
        try {
            c1291410jbM.LIZ();
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.fr.bas.netx.chu.chu1", "sub1", "java/io/IOException", ProfileManager.VERSION);
            observer.onFailed(e);
        }
        if (c1291410jbM.l != 0) {
            observer.onFailed(new IllegalStateException("ChunkedInputStream already been observed!"));
            return;
        }
        c1291410jbM.l = 1;
        System.currentTimeMillis();
        int i = 0;
        while (true) {
            try {
                try {
                    int iLJFF = c1291410jbM.LJFF();
                    if (iLJFF < 0) {
                        observer.onComplete();
                        StreamParser.safeClose(c1291410jbM.a);
                        return;
                    }
                    byte[] bArr = new byte[iLJFF];
                    System.arraycopy(c1291410jbM.d, c1291410jbM.e, bArr, 0, iLJFF);
                    System.currentTimeMillis();
                    observer.onNext(observer.createChunk(i, new ByteArrayInputStream(bArr), strMimeType, extra));
                    System.currentTimeMillis();
                    c1291410jbM.e += iLJFF;
                    i++;
                } catch (Throwable th) {
                    try {
                        CatcherTrace.reportThrowable(th, "c.b.fr.bas.netx.chu.chu1", "sub1", "java/lang/Throwable", ProfileManager.VERSION);
                        observer.onFailed(th);
                        StreamParser.safeClose(c1291410jbM.a);
                        return;
                    } catch (Throwable th2) {
                        try {
                            StreamParser.safeClose(c1291410jbM.a);
                            throw th2;
                        } finally {
                            CatcherTrace.reportThrowable(th, "c.b.fr.bas.netx.chu.chu1", "sub1", "java/lang/Throwable", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        }
                    }
                }
            } catch (Throwable th3) {
                return;
            }
        }
    }
}
