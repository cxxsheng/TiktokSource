package com.tt.miniapp.secrecy;

import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions;
import com.tt.miniapp.secrecy.SensitivePermissionHolder;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes30.dex */
public final class SensitivePermissionHolderFlavor extends SensitivePermissionHolder {
    @Override // com.tt.miniapp.secrecy.SensitivePermissionHolder
    public List<SensitivePermissionHolder.SensitivePermissionState> getMonitorSensitivePermissionList() {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        copyOnWriteArrayList.add(new SensitivePermissionHolder.SensitivePermissionState(MiniAppPermissions.RECORD_AUDIO.getPermissionId(), "microphone"));
        copyOnWriteArrayList.add(new SensitivePermissionHolder.SensitivePermissionState(MiniAppPermissions.LOCATION.getPermissionId(), "location"));
        return copyOnWriteArrayList;
    }
}
