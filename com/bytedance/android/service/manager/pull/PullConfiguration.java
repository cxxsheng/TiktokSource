package com.bytedance.android.service.manager.pull;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class PullConfiguration {
    public String did;
    public String fromAid = "";
    public String fromDid = "";
    public boolean isActive;
    public JSONObject mSettingsFromCompose;
    public String processName;
    public int sceneId;

    public String getDid() {
        return this.did;
    }

    public String getFromAid() {
        return this.fromAid;
    }

    public String getFromDid() {
        return this.fromDid;
    }

    public String getProcessName() {
        return this.processName;
    }

    public int getSceneId() {
        return this.sceneId;
    }

    public JSONObject getSettingsFromCompose() {
        return this.mSettingsFromCompose;
    }

    public boolean isActive() {
        return this.isActive;
    }

    public String getPullAidAndDids() {
        if (!TextUtils.isEmpty(this.fromAid) && !TextUtils.isEmpty(this.fromDid)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.fromAid);
            sb.append(Constants.COLON_SEPARATOR);
            sb.append(this.fromDid);
            return StringBuilderCache.release(sb);
        }
        if (TextUtils.isEmpty(this.fromAid) && TextUtils.isEmpty(this.fromDid)) {
            return "";
        }
        if (TextUtils.isEmpty(this.fromAid)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(Constants.COLON_SEPARATOR);
            sb2.append(this.fromDid);
            return StringBuilderCache.release(sb2);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(this.fromAid);
        sb3.append(Constants.COLON_SEPARATOR);
        return StringBuilderCache.release(sb3);
    }

    public PullConfiguration setDid(String str) {
        this.did = str;
        return this;
    }

    public PullConfiguration setFromAid(String str) {
        this.fromAid = str;
        return this;
    }

    public PullConfiguration setFromDid(String str) {
        this.fromDid = str;
        return this;
    }

    public PullConfiguration setIsActive(boolean z) {
        this.isActive = z;
        return this;
    }

    public PullConfiguration setSettingsFromCompose(JSONObject jSONObject) {
        this.mSettingsFromCompose = jSONObject;
        return this;
    }

    public PullConfiguration(String str, int i, String str2) {
        this.processName = str;
        this.sceneId = i;
        this.did = str2;
    }
}
