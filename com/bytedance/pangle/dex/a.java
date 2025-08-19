package com.bytedance.pangle.dex;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pangle.d.c;
import com.bytedance.pangle.e.b;
import com.bytedance.pangle.e.g;
import com.xiaomi.mipush.sdk.Constants;
import dalvik.system.DexFile;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.zip.ZipFile;

/* loaded from: classes3.dex */
public final class a {
    public static volatile int a;
    public static volatile Constructor<?> b;

    public static Object a(Constructor<?> constructor, Object... objArr) {
        try {
            return constructor.newInstance(objArr);
        } catch (Exception unused) {
            return null;
        }
    }

    public static Object[] a(String str, int i) throws IOException {
        ArrayList arrayList = new ArrayList();
        String[] strArrSplit = g.a(str, i).split(Constants.COLON_SEPARATOR);
        String strC = c.c(str, i);
        for (String str2 : strArrSplit) {
            Object objNative_load_direct_dex = DirectDex.native_load_direct_dex(str2);
            if (objNative_load_direct_dex == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strC);
                sb.append(File.separator);
                sb.append(b.a(str2));
                objNative_load_direct_dex = DexFile.loadDex(str2, StringBuilderCache.release(sb), 0);
            }
            arrayList.add(a(new File(str2), objNative_load_direct_dex));
        }
        return arrayList.toArray();
    }

    public static Object a(File file, Object obj) throws NoSuchMethodException, SecurityException {
        Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
        int i = a;
        Constructor<?> constructor = b;
        if (constructor == null) {
            try {
                clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("dalvik.system.DexPathList$Element");
            } catch (Exception unused) {
            }
        } else {
            clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = null;
        }
        if (constructor == null) {
            try {
                constructor = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getConstructor(File.class, Boolean.TYPE, File.class, DexFile.class);
                constructor.setAccessible(true);
                i = 8;
            } catch (Exception unused2) {
                constructor = null;
            }
        }
        if (constructor == null) {
            try {
                constructor = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getConstructor(File.class, ZipFile.class, DexFile.class);
                constructor.setAccessible(true);
                i = 4;
            } catch (Exception unused3) {
                constructor = null;
            }
        }
        if (constructor == null) {
            try {
                constructor = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getConstructor(File.class, File.class, DexFile.class);
                constructor.setAccessible(true);
                i = 2;
            } catch (Exception unused4) {
                constructor = null;
            }
        }
        if (constructor == null) {
            try {
                constructor = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getConstructor(File.class, Boolean.TYPE, File.class, DexFile.class);
                constructor.setAccessible(true);
                i = 1;
            } catch (Exception unused5) {
                constructor = null;
            }
        }
        b = constructor;
        a = i;
        if (i != 1) {
            if (i != 2 && i != 4) {
                if (i != 8) {
                    return null;
                }
            } else {
                return a(constructor, file, null, obj);
            }
        }
        return a(constructor, file, Boolean.FALSE, null, obj);
    }
}
