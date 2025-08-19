package com.ss.android.ugc.aweme.discover.ui.search.jsbridge;

import X.AbstractC1506330pC0;
import X.InterfaceC537170KvI;
import Y.AConsumerS113S0100000_26;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.api.VSProfileProgramApi;
import com.ss.android.ugc.aweme.discover.model.ShowLatestWatchResponse;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class GetLastVsVideoId extends AbstractC1506330pC0 {
    public final String a;
    public Disposable b;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetLastVsVideoId(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "getLastVsVideoId";
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        super.handle(params, iReturn);
        try {
            String strOptString = params.optString("uid");
            String strOptString2 = params.optString("sec_uid");
            VSProfileProgramApi.LIZ.getClass();
            VSProfileProgramApi vSProfileProgramApi = VSProfileProgramApi.Companion.LIZIZ;
            Intrinsics.checkNotNull(strOptString);
            Observable<ShowLatestWatchResponse> observableQueryWatchInfo = vSProfileProgramApi.queryWatchInfo(strOptString, strOptString2);
            Intrinsics.checkNotNullParameter(observableQueryWatchInfo, "<this>");
            Observable<ShowLatestWatchResponse> observableObserveOn = observableQueryWatchInfo.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
            Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
            this.b = observableObserveOn.subscribe(new AConsumerS113S0100000_26(new ALambdaS910S0100000_26(iReturn, 98), 8), new AConsumerS113S0100000_26(new ALambdaS910S0100000_26(iReturn, 99), 8));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea.j.get36", "h", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            iReturn.onFailed(0, "Request failed");
        }
    }
}
