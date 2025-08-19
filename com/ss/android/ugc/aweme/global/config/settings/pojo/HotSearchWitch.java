package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.bytedance.ies.NullValueException;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes49.dex */
public class HotSearchWitch {

    @SerializedName("hotsearch_aweme_billboard_switch")
    public Boolean hotsearchAwemeBillboardSwitch;

    @SerializedName("hotsearch_billboard_switch")
    public Boolean hotsearchBillboardSwitch;

    @SerializedName("hotsearch_music_billboard_switch")
    public Boolean hotsearchMusicBillboardSwitch;

    @SerializedName("hotsearch_positive_energy_billboard_switch")
    public Boolean hotsearchPositiveEnergyBillboardSwitch;

    @SerializedName("hotsearch_star_billboard_switch")
    public Boolean hotsearchStarBillboardSwitch;

    public Boolean getHotsearchAwemeBillboardSwitch() throws NullValueException {
        Boolean bool = this.hotsearchAwemeBillboardSwitch;
        if (bool != null) {
            return bool;
        }
        throw new NullValueException();
    }

    public Boolean getHotsearchBillboardSwitch() throws NullValueException {
        Boolean bool = this.hotsearchBillboardSwitch;
        if (bool != null) {
            return bool;
        }
        throw new NullValueException();
    }

    public Boolean getHotsearchMusicBillboardSwitch() throws NullValueException {
        Boolean bool = this.hotsearchMusicBillboardSwitch;
        if (bool != null) {
            return bool;
        }
        throw new NullValueException();
    }

    public Boolean getHotsearchPositiveEnergyBillboardSwitch() throws NullValueException {
        Boolean bool = this.hotsearchPositiveEnergyBillboardSwitch;
        if (bool != null) {
            return bool;
        }
        throw new NullValueException();
    }

    public Boolean getHotsearchStarBillboardSwitch() throws NullValueException {
        Boolean bool = this.hotsearchStarBillboardSwitch;
        if (bool != null) {
            return bool;
        }
        throw new NullValueException();
    }
}
