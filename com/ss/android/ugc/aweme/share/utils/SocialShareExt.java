package com.ss.android.ugc.aweme.share.utils;

import X.C20668515nU;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes38.dex */
public final class SocialShareExt implements Serializable {
    public static final C20668515nU Companion = new C20668515nU();

    @SerializedName("social_share_id")
    public String shareId = "";

    @SerializedName("social_author_id")
    public String authorId = "";

    @SerializedName("social_share_user_id")
    public String shareUserId = "";

    @SerializedName("social_share_time")
    public String shareTimeString = "";

    public final String getAuthorId() {
        return this.authorId;
    }

    public final String getShareId() {
        return this.shareId;
    }

    public final String getShareTimeString() {
        return this.shareTimeString;
    }

    public final String getShareUserId() {
        return this.shareUserId;
    }

    public final boolean isValid() {
        boolean z;
        String str = this.shareId;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    public final HashMap<String, String> toParamHashMap() {
        HashMap<String, String> map = new HashMap<>();
        if (SettingsManager.getInstance().getBooleanValue("social_share_add_id_enable", true)) {
            map.putAll(toParamMap());
        }
        return map;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{shareId:");
        sb.append(this.shareId);
        sb.append(", authorId:");
        sb.append(this.authorId);
        sb.append(", shareUid:");
        sb.append(this.shareUserId);
        sb.append(", shareTime:");
        sb.append(this.shareTimeString);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, String> toParamMap() {
        boolean z;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = this.shareId;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        String str2 = "";
        if (!z) {
            String str3 = this.shareId;
            if (str3 == null) {
                str3 = "";
            }
            linkedHashMap.put("social_share_id", str3);
        }
        String str4 = this.authorId;
        if (str4 != null && str4.length() != 0) {
            String str5 = this.authorId;
            if (str5 == null) {
                str5 = "";
            }
            linkedHashMap.put("social_author_id", str5);
        }
        String str6 = this.shareUserId;
        if (str6 != null && str6.length() != 0) {
            String str7 = this.shareUserId;
            if (str7 == null) {
                str7 = "";
            }
            linkedHashMap.put("social_share_user_id", str7);
        }
        String str8 = this.shareTimeString;
        if (str8 != null && str8.length() != 0) {
            String str9 = this.shareTimeString;
            if (str9 != null) {
                str2 = str9;
            }
            linkedHashMap.put("social_share_time", str2);
        }
        return linkedHashMap;
    }

    public final void setAuthorId(String str) {
        this.authorId = str;
    }

    public final void setShareId(String str) {
        this.shareId = str;
    }

    public final void setShareTimeString(String str) {
        this.shareTimeString = str;
    }

    public final void setShareUserId(String str) {
        this.shareUserId = str;
    }
}
