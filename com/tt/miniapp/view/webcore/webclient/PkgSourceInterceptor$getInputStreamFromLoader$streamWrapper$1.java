package com.tt.miniapp.view.webcore.webclient;

import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.TracePoint;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.streamloader.InputStreamWrapper;
import java.io.IOException;
import java.util.LinkedList;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* loaded from: classes4.dex */
public final class PkgSourceInterceptor$getInputStreamFromLoader$streamWrapper$1 extends InputStreamWrapper {
    public final /* synthetic */ LinkedList<TracePoint> $curPoints;
    public final /* synthetic */ String $realUrl;
    public final /* synthetic */ PkgSourceInterceptor this$0;

    @Override // com.tt.miniapp.streamloader.InputStreamWrapper, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Exception {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get_file_content_from_ttpkg_end url:");
        sb.append(this.$realUrl);
        String strRelease = StringBuilderCache.release(sb);
        LinkedList<TracePoint> linkedList = this.$curPoints;
        final PkgSourceInterceptor pkgSourceInterceptor = this.this$0;
        final String str = this.$realUrl;
        BdpPool.directRun(strRelease, linkedList, new Callable() { // from class: com.tt.miniapp.view.webcore.webclient.PkgSourceInterceptor$getInputStreamFromLoader$streamWrapper$1$close$1
            @Override // java.util.concurrent.Callable
            public /* bridge */ /* synthetic */ Object call() throws IOException {
                call();
                return Unit.INSTANCE;
            }

            @Override // java.util.concurrent.Callable
            public final void call() throws IOException {
                super/*com.tt.miniapp.streamloader.InputStreamWrapper*/.close();
                BdpLogger.i(pkgSourceInterceptor.TAG, "stream_close", str);
            }
        });
    }

    public PkgSourceInterceptor$getInputStreamFromLoader$streamWrapper$1(String str, LinkedList<TracePoint> linkedList, PkgSourceInterceptor pkgSourceInterceptor) {
        this.$realUrl = str;
        this.$curPoints = linkedList;
        this.this$0 = pkgSourceInterceptor;
    }
}
