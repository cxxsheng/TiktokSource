package com.ss.android.ugc.aweme.goldbooster_api.model;

import X.C02Q9;
import X.C358601Kr;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.goldbooster_api.model.SingleSettingModel;
import java.util.Comparator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class ActivitySettingsModel {

    @SerializedName("activities")
    public final List<SingleSettingModel> activities;

    @SerializedName("allowance_activities")
    public final List<SingleSettingModel> allowanceActivities;

    @SerializedName("app_guide_info")
    public final C02Q9 appGuideInfo;

    @SerializedName("full_version")
    public final boolean fullVersion;

    @SerializedName("is_show_tiger")
    public final boolean isShowTiger;
    public List<SingleSettingModel> mSortedActivities;
    public List<SingleSettingModel> mSortedAllowanceActivities;
    public JSONObject originData;

    @SerializedName("pendant_resources")
    public final C358601Kr pendantResources;

    @SerializedName("routers")
    public final Router router;

    @SerializedName("next_interval")
    public final SettingsInterval settingsInterval;

    @SerializedName("trigger_event")
    public final List<String> triggerEvent;

    public final C02Q9 getAppGuideInfo() {
        return this.appGuideInfo;
    }

    public final boolean getFullVersion() {
        return this.fullVersion;
    }

    public final JSONObject getOriginData() {
        return this.originData;
    }

    public final C358601Kr getPendantResources() {
        return this.pendantResources;
    }

    public final Router getRouter() {
        return this.router;
    }

    public final SettingsInterval getSettingsInterval() {
        return this.settingsInterval;
    }

    public final List<String> getTriggerEvent() {
        return this.triggerEvent;
    }

    public final boolean isShowTiger() {
        return this.isShowTiger;
    }

    public ActivitySettingsModel() {
        this(null, null, null, null, false, null, true, null, null);
    }

    public final List<SingleSettingModel> getSortedActivities() {
        List<SingleSettingModel> list = this.activities;
        if (list == null) {
            return null;
        }
        if (this.mSortedActivities == null) {
            this.mSortedActivities = CollectionsKt___CollectionsKt.sortedWith(list, new Comparator() { // from class: X.02Q7
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t2, T t3) {
                    return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(-((SingleSettingModel) t2).getPriority()), Integer.valueOf(-((SingleSettingModel) t3).getPriority()));
                }
            });
        }
        return this.mSortedActivities;
    }

    public final List<SingleSettingModel> getSortedAllowanceActivities() {
        List<SingleSettingModel> list = this.allowanceActivities;
        if (list == null) {
            return null;
        }
        if (this.mSortedAllowanceActivities == null) {
            this.mSortedAllowanceActivities = CollectionsKt___CollectionsKt.sortedWith(list, new Comparator() { // from class: X.02Q8
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t2, T t3) {
                    return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(-((SingleSettingModel) t2).getPriority()), Integer.valueOf(-((SingleSettingModel) t3).getPriority()));
                }
            });
        }
        return this.mSortedAllowanceActivities;
    }

    public final void setOriginData(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<set-?>");
        this.originData = jSONObject;
    }

    public ActivitySettingsModel(List<SingleSettingModel> list, List<SingleSettingModel> list2, SettingsInterval settingsInterval, List<String> list3, boolean z, Router router, boolean z2, C02Q9 c02q9, C358601Kr c358601Kr) {
        this.activities = list;
        this.allowanceActivities = list2;
        this.settingsInterval = settingsInterval;
        this.triggerEvent = list3;
        this.fullVersion = z;
        this.router = router;
        this.isShowTiger = z2;
        this.appGuideInfo = c02q9;
        this.pendantResources = c358601Kr;
        this.originData = new JSONObject();
    }
}
