package com.bytedance.ug.sdk.luckydog.api.window;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;

/* loaded from: classes37.dex */
public class ColdPopupModel {

    @SerializedName("cold_popups")
    public ArrayList<ColdDataInfo> LIZ;

    public static class ColdDataInfo {

        @SerializedName("activity_url")
        public String LIZ;

        @SerializedName("activity_id")
        public String LIZIZ;

        public final String LIZ() {
            return this.LIZIZ;
        }

        public String getActivityUrl() {
            return this.LIZ;
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ColdDataInfo{activityUrl='");
            sb.append(this.LIZ);
            sb.append('\'');
            sb.append(", activityId='");
            sb.append(this.LIZIZ);
            sb.append('\'');
            sb.append('}');
            return StringBuilderCache.release(sb);
        }
    }

    public ArrayList<ColdDataInfo> getColdPopups() {
        return this.LIZ;
    }
}
