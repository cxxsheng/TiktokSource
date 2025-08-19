package com.ss.android.ugc.aweme.lancet.lynx;

import X.C1259300ilZ;
import X.C1261570ipE;
import X.C1282220jMX;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.jarvis.core.Jarvis;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import me.ele.lancet.base.Origin;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class LynxTimingLancet {
    public static final Companion Companion = new Companion();
    public static String currentUrl = "";
    public static final Lazy<C1259300ilZ> lifeTradeConfirmOrderSceneMonitor$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS325S0000000_27.get$arr$(969));
    public static boolean pageStart;

    public static final class Companion {
        public final String getCurrentUrl() {
            return LynxTimingLancet.currentUrl;
        }

        public final boolean getPageStart() {
            return LynxTimingLancet.pageStart;
        }

        public final C1259300ilZ getLifeTradeConfirmOrderSceneMonitor() {
            return LynxTimingLancet.lifeTradeConfirmOrderSceneMonitor$delegate.getValue();
        }

        public final void setPageStart(boolean z) {
            LynxTimingLancet.pageStart = z;
        }

        public final void setCurrentUrl(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            LynxTimingLancet.currentUrl = str;
        }

        public final void reportJarvisEvent(Map<String, Object> map, Map<String, Long> map2) throws JSONException {
            if (!Jarvis.LIZIZ()) {
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject();
                if (map != null) {
                    Object obj = map.get("url");
                    if (obj == null || ((obj instanceof String) && ((CharSequence) obj).length() == 0)) {
                        map.put("url", LynxTimingLancet.Companion.getCurrentUrl());
                    }
                    jSONObject.put("lynx_timing_info", new JSONObject(map));
                }
                if (map2 != null) {
                    jSONObject.put("lynx_update_info", new JSONObject(map2));
                }
                C1261570ipE.LJFF(C1282220jMX.LJJJJLL, System.currentTimeMillis(), jSONObject, null);
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.ly.LynxTimingLancet$Companion", "reportJarvisEvent", "java/lang/ClassCastException", ProfileManager.VERSION);
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.la.ly.LynxTimingLancet$Companion", "reportJarvisEvent", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
    }

    public final void onTimingSetup(Map<String, Object> map) throws JSONException {
        Origin.callVoid();
        if (!LynxJarvisTraceAB.INSTANCE.isEnable()) {
            return;
        }
        Companion.reportJarvisEvent(map, new LinkedHashMap());
    }

    public final void onPageStart(String str) {
        Origin.callVoid();
        if (LynxJarvisTraceAB.INSTANCE.isEnable() && str != null) {
            currentUrl = str;
            if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "/life_trade_c_confirm_order/", false, 2, (Object) null)) {
                C1259300ilZ lifeTradeConfirmOrderSceneMonitor = Companion.getLifeTradeConfirmOrderSceneMonitor();
                if (lifeTradeConfirmOrderSceneMonitor != null) {
                    lifeTradeConfirmOrderSceneMonitor.LJIILL();
                }
                pageStart = true;
            }
        }
    }

    public final void onTimingUpdate(Map<String, Object> map, Map<String, Long> map2, String str) throws JSONException {
        Origin.callVoid();
        if (!LynxJarvisTraceAB.INSTANCE.isEnable()) {
            return;
        }
        Companion companion = Companion;
        companion.reportJarvisEvent(map, map2);
        String str2 = currentUrl;
        if (StringsKt__StringsJVMKt.equals$default(str, "__lynx_timing_actual_fmp", false, 2, null) && pageStart && StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) "/life_trade_c_confirm_order/", false, 2, (Object) null)) {
            C1259300ilZ lifeTradeConfirmOrderSceneMonitor = companion.getLifeTradeConfirmOrderSceneMonitor();
            if (lifeTradeConfirmOrderSceneMonitor != null) {
                lifeTradeConfirmOrderSceneMonitor.LJIILLIIL();
            }
            pageStart = false;
        }
    }
}
