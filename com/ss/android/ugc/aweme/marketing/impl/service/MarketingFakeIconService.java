package com.ss.android.ugc.aweme.marketing.impl.service;

import O.O;
import X.C01AL;
import X.C1111150euc;
import X.C1111930evs;
import X.C304300zu;
import X.InterfaceC1111670evS;
import android.os.Bundle;
import android.os.Handler;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData;
import com.bytedance.android.ug.legacy.api.desktopguide.IDesktopAppService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DeviceUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.google.common.base.Enums;
import com.google.common.base.Optional;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.marketing.api.IMarketingFakeIconService;
import com.ss.android.ugc.aweme.marketing.impl.DebugUtils;
import com.ss.android.ugc.aweme.marketing.impl.listener.UGPopupListener;
import com.ss.android.ugc.aweme.marketing.impl.service.icon.ShoppingIconManager;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.Locale;
import java.util.Map;
import java.util.Timer;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class MarketingFakeIconService implements IMarketingFakeIconService {
    public static volatile MarketingFakeIconService LIZJ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(367));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(366));

    public static MarketingFakeIconService LIZJ() {
        if (LIZJ == null) {
            synchronized (MarketingFakeIconService.class) {
                if (LIZJ == null) {
                    LIZJ = new MarketingFakeIconService();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.marketing.api.IMarketingFakeIconService
    public final void LIZ() {
    }

    public static IMarketingFakeIconService LIZIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMarketingFakeIconService.class, false);
        if (serviceFromMap != null) {
            return (IMarketingFakeIconService) serviceFromMap;
        }
        return LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.marketing.api.IMarketingFakeIconService
    public final boolean canInstallShoppingFakeIcon() {
        Object objOrNull;
        Object objOrNull2;
        int iLIZLLL = LIZLLL("shopping_app_widget", "ecom_live_room");
        if (iLIZLLL == 0) {
            this.LIZ.getValue().getClass();
            if (!C01AL.LIZ) {
                Locale locale = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                String upperCase = "shopping_app_widget".toUpperCase(locale);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                Optional ifPresent = Enums.getIfPresent(AppWidgetKey.class, upperCase);
                if (ifPresent != null && (objOrNull2 = ifPresent.orNull()) != null && objOrNull2 == AppWidgetKey.SHOPPING_APP_WIDGET) {
                    return true;
                }
            }
        } else if (1 == iLIZLLL) {
            this.LIZIZ.getValue().getClass();
            Locale locale2 = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale2, "getDefault(...)");
            String upperCase2 = "DESKTOP_ICON_SHOPPING".toUpperCase(locale2);
            Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
            Optional ifPresent2 = Enums.getIfPresent(AppWidgetKey.class, upperCase2);
            if (ifPresent2 != null && (objOrNull = ifPresent2.orNull()) != null && objOrNull == AppWidgetKey.DESKTOP_ICON_SHOPPING) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20, types: [T, java.lang.Integer] */
    public static int LIZLLL(String str, String str2) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        int i;
        Object objOrNull;
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String upperCase = str.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        Optional ifPresent = Enums.getIfPresent(AppWidgetKey.class, upperCase);
        if (ifPresent == null || (objOrNull = ifPresent.orNull()) == null || (objOrNull != AppWidgetKey.SHOPPING_APP_WIDGET && objOrNull != AppWidgetKey.DESKTOP_ICON_SHOPPING)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return -1;
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if (C304300zu.LIZ() == 1) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (!Intrinsics.areEqual(str2, "ecom_live_room") && !Intrinsics.areEqual(str2, "panel_ecom_desktop_item")) {
                z5 = false;
            } else {
                z5 = true;
            }
            if (z4 && !z5) {
                i = 1;
            } else {
                i = 0;
            }
            if (DeviceUtils.isVivo()) {
                i = 0;
            }
            callResult.value = Integer.valueOf(i);
        }
        Integer num = (Integer) callScope.getCallResult().value;
        if (num != null && num.intValue() != -1) {
            return num.intValue();
        }
        if (C304300zu.LIZ() == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!Intrinsics.areEqual(str2, "ecom_live_room") && !Intrinsics.areEqual(str2, "panel_ecom_desktop_item")) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (!z2 || z3) {
            return 0;
        }
        return 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [T, com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData] */
    /* JADX WARN: Type inference failed for: r13v1, types: [X.0evb, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v2, types: [T, com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData] */
    @Override // com.ss.android.ugc.aweme.marketing.api.IMarketingFakeIconService
    public final void tryInstallShoppingFakeIcon(String str, int i, Object obj, final Function3<? super Integer, ? super String, ? super JSONObject, Unit> function3) throws JSONException {
        Object objCreateFailure;
        Integer intOrNull;
        final long jIntValue;
        String strOptString;
        String key = str;
        Intrinsics.checkNotNullParameter(key, "key");
        Bundle bundle = new Bundle();
        try {
            if (obj instanceof Map) {
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    bundle.putString(String.valueOf(entry.getKey()), String.valueOf(entry.getValue()));
                }
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mar.im.se.mar23", "gexbun", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            CrashlyticsWrapper.log(5, "MarketingFakeIconService", O.C("convert shopping widget extra data failed, message: ", thM1869exceptionOrNullimpl.getMessage()));
        }
        String enterFrom = C1111930evs.LIZ(bundle);
        int iLIZLLL = LIZLLL(key, enterFrom);
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("key", key);
        jSONObject.put("operation", i);
        jSONObject.put("type", iLIZLLL);
        jSONObject.put("enter_from", enterFrom);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ec_widget_jsb_monitor_event", jSONObject, "com.ss.android.ugc.aweme.marketing.impl.ECWidgetEventHelper", "com.ss.android.ugc.aweme.marketing.impl.ECWidgetEventHelper", "postJSBMonitorEvent", "(Ljava/lang/String;IILjava/lang/String;)V", "0");
        final ShoppingIconManager shoppingIconManager = (ShoppingIconManager) this.LIZIZ.getValue();
        if (1 == iLIZLLL) {
            key = "DESKTOP_ICON_SHOPPING";
        } else if (iLIZLLL == 0) {
            key = "shopping_app_widget";
        }
        Intrinsics.checkNotNullParameter(key, "key");
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String upperCase = key.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        if (Enums.getIfPresent(AppWidgetKey.class, upperCase) != null) {
            if (function3 != null) {
                String string = bundle.getString("scene_name");
                if (string == null) {
                    string = "ecom_desktop_icon";
                }
                IDesktopAppService iDesktopAppService = (IDesktopAppService) shoppingIconManager.LIZIZ.getValue();
                if (iDesktopAppService != null) {
                    iDesktopAppService.LJIILIIL(string, enterFrom, (UGPopupListener) shoppingIconManager.LIZ.getValue());
                }
                if (shoppingIconManager.LIZIZ.getValue() != null) {
                    final String string2 = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                    final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    ?? LIZ = ShoppingIconManager.LIZ(enterFrom, string2, key, bundle);
                    objectRef.element = LIZ;
                    final ?? r13 = new InterfaceC1111670evS() { // from class: X.0evb
                        /* JADX WARN: Removed duplicated region for block: B:22:0x00a5  */
                        @Override // X.InterfaceC1111670evS
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void onSuccess() throws org.json.JSONException {
                            /*
                                Method dump skipped, instructions count: 314
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C1111760evb.onSuccess():void");
                        }

                        @Override // X.InterfaceC1111670evS
                        public final void onFailed(String msg) {
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            function3.invoke(0, msg, null);
                        }
                    };
                    JSONObject jSONObject2 = LIZ.LJI;
                    if (jSONObject2 != null && (strOptString = jSONObject2.optString("max_wait_time", "NULL")) != null) {
                        intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(strOptString);
                    } else {
                        intOrNull = null;
                    }
                    final C1111150euc c1111150euc = (C1111150euc) shoppingIconManager.LIZ.getValue();
                    if (intOrNull != null) {
                        jIntValue = intOrNull.intValue();
                    } else {
                        jIntValue = c1111150euc.e;
                    }
                    TransmitTimerTask transmitTimerTask = new TransmitTimerTask() { // from class: X.0evQ
                        public CallbackRunnable _d_p;

                        @Override // java.util.TimerTask, java.lang.Runnable
                        public final void run() {
                            try {
                                StackCarrier.replay(this);
                                Handler handler = (Handler) c1111150euc.f.getValue();
                                final UGPopupListener uGPopupListener = c1111150euc;
                                final String str2 = string2;
                                final InterfaceC1111670evS interfaceC1111670evS = r13;
                                final long j = jIntValue;
                                handler.post(new Runnable() { // from class: X.0evP
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        UGPopupListener uGPopupListener2 = uGPopupListener;
                                        String callbackId = str2;
                                        uGPopupListener2.getClass();
                                        Intrinsics.checkNotNullParameter(callbackId, "callbackId");
                                        if (uGPopupListener2.b.get(callbackId) != null) {
                                            InterfaceC1111670evS interfaceC1111670evS2 = interfaceC1111670evS;
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("timeout: wait for ");
                                            sb.append(j);
                                            sb.append("ms");
                                            interfaceC1111670evS2.onFailed(StringBuilderCache.release(sb));
                                            UGPopupListener uGPopupListener3 = uGPopupListener;
                                            String callbackId2 = str2;
                                            uGPopupListener3.getClass();
                                            Intrinsics.checkNotNullParameter(callbackId2, "callbackId");
                                            uGPopupListener3.b.remove(callbackId2);
                                            uGPopupListener3.c.remove(callbackId2);
                                        }
                                    }
                                });
                            } finally {
                                StackCarrier.restore(this);
                            }
                        }
                    };
                    ((Timer) c1111150euc.d.getValue()).schedule(transmitTimerTask, jIntValue);
                    c1111150euc.c.put(string2, transmitTimerTask);
                    c1111150euc.b.put(string2, r13);
                    boolean zAreEqual = Intrinsics.areEqual(bundle.getString("show_level"), ProfileManager.VERSION);
                    if (DebugUtils.LIZ()) {
                        objectRef.element = DesktopRequestData.LIZ((DesktopRequestData) objectRef.element, null, "passAll", 119);
                        zAreEqual = true;
                    }
                    ShoppingIconManager.LIZIZ((DesktopRequestData) objectRef.element, !zAreEqual, function3);
                    return;
                }
                function3.invoke(0, "listener is null", null);
                return;
            }
            DesktopRequestData desktopRequestDataLIZ = ShoppingIconManager.LIZ(enterFrom, null, null, bundle);
            boolean zAreEqual2 = Intrinsics.areEqual(bundle.getString("show_level"), ProfileManager.VERSION);
            if (DebugUtils.LIZ()) {
                desktopRequestDataLIZ = DesktopRequestData.LIZ(desktopRequestDataLIZ, null, "passAll", 119);
                zAreEqual2 = true;
            }
            ShoppingIconManager.LIZIZ(desktopRequestDataLIZ, !zAreEqual2, null);
            return;
        }
        if (function3 == null) {
            return;
        }
        function3.invoke(-2, "widget not exist", null);
    }
}
