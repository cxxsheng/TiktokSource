package com.tt.miniapp.permission.contextservice.storage;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission;
import com.bytedance.bdp.appbase.auth.storage.IAuthStorage;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.JsonUtils;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.mmkv.KVUtil;
import com.tt.miniapp.process.bdpipc.host.CommonHostProcessBridge;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import com.tt.miniapp.settings.keys.Settings;
import java.util.Collection;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS101S0210000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class MiniAppAuthStorage implements IAuthStorage {
    public static final Companion Companion = new Companion();
    public static final int maxRecordCount;
    public static final int validRecordDuration;
    public final String appId;
    public SharedPreferences mSp;
    public final Lazy miniappPermission2OpenPlatform$delegate;
    public final Lazy openPlatformClientKey$delegate;

    @JvmStatic
    public static final MiniAppAuthStorage getAuthStorage(String str) {
        return Companion.getAuthStorage(str);
    }

    @JvmStatic
    public static final String getSpName(String str) {
        return Companion.getSpName(str);
    }

    private final HashMap<String, String> getMiniappPermission2OpenPlatform() {
        return (HashMap) this.miniappPermission2OpenPlatform$delegate.getValue();
    }

    private final String getOpenPlatformClientKey() {
        return (String) this.openPlatformClientKey$delegate.getValue();
    }

    @Override // com.bytedance.bdp.appbase.auth.storage.IAuthStorage
    public int getLocationAuthStatus() {
        return this.mSp.getInt("location_auth_status", -1);
    }

    static {
        JSONObject jSONObjectOptJSONObject;
        JSONObject settings = MiniAppSettingsHelper.getSettings((Enum<?>[]) new Enum[]{Settings.BDP_AUTHORIZE_CONFIG});
        if (settings != null && (jSONObjectOptJSONObject = settings.optJSONObject("access_record_settings")) != null) {
            maxRecordCount = jSONObjectOptJSONObject.optInt("max_count");
            validRecordDuration = jSONObjectOptJSONObject.optInt("valid_duration");
        } else {
            maxRecordCount = 100;
            validRecordDuration = 604800000;
        }
    }

    public final void clearOpenPlatformSpecial() {
        String openPlatformClientKey = getOpenPlatformClientKey();
        if (openPlatformClientKey != null) {
            Collection<String> collectionValues = getMiniappPermission2OpenPlatform().values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "miniappPermission2OpenPlatform.values");
            for (String permissionName : collectionValues) {
                Intrinsics.checkNotNullExpressionValue(permissionName, "permissionName");
                CommonHostProcessBridge.saveAuthorizeInfo(openPlatformClientKey, permissionName, false);
            }
        }
    }

    public static final class Companion {
        @JvmStatic
        public final MiniAppAuthStorage getAuthStorage(String appId) {
            Intrinsics.checkNotNullParameter(appId, "appId");
            return new MiniAppAuthStorage(appId);
        }

        @JvmStatic
        public final String getSpName(String appId) {
            Intrinsics.checkNotNullParameter(appId, "appId");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("permission_");
            sb.append(appId);
            return StringBuilderCache.release(sb);
        }
    }

    @Override // com.bytedance.bdp.appbase.auth.storage.IAuthStorage
    public void setLocationAuthStatus(int i) {
        this.mSp.edit().putInt("location_auth_status", i).apply();
    }

    private final Boolean getOpenPlatformSpecial(String str) {
        String str2;
        String openPlatformClientKey = getOpenPlatformClientKey();
        if (openPlatformClientKey != null && (str2 = getMiniappPermission2OpenPlatform().get(str)) != null) {
            return Boolean.valueOf(CommonHostProcessBridge.getAuthorizeInfo(openPlatformClientKey, str2, false));
        }
        return null;
    }

    private final String getPermissionKey(BdpPermission bdpPermission) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("permission");
        sb.append(bdpPermission.getPermissionId());
        return StringBuilderCache.release(sb);
    }

    private final void removeInvalidRecords(JSONArray jSONArray) {
        while (jSONArray.length() > 0 && shouldRemoveFirstRecord(jSONArray)) {
            jSONArray.remove(0);
        }
    }

    @Override // com.bytedance.bdp.appbase.auth.storage.IAuthStorage
    public void removePermissionRecord(BdpPermission bdpPermission) {
        Intrinsics.checkNotNullParameter(bdpPermission, "bdpPermission");
        this.mSp.edit().remove(getPermissionKey(bdpPermission)).apply();
    }

    private final boolean shouldRemoveFirstRecord(JSONArray jSONArray) {
        if (jSONArray.length() <= maxRecordCount && System.currentTimeMillis() - jSONArray.optJSONObject(0).optLong("timestamp") <= validRecordDuration) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.bdp.appbase.auth.storage.IAuthStorage
    public boolean isAuthorizedBefore(BdpPermission bdpPermission) {
        Intrinsics.checkNotNullParameter(bdpPermission, "bdpPermission");
        Boolean openPlatformSpecial = getOpenPlatformSpecial(bdpPermission.getNameId());
        if (openPlatformSpecial != null && openPlatformSpecial.booleanValue()) {
            return true;
        }
        return this.mSp.contains(getPermissionKey(bdpPermission));
    }

    public final void saveAccessRecord(int i) {
        JSONArray jSONArray;
        synchronized (this) {
            String string = this.mSp.getString("permission_access_record", null);
            if (string != null) {
                jSONArray = new JSONArray(string);
            } else {
                jSONArray = new JSONArray();
            }
            addPermissionRecord(jSONArray, i);
            removeInvalidRecords(jSONArray);
            this.mSp.edit().putString("permission_access_record", jSONArray.toString()).apply();
        }
    }

    public MiniAppAuthStorage(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        this.appId = appId;
        if (TextUtils.isEmpty(appId)) {
            DebugUtil.logOrThrow("MiniAppAuthStorage", "appId is null");
        }
        SharedPreferences sharedPreferences = KVUtil.getSharedPreferences(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), Companion.getSpName(appId));
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(Bdp…cation, getSpName(appId))");
        this.mSp = sharedPreferences;
        this.miniappPermission2OpenPlatform$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(586));
        this.openPlatformClientKey$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 637));
    }

    private final void addPermissionRecord(JSONArray jSONArray, int i) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("permissionId", i);
        jSONObject.put("timestamp", System.currentTimeMillis());
        jSONArray.put(jSONObject);
    }

    @Override // com.bytedance.bdp.appbase.auth.storage.IAuthStorage
    public void setGranted(BdpPermission bdpPermission, boolean z) {
        Intrinsics.checkNotNullParameter(bdpPermission, "bdpPermission");
        this.mSp.edit().putBoolean(getPermissionKey(bdpPermission), z).apply();
        setOpenPlatformSpecial(bdpPermission, z);
    }

    @Override // com.bytedance.bdp.appbase.auth.storage.IAuthStorage
    public void setOpenPlatformSpecial(BdpPermission bdpPermission, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(bdpPermission, "bdpPermission");
        String openPlatformClientKey = getOpenPlatformClientKey();
        if (openPlatformClientKey != null && (str = getMiniappPermission2OpenPlatform().get(bdpPermission.getNameId())) != null) {
            CommonHostProcessBridge.saveAuthorizeInfo(openPlatformClientKey, str, z);
        }
    }

    public final JSONArray getAccessRecords(Integer num, boolean z) {
        String string = this.mSp.getString("permission_access_record", null);
        if (string != null) {
            JSONArray jSONArray = new JSONArray();
            JSONArray jSONArray2 = new JSONArray(string);
            removeInvalidRecords(jSONArray2);
            JsonUtils.Companion.forEachJSONObject(jSONArray2, new ALambdaS101S0210000_11(num, jSONArray, z, 9));
            return jSONArray;
        }
        return new JSONArray();
    }

    @Override // com.bytedance.bdp.appbase.auth.storage.IAuthStorage
    public boolean isGranted(BdpPermission bdpPermission, boolean z) {
        Intrinsics.checkNotNullParameter(bdpPermission, "bdpPermission");
        boolean z2 = this.mSp.getBoolean(getPermissionKey(bdpPermission), z);
        if (!z2) {
            Boolean openPlatformSpecial = getOpenPlatformSpecial(bdpPermission.getNameId());
            if (openPlatformSpecial != null) {
                return openPlatformSpecial.booleanValue();
            }
            return false;
        }
        return z2;
    }
}
