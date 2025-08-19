package com.bytedance.android.livesdk.lottie;

import X.AbstractC212611182c;
import X.C1580330r7M;
import X.C1634230sWI;
import X.C1637570sbg;
import X.C2236471CYo;
import X.C2240021Cf7;
import X.C775710UOg;
import X.C945080aal;
import X.InterfaceC1419010mvA;
import X.InterfaceC2238071Cby;
import X.InterfaceC918970Zue;
import Y.AConsumerS135S0100000_48;
import Y.AConsumerS91S0100000_3;
import Y.AFunctionS479S0100000_48;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.gift.IGiftServiceExternal;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.gift.platform.business.effect.assets.IAssetsManager;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.SingleSubject;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS21S0200100_3;
import kotlin.jvm.internal.ALambdaS32S0100100_3;
import kotlin.jvm.internal.ALambdaS520S0200000_48;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class CommonLottieAnimationWidget extends LiveRecyclableWidget {
    public LottieAnimationView a;
    public Disposable b;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d38e9;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        Disposable disposable;
        Disposable disposable2 = this.b;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.b) != null) {
            disposable.dispose();
        }
    }

    public final void Ig(C2236471CYo c2236471CYo) {
        ((C2240021Cf7) c2236471CYo.LIZJ).LIZ.onNext(2);
        if (c2236471CYo.LIZIZ) {
            LottieAnimationView lottieAnimationView = this.a;
            if (lottieAnimationView != null) {
                lottieAnimationView.setVisibility(8);
                return;
            }
            return;
        }
        this.b = Observable.timer(4000L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS932S0100000_48(this, 22), 6));
    }

    public final void onEvent(C775710UOg c775710UOg) {
        Disposable disposable;
        if (c775710UOg.LIZ) {
            Disposable disposable2 = this.b;
            if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.b) != null) {
                disposable.dispose();
            }
            LottieAnimationView lottieAnimationView = this.a;
            if (lottieAnimationView != null) {
                lottieAnimationView.cancelAnimation();
            }
            LottieAnimationView lottieAnimationView2 = this.a;
            if (lottieAnimationView2 != null) {
                lottieAnimationView2.setVisibility(8);
            }
        }
    }

    public final void onEvent(C2236471CYo c2236471CYo) {
        final ALambdaS879S0100000_48 aLambdaS879S0100000_48 = new ALambdaS879S0100000_48(c2236471CYo, 8);
        final AtomicReference atomicReference = new AtomicReference();
        Single singleCreate = Single.create(new SingleOnSubscribe() { // from class: com.bytedance.android.livesdk.utils.LiveAssetUtilsKt$lazyAssetRoot$1
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r12v0, types: [io.reactivex.SingleEmitter, io.reactivex.SingleEmitter<java.lang.String>, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r1v2, types: [X.07Bh] */
            /* JADX WARN: Type inference failed for: r2v4, types: [io.reactivex.Single, java.lang.Object] */
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<String> emitter) {
                SingleSubject singleSubject;
                String strAY0;
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                String str = atomicReference.get();
                if (str == null) {
                    IAssetsManager assetsManager = ((IGiftServiceExternal) ServiceManager.LJIIJ(IGiftServiceExternal.class)).getAssetsManager();
                    final long jLongValue = aLambdaS879S0100000_48.invoke().longValue();
                    if (assetsManager.V9(jLongValue) && (strAY0 = assetsManager.AY0(jLongValue)) != null) {
                        LiveTraceLogger liveTraceLoggerInst = LiveTraceLogger.inst();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("assets already present, id=");
                        sb.append(jLongValue);
                        sb.append(", path=");
                        sb.append(strAY0);
                        String strRelease = StringBuilderCache.release(sb);
                        liveTraceLoggerInst.getClass();
                        AbstractC212611182c.LJIIJ("ttlive_gift", strRelease);
                        emitter.onSuccess(strAY0);
                        return;
                    }
                    LiveTraceLogger liveTraceLoggerInst2 = LiveTraceLogger.inst();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("downloadAssets id=");
                    sb2.append(jLongValue);
                    String strRelease2 = StringBuilderCache.release(sb2);
                    liveTraceLoggerInst2.getClass();
                    AbstractC212611182c.LJIIJ("ttlive_gift", strRelease2);
                    final IAssetsManager assetsManager2 = ((IGiftServiceExternal) ServiceManager.LJIIJ(IGiftServiceExternal.class)).getAssetsManager();
                    if (assetsManager2.Wa(jLongValue) == null) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("asset not available, id=");
                        sb3.append(jLongValue);
                        ?? Error = Single.error(new Exception(StringBuilderCache.release(sb3)));
                        Intrinsics.checkNotNullExpressionValue(Error, "error(...)");
                        singleSubject = Error;
                    } else {
                        final SingleSubject singleSubject2 = new SingleSubject();
                        final ?? r1 = new C1580330r7M() { // from class: X.07Bh
                            @Override // X.C1580330r7M
                            public final String LIZIZ() {
                                return "LiveAssetUtils.downloadAssets";
                            }

                            @Override // X.C1580330r7M, X.InterfaceC21212917t6
                            public final void onFailed(Throwable t2) {
                                Intrinsics.checkNotNullParameter(t2, "t");
                                singleSubject2.onError(t2);
                            }

                            @Override // X.C1580330r7M, X.InterfaceC21212917t6
                            public final void LIZ(long j) {
                                SingleSubject<String> singleSubject3 = singleSubject2;
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("operation canceled, id=");
                                sb4.append(j);
                                singleSubject3.onError(new Exception(StringBuilderCache.release(sb4)));
                            }

                            @Override // X.C1580330r7M, X.InterfaceC21212917t6
                            public final void LIZLLL(long j, String path) {
                                Intrinsics.checkNotNullParameter(path, "path");
                                super.LIZLLL(j, path);
                                singleSubject2.onSuccess(path);
                            }
                        };
                        Single.fromCallable(new Callable() { // from class: X.07Bi
                            public final /* synthetic */ int d = 4;

                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                return Boolean.valueOf(assetsManager2.Kg0(jLongValue, r1, this.d));
                            }
                        }).subscribeOn(AndroidSchedulers.mainThread()).subscribe();
                        singleSubject = singleSubject2;
                    }
                    singleSubject.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS21S0200100_3(jLongValue, (long) atomicReference, (AtomicReference<String>) emitter, (SingleEmitter<String>) 4), 553), new AConsumerS91S0100000_3((Function1) new ALambdaS32S0100100_3((SingleEmitter) emitter, (SingleEmitter<String>) jLongValue, 17), 553));
                    return;
                }
                emitter.onSuccess(str);
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleCreate, "create(...)");
        Single singleObserveOn = singleCreate.flatMap(new AFunctionS479S0100000_48((Function1) new ALambdaS932S0100000_48(new InterfaceC2238071Cby() { // from class: X.1Cf9
            @Override // X.InterfaceC2238071Cby
            public final void LIZ() {
            }

            @Override // X.InterfaceC2238071Cby
            public final void getOrdinal() {
            }
        }, 23), 1)).flatMap(new AFunctionS479S0100000_48((Function1) new ALambdaS932S0100000_48(this, 24), 1)).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(singleObserveOn, "observeOn(...)");
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        ((InterfaceC1419010mvA) singleObserveOn.compose(new C945080aal()).as(C1634230sWI.LJFF(this))).LIZJ(new AConsumerS135S0100000_48((Function1) new ALambdaS520S0200000_48(this, c2236471CYo, 1), 6), new AConsumerS135S0100000_48((Function1) new ALambdaS932S0100000_48(c2236471CYo, 25), 6));
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        this.a = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.p8t);
        ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(C2236471CYo.class).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(this))).LIZ(new AConsumerS135S0100000_48((Function1) new ALambdaS932S0100000_48(this, 26), 6));
        ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(C775710UOg.class).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(this))).LIZ(new AConsumerS135S0100000_48((Function1) new ALambdaS932S0100000_48(this, 27), 6));
    }
}
