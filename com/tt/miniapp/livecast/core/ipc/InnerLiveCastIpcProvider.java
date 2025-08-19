package com.tt.miniapp.livecast.core.ipc;

import android.graphics.Rect;
import android.view.Surface;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.ipc.IpcInterface;
import com.bytedance.bdp.bdpbase.ipc.annotation.Callback;
import com.bytedance.bdp.bdpbase.ipc.annotation.RemoteInterface;

@RemoteInterface(implementClass = LiveCastIpcProviderImpl.class)
/* loaded from: classes4.dex */
public interface InnerLiveCastIpcProvider extends IpcInterface {
    void release(String str);

    void setFramePerSecond(String str, int i);

    void start(String str, int i, int i2, int i3, int i4, Rect rect, @Callback IpcBaseCallback<Surface> ipcBaseCallback);

    void stop(String str, @Callback IpcBaseCallback<String> ipcBaseCallback);
}
