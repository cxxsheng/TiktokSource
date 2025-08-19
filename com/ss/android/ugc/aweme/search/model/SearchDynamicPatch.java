package com.ss.android.ugc.aweme.search.model;

import X.C893900YvJ;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.TemplateData;
import com.ss.android.ugc.aweme.commercialize.model.SearchAdEggData;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetTrack;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public class SearchDynamicPatch extends DynamicPatch {

    @SerializedName("aweme_id")
    public String awemeId;

    @SerializedName("aweme_index")
    public int awemeIndex;
    public transient JSONObject b;

    @SerializedName("event_track")
    public C893900YvJ eventTrack;

    @SerializedName("fall_back_lynx_schema")
    public String fallbackLynxSchema;

    @SerializedName("filtered_in_video_detail")
    public int filteredInVideoDetail;
    public volatile transient Map<String, Object> globalProps;

    @SerializedName("music_info")
    public NetTrack musicInfo;
    public int realShowTimes;

    @SerializedName("ad_egg")
    public SearchAdEggData searchAdEggData;

    @SerializedName("selected_tab")
    public Integer selectedTab;

    @SerializedName("show_feedback")
    public boolean showFeedback;
    public transient Map<String, Object> subcardCommonData;
    public volatile transient TemplateBundle templateBundle;
    public volatile transient TemplateData templateData;

    @SerializedName("waterfall_layout_schema")
    public String waterfallLayoutSchema;

    @SerializedName("waterfall_layout_single_schema")
    public String waterfallLayoutSingleSchema;
    public volatile transient AtomicBoolean used = new AtomicBoolean(false);
    public volatile transient Object cardLynxModel = null;

    public String getAwemeId() {
        return this.awemeId;
    }

    public int getAwemeIndex() {
        return this.awemeIndex;
    }

    public int getFilteredInVideoDetail() {
        return this.filteredInVideoDetail;
    }

    public String getWaterfallLayoutSchema() {
        return this.waterfallLayoutSchema;
    }

    public String getWaterfallLayoutSingleSchema() {
        return this.waterfallLayoutSingleSchema;
    }

    public boolean isShowFeedback() {
        return this.showFeedback;
    }

    public JSONObject getRawDataJson() {
        if (this.b == null) {
            try {
                this.b = new JSONObject(getRawData());
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.mo.sea269", "gradj", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
            if (this.b == null) {
                this.b = new JSONObject();
            }
        }
        return this.b;
    }

    public void setAwemeId(String str) {
        this.awemeId = str;
    }

    public void setAwemeIndex(int i) {
        this.awemeIndex = i;
    }

    public void setFilteredInVideoDetail(int i) {
        this.filteredInVideoDetail = i;
    }

    public void setWaterfallLayoutSchema(String str) {
        this.waterfallLayoutSchema = str;
    }

    public void setWaterfallLayoutSingleSchema(String str) {
        this.waterfallLayoutSingleSchema = str;
    }
}
