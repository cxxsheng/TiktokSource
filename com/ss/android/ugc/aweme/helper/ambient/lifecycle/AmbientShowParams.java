package com.ss.android.ugc.aweme.helper.ambient.lifecycle;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchBackgroundConfig;

/* loaded from: classes20.dex */
public final class AmbientShowParams {
    public final FragmentActivity LIZ;
    public final SearchBackgroundConfig LIZIZ;
    public final int LIZJ;

    public final FragmentActivity getContext() {
        return this.LIZ;
    }

    public final SearchBackgroundConfig getSearchBackgroundConfig() {
        return this.LIZIZ;
    }

    public final int getSource() {
        return this.LIZJ;
    }

    public AmbientShowParams(FragmentActivity fragmentActivity, SearchBackgroundConfig searchBackgroundConfig, int i) {
        this.LIZ = fragmentActivity;
        this.LIZIZ = searchBackgroundConfig;
        this.LIZJ = i;
    }
}
