package com.ss.android.ugc.aweme.user.password;

import X.C08C4;
import X.C0VMX;
import X.InterfaceC544290LGe;
import Y.AConsumerS106S0100000_19;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.sdk.account.api.call.AbsApiCall;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.sdk.account.api.response.CommonRequestResponse;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.ss.android.ugc.aweme.account.experiment.PassportErrorInterceptRefactorExp;
import com.ss.android.ugc.aweme.account.network.NetworkProxyAccount;
import com.ss.android.ugc.aweme.user.UserManager;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import io.reactivex.BackpressureStrategy;
import io.reactivex.Flowable;
import io.reactivex.FlowableEmitter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS477S0200000_4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import org.reactivestreams.Publisher;

/* loaded from: classes13.dex */
public final class UserPasswordSetStatusManager {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LIZIZ() {
        String str = UserManager.c;
        String strLIZJ = C0VMX.LIZ.LIZJ();
        Keva repo = Keva.getRepo("password_status");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLIZJ);
        sb.append("_password_set_status");
        return repo.getBoolean(StringBuilderCache.release(sb), false);
    }

    @JvmStatic
    public static final void LIZJ(boolean z) {
        String str = UserManager.c;
        String strLIZJ = C0VMX.LIZ.LIZJ();
        Keva repo = Keva.getRepo("password_status");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLIZJ);
        sb.append("_password_set_status");
        repo.storeBoolean(StringBuilderCache.release(sb), z);
    }

    @JvmStatic
    public static final void LIZ(C08C4 c08c4) {
        Flowable flowableLIZLLL;
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        if (PassportErrorInterceptRefactorExp.LIZ()) {
            flowableLIZLLL = Flowable.LJI(new InterfaceC544290LGe() { // from class: X.0V1d
                @Override // X.InterfaceC544290LGe
                public final void LIZ(final FlowableEmitter<String> emiter) {
                    Intrinsics.checkNotNullParameter(emiter, "emiter");
                    BDAccountDelegate.getCommonRequestProxy().LJI("/passport/password/has_set/", null, new AbsApiCall<CommonRequestResponse>() { // from class: X.0V1c
                        @Override // com.bytedance.sdk.account.api.call.AbsApiCall
                        public final void onResponse(BaseApiResponse baseApiResponse) {
                            if (baseApiResponse != null && baseApiResponse.result != null) {
                                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(baseApiResponse.result);
                                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                                emiter.onNext(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                                return;
                            }
                            emiter.onError(new Exception("response is null"));
                        }
                    });
                }
            }, BackpressureStrategy.BUFFER);
            Intrinsics.checkNotNullExpressionValue(flowableLIZLLL, "create(...)");
        } else {
            NetworkProxyAccount.LIZ.getClass();
            flowableLIZLLL = NetworkProxyAccount.LIZLLL("/passport/password/has_set/", null);
        }
        flowableLIZLLL.LJIILL(new Function() { // from class: X.0VME
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                final String response = (String) obj;
                Intrinsics.checkNotNullParameter(response, "response");
                return new Publisher() { // from class: X.0VMf
                    @Override // org.reactivestreams.Publisher
                    public final void subscribe(InterfaceC1631510sRu<? super C21065086y> interfaceC1631510sRu) {
                        interfaceC1631510sRu.onNext(GsonProtectorUtils.fromJson(GsonHolder.LIZIZ().getGson(), response, C21065086y.class));
                    }
                };
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS888S0100000_4(c08c4, 788), 226), new AConsumerS106S0100000_19((Function1) new ALambdaS477S0200000_4(c08c4, applicationContext, 124), 226));
    }
}
