package com.bytedance.bdp.appbase.auth.storage;

import X.C1798510wnG;
import com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission;

/* loaded from: classes30.dex */
public interface IAuthStorage {
    public static final C1798510wnG Companion = new Object() { // from class: X.0wnG
    };

    int getLocationAuthStatus();

    boolean isAuthorizedBefore(BdpPermission bdpPermission);

    boolean isGranted(BdpPermission bdpPermission, boolean z);

    void removePermissionRecord(BdpPermission bdpPermission);

    void setGranted(BdpPermission bdpPermission, boolean z);

    void setLocationAuthStatus(int i);

    void setOpenPlatformSpecial(BdpPermission bdpPermission, boolean z);
}
