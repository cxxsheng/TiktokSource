package com.bytedance.locallife.aweme.groupon.bizmodule.guide.pin;

import X.C08DM;
import X.C0LQI;
import X.C1002590c5W;
import X.C1B2O;
import X.C2007407mv;
import X.C507030Jnm;
import X.C962090b2C;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.locallife.aweme.groupon.container.viewmodel.NearbyContainerViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes17.dex */
public final class NearbyC2WatchFeedRecognition {
    public final NearbyPageType LIZ;
    public final Fragment LIZIZ;
    public final NearbyContainerViewModel LIZJ;
    public final MutableLiveData<Integer> LIZLLL;
    public String LJ;
    public String LJFF;

    public final void LIZIZ() {
        C1002590c5W.LIZ(this.LIZ).register(this);
        this.LIZLLL.observe(this.LIZIZ, new C507030Jnm(new ALambdaS907S0100000_23(this, 55)));
    }

    public final void LIZ(int i) {
        Integer numValueOf;
        MutableLiveData<Integer> mutableLiveData = this.LIZLLL;
        Integer value = mutableLiveData.getValue();
        if (value != null) {
            numValueOf = Integer.valueOf(value.intValue() + i);
        } else {
            numValueOf = null;
        }
        mutableLiveData.setValue(numValueOf);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onOutFeedWatch(C962090b2C event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.LJ = "feed_outer_pv";
        this.LJFF = event.LIZ;
        LIZ(1);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onInnerFeedWatchEvent(C2007407mv event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.LJ = "feed_outer_inner_pv";
        StringBuilder sb = StringBuilderCache.get();
        sb.append("内流总数：");
        sb.append(event.LIZ);
        C0LQI.LIZ(StringBuilderCache.release(sb));
        LIZ(event.LIZ);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onWatchLiveRoomCountEvent(C08DM event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.LIZIZ.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED)) {
            this.LJ = "feed_outer_inner_pv";
            this.LJFF = null;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("直播数目：");
            sb.append(event.LIZIZ);
            C0LQI.LIZ(StringBuilderCache.release(sb));
            LIZ(event.LIZIZ);
        }
    }

    public NearbyC2WatchFeedRecognition(NearbyPageType pageType, C1B2O lifecycleOwner, NearbyContainerViewModel nearbyContainerViewModel) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.LIZ = pageType;
        this.LIZIZ = lifecycleOwner;
        this.LIZJ = nearbyContainerViewModel;
        this.LIZLLL = new MutableLiveData<>(0);
        this.LJ = "";
    }
}
