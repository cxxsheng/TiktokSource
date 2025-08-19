package com.bytedance.xbridge.cn.gen;

import X.C0KBJ;
import android.app.Activity;
import com.bytedance.ies.xbridge.event.AppEvent;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostUserDepend;
import com.bytedance.sdk.xbridge.cn.runtime.depend.XBaseRuntime;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class xbridge3_Creator_x_logout {
    public static IDLXBridgeMethod create() {
        return new C0KBJ() { // from class: X.0KBL
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, final CompletionBlock callback) {
                C0KAC params = (C0KAC) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Activity ownerActivity = bridgeContext.getOwnerActivity();
                if (ownerActivity == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "context can not convert to activity", null, 4, null);
                    return;
                }
                XBaseRuntime.INSTANCE.getClass();
                IHostUserDepend iHostUserDepend = XBaseRuntime.LJIIIIZZ;
                if (iHostUserDepend != null) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Map<String, Object> context = params.getContext();
                    if (context != null) {
                        Iterator<Map.Entry<String, Object>> it = context.entrySet().iterator();
                        while (it.hasNext()) {
                            String key = it.next().getKey();
                            linkedHashMap.put(key, String.valueOf(context.get(key)));
                        }
                    }
                    iHostUserDepend.logout(ownerActivity, new IHostUserDepend.ILogoutStatusCallback() { // from class: X.0KJg
                        @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostUserDepend.ILogoutStatusCallback
                        public final void onFail() {
                            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "x.logout fail", null, 4, null);
                        }

                        @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostUserDepend.ILogoutStatusCallback
                        public final void onSuccess() {
                            AppEvent appEvent = AppEvent.LoginStatusChange;
                            if (appEvent.isActive()) {
                                EventCenter.enqueueEvent(new Event(appEvent.getEventName(), System.currentTimeMillis(), new DefaultXReadableMapImpl(new JSONObject(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("isLogin", Boolean.FALSE))))));
                            }
                            CompletionBlock<C0KBK> completionBlock = callback;
                            XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(C0KBK.class));
                            ((C0KBK) xBaseModelCreateXModel).setStatus("loggedOut");
                            CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                        }
                    }, linkedHashMap);
                    if (Unit.INSTANCE != null) {
                        return;
                    }
                }
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "hostUserDepend is null", null, 4, null);
            }
        };
    }
}
