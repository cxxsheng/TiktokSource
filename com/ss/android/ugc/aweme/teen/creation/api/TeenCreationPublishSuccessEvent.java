package com.ss.android.ugc.aweme.teen.creation.api;

import android.app.Activity;
import android.graphics.Bitmap;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* loaded from: classes14.dex */
public final class TeenCreationPublishSuccessEvent {
    public final Aweme LIZ;
    public final Bitmap LIZIZ;
    public final boolean LIZJ;
    public Activity LIZLLL;

    public final Aweme getAweme() {
        return this.LIZ;
    }

    public final Activity getInAppPushActivity() {
        return this.LIZLLL;
    }

    public final void setInAppPushActivity(Activity activity) {
        this.LIZLLL = activity;
    }

    public TeenCreationPublishSuccessEvent(Aweme aweme, Bitmap bitmap, boolean z, Activity activity) {
        this.LIZ = aweme;
        this.LIZIZ = bitmap;
        this.LIZJ = z;
        this.LIZLLL = activity;
    }
}
