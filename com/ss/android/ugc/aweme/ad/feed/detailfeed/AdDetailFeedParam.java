package com.ss.android.ugc.aweme.ad.feed.detailfeed;

import X.C19OA;
import X.C405901bC;
import X.InterfaceC21574319Oo;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.ui.PopupWindowController;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.ui.TimerController;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.draw.model.DrawTaskData;
import com.ss.android.ugc.aweme.draw.model.DrawTrackModel;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes40.dex */
public final class AdDetailFeedParam extends DetailFeedParam {
    public AdDetailFeedRewardModel adDetailFeedRewardModel;
    public transient Map<String, C405901bC> b;
    public transient C19OA c;
    public String contextTrace;
    public transient InterfaceC21574319Oo d;
    public transient PopupWindowController e;
    public transient TimerController f;
    public boolean isCommentListShowing;
    public boolean isFallbackAd;
    public boolean isTasksCompleted;
    public final Map<Long, DrawTaskData> taskCache = new LinkedHashMap();
    public DrawTrackModel trackModel;

    public final InterfaceC21574319Oo getAdDetailFeedCallback() {
        return this.d;
    }

    public final AdDetailFeedRewardModel getAdDetailFeedRewardModel() {
        return this.adDetailFeedRewardModel;
    }

    public final String getContextTrace() {
        return this.contextTrace;
    }

    public final C19OA getPendantDelegate() {
        return this.c;
    }

    public final Map<String, C405901bC> getSchemaMap() {
        return this.b;
    }

    public final Map<Long, DrawTaskData> getTaskCache() {
        return this.taskCache;
    }

    public final TimerController getTimerController() {
        return this.f;
    }

    public final DrawTrackModel getTrackModel() {
        return this.trackModel;
    }

    public final PopupWindowController getWindowController() {
        return this.e;
    }

    public final boolean isCommentListShowing() {
        return this.isCommentListShowing;
    }

    public final boolean isFallbackAd() {
        return this.isFallbackAd;
    }

    public final boolean isTasksCompleted() {
        return this.isTasksCompleted;
    }

    public final void setAdDetailFeedCallback(InterfaceC21574319Oo interfaceC21574319Oo) {
        this.d = interfaceC21574319Oo;
    }

    public final void setAdDetailFeedRewardModel(AdDetailFeedRewardModel adDetailFeedRewardModel) {
        this.adDetailFeedRewardModel = adDetailFeedRewardModel;
    }

    public final void setCommentListShowing(boolean z) {
        this.isCommentListShowing = z;
    }

    public final void setContextTrace(String str) {
        this.contextTrace = str;
    }

    public final void setFallbackAd(boolean z) {
        this.isFallbackAd = z;
    }

    public final void setPendantDelegate(C19OA c19oa) {
        this.c = c19oa;
    }

    public final void setSchemaMap(Map<String, C405901bC> map) {
        this.b = map;
    }

    public final void setTasksCompleted(boolean z) {
        this.isTasksCompleted = z;
    }

    public final void setTimerController(TimerController timerController) {
        this.f = timerController;
    }

    public final void setTrackModel(DrawTrackModel drawTrackModel) {
        this.trackModel = drawTrackModel;
    }

    public final void setWindowController(PopupWindowController popupWindowController) {
        this.e = popupWindowController;
    }
}
