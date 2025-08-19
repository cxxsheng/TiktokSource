package com.bytedance.xbridge.cn.gen;

import X.C020Z;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.discover.viewmodel.SearchKeyboardViewModel;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes.dex */
public class xbridge3_Creator_skipAutoShowKeyboardOnce {
    public static IDLXBridgeMethod create() {
        return new C020Z() { // from class: X.020d
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                InterfaceC5597020a params = (InterfaceC5597020a) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                try {
                    Activity ownerActivity = bridgeContext.getOwnerActivity();
                    if (ownerActivity != null) {
                        C788130Up6.LIZ.getClass();
                        InterfaceC1163310gGk interfaceC1163310gGk = (InterfaceC1163310gGk) C788130Up6.LJFF(InterfaceC1163310gGk.class, (FragmentActivity) ownerActivity);
                        if (interfaceC1163310gGk != null) {
                            interfaceC1163310gGk.E60(params.getScene());
                        } else {
                            ((SearchKeyboardViewModel) ViewModelProviders.of((FragmentActivity) ownerActivity).get(SearchKeyboardViewModel.class)).Yk1().setValue(Boolean.TRUE);
                        }
                        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC5599020c.class));
                        InterfaceC5599020c interfaceC5599020c = (InterfaceC5599020c) xBaseModelCreateXModel;
                        interfaceC5599020c.setCode(1);
                        interfaceC5599020c.setMsg("success");
                        CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea.j.xb.id.xsk", "h", "java/lang/Exception", ProfileManager.VERSION);
                    C1166420gLl.LIZ(e, "XSkipAutoShowKeyboardOnceMethodIDL");
                    String message = e.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, message, null, 4, null);
                }
            }
        };
    }
}
