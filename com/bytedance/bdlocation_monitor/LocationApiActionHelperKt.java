package com.bytedance.bdlocation_monitor;

import android.content.ClipData;
import android.location.Location;
import android.telephony.CellLocation;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class LocationApiActionHelperKt {
    public static final Object getNewInstanceByReflect(String str) {
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str);
            Intrinsics.checkExpressionValueIsNotNull(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, "Class.forName(className)");
            return clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.newInstance();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bdlocation_monitor.LocationApiActionHelperKt", "getNewInstanceByReflect", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public static final Object getResultByReturnType(String str) {
        if (str == null) {
            return null;
        }
        switch (str.hashCode()) {
            case -2056817302:
                if (!str.equals("java.lang.Integer")) {
                    return null;
                }
                return -1;
            case -1947708150:
                if (!str.equals("java.lang.Short[]")) {
                    return null;
                }
                return new Short[0];
            case -1402722386:
                if (!str.equals("java.util.HashMap")) {
                    return null;
                }
                return new HashMap(0);
            case -1402716492:
                if (!str.equals("java.util.HashSet")) {
                    return null;
                }
                return new HashSet(0);
            case -1383349348:
                if (!str.equals("java.util.Map")) {
                    return null;
                }
                return Collections.EMPTY_MAP;
            case -1383343454:
                if (!str.equals("java.util.Set")) {
                    return null;
                }
                return Collections.EMPTY_SET;
            case -1374008726:
                if (!str.equals("byte[]")) {
                    return null;
                }
                return new byte[0];
            case -1361632968:
                if (!str.equals("char[]")) {
                    return null;
                }
                return new char[0];
            case -1325958191:
                if (!str.equals("double")) {
                    return null;
                }
                return Double.valueOf(-1.0d);
            case -1114099497:
                if (!str.equals("java.util.ArrayList")) {
                    return null;
                }
                return new ArrayList(0);
            case -1103257993:
                if (!str.equals("java.lang.Character[]")) {
                    return null;
                }
                return new Character[0];
            case -1097129250:
                if (!str.equals("long[]")) {
                    return null;
                }
                return new long[0];
            case -916468148:
                if (!str.equals("java.lang.Integer[]")) {
                    return null;
                }
                return new Integer[0];
            case -855981108:
                if (!str.equals("android.telephony.CellLocation")) {
                    return null;
                }
                return CellLocation.getEmpty();
            case -766441794:
                if (!str.equals("float[]")) {
                    return null;
                }
                return new float[0];
            case -527879800:
                if (!str.equals("java.lang.Float")) {
                    return null;
                }
                return Float.valueOf(-1.0f);
            case -515992664:
                if (!str.equals("java.lang.Short")) {
                    return null;
                }
                return Short.valueOf((short) (-1));
            case -486343958:
                if (!str.equals("java.lang.Float[]")) {
                    return null;
                }
                return new Float[0];
            case 104431:
                if (!str.equals("int")) {
                    return null;
                }
                return -1;
            case 3039496:
                if (!str.equals("byte")) {
                    return null;
                }
                return Byte.valueOf(Byte.parseByte(GeckoXAdapter.INVALID_BUCKET_ID));
            case 3052374:
                if (!str.equals("char")) {
                    return null;
                }
                return ' ';
            case 3327612:
                if (!str.equals("long")) {
                    return null;
                }
                return -1L;
            case 64711720:
                if (!str.equals("boolean")) {
                    return null;
                }
                return Boolean.FALSE;
            case 65821278:
                if (!str.equals("java.util.List")) {
                    return null;
                }
                return Collections.EMPTY_LIST;
            case 97526364:
                if (!str.equals("float")) {
                    return null;
                }
                return Float.valueOf(-1.0f);
            case 100361105:
                if (!str.equals("int[]")) {
                    return null;
                }
                return new int[0];
            case 109413500:
                if (!str.equals("short")) {
                    return null;
                }
                return Short.valueOf((short) (-1));
            case 155276373:
                if (!str.equals("java.lang.Character")) {
                    return null;
                }
                return ' ';
            case 344809556:
                if (!str.equals("java.lang.Boolean")) {
                    return null;
                }
                return Boolean.FALSE;
            case 398507100:
                if (!str.equals("java.lang.Byte")) {
                    return null;
                }
                return Byte.valueOf(Byte.parseByte(GeckoXAdapter.INVALID_BUCKET_ID));
            case 398795216:
                if (!str.equals("java.lang.Long")) {
                    return null;
                }
                return -1L;
            case 649504438:
                if (!str.equals("java.lang.Boolean[]")) {
                    return null;
                }
                return new Boolean[0];
            case 713236670:
                if (!str.equals("java.lang.Byte[]")) {
                    return null;
                }
                return new Byte[0];
            case 761287205:
                if (!str.equals("java.lang.Double")) {
                    return null;
                }
                return Double.valueOf(-1.0d);
            case 990116146:
                if (!str.equals("java.lang.Long[]")) {
                    return null;
                }
                return new Long[0];
            case 996854764:
                if (!str.equals("android.net.wifi.WifiInfo")) {
                    return null;
                }
                return getNewInstanceByReflect("android.net.wifi.WifiInfo");
            case 1195259493:
                if (str.equals("java.lang.String")) {
                    return "";
                }
                return null;
            case 1258621781:
                if (!str.equals("java.util.LinkedHashMap")) {
                    return null;
                }
                return new LinkedHashMap(0);
            case 1258627675:
                if (!str.equals("java.util.LinkedHashSet")) {
                    return null;
                }
                return new LinkedHashSet(0);
            case 1359468275:
                if (!str.equals("double[]")) {
                    return null;
                }
                return new double[0];
            case 1452566599:
                if (!str.equals("java.lang.Double[]")) {
                    return null;
                }
                return new Double[0];
            case 1754524719:
                if (!str.equals("android.location.Location")) {
                    return null;
                }
                return new Location("");
            case 1888107655:
                if (!str.equals("java.lang.String[]")) {
                    return null;
                }
                return new String[0];
            case 2058423690:
                if (!str.equals("boolean[]")) {
                    return null;
                }
                return new boolean[0];
            case 2067161310:
                if (!str.equals("short[]")) {
                    return null;
                }
                return new short[0];
            case 2105438894:
                if (!str.equals("android.content.ClipData")) {
                    return null;
                }
                return ClipData.newPlainText("", "");
            default:
                return null;
        }
    }
}
