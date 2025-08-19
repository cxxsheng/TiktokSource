package com.ss.android.ugc.aweme.services.social.closefriends;

import androidx.lifecycle.LiveData;

/* loaded from: classes24.dex */
public interface IMomentCameraActivityViewModel {
    void disableCamera(boolean z, boolean z2);

    LiveData<Boolean> getCameraDisableLiveData();

    public static final class DefaultImpls {
        public static /* synthetic */ void disableCamera$default(IMomentCameraActivityViewModel iMomentCameraActivityViewModel, boolean z, boolean z2, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    z = true;
                }
                if ((i & 2) != 0) {
                    z2 = false;
                }
                iMomentCameraActivityViewModel.disableCamera(z, z2);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: disableCamera");
        }
    }
}
