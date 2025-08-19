package com.ss.android.ugc.aweme.simkit.model.bitrateselect;

import X.C0AQK;
import X.C13OK;
import X.C13OO;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.simkit.model.BaseResponse;
import com.ss.android.ugc.aweme.simkit.model.hwdec.PlayerTypeAbConfigV2;
import java.util.List;

/* loaded from: classes36.dex */
public class RateSettingsResponse<T extends PlayerTypeAbConfigV2> extends BaseResponse {

    @SerializedName("adaptive_gear_group")
    public C0AQK adaptiveGearGroup;

    @SerializedName("auto_biterate_curv")
    public C13OO autoBitrateCurve;

    @SerializedName("auto_bitrate_params")
    public C13OK autoBitrateSet;

    @SerializedName("auto_bitrate_params_live")
    public C13OK autoBitrateSetLive;

    @SerializedName("auto_bitrate_params_music")
    public C13OK autoBitrateSetMusic;

    @SerializedName("bandwidth_map")
    public List<BandwidthSet> bandwidthSet;

    @SerializedName("player_type_v2")
    public T decodeType;

    @SerializedName("default_gear_group")
    public String defaultGearGroup;

    @SerializedName("definition_gear_group")
    public C0AQK definitionGearGroup;

    @SerializedName("flow_gear_group")
    public C0AQK flowGearGroup;

    @SerializedName("gear_set")
    public List<GearSet> gearSet;

    public C0AQK getAdaptiveGearGroup() {
        return this.adaptiveGearGroup;
    }

    public C13OK getAutoBitrateSetLive() {
        return this.autoBitrateSetLive;
    }

    public C13OK getAutoBitrateSetMusic() {
        return this.autoBitrateSetMusic;
    }

    public List<BandwidthSet> getBandwidthSet() {
        return this.bandwidthSet;
    }

    public PlayerTypeAbConfigV2 getDecodeType() {
        return this.decodeType;
    }

    public String getDefaultGearGroup() {
        return this.defaultGearGroup;
    }

    public C0AQK getDefinitionGearGroup() {
        return this.definitionGearGroup;
    }

    public C0AQK getFlowGearGroup() {
        return this.flowGearGroup;
    }

    public List<GearSet> getGearSet() {
        return this.gearSet;
    }

    public C13OK getHighBitrateCurve() {
        C13OK c13okLIZ;
        C13OO c13oo = this.autoBitrateCurve;
        if (c13oo == null || (c13okLIZ = c13oo.LIZ()) == null) {
            return this.autoBitrateSet;
        }
        return c13okLIZ;
    }

    public C13OK getLowQltyCurv() {
        C13OO c13oo = this.autoBitrateCurve;
        if (c13oo == null) {
            return null;
        }
        return c13oo.LIZIZ();
    }

    public C13OK getAutoBitrateSet() {
        C13OK c13ok = this.autoBitrateSet;
        if (c13ok != null && TextUtils.equals("none", c13ok.LIZ())) {
            this.autoBitrateSet.LJFF("default");
        }
        return this.autoBitrateSet;
    }

    public boolean isValid() {
        if (this.adaptiveGearGroup != null) {
            if (this.gearSet != null || this.bandwidthSet != null || this.autoBitrateSet != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.simkit.model.BaseResponse
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RateSettingsResponse{flowGearGroup=");
        sb.append(this.flowGearGroup);
        sb.append(", adaptiveGearGroup=");
        sb.append(this.adaptiveGearGroup);
        sb.append(", defaultGearGroup='");
        sb.append(this.defaultGearGroup);
        sb.append('\'');
        sb.append(", definitionGearGroup=");
        sb.append(this.definitionGearGroup);
        sb.append(", gearSet=");
        sb.append(this.gearSet);
        sb.append(", bandwidthSet=");
        sb.append(this.bandwidthSet);
        sb.append(", autoBitrateSet=");
        sb.append(this.autoBitrateSet);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setAdaptiveGearGroup(C0AQK c0aqk) {
        this.adaptiveGearGroup = c0aqk;
    }

    public void setAutoBitrateSet(C13OK c13ok) {
        this.autoBitrateSet = c13ok;
    }

    public void setAutoBitrateSetLive(C13OK c13ok) {
        this.autoBitrateSetLive = c13ok;
    }

    public void setAutoBitrateSetMusic(C13OK c13ok) {
        this.autoBitrateSetMusic = c13ok;
    }

    public void setBandwidthSet(List<BandwidthSet> list) {
        this.bandwidthSet = list;
    }

    public void setDefaultGearGroup(String str) {
        this.defaultGearGroup = str;
    }

    public void setDefinitionGearGroup(C0AQK c0aqk) {
        this.definitionGearGroup = c0aqk;
    }

    public void setFlowGearGroup(C0AQK c0aqk) {
        this.flowGearGroup = c0aqk;
    }

    public void setGearSet(List<GearSet> list) {
        this.gearSet = list;
    }
}
