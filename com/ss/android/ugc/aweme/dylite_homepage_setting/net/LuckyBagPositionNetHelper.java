package com.ss.android.ugc.aweme.dylite_homepage_setting.net;

import Y.AConsumerS109S0100000_22;
import com.GlobalProxyLancet;
import com.bytedance.android.dynamic.model.HTSLivePaidLiveContainer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS495S0200000_22;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class LuckyBagPositionNetHelper {
    public static final LuckyBagPositionApi LIZ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(AppContextManager.getApiHost().API_HOST_I_SNSSDK);
        LIZ = (LuckyBagPositionApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(StringBuilderCache.release(sb)).build().create(LuckyBagPositionApi.class);
    }

    public static Disposable LIZ(String enterFrom, String luckyBagLoc, Function0 onSuccess, final Function1 onFailed) throws JSONException {
        JsonObject jsonObject;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(luckyBagLoc, "luckyBagLoc");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailed, "onFailed");
        LuckyBagPositionApi luckyBagPositionApi = LIZ;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("enter_from", enterFrom);
        jSONObject.put("lucky_bag_loc", luckyBagLoc);
        try {
            jsonObject = (JsonObject) GsonHolder.LIZIZ().getGson().fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), JsonObject.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.dyl8.ne.luc48", "gerebo", "java/lang/Throwable", ProfileManager.VERSION);
            jsonObject = new JsonObject();
        }
        RequestBody requestBodyCreate = RequestBody.create(MediaType.parse("Content-Type, application/json"), jsonObject.toString());
        Intrinsics.checkNotNull(requestBodyCreate);
        Disposable disposableSubscribe = luckyBagPositionApi.doPost("/luckycat/aweme/v1/widget/set/lucky_bag_loc", requestBodyCreate).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS495S0200000_22(onSuccess, (Function0<HTSLivePaidLiveContainer>) onFailed, (Function1<? super Function1<? super HTSLivePaidLiveContainer, HTSLivePaidLiveContainer>, Unit>) 82), 135), new AConsumerS109S0100000_22((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.dylite_homepage_setting.net.LuckyBagPositionNetHelper$reportLuckBagData$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th2) {
                Function1<String, Unit> function1 = onFailed;
                String message = th2.getMessage();
                if (message == null) {
                    message = "";
                }
                function1.invoke(message);
                return Unit.INSTANCE;
            }
        }, 135));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }
}
