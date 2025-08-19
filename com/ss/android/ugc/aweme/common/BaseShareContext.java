package com.ss.android.ugc.aweme.common;

import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public abstract class BaseShareContext implements Serializable {
    public String callerLocalEntry;
    public boolean coldBoot;
    public EnterIntoType enterIntoType;
    public boolean isImageAlbum;
    public String mAnchorInfo;
    public String mAppName;
    public String mCallerPackage;
    public String mCallerSDKVersion;
    public String mChallengeName;
    public String mClientKey;
    public String mCurrentPage;
    public String mExtras;
    public ArrayList<String> mHashTags;
    public boolean mIsFromDraft;
    public String mMicroAppInfo;
    public boolean mNeedShowDialog;
    public String mOpenPlatformContent;
    public String mState;
    public int mTargetSceneType;
    public String oldHashTag;
    public SerializableMap openMob;
    public String openShareExtra;
    public String openShareLocalId;
    public long sdkLaunchTime;
    public int shareExtensionType;
    public ArrayList<String> shareFilePaths;
    public long shareLaunchTime;
    public int shareMobType;

    public enum EnterIntoType {
        ENTER_INTO_CUT,
        ENTER_INTO_EDIT,
        ENTER_INTO_PUBLISH,
        ENTER_INTO_RECORD
    }

    public String getChallengeName() {
        return this.mChallengeName;
    }

    public EnterIntoType getEnterIntoType() {
        return this.enterIntoType;
    }

    public ArrayList<String> getHashTags() {
        return this.mHashTags;
    }

    public int getShareMobType() {
        return this.shareMobType;
    }

    public boolean isImageAlbum() {
        return this.isImageAlbum;
    }

    public BaseShareContext() {
        this.mHashTags = new ArrayList<>();
        this.mNeedShowDialog = true;
        this.mTargetSceneType = 0;
        this.coldBoot = false;
        this.shareFilePaths = new ArrayList<>();
    }

    public Bundle getShareRequestBundle() {
        Bundle bundle = new Bundle();
        bundle.putString("_aweme_open_sdk_params_caller_local_entry", this.callerLocalEntry);
        bundle.putString("_aweme_open_sdk_params_client_key", this.mClientKey);
        bundle.putString("_aweme_open_sdk_params_caller_sdk_version", this.mCallerSDKVersion);
        bundle.putString("_aweme_open_sdk_params_caller_package", this.mCallerPackage);
        bundle.putString("_aweme_open_sdk_params_state", this.mState);
        bundle.putStringArrayList("_aweme_open_sdk_params_hashtag_list", this.mHashTags);
        bundle.putString("_aweme_open_sdk_params_micro_app_info", this.mMicroAppInfo);
        bundle.putInt("_aweme_open_sdk_params_target_landpage_scene", this.mTargetSceneType);
        bundle.putString("_aweme_open_sdk_params_anchor_info", this.mAnchorInfo);
        bundle.putString("_open_platform_content_json", this.mOpenPlatformContent);
        bundle.putLong("_aweme_open_sdk_params_sdk_launch_time", this.sdkLaunchTime);
        bundle.putLong("_aweme_open_sdk_parmas_share_start_time_from_dy", this.shareLaunchTime);
        bundle.putBoolean("_aweme_open_sdk_params_cold_start", this.coldBoot);
        bundle.putString("_aweme_params_open_share_local_id", this.openShareLocalId);
        bundle.putSerializable("_aweme_params_open_share_mob", this.openMob);
        bundle.putStringArrayList("_aweme_open_sdk_params_share_file_path_list", this.shareFilePaths);
        String str = this.mExtras;
        if (str != null && !str.isEmpty()) {
            Bundle bundle2 = new Bundle();
            try {
                JSONObject jSONObject = new JSONObject(this.mExtras);
                String strOptString = jSONObject.optString("style_id");
                if (!strOptString.isEmpty()) {
                    bundle2.putString("style_id", strOptString);
                }
                bundle2.putBoolean("is_sync_xigua", jSONObject.optBoolean("is_sync_xigua", false));
                LIZ("task_id", jSONObject, bundle2);
                LIZ("uid", jSONObject, bundle2);
                LIZ("sec_uid", jSONObject, bundle2);
                LIZ("template_id", jSONObject, bundle2);
                bundle.putBundle("_bytedance_params_extra", bundle2);
                return bundle;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com.bas15", "gshrebun", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return bundle;
    }

    public void setChallengeName(String str) {
        this.mChallengeName = str;
    }

    public void setEnterIntoType(EnterIntoType enterIntoType) {
        this.enterIntoType = enterIntoType;
    }

    public void setHashTags(ArrayList<String> arrayList) {
        this.mHashTags = arrayList;
    }

    public void setImageAlbum(boolean z) {
        this.isImageAlbum = z;
    }

    public void setShareMobType(int i) {
        this.shareMobType = i;
    }

    public static JSONArray toJSONArray(Object obj) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        if (obj.getClass().isArray()) {
            int length = Array.getLength(obj);
            for (int i = 0; i < length; i++) {
                jSONArray.put(wrap(Array.get(obj, i)));
            }
            return jSONArray;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Not a primitive array: ");
        sb.append(obj.getClass());
        throw new JSONException(StringBuilderCache.release(sb));
    }

    public static Object wrap(Object obj) {
        if (obj == null) {
            return JSONObject.NULL;
        }
        if ((obj instanceof JSONArray) || (obj instanceof JSONObject) || obj.equals(JSONObject.NULL)) {
            return obj;
        }
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com.bas15", "wra", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (obj instanceof Collection) {
            return new JSONArray((Collection) obj);
        }
        if (obj.getClass().isArray()) {
            return toJSONArray(obj);
        }
        if (obj instanceof Map) {
            return new JSONObject((Map) obj);
        }
        if (!(obj instanceof Boolean) && !(obj instanceof Byte) && !(obj instanceof Character) && !(obj instanceof Double) && !(obj instanceof Float) && !(obj instanceof Integer) && !(obj instanceof Long) && !(obj instanceof Short) && !(obj instanceof String)) {
            if (obj.getClass().getPackage().getName().startsWith("java.")) {
                return obj.toString();
            }
            return null;
        }
        return obj;
    }

    public BaseShareContext(Bundle bundle) throws JSONException {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        this.mHashTags = new ArrayList<>();
        this.mNeedShowDialog = true;
        this.mTargetSceneType = 0;
        this.coldBoot = false;
        this.shareFilePaths = new ArrayList<>();
        this.mCallerPackage = bundle.getString("_aweme_open_sdk_params_caller_package");
        this.mCallerSDKVersion = bundle.getString("_aweme_params_caller_open_sdk_common_version");
        this.callerLocalEntry = bundle.getString("_aweme_open_sdk_params_caller_local_entry");
        this.mState = bundle.getString("_aweme_open_sdk_params_state");
        this.mClientKey = bundle.getString("_aweme_open_sdk_params_client_key");
        this.oldHashTag = bundle.getString("_aweme_open_sdk_params_target_scene");
        ArrayList<String> stringArrayList = bundle.getStringArrayList("_aweme_open_sdk_params_hashtag_list");
        this.mHashTags = stringArrayList;
        if (CollectionUtils.isEmpty(stringArrayList)) {
            if (!TextUtils.isEmpty(this.oldHashTag)) {
                ArrayList<String> arrayList = new ArrayList<>();
                this.mHashTags = arrayList;
                arrayList.add(this.oldHashTag.trim());
            }
        } else {
            for (int i = 0; i < this.mHashTags.size(); i++) {
                ArrayList<String> arrayList2 = this.mHashTags;
                arrayList2.set(i, arrayList2.get(i).trim());
            }
        }
        this.mMicroAppInfo = bundle.getString("_aweme_open_sdk_params_micro_app_info");
        this.mAnchorInfo = bundle.getString("_aweme_open_sdk_params_anchor_info");
        Bundle bundle2 = bundle.getBundle("_bytedance_params_extra");
        if (bundle2 == null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        } else {
            JSONObject jSONObject = new JSONObject();
            for (String str : bundle2.keySet()) {
                try {
                    jSONObject.put(str, wrap(bundle2.get(str)));
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com.bas15", "gj", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        }
        this.mExtras = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        this.mTargetSceneType = bundle.getInt("_aweme_open_sdk_params_target_landpage_scene", 0);
        this.mOpenPlatformContent = bundle.getString("_open_platform_content_json");
        this.sdkLaunchTime = bundle.getLong("_aweme_open_sdk_params_sdk_launch_time");
        this.shareLaunchTime = bundle.getLong("_aweme_open_sdk_parmas_share_start_time_from_dy");
        this.coldBoot = bundle.getBoolean("_aweme_open_sdk_params_cold_start");
        this.openShareLocalId = bundle.getString("_aweme_params_open_share_local_id");
        Serializable serializable = bundle.getSerializable("_aweme_params_open_share_mob");
        if (serializable instanceof SerializableMap) {
            this.openMob = (SerializableMap) serializable;
        }
    }

    public static void LIZ(String str, JSONObject jSONObject, Bundle bundle) {
        String strOptString = jSONObject.optString(str);
        if (!strOptString.isEmpty()) {
            bundle.putString(str, strOptString);
        }
    }
}
