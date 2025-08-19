package com.ss.android.ugc.aweme.specact.undertake;

import X.C411800FyZ;
import android.text.TextUtils;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.ies.ugc.statisticlogger.Irrelevant;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckydog.api.LuckyDogSDK;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.specact.undertake.UnderTakeServiceImpl$runAfterDeviceIdReady$1$dispose$1;
import com.ss.android.ugc.aweme.specact.untertake.IUnderTakeService;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS414S0000000_1;
import kotlin.jvm.internal.ALambdaS141S1000000_9;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class UnderTakeServiceImpl implements IUnderTakeService {
    public static volatile UnderTakeServiceImpl LIZ;

    public static UnderTakeServiceImpl LJ() {
        if (LIZ == null) {
            synchronized (UnderTakeServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new UnderTakeServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.specact.untertake.IUnderTakeService
    public final void LIZ() {
        UnderTakeTaskManager.INSTANCE.resumeTask();
    }

    @Override // com.ss.android.ugc.aweme.specact.untertake.IUnderTakeService
    public final void LIZIZ() {
        LuckyDogSDK.getAccountAllData().get("act_common");
    }

    public static IUnderTakeService LIZLLL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IUnderTakeService.class, false);
        if (serviceFromMap != null) {
            return (IUnderTakeService) serviceFromMap;
        }
        return LJ();
    }

    @Override // com.ss.android.ugc.aweme.specact.untertake.IUnderTakeService
    public final void LIZJ(Map params) {
        Intrinsics.checkNotNullParameter(params, "params");
        final String str = (String) params.get("luckydog_cross_token");
        if (Intrinsics.areEqual(params.get("luckydog_cross_reack_install"), ProfileManager.VERSION)) {
            final AFLambdaS414S0000000_1 aFLambdaS414S0000000_1 = AFLambdaS414S0000000_1.get$arr$(107);
            ReAckInstallApi.LIZ.report(str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<BaseResponse>() { // from class: X.05PD
                @Override // io.reactivex.Observer
                public final void onComplete() {
                }

                @Override // io.reactivex.Observer
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                }

                @Override // io.reactivex.Observer
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ReportReInstall fail ");
                    sb.append(str);
                    campaignLogger.d("UnderTakeReportUtil", StringBuilderCache.release(sb));
                    Function2<Boolean, BaseResponse, Unit> function2 = aFLambdaS414S0000000_1;
                    if (function2 != null) {
                        function2.invoke(Boolean.FALSE, null);
                    }
                }

                @Override // io.reactivex.Observer
                public final void onNext(BaseResponse t2) {
                    Intrinsics.checkNotNullParameter(t2, "t");
                    CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ReportReInstall success ");
                    sb.append(str);
                    campaignLogger.d("UnderTakeReportUtil", StringBuilderCache.release(sb));
                    Function2<Boolean, BaseResponse, Unit> function2 = aFLambdaS414S0000000_1;
                    if (function2 != null) {
                        function2.invoke(Boolean.TRUE, t2);
                    }
                }
            });
        }
        if (str != null) {
            final ALambdaS141S1000000_9 aLambdaS141S1000000_9 = new ALambdaS141S1000000_9(str, 2);
            TimerInfoApi.LIZ.report(str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<C411800FyZ>() { // from class: X.05PE
                @Override // io.reactivex.Observer
                public final void onComplete() {
                }

                @Override // io.reactivex.Observer
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                }

                @Override // io.reactivex.Observer
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("AskTaskInfo fail ");
                    sb.append(str);
                    campaignLogger.d("UnderTakeReportUtil", StringBuilderCache.release(sb));
                    Function2<Boolean, C411800FyZ, Unit> function2 = aLambdaS141S1000000_9;
                    if (function2 != null) {
                        function2.invoke(Boolean.FALSE, null);
                    }
                }

                @Override // io.reactivex.Observer
                public final void onNext(C411800FyZ t2) {
                    Intrinsics.checkNotNullParameter(t2, "t");
                    CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("AskTaskInfo success ");
                    sb.append(str);
                    campaignLogger.d("UnderTakeReportUtil", StringBuilderCache.release(sb));
                    Function2<Boolean, C411800FyZ, Unit> function2 = aLambdaS141S1000000_9;
                    if (function2 != null) {
                        function2.invoke(Boolean.TRUE, t2);
                    }
                }
            });
        }
        final ALambdaS856S0100000_25 aLambdaS856S0100000_25 = new ALambdaS856S0100000_25(params, (Map<String, ? extends Object>) 329);
        Task.callInBackground(new Callable() { // from class: X.02Zl
            @Override // java.util.concurrent.Callable
            public final Object call() {
                DeviceidManager deviceidManager = DeviceidManager.INSTANCE;
                if (StringExtKt.isNotNullOrEmpty(deviceidManager.tryGetDeviceId())) {
                    aLambdaS856S0100000_25.invoke();
                } else {
                    final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                    Observable<Irrelevant> remoteRegisterInfoChangedOb = deviceidManager.getRemoteRegisterInfoChangedOb();
                    final UnderTakeServiceImpl$runAfterDeviceIdReady$1$dispose$1 underTakeServiceImpl$runAfterDeviceIdReady$1$dispose$1 = (UnderTakeServiceImpl$runAfterDeviceIdReady$1$dispose$1) new Function1<Irrelevant, Boolean>() { // from class: com.ss.android.ugc.aweme.specact.undertake.UnderTakeServiceImpl$runAfterDeviceIdReady$1$dispose$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Boolean invoke(Irrelevant irrelevant) {
                            Irrelevant it = irrelevant;
                            Intrinsics.checkNotNullParameter(it, "it");
                            return Boolean.valueOf(!TextUtils.isEmpty(DeviceidManager.INSTANCE.tryGetDeviceId()));
                        }
                    };
                    Observable<Irrelevant> observableFilter = remoteRegisterInfoChangedOb.filter(new Predicate(underTakeServiceImpl$runAfterDeviceIdReady$1$dispose$1) { // from class: X.02Zm
                        public final /* synthetic */ Function1 a;

                        {
                            Intrinsics.checkNotNullParameter(underTakeServiceImpl$runAfterDeviceIdReady$1$dispose$1, "function");
                            this.a = underTakeServiceImpl$runAfterDeviceIdReady$1$dispose$1;
                        }

                        @Override // io.reactivex.functions.Predicate
                        public final /* synthetic */ boolean test(Object obj) {
                            return ((Boolean) this.a.invoke(obj)).booleanValue();
                        }
                    });
                    final Function0<Unit> function0 = aLambdaS856S0100000_25;
                    final Function1<Irrelevant, Unit> function1 = new Function1<Irrelevant, Unit>() { // from class: com.ss.android.ugc.aweme.specact.undertake.UnderTakeServiceImpl$runAfterDeviceIdReady$1$dispose$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Irrelevant irrelevant) {
                            if (StringExtKt.isNotNullOrEmpty(DeviceidManager.INSTANCE.tryGetDeviceId()) && !atomicBoolean.getAndSet(true)) {
                                function0.invoke();
                            }
                            return Unit.INSTANCE;
                        }
                    };
                    Disposable disposableSubscribe = observableFilter.subscribe(new Consumer(function1) { // from class: X.02Zn
                        public final /* synthetic */ Function1 a;

                        {
                            Intrinsics.checkNotNullParameter(function1, "function");
                            this.a = function1;
                        }

                        @Override // io.reactivex.functions.Consumer
                        public final /* synthetic */ void accept(Object obj) {
                            this.a.invoke(obj);
                        }
                    });
                    Task.delay(PageSessionHandleDelay.DEFAULT);
                    Function0<Unit> function02 = aLambdaS856S0100000_25;
                    if (StringExtKt.isNotNullOrEmpty(deviceidManager.tryGetDeviceId()) && !atomicBoolean.getAndSet(true)) {
                        function02.invoke();
                        disposableSubscribe.dispose();
                    }
                }
                return Unit.INSTANCE;
            }
        });
    }
}
