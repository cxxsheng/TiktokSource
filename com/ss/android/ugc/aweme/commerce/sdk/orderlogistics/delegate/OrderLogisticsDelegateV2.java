package com.ss.android.ugc.aweme.commerce.sdk.orderlogistics.delegate;

import X.C08CN;
import X.C0NHX;
import X.C2200681Axr;
import X.C2200751Axy;
import X.C594770NEi;
import X.InterfaceC2185861AZx;
import X.InterfaceC2200691Axs;
import Y.AConsumerS133S0100000_46;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.commerce.sdk.ab.MallAnrOptAB;
import com.ss.android.ugc.aweme.commerce.sdk.orderlogistics.api.OrderLogisticsApi;
import com.ss.android.ugc.aweme.commerce.sdk.orderlogistics.delegate.OrderLogisticsDelegateV2;
import com.ss.android.ugc.aweme.commerce.sdk.orderlogistics.model.OrderLogisticsData;
import com.ss.android.ugc.aweme.commercialize.model.OrderMessage;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class OrderLogisticsDelegateV2 implements InterfaceC2200691Axs, WeakHandler.IHandler {
    public final InterfaceC2185861AZx a;
    public final OrderLogisticsApi b;
    public final CompositeDisposable c;
    public OrderLogisticsData d;
    public final WeakHandler e;
    public long f;

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
    }

    @Override // X.InterfaceC2200691Axs
    public final void LIZ() {
        LJ("personal_homepage_request");
    }

    @Override // X.InterfaceC2200691Axs
    public final void LIZIZ() {
        LJ("personal_homepage_for_order");
    }

    public static String LIZLLL() {
        String curUserId = AccountProxyService.userService().getCurUserId();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ec_order_logistics_data_");
        sb.append(curUserId);
        return StringBuilderCache.release(sb);
    }

    public static OrderLogisticsData LJI() {
        Object objFromJson = null;
        try {
            String string = C0NHX.LIZ.getString(LIZLLL(), "{}");
            if (!"{}".equals(string)) {
                objFromJson = GsonUtil.fromJson(string, (Class<Object>) OrderLogisticsData.class);
            }
            Result.m1866constructorimpl(string);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.ord2.del.ord5", "reaordlog5d", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        return (OrderLogisticsData) objFromJson;
    }

    @Override // X.InterfaceC2200691Axs
    public final void LIZJ() {
        Object objCreateFailure;
        Long lValueOf;
        OrderLogisticsData orderLogisticsData = this.d;
        if (orderLogisticsData != null && orderLogisticsData.LIZJ()) {
            try {
                String curUserId = AccountProxyService.userService().getCurUserId();
                if (curUserId != null && (lValueOf = Long.valueOf(Long.parseLong(curUserId))) != null) {
                    OrderLogisticsApi orderLogisticsApi = this.b;
                    long jLongValue = lValueOf.longValue();
                    String strLIZLLL = orderLogisticsData.LIZLLL();
                    if (strLIZLLL == null) {
                        strLIZLLL = "";
                    }
                    Disposable disposableSubscribe = orderLogisticsApi.markOrderLogisticsRead(jLongValue, strLIZLLL).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS518S0200000_46(this, orderLogisticsData, 29), 26), new AConsumerS133S0100000_46((Function1) AFLambdaS383S0000000_25.get$arr$(285), 26));
                    Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                    this.c.add(disposableSubscribe);
                }
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.ord2.del.ord5", "marordlog5merea", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
        }
    }

    public static void LJII(OrderLogisticsData orderLogisticsData) {
        try {
            C0NHX c0nhx = C0NHX.LIZ;
            String strLIZLLL = LIZLLL();
            String json = GsonUtil.toJson(orderLogisticsData);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            c0nhx.putString(strLIZLLL, json);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.ord2.del.ord5", "wrordlog5d", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void LJFF(final OrderLogisticsData orderLogisticsData) {
        this.d = orderLogisticsData;
        if (orderLogisticsData != null) {
            this.a.LIZ(orderLogisticsData);
            if (((Boolean) MallAnrOptAB.LIZ.getValue()).booleanValue()) {
                ThreadPoolHelper.getIOExecutor().submit(new Runnable() { // from class: X.1AZv
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        OrderLogisticsDelegateV2 orderLogisticsDelegateV2 = this.a;
                        OrderLogisticsData orderLogisticsData2 = orderLogisticsData;
                        orderLogisticsDelegateV2.getClass();
                        OrderLogisticsDelegateV2.LJII(orderLogisticsData2);
                        OrderMessage orderMessageLIZ = C2200751Axy.LIZ(orderLogisticsData);
                        this.a.getClass();
                        C08CN.LIZ("latest_order_message", orderMessageLIZ);
                    }
                });
            } else {
                LJII(orderLogisticsData);
                C08CN.LIZ("latest_order_message", C2200751Axy.LIZ(orderLogisticsData));
            }
        }
    }

    @Override // X.InterfaceC2200691Axs
    public final Object onReceiveMessage(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Object objFromJson = null;
        try {
            objFromJson = GsonUtil.fromJson(message, (Class<Object>) OrderMessage.class);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.ord2.del.ord5", "orec1me", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        this.e.post(new Runnable() { // from class: X.0NGU
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                EventBusWrapper.post(new Object() { // from class: X.0NCw
                });
                this.a.LJ("persistent_connection_request");
            }
        });
        return objFromJson;
    }

    public OrderLogisticsDelegateV2(C2200681Axr listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = listener;
        OrderLogisticsApi.LIZ.getClass();
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://aweme.snssdk.com").build().create(OrderLogisticsApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        this.b = (OrderLogisticsApi) objCreate;
        this.c = new CompositeDisposable();
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "OrderLogisticsDelegateV2_<init>_msgHandler");
        WeakHandler weakHandler2 = weakHandler;
        this.e = weakHandler2;
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            ThreadPoolHelper.getIOExecutor().submit(new Runnable() { // from class: X.1AZu
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.getClass();
                    final OrderLogisticsData orderLogisticsDataLJI = OrderLogisticsDelegateV2.LJI();
                    if (orderLogisticsDataLJI != null) {
                        final OrderLogisticsDelegateV2 orderLogisticsDelegateV2 = this.a;
                        orderLogisticsDelegateV2.e.post(new Runnable() { // from class: X.1AZs
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                orderLogisticsDelegateV2.LJFF(orderLogisticsDataLJI);
                            }
                        });
                    }
                }
            });
            return;
        }
        final OrderLogisticsData orderLogisticsDataLJI = LJI();
        if (orderLogisticsDataLJI == null) {
            return;
        }
        weakHandler2.post(new Runnable() { // from class: X.1AZt
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJFF(orderLogisticsDataLJI);
            }
        });
    }

    public final void LJ(String str) {
        Long lValueOf;
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (jUptimeMillis - this.f < 500) {
            return;
        }
        this.f = jUptimeMillis;
        try {
            String curUserId = AccountProxyService.userService().getCurUserId();
            Disposable disposableSubscribe = null;
            if (curUserId != null) {
                lValueOf = Long.valueOf(Long.parseLong(curUserId));
            } else {
                lValueOf = null;
            }
            int i = Integer.parseInt(C594770NEi.LIZ());
            if (lValueOf != null) {
                disposableSubscribe = this.b.getOrderLogisticsMessage(lValueOf.longValue(), i, str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 170), 26), new AConsumerS133S0100000_46((Function1) AFLambdaS383S0000000_25.get$arr$(284), 26));
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                this.c.add(disposableSubscribe);
            }
            Result.m1866constructorimpl(disposableSubscribe);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.ord2.del.ord5", "gordlog5me", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
