package com.bytedance.ies.android.rifle.utils;

import android.content.Context;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import java.io.File;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes3.dex */
public final class RifleUtils {
    public static final /* synthetic */ KProperty[] LIZ;
    public static final List<String> LIZIZ;
    public static final Lazy LIZJ;
    public static final RifleUtils LIZLLL;

    public static Gson LIZIZ() {
        Lazy lazy = LIZJ;
        KProperty[] kPropertyArr = LIZ;
        return (Gson) lazy.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(RifleUtils.class), "gson", "getGson()Lcom/google/gson/Gson;");
        Reflection.property1(propertyReference1Impl);
        LIZ = new KProperty[]{propertyReference1Impl};
        LIZLLL = new RifleUtils();
        LIZIZ = CollectionsKt__CollectionsJVMKt.listOf("ecom_prefix");
        new ConcurrentHashMap();
        LIZJ = LazyKt__LazyJVMKt.lazy((RifleUtils$gson$2) new Function0<Gson>() { // from class: com.bytedance.ies.android.rifle.utils.RifleUtils$gson$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Gson invoke() {
                return new Gson();
            }
        });
    }

    public static File LIZ(Context context) {
        if (context == null) {
            return null;
        }
        if (Build.VERSION.SDK_INT >= 30 && context.getApplicationInfo().targetSdkVersion >= 30) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context, null);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory();
    }

    public static boolean LIZJ(File file) {
        boolean zIsDirectory = false;
        if (file == null) {
            return false;
        }
        try {
            if (!file.exists() && !file.mkdirs()) {
                return false;
            }
            zIsDirectory = file.isDirectory();
            return zIsDirectory;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.ut.RifleUtils", "isValidDirectory", "java/lang/Exception", ProfileManager.VERSION);
            return zIsDirectory;
        }
    }
}
