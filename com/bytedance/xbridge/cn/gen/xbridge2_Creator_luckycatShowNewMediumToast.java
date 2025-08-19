package com.bytedance.xbridge.cn.gen;

import X.AbstractC1126210fIu;
import android.os.Looper;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.ss.android.agilelogger.ALog;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes19.dex */
public class xbridge2_Creator_luckycatShowNewMediumToast {
    public static IDLXBridgeMethod create() {
        return new AbstractC1126210fIu() { // from class: X.0fIt
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                InterfaceC1126190fIs params = (InterfaceC1126190fIs) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                final ALambdaS856S0100000_25 aLambdaS856S0100000_25 = new ALambdaS856S0100000_25(params, 209);
                if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
                    ALog.i("luckycatShowNewMediumToast", "isMainThread=true");
                    aLambdaS856S0100000_25.invoke();
                } else {
                    ALog.i("luckycatShowNewMediumToast", "isMainThread=false");
                    Task.call(new Callable() { // from class: X.01na
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            aLambdaS856S0100000_25.invoke();
                            return Unit.INSTANCE;
                        }
                    }, Task.UI_THREAD_EXECUTOR);
                }
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1126220fIv.class)), null, 2, null);
            }
        };
    }
}
