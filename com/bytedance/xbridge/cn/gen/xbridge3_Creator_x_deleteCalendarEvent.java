package com.bytedance.xbridge.cn.gen;

import X.C18GW;
import Y.ACallableS137S0200000_44;
import Y.AContinuationS321S0200000_44;
import android.app.Activity;
import android.content.ContentResolver;
import bolts.Task;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.sdk.xbridge.cn.XBridge;
import com.bytedance.sdk.xbridge.cn.calendar.model.CalendarErrorCode;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostCalendarDepend;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostCalendarEventCallback;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostPermissionDepend;
import com.bytedance.sdk.xbridge.cn.runtime.depend.OnPermissionCallback;
import com.bytedance.sdk.xbridge.cn.runtime.depend.PermissionState;
import com.bytedance.sdk.xbridge.cn.runtime.depend.XBaseRuntime;
import com.bytedance.sdk.xbridge.cn.utils.XBridgeMethodHelper;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes40.dex */
public class xbridge3_Creator_x_deleteCalendarEvent {
    public static IDLXBridgeMethod create() {
        return new C18GW() { // from class: X.18J1
            public final String d = "[XDeleteCalendarEventMethod]";

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, final CompletionBlock callback) {
                final C18GV params = (C18GV) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Activity ownerActivity = bridgeContext.getOwnerActivity();
                if (ownerActivity == null) {
                    XBridge.LIZ("try to obtain context, but got a null.");
                    CompletionBlock.DefaultImpls.onFailure$default(callback, CalendarErrorCode.Failed.getValue(), "try to obtain context, but got a null.", null, 4, null);
                    return;
                }
                final ContentResolver contentResolver = ownerActivity.getContentResolver();
                if (contentResolver == null) {
                    XBridge.LIZ("try to obtain contentResolver, but got a null");
                    CompletionBlock.DefaultImpls.onFailure$default(callback, CalendarErrorCode.Failed.getValue(), "try to obtain contentResolver, but got a null", null, 4, null);
                    return;
                }
                if (params.getIdentifier().length() == 0) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, -3, "identifier can not be empty.", null, 4, null);
                }
                XBaseRuntime xBaseRuntime = XBaseRuntime.INSTANCE;
                xBaseRuntime.getClass();
                if (XBaseRuntime.LJIJJLI != null) {
                    HybridLogger.INSTANCE.i(this.d, "getCalendarDependInstance()?.deleteEvent...", null, null);
                    xBaseRuntime.getClass();
                    IHostCalendarDepend iHostCalendarDepend = XBaseRuntime.LJIJJLI;
                    if (iHostCalendarDepend == null) {
                        return;
                    }
                    iHostCalendarDepend.deleteEvent(bridgeContext, params.getIdentifier(), new IHostCalendarEventCallback() { // from class: X.18GP
                        @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostCalendarEventCallback
                        public final void onResult(boolean z, int i, String msg) {
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            if (z) {
                                callback.onSuccess((XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(C18GQ.class)), "delete Success");
                            } else {
                                CompletionBlock.DefaultImpls.onFailure$default(callback, i, msg, null, 4, null);
                            }
                        }
                    });
                    return;
                }
                String[] strArr = {"android.permission.READ_CALENDAR", "android.permission.WRITE_CALENDAR"};
                IHostPermissionDepend iHostPermissionDependLJ = C0KVJ.LJ(bridgeContext);
                if (iHostPermissionDependLJ == null) {
                    return;
                }
                if (iHostPermissionDependLJ.isPermissionAllGranted(ownerActivity, (String[]) Arrays.copyOf(strArr, 2))) {
                    Task.callInBackground(new ACallableS137S0200000_44(params, contentResolver, 13)).continueWith(new AContinuationS321S0200000_44(callback, params, 3), Task.UI_THREAD_EXECUTOR);
                    return;
                }
                Activity activity = XBridgeMethodHelper.INSTANCE.getActivity(ownerActivity);
                if (activity == null) {
                    return;
                }
                iHostPermissionDependLJ.requestPermission(activity, bridgeContext, this.a, (String[]) Arrays.copyOf(strArr, 2), new OnPermissionCallback() { // from class: X.18J3
                    @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.OnPermissionCallback
                    public final void onResult(boolean z, Map<String, ? extends PermissionState> result) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        if (z) {
                            C18J1 c18j1 = this.LIZ;
                            C18GV c18gv = params;
                            CompletionBlock<C18GQ> completionBlock = callback;
                            ContentResolver contentResolver2 = contentResolver;
                            Intrinsics.checkNotNullExpressionValue(contentResolver2, "contentResolver");
                            c18j1.getClass();
                            Task.callInBackground(new ACallableS137S0200000_44(c18gv, contentResolver2, 13)).continueWith(new AContinuationS321S0200000_44(completionBlock, c18gv, 3), Task.UI_THREAD_EXECUTOR);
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
