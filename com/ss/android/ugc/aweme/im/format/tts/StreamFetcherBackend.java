package com.ss.android.ugc.aweme.im.format.tts;

import X.C1291120jat;
import X.C1291330jbE;
import X.C1751670vZi;
import X.C1751770vZs;
import X.InterfaceC1291360jbH;
import X.InterfaceC1751760vZr;
import Y.AConsumerS121S0100000_34;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.netx.chunk.NetXChunk;
import com.bytedance.frameworks.baselib.netx.chunk.NetXChunkObserver;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.protobuf.GeneratedMessageV3;
import com.ss.android.ugc.aweme.im.format.model.response.Format;
import com.ss.android.ugc.aweme.im.format.utils.FormatRoomApi;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.InputStream;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class StreamFetcherBackend {
    public final long LIZ;
    public final InterfaceC1751760vZr LIZIZ;
    public Disposable LIZJ;

    /* JADX WARN: Type inference failed for: r5v0, types: [X.0vZq] */
    public final void LIZ(final C1291330jbE<Format.StreamAudioV1PartResponse> c1291330jbE) {
        if (c1291330jbE != null) {
            final ?? r5 = new InterfaceC1291360jbH<Format.StreamAudioV1PartResponse>() { // from class: X.0vZq
                @Override // X.InterfaceC1291360jbH
                public final void onComplete() {
                    IMLog.i("StreamFetcherBackend", "CHUNK onComplete");
                    this.LIZ.LIZIZ.onComplete();
                }

                @Override // X.InterfaceC1291360jbH
                public final void LIZ(GeneratedMessageV3 generatedMessageV3) {
                    Format.StreamAudioV1PartResponse streamAudioV1PartResponse = (Format.StreamAudioV1PartResponse) generatedMessageV3;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("CHUNK onNext:");
                    sb.append(streamAudioV1PartResponse);
                    IMLog.i("StreamFetcherBackend", StringBuilderCache.release(sb));
                    this.LIZ.LIZIZ.LIZ(streamAudioV1PartResponse);
                }

                @Override // X.InterfaceC1291360jbH
                public final void LIZIZ(GeneratedMessageV3 generatedMessageV3) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("CHUNK onDowngrade:");
                    sb.append(generatedMessageV3);
                    IMLog.i("StreamFetcherBackend", StringBuilderCache.release(sb));
                }

                @Override // X.InterfaceC1291360jbH
                public final void onFailed(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("CHUNK onFailed:");
                    sb.append(e);
                    IMLog.i("StreamFetcherBackend", StringBuilderCache.release(sb));
                    this.LIZ.LIZIZ.onFailed(e);
                }
            };
            try {
                c1291330jbE.enable();
                c1291330jbE.subscribe(new NetXChunkObserver<C1291120jat>() { // from class: X.0jbG
                    @Override // com.bytedance.frameworks.baselib.netx.chunk.NetXChunkObserver
                    public final void onComplete() {
                        r5.onComplete();
                    }

                    @Override // com.bytedance.frameworks.baselib.netx.chunk.NetXChunkObserver
                    public final void onFailed(Throwable e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        r5.onFailed(e);
                    }

                    @Override // com.bytedance.frameworks.baselib.netx.chunk.NetXChunkObserver
                    public final void onDowngrade(NetXChunk netXChunk) {
                        C1291120jat chunk = (C1291120jat) netXChunk;
                        Intrinsics.checkNotNullParameter(chunk, "chunk");
                        r5.LIZIZ(chunk.LIZ(Format.StreamAudioV1PartResponse.class));
                    }

                    @Override // com.bytedance.frameworks.baselib.netx.chunk.NetXChunkObserver
                    public final void onNext(NetXChunk netXChunk) {
                        C1291120jat chunk = (C1291120jat) netXChunk;
                        Intrinsics.checkNotNullParameter(chunk, "chunk");
                        r5.LIZ(chunk.LIZ(Format.StreamAudioV1PartResponse.class));
                    }

                    @Override // com.bytedance.frameworks.baselib.netx.chunk.NetXChunkObserver
                    public final NetXChunk createChunk(int i, InputStream stream, String str, Map extra) {
                        Intrinsics.checkNotNullParameter(stream, "stream");
                        Intrinsics.checkNotNullParameter(extra, "extra");
                        return new C1291120jat(i, stream, str, extra, c1291330jbE.e);
                    }
                });
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.for.tts1.str46", "deachu", "java/lang/Exception", ProfileManager.VERSION);
                r5.onFailed(e);
            }
        }
    }

    public final void LIZIZ(String str) {
        if (str == null) {
            return;
        }
        IMLog.i("StreamFetcherBackend", "request audio stream");
        Disposable disposable = this.LIZJ;
        if (disposable != null) {
            disposable.dispose();
        }
        FormatRoomApi formatRoomApi = C1751770vZs.LIZ;
        this.LIZJ = C1751770vZs.LIZ.getTTSByChunk(this.LIZ, "", str).subscribeOn(Schedulers.io()).doOnError(new AConsumerS121S0100000_34(new ALambdaS918S0100000_34(this, 747), 84)).onErrorResumeNext(Observable.empty()).subscribe(new AConsumerS121S0100000_34(new ALambdaS918S0100000_34(this, 748), 84));
    }

    public final void LIZJ(String str) {
        if (str == null) {
            return;
        }
        IMLog.i("StreamFetcherBackend", "request audio stream");
        Disposable disposable = this.LIZJ;
        if (disposable != null) {
            disposable.dispose();
        }
        FormatRoomApi formatRoomApi = C1751770vZs.LIZ;
        this.LIZJ = C1751770vZs.LIZ.getTTSByChunk(this.LIZ, str, "").subscribeOn(Schedulers.io()).doOnError(new AConsumerS121S0100000_34(new ALambdaS918S0100000_34(this, 749), 84)).onErrorResumeNext(Observable.empty()).subscribe(new AConsumerS121S0100000_34(new ALambdaS918S0100000_34(this, 750), 84));
    }

    public StreamFetcherBackend(long j, C1751670vZi observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.LIZ = j;
        this.LIZIZ = observer;
    }
}
