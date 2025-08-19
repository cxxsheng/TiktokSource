package com.ss.android.ugc.aweme.services.publish;

import android.app.Activity;

/* loaded from: classes14.dex */
public interface IPublishRetryService {
    boolean canShowCancelDialog(long j);

    void dismiss(String str);

    boolean isShowing(String str);

    void reset(String str);

    void showCancelDialog(Activity activity, String str);
}
