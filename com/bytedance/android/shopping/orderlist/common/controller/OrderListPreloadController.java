package com.bytedance.android.shopping.orderlist.common.controller;

import X.C361700Dzx;
import android.net.Uri;
import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.utils.SchemaUtilsKt;
import com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECUserService;
import com.bytedance.android.shopping.orderlist.common.model.OrderListRenderWithPreloadCode;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class OrderListPreloadController {
    public static boolean LIZ;
    public static boolean LIZIZ;
    public static int LIZJ;
    public static C361700Dzx LIZLLL;
    public static String LJ = "";
    public static Uri LJFF;
    public static Map<String, String> LJI;
    public static Integer LJII;
    public static long LJIIIIZZ;
    public static long LJIIIZ;
    public static long LJIIJ;

    public static boolean LIZ() {
        if (LIZ && LIZIZ(LJFF, AFLambdaS359S0000000_7.get$arr$(246))) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ(Uri uri, Function1 function1) {
        String str;
        long j;
        Object value;
        String str2;
        Set<String> setEmptySet;
        Object value2;
        if (uri == null) {
            return false;
        }
        C361700Dzx c361700Dzx = LIZLLL;
        boolean zAreEqual = true;
        if (c361700Dzx != null) {
            String str3 = null;
            if (c361700Dzx != null) {
                str = c361700Dzx.LIZ;
            } else {
                str = null;
            }
            if (!Intrinsics.areEqual(str, ECUserService.INSTANCE.getCurrentUserId())) {
                OrderListRenderWithPreloadCode orderListRenderWithPreloadCode = OrderListRenderWithPreloadCode.RESULT_UID_CHANGED;
                LJII = Integer.valueOf(orderListRenderWithPreloadCode.getCode());
                if (function1 != null) {
                    function1.invoke(Integer.valueOf(orderListRenderWithPreloadCode.getCode()));
                }
                return false;
            }
            C361700Dzx c361700Dzx2 = LIZLLL;
            if (c361700Dzx2 != null) {
                j = c361700Dzx2.LIZJ;
            } else {
                j = 0;
            }
            int iCurrentTimeMillis = (int) (System.currentTimeMillis() - j);
            Object hostSettings = 10;
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("orderlist_preload_valid_time", hostSettings, true)) == null) {
                    value2 = hostSettings;
                }
                hostSettings = OptSettingManager.getHostSettings("orderlist_preload_valid_time", value2, hostSettings);
            } else {
                IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("orderlist_preload_valid_time", hostSettings, true)) != null) {
                    hostSettings = value;
                }
            }
            if (iCurrentTimeMillis <= ((Number) hostSettings).intValue() * 1000) {
                Set<String> queryParameterNames = uri.getQueryParameterNames();
                C361700Dzx c361700Dzx3 = LIZLLL;
                if (c361700Dzx3 != null) {
                    str2 = c361700Dzx3.LIZIZ;
                } else {
                    str2 = null;
                }
                Uri uri2 = Uri.parse(str2);
                C361700Dzx c361700Dzx4 = LIZLLL;
                if (c361700Dzx4 != null) {
                    str3 = c361700Dzx4.LIZIZ;
                }
                Uri uri3 = Uri.parse(str3);
                if (uri3 == null || (setEmptySet = uri3.getQueryParameterNames()) == null) {
                    setEmptySet = SetsKt__SetsKt.emptySet();
                }
                List<String> ec_order_list_schema_check_black_list = ECSettingKeys.getEC_ORDER_LIST_SCHEMA_CHECK_BLACK_LIST();
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Intrinsics.checkNotNull(queryParameterNames);
                linkedHashSet.addAll(queryParameterNames);
                linkedHashSet.addAll(setEmptySet);
                Iterator it = linkedHashSet.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    String str4 = (String) it.next();
                    if (!ec_order_list_schema_check_black_list.contains(str4)) {
                        Intrinsics.checkNotNull(uri2);
                        zAreEqual = Intrinsics.areEqual(SchemaUtilsKt.getQueryParameterSafely(uri2, str4), SchemaUtilsKt.getQueryParameterSafely(uri, str4));
                        if (!zAreEqual) {
                            OrderListRenderWithPreloadCode orderListRenderWithPreloadCode2 = OrderListRenderWithPreloadCode.RESULT_SCHEMA_CHANGED;
                            LJII = Integer.valueOf(orderListRenderWithPreloadCode2.getCode());
                            if (function1 != null) {
                                function1.invoke(Integer.valueOf(orderListRenderWithPreloadCode2.getCode()));
                            }
                        }
                    }
                }
                return zAreEqual;
            }
            OrderListRenderWithPreloadCode orderListRenderWithPreloadCode3 = OrderListRenderWithPreloadCode.RESULT_OUT_OF_DATE;
            LJII = Integer.valueOf(orderListRenderWithPreloadCode3.getCode());
            if (function1 != null) {
                function1.invoke(Integer.valueOf(orderListRenderWithPreloadCode3.getCode()));
            }
            return false;
        }
        OrderListRenderWithPreloadCode orderListRenderWithPreloadCode4 = OrderListRenderWithPreloadCode.RESULT_EMPTY;
        LJII = Integer.valueOf(orderListRenderWithPreloadCode4.getCode());
        if (function1 != null) {
            function1.invoke(Integer.valueOf(orderListRenderWithPreloadCode4.getCode()));
        }
        return false;
    }
}
