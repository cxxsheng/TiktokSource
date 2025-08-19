package com.bytedance.minigame.merge.appbase.auth.storage;

import X.C0JJ3;
import android.app.Application;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission;
import com.bytedance.bdp.appbase.auth.storage.IAuthStorage;
import com.bytedance.bdp.appbase.base.utils.BdpAppKVUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.minigame.merge.miniapp.manager.UserInfoManager;
import java.security.NoSuchAlgorithmException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class BdpAppAuthStorage implements IAuthStorage {
    public static final Companion Companion = new Companion();
    public final BdpAppContext appContext;
    public SharedPreferences mStorage;

    public static final class Companion {
    }

    @Override // com.bytedance.bdp.appbase.auth.storage.IAuthStorage
    public void setOpenPlatformSpecial(BdpPermission bdpPermission, boolean z) {
        Intrinsics.checkNotNullParameter(bdpPermission, "bdpPermission");
    }

    public final BdpAppContext getAppContext() {
        return this.appContext;
    }

    private final String getAppId() {
        String appId = this.appContext.getAppInfo().getAppId();
        if (appId == null) {
            return "";
        }
        return appId;
    }

    private final String getHostSecUIdSp() {
        String string = this.mStorage.getString("host_user_info_sec_uid", "");
        if (string == null) {
            return "";
        }
        return string;
    }

    @Override // com.bytedance.bdp.appbase.auth.storage.IAuthStorage
    public int getLocationAuthStatus() {
        return this.mStorage.getInt("location_auth_status", -1);
    }

    private final void clearAuthStorage() {
        SharedPreferences.Editor editorClear;
        SharedPreferences.Editor editorEdit = this.mStorage.edit();
        if (editorEdit != null && (editorClear = editorEdit.clear()) != null) {
            editorClear.apply();
        }
    }

    private final void checkHostUserSecId() throws NoSuchAlgorithmException {
        String hostSecUIdSp = getHostSecUIdSp();
        if (TextUtils.isEmpty(hostSecUIdSp)) {
            setHostSecId();
            return;
        }
        C0JJ3 hostClientUserInfo = ((UserInfoManager) this.appContext.getService(UserInfoManager.class)).getHostClientUserInfo();
        String strMd5Hex = hostClientUserInfo.LJII;
        if (strMd5Hex == null) {
            strMd5Hex = CharacterUtils.md5Hex(hostClientUserInfo.LJI);
        }
        if (!Intrinsics.areEqual(hostSecUIdSp, strMd5Hex)) {
            clearAuthStorage();
        }
    }

    private final void setHostSecId() throws NoSuchAlgorithmException {
        C0JJ3 hostClientUserInfo = ((UserInfoManager) this.appContext.getService(UserInfoManager.class)).getHostClientUserInfo();
        String strMd5Hex = hostClientUserInfo.LJII;
        if (strMd5Hex == null) {
            strMd5Hex = CharacterUtils.md5Hex(hostClientUserInfo.LJI);
        }
        this.mStorage.edit().putString("host_user_info_sec_uid", strMd5Hex).apply();
    }

    @Override // com.bytedance.bdp.appbase.auth.storage.IAuthStorage
    public boolean isAuthorizedBefore(BdpPermission bdpPermission) {
        Intrinsics.checkNotNullParameter(bdpPermission, "bdpPermission");
        return this.mStorage.contains(getPermissionKey(bdpPermission));
    }

    @Override // com.bytedance.bdp.appbase.auth.storage.IAuthStorage
    public void setLocationAuthStatus(int i) {
        this.mStorage.edit().putInt("location_auth_status", i).apply();
    }

    private final String getPermissionKey(BdpPermission bdpPermission) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("permission_");
        sb.append(bdpPermission.getPermissionId());
        return StringBuilderCache.release(sb);
    }

    private final SharedPreferences getSyncServiceSp(BdpAppContext bdpAppContext) {
        SharedPreferences sharedPreferences = BdpAppKVUtil.getInstance().getSharedPreferences(bdpAppContext.getApplicationContext(), "HostOptionPermissionDependImpl");
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getInstance().getSharedP…ionPermissionDependImpl\")");
        return sharedPreferences;
    }

    @Override // com.bytedance.bdp.appbase.auth.storage.IAuthStorage
    public void removePermissionRecord(BdpPermission bdpPermission) {
        Intrinsics.checkNotNullParameter(bdpPermission, "bdpPermission");
        this.mStorage.edit().remove(getPermissionKey(bdpPermission)).apply();
    }

    public BdpAppAuthStorage(BdpAppContext appContext) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
        BdpAppKVUtil bdpAppKVUtil = BdpAppKVUtil.getInstance();
        Application applicationContext = appContext.getApplicationContext();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bdp_auth_permission_");
        sb.append(getAppId());
        SharedPreferences sharedPreferences = bdpAppKVUtil.getSharedPreferences(applicationContext, StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getInstance().getSharedP…AME_PREFIX${getAppId()}\")");
        this.mStorage = sharedPreferences;
        checkHostUserSecId();
    }

    @Override // com.bytedance.bdp.appbase.auth.storage.IAuthStorage
    public boolean isGranted(BdpPermission bdpPermission, boolean z) {
        Intrinsics.checkNotNullParameter(bdpPermission, "bdpPermission");
        return this.mStorage.getBoolean(getPermissionKey(bdpPermission), z);
    }

    @Override // com.bytedance.bdp.appbase.auth.storage.IAuthStorage
    public void setGranted(BdpPermission bdpPermission, boolean z) {
        Intrinsics.checkNotNullParameter(bdpPermission, "bdpPermission");
        this.mStorage.edit().putBoolean(getPermissionKey(bdpPermission), z).apply();
    }
}
