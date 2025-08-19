package com.minigame.merge.miniapp.titlemenu.friends;

import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.ipc.IpcInterface;
import com.bytedance.bdp.bdpbase.ipc.annotation.Callback;
import com.bytedance.bdp.bdpbase.ipc.annotation.Event;
import com.bytedance.bdp.bdpbase.ipc.annotation.RemoteInterface;
import com.bytedance.bdp.bdpbase.ipc.annotation.SyncIpc;

@RemoteInterface(implementClass = DouyinInfoInterfaceImpl.class)
/* loaded from: classes4.dex */
public interface IDouyinInfoInterface extends IpcInterface {
    @Event
    void getAwemeFriendsList(String str, int i, @Callback IpcBaseCallback<String> ipcBaseCallback);

    @Event
    @SyncIpc
    String getGameDetailSchema(String str);

    void tryShowEntranceBubble(String str, String str2, @Callback IpcBaseCallback<String> ipcBaseCallback);

    @Event
    void tryShowEntranceCaption(String str, @Callback IpcBaseCallback<String> ipcBaseCallback);

    @Event
    void tryShowEntranceGuideAnim(String str, String str2, @Callback IpcBaseCallback<String> ipcBaseCallback);
}
