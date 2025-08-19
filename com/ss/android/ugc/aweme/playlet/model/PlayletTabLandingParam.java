package com.ss.android.ugc.aweme.playlet.model;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes42.dex */
public class PlayletTabLandingParam implements Serializable {
    public String extraParams;
    public String forceInsertSource;
    public String from;
    public String guideSeriesIds;
    public String insertAIds;
    public List<Aweme> insertAwemeList;
    public Boolean isFromTriggerLanding;
    public boolean playletTabDefaultStream;
    public int style;

    public String getExtraParams() {
        return this.extraParams;
    }

    public String getForceInsertSource() {
        return this.forceInsertSource;
    }

    public String getFrom() {
        return this.from;
    }

    public Boolean getFromTriggerLanding() {
        return this.isFromTriggerLanding;
    }

    public String getGuideSeriesIds() {
        return this.guideSeriesIds;
    }

    public String getInsertAIds() {
        return this.insertAIds;
    }

    public List<Aweme> getInsertAwemeList() {
        return this.insertAwemeList;
    }

    public int getStyle() {
        return this.style;
    }

    public boolean isPlayletTabDefaultStream() {
        return this.playletTabDefaultStream;
    }

    public void setExtraParams(String str) {
        this.extraParams = str;
    }

    public void setForceInsertSource(String str) {
        this.forceInsertSource = str;
    }

    public void setFrom(String str) {
        this.from = str;
    }

    public void setFromTriggerLanding(Boolean bool) {
        this.isFromTriggerLanding = bool;
    }

    public void setGuideSeriesIds(String str) {
        this.guideSeriesIds = str;
    }

    public void setInsertAIds(String str) {
        this.insertAIds = str;
    }

    public void setInsertAwemeList(List<Aweme> list) {
        this.insertAwemeList = list;
    }

    public void setPlayletTabDefaultStream(boolean z) {
        this.playletTabDefaultStream = z;
    }

    public void setStyle(int i) {
        this.style = i;
    }
}
