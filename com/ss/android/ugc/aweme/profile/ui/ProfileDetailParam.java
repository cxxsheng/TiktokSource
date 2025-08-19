package com.ss.android.ugc.aweme.profile.ui;

import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public class ProfileDetailParam extends DetailFeedParam {
    public boolean hasClickedPlayHistory;
    public List<String> unReadAids;
    public int playHistoryIndex = -1;
    public String playHistoryAid = "";

    public final boolean getHasClickedPlayHistory() {
        return this.hasClickedPlayHistory;
    }

    public final String getPlayHistoryAid() {
        return this.playHistoryAid;
    }

    public final int getPlayHistoryIndex() {
        return this.playHistoryIndex;
    }

    public final List<String> getUnReadAids() {
        return this.unReadAids;
    }

    public final void setHasClickedPlayHistory(boolean z) {
        this.hasClickedPlayHistory = z;
    }

    public final void setPlayHistoryIndex(int i) {
        this.playHistoryIndex = i;
    }

    public final void setUnReadAids(List<String> list) {
        this.unReadAids = list;
    }

    public final void setPlayHistoryAid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.playHistoryAid = str;
    }
}
