package com.ss.android.ugc.aweme.innerpush.api.banner;

import android.view.View;
import android.widget.TextView;
import com.ss.android.ugc.aweme.innerpush.api.model.BaseBannerBuildParam;

/* loaded from: classes44.dex */
public abstract class BaseNormativeBanner {
    public abstract View bindLayout(BaseBannerBuildParam baseBannerBuildParam);

    public abstract View getContentView();

    public abstract TextView getMTailTextTv();

    public void onDestroy() {
    }
}
