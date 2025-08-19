package com.ss.android.ugc.aweme.commerce.sdk.mall.ab;

import X.C01KY;
import X.C01KZ;
import android.os.Build;
import com.bytedance.android.ec.hybrid.data.entity.ECHybridLynxPreDecodeConfigDTO;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.commerce.sdk.setting.preload.ECLynxCardPreDecodeSetting;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes.dex */
public final class MallProductCardByLynxAirExperiment {
    public static final MallProductCardByLynxAirExperiment LIZ = new MallProductCardByLynxAirExperiment();
    public static final Lazy LIZIZ;
    public static final Lazy LIZJ;
    public static final Lazy LIZLLL;
    public static final Lazy LJ;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        LIZIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.mall.ab.MallProductCardByLynxAirExperiment$enableProductCardByAir$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                boolean z = true;
                if (ABManager.getInstance().getIntValue(true, "product_card_by_lynx_air_strict_mode", 31744, 0) != 1) {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        });
        LIZJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.mall.ab.MallProductCardByLynxAirExperiment$enablePreFetchDecodeBeforeMall$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                boolean z = true;
                if (ABManager.getInstance().getIntValue(true, "enable_pre_fetch_decode_before_mall", 31744, 0) <= 0) {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        });
        LIZLLL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.mall.ab.MallProductCardByLynxAirExperiment$inPredecodeBlockList$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                List list = (List) ABManager.getInstance().getValueSafely(true, "lynx_pre_decode_block_versions", 31744, List.class, null);
                String str = Build.VERSION.RELEASE;
                boolean z = false;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        Intrinsics.checkNotNull(str);
                        if (StringsKt__StringsJVMKt.startsWith$default(str, (String) next, false, 2, null)) {
                            if (next != null) {
                                z = true;
                            }
                        }
                    }
                }
                return Boolean.valueOf(z);
            }
        });
        LJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<C01KZ>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.mall.ab.MallProductCardByLynxAirExperiment$airConfig$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C01KZ invoke() {
                boolean z;
                boolean z2;
                boolean z3;
                boolean z4;
                LinkedHashMap linkedHashMap;
                boolean z5;
                List<ECHybridLynxPreDecodeConfigDTO> listLIZ;
                int iIntValue;
                String geckoUrl;
                if (ABManager.getInstance().getIntValue(true, "enable_pre_fetch_decode_before_mall", 31744, 0) > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (ABManager.getInstance().getIntValue(true, "enable_pre_fetch_decode_before_mall", 31744, 0) == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (ABManager.getInstance().getIntValue(true, "enable_sync_fetch_decode_in_mall", 31744, 0) > 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (ABManager.getInstance().getIntValue(true, "enable_sync_fetch_decode_in_mall", 31744, 0) == 2) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                MallProductCardByLynxAirExperiment mallProductCardByLynxAirExperiment = MallProductCardByLynxAirExperiment.LIZ;
                mallProductCardByLynxAirExperiment.getClass();
                boolean zBooleanValue = ((Boolean) MallProductCardByLynxAirExperiment.LIZLLL.getValue()).booleanValue();
                mallProductCardByLynxAirExperiment.getClass();
                ECLynxCardPreDecodeSetting.LIZ.getClass();
                C01KY c01ky = (C01KY) ECLynxCardPreDecodeSetting.LIZIZ.getValue();
                if (c01ky != null && (listLIZ = c01ky.LIZ()) != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listLIZ) {
                        ECHybridLynxPreDecodeConfigDTO eCHybridLynxPreDecodeConfigDTO = (ECHybridLynxPreDecodeConfigDTO) obj;
                        if (eCHybridLynxPreDecodeConfigDTO.getItemType() != null && (geckoUrl = eCHybridLynxPreDecodeConfigDTO.getGeckoUrl()) != null && !StringsKt__StringsKt.isBlank(geckoUrl)) {
                            arrayList.add(obj);
                        }
                    }
                    linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10)), 16));
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ECHybridLynxPreDecodeConfigDTO eCHybridLynxPreDecodeConfigDTO2 = (ECHybridLynxPreDecodeConfigDTO) it.next();
                        Integer itemType = eCHybridLynxPreDecodeConfigDTO2.getItemType();
                        if (itemType != null) {
                            iIntValue = itemType.intValue();
                        } else {
                            iIntValue = -1;
                        }
                        linkedHashMap.put(Integer.valueOf(iIntValue), eCHybridLynxPreDecodeConfigDTO2);
                    }
                } else {
                    linkedHashMap = null;
                }
                if (ABManager.getInstance().getIntValue(true, "enable_set_global_props_by_init_data", 31744, 0) == 1) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                return new C01KZ(z, z2, z3, z4, zBooleanValue, linkedHashMap, z5);
            }
        });
    }
}
