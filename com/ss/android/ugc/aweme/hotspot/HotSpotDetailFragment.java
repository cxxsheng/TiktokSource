package com.ss.android.ugc.aweme.hotspot;

import X.C2002107m4;
import X.C553210Lg4;
import X.C786970UnE;
import X.C858730Xfg;
import X.InterfaceC2137908Ja;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.detail.ui.DetailFragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.hotspot.HotSpotDetailFragment;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class HotSpotDetailFragment extends DetailFragment {
    public static final /* synthetic */ int K = 0;
    public final Lazy H = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 586));
    public boolean I = true;

    /* renamed from: J, reason: collision with root package name */
    public ActivityStack.OnAppBackGroundListener f10408J;

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/hotspot/HotSpotDetailFragment";
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "HotSpotDetailFragment";
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailFragment
    public final boolean wV() {
        if (C786970UnE.LIZJ(this.n)) {
            return true;
        }
        return this instanceof C553210Lg4;
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailFragment
    public final void vV(C858730Xfg c858730Xfg) {
        c858730Xfg.LIZIZ(HotSpotDetailPageFragment.class, "page_feed", 0, 1.0f, getArguments());
    }

    @Override // com.ss.android.ugc.aweme.detail.ui.DetailFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws NoSuchMethodException, Resources.NotFoundException, SecurityException {
        Intrinsics.checkNotNullParameter(view, "view");
        this.H.getValue();
        super.onViewCreated(view, bundle);
        C2002107m4.Yk1((FragmentActivity) getContext(), this, new InterfaceC2137908Ja() { // from class: X.0fCb
            @Override // X.InterfaceC2137908Ja
            public final void Uj(Aweme aweme) {
                final HotSpotDetailFragment hotSpotDetailFragment = this.a;
                if (hotSpotDetailFragment.I) {
                    hotSpotDetailFragment.I = false;
                    if (hotSpotDetailFragment.f10408J == null) {
                        final long jCurrentTimeMillis = System.currentTimeMillis();
                        ActivityStack.OnAppBackGroundListener onAppBackGroundListener = new ActivityStack.OnAppBackGroundListener() { // from class: X.0fCa
                            @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
                            public final void onAppForeground() {
                            }

                            @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
                            public final void onAppBackground() {
                                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                eventMapBuilderNewBuilder.appendParam("duration", System.currentTimeMillis() - jCurrentTimeMillis);
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_page_leave_app", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hotspot.HotSpotDetailFragment", "com.ss.android.ugc.aweme.hotspot.HotSpotDetailFragment$mobAppStayTime$1", "onAppBackground", "()V", "0");
                                ActivityStack.removeAppBackGroundListener(hotSpotDetailFragment.f10408J);
                            }
                        };
                        hotSpotDetailFragment.f10408J = onAppBackGroundListener;
                        ActivityStack.addAppBackGroundListener(onAppBackGroundListener);
                    }
                }
            }
        });
    }
}
