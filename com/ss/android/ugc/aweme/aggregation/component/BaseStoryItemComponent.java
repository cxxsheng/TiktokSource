package com.ss.android.ugc.aweme.aggregation.component;

import X.AbstractC1321470kNq;
import X.C1075890dzk;
import X.C1318760kJT;
import X.C1348690l5k;
import X.C1655810t56;
import X.C1657850t8O;
import X.C21629419e5;
import X.InterfaceC1652680t03;
import X.InterfaceC1653480t1L;
import X.InterfaceC2238708j8;
import Y.AObjectS170S0100000_33;
import Y.AObserverS263S0100000_33;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.aggregation.vm.StoryFeedViewModel;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes28.dex */
public abstract class BaseStoryItemComponent implements InterfaceC1652680t03 {
    public static final /* synthetic */ int l = 0;
    public final VideoViewHolderProducerParams a;
    public final InterfaceC1653480t1L b;
    public final View c;
    public final StoryFeedViewModel d;
    public final InterfaceC2238708j8<C21629419e5> e;
    public C1318760kJT f;
    public Aweme g;
    public FeedItemFragmentVM h;
    public C1655810t56 i;
    public boolean j;
    public boolean k;

    @Override // X.InterfaceC1652680t03
    public final void LIZ() {
    }

    @Override // X.InterfaceC1652680t03
    public final void LIZIZ(VideoItemParams videoItemParams) {
    }

    @Override // X.InterfaceC1652680t03
    public final boolean LIZLLL() {
        return true;
    }

    @Override // X.InterfaceC1652680t03
    public final void onDestroyView() {
    }

    @Override // X.InterfaceC1652680t03
    public void onPlayCompleted(String str) {
    }

    @Override // X.InterfaceC1652680t03
    public final boolean stopSamplePlayProgressWhenPlayCompleted() {
        return false;
    }

    @Override // X.InterfaceC1652680t03
    public final void unBind() {
        this.k = false;
    }

    @Override // X.InterfaceC1652680t03
    public final Aweme getWrappedOriginalAweme() {
        String storyWrappedAwemeId;
        StoryFeedViewModel storyFeedViewModel = this.d;
        Aweme aweme = this.g;
        if (aweme != null) {
            storyWrappedAwemeId = aweme.getStoryWrappedAwemeId();
        } else {
            storyWrappedAwemeId = null;
        }
        Aweme awemeY01 = storyFeedViewModel.Y01(storyWrappedAwemeId);
        if (awemeY01 == null) {
            return this.g;
        }
        return awemeY01;
    }

    @Override // X.InterfaceC1652680t03
    public final void onPageSelected() {
        String storyWrappedAwemeId;
        StoryFeedViewModel storyFeedViewModel = this.d;
        Aweme aweme = this.g;
        String aid = null;
        if (aweme != null) {
            storyWrappedAwemeId = aweme.getStoryWrappedAwemeId();
        } else {
            storyWrappedAwemeId = null;
        }
        Aweme aweme2 = this.g;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        }
        storyFeedViewModel.fl1(storyWrappedAwemeId, aid);
    }

    @Override // X.InterfaceC1652680t03
    public final void LJ(C1318760kJT dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.f = dataCenter;
    }

    @Override // X.InterfaceC1652680t03
    public final void bind(Aweme aweme) {
        this.g = aweme;
        this.k = true;
    }

    public final void LJI(C1075890dzk c1075890dzk) {
        this.e.onInternalEvent(new C21629419e5(56, c1075890dzk));
    }

    @Override // X.InterfaceC1652680t03
    public void onViewHolderSelected(int i) {
        String storyWrappedAwemeId;
        StoryFeedViewModel storyFeedViewModel = this.d;
        Aweme aweme = this.g;
        String aid = null;
        if (aweme != null) {
            storyWrappedAwemeId = aweme.getStoryWrappedAwemeId();
        } else {
            storyWrappedAwemeId = null;
        }
        Aweme aweme2 = this.g;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        }
        storyFeedViewModel.fl1(storyWrappedAwemeId, aid);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1652680t03
    public final void LIZJ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (fragment.isAdded()) {
            QViewModelOwner qViewModelOwner = (QViewModelOwner) fragment;
            this.h = (FeedItemFragmentVM) ViewModelProviders.of(fragment, qViewModelOwner.getFactory()).get(FeedItemFragmentVM.class);
            this.i = (C1655810t56) ViewModelProviders.of(fragment, qViewModelOwner.getFactory()).get(C1655810t56.class);
            LJFF(fragment);
        }
    }

    public void LJFF(Fragment fragment) {
        QLiveData<Integer> qLiveData;
        QLiveData<C1348690l5k> qLiveData2;
        QLiveData<C1348690l5k> qLiveData3;
        QLiveData<String> qLiveData4;
        QLiveData<String> qLiveData5;
        QLiveData<String> qLiveData6;
        QLiveData<Aweme> qLiveData7;
        QLiveData<Integer> qLiveData8;
        QLiveData<Pair<Float, String>> qLiveData9;
        QLiveData<String> qLiveData10;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (this.j) {
            return;
        }
        this.j = true;
        FeedItemFragmentVM feedItemFragmentVM = this.h;
        if (feedItemFragmentVM != null && (qLiveData10 = feedItemFragmentVM.f10066m) != null) {
            qLiveData10.observe(fragment, new AbstractC1321470kNq<String>() { // from class: X.0t3j
                @Override // X.AbstractC1321470kNq
                public final void LIZ(String str) {
                    String data = str;
                    Intrinsics.checkNotNullParameter(data, "data");
                    int iHashCode = data.hashCode();
                    if (iHashCode != -2058685350) {
                        if (iHashCode != -1661876786) {
                            if (iHashCode == 307897710 && data.equals("startPlayAnimation")) {
                                this.a.LJI(new C1075890dzk("startPlayAnimation", Boolean.TRUE));
                                return;
                            }
                            return;
                        }
                        if (!data.equals("stopPlayAnimation")) {
                            return;
                        }
                        this.a.LJI(new C1075890dzk("stopPlayAnimation", Boolean.TRUE));
                        return;
                    }
                    if (!data.equals("pausePlayAnimation")) {
                        return;
                    }
                    this.a.LJI(new C1075890dzk("pausePlayAnimation", 0));
                }
            });
        }
        FeedItemFragmentVM feedItemFragmentVM2 = this.h;
        if (feedItemFragmentVM2 != null && (qLiveData9 = feedItemFragmentVM2.v2) != null) {
            qLiveData9.observe(fragment, new AObjectS170S0100000_33(this, 40));
        }
        FeedItemFragmentVM feedItemFragmentVM3 = this.h;
        if (feedItemFragmentVM3 != null && (qLiveData8 = feedItemFragmentVM3.Q) != null) {
            qLiveData8.observe(fragment, new AbstractC1321470kNq<Integer>() { // from class: X.0t3i
                @Override // X.AbstractC1321470kNq
                public final void LIZ(Integer num) {
                    this.a.LJI(new C1075890dzk("simulate_video_status", Integer.valueOf(num.intValue())));
                }
            });
        }
        FeedItemFragmentVM feedItemFragmentVM4 = this.h;
        if (feedItemFragmentVM4 != null && (qLiveData7 = feedItemFragmentVM4.B) != null) {
            qLiveData7.observe(fragment, new AObjectS170S0100000_33(this, 41));
        }
        FeedItemFragmentVM feedItemFragmentVM5 = this.h;
        if (feedItemFragmentVM5 != null && (qLiveData6 = feedItemFragmentVM5.P3) != null) {
            qLiveData6.observe(fragment, new AObjectS170S0100000_33(this, 42));
        }
        FeedItemFragmentVM feedItemFragmentVM6 = this.h;
        if (feedItemFragmentVM6 != null && (qLiveData5 = feedItemFragmentVM6.V3) != null) {
            qLiveData5.observe(fragment, new AObjectS170S0100000_33(this, 43));
        }
        FeedItemFragmentVM feedItemFragmentVM7 = this.h;
        if (feedItemFragmentVM7 != null && (qLiveData4 = feedItemFragmentVM7.b4) != null) {
            qLiveData4.observe(fragment, new AObjectS170S0100000_33(this, 44));
        }
        C1655810t56 c1655810t56 = this.i;
        if (c1655810t56 != null && (qLiveData3 = c1655810t56.B) != null) {
            qLiveData3.observe(fragment, new AObjectS170S0100000_33(this, 45));
        }
        C1655810t56 c1655810t562 = this.i;
        if (c1655810t562 != null && (qLiveData2 = c1655810t562.w) != null) {
            qLiveData2.observe(fragment, new AObserverS263S0100000_33(this, 61));
        }
        C1655810t56 c1655810t563 = this.i;
        if (c1655810t563 != null && (qLiveData = c1655810t563.z) != null) {
            qLiveData.observe(fragment, new AObjectS170S0100000_33(this, 39));
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new BaseStoryItemComponent$observeVM$11(this, null), 3, null);
    }

    public BaseStoryItemComponent(VideoViewHolderProducerParams params, InterfaceC1653480t1L interfaceC1653480t1L) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.a = params;
        this.b = interfaceC1653480t1L;
        View view = params.LIZ;
        this.c = view;
        Intrinsics.checkNotNullExpressionValue(view.getContext(), "getContext(...)");
        Fragment fragment = params.LJ;
        this.d = C1657850t8O.LIZ(fragment, fragment, params.LJIIIIZZ);
        this.e = params.LIZJ;
    }
}
