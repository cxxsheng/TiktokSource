package com.bytedance.ies.ugc.aweme.plugin.v2.ext;

import X.C0K40;
import com.bytedance.ies.ugc.aweme.plugin.v2.PluginLoadTask;
import com.bytedance.ies.ugc.aweme.plugin.v2.SPILoadTask;
import com.bytedance.ies.ugc.aweme.plugin.v2.service.IPluginService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class Hive {
    public static final Hive INSTANCE = new Hive();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(77));

    public static IPluginService LIZ() {
        return (IPluginService) LIZ.getValue();
    }

    public static Object LIZIZ(Class clz) {
        Intrinsics.checkNotNullParameter(clz, "clz");
        return LIZ().LJFF(clz);
    }

    public static boolean LIZJ(String pluginName) {
        Intrinsics.checkNotNullParameter(pluginName, "pluginName");
        return LIZ().LIZLLL(pluginName);
    }

    public final PluginLoadTask getPlugin(String targetPackageName) {
        Intrinsics.checkNotNullParameter(targetPackageName, "targetPackageName");
        return LIZ().LIZIZ(targetPackageName, "default");
    }

    public final boolean isSoReady(String so) {
        Intrinsics.checkNotNullParameter(so, "so");
        return LIZ().LIZJ(so);
    }

    public final <T> SPILoadTask<T> loadService(Class<T> clz) {
        Intrinsics.checkNotNullParameter(clz, "clz");
        return LIZ().LIZ(clz, "default");
    }

    public static boolean LIZLLL(String fromLib, String searchForLib) {
        Intrinsics.checkNotNullParameter(fromLib, "fromLib");
        Intrinsics.checkNotNullParameter(searchForLib, "searchForLib");
        return LIZ().LJII(fromLib, searchForLib);
    }

    public final <T> void loadServiceByUser(Class<T> clz, String track, Function2<? super T, ? super String, Unit> onSuccess) {
        Intrinsics.checkNotNullParameter(clz, "clz");
        Intrinsics.checkNotNullParameter(track, "track");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        loadService(clz).addOnSuccess(new C0K40(onSuccess)).requireByUser(track);
    }

    public final <T> void prepareService(Class<T> clz, String track, Function2<? super T, ? super String, Unit> onSuccess) {
        Intrinsics.checkNotNullParameter(clz, "clz");
        Intrinsics.checkNotNullParameter(track, "track");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        loadService(clz).addOnSuccess(new C0K40(onSuccess)).justPrepare(track);
    }
}
