package com.ss.android.ugc.aweme.helper.ambient.lifecycle;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchBackgroundConfig;

/* loaded from: classes20.dex */
public final class AmbientLifeCycleParams {
    public final FragmentActivity LIZ;
    public final SearchBackgroundConfig LIZIZ;

    public final FragmentActivity getContext() {
        return this.LIZ;
    }

    public final SearchBackgroundConfig getSearchBackgroundConfig() {
        return this.LIZIZ;
    }

    public AmbientLifeCycleParams(FragmentActivity fragmentActivity, SearchBackgroundConfig searchBackgroundConfig) {
        this.LIZ = fragmentActivity;
        this.LIZIZ = searchBackgroundConfig;
    }
}
