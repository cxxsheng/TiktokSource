package com.ss.android.ugc.aweme.miniluna.vip;

import X.C2194861AoT;
import X.C2198121Atj;
import Y.AConsumerS133S0100000_46;
import com.bytedance.ies.ugc.aweme.network.ext.RxExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.dsp.common.utils.RxJavaExtensionKt;
import com.ss.android.ugc.aweme.miniluna.idl.vip.UpsellResponse;
import com.ss.android.ugc.aweme.miniluna.repo.LunaRepository;
import com.ss.android.ugc.aweme.profile.model.User;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS160S1100000_35;
import kotlin.jvm.internal.ALambdaS170S1100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class UpsellInfoReresher implements IAccountUserService.IAccountUserChangeListener {
    public static final Lazy<UpsellInfoReresher> c = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS344S0000000_46.get$arr$(395));
    public static final Lazy<UpsellResponse> d = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(394));
    public Disposable a;
    public volatile UpsellResponse b = d.getValue();

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final /* synthetic */ AccountListenerParam getListenerParam() {
        return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final String getListenerTag() {
        return "UpsellInfoReresher";
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final void onUserInfoUpdate(User user, User newUser) {
        Intrinsics.checkNotNullParameter(newUser, "newUser");
    }

    public UpsellInfoReresher() {
        AccountProxyService.userService().addUserChangeListener(this);
    }

    public final String LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UPSELLINFO_RESPONSE_STORE_KEY_");
        sb.append(AccountProxyService.get().userService().getCurSecUserId());
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final void onUserLogin(User user) {
        Disposable disposable = this.a;
        if (disposable != null) {
            disposable.dispose();
        }
        this.b = d.getValue();
        LIZIZ(5);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final void onUserLogout(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        Disposable disposable = this.a;
        if (disposable != null) {
            disposable.dispose();
        }
        this.b = d.getValue();
        LIZIZ(6);
    }

    public final void LIZIZ(int i) {
        if (AccountProxyService.userService().isLogin() && LunaCommercializationAB.LIZ()) {
            Disposable disposable = this.a;
            if (disposable != null) {
                disposable.dispose();
            }
            final String strLIZ = LIZ();
            C2194861AoT c2194861AoT = LunaRepository.LIZ;
            Observable<UpsellResponse> observableDoOnNext = C2198121Atj.LIZ.commerceUpsell(i).doOnNext(new AConsumerS133S0100000_46((Function1) new ALambdaS160S1100000_35(this, strLIZ, 4), 96));
            Intrinsics.checkNotNullExpressionValue(observableDoOnNext, "doOnNext(...)");
            Observable observableFromCallable = Observable.fromCallable(new Callable() { // from class: X.0wbm
                /* JADX WARN: Removed duplicated region for block: B:9:0x0024 A[Catch: all -> 0x0030, TryCatch #0 {all -> 0x0030, blocks: (B:3:0x0002, B:5:0x0014, B:7:0x0018, B:10:0x002c, B:9:0x0024), top: B:17:0x0002 }] */
                @Override // java.util.concurrent.Callable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object call() {
                    /*
                        r5 = this;
                        java.lang.String r1 = r1
                        kotlin.Lazy<com.ss.android.ugc.aweme.miniluna.vip.database.VipDatabase> r0 = com.ss.android.ugc.aweme.miniluna.util.VipRefresher.g     // Catch: java.lang.Throwable -> L30
                        java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> L30
                        com.ss.android.ugc.aweme.miniluna.vip.database.VipDatabase r0 = (com.ss.android.ugc.aweme.miniluna.vip.database.VipDatabase) r0     // Catch: java.lang.Throwable -> L30
                        X.0wbl r0 = r0.LIZJ()     // Catch: java.lang.Throwable -> L30
                        X.0wSX r0 = r0.getResponse(r1)     // Catch: java.lang.Throwable -> L30
                        if (r0 == 0) goto L24
                        java.lang.String r1 = r0.LIZIZ     // Catch: java.lang.Throwable -> L30
                        if (r1 == 0) goto L24
                        kotlin.Lazy r0 = com.ss.android.ugc.aweme.miniluna.util.JSONUtil.LIZ     // Catch: java.lang.Throwable -> L30
                        java.lang.Class<com.ss.android.ugc.aweme.miniluna.idl.vip.UpsellResponse> r0 = com.ss.android.ugc.aweme.miniluna.idl.vip.UpsellResponse.class
                        java.lang.Object r1 = com.ss.android.ugc.aweme.miniluna.util.JSONUtil.LIZ(r1, r0)     // Catch: java.lang.Throwable -> L30
                        com.ss.android.ugc.aweme.miniluna.idl.vip.UpsellResponse r1 = (com.ss.android.ugc.aweme.miniluna.idl.vip.UpsellResponse) r1     // Catch: java.lang.Throwable -> L30
                        if (r1 != 0) goto L2c
                    L24:
                        kotlin.Lazy<com.ss.android.ugc.aweme.miniluna.idl.vip.UpsellResponse> r0 = com.ss.android.ugc.aweme.miniluna.vip.UpsellInfoReresher.d     // Catch: java.lang.Throwable -> L30
                        java.lang.Object r1 = r0.getValue()     // Catch: java.lang.Throwable -> L30
                        com.ss.android.ugc.aweme.miniluna.idl.vip.UpsellResponse r1 = (com.ss.android.ugc.aweme.miniluna.idl.vip.UpsellResponse) r1     // Catch: java.lang.Throwable -> L30
                    L2c:
                        kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L30
                        goto L43
                    L30:
                        r4 = move-exception
                        java.lang.String r3 = "java/lang/Throwable"
                        java.lang.String r2 = "1"
                        java.lang.String r1 = "c.s.a.u.aw.min4.vip.UpsellInfoReresher$getLocalUpsellStatusAsync$1"
                        java.lang.String r0 = "cal"
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                        java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
                        kotlin.Result.m1866constructorimpl(r1)
                    L43:
                        java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r1)
                        if (r0 == 0) goto L54
                        com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r0)
                        kotlin.Lazy<com.ss.android.ugc.aweme.miniluna.idl.vip.UpsellResponse> r0 = com.ss.android.ugc.aweme.miniluna.vip.UpsellInfoReresher.d
                        java.lang.Object r1 = r0.getValue()
                        com.ss.android.ugc.aweme.miniluna.idl.vip.UpsellResponse r1 = (com.ss.android.ugc.aweme.miniluna.idl.vip.UpsellResponse) r1
                    L54:
                        return r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.CallableC1791390wbm.call():java.lang.Object");
                }
            });
            Intrinsics.checkNotNullExpressionValue(observableFromCallable, "fromCallable(...)");
            Observable<UpsellResponse> observableOnErrorResumeNext = observableDoOnNext.onErrorResumeNext(RxJavaExtensionKt.LJ(observableFromCallable));
            Intrinsics.checkNotNullExpressionValue(observableOnErrorResumeNext, "onErrorResumeNext(...)");
            this.a = RxExtKt.io2main(observableOnErrorResumeNext).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS170S1100000_46(strLIZ, this, 28), 96), new AConsumerS133S0100000_46((Function1) AFLambdaS383S0000000_25.get$arr$(446), 96));
            return;
        }
        Disposable disposable2 = this.a;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        this.b = d.getValue();
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final void onUserSwitched(User oldUser, User newUser) {
        Intrinsics.checkNotNullParameter(oldUser, "oldUser");
        Intrinsics.checkNotNullParameter(newUser, "newUser");
        Disposable disposable = this.a;
        if (disposable != null) {
            disposable.dispose();
        }
        this.b = d.getValue();
        LIZIZ(5);
    }
}
