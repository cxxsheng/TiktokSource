package com.ss.android.ugc.aweme.qrcode.logic;

import Y.AConsumerS96S0100000_8;
import Y.AFunctionS442S0100000_8;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.qrcode.api.QRCodeApi;
import com.ss.android.ugc.aweme.qrcode.experiments.QrCodeConfigExperiments;
import com.ss.android.ugc.aweme.utils.RelationLog;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class MyQRImageDownloader {
    public final Observable<File> LIZ() {
        RelationLog.i("qr_log", "loadForCreateAigc");
        Observable<File> observableOnErrorReturn = QRCodeApi.LIZJ(AccountProxyService.userService().getCurUserId(), QrCodeConfigExperiments.LIZ().LIZIZ()).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).flatMap(new AFunctionS442S0100000_8(new ALambdaS892S0100000_8(this, 354), 4)).doOnNext(new AConsumerS96S0100000_8(AFLambdaS360S0000000_8.get$arr$(284), 26)).onErrorReturn(new AFunctionS442S0100000_8(AFLambdaS356S0000000_4.get$arr$(534), 4));
        Intrinsics.checkNotNullExpressionValue(observableOnErrorReturn, "onErrorReturn(...)");
        return observableOnErrorReturn;
    }
}
