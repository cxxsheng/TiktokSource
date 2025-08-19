package com.bytedance.android.shopping.store.home.datasource;

import com.GlobalProxyLancet;
import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.shopping.store.repository.vo.ShopRemoteStruct;
import com.bytedance.android.shopping.store.settings.ECShopABSettings;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.config.ExperimentEntityUtiilKt;
import com.bytedance.dataplatform.config.Setting;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECShopDataStorageForRemote {
    public static final ECShopDataStorageForRemote LIZ = new ECShopDataStorageForRemote();
    public static final Keva LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(LIZ(GeckoXAdapter.INVALID_BUCKET_ID, GeckoXAdapter.INVALID_BUCKET_ID), 1);

    public final synchronized void LIZLLL(ShopRemoteStruct shopRemoteStruct) {
        if (shopRemoteStruct == null) {
            return;
        }
        LIZJ(shopRemoteStruct.getActionType(), shopRemoteStruct.getSecShopId(), shopRemoteStruct.getUserId(), shopRemoteStruct.getBusinessId(), shopRemoteStruct.getData());
    }

    public static String LIZ(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ec_shop_storage_for_remote_");
        sb.append(str2);
        sb.append('_');
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public static String LIZIZ(String str, String str2) {
        Object value;
        Object value2;
        Object value3;
        if (ECAppInfoService.INSTANCE.isLocalTest()) {
            ECShopABSettings eCShopABSettings = ECShopABSettings.LIZ;
            Object shopSetting = 0;
            if (Intrinsics.areEqual("ec_shop_storage_for_remote_ab", "ec_shop_launch_opt_common_2")) {
                if (ECShopABSettings.LIZJ == null) {
                    if (OptSettingManager.autoAnalysisChangedConfig()) {
                        IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                        if (iShoppingPerfOptService == null || (value3 = iShoppingPerfOptService.getValue("ec_shop_launch_opt_common_2", shopSetting, true)) == null) {
                            value3 = shopSetting;
                        }
                        shopSetting = OptSettingManager.getHostSettings("ec_shop_launch_opt_common_2", value3, shopSetting);
                    } else {
                        IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                        if (iShoppingPerfOptService2 != null && (value2 = iShoppingPerfOptService2.getValue("ec_shop_launch_opt_common_2", shopSetting, true)) != null) {
                            shopSetting = value2;
                        }
                    }
                    ECShopABSettings.LIZJ = (Integer) shopSetting;
                }
                shopSetting = ECShopABSettings.LIZJ;
                if (shopSetting == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
                }
            } else if (Intrinsics.areEqual("HostExperiment", "ShopSetting")) {
                try {
                    if (OptSettingManager.autoAnalysisChangedConfig()) {
                        Object obj = ExperimentEntityUtiilKt.setting("ec_shop_storage_for_remote_ab", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                        if (obj == null) {
                            Intrinsics.throwNpe();
                        }
                        shopSetting = OptSettingManager.getShopSetting("ec_shop_storage_for_remote_ab", obj, shopSetting);
                    } else {
                        Object value4 = ExperimentEntityUtiilKt.setting("ec_shop_storage_for_remote_ab", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                        if (value4 == null) {
                            Intrinsics.throwNpe();
                        }
                        shopSetting = value4;
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.set1.ecs", "get5sto11ab", "java/lang/Throwable", ProfileManager.VERSION);
                }
            } else if (OptSettingManager.autoAnalysisChangedConfig()) {
                IShoppingPerfOptService iShoppingPerfOptService3 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                if (iShoppingPerfOptService3 == null || (value = iShoppingPerfOptService3.getValue("ec_shop_storage_for_remote_ab", shopSetting, true)) == null) {
                    value = shopSetting;
                }
                shopSetting = OptSettingManager.getHostSettings("ec_shop_storage_for_remote_ab", value, shopSetting);
            } else {
                IShoppingPerfOptService iShoppingPerfOptService4 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                if (iShoppingPerfOptService4 != null && (value4 = iShoppingPerfOptService4.getValue("ec_shop_storage_for_remote_ab", shopSetting, true)) != null) {
                    shopSetting = value4;
                }
            }
            ECShopABSettings.LIZIZ.put("ec_shop_storage_for_remote_ab", shopSetting);
            if (((Number) shopSetting).intValue() == 1) {
                return "";
            }
        }
        Map<String, ?> all = LIZIZ.getAll();
        Intrinsics.checkNotNullExpressionValue(all, "getAll(...)");
        Map mutableMap = MapsKt__MapsKt.toMutableMap(all);
        if (str != null) {
            Map<String, ?> all2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(LIZ(str, GeckoXAdapter.INVALID_BUCKET_ID), 1).getAll();
            Intrinsics.checkNotNullExpressionValue(all2, "getAll(...)");
            mutableMap.putAll(all2);
        }
        if (str2 != null) {
            Map<String, ?> all3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(LIZ(GeckoXAdapter.INVALID_BUCKET_ID, str2), 1).getAll();
            Intrinsics.checkNotNullExpressionValue(all3, "getAll(...)");
            mutableMap.putAll(all3);
        }
        if (str != null && str2 != null) {
            Map<String, ?> all4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(LIZ(str, str2), 1).getAll();
            Intrinsics.checkNotNullExpressionValue(all4, "getAll(...)");
            mutableMap.putAll(all4);
        }
        return ECHybridGsonUtilKt.toJSONString(mutableMap);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized com.bytedance.android.shopping.store.repository.vo.ShopRemoteStruct LIZJ(int r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8) {
        /*
            r3 = this;
            monitor-enter(r3)
            java.lang.String r0 = "secShopId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)     // Catch: java.lang.Throwable -> L43
            java.lang.String r0 = "userId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)     // Catch: java.lang.Throwable -> L43
            java.lang.String r1 = LIZ(r5, r6)     // Catch: java.lang.Throwable -> L43
            r0 = 1
            com.bytedance.keva.Keva r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(r1, r0)     // Catch: java.lang.Throwable -> L43
            r2 = 0
            if (r4 == 0) goto L36
            if (r4 == r0) goto L2d
            r0 = 2
            if (r4 == r0) goto L25
            r0 = 3
            if (r4 == r0) goto L2d
            java.lang.String r0 = "ECShopDataStorageForRemote_error_action_type"
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r0)     // Catch: java.lang.Throwable -> L43
            goto L34
        L25:
            if (r7 != 0) goto L29
            monitor-exit(r3)
            return r2
        L29:
            r1.storeString(r7, r2)     // Catch: java.lang.Throwable -> L43
            goto L34
        L2d:
            if (r7 != 0) goto L31
            monitor-exit(r3)
            return r2
        L31:
            r1.storeString(r7, r8)     // Catch: java.lang.Throwable -> L43
        L34:
            monitor-exit(r3)
            return r2
        L36:
            java.lang.String r1 = r1.getString(r7, r2)     // Catch: java.lang.Throwable -> L43
            boolean r0 = r1 instanceof com.bytedance.android.shopping.store.repository.vo.ShopRemoteStruct     // Catch: java.lang.Throwable -> L43
            if (r0 == 0) goto L41
            r2 = r1
            com.bytedance.android.shopping.store.repository.vo.ShopRemoteStruct r2 = (com.bytedance.android.shopping.store.repository.vo.ShopRemoteStruct) r2     // Catch: java.lang.Throwable -> L43
        L41:
            monitor-exit(r3)
            return r2
        L43:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.store.home.datasource.ECShopDataStorageForRemote.LIZJ(int, java.lang.String, java.lang.String, java.lang.String, java.lang.String):com.bytedance.android.shopping.store.repository.vo.ShopRemoteStruct");
    }
}
