package com.ss.android.ugc.aweme.services.social.memories.sharememories.model;

import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.ugc.aweme.pixelplastic.ApplyTemplateVeDiffInfo;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MemoriesPublishSettings {
    public String autoAddTemplateSlotId;
    public ClickFrom enterEditMethod;
    public boolean isSilentPublish;
    public AVMusic music;
    public String nleString;
    public List<String> recommendIdList;
    public Object templateModel;
    public List<? extends Object> templateRecommendList;
    public List<ApplyTemplateVeDiffInfo> trackChangeInfo;

    public final String getAutoAddTemplateSlotId() {
        return this.autoAddTemplateSlotId;
    }

    public final AVMusic getMusic() {
        return this.music;
    }

    public final String getNleString() {
        return this.nleString;
    }

    public final List<String> getRecommendIdList() {
        return this.recommendIdList;
    }

    public final Object getTemplateModel() {
        return this.templateModel;
    }

    public final List<Object> getTemplateRecommendList() {
        return this.templateRecommendList;
    }

    public final List<ApplyTemplateVeDiffInfo> getTrackChangeInfo() {
        return this.trackChangeInfo;
    }

    public final boolean isSilentPublish() {
        return this.isSilentPublish;
    }

    public final ClickFrom getEnterEditMethod() {
        ClickFrom clickFrom = this.enterEditMethod;
        if (clickFrom != null) {
            return clickFrom;
        }
        Intrinsics.throwUninitializedPropertyAccessException("enterEditMethod");
        return null;
    }

    public final void setAutoAddTemplateSlotId(String str) {
        this.autoAddTemplateSlotId = str;
    }

    public final void setMusic(AVMusic aVMusic) {
        this.music = aVMusic;
    }

    public final void setNleString(String str) {
        this.nleString = str;
    }

    public final void setRecommendIdList(List<String> list) {
        this.recommendIdList = list;
    }

    public final void setSilentPublish(boolean z) {
        this.isSilentPublish = z;
    }

    public final void setTemplateModel(Object obj) {
        this.templateModel = obj;
    }

    public final void setTemplateRecommendList(List<? extends Object> list) {
        this.templateRecommendList = list;
    }

    public final void setTrackChangeInfo(List<ApplyTemplateVeDiffInfo> list) {
        this.trackChangeInfo = list;
    }

    public final void setEnterEditMethod(ClickFrom clickFrom) {
        Intrinsics.checkNotNullParameter(clickFrom, "<set-?>");
        this.enterEditMethod = clickFrom;
    }
}
