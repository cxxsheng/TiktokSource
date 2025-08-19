package com.ss.android.ugc.aweme.map.impl;

import X.C2219421Bmz;
import X.C2219431Bn0;
import X.C2270931Dns;
import X.C2270971Dnw;
import X.C2271011Do0;
import X.C2387431IRe;
import X.InterfaceC789150Uqk;
import android.content.Context;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginService;
import com.bytedane.aweme.map.api.MapPluginLoadListener;
import com.bytedane.aweme.map.api.service.IMapService;
import com.bytedane.aweme.map.api.service.IMapStrategy;
import com.bytedane.aweme.map.api.strategy.heatmap.HeatMapBridgeConfig;
import com.bytedane.aweme.map.api.strategy.heatmap.IHeatMapBridge;
import com.bytedane.aweme.map.api.strategy.heatmap.IHeatMapFeatureHandler;
import com.bytedane.aweme.map.api.strategy.tile.ITileBridge;
import com.bytedane.aweme.map.api.strategy.tile.ITileFeatureHandler;
import com.bytedane.aweme.map.api.strategy.tile.TileConfig;
import com.ss.android.ugc.MonsterSingleTon;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class MapService implements IMapService {
    public static volatile MapService LIZ;

    public static MapService LIZIZ() {
        if (LIZ == null) {
            synchronized (MapService.class) {
                if (LIZ == null) {
                    LIZ = new MapService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedane.aweme.map.api.service.IMapService
    public final boolean is3DPluginInstalled() {
        return C2270931Dns.LIZIZ.checkPluginInstalled("com.bytedance.aweme.map.plugin");
    }

    @Override // com.bytedane.aweme.map.api.service.IMapService
    public final void load3DLocalMapPluginDirectly() {
        IPluginService iPluginService = C2270931Dns.LIZIZ;
        if (iPluginService != null) {
            iPluginService.preload("com.bytedance.aweme.map.plugin");
        }
    }

    public static IMapService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMapService.class, false);
        if (serviceFromMap != null) {
            return (IMapService) serviceFromMap;
        }
        return LIZIZ();
    }

    @Override // com.bytedane.aweme.map.api.service.IMapService
    public final IMapStrategy createMapStrategy(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C2387431IRe(context);
    }

    @Override // com.bytedane.aweme.map.api.service.IMapService
    public final <T> IHeatMapBridge<T> addHeatMapDataStrategy(IMapStrategy map, HeatMapBridgeConfig config, IHeatMapFeatureHandler<T> featureHandler) {
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(featureHandler, "featureHandler");
        return new C2270971Dnw(map, config, featureHandler);
    }

    @Override // com.bytedane.aweme.map.api.service.IMapService
    public final <T> ITileBridge<T> addTileDataStrategy(IMapStrategy map, TileConfig tileConfig, ITileFeatureHandler<T> featureHandler) {
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(tileConfig, "tileConfig");
        Intrinsics.checkNotNullParameter(featureHandler, "featureHandler");
        return new C2271011Do0(map, tileConfig, featureHandler);
    }

    @Override // com.bytedane.aweme.map.api.service.IMapService
    public final void load3DMapPluginAndCheckUpgrade(Context context, boolean z, final MapPluginLoadListener mapPluginLoadListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z2 = C2270931Dns.LIZ;
        if (C2270931Dns.LIZ) {
            IPluginService iPluginService = C2270931Dns.LIZIZ;
            if (iPluginService.checkPluginInstalled("com.bytedance.aweme.map.plugin")) {
                iPluginService.preload("com.bytedance.aweme.map.plugin");
                if (mapPluginLoadListener != null) {
                    mapPluginLoadListener.onSuccess();
                }
            }
            C2270931Dns.LIZ = false;
            if (iPluginService.needUpgradePlugin("com.bytedance.aweme.map.plugin")) {
                C2219431Bn0 c2219431Bn0 = new C2219431Bn0();
                c2219431Bn0.LIZ = context;
                c2219431Bn0.LIZIZ = "com.bytedance.aweme.map.plugin";
                c2219431Bn0.LIZJ = z;
                c2219431Bn0.LJIIIIZZ = new InterfaceC789150Uqk() { // from class: X.1Dnr
                    @Override // X.InterfaceC789150Uqk
                    public final /* synthetic */ void onFailed(String str, boolean z3, int i) {
                    }

                    @Override // X.InterfaceC789150Uqk
                    public final /* synthetic */ void onFailedInMainThread(String str, boolean z3, int i) {
                        C789140Uqj.LIZ(this, str, z3, i);
                    }

                    @Override // X.InterfaceC789150Uqk
                    public final /* synthetic */ void onSuccessInMainThread(String str, boolean z3) {
                        C789140Uqj.LIZIZ(this, str, z3);
                    }

                    @Override // X.InterfaceC789150Uqk
                    public final void onFailed(String packageName, boolean z3) {
                        Intrinsics.checkNotNullParameter(packageName, "packageName");
                        MapPluginLoadListener mapPluginLoadListener2 = mapPluginLoadListener;
                        if (mapPluginLoadListener2 != null) {
                            mapPluginLoadListener2.onFailed();
                        }
                    }

                    @Override // X.InterfaceC789150Uqk
                    public final void onSuccess(String packageName, boolean z3) {
                        Intrinsics.checkNotNullParameter(packageName, "packageName");
                        IPluginService iPluginService2 = C2270931Dns.LIZIZ;
                        if (iPluginService2 != null) {
                            iPluginService2.preload("com.bytedance.aweme.map.plugin");
                        }
                        MapPluginLoadListener mapPluginLoadListener2 = mapPluginLoadListener;
                        if (mapPluginLoadListener2 != null) {
                            mapPluginLoadListener2.onSuccess();
                        }
                    }
                };
                iPluginService.install(new C2219421Bmz(c2219431Bn0));
                return;
            }
            iPluginService.preload("com.bytedance.aweme.map.plugin");
            if (mapPluginLoadListener == null) {
                return;
            }
            mapPluginLoadListener.onSuccess();
        }
    }
}
