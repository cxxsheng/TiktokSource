package com.ss.android.ugc.aweme.trade.goods.img;

import X.C1908580zen;
import Y.AConsumerS124S0100000_37;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.trade.goods.net.GoodsDetailRequestApi;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS395S0000000_37;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class GoodsDetailImagePreloader {
    public static volatile String LIZ;
    public static volatile int LIZIZ;

    public static final class Companion {
        public static boolean LIZIZ(String sessionId) {
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            if (!Intrinsics.areEqual(sessionId, GoodsDetailImagePreloader.LIZ)) {
                return false;
            }
            int i = GoodsDetailImagePreloader.LIZIZ;
            if (i != 1 && i != 2) {
                return false;
            }
            return true;
        }

        public static void LIZJ(String msg, boolean z) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            if (z) {
                ALog.e("GDIP", msg);
            }
        }

        public static void LIZ(String sessionId, Map queryMap, Map map) {
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            Intrinsics.checkNotNullParameter(queryMap, "queryMap");
            GoodsDetailImagePreloader.LIZ = sessionId;
            GoodsDetailImagePreloader.LIZIZ = 0;
            GoodsDetailImagePreloadToMemAB.LIZ.getClass();
            Lazy lazy = GoodsDetailImagePreloadToMemAB.LIZJ;
            if (!Intrinsics.areEqual(((GDImagePreloadOptions) lazy.getValue()).getEnable(), Boolean.TRUE)) {
                LIZJ("ab disable", false);
                return;
            }
            List<String> imageConfigList = ((GDImagePreloadOptions) lazy.getValue()).getImageConfigList();
            if (imageConfigList != null && !imageConfigList.isEmpty()) {
                Map<String, String> mutableMap = MapsKt__MapsKt.toMutableMap(queryMap);
                mutableMap.put("module_list", "[1]");
                GoodsDetailRequestApi.LIZ.getClass();
                C1908580zen.LIZJ(map).getGoodsDetailModuleInfo(mutableMap).subscribeOn(Schedulers.io()).subscribe(new AConsumerS124S0100000_37((Function1) new ALambdaS921S0100000_37((List) imageConfigList, 589), 52), new AConsumerS124S0100000_37((Function1) AFLambdaS395S0000000_37.get$arr$(136), 52));
                return;
            }
            LIZJ("ab enable but no config", false);
        }
    }
}
