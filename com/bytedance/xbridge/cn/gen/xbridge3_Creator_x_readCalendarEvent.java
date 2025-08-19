package com.bytedance.xbridge.cn.gen;

import X.AbstractC21300618Hh;
import Y.ACallableS137S0200000_44;
import Y.AContinuationS688S0100000_44;
import android.app.Activity;
import android.content.ContentResolver;
import bolts.Task;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.sdk.xbridge.cn.XBridge;
import com.bytedance.sdk.xbridge.cn.calendar.model.CalendarErrorCode;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostCalendarDepend;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostPermissionDepend;
import com.bytedance.sdk.xbridge.cn.runtime.depend.OnPermissionCallback;
import com.bytedance.sdk.xbridge.cn.runtime.depend.PermissionState;
import com.bytedance.sdk.xbridge.cn.runtime.depend.XBaseRuntime;
import com.bytedance.sdk.xbridge.cn.utils.XBridgeMethodHelper;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes40.dex */
public class xbridge3_Creator_x_readCalendarEvent {
    public static IDLXBridgeMethod create() {
        return new AbstractC21300618Hh() { // from class: X.18J0
            public final String d = "[XReadCalendarEventMethod]";

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, final CompletionBlock callback) {
                C21311918Lq event;
                final C18GX params = (C18GX) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Activity ownerActivity = bridgeContext.getOwnerActivity();
                if (ownerActivity == null) {
                    XBridge.LIZ("try to obtain context, but got a null.");
                    CompletionBlock.DefaultImpls.onFailure$default(callback, CalendarErrorCode.Failed.getValue(), "try to obtain context, but got a null.", null, 4, null);
                    return;
                }
                int iIntValue = 0;
                if (params.getIdentifier().length() == 0) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, -3, "identifier can not be empty.", null, 4, null);
                }
                final ContentResolver contentResolver = ownerActivity.getContentResolver();
                if (contentResolver == null) {
                    XBridge.LIZ("try to obtain contentResolver, but got a null");
                    CompletionBlock.DefaultImpls.onFailure$default(callback, CalendarErrorCode.Failed.getValue(), "try to obtain contentResolver, but got a null", null, 4, null);
                    return;
                }
                XBaseRuntime xBaseRuntime = XBaseRuntime.INSTANCE;
                xBaseRuntime.getClass();
                if (XBaseRuntime.LJIJJLI != null) {
                    xBaseRuntime.getClass();
                    IHostCalendarDepend iHostCalendarDepend = XBaseRuntime.LJIJJLI;
                    if (iHostCalendarDepend != null) {
                        event = iHostCalendarDepend.readEvent(bridgeContext, params.getIdentifier());
                    } else {
                        event = null;
                    }
                    HybridLogger.INSTANCE.i(this.d, "getCalendarDependInstance()?.readEvent...", null, null);
                    if (event != null) {
                        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC21300818Hj.class));
                        InterfaceC21300818Hj interfaceC21300818Hj = (InterfaceC21300818Hj) xBaseModelCreateXModel;
                        Integer num = event.LJ;
                        if (num != null) {
                            iIntValue = num.intValue();
                        }
                        interfaceC21300818Hj.setAlarmOffset(Integer.valueOf(iIntValue * 60000));
                        interfaceC21300818Hj.setStartDate(Long.valueOf(event.LIZJ));
                        interfaceC21300818Hj.setEndDate(Long.valueOf(event.LIZLLL));
                        interfaceC21300818Hj.setTitle(event.LIZ);
                        interfaceC21300818Hj.setNotes(event.LIZIZ);
                        interfaceC21300818Hj.setLocation(event.LJII);
                        interfaceC21300818Hj.setUrl(event.LJI);
                        callback.onSuccess((XBaseResultModel) xBaseModelCreateXModel, "read success");
                        return;
                    }
                    CompletionBlock.DefaultImpls.onFailure$default(callback, CalendarErrorCode.NotFound.getValue(), "read calendar but got a null.", null, 4, null);
                    return;
                }
                IHostPermissionDepend iHostPermissionDependLJ = C0KVJ.LJ(bridgeContext);
                if (iHostPermissionDependLJ == null) {
                    return;
                }
                if (iHostPermissionDependLJ.isPermissionAllGranted(ownerActivity, "android.permission.READ_CALENDAR")) {
                    Task.callInBackground(new ACallableS137S0200000_44(params, contentResolver, 14)).continueWith(new AContinuationS688S0100000_44(callback, 10), Task.UI_THREAD_EXECUTOR);
                    return;
                }
                Activity activity = XBridgeMethodHelper.INSTANCE.getActivity(ownerActivity);
                if (activity == null) {
                    return;
                }
                iHostPermissionDependLJ.requestPermission(activity, bridgeContext, this.a, new String[]{"android.permission.READ_CALENDAR"}, new OnPermissionCallback() { // from class: X.18J4
                    @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.OnPermissionCallback
                    public final void onResult(boolean z, Map<String, ? extends PermissionState> result) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        if (z) {
                            C18J0 c18j0 = this.LIZ;
                            C18GX c18gx = params;
                            CompletionBlock<InterfaceC21300818Hj> completionBlock = callback;
                            ContentResolver contentResolver2 = contentResolver;
                            Intrinsics.checkNotNullExpressionValue(contentResolver2, "contentResolver");
                            c18j0.getClass();
                            Task.callInBackground(new ACallableS137S0200000_44(c18gx, contentResolver2, 14)).continueWith(new AContinuationS688S0100000_44(completionBlock, 10), Task.UI_THREAD_EXECUTOR);
                            return;
                        }
                        Iterator<T> it = result.values().iterator();
                        while (it.hasNext()) {
                            if (it.next() == PermissionState.REJECTED) {
                                XBridge.LIZ("user rejected permission");
                                CompletionBlock.DefaultImpls.onFailure$default(callback, CalendarErrorCode.UserRejected.getValue(), "user rejected permission", null, 4, null);
                                return;
                            }
                        }
                        XBridge.LIZ("user denied permission");
                        CompletionBlock.DefaultImpls.onFailure$default(callback, CalendarErrorCode.UserDenied.getValue(), "user denied permission", null, 4, null);
                    }
                });
            }
        };
    }
}
