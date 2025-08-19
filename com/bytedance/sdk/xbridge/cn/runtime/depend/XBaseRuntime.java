package com.bytedance.sdk.xbridge.cn.runtime.depend;

import X.C0KT5;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.GeckoClientManager;
import com.bytedance.geckox.OptionCheckUpdateParams;
import com.bytedance.geckox.model.CheckRequestBodyModel;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class XBaseRuntime {
    public static final XBaseRuntime INSTANCE = new XBaseRuntime();
    public static IHostLogDepend LIZ;
    public static IHostMediaDepend LIZIZ;
    public static IHostMediaDependV2 LIZJ;
    public static C0KT5 LIZLLL;
    public static IHostOpenDepend LJ;
    public static IHostContextDepend LJFF;
    public static IHostStyleUIDepend LJI;
    public static IHostRouterDepend LJII;
    public static IHostUserDepend LJIIIIZZ;
    public static IHostNetworkDepend LJIIIZ;
    public static IHostNetworkDependV2 LJIIJ;
    public static IHostPureNetworkDepend LJIIJJI;
    public static IHostPermissionDepend LJIIL;
    public static IHostPermissionDependV2 LJIILIIL;
    public static IHostLocationPermissionDepend LJIILJJIL;
    public static IHostExternalStorageDepend LJIILL;
    public static IHostSystemActionDepend LJIILLIIL;
    public static IHostHeadSetDepend LJIIZILJ;
    public static IHostALogDepend LJIJ;
    public static IHostMemoryWaringDepend LJIJI;
    public static IHostCacheDepend LJIJJ;
    public static IHostCalendarDepend LJIJJLI;
    public static IHostLogDependV2 LJIL;
    public static IHostGeckoDepend hostGeckoDepend;
    public static IHostThreadPoolExecutorDepend hostThreadPoolExecutorDepend;

    public final IHostContextDepend getHostContextDepend() {
        return LJFF;
    }

    public final IHostLogDepend getHostLogDepend() {
        return LIZ;
    }

    public static IHostGeckoDepend LIZ() {
        IHostGeckoDepend iHostGeckoDepend = hostGeckoDepend;
        if (iHostGeckoDepend == null) {
            return new IHostGeckoDepend() { // from class: X.0p1o
                @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostGeckoDepend
                public final Unit LIZ(String accessKey, String channel, C1499960p1j getGeckoInfoCallback) {
                    Intrinsics.checkNotNullParameter(accessKey, "accessKey");
                    Intrinsics.checkNotNullParameter(channel, "channel");
                    Intrinsics.checkNotNullParameter(getGeckoInfoCallback, "getGeckoInfoCallback");
                    Triple<Boolean, Long, Long> tripleLIZ = C1557440qWR.LIZ(accessKey, channel);
                    Boolean first = tripleLIZ.getFirst();
                    if (!first.booleanValue()) {
                        getGeckoInfoCallback.LIZ(new C1499990p1m(first.booleanValue()));
                    } else {
                        Long second = tripleLIZ.getSecond();
                        String strValueOf = String.valueOf(tripleLIZ.getThird());
                        C1499990p1m c1499990p1m = new C1499990p1m(first.booleanValue());
                        c1499990p1m.LIZIZ = second;
                        c1499990p1m.LIZJ = strValueOf;
                        getGeckoInfoCallback.LIZ(c1499990p1m);
                    }
                    return Unit.INSTANCE;
                }

                @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostGeckoDepend
                public final Unit LIZIZ(String accessKey, String channel, C1500060p1t updateGeckoCallback, boolean z) {
                    Intrinsics.checkNotNullParameter(accessKey, "accessKey");
                    Intrinsics.checkNotNullParameter(channel, "channel");
                    Intrinsics.checkNotNullParameter(updateGeckoCallback, "updateGeckoCallback");
                    GeckoClient geckoClientFromRegister = GeckoClientManager.INSTANCE.getGeckoClientFromRegister(accessKey);
                    if (geckoClientFromRegister == null) {
                        return null;
                    }
                    OptionCheckUpdateParams optionCheckUpdateParams = new OptionCheckUpdateParams();
                    optionCheckUpdateParams.setLazyUpdate(true);
                    optionCheckUpdateParams.setListener(new C1019150cWE(updateGeckoCallback, channel, accessKey));
                    optionCheckUpdateParams.setEnableDownloadAutoRetry(z);
                    optionCheckUpdateParams.setChannelUpdatePriority(3);
                    Map<String, List<CheckRequestBodyModel.TargetChannel>> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to(accessKey, CollectionsKt__CollectionsJVMKt.listOf(new CheckRequestBodyModel.TargetChannel(channel))));
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("updateGecko channelMap:");
                    sb.append(mapMapOf);
                    C1499270p0c.LIZIZ(StringBuilderCache.release(sb));
                    geckoClientFromRegister.checkUpdateMulti((String) null, mapMapOf, optionCheckUpdateParams);
                    return Unit.INSTANCE;
                }
            };
        }
        return iHostGeckoDepend;
    }

    public static IHostThreadPoolExecutorDepend LIZIZ() {
        IHostThreadPoolExecutorDepend iHostThreadPoolExecutorDepend = hostThreadPoolExecutorDepend;
        if (iHostThreadPoolExecutorDepend == null) {
            return new IHostThreadPoolExecutorDepend() { // from class: X.0KTq
                @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostThreadPoolExecutorDepend
                public final ExecutorService getNormalThreadExecutor() {
                    ExecutorService normalExecutor = TTExecutors.getNormalExecutor();
                    Intrinsics.checkNotNullExpressionValue(normalExecutor, "getNormalExecutor()");
                    return normalExecutor;
                }
            };
        }
        return iHostThreadPoolExecutorDepend;
    }

    public final XBaseRuntime setHeadsetDepend(IHostHeadSetDepend hostHeadSetDepend) {
        Intrinsics.checkNotNullParameter(hostHeadSetDepend, "hostHeadSetDepend");
        LJIIZILJ = hostHeadSetDepend;
        return this;
    }

    public final XBaseRuntime setHostALogDepend(IHostALogDepend hostALogDepend) {
        Intrinsics.checkNotNullParameter(hostALogDepend, "hostALogDepend");
        LJIJ = hostALogDepend;
        return this;
    }

    public final XBaseRuntime setHostCacheDepend(IHostCacheDepend hostCacheDepend) {
        Intrinsics.checkNotNullParameter(hostCacheDepend, "hostCacheDepend");
        LJIJJ = hostCacheDepend;
        return this;
    }

    public final XBaseRuntime setHostContextDepend(IHostContextDepend hostContextDepend) {
        Intrinsics.checkNotNullParameter(hostContextDepend, "hostContextDepend");
        LJFF = hostContextDepend;
        return this;
    }

    public final XBaseRuntime setHostExternalStorageDepend(IHostExternalStorageDepend hostExternalStorageDepend) {
        Intrinsics.checkNotNullParameter(hostExternalStorageDepend, "hostExternalStorageDepend");
        LJIILL = hostExternalStorageDepend;
        return this;
    }

    public final XBaseRuntime setHostGeckoDepend(IHostGeckoDepend hostGeckoDepend2) {
        Intrinsics.checkNotNullParameter(hostGeckoDepend2, "hostGeckoDepend");
        hostGeckoDepend = hostGeckoDepend2;
        return this;
    }

    public final XBaseRuntime setHostLocationPermissionDepend(IHostLocationPermissionDepend hostLocationPermissionDepend) {
        Intrinsics.checkNotNullParameter(hostLocationPermissionDepend, "hostLocationPermissionDepend");
        LJIILJJIL = hostLocationPermissionDepend;
        return this;
    }

    @Deprecated(message = "Please use IHostLogDependV2", replaceWith = @ReplaceWith(expression = "use IHostLogDependV2 instead", imports = {}))
    public final XBaseRuntime setHostLogDepend(IHostLogDepend hostLogDepend) {
        Intrinsics.checkNotNullParameter(hostLogDepend, "hostLogDepend");
        LIZ = hostLogDepend;
        return this;
    }

    public final XBaseRuntime setHostLogDependV2(IHostLogDependV2 hostLogDependV2) {
        Intrinsics.checkNotNullParameter(hostLogDependV2, "hostLogDependV2");
        LJIL = hostLogDependV2;
        return this;
    }

    public final XBaseRuntime setHostMediaDepend(IHostMediaDepend hostMediaDepend) {
        Intrinsics.checkNotNullParameter(hostMediaDepend, "hostMediaDepend");
        LIZIZ = hostMediaDepend;
        return this;
    }

    public final XBaseRuntime setHostMediaDependV2(IHostMediaDependV2 hostMediaDependV2) {
        Intrinsics.checkNotNullParameter(hostMediaDependV2, "hostMediaDependV2");
        LIZJ = hostMediaDependV2;
        return this;
    }

    public final XBaseRuntime setHostNetworkDepend(IHostNetworkDepend hostNetworkDepend) {
        Intrinsics.checkNotNullParameter(hostNetworkDepend, "hostNetworkDepend");
        LJIIIZ = hostNetworkDepend;
        return this;
    }

    public final XBaseRuntime setHostNetworkDependV2(IHostNetworkDependV2 hostNetworkDependV2) {
        Intrinsics.checkNotNullParameter(hostNetworkDependV2, "hostNetworkDependV2");
        LJIIJ = hostNetworkDependV2;
        return this;
    }

    public final XBaseRuntime setHostOpenDepend(IHostOpenDepend hostOpenDepend) {
        Intrinsics.checkNotNullParameter(hostOpenDepend, "hostOpenDepend");
        LJ = hostOpenDepend;
        return this;
    }

    public final XBaseRuntime setHostPermissionDepend(IHostPermissionDepend hostPermissionDepend) {
        Intrinsics.checkNotNullParameter(hostPermissionDepend, "hostPermissionDepend");
        LJIIL = hostPermissionDepend;
        return this;
    }

    public final XBaseRuntime setHostPureNetworkDepend(IHostPureNetworkDepend hostPureNetworkDepend) {
        Intrinsics.checkNotNullParameter(hostPureNetworkDepend, "hostPureNetworkDepend");
        LJIIJJI = hostPureNetworkDepend;
        return this;
    }

    public final XBaseRuntime setHostRouterDepend(IHostRouterDepend hostRouterDepend) {
        Intrinsics.checkNotNullParameter(hostRouterDepend, "hostRouterDepend");
        LJII = hostRouterDepend;
        return this;
    }

    public final XBaseRuntime setHostStyleUIDepend(IHostStyleUIDepend hostStyleUIDepend) {
        Intrinsics.checkNotNullParameter(hostStyleUIDepend, "hostStyleUIDepend");
        LJI = hostStyleUIDepend;
        return this;
    }

    public final XBaseRuntime setHostSystemActionDepend(IHostSystemActionDepend hostSystemActionDepend) {
        Intrinsics.checkNotNullParameter(hostSystemActionDepend, "hostSystemActionDepend");
        LJIILLIIL = hostSystemActionDepend;
        return this;
    }

    public final XBaseRuntime setHostThreadPoolExecutorDepend(IHostThreadPoolExecutorDepend hostThreadPoolExecutorDepend2) {
        Intrinsics.checkNotNullParameter(hostThreadPoolExecutorDepend2, "hostThreadPoolExecutorDepend");
        hostThreadPoolExecutorDepend = hostThreadPoolExecutorDepend2;
        return this;
    }

    public final XBaseRuntime setHostUserDepend(IHostUserDepend userDepend) {
        Intrinsics.checkNotNullParameter(userDepend, "userDepend");
        LJIIIIZZ = userDepend;
        return this;
    }

    public final XBaseRuntime setMemoryWarningDepend(IHostMemoryWaringDepend memoryWaringDepend) {
        Intrinsics.checkNotNullParameter(memoryWaringDepend, "memoryWaringDepend");
        LJIJI = memoryWaringDepend;
        return this;
    }
}
