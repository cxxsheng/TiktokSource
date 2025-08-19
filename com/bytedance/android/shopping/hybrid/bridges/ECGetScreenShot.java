package com.bytedance.android.shopping.hybrid.bridges;

import X.C325090Ci0;
import Y.AConsumerS95S0100000_7;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import com.bytedance.android.ec.host.api.im.IECSharePanelToShareImageService;
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.android.ec.sdk.ECSdk;
import io.reactivex.Single;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.Callable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class ECGetScreenShot extends ECBaseBridgeMethod {
    public final String a = "getScreenShot";

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
    public final String getName() {
        return this.a;
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
    public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        Disposable disposableSubscribe = Single.fromCallable(new Callable() { // from class: X.0DTK
            @Override // java.util.concurrent.Callable
            public final Object call() {
                IECSharePanelToShareImageService iECShareImageService;
                IECHostService iECHostService = (IECHostService) ECSdk.INSTANCE.getService(IECHostService.class);
                if (iECHostService != null && (iECShareImageService = iECHostService.getIECShareImageService()) != null) {
                    return iECShareImageService.captureScreenShot();
                }
                return null;
            }
        }).subscribeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) new ALambdaS891S0100000_7(iReturn, 386), 70), new AConsumerS95S0100000_7((Function1) new ALambdaS891S0100000_7(iReturn, 387), 70));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        C325090Ci0.LIZIZ(disposableSubscribe);
    }
}
