package com.ss.android.ugc.aweme.feed.helper.citycard;

import X.C03EA;
import X.C818150VwQ;
import Y.AObserverS235S0100000_1;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CityCardPresenter extends C818150VwQ {
    public final CityCardVideoMaskHelper a;

    @Override // X.C818150VwQ
    public final void unBindSafe() {
    }

    @Override // X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        CityCardVideoMaskHelper cityCardVideoMaskHelper = this.a;
        Aweme aweme = this.videoItemParams.getAweme();
        Intrinsics.checkNotNullExpressionValue(aweme, "getAweme(...)");
        cityCardVideoMaskHelper.getClass();
        cityCardVideoMaskHelper.LJFF = aweme;
    }

    @Override // X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment);
        feedItemFragmentVM.s.observe(fragment, new AObserverS235S0100000_1(this, 11));
        feedItemFragmentVM.C3.observe(fragment, new C03EA(new ALambdaS885S0100000_1(this, 159)));
    }

    public CityCardPresenter(Fragment fragment, View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = new CityCardVideoMaskHelper(fragment, rootView);
    }
}
