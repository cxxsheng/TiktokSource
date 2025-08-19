package com.bytedance.common.profilesdk.core;

import O.O;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.AppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.profilesdk.util.FileUtils;
import com.bytedance.common.profilesdk.util.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.Constants;
import dalvik.system.BaseDexClassLoader;
import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes3.dex */
public class CompileOptionsProvider {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x018b: IF  (r7 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:110:0x0190 (LINE:459147), block:B:108:0x018b */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0192 A[Catch: IOException -> 0x0196, TRY_LEAVE, TryCatch #3 {IOException -> 0x0196, blocks: (B:109:0x018d, B:111:0x0192), top: B:118:0x018d }] */
    /* JADX WARN: Removed duplicated region for block: B:138:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static long getImageBaseAddress() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 413
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.common.profilesdk.core.CompileOptionsProvider.getImageBaseAddress():long");
    }

    public static boolean isDelegateLastClassLoaderName(String str) {
        return "dalvik.system.DelegateLastClassLoader".equals(str);
    }

    public static List<String> arrayToList(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            arrayList.add(str);
        }
        return arrayList;
    }

    public static String getValue(String str) {
        if (str != null && str.length() != 0) {
            int iIndexOf = str.indexOf("=");
            if (iIndexOf > 0) {
                return str.substring(iIndexOf + 1);
            }
            return null;
        }
        return str;
    }

    public static boolean isPathClassLoaderName(String str) {
        if (str != null && !"dalvik.system.PathClassLoader".equals(str) && !"dalvik.system.DexClassLoader".equals(str)) {
            return false;
        }
        return true;
    }

    public static String encodeClasspath(String[] strArr) {
        if (strArr != null && strArr.length != 0) {
            StringBuilder sb = new StringBuilder();
            for (String str : strArr) {
                if (sb.length() != 0) {
                    sb.append(Constants.COLON_SEPARATOR);
                }
                sb.append(str);
            }
            return sb.toString();
        }
        return "";
    }

    public static String[] createCompileOptionsLegacy(String[] strArr) {
        String strBuildImagePath = "";
        int i = 0;
        int i2 = -1;
        String value = "";
        for (int i3 = 0; i3 < strArr.length; i3++) {
            String str = strArr[i3];
            if (str.contains("--compiler-filter=")) {
                i++;
                value = getValue(str);
                i2 = i3;
            } else if (str.contains("--oat-location=")) {
                strBuildImagePath = buildImagePath(str, ".dex");
            } else if (str.contains("--oat-file=")) {
                strBuildImagePath = buildImagePath(str, ".dex");
            }
        }
        if (i != 0 && i <= 1 && strBuildImagePath != null) {
            String[] strArr2 = new String[strArr.length + 1];
            int i4 = 0;
            for (int i5 = 0; i5 < strArr.length; i5++) {
                String str2 = strArr[i5];
                if (i5 != i2) {
                    strArr2[i4] = str2;
                    i4++;
                } else {
                    int i6 = i4 + 1;
                    strArr2[i4] = "--compiler-filter=speed";
                    i4 = i6 + 1;
                    strArr2[i6] = strBuildImagePath;
                }
            }
            return strArr2;
        }
        Logger.d(String.format("createCompileOptionsLegacy failed, provideFilterCount %d, compileFilter %s, imagePath %s", Integer.valueOf(i), value, strBuildImagePath));
        return strArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00cd A[PHI: r5
      0x00cd: PHI (r5v1 java.lang.String) = 
      (r5v0 java.lang.String)
      (r5v0 java.lang.String)
      (r5v0 java.lang.String)
      (r5v0 java.lang.String)
      (r5v3 java.lang.String)
     binds: [B:27:0x0065, B:28:0x0067, B:30:0x006d, B:32:0x0075, B:41:0x00c9] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String[] createCompileOptions(java.lang.String[] r14) {
        /*
            Method dump skipped, instructions count: 269
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.common.profilesdk.core.CompileOptionsProvider.createCompileOptions(java.lang.String[]):java.lang.String[]");
    }

    public static Object readField(Field field, Object obj) throws SecurityException {
        if (!field.isAccessible()) {
            field.setAccessible(true);
        }
        return field.get(obj);
    }

    public static String encodeClasspath(String str, String str2) {
        if (!str.isEmpty()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(Constants.COLON_SEPARATOR);
            sb.append(str2);
            return StringBuilderCache.release(sb);
        }
        return str2;
    }

    public static String buildImagePath(String str, String str2) {
        String value = getValue(str);
        if (value != null && value.lastIndexOf(str2) >= 0) {
            String strSubstring = value.substring(0, value.lastIndexOf(str2));
            if (strSubstring.length() > 0) {
                return String.format("%s%s%s", "--app-image-file=", strSubstring, ".art");
            }
        }
        return null;
    }

    public static String encodeClassLoader(String str, String str2) {
        String str3;
        if (isPathClassLoaderName(str2)) {
            str3 = "PCL";
        } else if (isDelegateLastClassLoaderName(str2)) {
            str3 = "DLC";
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Unsupported classLoaderName: ");
            sb.append(str2);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str3);
        sb2.append("[");
        sb2.append(str);
        sb2.append("]");
        return StringBuilderCache.release(sb2);
    }

    public static Object readField(Object obj, String str) throws NoSuchMethodException, SecurityException {
        Class<?> cls = obj.getClass();
        Method declaredMethod = Class.class.getDeclaredMethod("getDeclaredField", String.class);
        declaredMethod.setAccessible(true);
        Field field = (Field) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, cls, new Object[]{str});
        if (field != null) {
            return readField(field, obj);
        }
        return null;
    }

    public static List<String> addImagePath(List<String> list, String str) {
        boolean z;
        if (str != null) {
            z = true;
        } else {
            z = false;
        }
        String strRelease = null;
        String value = null;
        for (String str2 : list) {
            if (str2.contains("--dex-file=")) {
                value = getValue(str2);
            } else if (str2.contains("--oat-file=") || str2.startsWith("--oat-location=")) {
                String value2 = getValue(str2);
                if (value2.endsWith(".odex")) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("--app-image-file=");
                    sb.append(value2.replaceAll(".odex", ".art"));
                    strRelease = StringBuilderCache.release(sb);
                } else if (value2.endsWith(".dex")) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("--app-image-file=");
                    sb2.append(value2.replaceAll(".dex", ".art"));
                    strRelease = StringBuilderCache.release(sb2);
                }
            }
        }
        if (strRelease != null) {
            list.add(strRelease);
        }
        if (z) {
            int iLastIndexOf = value.lastIndexOf("/");
            if (iLastIndexOf > 0) {
                String str3 = String.format("%s%s/oat%s%s", "--profile-file=", value.substring(0, iLastIndexOf), value.substring(iLastIndexOf), ".prof");
                String value3 = getValue(str3);
                if (value3 != null) {
                    File file = new File(value3);
                    if (!file.exists() || file.length() == 0) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("createCompileOptions failed s2, profilePath not exist: ");
                        sb3.append(value3);
                        sb3.append("\n");
                        sb3.append(str3);
                        Logger.d(StringBuilderCache.release(sb3));
                        return list;
                    }
                }
                list.add("--compiler-filter=speed-profile");
                list.add(str3);
            }
            return list;
        }
        list.add("--compiler-filter=speed");
        return list;
    }

    public static String buildClassLoaderContext(ClassLoader classLoader, String str) {
        if (classLoader == null) {
            return "&";
        }
        try {
            Field declaredField = BaseDexClassLoader.class.getDeclaredField("pathList");
            declaredField.setAccessible(true);
            Object[] objArr = (Object[]) readField(declaredField.get(classLoader), "dexElements");
            if (objArr == null) {
                return "&";
            }
            LinkedList linkedList = new LinkedList();
            Logger.d(O.C("dexElements : ", Arrays.toString(objArr)));
            for (Object obj : objArr) {
                File file = (File) readField(obj, AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
                if (file != null && !FileUtils.pathEquals(file, new File(str))) {
                    linkedList.add(file.getAbsolutePath());
                }
            }
            String strEncodeClassLoader = encodeClassLoader(encodeClasspath((String[]) linkedList.toArray(new String[0])), classLoader.getClass().getName());
            new StringBuilder();
            Logger.d(O.C("classLoaderContext : ", strEncodeClassLoader));
            return strEncodeClassLoader;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.pro41.co.CompileOptionsProvider", "buildClassLoaderContext", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            Logger.d(O.C("buildClassLoaderContext error : ", e.toString()));
            return "&";
        }
    }

    public static List<String> getCompileOptions(String str, String str2, String str3, String str4) {
        ArrayList arrayList = new ArrayList();
        int i = Build.VERSION.SDK_INT;
        if (i >= 24) {
            arrayList.add("--runtime-arg");
            arrayList.add("-classpath");
            arrayList.add("--runtime-arg");
            arrayList.add("&");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("--instruction-set=");
        sb.append(AppContext.getInstructionSet());
        arrayList.add(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("--dex-file=");
        sb2.append(str);
        arrayList.add(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("--oat-file=");
        sb3.append(str2);
        arrayList.add(StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("--app-image-file=");
        sb4.append(str2.substring(0, str2.lastIndexOf(".")));
        sb4.append(".art");
        arrayList.add(StringBuilderCache.release(sb4));
        if (i >= 27) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("--class-loader-context=");
            sb5.append(str3);
            arrayList.add(StringBuilderCache.release(sb5));
        }
        if (str4 != null && FileUtils.isFileValid(new File(str4))) {
            arrayList.add("--compiler-filter=speed-profile");
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("--profile-file=");
            sb6.append(str4);
            arrayList.add(StringBuilderCache.release(sb6));
        } else {
            arrayList.add("--compiler-filter=speed");
        }
        if ((AppContext.getContext().getApplicationInfo().flags & 2) != 0) {
            arrayList.add("--debuggable");
        }
        long imageBaseAddress = getImageBaseAddress();
        if (imageBaseAddress != 0) {
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("--base=0x");
            sb7.append(Long.toHexString(imageBaseAddress));
            arrayList.add(StringBuilderCache.release(sb7));
        }
        return arrayList;
    }
}
