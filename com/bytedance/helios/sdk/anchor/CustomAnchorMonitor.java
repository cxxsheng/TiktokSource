package com.bytedance.helios.sdk.anchor;

import X.C1247150iRy;
import X.C1247580iSf;
import X.C1247770iSy;
import X.C1247950iTG;
import X.HandlerThreadC435700Gw1;
import android.os.Looper;
import com.bytedance.helios.api.consumer.PrivacyEventLegacy;
import com.bytedance.helios.sdk.HeliosEnvImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class CustomAnchorMonitor {
    public static TransmitHandler LIZ;
    public static final CustomAnchorMonitor LJ = new CustomAnchorMonitor();
    public static final Map<Integer, Map<String, C1247150iRy>> LIZIZ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(1, new LinkedHashMap()), TuplesKt.to(2, new LinkedHashMap()));
    public static final Map<Integer, List<PrivacyEventLegacy>> LIZJ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(1, new ArrayList()), TuplesKt.to(2, new ArrayList()));
    public static final Map<Integer, Integer> LIZLLL = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(1, 0), TuplesKt.to(2, 0));

    public static String[] LIZJ() {
        HeliosEnvImpl heliosEnvImpl = HeliosEnvImpl.get();
        Intrinsics.checkExpressionValueIsNotNull(heliosEnvImpl, "HeliosEnvImpl.get()");
        return heliosEnvImpl.LJIIL.LJIIL().LIZIZ();
    }

    public static boolean LJFF() {
        HeliosEnvImpl heliosEnvImpl = HeliosEnvImpl.get();
        Intrinsics.checkExpressionValueIsNotNull(heliosEnvImpl, "HeliosEnvImpl.get()");
        return heliosEnvImpl.LJIIL.LJIIL().LIZJ();
    }

    public static void LIZ() {
        int iIntValue;
        Map<Integer, Integer> map = LIZLLL;
        synchronized (map) {
            Integer num = map.get(2);
            if (num != null && (iIntValue = num.intValue()) > 0) {
                map.put(2, Integer.valueOf(iIntValue - 1));
            }
        }
    }

    public static void LIZLLL() {
        Map<Integer, Integer> map = LIZLLL;
        synchronized (map) {
            Integer num = map.get(2);
            if (num != null) {
                map.put(2, Integer.valueOf(num.intValue() + 1));
            }
        }
    }

    public final boolean LJ() {
        if (LIZ == null) {
            synchronized (this) {
                HandlerThreadC435700Gw1 handlerThreadC435700Gw1LIZLLL = HandlerThreadC435700Gw1.LIZLLL();
                Intrinsics.checkExpressionValueIsNotNull(handlerThreadC435700Gw1LIZLLL, "WorkerThread.get()");
                Looper looper = handlerThreadC435700Gw1LIZLLL.getLooper();
                if (looper == null) {
                    C1247770iSy.LIZJ("CustomAnchor", "initHandler: looper is null!", null);
                    return false;
                }
                if (LIZ == null) {
                    TransmitHandler transmitHandler = new TransmitHandler(looper);
                    QmiHandler.setName2(transmitHandler, "CustomAnchorMonitor_initHandler_customDetectHandler");
                    LIZ = transmitHandler;
                }
                return true;
            }
        }
        return true;
    }

    public static int LIZIZ(int i) {
        int iIntValue;
        Map<Integer, Integer> map = LIZLLL;
        synchronized (map) {
            Integer num = map.get(Integer.valueOf(i));
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
        }
        return iIntValue;
    }

    @JvmStatic
    public static final void LJII(String str, String str2) {
        Map<String, C1247150iRy> map;
        CustomAnchorMonitor customAnchorMonitor = LJ;
        if (LJFF() && !ArraysKt___ArraysKt.contains(LIZJ(), str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startUsing: ");
            sb.append(2);
            sb.append(", ");
            sb.append(str);
            sb.append(", ");
            sb.append(str2);
            C1247770iSy.LJ("CustomAnchor", StringBuilderCache.release(sb));
            if (customAnchorMonitor.LJ() && (map = LIZIZ.get(2)) != null) {
                C1247150iRy c1247150iRy = map.get(str);
                if (c1247150iRy == null) {
                    c1247150iRy = new C1247150iRy(str);
                }
                synchronized (c1247150iRy) {
                    c1247150iRy.LJFF = System.currentTimeMillis();
                    c1247150iRy.LIZLLL = str2;
                    C1247950iTG c1247950iTG = C1247950iTG.LJIILIIL;
                    Intrinsics.checkExpressionValueIsNotNull(c1247950iTG, "LifecycleMonitor.get()");
                    c1247150iRy.LIZIZ = c1247950iTG.LIZLLL;
                }
                map.put(str, c1247150iRy);
                LIZLLL();
            }
        }
    }

    public static void LJI(C1247150iRy c1247150iRy, int i, PrivacyEventLegacy privacyEventLegacy) {
        if (LJFF() && !ArraysKt___ArraysKt.contains(LIZJ(), c1247150iRy.LIZ)) {
            privacyEventLegacy.L0 = 8;
            privacyEventLegacy.P0.add("CustomAnchor");
            privacyEventLegacy.V1 = c1247150iRy;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("report ");
            sb.append(c1247150iRy);
            sb.append(", DeviceType: ");
            sb.append(i);
            C1247770iSy.LIZJ("CustomAnchor", StringBuilderCache.release(sb), null);
            C1247580iSf.LIZIZ(privacyEventLegacy);
        }
    }
}
