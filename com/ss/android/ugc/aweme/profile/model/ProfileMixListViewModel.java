package com.ss.android.ugc.aweme.profile.model;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class ProfileMixListViewModel extends ViewModel {
    public static final Companion Companion = new Companion();
    public final MutableLiveData<Integer> mixListShowingHeight = new MutableLiveData<>();

    public final MutableLiveData<Integer> Yk1() {
        return this.mixListShowingHeight;
    }

    public static final class Companion {
        public static ProfileMixListViewModel LIZ(FragmentActivity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            try {
                return (ProfileMixListViewModel) ViewModelProviders.of(activity).get(ProfileMixListViewModel.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.mo.pro212", "g", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
    }
}
