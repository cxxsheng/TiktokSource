package com.bytedance.xbridge.cn.gen;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.lvideo.theater.method.CalculateColorMethod$handle$1;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import defpackage.u0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__BuildersKt;

/* loaded from: classes5.dex */
public class xbridge3_Creator_openPlatform_calculateColor {
    public static IDLXBridgeMethod create() {
        return new u0() { // from class: X.0KXq
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                InterfaceC523360KXr params = (InterfaceC523360KXr) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                try {
                    BuildersKt__BuildersKt.runBlocking$default(null, new CalculateColorMethod$handle$1((UrlModel) GsonProvider.CC.get().getGson().fromJson(params.getImgJsonStr(), UrlModel.class), callback, null), 1, null);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lv.th.met.cal14", "h", "java/lang/Exception", ProfileManager.VERSION);
                    callback.onFailure(-1, "算色失败", null);
                }
            }
        };
    }
}
