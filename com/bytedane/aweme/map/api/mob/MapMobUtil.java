package com.bytedane.aweme.map.api.mob;

import X.C1002310c54;
import X.C997103oM;
import bolts.Task;
import com.bytedance.forest.utils.LoaderUtils;
import com.bytedance.scene.Scene;
import java.util.HashMap;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes41.dex */
public final class MapMobUtil {
    public static final MapMobUtil INSTANCE = new MapMobUtil();

    public static final class MapEnterFrom {
        public static final MapEnterFrom INSTANCE = new MapEnterFrom();
    }

    public static final class MapType {
        public static final MapType INSTANCE = new MapType();
    }

    public final void mobMapCreated(final MapMobData mobData) {
        Intrinsics.checkNotNullParameter(mobData, "mobData");
        final long jCurrentTimeMillis = System.currentTimeMillis() - C997103oM.LIZ.LJIIIIZZ;
        Task.call(new Callable() { // from class: com.bytedane.aweme.map.api.mob.MapMobUtil.mobMapCreated.1
            @Override // java.util.concurrent.Callable
            public /* bridge */ /* synthetic */ Object call() {
                call();
                return Unit.INSTANCE;
            }

            @Override // java.util.concurrent.Callable
            public final void call() {
                HashMap map = new HashMap();
                MapMobData mapMobData = mobData;
                long j = jCurrentTimeMillis;
                map.put("result", String.valueOf(mapMobData.getResult()));
                map.put("map_type", String.valueOf(mapMobData.getMapType()));
                String enterFrom = mapMobData.getEnterFrom();
                if (enterFrom == null) {
                    enterFrom = "default";
                }
                map.put("enter_from", enterFrom);
                map.put("cold_start_time", String.valueOf(j));
                String errMsg = mapMobData.getErrMsg();
                if (LoaderUtils.INSTANCE.isNotNullOrEmpty(errMsg) && errMsg != null) {
                    map.put("err_msg", errMsg);
                }
                C1002310c54.LIZJ("aweme_map_monitor", map);
            }
        }, Task.BACKGROUND_EXECUTOR);
    }

    public final void mob2DFail(final String str, final String enterMethod) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Task.call(new Callable() { // from class: com.bytedane.aweme.map.api.mob.MapMobUtil.mob2DFail.1
            @Override // java.util.concurrent.Callable
            public /* bridge */ /* synthetic */ Object call() {
                call();
                return Unit.INSTANCE;
            }

            @Override // java.util.concurrent.Callable
            public final void call() {
                HashMap map = new HashMap();
                String str2 = str;
                String str3 = enterMethod;
                if (str2 != null && LoaderUtils.INSTANCE.isNotNullOrEmpty(str2)) {
                    map.put("err_msg", str2);
                }
                map.put("method", str3);
                map.put(Scene.SCENE_SERVICE, "dy");
                C1002310c54.LIZJ("aweme_map_2d_fail", map);
            }
        }, Task.BACKGROUND_EXECUTOR);
    }

    public final void mob3DFail(final String str, final String enterMethod) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Task.call(new Callable() { // from class: com.bytedane.aweme.map.api.mob.MapMobUtil.mob3DFail.1
            @Override // java.util.concurrent.Callable
            public /* bridge */ /* synthetic */ Object call() {
                call();
                return Unit.INSTANCE;
            }

            @Override // java.util.concurrent.Callable
            public final void call() {
                HashMap map = new HashMap();
                String str2 = str;
                String str3 = enterMethod;
                if (str2 != null && LoaderUtils.INSTANCE.isNotNullOrEmpty(str2)) {
                    map.put("err_msg", str2);
                }
                map.put("method", str3);
                map.put(Scene.SCENE_SERVICE, "dy");
                C1002310c54.LIZJ("aweme_map_2d_fail", map);
            }
        }, Task.BACKGROUND_EXECUTOR);
    }
}
