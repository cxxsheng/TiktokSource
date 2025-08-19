package com.ss.android.ugc.aweme.profile.model;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.profile.ui.ProfileCoverLibActivity;
import java.lang.ref.WeakReference;

/* loaded from: classes5.dex */
public class ProfileCoverLibActivityTwiceCheck {
    public WeakReference<ProfileCoverLibActivity> mActivityWeakReference;
    public UrlModel mUrlModel;

    public final void LIZ() {
        UrlModel urlModel;
        ProfileCoverLibActivity profileCoverLibActivity = this.mActivityWeakReference.get();
        if (profileCoverLibActivity != null && (urlModel = this.mUrlModel) != null) {
            profileCoverLibActivity.X3(urlModel);
            this.mUrlModel = null;
        }
    }

    public final void LIZIZ(UrlModel urlModel) {
        this.mUrlModel = urlModel;
    }

    public ProfileCoverLibActivityTwiceCheck(ProfileCoverLibActivity profileCoverLibActivity) {
        this.mActivityWeakReference = new WeakReference<>(profileCoverLibActivity);
    }
}
