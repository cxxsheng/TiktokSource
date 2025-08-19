package com.bytedance.ies.ugc.aweme.photos.mob;

import X.C1300510jq2;
import X.C1300520jq3;
import Y.AObjectS165S0100000_28;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.photos.ab.PhotoPlayFinishMobOpt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS529S0200000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class PhotosPlayMobAssistant extends ViewModel {
    public static final /* synthetic */ int b = 0;
    public final NextLiveData<C1300520jq3> a;

    public /* synthetic */ PhotosPlayMobAssistant(int i) {
        this();
    }

    public PhotosPlayMobAssistant() {
        this.a = new NextLiveData<>();
    }

    public static final class Companion {
        public static Function0 LIZ(PlayFinishObserveParam param) {
            LifecycleOwner lifecycleOwner;
            Object objCreateFailure;
            Intrinsics.checkNotNullParameter(param, "param");
            if (!((Boolean) PhotoPlayFinishMobOpt.LIZ.getValue()).booleanValue() || (lifecycleOwner = param.LIZIZ) == null) {
                return null;
            }
            try {
                objCreateFailure = CommonUtilsKt.LJIIJ(param.LIZ);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.ph.mob.pho47", "obsfin1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            FragmentActivity fragmentActivity = (FragmentActivity) objCreateFailure;
            if (fragmentActivity == null) {
                return null;
            }
            AObjectS165S0100000_28 aObjectS165S0100000_28 = new AObjectS165S0100000_28(param, 4);
            NextLiveData<C1300520jq3> nextLiveData = ((PhotosPlayMobAssistant) ViewModelProviders.of(fragmentActivity, new C1300510jq2()).get(PhotosPlayMobAssistant.class)).a;
            nextLiveData.observe(lifecycleOwner, aObjectS165S0100000_28);
            if (!param.LJFF) {
                return null;
            }
            return new ALambdaS529S0200000_4(nextLiveData, (NextLiveData<C1300520jq3>) aObjectS165S0100000_28, (Observer<C1300520jq3>) 13);
        }
    }
}
