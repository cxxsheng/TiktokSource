package com.ss.android.ugc.aweme.feedliveshare.player;

import X.C1323140kQX;
import X.InterfaceC1323160kQZ;
import X.ViewOnClickListenerC1323100kQT;
import X.ViewOnClickListenerC1323120kQV;
import Y.AConsumerS115S0100000_28;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.DetailFeedManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feedliveshare.ui.LivePureVideoPlayFragment;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS54S0100100_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class LivePureVideoPlayHelper implements InterfaceC1323160kQZ {
    public static final LivePureVideoPlayHelper LIZ = new LivePureVideoPlayHelper();

    @Override // X.InterfaceC1323160kQZ
    public final Disposable queryAweme(final long j, IMiddlewareHostBusiness.AwemeQueryCallBack callbak) {
        Intrinsics.checkNotNullParameter(callbak, "callbak");
        try {
            return Observable.fromCallable(new Callable() { // from class: X.0Vs0
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    String strValueOf = String.valueOf(j);
                    DetailFeedManager.LIZ.getClass();
                    return DetailFeedManager.LIZ().queryAweme(strValueOf, "webcast_comment_video_share", true);
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS54S0100100_28(callbak, j, 1), 41), new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(callbak, 134), 41));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fee4.pl.liv265", "qaw", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // X.InterfaceC1323160kQZ
    public final Disposable queryBatchAweme(List<Long> aids, IMiddlewareHostBusiness.AwemeQueryCallBack callbak) {
        Intrinsics.checkNotNullParameter(aids, "aids");
        Intrinsics.checkNotNullParameter(callbak, "callbak");
        try {
            final String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(aids, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
            return Observable.fromCallable(new Callable() { // from class: X.0ctg
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    String str = strJoinToString$default;
                    DetailFeedManager.LIZ.getClass();
                    return DetailFeedManager.LIZ().queryBatchAweme(str, "", "webcast_comment_video_share", null);
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(callbak, 135), 41), new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(callbak, 136), 41));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fee4.pl.liv265", "qbataw", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // X.InterfaceC1323160kQZ
    public final LivePureVideoPlayFragment LIZ(Context context, Aweme aweme, long j, int i) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(context, "context");
        LivePureVideoPlayFragment.Companion.getClass();
        return C1323140kQX.LIZ(aweme, j, i);
    }

    @Override // X.InterfaceC1323160kQZ
    public final ViewOnClickListenerC1323120kQV getLivePureVideoPlayerView(Context context, int i, int i2, long j) {
        Intrinsics.checkNotNullParameter(context, "context");
        ViewOnClickListenerC1323120kQV viewOnClickListenerC1323120kQV = new ViewOnClickListenerC1323120kQV(context);
        viewOnClickListenerC1323120kQV.b = i;
        viewOnClickListenerC1323120kQV.c = i2;
        viewOnClickListenerC1323120kQV.d = j;
        return viewOnClickListenerC1323120kQV;
    }

    @Override // X.InterfaceC1323160kQZ
    public final ViewOnClickListenerC1323100kQT LIZIZ(Context context, Aweme aweme, long j, int i) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(context, "context");
        Bundle bundle = new Bundle();
        bundle.putSerializable("live_pure_video_play_aweme_data", aweme);
        bundle.putLong("audio_addr_wrapper", j);
        ViewOnClickListenerC1323100kQT viewOnClickListenerC1323100kQT = new ViewOnClickListenerC1323100kQT();
        viewOnClickListenerC1323100kQT.setArguments(bundle);
        viewOnClickListenerC1323100kQT.g = i;
        return viewOnClickListenerC1323100kQT;
    }
}
