package com.ss.android.ugc.aweme.im.business.chat.feature.aggregationbar;

import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.rips.ExposeApi;
import kotlin.Deprecated;

@Deprecated(message = "server支持官方群浮条新框架后删除")
/* loaded from: classes29.dex */
public interface AggregationBarUIApi extends ExposeApi {
    void foldAggregationBar();

    LiveData<Boolean> getAggregationBarShow();

    boolean isFold();

    boolean isVisible();
}
