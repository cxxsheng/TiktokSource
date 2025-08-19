package com.ss.android.ugc.aweme.goldbooster_api.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.goldbooster_api.entrance.OperateLevel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class SingleSettingModel {

    @SerializedName("activity_id")
    public final String activityId;

    @SerializedName("begin_time")
    public final long beginTime;

    @SerializedName("configs")
    public final ActivityConfig config;

    @SerializedName("enable")
    public final boolean enable;

    @SerializedName("end_time")
    public final long endTime;

    @SerializedName("name")
    public final String name;
    public final Lazy operateLevel$delegate;
    public JSONObject originData;

    @SerializedName("priority")
    public final int priority;

    @SerializedName("version")
    public final long version;

    public final String getActivityId() {
        return this.activityId;
    }

    public final long getBeginTime() {
        return this.beginTime;
    }

    public final ActivityConfig getConfig() {
        return this.config;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final long getEndTime() {
        return this.endTime;
    }

    public final String getName() {
        return this.name;
    }

    public final JSONObject getOriginData() {
        return this.originData;
    }

    public final int getPriority() {
        return this.priority;
    }

    public final long getVersion() {
        return this.version;
    }

    public SingleSettingModel() {
        this(null, -999, null, 0L, 0L, 0L, null, true);
    }

    public final OperateLevel getOperateLevel() {
        return (OperateLevel) this.operateLevel$delegate.getValue();
    }

    public final void setOriginData(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<set-?>");
        this.originData = jSONObject;
    }

    public SingleSettingModel(String str, int i, String str2, long j, long j2, long j3, ActivityConfig activityConfig, boolean z) {
        this.name = str;
        this.priority = i;
        this.activityId = str2;
        this.beginTime = j;
        this.endTime = j2;
        this.version = j3;
        this.config = activityConfig;
        this.enable = z;
        this.originData = new JSONObject();
        this.operateLevel$delegate = LazyKt__LazyJVMKt.lazy(new Function0<OperateLevel>() { // from class: com.ss.android.ugc.aweme.goldbooster_api.model.SingleSettingModel$operateLevel$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ OperateLevel invoke() {
                OperateLevel.Companion companion = OperateLevel.Companion;
                int priority = this.this$0.getPriority();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("activity = ");
                sb.append(this.this$0.getName());
                sb.append(" level = ");
                sb.append(this.this$0.getPriority());
                return companion.createOperateLevel(priority, StringBuilderCache.release(sb));
            }
        });
    }
}
