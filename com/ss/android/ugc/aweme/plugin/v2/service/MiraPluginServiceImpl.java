package com.ss.android.ugc.aweme.plugin.v2.service;

import X.AbstractC2319671FkI;
import X.C2319651FkG;
import X.C458920HsN;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.plugin.monitor.PluginMonitorEntrance;
import com.bytedance.ies.ugc.aweme.plugin.v2.service.IPluginService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.core.PluginClassLoader;
import com.bytedance.mira.plugin.PluginLoader;
import com.bytedance.mira.plugin.linker.NSLinker;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.plugin.common.util.PluginLogger;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class MiraPluginServiceImpl extends AbstractC2319671FkI {
    public static volatile MiraPluginServiceImpl LIZIZ;

    public static MiraPluginServiceImpl LJIIJ() {
        if (LIZIZ == null) {
            synchronized (MiraPluginServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new MiraPluginServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    public static IPluginService LJIIIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPluginService.class, false);
        if (serviceFromMap != null) {
            return (IPluginService) serviceFromMap;
        }
        return LJIIJ();
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.service.IPluginService
    public final boolean LIZLLL(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return C2319651FkG.LJFF(packageName);
    }

    @Override // X.AbstractC2319671FkI, com.bytedance.ies.ugc.aweme.plugin.v2.service.IPluginService
    public final <T> T LJFF(Class<T> clz) {
        Intrinsics.checkNotNullParameter(clz, "clz");
        T t2 = (T) super.LJFF(clz);
        if (t2 != null) {
            PluginMonitorEntrance.LIZIZ(clz, "get_service_or_null");
        }
        return t2;
    }

    public static ClassLoader LJIIJJI(String str) {
        if (Intrinsics.areEqual(str, AppContextManager.INSTANCE.getApplicationContext().getPackageName())) {
            return AppContextManager.class.getClassLoader();
        }
        PluginClassLoader pluginClassLoader = PluginLoader.sCachedPluginClassLoader.get(str);
        if (pluginClassLoader == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Mira.getPluginClassLoader return null of package:");
            sb.append(str);
            PluginLogger.e("getClassLoader", StringBuilderCache.release(sb));
            return null;
        }
        return C458920HsN.LIZ(pluginClassLoader);
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.v2.service.IPluginService
    public final boolean LJII(String fromLib, String searchForLib) {
        Intrinsics.checkNotNullParameter(fromLib, "fromLib");
        Intrinsics.checkNotNullParameter(searchForLib, "searchForLib");
        String strLJIIIIZZ = AbstractC2319671FkI.LJIIIIZZ(fromLib);
        if (strLJIIIIZZ == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("找不到fromLib(");
            sb.append(fromLib);
            sb.append(")的归属");
            PluginLogger.LIZ("linkNativeLibs", StringBuilderCache.release(sb), new RuntimeException());
            return false;
        }
        String strLJIIIIZZ2 = AbstractC2319671FkI.LJIIIIZZ(searchForLib);
        if (strLJIIIIZZ2 == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("找不到searchForLib(");
            sb2.append(searchForLib);
            sb2.append(")的归属");
            PluginLogger.LIZ("linkNativeLibs", StringBuilderCache.release(sb2), new RuntimeException());
            return false;
        }
        ClassLoader classLoaderLJIIJJI = LJIIJJI(strLJIIIIZZ);
        if (classLoaderLJIIJJI == null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("fromLib(");
            sb3.append(fromLib);
            sb3.append(")不可用");
            PluginLogger.e("linkNativeLibs", StringBuilderCache.release(sb3));
            return false;
        }
        ClassLoader classLoaderLJIIJJI2 = LJIIJJI(strLJIIIIZZ2);
        if (classLoaderLJIIJJI2 == null) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("searchForLib(");
            sb4.append(searchForLib);
            sb4.append(")不可用");
            PluginLogger.e("linkNativeLibs", StringBuilderCache.release(sb4));
            return false;
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("已成功获取fromLib(");
        sb5.append(fromLib);
        sb5.append(")、searchForLib(");
        sb5.append(searchForLib);
        sb5.append(")的Classloader，开始link");
        PluginLogger.LIZJ("linkNativeLibs", StringBuilderCache.release(sb5));
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("lib");
        sb6.append(searchForLib);
        sb6.append(".so");
        return NSLinker.linkNameSpace(classLoaderLJIIJJI, classLoaderLJIIJJI2, CollectionsKt__CollectionsJVMKt.listOf(StringBuilderCache.release(sb6)));
    }
}
