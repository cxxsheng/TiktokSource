package com.bytedance.ies.ugc.aweme.photos.feed.uimodule;

import X.C1025120cfr;
import X.C14HE;
import X.C1663410tHM;
import X.C19843612dj;
import X.C506830JnS;
import X.C818380Vwn;
import X.C853520XTn;
import X.C920003bv;
import Y.AObserverS263S0100000_33;
import android.util.TypedValue;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.DeviceUtils;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeCommand;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeService;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes28.dex */
public final class PhotosScaleTransPresenter extends C818380Vwn {

    /* renamed from: m, reason: collision with root package name */
    public boolean f7795m;
    public float n;

    @Override // X.C818380Vwn
    public final void unBind() {
        FeedItemFragmentVM feedItemFragmentVM = this.e;
        if (feedItemFragmentVM != null) {
            FeedItemFragmentVM.Zk1(feedItemFragmentVM, null);
        }
        FeedItemFragmentVM feedItemFragmentVM2 = this.e;
        if (feedItemFragmentVM2 != null) {
            feedItemFragmentVM2.E6 = null;
        }
    }

    public final void W(boolean z) {
        C1025120cfr c1025120cfr;
        CleanModeService cleanModeService = CleanModeService.INSTANCE;
        VideoItemParams videoItemParams = this.d;
        String eventType = null;
        if (videoItemParams != null) {
            c1025120cfr = videoItemParams.feedItemFragment;
            eventType = videoItemParams.getEventType();
        } else {
            c1025120cfr = null;
        }
        CleanModeCommand cleanModeCommand = new CleanModeCommand(z, "VideoScaling");
        cleanModeCommand.LJFF = false;
        cleanModeService.toggleCleanMode(c1025120cfr, eventType, cleanModeCommand);
    }

    @Override // X.C818380Vwn, X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        FeedItemFragmentVM feedItemFragmentVM = this.e;
        if (feedItemFragmentVM != null) {
            feedItemFragmentVM.b.observe(fragment, new AObserverS263S0100000_33(this, 59));
            feedItemFragmentVM.c5.observe(fragment, new C506830JnS(new ALambdaS917S0100000_33(this, 96)));
            feedItemFragmentVM.d5.observe(fragment, new C506830JnS(new ALambdaS917S0100000_33(this, 97)));
            feedItemFragmentVM.e5.observe(fragment, new C506830JnS(new ALambdaS917S0100000_33(this, 98)));
            feedItemFragmentVM.f5.observe(fragment, new C506830JnS(new ALambdaS917S0100000_33(this, 99)));
        }
    }

    public final void V(float f, float f2) {
        int iLIZ;
        C1663410tHM c1663410tHM;
        FragmentActivity activity;
        int screenHeight = ScreenUtils.getScreenHeight(this.a);
        float fLIZJ = C853520XTn.LIZJ();
        Fragment fragment = this.videoItemParams.fragment;
        if (fragment != null && (activity = fragment.getActivity()) != null && DeviceUtils.hasNavBar(activity)) {
            iLIZ = C19843612dj.LIZ();
        } else {
            iLIZ = 0;
        }
        float f3 = screenHeight;
        int i = C14HE.LJIIL;
        C14HE c14he = C920003bv.LIZ;
        FragmentActivity activity2 = this.videoItemParams.feedItemFragment.getActivity();
        c14he.getClass();
        float f4 = iLIZ;
        float fCoerceAtMost = RangesKt___RangesKt.coerceAtMost((f3 - f) - f4, (f3 - TypedValue.applyDimension(1, C14HE.LJIIIZ(activity2), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) - f4);
        if (f < 0.0f) {
            return;
        }
        C1663410tHM c1663410tHM2 = new C1663410tHM(fLIZJ, fCoerceAtMost);
        c1663410tHM2.LIZJ = 0L;
        if (this.f7795m) {
            c1663410tHM2.LIZLLL = (f3 - f2) - fLIZJ;
            FeedItemFragmentVM feedItemFragmentVM = this.e;
            if (feedItemFragmentVM != null) {
                FeedItemFragmentVM.Zk1(feedItemFragmentVM, c1663410tHM2);
                return;
            }
            return;
        }
        FeedItemFragmentVM feedItemFragmentVM2 = this.e;
        if (feedItemFragmentVM2 != null && (c1663410tHM = feedItemFragmentVM2.E6) != null) {
            c1663410tHM2.LIZ = c1663410tHM.LIZ;
            c1663410tHM2.LIZIZ = RangesKt___RangesKt.coerceAtMost(c1663410tHM.LIZIZ, fCoerceAtMost);
        } else if (f == 0.0f) {
            if (feedItemFragmentVM2 != null) {
                FeedItemFragmentVM.Zk1(feedItemFragmentVM2, null);
                return;
            }
            return;
        }
        FeedItemFragmentVM feedItemFragmentVM3 = this.e;
        if (feedItemFragmentVM3 == null) {
            return;
        }
        FeedItemFragmentVM.Zk1(feedItemFragmentVM3, c1663410tHM2);
    }
}
