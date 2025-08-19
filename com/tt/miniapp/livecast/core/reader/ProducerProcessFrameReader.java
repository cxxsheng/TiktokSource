package com.tt.miniapp.livecast.core.reader;

import android.graphics.Rect;
import android.view.Surface;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.PuppetValue;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.livecast.core.ipc.InnerLiveCastIpcProvider;
import com.tt.miniapphost.process.HostProcessBridge;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS104S0201000_11;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class ProducerProcessFrameReader implements IFrameReader {
    public final String appId;

    public final String getAppId() {
        return this.appId;
    }

    @Override // com.tt.miniapp.livecast.core.reader.IFrameReader
    public void release() {
        InnerLiveCastIpcProvider liveCastIpcProvider = HostProcessBridge.getLiveCastIpcProvider();
        if (liveCastIpcProvider == null) {
            return;
        }
        BdpPool.execute(BdpTask.TaskType.IO, new ALambdaS536S0200000_11(liveCastIpcProvider, this, 131));
    }

    @Override // com.tt.miniapp.livecast.core.reader.IFrameReader
    public Chain<Throwable> stop() {
        InnerLiveCastIpcProvider liveCastIpcProvider = HostProcessBridge.getLiveCastIpcProvider();
        if (liveCastIpcProvider == null) {
            return Chain.Companion.simple(null);
        }
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnIO();
        return chainCreate.map(new ALambdaS587S0200000_11(liveCastIpcProvider, this, 248)).certain((AnonymousClass2) new Function3<Flow, Throwable, Throwable, Throwable>() { // from class: com.tt.miniapp.livecast.core.reader.ProducerProcessFrameReader.stop.2
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Throwable invoke(Flow flow, Throwable th, Throwable th2) {
                Flow certain = flow;
                Throwable th3 = th;
                Throwable th4 = th2;
                Intrinsics.checkNotNullParameter(certain, "$this$certain");
                if (th3 == null) {
                    th3 = th4;
                }
                if (th3 != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("stop hostReader error:");
                    sb.append(th3.getMessage());
                    BdpLogger.e("ProducerProcessFrameReader", StringBuilderCache.release(sb));
                    return null;
                }
                return null;
            }
        });
    }

    public ProducerProcessFrameReader(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        this.appId = appId;
    }

    @Override // com.tt.miniapp.livecast.core.reader.IFrameReader
    public void setFramePerSecond(int i) {
        InnerLiveCastIpcProvider liveCastIpcProvider = HostProcessBridge.getLiveCastIpcProvider();
        if (liveCastIpcProvider == null) {
            return;
        }
        BdpPool.execute(BdpTask.TaskType.IO, new ALambdaS104S0201000_11(liveCastIpcProvider, this, i, 7));
    }

    @Override // com.tt.miniapp.livecast.core.reader.IFrameReader
    public Chain<Surface> start(final int i, final int i2, final int i3, final int i4, final Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnIO();
        return chainCreate.map(new Function2<Flow, Object, Surface>() { // from class: com.tt.miniapp.livecast.core.reader.ProducerProcessFrameReader.start.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Surface invoke(Flow flow, Object obj) {
                Flow map = flow;
                Intrinsics.checkNotNullParameter(map, "$this$map");
                InnerLiveCastIpcProvider liveCastIpcProvider = HostProcessBridge.getLiveCastIpcProvider();
                if (liveCastIpcProvider == null) {
                    return null;
                }
                final PuppetValue puppetValueSuspendChain = map.suspendChain();
                liveCastIpcProvider.start(ProducerProcessFrameReader.this.getAppId(), i, i2, i3, i4, rect, new IpcBaseCallback<Surface>() { // from class: com.tt.miniapp.livecast.core.reader.ProducerProcessFrameReader.start.1.1
                    @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
                    public void onResponse(int i5, String str, Surface surface) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("getHostSurface statusCode:");
                        sb.append(i5);
                        sb.append(" message:");
                        sb.append(str);
                        BdpLogger.i("ProducerProcessFrameReader", StringBuilderCache.release(sb));
                        if (i5 == 0 && surface != null) {
                            puppetValueSuspendChain.resume(surface);
                            return;
                        }
                        PuppetValue<Surface> puppetValue = puppetValueSuspendChain;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("getHostReader error:");
                        sb2.append(str);
                        puppetValue.error(new RuntimeException(StringBuilderCache.release(sb2)));
                    }
                });
                return (Surface) puppetValueSuspendChain.suspend();
            }
        });
    }
}
