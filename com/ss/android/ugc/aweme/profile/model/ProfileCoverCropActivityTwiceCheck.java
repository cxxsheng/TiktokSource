package com.ss.android.ugc.aweme.profile.model;

import com.ss.android.ugc.aweme.profile.ui.ProfileCoverCropActivity;
import java.lang.ref.WeakReference;

/* loaded from: classes5.dex */
public class ProfileCoverCropActivityTwiceCheck {
    public WeakReference<ProfileCoverCropActivity> mActivityWeakReference;
    public AvatarUri mAvatarUri;

    public final void LIZ() {
        AvatarUri avatarUri;
        ProfileCoverCropActivity profileCoverCropActivity = this.mActivityWeakReference.get();
        if (profileCoverCropActivity != null && (avatarUri = this.mAvatarUri) != null) {
            profileCoverCropActivity.LJJIIZI(avatarUri);
            this.mAvatarUri = null;
        }
    }

    public final void LIZIZ(AvatarUri avatarUri) {
        this.mAvatarUri = avatarUri;
    }

    public ProfileCoverCropActivityTwiceCheck(ProfileCoverCropActivity profileCoverCropActivity) {
        this.mActivityWeakReference = new WeakReference<>(profileCoverCropActivity);
    }
}
