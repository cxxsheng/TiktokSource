package com.bytedance.iesgurd.model;

import com.bytedance.iesgurd.meta.PrepareMeta;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

/* loaded from: classes26.dex */
public final class ResponseBodyUpdate {

    @SerializedName("data")
    public final ResponseBodyData data;

    @SerializedName("status")
    public final int status;

    public static final class ResponseBodyData {

        @SerializedName("clean_tasks")
        public final Map<String, Map<String, CleanTask>> cleanTasks;

        @SerializedName("resources")
        public final List<PrepareMeta> resources;

        public final Map<String, Map<String, CleanTask>> getCleanTasks() {
            return this.cleanTasks;
        }

        public final List<PrepareMeta> getResources() {
            return this.resources;
        }
    }

    public final ResponseBodyData getData() {
        return this.data;
    }

    public final int getStatus() {
        return this.status;
    }
}
