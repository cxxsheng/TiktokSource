package com.ss.android.ugc.aweme.feed.widget.background;

import X.C0ZVG;
import X.C1621630sBy;
import X.C903000ZNv;
import Y.AConsumerS109S0100000_22;
import Y.AFunctionS455S0100000_22;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class BackgroundFrameBlurPreview {
    public final RemoteImageView LIZ;
    public final C0ZVG LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public ILivePlayerClient LJ;
    public Disposable LJFF;
    public boolean LJI;

    public static C903000ZNv LIZ() {
        C903000ZNv c903000ZNv;
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService == null || (c903000ZNv = (C903000ZNv) liveService.getLiveSettingValue("live_half_screen_background_opt", new C903000ZNv())) == null) {
            return new C903000ZNv();
        }
        return c903000ZNv;
    }

    public final void LIZJ() {
        long j;
        long j2;
        if (this.LIZJ && this.LIZLLL) {
            this.LIZJ = false;
            this.LIZLLL = false;
            this.LJI = true;
            if (LIZ().LJIIJJI > 0) {
                j = LIZ().LJIIJJI;
            } else {
                j = 0;
            }
            if (LIZ().LJII > 0) {
                j2 = LIZ().LJII;
            } else {
                j2 = 30000;
            }
            this.LJFF = Observable.interval(j, j2, TimeUnit.MILLISECONDS).flatMap(new AFunctionS455S0100000_22(new ALambdaS906S0100000_22(this, 473), 10)).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).map(new AFunctionS455S0100000_22(new ALambdaS906S0100000_22(this, 474), 10)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS921S0100000_37(this, 365), 174), new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(197), 174));
        }
    }

    public BackgroundFrameBlurPreview(RemoteImageView remoteImageView, C0ZVG c0zvg) {
        this.LIZ = remoteImageView;
        this.LIZIZ = c0zvg;
    }

    public final void LIZIZ(LiveMode liveMode, Boolean bool) {
        ILivePlayerClient iLivePlayerClient;
        IRenderView renderView;
        int height;
        Pair<Integer, Integer> videoSize;
        if (LIZ().LIZ && !Intrinsics.areEqual(bool, Boolean.TRUE)) {
            ILivePlayerClient iLivePlayerClient2 = this.LJ;
            if ((iLivePlayerClient2 != null && (videoSize = iLivePlayerClient2.getVideoSize()) != null && videoSize.getFirst().intValue() > 0 && videoSize.getSecond().intValue() > 0 && videoSize.getFirst().intValue() > videoSize.getSecond().intValue()) || ((iLivePlayerClient = this.LJ) != null && (renderView = iLivePlayerClient.getRenderView()) != null && (height = renderView.getHeight()) > 0 && height <= C1621630sBy.LJIL() * 0.7f)) {
                if (liveMode == LiveMode.SCREEN_RECORD || liveMode == LiveMode.THIRD_PARTY || liveMode == LiveMode.MEDIA) {
                    this.LIZJ = true;
                    LIZJ();
                }
            }
        }
    }
}
