package com.bytedance.android.shopping.anchorv3.sku;

import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.model.sku.SkuParams;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.text.StringsKt__StringsKt;

@Deprecated(message = "replace by SkuSchemaRouterHandler")
/* loaded from: classes53.dex */
public final class SkuPanelHelperForSchema {
    public static boolean LIZ = true;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public static void LIZ(String str, String str2, SkuParams skuParams) {
        if (str == null || StringsKt__StringsKt.isBlank(str) || str2 == null || StringsKt__StringsKt.isBlank(str2) || str == null) {
            return;
        }
        switch (str.hashCode()) {
            case -1793220942:
                if (str.equals("api.sku.entrance_info")) {
                    skuParams.setEntranceInfo(str2);
                    break;
                }
                break;
            case -613803836:
                if (str.equals("url.order.log_data")) {
                    skuParams.setLogData(str2);
                    break;
                }
                break;
            case 54623351:
                if (str.equals("track.client.entrance_info")) {
                    Map<String, String> mutableMap = MapsKt__MapsKt.toMutableMap(skuParams.getEventParams());
                    mutableMap.put("entrance_info", str2);
                    skuParams.setEventParams(mutableMap);
                    break;
                }
                break;
            case 1278258638:
                if (str.equals("track.client")) {
                    Map<String, String> mutableMap2 = MapsKt__MapsKt.toMutableMap(skuParams.getEventParams());
                    mutableMap2.putAll(StringExtensionsKt.toMap(StringExtensionsKt.toJSONObject(str2)));
                    skuParams.setEventParams(mutableMap2);
                    break;
                }
                break;
            case 1953935791:
                if (str.equals("api.add.extra")) {
                    skuParams.setTrackExtra(str2);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0073 A[Catch: Exception -> 0x0078, TRY_LEAVE, TryCatch #5 {Exception -> 0x0078, blocks: (B:14:0x0069, B:16:0x0073), top: B:207:0x0069 }] */
    /* JADX WARN: Removed duplicated region for block: B:199:0x046d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a1 A[Catch: Exception -> 0x00a6, TRY_LEAVE, TryCatch #6 {Exception -> 0x00a6, blocks: (B:21:0x0097, B:23:0x00a1), top: B:209:0x0097 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00cb A[Catch: Exception -> 0x00d0, TRY_LEAVE, TryCatch #0 {Exception -> 0x00d0, blocks: (B:28:0x00c1, B:30:0x00cb), top: B:197:0x00c1 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00f5 A[Catch: Exception -> 0x00fa, TRY_LEAVE, TryCatch #2 {Exception -> 0x00fa, blocks: (B:35:0x00eb, B:37:0x00f5), top: B:201:0x00eb }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x011f A[Catch: Exception -> 0x0124, TRY_LEAVE, TryCatch #8 {Exception -> 0x0124, blocks: (B:42:0x0115, B:44:0x011f), top: B:213:0x0115 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0153 A[Catch: Exception -> 0x0158, TRY_LEAVE, TryCatch #4 {Exception -> 0x0158, blocks: (B:49:0x0149, B:51:0x0153), top: B:205:0x0149 }] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0045 A[Catch: Exception -> 0x004a, TRY_LEAVE, TryCatch #3 {Exception -> 0x004a, blocks: (B:7:0x003b, B:9:0x0045), top: B:203:0x003b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(android.content.Context r121, final android.net.Uri r122, boolean r123) throws java.lang.IllegalAccessException, java.lang.InstantiationException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 1286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv3.sku.SkuPanelHelperForSchema.LIZIZ(android.content.Context, android.net.Uri, boolean):void");
    }
}
