package com.ss.android.ugc.aweme.im.sdk.utils;

import X.C03WD;
import X.C20587115aM;
import X.C21439918oc;
import X.InterfaceC20587015aL;
import Y.AConsumerS129S0100000_42;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.im.compatible.CommonNetApiUtil;
import com.ss.android.ugc.aweme.im.service.model.CreatorAudioAuthResponse;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class CreatorFeedbackRequestHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static Disposable LIZ(C21439918oc callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Observable<CreatorAudioAuthResponse> creatorAudioSubmitToken = CommonNetApiUtil.LIZ.getCreatorAudioSubmitToken();
        Intrinsics.checkNotNullExpressionValue(creatorAudioSubmitToken, "getCreatorAudioSubmitToken(...)");
        return C03WD.LIZ(creatorAudioSubmitToken).subscribe(new AConsumerS129S0100000_42((Function1) new ALambdaS926S0100000_42(callback, (InterfaceC20587015aL<CreatorAudioAuthResponse>) 283), 60), new AConsumerS129S0100000_42((Function1) new ALambdaS926S0100000_42(callback, (InterfaceC20587015aL<CreatorAudioAuthResponse>) 284), 60));
    }

    public static Disposable LIZIZ(C20587115aM callBack) {
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        return CommonNetApiUtil.LIZ.getFansDiggInfo().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS129S0100000_42((Function1) new ALambdaS926S0100000_42(callBack, (InterfaceC20587015aL<CreatorAudioAuthResponse>) 285), 60), new AConsumerS129S0100000_42((Function1) new ALambdaS926S0100000_42(callBack, (InterfaceC20587015aL<CreatorAudioAuthResponse>) 286), 60));
    }

    public static Disposable LIZJ(int i, String str, String str2, InterfaceC20587015aL callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str != null) {
            linkedHashMap.put("text", str);
        }
        if (str2 != null) {
            linkedHashMap.put("audio_id", str2);
        }
        Observable<BaseResponse> observableSendCreatorFeedbackMessage = CommonNetApiUtil.LIZ.sendCreatorFeedbackMessage(i, linkedHashMap);
        Intrinsics.checkNotNullExpressionValue(observableSendCreatorFeedbackMessage, "sendCreatorFeedbackMessage(...)");
        return C03WD.LIZ(observableSendCreatorFeedbackMessage).subscribe(new AConsumerS129S0100000_42((Function1) new ALambdaS926S0100000_42(callback, (InterfaceC20587015aL<CreatorAudioAuthResponse>) 287), 60), new AConsumerS129S0100000_42((Function1) new ALambdaS926S0100000_42(callback, (InterfaceC20587015aL<CreatorAudioAuthResponse>) 288), 60));
    }
}
