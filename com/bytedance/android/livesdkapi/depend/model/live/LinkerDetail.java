package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class LinkerDetail extends FlexModelBase<com.bytedance.android.livesdk.link.model.ILinkerDetail> implements com.bytedance.android.livesdk.link.model.ILinkerDetail {

    @SerializedName("accept_audience_pre_apply")
    public boolean anchorAcceptAudiencePreApply;

    @SerializedName("manual_open_ui")
    public int anchorManualOpenUiLayout;

    @SerializedName("client_ui_info")
    public String clientUiInfo;

    @SerializedName("enlarge_guest_turn_on_source")
    public long enlargeGuestTurnOnSource;

    @SerializedName("feature_list")
    public List<Long> featureList;

    @SerializedName("forbid_apply_from_other")
    public boolean forbidApplyFromOther;

    @SerializedName("function_type")
    public String functionType2;

    @SerializedName("init_source")
    public String initSource;

    @SerializedName("enable_audience_linkmic")
    public int integrationAnchorEnableAudienceLinkmic;
    public boolean isFlexibleTeamFight;
    public boolean isTeamFightShowing;

    @SerializedName("ktv_exhibit_mode")
    public int ktvExhibitMode;

    @SerializedName("ktv_lyric_mode")
    public String ktvLyricMode;

    @SerializedName("big_party_layout_config_version")
    public int layoutConfigVersion;

    @SerializedName("playmode_detail")
    public Map<String, String> playModeDetail;

    @SerializedName("linker_play_modes")
    public List<Long> playModes;

    @SerializedName("linker_ui_layout")
    public int uiLayout;

    @Override // com.bytedance.android.livesdk.link.model.ILinkerDetail
    public void setIntegrationAnchorEnableAudienceLinkmic(int i) {
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerDetail
    public boolean getAnchorAcceptAudiencePreApply() {
        return this.anchorAcceptAudiencePreApply;
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerDetail
    public int getAnchorManualUiLayout() {
        return this.anchorManualOpenUiLayout;
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerDetail
    public String getClientUiInfo() {
        return this.clientUiInfo;
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerDetail
    public long getEnlargeGuestTurnOnSource() {
        return this.enlargeGuestTurnOnSource;
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerDetail
    public List<Long> getFeatureList() {
        return this.featureList;
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerDetail
    public boolean getForbidApplyFromOther() {
        return this.forbidApplyFromOther;
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerDetail
    public String getFunctionType2() {
        return this.functionType2;
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerDetail
    public String getInitSource() {
        return this.initSource;
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerDetail
    public int getIntegrationAnchorEnableAudienceLinkmic() {
        return this.integrationAnchorEnableAudienceLinkmic;
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerDetail
    public int getKtvExhibitMode() {
        return this.ktvExhibitMode;
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerDetail
    public String getKtvLyricMode() {
        return this.ktvLyricMode;
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerDetail
    public int getLayoutConfigVersion() {
        return this.layoutConfigVersion;
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerDetail
    public Map<String, String> getPlayModeDetail() {
        return this.playModeDetail;
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerDetail
    public List<Long> getPlayModes() {
        return this.playModes;
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerDetail
    public int getUiLayout() {
        return this.uiLayout;
    }

    public boolean isAnchorAcceptAudiencePreApply() {
        return this.anchorAcceptAudiencePreApply;
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerDetail
    public boolean isFlexibleTeamFight() {
        return this.isFlexibleTeamFight;
    }

    public boolean isForbidApplyFromOther() {
        return this.forbidApplyFromOther;
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerDetail
    public boolean isTeamFightShowing() {
        return this.isTeamFightShowing;
    }

    public LinkerDetail() {
        super(com.bytedance.android.livesdk.link.model.ILinkerDetail.class);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LinkerDetail{uiLayout=");
        sb.append(this.uiLayout);
        sb.append(", playModes=");
        sb.append(this.playModes);
        sb.append(", function_type =");
        sb.append(this.functionType2);
        sb.append(", init_source =");
        sb.append(this.initSource);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerDetail
    public void setAnchorAcceptAudiencePreApply(boolean z) {
        this.anchorAcceptAudiencePreApply = z;
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerDetail
    public void setAnchorManualUiLayout(int i) {
        this.anchorManualOpenUiLayout = i;
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerDetail
    public void setClientUiInfo(String str) {
        this.clientUiInfo = str;
    }

    public void setEnlargeGuestTurnOnSource(long j) {
        this.enlargeGuestTurnOnSource = j;
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerDetail
    public void setFlexibleTeamFight(boolean z) {
        this.isFlexibleTeamFight = z;
    }

    public void setForbidApplyFromOther(boolean z) {
        this.forbidApplyFromOther = z;
    }

    public void setFunctionType2(String str) {
        this.functionType2 = str;
    }

    public void setInitSource(String str) {
        this.initSource = str;
    }

    public void setKtvExhibitMode(int i) {
        this.ktvExhibitMode = i;
    }

    public void setKtvLyricMode(String str) {
        this.ktvLyricMode = str;
    }

    public void setLayoutConfigVersion(int i) {
        this.layoutConfigVersion = i;
    }

    public void setPlayModeDetail(Map<String, String> map) {
        this.playModeDetail = map;
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerDetail
    public void setPlayModes(List<Long> list) {
        this.playModes = list;
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerDetail
    public void setTeamFightShowing(boolean z) {
        this.isTeamFightShowing = z;
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerDetail
    public void setUiLayout(int i) {
        this.uiLayout = i;
    }
}
