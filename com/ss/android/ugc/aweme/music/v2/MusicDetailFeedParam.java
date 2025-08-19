package com.ss.android.ugc.aweme.music.v2;

import X.InterfaceC1336370kls;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import java.util.HashMap;

/* loaded from: classes22.dex */
public final class MusicDetailFeedParam extends DetailFeedParam implements InterfaceC1336370kls {
    public boolean isMultiDetail;
    public String musicUnavailableReason;
    public HashMap<String, Object> queryMap;
    public String rhapRetrieverNames;

    public final String getMusicUnavailableReason() {
        return this.musicUnavailableReason;
    }

    public final HashMap<String, Object> getQueryMap() {
        return this.queryMap;
    }

    @Override // X.InterfaceC1336370kls
    public String getRhapRetrieverNames() {
        return this.rhapRetrieverNames;
    }

    public final boolean isMultiDetail() {
        return this.isMultiDetail;
    }

    public final void setMultiDetail(boolean z) {
        this.isMultiDetail = z;
    }

    public final void setMusicUnavailableReason(String str) {
        this.musicUnavailableReason = str;
    }

    public final void setQueryMap(HashMap<String, Object> map) {
        this.queryMap = map;
    }

    public void setRhapRetrieverNames(String str) {
        this.rhapRetrieverNames = str;
    }
}
