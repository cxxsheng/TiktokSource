package com.ss.android.ugc.aweme.feed.model;

import com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FeedResumePlayParam extends FeedPlayBaseParam {
    public int adPlayTimes;
    public Long currentPosition;
    public IBaseListFragmentPanel listFragmentPanel;
    public String reactSessionId;

    public final Long LIZJ() {
        return this.currentPosition;
    }

    public final String LIZLLL() {
        return this.reactSessionId;
    }

    public final IBaseListFragmentPanel getListFragmentPanel() {
        return this.listFragmentPanel;
    }

    public final void LJ(int i) {
        this.adPlayTimes = i;
    }

    public FeedResumePlayParam(IBaseListFragmentPanel listFragmentPanel, String str, String str2, Long l) {
        Intrinsics.checkNotNullParameter(listFragmentPanel, "listFragmentPanel");
        this.listFragmentPanel = listFragmentPanel;
        this.adPlayTimes = 0;
        this.reactSessionId = str2;
        this.currentPosition = l;
        LIZIZ(str);
    }
}
