package com.ss.android.ugc.aweme.setting.model;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.GsonBuilder;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes38.dex */
public final class PushPermissionGuideResponse extends BaseResponse {
    public Map<String, Object> extraData;

    @SerializedName("data")
    public final Map<String, Object> data = new HashMap();
    public int imageResourceId = -1;

    public final String getContent() {
        Object obj;
        String string;
        Map<String, Object> map = this.data;
        if (map == null || (obj = map.get("text")) == null || (string = obj.toString()) == null) {
            return "";
        }
        return string;
    }

    public final String getTitle() {
        Object obj;
        String string;
        Map<String, Object> map = this.data;
        if (map == null || (obj = map.get(MiPushMessage.KEY_TITLE)) == null || (string = obj.toString()) == null) {
            return "";
        }
        return string;
    }

    public final long LJFF() {
        Double d;
        long jDoubleValue = -1;
        try {
            Map<String, Object> map = this.data;
            Object obj = null;
            if (map != null) {
                obj = map.get("id");
            }
            if ((obj instanceof Double) && (d = (Double) obj) != null) {
                jDoubleValue = (long) d.doubleValue();
                return jDoubleValue;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.mo.pus3", "grulid", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return jDoubleValue;
    }

    public final int LJJJLZIJ() {
        Double d;
        int iDoubleValue = -1;
        try {
            Map<String, Object> map = this.data;
            Object obj = null;
            if (map != null) {
                obj = map.get("push_show_type");
            }
            if ((obj instanceof Double) && (d = (Double) obj) != null) {
                iDoubleValue = (int) d.doubleValue();
                return iDoubleValue;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.mo.pus3", "gpussty", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return iDoubleValue;
    }

    public final Map<String, Object> getExtraData() {
        Map<String, Object> map;
        Object obj;
        if (this.extraData == null && (map = this.data) != null && (obj = map.get("extra_str")) != null) {
            try {
                Object objFromJson = new GsonBuilder().create().fromJson(obj.toString(), Map.class);
                Intrinsics.checkNotNull(objFromJson, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
                this.extraData = TypeIntrinsics.asMutableMap(objFromJson);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.mo.pus3", "gexd", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return this.extraData;
    }

    public final long getGroupId() {
        Double d;
        long jDoubleValue = -1;
        try {
            Map<String, Object> map = this.data;
            Object obj = null;
            if (map != null) {
                obj = map.get("group_id");
            }
            if ((obj instanceof Double) && (d = (Double) obj) != null) {
                jDoubleValue = (long) d.doubleValue();
                return jDoubleValue;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.mo.pus3", "ggrid", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return jDoubleValue;
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{\"data\": ");
        sb.append(this.data);
        sb.append(", \"imageResourceId\": ");
        sb.append(this.imageResourceId);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
