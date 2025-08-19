package com.bytedance.creativex.stickpoint.core;

import X.C1900840zSJ;
import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.draft.DraftTransMark;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.Serializable;

/* loaded from: classes32.dex */
public final class CXStickPointMusicAlg implements Serializable {
    public static int BEATES_FILE_DEFAULT;

    @SerializedName("alg_type")
    public int algType = BEATES_FILE_DEFAULT;

    @SerializedName("defaultlocal_path")
    @DraftTransMark
    public String defaultLocalPath;

    @SerializedName("defaultlocal_url")
    public String defaultLocalUrl;

    @SerializedName("downbeats_path")
    @DraftTransMark
    public String downBeatsPath;

    @SerializedName("downbeats_url")
    public String downBeatsUrl;

    @SerializedName("manmodebeats_path")
    @DraftTransMark
    public String manModeBeatsPath;

    @SerializedName("manmodebeats_url")
    public String manModeBeatsUrl;

    @SerializedName("max_seg")
    public int maxSeg;

    @SerializedName("min_seg")
    public int minSeg;

    @SerializedName("music_id")
    public String musicId;

    @SerializedName("nostrengthbeats_path")
    @DraftTransMark
    public String noStrengthBeatsPath;

    @SerializedName("nostrengthbeats_url")
    public String noStrengthBeatsUrl;

    @SerializedName("vebeats_path")
    @DraftTransMark
    public String veBeatsPath;

    @SerializedName("vebeats_url")
    public String veBeatsUrl;
    public static final C1900840zSJ Companion = new Object() { // from class: X.0zSJ
    };
    public static int BEATES_FILE_SERVER_C = 1;
    public static int BEATES_FILE_BEATS_A0 = 2;
    public static int BEATES_FILE_CUSTOM = 3;

    public final int getAlgType() {
        return this.algType;
    }

    public final String getDefaultLocalPath() {
        return this.defaultLocalPath;
    }

    public final String getDefaultLocalUrl() {
        return this.defaultLocalUrl;
    }

    public final String getDownBeatsPath() {
        return this.downBeatsPath;
    }

    public final String getDownBeatsUrl() {
        return this.downBeatsUrl;
    }

    public final String getManModeBeatsPath() {
        return this.manModeBeatsPath;
    }

    public final String getManModeBeatsUrl() {
        return this.manModeBeatsUrl;
    }

    public final int getMaxSeg() {
        return this.maxSeg;
    }

    public final int getMinSeg() {
        return this.minSeg;
    }

    public final String getMusicId() {
        return this.musicId;
    }

    public final String getNoStrengthBeatsPath() {
        return this.noStrengthBeatsPath;
    }

    public final String getNoStrengthBeatsUrl() {
        return this.noStrengthBeatsUrl;
    }

    public final String getVeBeatsPath() {
        return this.veBeatsPath;
    }

    public final String getVeBeatsUrl() {
        return this.veBeatsUrl;
    }

    public final boolean existOnSetAlgFile() {
        return FileUtils.LIZJ(this.veBeatsPath);
    }

    public final boolean hasOnSetAlgUrl() {
        return !TextUtils.isEmpty(this.veBeatsUrl);
    }

    public final boolean isSuccessivelyAlgType() {
        int i = this.algType;
        if (i != BEATES_FILE_SERVER_C && i != BEATES_FILE_BEATS_A0 && i != BEATES_FILE_CUSTOM) {
            return false;
        }
        return true;
    }

    public final boolean existSuccessivelyAlgFile() {
        int i = this.algType;
        if (i == BEATES_FILE_BEATS_A0) {
            return FileUtils.LIZJ(this.veBeatsPath);
        }
        if (i == BEATES_FILE_SERVER_C) {
            return FileUtils.LIZJ(this.downBeatsPath);
        }
        if (i == BEATES_FILE_CUSTOM) {
            return FileUtils.LIZJ(this.manModeBeatsPath);
        }
        return false;
    }

    public final boolean hasSuccessivelyAlgUrl() {
        int i = this.algType;
        if (i == BEATES_FILE_BEATS_A0) {
            return !TextUtils.isEmpty(this.veBeatsUrl);
        }
        if (i == BEATES_FILE_SERVER_C) {
            return !TextUtils.isEmpty(this.downBeatsUrl);
        }
        if (i == BEATES_FILE_CUSTOM && !TextUtils.isEmpty(this.manModeBeatsUrl)) {
            return true;
        }
        return false;
    }

    public final void setAlgType(int i) {
        this.algType = i;
    }

    public final void setDefaultLocalPath(String str) {
        this.defaultLocalPath = str;
    }

    public final void setDefaultLocalUrl(String str) {
        this.defaultLocalUrl = str;
    }

    public final void setDownBeatsPath(String str) {
        this.downBeatsPath = str;
    }

    public final void setDownBeatsUrl(String str) {
        this.downBeatsUrl = str;
    }

    public final void setManModeBeatsPath(String str) {
        this.manModeBeatsPath = str;
    }

    public final void setManModeBeatsUrl(String str) {
        this.manModeBeatsUrl = str;
    }

    public final void setMaxSeg(int i) {
        this.maxSeg = i;
    }

    public final void setMinSeg(int i) {
        this.minSeg = i;
    }

    public final void setMusicId(String str) {
        this.musicId = str;
    }

    public final void setNoStrengthBeatsPath(String str) {
        this.noStrengthBeatsPath = str;
    }

    public final void setNoStrengthBeatsUrl(String str) {
        this.noStrengthBeatsUrl = str;
    }

    public final void setVeBeatsPath(String str) {
        this.veBeatsPath = str;
    }

    public final void setVeBeatsUrl(String str) {
        this.veBeatsUrl = str;
    }
}
