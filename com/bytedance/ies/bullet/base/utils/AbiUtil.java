package com.bytedance.ies.bullet.base.utils;

import O.O;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.lang.reflect.Field;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class AbiUtil {
    public static volatile String LIZ;
    public static final Map<String, Integer> LIZIZ;
    public static final Map<String, Field> LIZJ;

    public static String getHostAbi() {
        if (LIZ == null) {
            synchronized (AbiUtil.class) {
                if (LIZ == null) {
                    LIZ = LIZJ();
                }
            }
        }
        return LIZ;
    }

    static {
        HashMap map = new HashMap();
        LIZIZ = map;
        LIZJ = new HashMap();
        map.put("armeabi", 32);
        map.put("armeabi-v7a", 32);
        map.put("arm64-v8a", 64);
        map.put("x86", 32);
        map.put("x86_64", 64);
        map.put("mips", 32);
        map.put("mips64", 64);
        LIZ = LIZJ();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0098 A[Catch: all -> 0x00a9, TryCatch #6 {all -> 0x00a9, blocks: (B:8:0x0054, B:11:0x006d, B:20:0x0087, B:22:0x0098, B:16:0x007a, B:18:0x0081), top: B:62:0x0054, inners: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZJ() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 308
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.bullet.base.utils.AbiUtil.LIZJ():java.lang.String");
    }

    public static Map<String, List<ZipEntry>> LIZIZ(ZipFile zipFile) {
        boolean zMatches;
        String[] strArrSplit;
        HashMap map = new HashMap();
        Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
        Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^lib/[^/]+/lib[^/]+.so$");
        while (enumerationEntries.hasMoreElements()) {
            ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
            if (!zipEntryNextElement.isDirectory()) {
                try {
                    zMatches = patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile.matcher(zipEntryNextElement.getName()).matches();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.bul.ba.ut.AbiUtil", "getAllSoZipEntries", "java/lang/Exception", ProfileManager.VERSION);
                    zMatches = false;
                }
                if (zMatches && (strArrSplit = zipEntryNextElement.getName().split(File.separator)) != null && strArrSplit.length >= 2) {
                    String str = strArrSplit[strArrSplit.length - 2];
                    if (((HashMap) LIZIZ).containsKey(str)) {
                        if (map.get(str) == null) {
                            map.put(str, new LinkedList());
                        }
                        ((List) map.get(str)).add(zipEntryNextElement);
                    }
                }
            }
        }
        return map;
    }

    public static Object LIZLLL(Object obj) throws NoSuchFieldException, SecurityException {
        Field declaredField;
        if (obj != null) {
            Class<?> superclass = obj.getClass();
            if (!TextUtils.isEmpty("primaryCpuAbi")) {
                new StringBuilder();
                String strC = O.C(superclass.toString(), "#primaryCpuAbi");
                Map<String, Field> map = LIZJ;
                synchronized (map) {
                    declaredField = (Field) ((HashMap) map).get(strC);
                }
                if (declaredField == null) {
                    while (true) {
                        if (superclass != null) {
                            try {
                                declaredField = superclass.getDeclaredField("primaryCpuAbi");
                                if (!declaredField.isAccessible()) {
                                    declaredField.setAccessible(true);
                                }
                                Map<String, Field> map2 = LIZJ;
                                synchronized (map2) {
                                    ((HashMap) map2).put(strC, declaredField);
                                }
                                break;
                            } catch (NoSuchFieldException e) {
                                CatcherTrace.reportThrowable(e, "c.b.ie.bul.ba.ut.AbiUtil", "gfie", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
                                superclass = superclass.getSuperclass();
                            }
                        } else {
                            declaredField = null;
                            break;
                        }
                    }
                } else if (!declaredField.isAccessible()) {
                    declaredField.setAccessible(true);
                }
                if (declaredField == null) {
                    return null;
                }
                if (!declaredField.isAccessible()) {
                    declaredField.setAccessible(true);
                }
                return declaredField.get(obj);
            }
            throw new IllegalArgumentException("The field name must not be blank");
        }
        throw new IllegalArgumentException("target object must not be null");
    }

    public static void LIZ(String str, String str2, JSONObject jSONObject) throws JSONException {
        try {
            jSONObject.put(str, str2);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.ba.ut.AbiUtil", "acat", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
