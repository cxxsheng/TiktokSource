package com.bytedance.live.livelink.kmp.impl.extend.chorus;

import X.C0P2S;
import X.C0P4R;
import X.C0P9S;
import X.C642490P1w;
import X.InterfaceC642410P1o;
import com.bytedance.live.livelink.kmp.api.base.thread.CustomWorkThread;
import com.bytedance.live.livelink.kmp.impl.extend.ExtendContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.data.StreamIndex;
import com.ss.bytertc.engine.data.VideoPixelFormat;
import com.ss.bytertc.engine.live.ChorusCacheSyncError;
import com.ss.bytertc.engine.live.ChorusCacheSyncEvent;
import com.ss.bytertc.engine.live.IChorusCacheSyncObserver;
import com.ss.bytertc.engine.video.IVideoFrame;
import com.ss.bytertc.engine.video.RemoteVideoSinkConfig;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS289S0300000_15;
import kotlin.jvm.internal.ALambdaS540S0200000_15;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class ChorusVideoSinkManager implements IChorusCacheSyncObserver, C0P4R {
    public final ExtendContext LIZ;
    public final C0P2S LIZIZ;
    public final List<String> LIZJ;
    public final Map<String, CustomWorkThread> LIZLLL;
    public final Lazy LJ;

    @Override // X.C0P4R
    public final ExtendContext LIZJ() {
        return this.LIZ;
    }

    public final void LIZ(String str) {
        RemoteStreamKey remoteStreamKey = new RemoteStreamKey(C642490P1w.LJ(this), str, StreamIndex.STREAM_INDEX_MAIN);
        RemoteVideoSinkConfig remoteVideoSinkConfig = new RemoteVideoSinkConfig();
        remoteVideoSinkConfig.pixelFormat = (VideoPixelFormat) this.LJ.getValue();
        InterfaceC642410P1o interfaceC642410P1oLJFF = C642490P1w.LJFF(this);
        if (interfaceC642410P1oLJFF != null) {
            interfaceC642410P1oLJFF.LJJ(remoteStreamKey, C642490P1w.LJIIJJI(this, str), remoteVideoSinkConfig);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("multi_chorus_livelink setRemoteVideoSink to origin, interactId: ");
        sb.append(str);
        C0P9S.LIZ("ChorusVideoSinkManager", StringBuilderCache.release(sb));
    }

    @Override // com.ss.bytertc.engine.live.IChorusCacheSyncObserver
    public final void onSyncedUsersChanged(int i, String[] strArr) {
        if (strArr == null) {
            return;
        }
        C642490P1w.LJIILIIL(this, "ChorusVideoSinkManager onSyncedUsersChanged", new ALambdaS540S0200000_15(this, strArr, 78));
    }

    public ChorusVideoSinkManager(ExtendContext extendContext, C0P2S chorusScope) {
        Intrinsics.checkNotNullParameter(extendContext, "extendContext");
        Intrinsics.checkNotNullParameter(chorusScope, "chorusScope");
        this.LIZ = extendContext;
        this.LIZIZ = chorusScope;
        this.LIZJ = new ArrayList();
        this.LIZLLL = new LinkedHashMap();
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 549));
    }

    @Override // com.ss.bytertc.engine.live.IChorusCacheSyncObserver
    public void onSyncEvent(ChorusCacheSyncEvent event, ChorusCacheSyncError error) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(error, "error");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("multi_chorus_livelink onSyncEvent event: ");
        sb.append(event);
        sb.append(", error=");
        sb.append(error);
        C0P9S.LIZ("ChorusVideoSinkManager", StringBuilderCache.release(sb));
    }

    @Override // com.ss.bytertc.engine.live.IChorusCacheSyncObserver
    public final void onSyncedVideoFrames(int i, String[] uids, IVideoFrame[] iVideoFrameArr) {
        Intrinsics.checkNotNullParameter(uids, "uids");
        if (iVideoFrameArr == null) {
            return;
        }
        for (IVideoFrame iVideoFrame : iVideoFrameArr) {
            iVideoFrame.addRef();
        }
        C642490P1w.LJIILIIL(this, "ChorusVideoSinkManager onSyncVideoFrames", new ALambdaS289S0300000_15(uids, iVideoFrameArr, this, 28));
    }
}
