package com.bytedance.locallife.aweme.groupon.container.impl.model;

import X.C785240UkR;
import X.C976610bPc;
import X.C978060bRx;
import X.C990230bla;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyC2HomepageInfo {

    @SerializedName("async_update_modules")
    public List<C785240UkR> asyncUpdateModules;

    @SerializedName("switch_feed_tab")
    public Boolean autoSwitchCurrTab;

    @SerializedName("control_info")
    public C978060bRx controlInfo;

    @SerializedName("current_feed_tab")
    public int currentFeedTab;

    @SerializedName("delivery_info")
    public String deliveryInfo;

    @SerializedName("feed_config")
    public C976610bPc feedConfig;

    @SerializedName("feed_debug_text")
    public String feedDebugFilterText;

    @SerializedName("feed_start_position")
    public Integer feedStartPosition;

    @SerializedName("feed_update_enable")
    public boolean feedUpdateEnable;

    @SerializedName("refresh_feed_tab")
    public Boolean forceUpdateTabs;

    @SerializedName("gecko_config")
    public String geckoConfig;

    @SerializedName("has_more")
    public int hasMore;

    @SerializedName("life_track_params")
    public Map<String, Object> lifeTrackParam;

    @SerializedName("location_info")
    public C990230bla locationInfo;

    @SerializedName("multi_tab_enable")
    public boolean multiTabEnabled;

    @SerializedName("page_style")
    public int pageStyle;

    @SerializedName("server_latency")
    public String serverLatency;

    @SerializedName("server_trans_param")
    public String serverTransParams;

    public final NearbyC2HomepageInfo copy(C978060bRx c978060bRx, C976610bPc c976610bPc, String str, String str2, String str3, Integer num, int i, boolean z, int i2, int i3, Boolean bool, Boolean bool2, String str4, boolean z2, Map<String, Object> map, List<C785240UkR> list, C990230bla c990230bla, String str5) {
        return new NearbyC2HomepageInfo(c978060bRx, c976610bPc, str, str2, str3, num, i, z, i2, i3, bool, bool2, str4, z2, map, list, c990230bla, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NearbyC2HomepageInfo)) {
            return false;
        }
        NearbyC2HomepageInfo nearbyC2HomepageInfo = (NearbyC2HomepageInfo) obj;
        return Intrinsics.areEqual(this.controlInfo, nearbyC2HomepageInfo.controlInfo) && Intrinsics.areEqual(this.feedConfig, nearbyC2HomepageInfo.feedConfig) && Intrinsics.areEqual(this.geckoConfig, nearbyC2HomepageInfo.geckoConfig) && Intrinsics.areEqual(this.serverLatency, nearbyC2HomepageInfo.serverLatency) && Intrinsics.areEqual(this.deliveryInfo, nearbyC2HomepageInfo.deliveryInfo) && Intrinsics.areEqual(this.feedStartPosition, nearbyC2HomepageInfo.feedStartPosition) && this.hasMore == nearbyC2HomepageInfo.hasMore && this.multiTabEnabled == nearbyC2HomepageInfo.multiTabEnabled && this.pageStyle == nearbyC2HomepageInfo.pageStyle && this.currentFeedTab == nearbyC2HomepageInfo.currentFeedTab && Intrinsics.areEqual(this.autoSwitchCurrTab, nearbyC2HomepageInfo.autoSwitchCurrTab) && Intrinsics.areEqual(this.forceUpdateTabs, nearbyC2HomepageInfo.forceUpdateTabs) && Intrinsics.areEqual(this.feedDebugFilterText, nearbyC2HomepageInfo.feedDebugFilterText) && this.feedUpdateEnable == nearbyC2HomepageInfo.feedUpdateEnable && Intrinsics.areEqual(this.lifeTrackParam, nearbyC2HomepageInfo.lifeTrackParam) && Intrinsics.areEqual(this.asyncUpdateModules, nearbyC2HomepageInfo.asyncUpdateModules) && Intrinsics.areEqual(this.locationInfo, nearbyC2HomepageInfo.locationInfo) && Intrinsics.areEqual(this.serverTransParams, nearbyC2HomepageInfo.serverTransParams);
    }

    public int hashCode() {
        C978060bRx c978060bRx = this.controlInfo;
        int iHashCode = (c978060bRx == null ? 0 : c978060bRx.hashCode()) * 31;
        C976610bPc c976610bPc = this.feedConfig;
        int iHashCode2 = (iHashCode + (c976610bPc == null ? 0 : c976610bPc.hashCode())) * 31;
        String str = this.geckoConfig;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.serverLatency;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.deliveryInfo;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.feedStartPosition;
        int iHashCode6 = (((((((((iHashCode5 + (num == null ? 0 : num.hashCode())) * 31) + this.hasMore) * 31) + (this.multiTabEnabled ? 1231 : 1237)) * 31) + this.pageStyle) * 31) + this.currentFeedTab) * 31;
        Boolean bool = this.autoSwitchCurrTab;
        int iHashCode7 = (iHashCode6 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.forceUpdateTabs;
        int iHashCode8 = (iHashCode7 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str4 = this.feedDebugFilterText;
        int iHashCode9 = (((iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31) + (this.feedUpdateEnable ? 1231 : 1237)) * 31;
        Map<String, Object> map = this.lifeTrackParam;
        int iHashCode10 = (iHashCode9 + (map == null ? 0 : map.hashCode())) * 31;
        List<C785240UkR> list = this.asyncUpdateModules;
        int iHashCode11 = (iHashCode10 + (list == null ? 0 : list.hashCode())) * 31;
        C990230bla c990230bla = this.locationInfo;
        int iHashCode12 = (iHashCode11 + (c990230bla == null ? 0 : c990230bla.hashCode())) * 31;
        String str5 = this.serverTransParams;
        return iHashCode12 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        return "NearbyC2HomepageInfo(controlInfo=" + this.controlInfo + ", feedConfig=" + this.feedConfig + ", geckoConfig=" + this.geckoConfig + ", serverLatency=" + this.serverLatency + ", deliveryInfo=" + this.deliveryInfo + ", feedStartPosition=" + this.feedStartPosition + ", hasMore=" + this.hasMore + ", multiTabEnabled=" + this.multiTabEnabled + ", pageStyle=" + this.pageStyle + ", currentFeedTab=" + this.currentFeedTab + ", autoSwitchCurrTab=" + this.autoSwitchCurrTab + ", forceUpdateTabs=" + this.forceUpdateTabs + ", feedDebugFilterText=" + this.feedDebugFilterText + ", feedUpdateEnable=" + this.feedUpdateEnable + ", lifeTrackParam=" + this.lifeTrackParam + ", asyncUpdateModules=" + this.asyncUpdateModules + ", locationInfo=" + this.locationInfo + ", serverTransParams=" + this.serverTransParams + ')';
    }

    public final List<C785240UkR> getAsyncUpdateModules() {
        return this.asyncUpdateModules;
    }

    public final Boolean getAutoSwitchCurrTab() {
        return this.autoSwitchCurrTab;
    }

    public final C978060bRx getControlInfo() {
        return this.controlInfo;
    }

    public final int getCurrentFeedTab() {
        return this.currentFeedTab;
    }

    public final String getDeliveryInfo() {
        return this.deliveryInfo;
    }

    public final C976610bPc getFeedConfig() {
        return this.feedConfig;
    }

    public final String getFeedDebugFilterText() {
        return this.feedDebugFilterText;
    }

    public final Integer getFeedStartPosition() {
        return this.feedStartPosition;
    }

    public final boolean getFeedUpdateEnable() {
        return this.feedUpdateEnable;
    }

    public final Boolean getForceUpdateTabs() {
        return this.forceUpdateTabs;
    }

    public final String getGeckoConfig() {
        return this.geckoConfig;
    }

    public final int getHasMore() {
        return this.hasMore;
    }

    public final Map<String, Object> getLifeTrackParam() {
        return this.lifeTrackParam;
    }

    public final C990230bla getLocationInfo() {
        return this.locationInfo;
    }

    public final boolean getMultiTabEnabled() {
        return this.multiTabEnabled;
    }

    public final int getPageStyle() {
        return this.pageStyle;
    }

    public final String getServerLatency() {
        return this.serverLatency;
    }

    public final String getServerTransParams() {
        return this.serverTransParams;
    }

    public NearbyC2HomepageInfo() {
        this(null, null, "", null, null, -1, 0, false, 0, FeedTab.RECOMMEND.getTabId(), null, null, "", false, null, null, null, null);
    }

    public final void setAsyncUpdateModules(List<C785240UkR> list) {
        this.asyncUpdateModules = list;
    }

    public final void setAutoSwitchCurrTab(Boolean bool) {
        this.autoSwitchCurrTab = bool;
    }

    public final void setControlInfo(C978060bRx c978060bRx) {
        this.controlInfo = c978060bRx;
    }

    public final void setCurrentFeedTab(int i) {
        this.currentFeedTab = i;
    }

    public final void setDeliveryInfo(String str) {
        this.deliveryInfo = str;
    }

    public final void setFeedConfig(C976610bPc c976610bPc) {
        this.feedConfig = c976610bPc;
    }

    public final void setFeedDebugFilterText(String str) {
        this.feedDebugFilterText = str;
    }

    public final void setFeedStartPosition(Integer num) {
        this.feedStartPosition = num;
    }

    public final void setFeedUpdateEnable(boolean z) {
        this.feedUpdateEnable = z;
    }

    public final void setForceUpdateTabs(Boolean bool) {
        this.forceUpdateTabs = bool;
    }

    public final void setGeckoConfig(String str) {
        this.geckoConfig = str;
    }

    public final void setHasMore(int i) {
        this.hasMore = i;
    }

    public final void setLifeTrackParam(Map<String, Object> map) {
        this.lifeTrackParam = map;
    }

    public final void setLocationInfo(C990230bla c990230bla) {
        this.locationInfo = c990230bla;
    }

    public final void setMultiTabEnabled(boolean z) {
        this.multiTabEnabled = z;
    }

    public final void setPageStyle(int i) {
        this.pageStyle = i;
    }

    public final void setServerLatency(String str) {
        this.serverLatency = str;
    }

    public final void setServerTransParams(String str) {
        this.serverTransParams = str;
    }

    public NearbyC2HomepageInfo(C978060bRx c978060bRx, C976610bPc c976610bPc, String str, String str2, String str3, Integer num, int i, boolean z, int i2, int i3, Boolean bool, Boolean bool2, String str4, boolean z2, Map<String, Object> map, List<C785240UkR> list, C990230bla c990230bla, String str5) {
        this.controlInfo = c978060bRx;
        this.feedConfig = c976610bPc;
        this.geckoConfig = str;
        this.serverLatency = str2;
        this.deliveryInfo = str3;
        this.feedStartPosition = num;
        this.hasMore = i;
        this.multiTabEnabled = z;
        this.pageStyle = i2;
        this.currentFeedTab = i3;
        this.autoSwitchCurrTab = bool;
        this.forceUpdateTabs = bool2;
        this.feedDebugFilterText = str4;
        this.feedUpdateEnable = z2;
        this.lifeTrackParam = map;
        this.asyncUpdateModules = list;
        this.locationInfo = c990230bla;
        this.serverTransParams = str5;
    }
}
