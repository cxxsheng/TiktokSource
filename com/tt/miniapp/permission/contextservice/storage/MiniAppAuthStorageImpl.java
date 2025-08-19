package com.tt.miniapp.permission.contextservice.storage;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission;
import com.bytedance.bdp.appbase.auth.storage.IAuthStorage;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* loaded from: classes4.dex */
public final class MiniAppAuthStorageImpl implements IAuthStorage {
    public static final Companion Companion = new Companion();
    public MiniAppAuthStorage mStorage;

    public static final class Companion {
    }

    @Override // com.bytedance.bdp.appbase.auth.storage.IAuthStorage
    public int getLocationAuthStatus() {
        return this.mStorage.getLocationAuthStatus();
    }

    public final void saveAccessRecord(int i) {
        this.mStorage.saveAccessRecord(i);
    }

    @Override // com.bytedance.bdp.appbase.auth.storage.IAuthStorage
    public void setLocationAuthStatus(int i) {
        this.mStorage.setLocationAuthStatus(i);
    }

    @Override // com.bytedance.bdp.appbase.auth.storage.IAuthStorage
    public boolean isAuthorizedBefore(BdpPermission bdpPermission) {
        Intrinsics.checkNotNullParameter(bdpPermission, "bdpPermission");
        return this.mStorage.isAuthorizedBefore(bdpPermission);
    }

    @Override // com.bytedance.bdp.appbase.auth.storage.IAuthStorage
    public void removePermissionRecord(BdpPermission bdpPermission) {
        Intrinsics.checkNotNullParameter(bdpPermission, "bdpPermission");
        this.mStorage.removePermissionRecord(bdpPermission);
    }

    public MiniAppAuthStorageImpl(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        String appId = appContext.getAppInfo().getAppId();
        appId = appId == null ? "" : appId;
        if (TextUtils.isEmpty(appId)) {
            DebugUtil.logOrThrow("MiniAppAuthStorageImpl", "appId is null");
        }
        this.mStorage = MiniAppAuthStorage.Companion.getAuthStorage(appId);
    }

    public final JSONArray getAccessRecords(Integer num, boolean z) {
        return this.mStorage.getAccessRecords(num, z);
    }

    @Override // com.bytedance.bdp.appbase.auth.storage.IAuthStorage
    public boolean isGranted(BdpPermission bdpPermission, boolean z) {
        Intrinsics.checkNotNullParameter(bdpPermission, "bdpPermission");
        return this.mStorage.isGranted(bdpPermission, z);
    }

    @Override // com.bytedance.bdp.appbase.auth.storage.IAuthStorage
    public void setGranted(BdpPermission bdpPermission, boolean z) {
        Intrinsics.checkNotNullParameter(bdpPermission, "bdpPermission");
        this.mStorage.setGranted(bdpPermission, z);
    }

    @Override // com.bytedance.bdp.appbase.auth.storage.IAuthStorage
    public void setOpenPlatformSpecial(BdpPermission bdpPermission, boolean z) {
        Intrinsics.checkNotNullParameter(bdpPermission, "bdpPermission");
        this.mStorage.setOpenPlatformSpecial(bdpPermission, z);
    }
}
