package com.ss.android.ugc.aweme.marketing.impl;

import X.C02AO;
import X.C1113120exn;
import X.C183200gN;
import X.C8265034q;
import X.RunnableC1292760jdX;
import android.content.Context;
import android.net.Uri;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopAppManager;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commerce.sdk.mall.service.ECMallWidgetBootService;
import com.ss.android.ugc.aweme.commerce.service.mall.IECMallWidgetBootService;
import com.ss.android.ugc.aweme.marketing.api.IECWidgetService;
import com.ss.android.ugc.aweme.marketing.impl.extension.Extensions;
import com.ss.android.ugc.aweme.marketing.impl.monitor.ECWidgetComponent;
import com.ss.android.ugc.aweme.tetris.BaseComponentGroup;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.ExecutorService;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes19.dex */
public final class ECWidgetServiceImpl implements IECWidgetService {
    public static volatile ECWidgetServiceImpl LIZ;

    public static ECWidgetServiceImpl LJI() {
        if (LIZ == null) {
            synchronized (ECWidgetServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new ECWidgetServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.marketing.api.IECWidgetService
    public final boolean LIZIZ() {
        return DebugUtils.LIZ();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.034q] */
    @Override // com.ss.android.ugc.aweme.marketing.api.IECWidgetService
    public final C8265034q LIZLLL() {
        return new BaseComponentGroup<ViewModel>() { // from class: X.034q
            @Override // com.ss.android.ugc.aweme.tetris.BaseComponentGroup
            public final String LIZLLL() {
                return "ECWidgetComponentGroup";
            }

            @Override // com.ss.android.ugc.aweme.tetris.BaseComponentGroup
            @Deprecated(message = "存在重构实验，新增component需要在该方法add，也要实现IBaseComponentFactory")
            public final void LIZJ() {
                LIZ(new ECWidgetComponent());
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.marketing.api.IECWidgetService
    public final void init() {
        EventCenter.registerJsEventSubscriber("applyECWidgetCoinTaskEvent", new JsEventSubscriber() { // from class: X.0evX
            /* JADX WARN: Removed duplicated region for block: B:14:0x003c A[PHI: r5
              0x003c: PHI (r5v3 java.lang.String) = (r5v0 java.lang.String), (r5v4 java.lang.String) binds: [B:13:0x003a, B:11:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:16:0x0044 A[PHI: r5
              0x0044: PHI (r5v2 java.lang.String) = (r5v0 java.lang.String), (r5v3 java.lang.String) binds: [B:13:0x003a, B:15:0x0042] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void onReceiveJsEvent(com.bytedance.ies.xbridge.event.Js2NativeEvent r13) {
                /*
                    r12 = this;
                    java.lang.String r0 = "jsEvent"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
                    java.lang.String r1 = r13.getEventName()
                    java.lang.String r0 = "applyECWidgetCoinTaskEvent"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 != 0) goto L12
                    return
                L12:
                    com.example.ug.explore.api.widget.utils.AppWidgetUtils r0 = com.example.ug.explore.api.widget.utils.AppWidgetUtils.LIZ
                    r0.getClass()
                    com.example.ug.explore.api.widget.utils.InstallStatusUtil r1 = com.example.ug.explore.api.widget.utils.AppWidgetUtils.LIZIZ()
                    com.example.ug.explore.api.widget.AppWidgetKey r0 = com.example.ug.explore.api.widget.AppWidgetKey.DESKTOP_ICON_SHOPPING
                    r1.getClass()
                    boolean r0 = com.example.ug.explore.api.widget.utils.InstallStatusUtil.LJIIIIZZ(r0)
                    if (r0 != 0) goto L27
                    return
                L27:
                    com.bytedance.ies.xbridge.XReadableMap r2 = r13.getParams()
                    com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData r4 = new com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData
                    java.lang.String r1 = ""
                    if (r2 == 0) goto L39
                    java.lang.String r0 = "scene_name"
                    java.lang.String r5 = com.bytedance.ies.xbridge.XCollectionsKt.optString(r2, r0, r1)
                    if (r5 != 0) goto L3c
                L39:
                    r5 = r1
                    if (r2 == 0) goto L44
                L3c:
                    java.lang.String r0 = "enter_from"
                    java.lang.String r6 = com.bytedance.ies.xbridge.XCollectionsKt.optString(r2, r0, r1)
                    if (r6 != 0) goto L45
                L44:
                    r6 = r1
                L45:
                    java.lang.String r1 = "none_guide"
                    if (r2 == 0) goto L51
                    java.lang.String r0 = "guide_style_type"
                    java.lang.String r7 = com.bytedance.ies.xbridge.XCollectionsKt.optString(r2, r0, r1)
                    if (r7 != 0) goto L52
                L51:
                    r7 = r1
                L52:
                    java.lang.String r1 = "passAll"
                    if (r2 == 0) goto L5e
                    java.lang.String r0 = "pass_control_level"
                    java.lang.String r8 = com.bytedance.ies.xbridge.XCollectionsKt.optString(r2, r0, r1)
                    if (r8 != 0) goto L5f
                L5e:
                    r8 = r1
                L5f:
                    java.lang.String r1 = "1"
                    if (r2 == 0) goto L6b
                    java.lang.String r0 = "need_loading"
                    java.lang.String r9 = com.bytedance.ies.xbridge.XCollectionsKt.optString(r2, r0, r1)
                    if (r9 != 0) goto L6c
                L6b:
                    r9 = r1
                L6c:
                    if (r2 == 0) goto Lf1
                    java.lang.String r0 = "extra_params"
                    com.bytedance.ies.xbridge.XReadableMap r0 = r2.getMap(r0)
                    if (r0 == 0) goto Lf1
                    java.util.Map r0 = r0.toMap()
                    if (r0 == 0) goto Lf1
                    org.json.JSONObject r11 = com.ss.android.ugc.aweme.utils.FormatExtensionKtKt.toJSONObject(r0)
                L80:
                    java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "Default_"
                    r2.append(r0)
                    com.bytedance.ies.ugc.statisticlogger.DeviceidManager r0 = com.bytedance.ies.ugc.statisticlogger.DeviceidManager.INSTANCE
                    java.lang.String r0 = r0.tryGetDeviceId()
                    if (r0 != 0) goto L93
                    java.lang.String r0 = "empty"
                L93:
                    r2.append(r0)
                    r0 = 95
                    r2.append(r0)
                    long r0 = java.lang.System.currentTimeMillis()
                    r2.append(r0)
                    java.lang.String r10 = com.bytedance.memoryx.StringBuilderCache.release(r2)
                    r4.<init>(r5, r6, r7, r8, r9, r10, r11)
                    java.lang.String r1 = r4.getEnterFrom()
                    java.lang.String r0 = "ecom_lucky_add_1x1_widget_task"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 == 0) goto Lf0
                    com.ss.android.ugc.aweme.marketing.impl.keva.ShoppingAppWidgetKeva r3 = com.ss.android.ugc.aweme.marketing.impl.keva.ShoppingAppWidgetKeva.LIZ
                    org.json.JSONObject r1 = r4.LJI
                    java.lang.String r2 = "no_token"
                    if (r1 == 0) goto Lc6
                    java.lang.String r0 = "coin_task_token"
                    java.lang.String r0 = r1.optString(r0, r2)
                    if (r0 == 0) goto Lc6
                    r2 = r0
                Lc6:
                    r3.getClass()
                    com.bytedance.keva.Keva r1 = com.ss.android.ugc.aweme.marketing.impl.keva.ShoppingAppWidgetKeva.LIZJ()
                    java.lang.String r0 = "1x1_widget_coin_task_token"
                    r1.storeString(r0, r2)
                    com.bytedance.keva.Keva r3 = com.ss.android.ugc.aweme.marketing.impl.keva.ShoppingAppWidgetKeva.LIZJ()
                    java.lang.String r2 = "1x1_widget_coin_task_show_time"
                    long r0 = java.lang.System.currentTimeMillis()
                    r3.storeLong(r2, r0)
                    com.bytedance.keva.Keva r2 = com.ss.android.ugc.aweme.marketing.impl.keva.ShoppingAppWidgetKeva.LIZJ()
                    java.lang.String r0 = "is_install_from_1x1_coin"
                    r1 = 1
                    r2.storeBoolean(r0, r1)
                    com.ss.android.ugc.aweme.marketing.impl.iconwidget.action.ShoppingIconAction r0 = com.ss.android.ugc.aweme.marketing.impl.iconwidget.action.ShoppingIconAction.g
                    r0.getClass()
                    com.ss.android.ugc.aweme.marketing.impl.iconwidget.action.ShoppingIconAction.k = r1
                Lf0:
                    return
                Lf1:
                    r11 = 0
                    goto L80
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1111720evX.onReceiveJsEvent(com.bytedance.ies.xbridge.event.Js2NativeEvent):void");
            }
        });
    }

    public static IECWidgetService LJFF() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IECWidgetService.class, false);
        if (serviceFromMap != null) {
            return (IECWidgetService) serviceFromMap;
        }
        return LJI();
    }

    @Override // com.ss.android.ugc.aweme.marketing.api.IECWidgetService
    public final void LIZ(boolean z, DesktopRequestData requestData) {
        Intrinsics.checkNotNullParameter(requestData, "requestData");
        if (DebugUtils.LIZ()) {
            if (Intrinsics.areEqual(requestData.getEnterFrom(), "ecom_live_room")) {
                requestData = DesktopRequestData.LIZ(requestData, "retain_popup", null, 123);
            }
            DesktopAppManager.INSTANCE.getClass();
            DesktopAppManager.LJIIZILJ(false, requestData);
            return;
        }
        DesktopAppManager.INSTANCE.getClass();
        DesktopAppManager.LJIIZILJ(z, requestData);
    }

    @Override // com.ss.android.ugc.aweme.marketing.api.IECWidgetService
    public final boolean LJ(final Context context, String str) {
        String queryParameter;
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        if (str == null || (queryParameter = Uri.parse(str).getQueryParameter("enter_from")) == null) {
            return false;
        }
        if (ActivityStack.getActivityStack().length == 1) {
            z = true;
        } else {
            z = false;
        }
        if (!StringsKt__StringsKt.contains$default((CharSequence) queryParameter, (CharSequence) "ug_ecom_widget", false, 2, (Object) null) || !z) {
            return false;
        }
        Uri.Builder builderBuildUpon = Uri.parse("sslocal://mall/xtab").buildUpon();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(queryParameter);
        sb.append("_back.outside_widget_22");
        final String string = builderBuildUpon.appendQueryParameter("enter_from", StringBuilderCache.release(sb)).build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Lazy lazy = Extensions.LIZ;
        if (((Boolean) Extensions.LIZ.getValue()).booleanValue()) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "ECWidgetServiceImpl_tryJumpToMallIfFromWidget");
            transmitHandler.post(new Runnable() { // from class: X.03Af
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    SmartRouter.buildRoute(context, string).open();
                }
            });
            return true;
        }
        SmartRouter.buildRoute(context, string).open();
        return true;
    }

    @Override // com.ss.android.ugc.aweme.marketing.api.IECWidgetService
    public final void LIZJ(int i, Uri uri, Boolean bool) {
        boolean z;
        IECMallWidgetBootService iECMallWidgetBootServiceLIZIZ;
        C02AO.LIZ(i, uri, bool);
        if (i == 0) {
            ExecutorService executorService = C1113120exn.LIZ;
            if (C1113120exn.LIZLLL(uri) && bool != null) {
                boolean z2 = true;
                if (C183200gN.LIZ() != 1 && C183200gN.LIZ() != 3) {
                    z = false;
                } else {
                    z = true;
                }
                if ((z && Intrinsics.areEqual(bool, Boolean.TRUE)) || C183200gN.LIZ() == 2 || C183200gN.LIZ() == 4) {
                    Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IECMallWidgetBootService.class, false);
                    if (serviceFromMap != null) {
                        iECMallWidgetBootServiceLIZIZ = (IECMallWidgetBootService) serviceFromMap;
                    } else {
                        iECMallWidgetBootServiceLIZIZ = ECMallWidgetBootService.LIZIZ();
                    }
                    if (iECMallWidgetBootServiceLIZIZ != null) {
                        if (C183200gN.LIZ() != 3 && C183200gN.LIZ() != 4) {
                            z2 = false;
                        }
                        RunnableC1292760jdX runnableC1292760jdXLIZ = iECMallWidgetBootServiceLIZIZ.LIZ(z2);
                        if (runnableC1292760jdXLIZ != null) {
                            runnableC1292760jdXLIZ.run();
                        }
                    }
                }
            }
        }
    }
}
