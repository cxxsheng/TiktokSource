package com.bytedance.im.core.model;

import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ChatBot implements Serializable {
    public static final Companion Companion = new Companion();

    @SerializedName("enable")
    public Boolean enable;

    @SerializedName("ext")
    public Map<String, String> ext;

    @SerializedName("sec_uid")
    public String secUid;

    @SerializedName("uid")
    public Long uid;

    public static final class Companion {
    }

    public final Boolean getEnable() {
        return this.enable;
    }

    public final Map<String, String> getExt() {
        return this.ext;
    }

    public final String getSecUid() {
        return this.secUid;
    }

    public final Long getUid() {
        return this.uid;
    }

    public final boolean isEnable() {
        return Intrinsics.areEqual(this.enable, Boolean.TRUE);
    }

    public final boolean isAiDouble() {
        String str;
        Map<String, String> map = this.ext;
        if (map != null) {
            str = map.get("a:is_ai_double");
        } else {
            str = null;
        }
        return Intrinsics.areEqual(str, ProfileManager.VERSION);
    }

    public final boolean isGroupAssistAIBot() {
        String str;
        Map<String, String> map = this.ext;
        if (map != null) {
            str = map.get("a:bot_type");
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "4") && isEnable()) {
            return true;
        }
        return false;
    }

    public final boolean isPetAIBot() {
        String str;
        Map<String, String> map = this.ext;
        if (map != null) {
            str = map.get("a:bot_type");
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "3") && isEnable()) {
            return true;
        }
        return false;
    }

    public final void setEnable(Boolean bool) {
        this.enable = bool;
    }

    public final void setExt(Map<String, String> map) {
        this.ext = map;
    }

    public final void setSecUid(String str) {
        this.secUid = str;
    }

    public final void setUid(Long l) {
        this.uid = l;
    }
}
