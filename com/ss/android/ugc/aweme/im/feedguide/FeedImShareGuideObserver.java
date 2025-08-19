package com.ss.android.ugc.aweme.im.feedguide;

import X.C1655810t56;
import X.C21643019gH;
import Y.AConsumerS128S0100000_41;
import Y.AObjectS183S0100000_48;
import Y.AObserverS102S0101000_48;
import Y.AObserverS242S0100000_12;
import Y.AObserverS274S0100000_48;
import Y.AObserverS403S0200000_48;
import androidx.fragment.app.Fragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.im.abtest.IMFeedQuickSharePlayXOptExp;
import com.ss.android.ugc.aweme.im.feedguide.mob.MobTriggerMode;
import com.ss.android.ugc.aweme.im.feedguide.util.PlayEvent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes44.dex */
public class FeedImShareGuideObserver {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public final QContext LIZ;
    public final VideoItemParams LIZIZ;
    public final Function2<String, MobTriggerMode, Unit> LIZJ;
    public final Function1<String, Boolean> LIZLLL;
    public Fragment LJ;
    public FeedItemFragmentVM LJFF;
    public Disposable LJI;
    public final AObjectS183S0100000_48 LJII;

    public final void LJI() {
        Disposable disposable;
        Disposable disposable2 = this.LJI;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.LJI) != null) {
            disposable.dispose();
        }
        LJII();
    }

    public final void LIZIZ() {
        if (IMFeedQuickSharePlayXOptExp.LIZ()) {
            this.LJI = Observable.timer(RangesKt___RangesKt.coerceAtLeast(15, 0), TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS128S0100000_41((Function1) new ALambdaS932S0100000_48(this, 174), 23));
        }
    }

    public final void LJII() {
        AObjectS183S0100000_48 aObjectS183S0100000_48;
        FeedItemFragmentVM feedItemFragmentVM;
        if (IMFeedQuickSharePlayXOptExp.LIZ() && (aObjectS183S0100000_48 = this.LJII) != null && (feedItemFragmentVM = this.LJFF) != null) {
            feedItemFragmentVM.v2.removeObserver(aObjectS183S0100000_48);
            IMModuleTag iMModuleTag = IMModuleTag.SHARE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" removePlayXObserver it=");
            sb.append(aObjectS183S0100000_48);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        }
    }

    public boolean LIZ(PlayEvent playEvent) {
        Intrinsics.checkNotNullParameter(playEvent, "playEvent");
        return this.LIZLLL.invoke(playEvent.getValue()).booleanValue();
    }

    public void LIZJ(Fragment fragment, FeedItemFragmentVM feedItemViewModel) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(feedItemViewModel, "feedItemViewModel");
        this.LJ = fragment;
        this.LJFF = feedItemViewModel;
        feedItemViewModel.A4.observe(fragment, new AObserverS274S0100000_48(this, 18));
        LJ(fragment, feedItemViewModel);
        LJFF(fragment, feedItemViewModel);
    }

    public final void LJ(Fragment fragment, FeedItemFragmentVM feedItemViewModel) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(feedItemViewModel, "feedItemViewModel");
        feedItemViewModel.O4.observe(fragment, new AObserverS274S0100000_48(this, 19));
        feedItemViewModel.P3.observe(fragment, new AObserverS274S0100000_48(this, 20));
        ((C1655810t56) this.LIZ.vmOfFragment(C1655810t56.class, fragment)).b.observe(fragment, new AObserverS274S0100000_48(this, 21));
    }

    public final void LJFF(Fragment fragment, FeedItemFragmentVM feedItemViewModel) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(feedItemViewModel, "feedItemViewModel");
        if (IMFeedQuickSharePlayXOptExp.LIZ()) {
            LIZIZ();
        } else {
            feedItemViewModel.v2.observe(fragment, new AObserverS102S0101000_48(this, 16000, 2));
        }
        ((C1655810t56) this.LIZ.vmOfFragment(C1655810t56.class, fragment)).b.observe(fragment, new AObserverS102S0101000_48(this, 3));
    }

    public final void LIZLLL(Fragment fragment, FeedItemFragmentVM feedItemViewModel) {
        QLiveData<Boolean> qLiveData;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(feedItemViewModel, "feedItemViewModel");
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        C21643019gH.LIZIZ(IMLog.LIZ, " observe persisit");
        QLiveData<String> qLiveData2 = feedItemViewModel.k;
        if (qLiveData2 != null) {
            qLiveData2.observe(fragment, new AObserverS403S0200000_48(this, booleanRef, 1));
        }
        QLiveData<Boolean> qLiveData3 = feedItemViewModel.b;
        if (qLiveData3 != null) {
            qLiveData3.observe(fragment, new AObserverS242S0100000_12(booleanRef, 5));
        }
        QLiveData<Boolean> qLiveData4 = feedItemViewModel.s;
        if (qLiveData4 != null) {
            qLiveData4.observe(fragment, new AObserverS242S0100000_12(booleanRef, 6));
        }
        C1655810t56 c1655810t56 = (C1655810t56) this.LIZ.vmOfFragment(C1655810t56.class, fragment);
        if (c1655810t56 != null && (qLiveData = c1655810t56.f3556m) != null) {
            qLiveData.observe(fragment, new AObserverS242S0100000_12(booleanRef, 7));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FeedImShareGuideObserver(QContext qContext, VideoItemParams videoItemParams, Function2<? super String, ? super MobTriggerMode, Unit> prepareShower, Function1<? super String, Boolean> shouldShower) {
        Intrinsics.checkNotNullParameter(qContext, "qContext");
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(prepareShower, "prepareShower");
        Intrinsics.checkNotNullParameter(shouldShower, "shouldShower");
        this.LIZ = qContext;
        this.LIZIZ = videoItemParams;
        this.LIZJ = prepareShower;
        this.LIZLLL = shouldShower;
        if (IMFeedQuickSharePlayXOptExp.LIZ()) {
            this.LJII = new AObjectS183S0100000_48(this, 48);
        }
    }
}
