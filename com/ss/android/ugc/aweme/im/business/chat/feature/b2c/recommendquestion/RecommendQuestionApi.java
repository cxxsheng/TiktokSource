package com.ss.android.ugc.aweme.im.business.chat.feature.b2c.recommendquestion;

import X.C1716810ufU;
import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.rips.ExposeApi;

/* loaded from: classes29.dex */
public interface RecommendQuestionApi extends ExposeApi {
    void clear(boolean z);

    boolean hasContent();

    LiveData<C1716810ufU> recommendQuestionEvent();
}
