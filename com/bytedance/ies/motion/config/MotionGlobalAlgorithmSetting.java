package com.bytedance.ies.motion.config;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes48.dex */
public final class MotionGlobalAlgorithmSetting {

    @SerializedName("backup_algs")
    public List<AlgorithmDetail> backupAlgorithmDetailList;

    @SerializedName("first_alg")
    public AlgorithmDetail firstAlgorithmDetail;

    @SerializedName("opt_kv")
    public JsonObject optKv;

    @SerializedName("enable_detect_too_much")
    public boolean enableDetectTooMuch = true;

    @SerializedName("count_seconds")
    public long countSeconds = 120;

    @SerializedName("max_count")
    public int maxCount = 10;

    public final List<AlgorithmDetail> getBackupAlgorithmDetailList() {
        return this.backupAlgorithmDetailList;
    }

    public final long getCountSeconds() {
        return this.countSeconds;
    }

    public final boolean getEnableDetectTooMuch() {
        return this.enableDetectTooMuch;
    }

    public final AlgorithmDetail getFirstAlgorithmDetail() {
        return this.firstAlgorithmDetail;
    }

    public final int getMaxCount() {
        return this.maxCount;
    }

    public final JsonObject getOptKv() {
        return this.optKv;
    }

    public final void setBackupAlgorithmDetailList(List<AlgorithmDetail> list) {
        this.backupAlgorithmDetailList = list;
    }

    public final void setCountSeconds(long j) {
        this.countSeconds = j;
    }

    public final void setEnableDetectTooMuch(boolean z) {
        this.enableDetectTooMuch = z;
    }

    public final void setFirstAlgorithmDetail(AlgorithmDetail algorithmDetail) {
        this.firstAlgorithmDetail = algorithmDetail;
    }

    public final void setMaxCount(int i) {
        this.maxCount = i;
    }

    public final void setOptKv(JsonObject jsonObject) {
        this.optKv = jsonObject;
    }
}
