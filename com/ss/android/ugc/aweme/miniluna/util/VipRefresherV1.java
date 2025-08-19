package com.ss.android.ugc.aweme.miniluna.util;

import X.C102S;
import X.C21713119ra;
import X.C2191671AjK;
import X.C2194861AoT;
import X.C2196021AqL;
import X.C2198121Atj;
import X.C2201091AyW;
import X.C777450UUy;
import X.InterfaceC2195121Aot;
import Y.ACallableS20S1100000_35;
import Y.AConsumerS133S0100000_46;
import com.bytedance.ies.ugc.aweme.network.ext.RxExtKt;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.luna.biz.entitlement.bean.SubsInfo;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.dsp.common.utils.LunaUserStatus;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicKVUtils;
import com.ss.android.ugc.aweme.dsp.common.utils.RxJavaExtensionKt;
import com.ss.android.ugc.aweme.dsp.common.utils.VIPStatus;
import com.ss.android.ugc.aweme.dsp.luna.event.LunaAfterVipStatusChangedEvent;
import com.ss.android.ugc.aweme.miniluna.idl.user.GetMySubscriptionsResponse;
import com.ss.android.ugc.aweme.miniluna.repo.LunaRepository;
import com.ss.android.ugc.aweme.miniluna.vip.UpsellInfoReresher;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import java.util.Iterator;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS111S0110000_46;
import kotlin.jvm.internal.ALambdaS160S1100000_35;
import kotlin.jvm.internal.ALambdaS55S2100000_46;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@Deprecated(message = "vip接口1期，后续废弃")
/* loaded from: classes42.dex */
public final class VipRefresherV1 extends VipRefresher {
    public static final Lazy<SubsInfo> k = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(386));
    public static final Lazy<GetMySubscriptionsResponse> l = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(385));
    public volatile GetMySubscriptionsResponse h = l.getValue();
    public volatile boolean i;
    public Disposable j;

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final String getListenerTag() {
        return "VipRefresher";
    }

    @Override // com.ss.android.ugc.aweme.miniluna.util.VipRefresher
    public final String LJ() {
        Lazy lazy = JSONUtil.LIZ;
        return JSONUtil.LIZJ(this.h, "");
    }

    @Override // com.ss.android.ugc.aweme.miniluna.util.VipRefresher
    public final boolean LJII() {
        return LJIIZILJ().isPayingUser();
    }

    @Override // com.ss.android.ugc.aweme.miniluna.util.VipRefresher
    public final String LJI() {
        String vipStage = LJIIZILJ().getVipStage();
        if (vipStage == null) {
            return VIPStatus.FREE.getStatus();
        }
        return vipStage;
    }

    @Override // com.ss.android.ugc.aweme.miniluna.util.VipRefresher
    public final void LJIIJJI() {
        Disposable disposable = this.a;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.j;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        LJIJI(l.getValue());
    }

    public final String LJIILL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VIP_RESPONSE_STORE_KEY_");
        sb.append(AccountProxyService.get().userService().getCurSecUserId());
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.miniluna.util.VipRefresher
    public final LunaUserStatus LJFF() {
        C2196021AqL c2196021AqL = LunaUserStatus.Companion;
        Integer numLIZ = LJIILLIIL().LIZ();
        c2196021AqL.getClass();
        if (numLIZ != null) {
            if (numLIZ.intValue() != 0 && numLIZ.intValue() != 1 && numLIZ.intValue() != 2) {
                if (numLIZ.intValue() == 3) {
                    return LunaUserStatus.Old;
                }
            } else {
                return LunaUserStatus.New;
            }
        }
        return LunaUserStatus.UnKnow;
    }

    @Override // com.ss.android.ugc.aweme.miniluna.util.VipRefresher
    public final boolean LJIIIIZZ() {
        if (LJIIZILJ().isVip() && LJIIZILJ().getExpireDate() + 5 > C102S.LIZIZ()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.miniluna.util.VipRefresher
    public final void LJIIIZ() {
        this.e = true;
        boolean zIsLogin = AccountProxyService.userService().isLogin();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ACTIVITY_DETAIL_STORE_KEY_");
        sb.append(AccountProxyService.get().userService().getCurSecUserId());
        String strRelease = StringBuilderCache.release(sb);
        if (zIsLogin) {
            Disposable disposable = this.a;
            if (disposable != null) {
                disposable.dispose();
            }
            this.a = LJIJ(LJIILL(), strRelease, false);
            return;
        }
        LJIIJJI();
    }

    public final C777450UUy LJIILLIIL() {
        Lazy lazy = MusicKVUtils.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ACTIVITY_DETAIL_STORE_KEY_");
        sb.append(AccountProxyService.get().userService().getCurSecUserId());
        C777450UUy c777450UUy = (C777450UUy) MusicKVUtils.LIZJ(C777450UUy.class, StringBuilderCache.release(sb));
        if (c777450UUy == null) {
            return new C777450UUy(null);
        }
        return c777450UUy;
    }

    public final SubsInfo LJIIZILJ() {
        SubsInfo subsInfoLJJLIIIJLLLLLLLZ = this.h.LJJLIIIJLLLLLLLZ();
        if (subsInfoLJJLIIIJLLLLLLLZ == null) {
            subsInfoLJJLIIIJLLLLLLLZ = k.getValue();
        }
        if (subsInfoLJJLIIIJLLLLLLLZ.isVip() && subsInfoLJJLIIIJLLLLLLLZ.getExpireDate() <= C102S.LIZIZ() && !this.i) {
            String strLJIILL = LJIILL();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ACTIVITY_DETAIL_STORE_KEY_");
            sb.append(AccountProxyService.get().userService().getCurSecUserId());
            String strRelease = StringBuilderCache.release(sb);
            Disposable disposable = this.a;
            if (disposable != null) {
                disposable.dispose();
            }
            this.j = LJIJ(strLJIILL, strRelease, true);
            Lazy<UpsellInfoReresher> lazy = UpsellInfoReresher.c;
            C2191671AjK.LIZ().LIZIZ(3);
        }
        return subsInfoLJJLIIIJLLLLLLLZ;
    }

    public final void LJIJI(GetMySubscriptionsResponse getMySubscriptionsResponse) {
        Integer numLIZ;
        SubsInfo subsInfoLJJLIIIJLLLLLLLZ = this.h.LJJLIIIJLLLLLLLZ();
        if (subsInfoLJJLIIIJLLLLLLLZ == null) {
            subsInfoLJJLIIIJLLLLLLLZ = k.getValue();
        }
        C777450UUy c777450UUyLJJLIIIJLJLI = this.h.LJJLIIIJLJLI();
        Integer numLIZ2 = null;
        if (c777450UUyLJJLIIIJLJLI != null) {
            numLIZ = c777450UUyLJJLIIIJLJLI.LIZ();
        } else {
            numLIZ = null;
        }
        this.h = getMySubscriptionsResponse;
        C21713119ra.LIZIZ.LJ("VipRefresherV1", new ALambdaS866S0100000_35(getMySubscriptionsResponse, 269));
        SubsInfo subsInfoLJJLIIIJLLLLLLLZ2 = this.h.LJJLIIIJLLLLLLLZ();
        if (subsInfoLJJLIIIJLLLLLLLZ2 == null) {
            subsInfoLJJLIIIJLLLLLLLZ2 = k.getValue();
        }
        C777450UUy c777450UUyLJJLIIIJLJLI2 = this.h.LJJLIIIJLJLI();
        if (c777450UUyLJJLIIIJLJLI2 != null) {
            numLIZ2 = c777450UUyLJJLIIIJLJLI2.LIZ();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("data_type", "subscription");
        jSONObject.put("data", FormatExtensionKtKt.toJSONObject(getMySubscriptionsResponse));
        EventCenter.enqueueEvent(new Event("mini_luna_vip_data_event", jCurrentTimeMillis, new DefaultXReadableMapImpl(jSONObject)));
        if (subsInfoLJJLIIIJLLLLLLLZ.isVip() != subsInfoLJJLIIIJLLLLLLLZ2.isVip()) {
            Iterator<InterfaceC2195121Aot> it = this.d.iterator();
            while (it.hasNext()) {
                it.next().cW(subsInfoLJJLIIIJLLLLLLLZ, subsInfoLJJLIIIJLLLLLLLZ2);
            }
            Iterator<InterfaceC2195121Aot> it2 = this.d.iterator();
            while (it2.hasNext()) {
                it2.next().HI0();
            }
            EventBusWrapper.post(new LunaAfterVipStatusChangedEvent());
        }
        if (!Intrinsics.areEqual(numLIZ, numLIZ2)) {
            Iterator<InterfaceC2195121Aot> it3 = this.d.iterator();
            while (it3.hasNext()) {
                it3.next().tZ0();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.miniluna.util.VipRefresher
    public final <T> T LJIIL(Function0<? extends T> function0, Function0<? extends T> function02) {
        Integer numLIZ;
        C777450UUy c777450UUyLJJLIIIJLJLI = this.h.LJJLIIIJLJLI();
        if (c777450UUyLJJLIIIJLJLI == null) {
            c777450UUyLJJLIIIJLJLI = LJIILLIIL();
        }
        if (c777450UUyLJJLIIIJLJLI.LIZ() != null && ((numLIZ = c777450UUyLJJLIIIJLJLI.LIZ()) == null || numLIZ.intValue() != 3)) {
            if (function0 != null) {
                return function0.invoke();
            }
            return null;
        }
        if (function02 != null) {
            return function02.invoke();
        }
        return null;
    }

    public final Disposable LJIJ(String str, String str2, final boolean z) {
        C2194861AoT c2194861AoT = LunaRepository.LIZ;
        Observable<GetMySubscriptionsResponse> observableDoOnNext = C2198121Atj.LIZ.commerceMeSubscription().doOnNext(new AConsumerS133S0100000_46((Function1) new ALambdaS160S1100000_35(this, str, 3), 92));
        Intrinsics.checkNotNullExpressionValue(observableDoOnNext, "doOnNext(...)");
        Observable<GetMySubscriptionsResponse> observableRetryWhen = observableDoOnNext.retryWhen(new C2201091AyW(3));
        Observable observableFromCallable = Observable.fromCallable(new ACallableS20S1100000_35(this, str, 0));
        Intrinsics.checkNotNullExpressionValue(observableFromCallable, "fromCallable(...)");
        Observable<GetMySubscriptionsResponse> observableOnErrorResumeNext = observableRetryWhen.onErrorResumeNext(RxJavaExtensionKt.LJ(observableFromCallable));
        Intrinsics.checkNotNullExpressionValue(observableOnErrorResumeNext, "onErrorResumeNext(...)");
        Disposable disposableSubscribe = RxExtKt.io2main(observableOnErrorResumeNext).doOnSubscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS111S0110000_46(z, this, 14), 92)).doFinally(new Action() { // from class: X.1ApP
            @Override // io.reactivex.functions.Action
            public final void run() {
                if (z) {
                    this.i = false;
                }
            }
        }).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS55S2100000_46(str, this, str2, 0), 92), new AConsumerS133S0100000_46((Function1) AFLambdaS383S0000000_25.get$arr$(443), 92));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }
}
