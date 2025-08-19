package com.ss.android.ugc.aweme.discover.model;

import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.HashMap;

/* loaded from: classes15.dex */
public final class SearchBullet {
    public final HashMap<String, Object> customGlobalProps;
    public DynamicPatch dynamicPatch;
    public final LogPbBean logPb;
    public final int position;

    public final DynamicPatch LIZ() {
        return this.dynamicPatch;
    }

    public final LogPbBean LIZIZ() {
        return this.logPb;
    }

    public final int LIZJ() {
        return this.position;
    }

    public final HashMap<String, Object> getCustomGlobalProps() {
        return this.customGlobalProps;
    }

    public SearchBullet(DynamicPatch dynamicPatch, int i, LogPbBean logPbBean, HashMap<String, Object> map) {
        this.dynamicPatch = dynamicPatch;
        this.position = i;
        this.logPb = logPbBean;
        this.customGlobalProps = map;
    }
}
