package com.ss.android.ugc.appdownload.impl.method;

import X.AbstractC521260KPp;
import X.InterfaceC521270KPq;
import X.InterfaceC521280KPr;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeResultModelArguments;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class AbilityCancelDownloadAppMethod extends AbstractC521260KPp implements StatefulMethod {
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(45));

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
        InterfaceC521270KPq params = (InterfaceC521270KPq) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        try {
            Downloader.getInstance((Context) this.d.getValue()).cancel(Integer.parseInt(params.getId()));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.app5.im.met.abi13", "h", "java/lang/Exception", ProfileManager.VERSION);
        }
        CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC521280KPr.class), null, 2, null);
    }
}
