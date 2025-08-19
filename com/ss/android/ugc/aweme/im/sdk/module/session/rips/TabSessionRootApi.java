package com.ss.android.ugc.aweme.im.sdk.module.session.rips;

import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.rips.ExposeApi;

/* loaded from: classes29.dex */
public interface TabSessionRootApi extends ExposeApi {
    void closePopupWindow();

    LiveData<Boolean> getSpecActTipsShow();
}
