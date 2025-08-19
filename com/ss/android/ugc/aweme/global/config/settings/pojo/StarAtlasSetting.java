package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.bytedance.ies.NullValueException;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes49.dex */
public class StarAtlasSetting {

    @SerializedName("star_atlas_enable")
    public Boolean starAtlasEnable;

    @SerializedName("star_atlas_redirect_url")
    public String starAtlasRedirectUrl;

    @SerializedName("star_atlas_url")
    public String starAtlasUrl;

    public Boolean getStarAtlasEnable() throws NullValueException {
        Boolean bool = this.starAtlasEnable;
        if (bool != null) {
            return bool;
        }
        throw new NullValueException();
    }

    public String getStarAtlasRedirectUrl() throws NullValueException {
        String str = this.starAtlasRedirectUrl;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }

    public String getStarAtlasUrl() throws NullValueException {
        String str = this.starAtlasUrl;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }
}
