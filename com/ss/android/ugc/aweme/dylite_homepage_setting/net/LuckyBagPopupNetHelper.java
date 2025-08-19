package com.ss.android.ugc.aweme.dylite_homepage_setting.net;

import Y.AConsumerS109S0100000_22;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS495S0200000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LuckyBagPopupNetHelper {
    public static final LuckyBagPopupApi LIZ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(AppContextManager.getApiHost().API_HOST_I_SNSSDK);
        LIZ = (LuckyBagPopupApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(StringBuilderCache.release(sb)).build().create(LuckyBagPopupApi.class);
    }

    public static Disposable LIZ(String luckyBagLoc, Function1 onSuccess, final Function1 onFailed) {
        Intrinsics.checkNotNullParameter(luckyBagLoc, "luckyBagLoc");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailed, "onFailed");
        LuckyBagPopupApi luckyBagPopupApi = LIZ;
        String str = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.dylite_homepage_setting.net.LuckyBagPopupNetHelper$getRequestTag$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 0;
            }
        }).second;
        if (str == null) {
            str = "";
        }
        Disposable disposableSubscribe = luckyBagPopupApi.doGet("/luckycat/aweme/v1/widget/lucky_bag_popup", luckyBagLoc, str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS495S0200000_22(onSuccess, (Function1<Object, Unit>) onFailed, (Function1<Object, Unit>) 81), 134), new AConsumerS109S0100000_22((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.dylite_homepage_setting.net.LuckyBagPopupNetHelper$requestLuckyBagPopup$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                Function1<String, Unit> function1 = onFailed;
                String message = th.getMessage();
                if (message == null) {
                    message = "";
                }
                function1.invoke(message);
                return Unit.INSTANCE;
            }
        }, 134));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }
}
