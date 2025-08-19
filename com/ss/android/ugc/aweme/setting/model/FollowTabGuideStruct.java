package com.ss.android.ugc.aweme.setting.model;

import X.C02TQ;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes36.dex */
public final class FollowTabGuideStruct implements Serializable {

    @SerializedName("follow_tab_guide_times")
    public int followTabGuideTime;

    @SerializedName("follow_tab_guide_word")
    public String followTabGuideWord = "";

    public Class getGsonSetClass() {
        return FollowTabGuideStruct.class;
    }

    public void setGsonField(String str, Object obj) {
        int iHashCode = str.hashCode();
        if (iHashCode == -372838901) {
            if (str.equals("follow_tab_guide_times")) {
                this.followTabGuideTime = C02TQ.LIZLLL(obj);
            }
        } else if (iHashCode == 1096446885 && str.equals("follow_tab_guide_word")) {
            this.followTabGuideWord = C02TQ.LJI(obj);
        }
    }

    public final int getFollowTabGuideTime() {
        return this.followTabGuideTime;
    }

    public final String getFollowTabGuideWord() {
        return this.followTabGuideWord;
    }

    public final void setFollowTabGuideTime(int i) {
        this.followTabGuideTime = i;
    }

    public final void setFollowTabGuideWord(String str) {
        this.followTabGuideWord = str;
    }
}
