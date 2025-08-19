package com.ss.android.ugc.aweme.commercialize.search.viewmodel;

import X.C0YXM;
import X.C0YXN;
import X.C0YYQ;
import X.C0Z0Q;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.commercialize.egg.impl.service.CommerceEggServiceImpl;
import com.ss.android.ugc.aweme.commercialize.model.BrandCooperationConfig;
import com.ss.android.ugc.aweme.commercialize.model.SearchAdEggData;
import com.ss.android.ugc.aweme.commercialize.search.viewmodel.SearchAdEggViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.ALambdaS295S0300000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes15.dex */
public final class SearchAdEggViewModel extends ViewModel {
    public C0YXN a;
    public Runnable b;
    public Fragment c;
    public FrameLayout d;
    public boolean e;
    public final C0YXM f = new C0YYQ() { // from class: X.0YXM
        @Override // X.C0YYQ
        public final void show() throws NoSuchMethodException, SecurityException {
            Fragment fragment;
            SearchAdEggViewModel searchAdEggViewModel = this.LIZ;
            if (searchAdEggViewModel.e && (fragment = searchAdEggViewModel.c) != null) {
                fragment.onPause();
            }
        }

        @Override // X.C0YYQ
        public final void close() throws NoSuchMethodException, SecurityException {
            SearchAdEggViewModel searchAdEggViewModel = this.LIZ;
            if (!searchAdEggViewModel.e) {
                Runnable runnable = searchAdEggViewModel.b;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            }
            Fragment fragment = searchAdEggViewModel.c;
            if (fragment == null) {
                return;
            }
            fragment.onResume();
        }
    };

    public final boolean isShowing() {
        C0YXN c0yxn = this.a;
        if (c0yxn != null) {
            return c0yxn.isShowing();
        }
        return false;
    }

    public final void Yk1(SearchAdEggData searchAdEggData, boolean z) {
        int iIntValue;
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(searchAdEggData, "searchAdEggData");
        Fragment fragment = this.c;
        if (fragment == null) {
            return;
        }
        if (this.d == null && (activity = fragment.getActivity()) != null) {
            this.d = new FrameLayout(activity);
            ViewGroup viewGroup = (ViewGroup) activity.findViewById(R.id.f_);
            if (viewGroup != null) {
                viewGroup.addView(this.d, -1, -1);
            }
        }
        this.e = z;
        if (this.a == null) {
            C0Z0Q c0z0qLJ = CommerceEggServiceImpl.LJIIIZ().LJ();
            this.a = c0z0qLJ;
            if (c0z0qLJ != null) {
                c0z0qLJ.LJ = this.f;
            }
        }
        Ref.IntRef intRef = new Ref.IntRef();
        int iIntValue2 = 0;
        if (z) {
            Integer countdownSecs = searchAdEggData.getCountdownSecs();
            if (countdownSecs != null) {
                iIntValue2 = countdownSecs.intValue();
            }
            intRef.element = iIntValue2;
        } else {
            Integer countdownSecs2 = searchAdEggData.getCountdownSecs();
            if (countdownSecs2 != null) {
                int iIntValue3 = countdownSecs2.intValue();
                BrandCooperationConfig brandCooperationConfig = searchAdEggData.getBrandCooperationConfig();
                if (brandCooperationConfig != null) {
                    Integer videoFrozenSeconds = brandCooperationConfig.getVideoFrozenSeconds();
                    if (videoFrozenSeconds != null) {
                        iIntValue = videoFrozenSeconds.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    int i = iIntValue3 - iIntValue;
                    Integer brandVideoPlaySeconds = brandCooperationConfig.getBrandVideoPlaySeconds();
                    if (brandVideoPlaySeconds != null) {
                        iIntValue2 = brandVideoPlaySeconds.intValue();
                    }
                    intRef.element = i + iIntValue2;
                }
            }
        }
        C0YXN c0yxn = this.a;
        if (c0yxn != null) {
            c0yxn.initialize(new ALambdaS295S0300000_21(searchAdEggData, this, intRef, 6));
        }
        if (z) {
            Runnable runnable = new Runnable() { // from class: X.0Xwv
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C0YXN c0yxn2 = this.a.a;
                    if (c0yxn2 != null) {
                        c0yxn2.show();
                    }
                }
            };
            long longValue = 650;
            try {
                longValue = SettingsManager.getInstance().getLongValue("show_search_ad_egg_after_delay_time", 650L);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.set.sho128", "g", "java/lang/Throwable", ProfileManager.VERSION);
            }
            ThreadUtils.LIZJ(longValue, runnable);
        }
    }
}
