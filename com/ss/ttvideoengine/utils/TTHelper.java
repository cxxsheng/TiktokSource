package com.ss.ttvideoengine.utils;

import X.C0HKT;
import X.C0INJ;
import X.C437440Gyp;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.ttvideoengine.EngineGlobalConfig;
import com.ss.ttvideoengine.Resolution;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.math.BigInteger;
import java.net.URL;
import java.net.URLEncoder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class TTHelper {
    public static String LIZ = null;
    public static String LIZIZ = "";

    public static HashMap<String, Resolution> LJ() {
        return new HashMap<String, Resolution>() { // from class: com.ss.ttvideoengine.utils.TTHelper.2
            {
                put("medium", Resolution.Standard);
                put("higher", Resolution.High);
                put("highest", Resolution.SuperHigh);
                put("original", Resolution.ExtremelyHigh);
                put("lossless", Resolution.FourK);
            }
        };
    }

    public static HashMap<String, Resolution> LJFF() {
        return new HashMap<String, Resolution>() { // from class: com.ss.ttvideoengine.utils.TTHelper.1
            {
                put("240p", Resolution.L_Standard);
                put("360p", Resolution.Standard);
                put("480p", Resolution.High);
                put("540p", Resolution.H_High);
                put("720p", Resolution.SuperHigh);
                put("1080p", Resolution.ExtremelyHigh);
                put("2k", Resolution.TwoK);
                put("4k", Resolution.FourK);
                put("hdr", Resolution.HDR);
                put("1080p 50fps", Resolution.ExtremelyHigh_50F);
                put("2k 50fps", Resolution.TwoK_50F);
                put("4k 50fps", Resolution.FourK_50F);
                put("1080p 60fps", Resolution.ExtremelyHigh_60F);
                put("2k 60fps", Resolution.TwoK_60F);
                put("4k 60fps", Resolution.FourK_60F);
                put("1080p 120fps", Resolution.ExtremelyHigh_120F);
                put("2k 120fps", Resolution.TwoK_120F);
                put("4k 120fps", Resolution.FourK_120F);
                put("240p HDR", Resolution.L_Standard_HDR);
                put("360p HDR", Resolution.Standard_HDR);
                put("480p HDR", Resolution.High_HDR);
                put("540p HDR", Resolution.H_High_HDR);
                put("720p HDR", Resolution.SuperHigh_HDR);
                put("1080p HDR", Resolution.ExtremelyHigh_HDR);
                put("2k HDR", Resolution.TwoK_HDR);
                put("4k HDR", Resolution.FourK_HDR);
                put("8k", Resolution.EightK);
                put("1080p+", Resolution.ExtremelyHighPlus);
                put("1440p", Resolution.QuadHigh);
                put("2160p", Resolution.UltraHigh);
            }
        };
    }

    public static Looper LJIIJJI() {
        if (Looper.myLooper() != null) {
            return Looper.myLooper();
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
    }

    public static long LJJI(Long l) {
        if (l == null) {
            l = 0L;
        }
        return l.longValue();
    }

    public static String LIZLLL(String str) {
        if (!TextUtils.isEmpty(str) && !str.contains("http://127.0.0.1")) {
            return str.replaceAll("http:", "https:");
        }
        return str;
    }

    public static String LJII(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            return URLEncoder.encode(str, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            CatcherTrace.reportThrowable(e, "c.s.tt.ut.tth", "encur", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
            return null;
        }
    }

    public static String LJIIIZ(Context context) {
        String str = LIZ;
        if (str != null) {
            return str;
        }
        if (context == null) {
            return null;
        }
        try {
            String absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context.getApplicationContext()).getAbsolutePath();
            LIZ = absolutePath;
            return absolutePath;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.tt.ut.tth", "gappfil3pat", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static String LJIIL(String str) {
        List<String> listLJIILIIL = LJIILIIL(str, "format_type");
        if (listLJIILIIL != null) {
            ArrayList arrayList = (ArrayList) listLJIILIIL;
            if (arrayList.size() != 0) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    String str2 = (String) it.next();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("format_type");
                    sb.append("=");
                    if (str2.startsWith(StringBuilderCache.release(sb))) {
                        return str2.substring(12);
                    }
                }
                return null;
            }
            return null;
        }
        return null;
    }

    public static int LJIJJ(Object obj) {
        if (obj != null) {
            if (obj instanceof Integer) {
                return ((Integer) obj).intValue();
            }
            if (obj instanceof String) {
                return Integer.parseInt((String) obj);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Can't format ");
            sb.append(obj.getClass());
            sb.append(" to int");
            throw new NumberFormatException(StringBuilderCache.release(sb));
        }
        throw null;
    }

    public static void LJIJJLI(File file) {
        if (file == null) {
            return;
        }
        if (file.isFile()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            return;
        }
        if (file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null && fileArrListFiles.length != 0) {
                for (File file2 : fileArrListFiles) {
                    LJIJJLI(file2);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
    }

    public static String LIZ(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty("p2p=0") || str.contains("p2p=0")) {
            return str;
        }
        if (!str.contains("?")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("?");
            sb.append("p2p=0");
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append("&");
        sb2.append("p2p=0");
        return StringBuilderCache.release(sb2);
    }

    public static String LIZJ(String str) {
        if (str == null) {
            return null;
        }
        if (TextUtils.isEmpty(LIZIZ)) {
            return str;
        }
        boolean zContains = str.contains(LIZIZ);
        boolean zLJIILL = LJIILL(str);
        if (str.startsWith("https")) {
            str = str.replace("https", "http");
        }
        if (!zLJIILL && str.indexOf("http") == 0 && !zContains) {
            try {
                String host = new URL(str).getHost();
                StringBuilder sb = new StringBuilder();
                sb.append(host);
                sb.append(String.format(".%s", LIZIZ));
                str = str.replace(host, sb);
                return str;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.tt.ut.tth", "buboeur", "java/lang/Exception", ProfileManager.VERSION);
                TTVideoEngineLog.d(e);
            }
        }
        return str;
    }

    public static void LJI(Context context) {
        String strLJIIIZ;
        File[] fileArrListFiles;
        if (context == null || (strLJIIIZ = LJIIIZ(context)) == null) {
            return;
        }
        File file = new File(strLJIIIZ);
        if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null && fileArrListFiles.length != 0) {
            for (File file2 : fileArrListFiles) {
                if (file2.isFile() && file2.getName().matches("^[0-9]{1,15}\\.cach$")) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                }
            }
        }
    }

    public static boolean LJIILL(String str) {
        if (str != null) {
            String host = "";
            if (!str.equals("")) {
                try {
                    host = new URL(str).getHost();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.tt.ut.tth", "isip", "java/lang/Exception", ProfileManager.VERSION);
                    TTVideoEngineLog.d(e);
                }
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("([1-9]|[1-9]\\d|1\\d{2}|2[0-4]\\d|25[0-5])(\\.(\\d|[1-9]\\d|1\\d{2}|2[0-4]\\d|25[0-5])){3}").matcher(host).find()) {
                    return true;
                }
                int iIndexOf = str.indexOf("[");
                int iIndexOf2 = str.indexOf("]");
                if (iIndexOf > 0 && iIndexOf2 > iIndexOf && str.substring(iIndexOf, iIndexOf2).indexOf(Constants.COLON_SEPARATOR) > 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public static String LJIJ(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(str.getBytes());
            StringBuilder sb = new StringBuilder();
            for (byte b : bArrDigest) {
                String hexString = Integer.toHexString(b & 255);
                if (hexString.length() == 1) {
                    hexString = "0" + hexString;
                }
                sb.append(hexString);
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            CatcherTrace.reportThrowable(e, "c.s.tt.ut.tth", "md", "java/security/NoSuchAlgorithmException", ProfileManager.VERSION);
            TTVideoEngineLog.d(e);
            return "";
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [X.0Gyo] */
    public static float LJIILJJIL(Context context) {
        AudioManager audioManager;
        int iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume;
        int iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume2;
        double d;
        if (C0HKT.LJ(EngineGlobalConfig.getInstance().LJIIL, 256L)) {
            if (!C437440Gyp.LIZJ) {
                try {
                    if (!C437440Gyp.LIZ(context)) {
                        final AudioManager audioManager2 = C437440Gyp.LIZ;
                        C437440Gyp.LIZLLL = new BroadcastReceiver(audioManager2) { // from class: X.0Gyo
                            public final WeakReference<AudioManager> LIZ;
                            public AsyncContext _async_context;

                            @Override // android.content.BroadcastReceiver
                            public final void onReceive(Context context2, Intent intent) {
                                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                                try {
                                    LIZ(intent);
                                } finally {
                                    CallbackContextCarrier.restore(zReplay);
                                }
                            }

                            {
                                this.LIZ = new WeakReference<>(audioManager2);
                            }

                            public final void LIZ(Intent intent) {
                                int iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume3;
                                AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                                LocationManagerLancet.dealWithLocationEnableChanged(intent);
                                if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                                    PlayerJatoHelper.onReceiverReceive();
                                }
                                try {
                                    if ("android.media.VOLUME_CHANGED_ACTION".equals(intent.getAction()) && intent.getIntExtra("android.media.EXTRA_VOLUME_STREAM_TYPE", -1) == 3 && this.LIZ.get() != null && (iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume3 = GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume(this.LIZ.get(), 3)) >= 0) {
                                        C437440Gyp.LIZIZ = iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume3;
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.tt.ut.aud74", "com_ss_ttvideoengine_utils_AudioUtils$OnVolumeChangeListener__onReceive$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                                    C437440Gyp.LIZIZ = -1;
                                }
                            }
                        };
                        IntentFilter intentFilter = new IntentFilter();
                        intentFilter.addAction("android.media.VOLUME_CHANGED_ACTION");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, C437440Gyp.LIZLLL, intentFilter);
                        C437440Gyp.LIZJ = true;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.tt.ut.aud20", "registerVolumeChangedListener", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            if (!C437440Gyp.LIZ(context)) {
                try {
                    if (C437440Gyp.LIZIZ < 0 || !C437440Gyp.LIZJ) {
                        if (!C437440Gyp.LIZ(context)) {
                            try {
                                iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume2 = GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume(C437440Gyp.LIZ, 3);
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.tt.ut.aud20", "gstr1vo", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            C437440Gyp.LIZIZ = iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume2;
                        } else {
                            iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume2 = -1;
                            C437440Gyp.LIZIZ = iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume2;
                        }
                    }
                    d = C437440Gyp.LIZIZ;
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.tt.ut.aud20", "getVolumeInner", "java/lang/Exception", ProfileManager.VERSION);
                }
            } else {
                d = 0.0d;
            }
            return (float) d;
        }
        if (context == null) {
            return 0.0f;
        }
        int i = 0;
        try {
            audioManager = (AudioManager) context.getSystemService("audio");
        } catch (Exception e4) {
            CatcherTrace.reportThrowable(e4, "c.s.tt.ut.ttv17", "gvo", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (audioManager != null) {
            iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume = GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume(audioManager, 3);
            if (iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume < 0) {
            }
            return i;
        }
        iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume = 0;
        i = iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume;
        return i;
    }

    public static boolean LJIILLIIL(String[] strArr) {
        if (strArr.length > 0) {
            for (String str : strArr) {
                if (!TextUtils.isEmpty(str)) {
                    if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("----start check url:");
                        sb.append(str);
                        TTVideoEngineLog.d("isTranscodeUrl", StringBuilderCache.release(sb));
                    }
                    String queryParameter = Uri.parse(str).getQueryParameter("btag");
                    if (TextUtils.isEmpty(queryParameter)) {
                        TTVideoEngineLog.d("isTranscodeUrl", "get query value is null");
                    } else {
                        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("get query value is:");
                            sb2.append(queryParameter);
                            TTVideoEngineLog.d("isTranscodeUrl", StringBuilderCache.release(sb2));
                        }
                        if (!TextUtils.isEmpty(queryParameter) && queryParameter.matches("^[A-Fa-f0-9]+$")) {
                            BigInteger bigInteger = new BigInteger(queryParameter, 16);
                            BigInteger bigInteger2 = new BigInteger("80000", 16);
                            if (bigInteger.and(bigInteger2).compareTo(bigInteger2) == 0) {
                                TTVideoEngineLog.d("isTranscodeUrl", "end url is transcoded");
                                return true;
                            }
                            TTVideoEngineLog.d("isTranscodeUrl", "****end url is not transcoded");
                        } else {
                            TTVideoEngineLog.d("isTranscodeUrl", "not hex string");
                        }
                    }
                }
            }
        }
        return false;
    }

    public static Class<?> LJIIJ(int i, String str) throws Exception {
        if (i >= 0 && !TextUtils.isEmpty(str)) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str);
        }
        throw new Exception("pluginName or/and className is empty");
    }

    public static String LJIIZILJ(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (context != null) {
            String strLJIIIZ = LJIIIZ(context);
            if (!TextUtils.isEmpty(strLJIIIZ)) {
                str.replace(strLJIIIZ, "");
            }
        }
        return LJIJ(str);
    }

    public static long LJIL(String str, Map map) {
        Object obj;
        if (map == null) {
            obj = null;
        } else {
            obj = map.get(str);
        }
        if (obj instanceof Long) {
            return ((Long) obj).longValue();
        }
        return 0L;
    }

    public static String LJIIIIZZ(long j, String str) {
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
            sb.append("T");
        }
        sb.append(j);
        sb.append("T");
        sb.append(Integer.toString((int) (Math.random() * 65535.0d)));
        return sb.toString();
    }

    public static String LIZIZ(String str, String str2) {
        if (!TextUtils.isEmpty(str) && Pattern.matches("^([A-Za-z0-9+/]{4})*([A-Za-z0-9+/]{4}|[A-Za-z0-9+/]{3}=|[A-Za-z0-9+/]{2}==)$", str)) {
            try {
                byte[] bArrDecode = Base64.decode(str, 0);
                if (TextUtils.isEmpty(str2)) {
                    return new String(bArrDecode, "utf-8");
                }
                return C0INJ.LIZIZ(bArrDecode, Base64.decode(str2, 0));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.tt.ut.tth", "bas2dec", "java/lang/Throwable", ProfileManager.VERSION);
                TTVideoEngineLog.d("TTHelper", th.toString());
                return "";
            }
        }
        return str;
    }

    public static List<String> LJIILIIL(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] strArrSplit = str.split("[?]");
        if (strArrSplit.length < 2) {
            return null;
        }
        String str3 = strArrSplit[0];
        String str4 = strArrSplit[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str2);
        sb.append("=");
        int iIndexOf = str4.indexOf(StringBuilderCache.release(sb));
        if (iIndexOf == -1) {
            return null;
        }
        arrayList.add(str3);
        arrayList.add("?");
        arrayList.add(str4.substring(0, iIndexOf));
        int iIndexOf2 = str4.indexOf("&", iIndexOf);
        if (iIndexOf2 == -1) {
            arrayList.add(str4.substring(iIndexOf));
            return arrayList;
        }
        arrayList.add(str4.substring(iIndexOf, iIndexOf2));
        arrayList.add(str4.substring(iIndexOf2));
        return arrayList;
    }

    public static double LJJ(double d, String str, JSONObject jSONObject) {
        String strOptString = jSONObject.optString(str);
        if (TextUtils.isEmpty(strOptString)) {
            return d;
        }
        try {
            return Double.parseDouble(strOptString);
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.s.tt.ut.tth", "safpadou1", "java/lang/NumberFormatException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return d;
        }
    }

    public static String LJIJI(String str, String str2, String str3) {
        List<String> listLJIILIIL = LJIILIIL(str, str2);
        if (listLJIILIIL != null) {
            ArrayList arrayList = (ArrayList) listLJIILIIL;
            if (arrayList.size() != 0) {
                StringBuilder sb = new StringBuilder();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    String str4 = (String) it.next();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(str2);
                    sb2.append("=");
                    if (str4.startsWith(StringBuilderCache.release(sb2))) {
                        sb.append(str2);
                        sb.append("=");
                        sb.append(str3);
                    } else {
                        sb.append(str4);
                    }
                }
                return sb.toString();
            }
            return str;
        }
        return str;
    }
}
