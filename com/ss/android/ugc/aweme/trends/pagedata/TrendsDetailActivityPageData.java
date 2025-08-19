package com.ss.android.ugc.aweme.trends.pagedata;

import X.C1335270kk6;
import com.bytedance.android.page_params.base.BasePageData;
import com.bytedance.ies.ugc.aweme.category.utils.CachedAweme;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.music.model.DemonstrationContent;
import com.ss.ugc.aweme.TrendsInfo;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes22.dex */
public final class TrendsDetailActivityPageData extends BasePageData implements Serializable {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C1335270kk6 Companion;
    public transient Integer a;

    @SerializedName("aweme_id")
    public String awemeId;

    @SerializedName("collect_material")
    public String collectMaterial;

    @SerializedName("collect_material_valid")
    public Integer collectMaterialValid;

    @SerializedName("demonstration_content")
    public DemonstrationContent demonstrationContent;

    @SerializedName("enter_time_stamp")
    public Long enterTimestamp;

    @SerializedName("follow_material_info")
    public String followMaterialInfo;

    @SerializedName("is_annual_memory")
    public boolean isAnnualMemory;

    @SerializedName("is_from_flash_mob")
    public boolean isFromFlashMob;

    @SerializedName("mob_param")
    public Map<String, String> mobParam;

    @SerializedName("rhap_retriever_names")
    public String rhapRetrieverNames;

    @SerializedName("trends_info")
    public TrendsInfo trendsInfo;

    @SerializedName("trends_page_enter_method")
    public String trendsPageEnterMethod;
    public final CachedAweme _aweme = new CachedAweme(new ALambdaS859S0100000_28(this, 992));

    @SerializedName("trends_detail_enter_from")
    public Integer trendsDetailEnterFrom = 3;

    public final Integer getActivityId() {
        return this.a;
    }

    public final String getAwemeId() {
        return this.awemeId;
    }

    public final String getCollectMaterial() {
        return this.collectMaterial;
    }

    public final Integer getCollectMaterialValid() {
        return this.collectMaterialValid;
    }

    public final DemonstrationContent getDemonstrationContent() {
        return this.demonstrationContent;
    }

    public final Long getEnterTimestamp() {
        return this.enterTimestamp;
    }

    public final String getFollowMaterialInfo() {
        return this.followMaterialInfo;
    }

    public final Map<String, String> getMobParam() {
        return this.mobParam;
    }

    public final String getRhapRetrieverNames() {
        return this.rhapRetrieverNames;
    }

    public final Integer getTrendsDetailEnterFrom() {
        return this.trendsDetailEnterFrom;
    }

    public final TrendsInfo getTrendsInfo() {
        return this.trendsInfo;
    }

    public final String getTrendsPageEnterMethod() {
        return this.trendsPageEnterMethod;
    }

    public final boolean isAnnualMemory() {
        return this.isAnnualMemory;
    }

    public final boolean isFromFlashMob() {
        return this.isFromFlashMob;
    }

    public final Aweme getAweme() {
        return this._aweme.getValue(this, $$delegatedProperties[0]);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0kk6] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(TrendsDetailActivityPageData.class, "aweme", "getAweme()Lcom/ss/android/ugc/aweme/feed/model/Aweme;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
        Companion = new Object() { // from class: X.0kk6
        };
    }

    public final void setActivityId(Integer num) {
        this.a = num;
    }

    public final void setAnnualMemory(boolean z) {
        this.isAnnualMemory = z;
    }

    public final void setAwemeId$follow_shot_api_release(String str) {
        this.awemeId = str;
    }

    public final void setCollectMaterial(String str) {
        this.collectMaterial = str;
    }

    public final void setCollectMaterialValid(Integer num) {
        this.collectMaterialValid = num;
    }

    public final void setDemonstrationContent(DemonstrationContent demonstrationContent) {
        this.demonstrationContent = demonstrationContent;
    }

    public final void setEnterTimestamp(Long l) {
        this.enterTimestamp = l;
    }

    public final void setFollowMaterialInfo(String str) {
        this.followMaterialInfo = str;
    }

    public final void setFromFlashMob(boolean z) {
        this.isFromFlashMob = z;
    }

    public final void setMobParam(Map<String, String> map) {
        this.mobParam = map;
    }

    public final void setRhapRetrieverNames(String str) {
        this.rhapRetrieverNames = str;
    }

    public final void setTrendsDetailEnterFrom(Integer num) {
        this.trendsDetailEnterFrom = num;
    }

    public final void setTrendsInfo(TrendsInfo trendsInfo) {
        this.trendsInfo = trendsInfo;
    }

    public final void setTrendsPageEnterMethod(String str) {
        this.trendsPageEnterMethod = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0112  */
    @Override // com.bytedance.android.page_params.base.BasePageData, X.InterfaceC1678950tgQ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void bindData(android.os.Bundle r11) {
        /*
            Method dump skipped, instructions count: 489
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.trends.pagedata.TrendsDetailActivityPageData.bindData(android.os.Bundle):void");
    }
}
