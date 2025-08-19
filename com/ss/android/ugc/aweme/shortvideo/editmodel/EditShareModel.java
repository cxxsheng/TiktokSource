package com.ss.android.ugc.aweme.shortvideo.editmodel;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.ShareModel;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class EditShareModel extends ShareModel {

    @SerializedName("open_platform_file_absolute_path_cache")
    public final HashMap<String, String> fileUriAbsolutePathCache;

    @SerializedName("has_add_hashtag_for_specific_publish")
    public boolean hasAddHashTagForSpecificPublish;

    @SerializedName("open_platform_has_add_metadata_anchor")
    public final HashMap<String, Boolean> hasAddMetadataAnchor;

    public final HashMap<String, String> getFileUriAbsolutePathCache() {
        return this.fileUriAbsolutePathCache;
    }

    public final boolean getHasAddHashTagForSpecificPublish() {
        return this.hasAddHashTagForSpecificPublish;
    }

    public final HashMap<String, Boolean> getHasAddMetadataAnchor() {
        return this.hasAddMetadataAnchor;
    }

    public EditShareModel() {
        super(null, null, null, null, null, null, false, false, false);
        this.hasAddMetadataAnchor = new HashMap<>();
        this.fileUriAbsolutePathCache = new HashMap<>();
    }

    public final void setHasAddHashTagForSpecificPublish(boolean z) {
        this.hasAddHashTagForSpecificPublish = z;
    }

    public final void fillOpenSdkContent(LinkedHashMap<String, String> fieldMap) {
        String openPlatformKey;
        String openPlatformShareId;
        Intrinsics.checkNotNullParameter(fieldMap, "fieldMap");
        if (TextUtils.isEmpty(getOpenPlatformKey())) {
            openPlatformKey = "aw7c4z4ej0o3efzd";
        } else {
            openPlatformKey = getOpenPlatformKey();
            Intrinsics.checkNotNull(openPlatformKey);
        }
        fieldMap.put("open_platform_key", openPlatformKey);
        if (TextUtils.isEmpty(getOpenPlatformShareId())) {
            openPlatformShareId = "";
        } else {
            openPlatformShareId = getOpenPlatformShareId();
            Intrinsics.checkNotNull(openPlatformShareId);
        }
        fieldMap.put("open_platform_share_id", openPlatformShareId);
        fieldMap.put("open_platform_extra", "");
        fieldMap.put("open_platform_content", "");
        fieldMap.put("open_platform_share_from", "2");
        fieldMap.put("open_platform_share_to_type", ProfileManager.VERSION);
    }

    public final String getFromH5SourceInfoString(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("infoStickerId", "");
        jSONObject.put("musicId", str);
        jSONObject.put("os", "android");
        jSONObject.put("product", "lv");
        jSONObject.put("stickerId", str2);
        jSONObject.put("videoEffectId", "");
        jSONObject.put("videoId", "");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }
}
