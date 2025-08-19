package com.bytedance.xbridge.cn.gen;

import X.AbstractC1120610f9s;
import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.ug.expore.widget.TaskPageWidgetServiceImpl;
import com.bytedance.common.utility.DeviceUtils;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.ITaskPageWidgetService;
import com.example.ug.explore.api.widget.utils.AppWidgetUtils;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.experiment.OthersSupportTaskPageWidgetPinExp;
import com.ss.android.ugc.aweme.experiment.TaskPageHonorWidgetPinEnable;
import com.ss.android.ugc.aweme.experiment.TaskPageMiuiWidgetPinEnable;
import com.ss.android.ugc.aweme.experiment.TaskPageVivoWidgetPinEnable;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes19.dex */
public class xbridge2_Creator_luckycatShowWidgetGuide {
    public static IDLXBridgeMethod create() {
        return new AbstractC1120610f9s() { // from class: X.0f9i
            public static AppWidgetKey LIZJ(String str) {
                AppWidgetKey appWidgetKey = AppWidgetKey.TASK_PAGE_APP_WIDGET_11;
                if (!Intrinsics.areEqual(str, appWidgetKey.getValue())) {
                    AppWidgetKey appWidgetKey2 = AppWidgetKey.TASK_PAGE_APP_WIDGET_41;
                    if (!Intrinsics.areEqual(str, appWidgetKey2.getValue())) {
                        return AppWidgetKey.TASK_PAGE_APP_WIDGET;
                    }
                    return appWidgetKey2;
                }
                return appWidgetKey;
            }

            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
                InterfaceC1120520f9j params = (InterfaceC1120520f9j) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                String widgetName = params.getWidgetName();
                String triggerEnterFrom = params.getTriggerEnterFrom();
                String str = "";
                if (triggerEnterFrom == null) {
                    triggerEnterFrom = "";
                }
                String eventEnterFrom = params.getEventEnterFrom();
                if (eventEnterFrom != null) {
                    str = eventEnterFrom;
                }
                ITaskPageWidgetService iTaskPageWidgetServiceLJFF = TaskPageWidgetServiceImpl.LJFF();
                if (iTaskPageWidgetServiceLJFF != null) {
                    iTaskPageWidgetServiceLJFF.LIZLLL(str);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("LuckycatShowWidgetGuideMethod is called, widgetName = ");
                sb.append(widgetName);
                sb.append(", triggerEnterFrom = ");
                sb.append(triggerEnterFrom);
                sb.append(", eventEnterFrom = ");
                sb.append(str);
                ALog.i("LuckycatShowWidgetGuideMethod", StringBuilderCache.release(sb));
                if ((!DeviceUtils.isEmui() || Build.VERSION.SDK_INT < 26) && (!DeviceUtils.isOppo() || Build.VERSION.SDK_INT < 29)) {
                    String str2 = Build.BRAND;
                    if (!StringsKt__StringsJVMKt.equals(str2, "honor", true) || Build.VERSION.SDK_INT < 26 || !((Boolean) TaskPageHonorWidgetPinEnable.LIZ.getValue()).booleanValue()) {
                        if (DeviceUtils.isMiui() && AppWidgetUtils.LIZ.getRomStatus().isSupportPinWidget(AppWidgetKey.TASK_PAGE_MIUI_WIDGET) && ((Boolean) TaskPageMiuiWidgetPinEnable.LIZ.getValue()).booleanValue()) {
                            LIZLLL(callback, AppWidgetKey.TASK_PAGE_MIUI_WIDGET, triggerEnterFrom, str);
                            return;
                        }
                        if (((Boolean) OthersSupportTaskPageWidgetPinExp.LIZ.getValue()).booleanValue() && ((DeviceUtils.isMeizu() && Build.VERSION.SDK_INT >= 33) || (((Intrinsics.areEqual(str2, "ONEPLUS") || Intrinsics.areEqual(str2, "OnePlus")) && Build.VERSION.SDK_INT >= 27) || ((DeviceUtils.isSamsung() && Build.VERSION.SDK_INT >= 28) || (Intrinsics.areEqual(str2, "realme") && Build.VERSION.SDK_INT >= 29))))) {
                            LIZLLL(callback, LIZJ(widgetName), triggerEnterFrom, str);
                            return;
                        }
                        if (DeviceUtils.isVivo() && ((Boolean) TaskPageVivoWidgetPinEnable.LIZ.getValue()).booleanValue() && AppWidgetUtils.LIZ.getRomStatus().isSupportPinWidget(AppWidgetKey.TASK_PAGE_APP_WIDGET)) {
                            LIZLLL(callback, AppWidgetKey.TASK_PAGE_APP_WIDGET, triggerEnterFrom, str);
                            return;
                        } else {
                            ALog.i("LuckycatShowWidgetGuideMethod", "LuckycatShowWidgetGuideMethod is called, the result is failed.");
                            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, null, null, 6, null);
                            return;
                        }
                    }
                }
                LIZLLL(callback, LIZJ(widgetName), triggerEnterFrom, str);
            }

            public static void LIZLLL(final CompletionBlock completionBlock, AppWidgetKey appWidgetKey, String str, String str2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("LuckycatShowWidgetGuideMethod is called, widgetKey = ");
                sb.append(appWidgetKey.getValue());
                ALog.i("LuckycatShowWidgetGuideMethod", StringBuilderCache.release(sb));
                Activity validTopActivity = ActivityStack.getValidTopActivity();
                if (!(validTopActivity instanceof FragmentActivity)) {
                    CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 0, null, null, 6, null);
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putString("show_from", "task_page");
                bundle.putString("trigger_enter_from", str);
                bundle.putString("event_enter_from", str2);
                C464620I3t.LIZIZ(validTopActivity, appWidgetKey, bundle, new InterfaceC464650I3w() { // from class: X.0f9p
                    @Override // X.InterfaceC464650I3w
                    public final void onDismiss() {
                    }

                    @Override // X.InterfaceC464650I3w
                    public final void onFailed() {
                        CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 0, null, null, 6, null);
                    }

                    @Override // X.InterfaceC464650I3w
                    public final void onSuccess() {
                        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1120650f9w.class)), null, 2, null);
                    }
                });
            }
        };
    }
}
