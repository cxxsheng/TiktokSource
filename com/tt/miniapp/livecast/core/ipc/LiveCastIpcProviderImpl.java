package com.tt.miniapp.livecast.core.ipc;

import android.graphics.Rect;
import android.view.Surface;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.ipc.annotation.Callback;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.livecast.LiveCastController;
import com.tt.miniapp.livecast.core.reader.CustomerProcessFrameReader;
import com.tt.miniapp.livecast.core.reader.IFrameReader;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class LiveCastIpcProviderImpl implements InnerLiveCastIpcProvider {
    @Override // com.tt.miniapp.livecast.core.ipc.InnerLiveCastIpcProvider
    public void release(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        IFrameReader iFrameReaderRemoveHostReader = LiveCastController.removeHostReader(appId);
        if (iFrameReaderRemoveHostReader instanceof CustomerProcessFrameReader) {
            ((CustomerProcessFrameReader) iFrameReaderRemoveHostReader).release();
        }
    }

    @Override // com.tt.miniapp.livecast.core.ipc.InnerLiveCastIpcProvider
    public void setFramePerSecond(String appId, int i) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        IFrameReader hostReader = LiveCastController.getHostReader(appId);
        if (hostReader == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("host process reader not found appId:");
            sb.append(appId);
            BdpLogger.i("LiveCastIpcProviderImpl", StringBuilderCache.release(sb));
            return;
        }
        hostReader.setFramePerSecond(i);
    }

    @Override // com.tt.miniapp.livecast.core.ipc.InnerLiveCastIpcProvider
    public void stop(String appId, IpcBaseCallback<String> listener) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        IFrameReader hostReader = LiveCastController.getHostReader(appId);
        if (hostReader == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("hostRender not found appId:");
            sb.append(appId);
            listener.onResponse(-1, StringBuilderCache.release(sb), "");
            return;
        }
        hostReader.stop().map(new ALambdaS948S0100000_11(listener, (IpcBaseCallback<String>) 589)).start();
    }

    @Override // com.tt.miniapp.livecast.core.ipc.InnerLiveCastIpcProvider
    public void start(String appId, int i, int i2, int i3, int i4, Rect rect, @Callback IpcBaseCallback<Surface> listener) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(rect, "rect");
        Intrinsics.checkNotNullParameter(listener, "listener");
        IFrameReader hostReader = LiveCastController.getHostReader(appId);
        if (hostReader == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("hostRender not found appId:");
            sb.append(appId);
            listener.onResponse(-1, StringBuilderCache.release(sb), null);
            return;
        }
        hostReader.start(i, i2, i3, i4, rect).map(new ALambdaS948S0100000_11(listener, (IpcBaseCallback<String>) 588)).start();
    }
}
