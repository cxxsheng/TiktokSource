package com.ss.android.ugc.aweme.campaign_impl.event;

import X.AbstractC1103300ehx;
import X.C1103290ehw;
import X.C927100a7l;
import X.InterfaceC1101920efj;
import X.InterfaceC1103280ehv;
import Y.AConsumerS112S0100000_25;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.campaign_impl.event.LivePreviewLiveData;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes19.dex */
public final class LivePreviewLiveData implements InterfaceC1103280ehv {
    public Disposable LIZ;
    public long LIZIZ;
    public boolean LIZJ;
    public final C1103290ehw<Boolean> LIZLLL = new AbstractC1103300ehx<V>() { // from class: X.0ehw
    };
    public final C1103290ehw<Long> LJ = new AbstractC1103300ehx<V>() { // from class: X.0ehw
    };

    @Override // X.InterfaceC1103280ehv
    public final C1103290ehw LIZ() {
        LIZJ();
        return this.LJ;
    }

    @Override // X.InterfaceC1103280ehv
    public final C1103290ehw LIZIZ() {
        LIZJ();
        return this.LIZLLL;
    }

    public final void LIZJ() {
        if (this.LIZ == null) {
            ALog.i("LivePreviewLiveData", "startRecord");
            Observable<Long> observableInterval = Observable.interval(1000L, TimeUnit.MILLISECONDS);
            final LivePreviewLiveData$startRecord$1 livePreviewLiveData$startRecord$1 = (LivePreviewLiveData$startRecord$1) new Function1<Long, Boolean>() { // from class: com.ss.android.ugc.aweme.campaign_impl.event.LivePreviewLiveData$startRecord$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(Long l) {
                    Long it = l;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.valueOf(!AppMonitor.INSTANCE.isAppBackground());
                }
            };
            this.LIZ = observableInterval.filter(new Predicate(livePreviewLiveData$startRecord$1) { // from class: X.0eoB
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(livePreviewLiveData$startRecord$1, "function");
                    this.a = livePreviewLiveData$startRecord$1;
                }

                @Override // io.reactivex.functions.Predicate
                public final /* synthetic */ boolean test(Object obj) {
                    return ((Boolean) this.a.invoke(obj)).booleanValue();
                }
            }).observeOn(Schedulers.io()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(this, 55), 30), new AConsumerS112S0100000_25((Function1) LivePreviewLiveData$startRecord$3.INSTANCE, 30));
            LIZJ(new InterfaceC1101920efj<Boolean>() { // from class: X.0eoA
                @Override // X.InterfaceC1101920efj
                public final void onChange(Boolean bool) {
                    if (bool.booleanValue()) {
                        LivePreviewLiveData livePreviewLiveData = this.LIZ;
                        livePreviewLiveData.getClass();
                        ALog.i("LivePreviewLiveData", "startPlay");
                        livePreviewLiveData.LIZJ = true;
                        return;
                    }
                    LivePreviewLiveData livePreviewLiveData2 = this.LIZ;
                    livePreviewLiveData2.LIZJ = false;
                    livePreviewLiveData2.LIZIZ = 0L;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("currentProgress:");
                    sb.append(livePreviewLiveData2.LIZIZ);
                    ALog.i("LivePreviewLiveData", StringBuilderCache.release(sb));
                    livePreviewLiveData2.LJ.LIZ(Long.valueOf(livePreviewLiveData2.LIZIZ));
                }
            });
            EventBusWrapper.register(this);
            return;
        }
        ALog.i("LivePreviewLiveData", "has init");
    }

    @Subscribe
    public final void onPreviewPlayingEvent(C927100a7l event) {
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPreviewPlayingEvent:");
        sb.append(event.LIZ);
        ALog.i("LivePreviewLiveData", StringBuilderCache.release(sb));
        LIZ(Boolean.valueOf(event.LIZ));
    }
}
