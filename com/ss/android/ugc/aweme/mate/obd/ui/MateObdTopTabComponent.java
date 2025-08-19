package com.ss.android.ugc.aweme.mate.obd.ui;

import X.C118W;
import X.C1690660tzJ;
import X.C19389610mh;
import X.C855303Fs;
import X.C971603kF;
import X.InterfaceC1659530tB6;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.mate.obd.utils.MateObdStateUtils;
import com.ss.android.ugc.aweme.mate.obd.vm.MateObdPagingVM;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes12.dex */
public final class MateObdTopTabComponent extends AbsFeedComponent {
    public boolean j;
    public boolean k;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "MateObdTopTabComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        super.onDestroyView();
        EventBusWrapper.unregister(this);
    }

    public final void LJJZ() {
        Fragment fragment;
        FragmentActivity activity;
        FragmentActivity activity2;
        if (getFragment() != null) {
            Fragment fragment2 = getFragment();
            if (fragment2 != null && (activity2 = fragment2.getActivity()) != null && activity2.isFinishing()) {
                return;
            }
            Fragment fragment3 = getFragment();
            if ((fragment3 != null && (activity = fragment3.getActivity()) != null && activity.isDestroyed()) || !MateObdStateUtils.LIZJ() || (fragment = getFragment()) == null) {
                return;
            }
            ((MateObdPagingVM) ViewModelProviders.of(fragment).get(MateObdPagingVM.class)).al1().observe(fragment, new C855303Fs(new ALambdaS885S0100000_1(this, 201)));
            MateObdFirstFragment mateObdFirstFragment = new MateObdFirstFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("key_mate_obd_scene", 1);
            bundle.putString("enter_from", "homepage_familiar");
            mateObdFirstFragment.setArguments(bundle);
            mateObdFirstFragment.show(fragment.getChildFragmentManager(), "MateObdFirstFragment");
            FamiliarTabService.INSTANCE.resetFeedDrawStatistics();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MateObdTopTabComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onMateHotSwitchEvent(C971603kF event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.k = event.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handleResumeP(params);
        if (this.k) {
            this.k = false;
            LJJZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        LJJZ();
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    public final boolean checkCanPlay(Aweme aweme, int i) {
        boolean z = !C118W.LIZIZ.LJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MateObdTopTabComponent - checkCanPlay=");
        sb.append(z);
        C19389610mh.LIZ(StringBuilderCache.release(sb));
        return z;
    }
}
