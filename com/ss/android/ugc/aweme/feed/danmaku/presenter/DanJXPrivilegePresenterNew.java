package com.ss.android.ugc.aweme.feed.danmaku.presenter;

import X.AbstractC2339708zQ;
import X.C0XAI;
import X.C16EO;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuService;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.BiConsumer;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS529S0200000_4;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS941S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes45.dex */
public final class DanJXPrivilegePresenterNew extends AbstractC2339708zQ {
    public final TransmitHandler b;
    public C0XAI c;
    public final Lazy d;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        EventBusWrapper.unregister(this);
        this.c = null;
    }

    public DanJXPrivilegePresenterNew() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DanJXPrivilegePresenterNew_<init>_handler");
        this.b = transmitHandler;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 205));
    }

    @Override // X.AbstractC2339708zQ
    public final void T(C0XAI model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.c = model;
        Aweme aweme = model.getAweme();
        if (aweme == null) {
            return;
        }
        IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
        Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
        if (iDanmakuServiceLIZ.c0(aweme)) {
            EventBusWrapper.register(this);
            IDanmakuService iDanmakuServiceLIZ2 = DanmakuService.LIZ();
            Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ2, "getService(...)");
            if (iDanmakuServiceLIZ2.G(aweme)) {
                U(aweme);
            }
        }
    }

    public final void U(Aweme aweme) {
        if (aweme != null) {
            IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
            Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
            Single<? extends BaseResponse> singleObserveOn = iDanmakuServiceLIZ.w0(aweme).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
            final ALambdaS941S0100000_4 aLambdaS941S0100000_4 = new ALambdaS941S0100000_4(this, 41);
            singleObserveOn.subscribe(new BiConsumer(aLambdaS941S0100000_4) { // from class: X.095X
                public final /* synthetic */ Function2 a;

                {
                    Intrinsics.checkNotNullParameter(aLambdaS941S0100000_4, "function");
                    this.a = aLambdaS941S0100000_4;
                }

                @Override // io.reactivex.functions.BiConsumer
                public final /* synthetic */ void accept(Object obj, Object obj2) {
                    this.a.invoke(obj, obj2);
                }
            });
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onFollowEvent(FollowStatus followStatus) {
        Aweme aweme;
        Intrinsics.checkNotNullParameter(followStatus, "followStatus");
        C0XAI c0xai = this.c;
        if (c0xai != null && (aweme = c0xai.getAweme()) != null) {
            IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
            Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
            if (iDanmakuServiceLIZ.c0(aweme) && TextUtils.equals(C16EO.LIZJ(aweme), followStatus.getUserId())) {
                final ALambdaS529S0200000_4 aLambdaS529S0200000_4 = new ALambdaS529S0200000_4(this, aweme, 36);
                User author = aweme.getAuthor();
                if (author != null && author.getFollowStatus() == followStatus.getFollowStatus()) {
                    aLambdaS529S0200000_4.invoke();
                } else {
                    this.b.post(new Runnable(aLambdaS529S0200000_4) { // from class: X.095W
                        public CallbackRunnable _d_p;
                        public final /* synthetic */ Function0 a;

                        {
                            Intrinsics.checkNotNullParameter(aLambdaS529S0200000_4, "function");
                            this.a = aLambdaS529S0200000_4;
                        }

                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            this.a.invoke();
                        }
                    });
                }
            }
        }
    }
}
