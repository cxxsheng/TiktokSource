package com.ss.android.ugc.aweme.setting;

import X.C02TQ;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes.dex */
public final class MusicCoverOptStyleModel {

    @SerializedName("music_cover_opt_icon_url")
    public final String musicCoverOptIconUrl;

    @SerializedName("music_cover_opt_not_click_day")
    public final Integer musicCoverOptNotClickDay;

    @SerializedName("music_cover_opt_not_click_num")
    public final Integer musicCoverOptNotClickNum;

    @SerializedName("music_cover_opt_x_only_show_hour")
    public final Integer musicCoverOptOnlyShowHour;

    @SerializedName("music_cover_opt_text")
    public final String musicCoverOptText;

    public Class getGsonSetClass() {
        return MusicCoverOptStyleModel.class;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    public void setGsonField(String str, Object obj) {
        switch (str.hashCode()) {
            case -88652376:
                if (str.equals("music_cover_opt_x_only_show_hour")) {
                    this.musicCoverOptOnlyShowHour = C02TQ.LJ(obj);
                    break;
                }
                break;
            case 942648011:
                if (str.equals("music_cover_opt_not_click_day")) {
                    this.musicCoverOptNotClickDay = C02TQ.LJ(obj);
                    break;
                }
                break;
            case 942658229:
                if (str.equals("music_cover_opt_not_click_num")) {
                    this.musicCoverOptNotClickNum = C02TQ.LJ(obj);
                    break;
                }
                break;
            case 989942935:
                if (str.equals("music_cover_opt_icon_url")) {
                    this.musicCoverOptIconUrl = C02TQ.LJI(obj);
                    break;
                }
                break;
            case 1817932827:
                if (str.equals("music_cover_opt_text")) {
                    this.musicCoverOptText = C02TQ.LJI(obj);
                    break;
                }
                break;
        }
    }

    public final String getMusicCoverOptIconUrl() {
        return this.musicCoverOptIconUrl;
    }

    public final Integer getMusicCoverOptNotClickDay() {
        return this.musicCoverOptNotClickDay;
    }

    public final Integer getMusicCoverOptNotClickNum() {
        return this.musicCoverOptNotClickNum;
    }

    public final Integer getMusicCoverOptOnlyShowHour() {
        return this.musicCoverOptOnlyShowHour;
    }

    public final String getMusicCoverOptText() {
        return this.musicCoverOptText;
    }
}
