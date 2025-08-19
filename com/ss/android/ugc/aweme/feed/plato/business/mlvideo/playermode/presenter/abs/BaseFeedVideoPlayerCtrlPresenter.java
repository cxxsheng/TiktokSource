package com.ss.android.ugc.aweme.feed.plato.business.mlvideo.playermode.presenter.abs;

import X.C1348700l5l;
import X.C2229808hh;
import X.C2230008hj;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS835S0100000_4;

/* loaded from: classes45.dex */
public class BaseFeedVideoPlayerCtrlPresenter extends C1348700l5l {
    public final Lazy u = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 262));
    public final Lazy v = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(418));
    public final Lazy w = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 261));
    public final Lazy x = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 260));
    public final Lazy y = LazyKt__LazyJVMKt.lazy((BaseFeedVideoPlayerCtrlPresenter$mainHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.mlvideo.playermode.presenter.abs.BaseFeedVideoPlayerCtrlPresenter$mainHandler$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Handler invoke() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "BaseFeedVideoPlayerCtrlPresenter$mainHandler$2_invoke");
            return transmitHandler;
        }
    });

    public final C2230008hj LJJJIL() {
        return (C2230008hj) this.w.getValue();
    }

    public static boolean LJJJJ(VideoItemParams videoItemParams, String str) {
        Aweme aweme;
        Aweme aweme2 = null;
        if (videoItemParams != null) {
            aweme = videoItemParams.getAweme();
            aweme2 = videoItemParams.forwardOriginAweme;
        } else {
            aweme = null;
        }
        return C2229808hh.LIZ(aweme, aweme2, str);
    }
}
