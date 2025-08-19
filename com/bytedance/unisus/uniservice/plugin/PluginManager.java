package com.bytedance.unisus.uniservice.plugin;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.unisus.uniservice.ErrorCodeException;
import java.io.File;
import java.nio.ByteBuffer;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;

/* loaded from: classes4.dex */
public final class PluginManager {
    public static final PluginManager INSTANCE = new PluginManager();

    @JvmStatic
    public static final native void cleanUnusedPlugins(int i, int i2);

    @JvmStatic
    public static final native void deleteAll();

    @JvmStatic
    public static final native void downloadDebug(String str, String str2, String str3, Function1<? super ErrorCodeException, Unit> function1);

    @JvmStatic
    public static final native String dumpCloudConfig();

    @JvmStatic
    public static final native long getCleanableSize(int i, int i2);

    @JvmStatic
    public static final native boolean hasLocalPkg(String str, String str2);

    @JvmStatic
    public static final native String mapIndustrySdkComponent(String str);

    @JvmStatic
    public static final native String mapIndustrySdkPath(String str);

    @JvmStatic
    public static final native boolean nativeCheckIndustryPluginVersion(long j, String str);

    @JvmStatic
    public static final native void nativeClosePluginGroup(long j);

    @JvmStatic
    public static final native long nativeCreatePluginGroup(ByteBuffer byteBuffer);

    @JvmStatic
    public static final native int nativeGetFileState(long j, String str, String str2);

    @JvmStatic
    public static final native int nativeGetPkgState(long j, String str);

    @JvmStatic
    public static final native Object nativeOpenFromGroup(long j, String str);

    @JvmStatic
    public static final native void nativePrefetchPlugins(long j, String[] strArr, Function1<? super ByteBuffer, Unit> function1);

    @JvmStatic
    public static final native void nativeUseRemotePlugin(long j, String str, String str2);

    @JvmStatic
    public static final native void nativeWaitForFile(long j, String str, String str2, Function1<? super ErrorCodeException, Unit> function1);

    @JvmStatic
    public static final native void prefetchConfig();

    @JvmStatic
    public static final native void setHostConfig(String str);

    public final File getDir(Context context) {
        return new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context), "unisus/plugins");
    }
}
