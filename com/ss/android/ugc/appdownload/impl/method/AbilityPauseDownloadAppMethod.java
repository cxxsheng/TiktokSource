package com.ss.android.ugc.appdownload.impl.method;

import X.AbstractC530500KkX;
import X.InterfaceC530510KkY;
import X.InterfaceC530520KkZ;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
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
public final class AbilityPauseDownloadAppMethod extends AbstractC530500KkX implements StatefulMethod {
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(48));

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) throws NumberFormatException {
        Integer numValueOf;
        InterfaceC530520KkZ params = (InterfaceC530520KkZ) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        Downloader downloader = Downloader.getInstance((Context) this.d.getValue());
        try {
            int i = Integer.parseInt(params.getId());
            numValueOf = Integer.valueOf(downloader.getDownloadInfo(i).getStatus());
            try {
                downloader.pause(i);
            } catch (Exception e) {
                e = e;
                CatcherTrace.reportThrowable(e, "c.s.a.u.app5.im.met.abi12", "h", "java/lang/Exception", ProfileManager.VERSION);
                XBaseModel xBaseModelCreateModel = XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC530510KkY.class);
                ((InterfaceC530510KkY) xBaseModelCreateModel).setStatus(numValueOf);
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateModel, null, 2, null);
            }
        } catch (Exception e2) {
            e = e2;
            numValueOf = null;
        }
        XBaseModel xBaseModelCreateModel2 = XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC530510KkY.class);
        ((InterfaceC530510KkY) xBaseModelCreateModel2).setStatus(numValueOf);
        CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateModel2, null, 2, null);
    }
}
