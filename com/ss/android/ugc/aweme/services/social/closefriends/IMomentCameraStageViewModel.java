package com.ss.android.ugc.aweme.services.social.closefriends;

import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.closefriends.api.model.MomentLandingParams;
import com.ss.android.ugc.aweme.closefriends.api.model.TabIndexChangeEvent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public interface IMomentCameraStageViewModel {

    public static final class DefaultImpls {
        public static void notifyBlockShowNoteSoftInput(IMomentCameraStageViewModel iMomentCameraStageViewModel, boolean z) {
        }

        public static void setMomentLandingParams(IMomentCameraStageViewModel iMomentCameraStageViewModel, MomentLandingParams params) {
            Intrinsics.checkNotNullParameter(params, "params");
        }
    }

    LiveData<Boolean> getBlockShowNoteSoftInput();

    MomentPageStage getCurrentState();

    MomentLandingParams getMomentLandingParams();

    LiveData<TabIndexChangeEvent> getTabIndexChanged();

    void notifyBlockShowNoteSoftInput(boolean z);

    void onStageChange(MomentPageStage momentPageStage);

    void setInitStage(MomentPageStage momentPageStage);

    void setMomentLandingParams(MomentLandingParams momentLandingParams);
}
