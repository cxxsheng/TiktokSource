package com.ss.android.ugc.aweme.search.tabguide.model;

import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* loaded from: classes20.dex */
public final class IconInfo {

    @SerializedName("id")
    public int LIZ;

    @SerializedName("type")
    public int LIZIZ;

    @SerializedName("icon_url")
    public String LIZJ;

    @SerializedName("text")
    public String LIZLLL;

    @SerializedName("tab_guide_extra")
    public Map<String, String> LJ;

    @SerializedName("tab_type")
    public String LJFF;

    @SerializedName("clickable")
    public boolean LJI;

    @SerializedName("exit_info")
    public ExitInfo LJII;

    @SerializedName("demotion_info")
    public DemotionInfo LJIIIIZZ;
    public boolean LJIIIZ;

    public final boolean getClickable() {
        return this.LJI;
    }

    public final DemotionInfo getDemotionInfo() {
        return this.LJIIIIZZ;
    }

    public final ExitInfo getExitInfo() {
        return this.LJII;
    }

    public final boolean getFromCommodityCenter() {
        return this.LJIIIZ;
    }

    public final String getIconUrl() {
        return this.LIZJ;
    }

    public final int getId() {
        return this.LIZ;
    }

    public final Map<String, String> getTabGuideExtra() {
        return this.LJ;
    }

    public final String getTabType() {
        return this.LJFF;
    }

    public final String getText() {
        return this.LIZLLL;
    }

    public final int getType() {
        return this.LIZIZ;
    }

    public final IconInfo clone() {
        IconInfo iconInfo = new IconInfo();
        iconInfo.LIZ = this.LIZ;
        iconInfo.LIZIZ = this.LIZIZ;
        iconInfo.LIZJ = this.LIZJ;
        iconInfo.LIZLLL = this.LIZLLL;
        iconInfo.LJFF = this.LJFF;
        iconInfo.LJI = this.LJI;
        iconInfo.LJII = this.LJII;
        iconInfo.LJIIIIZZ = this.LJIIIIZZ;
        iconInfo.LJ = this.LJ;
        iconInfo.LJIIIZ = this.LJIIIZ;
        return iconInfo;
    }

    public final void setClickable(boolean z) {
        this.LJI = z;
    }

    public final void setFromCommodityCenter(boolean z) {
        this.LJIIIZ = z;
    }

    public final void setIconUrl(String str) {
        this.LIZJ = str;
    }

    public final void setTabType(String str) {
        this.LJFF = str;
    }

    public final void setText(String str) {
        this.LIZLLL = str;
    }

    public final void setType(int i) {
        this.LIZIZ = i;
    }
}
