package com.ss.android.ugc.tools.repository.internal.downloader;

import X.AbstractC1368560lbn;
import X.C1368590lbq;
import Y.AConsumerS116S0100000_29;
import Y.AFunctionS462S0100000_29;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.ALambdaS171S1100000_47;
import kotlin.jvm.internal.ALambdaS23S1100100_29;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* loaded from: classes24.dex */
public final class OkHttpSimpleDownloaderInternal extends AbstractC1368560lbn {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1440));

    @Override // X.AbstractC1368560lbn
    public final void LIZJ(C1368590lbq c1368590lbq, String url, String destFilePath) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(destFilePath, "destFilePath");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Request.Builder builder = new Request.Builder();
        builder.url(url);
        final Request requestBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(Single.create(new SingleOnSubscribe() { // from class: X.0XfU
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<ResponseBody> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                try {
                    Object value = this.LIZ.LIZ.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                    Response responseExecute = ((OkHttpClient) value).newCall(requestBuild).execute();
                    if (responseExecute.isSuccessful()) {
                        ResponseBody responseBodyBody = responseExecute.body();
                        if (responseBodyBody != null) {
                            it.onSuccess(responseBodyBody);
                            return;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("response body null, status code is: ");
                        sb.append(responseExecute.code());
                        it.onError(new Exception(StringBuilderCache.release(sb)));
                        return;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("status code error, status code is: ");
                    sb2.append(responseExecute.code());
                    it.onError(new Exception(StringBuilderCache.release(sb2)));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.t.rep.in.dow.OkHttpSimpleDownloaderInternal$executeDownload$d$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
                    it.onError(e);
                }
            }
        }).subscribeOn(Schedulers.io()).map(new AFunctionS462S0100000_29((Function1) new ALambdaS171S1100000_47(this, destFilePath, 2), 35)).subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS23S1100100_29(c1368590lbq, url, jCurrentTimeMillis, 2), 192), new AConsumerS116S0100000_29((Function1) new ALambdaS23S1100100_29(c1368590lbq, url, jCurrentTimeMillis, 3), 192)), "subscribe(...)");
    }
}
