package com.ss.android.ugc.aweme.hotspot.share.longimage.presenter;

import X.C20709215u3;
import X.C786970UnE;
import X.InterfaceC20708815tz;
import X.InterfaceC20708915u0;
import Y.AConsumerS129S0100000_42;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.hotspot.share.longimage.api.LongImageApi;
import com.ss.android.ugc.aweme.qrcode.api.QRCodeApi;
import com.ss.android.ugc.aweme.qrcode.model.QRCodeInfo;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiFunction;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS457S0000000_42;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class LongImageMixDataFetcher {
    public final InterfaceC20708915u0 LIZ;
    public final InterfaceC20708815tz LIZIZ;
    public Disposable LIZJ;

    public final void LIZ() {
        C20709215u3 c20709215u3 = LongImageApi.LIZ;
        String url = this.LIZ.getLongImageRequestUrl();
        HashMap mapLIZIZ = LIZIZ(this.LIZ.getLongImageRequestQuery());
        c20709215u3.getClass();
        Intrinsics.checkNotNullParameter(url, "url");
        Observable<String> longImageShareInfo = ((LongImageApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(LongImageApi.class)).getLongImageShareInfo(url, mapLIZIZ);
        Scheduler schedulerIo = Schedulers.io();
        Intrinsics.checkNotNullExpressionValue(schedulerIo, "io()");
        Observable<String> observableSubscribeOn = longImageShareInfo.subscribeOn(schedulerIo);
        Observable<QRCodeInfo> observableLIZLLL = QRCodeApi.LIZLLL(this.LIZ.getShareSchemaType().intValue(), this.LIZ.getShareId(), this.LIZ.getShareScene(), LIZIZ(this.LIZ.getQrCodeRequestParams()));
        Scheduler schedulerIo2 = Schedulers.io();
        Intrinsics.checkNotNullExpressionValue(schedulerIo2, "io()");
        Observable<QRCodeInfo> observableSubscribeOn2 = observableLIZLLL.subscribeOn(schedulerIo2);
        final AFLambdaS457S0000000_42 aFLambdaS457S0000000_42 = AFLambdaS457S0000000_42.get$arr$(19);
        this.LIZJ = Observable.zip(observableSubscribeOn, observableSubscribeOn2, new BiFunction(aFLambdaS457S0000000_42) { // from class: X.15u2
            public final /* synthetic */ Function2 LIZ;

            {
                Intrinsics.checkNotNullParameter(aFLambdaS457S0000000_42, "function");
                this.LIZ = aFLambdaS457S0000000_42;
            }

            @Override // io.reactivex.functions.BiFunction
            public final /* synthetic */ Object apply(Object obj, Object obj2) {
                return this.LIZ.invoke(obj, obj2);
            }
        }).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS129S0100000_42((Function1) new ALambdaS926S0100000_42(this, 236), 51), new AConsumerS129S0100000_42((Function1) new ALambdaS926S0100000_42(this, 237), 51));
    }

    public static HashMap LIZIZ(String str) {
        boolean z;
        Object objCreateFailure;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return new HashMap();
        }
        try {
            objCreateFailure = C786970UnE.LIZLLL(new JSONObject(str));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.hot.sha.lon4.pre.lon34", "gqma", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        HashMap map = (HashMap) objCreateFailure;
        if (map == null) {
            return new HashMap();
        }
        return map;
    }

    public LongImageMixDataFetcher(InterfaceC20708915u0 params, InterfaceC20708815tz callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = params;
        this.LIZIZ = callback;
    }
}
