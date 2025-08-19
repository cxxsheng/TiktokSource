package com.bytedance.xbridge.cn.gen;

import X.AbstractC1193910h46;
import Y.AConsumerS113S0100000_26;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.api.VSProfileProgramApi;
import com.ss.android.ugc.aweme.discover.model.ShowLatestWatchResponse;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class xbridge2_Creator_getLastVsVideoId {
    public static IDLXBridgeMethod create() {
        return new AbstractC1193910h46() { // from class: X.0h43
            public Disposable d;

            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                String sec_uid;
                InterfaceC1193890h44 params = (InterfaceC1193890h44) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                try {
                    String uid = params.getUid();
                    if (uid != null && (sec_uid = params.getSec_uid()) != null) {
                        VSProfileProgramApi.LIZ.getClass();
                        Observable<ShowLatestWatchResponse> observableQueryWatchInfo = VSProfileProgramApi.Companion.LIZIZ.queryWatchInfo(uid, sec_uid);
                        Intrinsics.checkNotNullParameter(observableQueryWatchInfo, "<this>");
                        Observable<ShowLatestWatchResponse> observableObserveOn = observableQueryWatchInfo.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
                        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
                        this.d = observableObserveOn.subscribe(new AConsumerS113S0100000_26(new ALambdaS910S0100000_26(callback, (CompletionBlock<InterfaceC1193930h48>) 101), 12), new AConsumerS113S0100000_26(new ALambdaS910S0100000_26(callback, (CompletionBlock<InterfaceC1193930h48>) 102), 12));
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea.j.xb.id.xge7", "h", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "Request failed", null, 4, null);
                }
            }
        };
    }
}
