package com.bytedance.xbridge.cn.gen;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.payment.feedrefresh.preload.EntBillPreloadViewModel;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import defpackage.q;
import java.util.LinkedHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class xbridge3_Creator_getPreBuyPanelData {
    public static IDLXBridgeMethod create() {
        return new q() { // from class: X.01ue
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                Object objCreateFailure;
                Activity ownerActivity;
                FragmentActivity fragmentActivity;
                JSONObject jSONObject;
                InterfaceC526301uc params = (InterfaceC526301uc) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                try {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("handle, params: ");
                    sb.append(params.toJSON());
                    ALog.i("GetPreBuyPanelDataMethod", StringBuilderCache.release(sb));
                    ownerActivity = bridgeContext.getOwnerActivity();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pay.js.id.get52", "h", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if ((ownerActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) ownerActivity) != null) {
                    Object obj = ((EntBillPreloadViewModel) ViewModelProviders.of(fragmentActivity).get(EntBillPreloadViewModel.class)).Zk1(params.getPreDataId()).get("bill_page_precache_data");
                    if (obj == null || (jSONObject = FormatExtensionKtKt.toJSONObject(obj)) == null) {
                        jSONObject = new JSONObject();
                    }
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("buy_panel");
                    if (jSONObjectOptJSONObject == null) {
                        jSONObjectOptJSONObject = new JSONObject();
                    }
                    if (jSONObjectOptJSONObject.length() == 0) {
                        ALog.e("GetPreBuyPanelDataMethod", "handle, buy_panel is empty");
                        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC526201ub.class));
                        ((InterfaceC526201ub) xBaseModelCreateXModel).setRes(null);
                        callback.onSuccess((XBaseResultModel) xBaseModelCreateXModel, "buy_panel data is empty");
                    } else {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("buy_panel", jSONObjectOptJSONObject);
                        XBaseModel xBaseModelCreateXModel2 = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC526201ub.class));
                        ((InterfaceC526201ub) xBaseModelCreateXModel2).setRes(linkedHashMap);
                        CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel2, null, 2, null);
                        ALog.i("GetPreBuyPanelDataMethod", "handle, buildEntBillInitialDataWithEntPreloadKey success");
                    }
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        XBaseModel xBaseModelCreateXModel3 = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC526201ub.class));
                        ((InterfaceC526201ub) xBaseModelCreateXModel3).setRes(null);
                        XBaseResultModel xBaseResultModel = (XBaseResultModel) xBaseModelCreateXModel3;
                        String message = thM1869exceptionOrNullimpl.getMessage();
                        if (message == null) {
                            message = "";
                        }
                        callback.onSuccess(xBaseResultModel, message);
                        return;
                    }
                    return;
                }
                ALog.e("GetPreBuyPanelDataMethod", "handle, activity is null");
                XBaseModel xBaseModelCreateXModel4 = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC526201ub.class));
                ((InterfaceC526201ub) xBaseModelCreateXModel4).setRes(null);
                callback.onSuccess((XBaseResultModel) xBaseModelCreateXModel4, "activity is null");
            }
        };
    }
}
