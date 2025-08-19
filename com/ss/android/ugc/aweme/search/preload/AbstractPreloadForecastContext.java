package com.ss.android.ugc.aweme.search.preload;

import bolts.Task;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public abstract class AbstractPreloadForecastContext {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public abstract Task<SearchForecastDataResponse> LIZ();

    public abstract Task<SearchForecastDataResponse> LIZIZ();

    public final String getKeyword() {
        return this.LIZ;
    }

    public final String getPredictId() {
        return this.LJ;
    }

    public final String getScene() {
        return this.LIZJ;
    }

    public final String getSearchSource() {
        return this.LIZIZ;
    }

    public AbstractPreloadForecastContext(String keyword, String searchSource, String scene, String str, String str2) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(searchSource, "searchSource");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = keyword;
        this.LIZIZ = searchSource;
        this.LIZJ = scene;
        this.LIZLLL = str;
        this.LJ = str2;
    }
}
