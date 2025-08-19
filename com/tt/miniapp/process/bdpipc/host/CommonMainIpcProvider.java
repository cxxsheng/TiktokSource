package com.tt.miniapp.process.bdpipc.host;

import com.bytedance.bdp.bdpbase.ipc.IpcInterface;
import com.bytedance.bdp.bdpbase.ipc.annotation.RemoteInterface;
import com.bytedance.bdp.bdpbase.ipc.annotation.SyncIpc;
import com.tt.miniapp.business.permission.MultiplePermissionEntity;

@RemoteInterface(implementClass = CommonMainIpcProviderImpl.class)
/* loaded from: classes4.dex */
public interface CommonMainIpcProvider extends IpcInterface {
    @SyncIpc
    boolean getAuthorizeInfo(String str, String str2, boolean z);

    @SyncIpc
    MultiplePermissionEntity getPolyPermissionConfig();

    @SyncIpc
    String getSpData(String str, String str2, String str3);

    void removeSpData(String str, String str2);

    void saveAuthorizeInfo(String str, String str2, boolean z);

    void saveSpData(String str, String str2, String str3);

    void sendToRemoteDevTool(String str, String str2, String str3);
}
