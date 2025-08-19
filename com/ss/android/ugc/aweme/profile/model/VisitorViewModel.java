package com.ss.android.ugc.aweme.profile.model;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.profile.ui.core.BasePandaFragment;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class VisitorViewModel extends ViewModel {
    public static final Companion Companion = new Companion();
    public final MutableLiveData<Boolean> updateFollowCount = new MutableLiveData<>();

    public final MutableLiveData<Boolean> Yk1() {
        return this.updateFollowCount;
    }

    public static final class Companion {
        public static VisitorViewModel LIZ(BasePandaFragment fragment) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            try {
                return (VisitorViewModel) ViewModelProviders.of(fragment).get(VisitorViewModel.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.mo.vis30", "g", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
    }
}
