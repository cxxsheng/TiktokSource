package com.ss.android.ugc.aweme.profile.widgets;

import X.C11F2;
import X.C11F5;
import com.ss.android.ugc.aweme.profile.viewmodel.MyProfileGuideViewModel;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.AFLambdaS413S0000000_53;
import kotlin.jvm.internal.ALambdaS937S0100000_53;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class SurveyCallbackImpl implements C11F2 {
    public final WeakReference<MyProfileGuideViewModel> LIZ;

    @Override // X.C11F2
    public final void LIZIZ() {
        MyProfileGuideViewModel myProfileGuideViewModel = this.LIZ.get();
        if (myProfileGuideViewModel != null) {
            myProfileGuideViewModel.Zk1(AFLambdaS413S0000000_53.get$arr$(321));
        }
    }

    public SurveyCallbackImpl(MyProfileGuideViewModel profileGuideViewModel) {
        Intrinsics.checkNotNullParameter(profileGuideViewModel, "profileGuideViewModel");
        this.LIZ = new WeakReference<>(profileGuideViewModel);
    }

    @Override // X.C11F2
    public final void LIZJ(C11F5 c11f5) {
        MyProfileGuideViewModel myProfileGuideViewModel = this.LIZ.get();
        if (myProfileGuideViewModel != null) {
            myProfileGuideViewModel.setState(new ALambdaS937S0100000_53(c11f5, 92));
        }
    }
}
