package com.bytedance.xbridge.cn.gen;

import X.AbstractC21300718Hi;
import Y.ACallableS71S0300000_44;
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
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes40.dex */
public class xbridge3_Creator_x_createCalendarEvent {
    public static IDLXBridgeMethod create() {
        return new AbstractC21300718Hi() { // from class: X.18J2
            public final String d = "[XCreateCalendarEventMethod]";

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, final CompletionBlock callback) {
                boolean z;
                final C18J6 params = (C18J6) xBaseParamModel;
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
                boolean zBooleanValue = false;
                if (params.getIdentifier().length() == 0) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, -3, "identifier can not be empty.", null, 4, null);
                }
                if (!Intrinsics.areEqual((Object) params.getRepeatCount(), (Object) (-1)) && !Intrinsics.areEqual((Object) params.getRepeatInterval(), (Object) (-1)) && params.getRepeatFrequency().length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                XBaseRuntime xBaseRuntime = XBaseRuntime.INSTANCE;
                xBaseRuntime.getClass();
                if (XBaseRuntime.LJIJJLI != null) {
                    String title = params.getTitle();
                    String str = "";
                    if (title == null) {
                        title = "";
                    }
                    String notes = params.getNotes();
                    if (notes == null) {
                        notes = "";
                    }
                    long jLongValue = params.getStartDate().longValue();
                    long jLongValue2 = params.getEndDate().longValue();
                    Number alarmOffset = params.getAlarmOffset();
                    if (alarmOffset == null) {
                        alarmOffset = 0;
                    }
                    Integer numValueOf = Integer.valueOf(alarmOffset.intValue() / 60000);
                    String identifier = params.getIdentifier();
                    String url = params.getUrl();
                    if (url == null) {
                        url = "";
                    }
                    String location = params.getLocation();
                    if (location != null) {
                        str = location;
                    }
                    Boolean allDay = params.getAllDay();
                    if (allDay != null) {
                        zBooleanValue = allDay.booleanValue();
                    }
                    C21311918Lq c21311918Lq = new C21311918Lq(title, notes, jLongValue, jLongValue2, numValueOf, identifier, url, str, zBooleanValue, z, CollectionsKt__CollectionsKt.emptyList(), params.getRepeatFrequency(), Integer.valueOf(params.getRepeatInterval().intValue()), Integer.valueOf(params.getRepeatCount().intValue()));
                    IHostCalendarEventCallback iHostCalendarEventCallback = new IHostCalendarEventCallback() { // from class: X.18GS
                        @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostCalendarEventCallback
                        public final void onResult(boolean z2, int i, String msg) {
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            if (z2) {
                                callback.onSuccess((XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(C18GT.class)), "create calendar success!");
                            } else {
                                CompletionBlock.DefaultImpls.onFailure$default(callback, i, msg, null, 4, null);
                            }
                        }
                    };
                    HybridLogger.INSTANCE.i(this.d, "getCalendarDependInstance()?.insertOrUpdate...", null, null);
                    xBaseRuntime.getClass();
                    IHostCalendarDepend iHostCalendarDepend = XBaseRuntime.LJIJJLI;
                    if (iHostCalendarDepend == null) {
                        return;
                    }
                    iHostCalendarDepend.insertOrUpdate(bridgeContext, c21311918Lq, iHostCalendarEventCallback);
                    return;
                }
                String[] strArr = {"android.permission.READ_CALENDAR", "android.permission.WRITE_CALENDAR"};
                IHostPermissionDepend iHostPermissionDependLJ = C0KVJ.LJ(bridgeContext);
                if (iHostPermissionDependLJ == null) {
                    return;
                }
                if (iHostPermissionDependLJ.isPermissionAllGranted(ownerActivity, (String[]) Arrays.copyOf(strArr, 2))) {
                    Task.callInBackground(new ACallableS71S0300000_44(this, params, contentResolver, 1)).continueWith(new C18J7(contentResolver, params, this, callback), Task.UI_THREAD_EXECUTOR);
                    return;
                }
                Activity activity = XBridgeMethodHelper.INSTANCE.getActivity(ownerActivity);
                if (activity == null) {
                    return;
                }
                iHostPermissionDependLJ.requestPermission(activity, bridgeContext, this.a, (String[]) Arrays.copyOf(strArr, 2), new OnPermissionCallback() { // from class: X.18J5
                    @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.OnPermissionCallback
                    public final void onResult(boolean z2, Map<String, ? extends PermissionState> result) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        if (z2) {
                            C18J2 c18j2 = this;
                            C18J6 c18j6 = params;
                            CompletionBlock<C18GT> completionBlock = callback;
                            ContentResolver contentResolver2 = contentResolver;
                            Intrinsics.checkNotNullExpressionValue(contentResolver2, "contentResolver");
                            c18j2.getClass();
                            Task.callInBackground(new ACallableS71S0300000_44(c18j2, c18j6, contentResolver2, 1)).continueWith(new C18J7(contentResolver2, c18j6, c18j2, completionBlock), Task.UI_THREAD_EXECUTOR);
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
