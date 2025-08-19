package com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances;

import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.rips.ExposeApi;

/* loaded from: classes29.dex */
public interface DisableInputActionApi extends ExposeApi {
    void check(Boolean bool);

    LiveData<Boolean> exposeState();
}
