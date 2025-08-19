package com.ss.android.ugc.aweme.dylite_assistant.net;

import X.C1136690fZo;
import Y.AConsumerS110S0100000_23;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.dylite_assistant.ablity.XTTLogIdInterceptor;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS246S0300000_23;
import kotlin.jvm.internal.ALambdaS496S0200000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class DyliteAssistantNetHelper {
    public final AtomicBoolean LIZ = new AtomicBoolean(false);
    public final IDyliteAssistantApi LIZIZ;

    public DyliteAssistantNetHelper() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(AppContextManager.getApiHost().API_HOST_I_SNSSDK);
        this.LIZIZ = (IDyliteAssistantApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(StringBuilderCache.release(sb)).addInterceptor(new XTTLogIdInterceptor()).build().create(IDyliteAssistantApi.class);
    }

    public final Disposable LIZ(Function1<? super C1136690fZo, Unit> onSuccess, Function1<? super String, Unit> onFailed, String str) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailed, "onFailed");
        if (this.LIZ.get()) {
            ALog.i("DyliteAssistantNetHelper", "request is called, is requesting.");
            onFailed.invoke("It's requesting");
            return null;
        }
        XTTLogIdInterceptor.a = null;
        this.LIZ.set(true);
        return this.LIZIZ.doGet("/luckycat/aweme/v1/widget/lucky_bag_guide", str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS110S0100000_23((Function1) new ALambdaS246S0300000_23(this, (DyliteAssistantNetHelper) onSuccess, (Function1<? super C1136690fZo, Unit>) onFailed, (Function1<? super String, Unit>) 24), 52), new AConsumerS110S0100000_23((Function1) new ALambdaS496S0200000_23(this, (DyliteAssistantNetHelper) onFailed, (Function1<? super String, Unit>) 45), 52));
    }
}
