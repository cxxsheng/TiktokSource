package com.bytedance.common.ultra.danmaku.empty;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes14.dex */
public final class ESHolderInfo {
    public static final int $stable = 8;
    public String authorId;
    public String currentVideoId;
    public String enterFrom;
    public Boolean isLandscapeStatus;
    public final ESSceneContainer currentSceneSet = new ESSceneContainer(ESTrackCenter.INSTANCE.getEsContainerDelayTime());
    public final Map<EScene, Set<EError>> abuseCases = new LinkedHashMap();
    public final List<String> abuseMethods = new ArrayList();

    public final Map<EScene, Set<EError>> getAbuseCases() {
        return this.abuseCases;
    }

    public final List<String> getAbuseMethods() {
        return this.abuseMethods;
    }

    public final String getAuthorId() {
        return this.authorId;
    }

    public final ESSceneContainer getCurrentSceneSet() {
        return this.currentSceneSet;
    }

    public final String getCurrentVideoId() {
        return this.currentVideoId;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final Boolean isLandscapeStatus() {
        return this.isLandscapeStatus;
    }

    public final void reset() {
        this.currentSceneSet.clear();
        this.currentVideoId = null;
        this.enterFrom = null;
        this.authorId = null;
        this.isLandscapeStatus = null;
        this.abuseCases.clear();
        this.abuseMethods.clear();
    }

    public final void setAuthorId(String str) {
        this.authorId = str;
    }

    public final void setCurrentVideoId(String str) {
        this.currentVideoId = str;
    }

    public final void setEnterFrom(String str) {
        this.enterFrom = str;
    }

    public final void setLandscapeStatus(Boolean bool) {
        this.isLandscapeStatus = bool;
    }
}
