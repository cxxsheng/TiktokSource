package com.bytedance.android.shopping.store.hybridproduct.extension;

import X.AbstractC597140NNl;
import X.C0DVG;
import X.C0DZG;
import X.C0NMQ;
import X.C1886380z4z;
import X.C2330211G3c;
import X.C361101Lq;
import X.C597110NNi;
import X.C597170NNo;
import X.C597180NNp;
import X.C597200NNr;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.imagex.ImageExtensionsKt;
import com.bytedance.android.ec.core.utils.GsonHelper;
import com.bytedance.android.ec.hybrid.list.ECHybridListItemType;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListSectionVO;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListItemDTO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECNAMallCardExtra;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.log.ILogger;
import com.bytedance.android.ec.store.common.uiext.ExtensionsKt;
import com.bytedance.android.ec.store.repository.vo.ShopSlcProductItemV2;
import com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.imagepipeline.request.ImageRequest;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes7.dex */
public final class ShopHybridTabExtKt {
    public static final void LIZ(C0NMQ c0nmq) {
        Intrinsics.checkNotNullParameter(c0nmq, "<this>");
        C2330211G3c.LIZ(c0nmq.a, Reflection.getOrCreateKotlinClass(C597170NNo.class), Dispatchers.getMain(), new ALambdaS898S0100000_14(c0nmq, 318));
        C2330211G3c.LIZ(c0nmq.a, Reflection.getOrCreateKotlinClass(C597180NNp.class), Dispatchers.getMain(), new ALambdaS898S0100000_14(c0nmq, 319));
    }

    public static final boolean LIZLLL(ECHybridListItemDTO eCHybridListItemDTO) {
        Intrinsics.checkNotNullParameter(eCHybridListItemDTO, "<this>");
        Integer itemType = eCHybridListItemDTO.getItemType();
        int type = ECHybridListItemType.SHOP_PRODUCT_LIST_PRODUCT_CARD.getType();
        if (itemType == null || itemType.intValue() != type) {
            Integer itemType2 = eCHybridListItemDTO.getItemType();
            int type2 = ECHybridListItemType.SHOP_PRODUCT_LIST_PRODUCT_CARD_SINGLE.getType();
            if (itemType2 == null || itemType2.intValue() != type2) {
                Integer itemType3 = eCHybridListItemDTO.getItemType();
                int type3 = ECHybridListItemType.SHOP_SLICE_PRODUCT_CARD.getType();
                if (itemType3 == null || itemType3.intValue() != type3) {
                    Integer itemType4 = eCHybridListItemDTO.getItemType();
                    int type4 = ECHybridListItemType.SHOP_SLICE_PRODUCT_CARD_SINGLE.getType();
                    if (itemType4 == null || itemType4.intValue() != type4) {
                        Integer itemType5 = eCHybridListItemDTO.getItemType();
                        int type5 = ECHybridListItemType.SHOP_SLICE_PRODUCT_CARD_NEW.getType();
                        if (itemType5 == null || itemType5.intValue() != type5) {
                            Integer itemType6 = eCHybridListItemDTO.getItemType();
                            int type6 = ECHybridListItemType.SHOP_SLICE_PRODUCT_CARD_SINGLE_NEW.getType();
                            if (itemType6 != null && itemType6.intValue() == type6) {
                                return true;
                            }
                            return false;
                        }
                        return true;
                    }
                    return true;
                }
                return true;
            }
            return true;
        }
        return true;
    }

    public static final void LJFF(C0NMQ c0nmq, int i) {
        boolean z;
        Intrinsics.checkNotNullParameter(c0nmq, "<this>");
        if (i >= c0nmq.l) {
            z = true;
        } else {
            z = false;
        }
        if (Intrinsics.areEqual(Boolean.valueOf(z), c0nmq.a.r4.getValue())) {
            return;
        }
        c0nmq.a.r4.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void LIZIZ(ECHybridListItemVO eCHybridListItemVO, C1886380z4z imageCallerContext) {
        StoreV2ProductItemVO storeV2ProductItemVO;
        StoreV2ProductItemVO storeV2ProductItemVO2;
        C597110NNi c597110NNi;
        ShopSlcProductItemV2 shopSlcProductItemV2;
        Object objFirstOrNull;
        Pair<? extends C1886380z4z, ImageRequest[]> pair;
        ImageRequest[] second;
        Object objFirstOrNull2;
        Object objFirstOrNull3;
        Pair<? extends C1886380z4z, ImageRequest[]> pair2;
        ImageRequest[] second2;
        Object objFirstOrNull4;
        Intrinsics.checkNotNullParameter(eCHybridListItemVO, "<this>");
        Intrinsics.checkNotNullParameter(imageCallerContext, "imageCallerContext");
        Object itemData = eCHybridListItemVO.getItemData();
        if (itemData instanceof StoreV2ProductItemVO) {
            storeV2ProductItemVO = (StoreV2ProductItemVO) itemData;
        } else {
            storeV2ProductItemVO = null;
        }
        if (storeV2ProductItemVO != null) {
            storeV2ProductItemVO.g = ImageExtensionsKt.LJJIII(storeV2ProductItemVO.f, imageCallerContext, Integer.valueOf(ExtensionsKt.LIZ(150)), Integer.valueOf(ExtensionsKt.LIZ(150)), false);
        }
        Object itemData2 = eCHybridListItemVO.getItemData();
        if (itemData2 instanceof C597200NNr) {
            storeV2ProductItemVO2 = (StoreV2ProductItemVO) itemData2;
        } else {
            storeV2ProductItemVO2 = null;
        }
        if (storeV2ProductItemVO2 != null && (objFirstOrNull3 = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) storeV2ProductItemVO2.f)) != null && (pair2 = storeV2ProductItemVO2.g) != null && (second2 = pair2.getSecond()) != null && (objFirstOrNull4 = ArraysKt___ArraysKt.firstOrNull(second2)) != null) {
            ConcurrentHashMap<String, ImageRequest> concurrentHashMap = C0DVG.LIZ;
            if (C0DVG.LIZIZ) {
                C0DVG.LIZ.put(objFirstOrNull3, objFirstOrNull4);
            }
        }
        Object itemData3 = eCHybridListItemVO.getItemData();
        if ((itemData3 instanceof ShopSlcProductItemV2) && (shopSlcProductItemV2 = (ShopSlcProductItemV2) itemData3) != null) {
            shopSlcProductItemV2.s = ImageExtensionsKt.LJJIII(shopSlcProductItemV2.n, imageCallerContext, Integer.valueOf(ExtensionsKt.LIZ(150)), Integer.valueOf(ExtensionsKt.LIZ(150)), false);
            List<String> list = shopSlcProductItemV2.n;
            if (list != null && (objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) list)) != null && (pair = shopSlcProductItemV2.s) != null && (second = pair.getSecond()) != null && (objFirstOrNull2 = ArraysKt___ArraysKt.firstOrNull(second)) != null) {
                ConcurrentHashMap<String, ImageRequest> concurrentHashMap2 = C0DVG.LIZ;
                if (C0DVG.LIZIZ) {
                    C0DVG.LIZ.put(objFirstOrNull, objFirstOrNull2);
                }
            }
        }
        Object itemData4 = eCHybridListItemVO.getItemData();
        if ((itemData4 instanceof C597110NNi) && (c597110NNi = (C597110NNi) itemData4) != null) {
            ImageExtensionsKt.LJJIII(c597110NNi.i, imageCallerContext, Integer.valueOf(ExtensionsKt.LIZ(150)), Integer.valueOf(ExtensionsKt.LIZ(150)), false);
        }
    }

    public static final void LIZJ(ECHybridListItemVO eCHybridListItemVO, ECHybridListSectionVO sectionVO) {
        C597200NNr c597200NNr;
        AbstractC597140NNl abstractC597140NNl;
        String sliceActions;
        String sliceItemStates;
        String sliceActions2;
        String sliceItemStates2;
        String sliceItemExtra;
        String sliceItemStates3;
        Intrinsics.checkNotNullParameter(eCHybridListItemVO, "<this>");
        Intrinsics.checkNotNullParameter(sectionVO, "sectionVO");
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("测试轻览");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleSliceCardData:");
        sb.append(eCHybridListItemVO.getItemType());
        eCLoggerTag.d(StringBuilderCache.release(sb));
        Object itemData = eCHybridListItemVO.getItemData();
        String sliceItemExtra2 = null;
        if (itemData instanceof C597200NNr) {
            c597200NNr = (C597200NNr) itemData;
        } else {
            c597200NNr = null;
        }
        if (c597200NNr != null) {
            ECNAMallCardExtra eCNAMallCardExtraLIZJ = eCHybridListItemVO.LIZJ();
            if (eCNAMallCardExtraLIZJ != null) {
                sliceActions2 = eCNAMallCardExtraLIZJ.getSliceActions();
            } else {
                sliceActions2 = null;
            }
            c597200NNr.T = C0DZG.LIZ(sliceActions2);
            ECNAMallCardExtra eCNAMallCardExtraLIZJ2 = eCHybridListItemVO.LIZJ();
            if (eCNAMallCardExtraLIZJ2 != null) {
                sliceItemStates2 = eCNAMallCardExtraLIZJ2.getSliceItemStates();
            } else {
                sliceItemStates2 = null;
            }
            c597200NNr.V = C0DZG.LIZJ(sliceItemStates2);
            ECNAMallCardExtra eCNAMallCardExtraLIZJ3 = eCHybridListItemVO.LIZJ();
            if (eCNAMallCardExtraLIZJ3 != null) {
                sliceItemExtra = eCNAMallCardExtraLIZJ3.getSliceItemExtra();
            } else {
                sliceItemExtra = null;
            }
            c597200NNr.U = C0DZG.LIZIZ(sliceItemExtra);
            ECNAMallCardExtra eCNAMallCardExtraLIZJ4 = eCHybridListItemVO.LIZJ();
            if (eCNAMallCardExtraLIZJ4 != null) {
                sliceItemStates3 = eCNAMallCardExtraLIZJ4.getSliceItemStates();
            } else {
                sliceItemStates3 = null;
            }
            c597200NNr.V = C0DZG.LIZJ(sliceItemStates3);
            ECNAMallCardExtra eCNAMallCardExtraLIZJ5 = eCHybridListItemVO.LIZJ();
            if (eCNAMallCardExtraLIZJ5 != null) {
                eCNAMallCardExtraLIZJ5.getSliceItemType();
            }
        }
        Object itemData2 = eCHybridListItemVO.getItemData();
        if ((itemData2 instanceof ShopSlcProductItemV2) && (abstractC597140NNl = (AbstractC597140NNl) itemData2) != null) {
            ECNAMallCardExtra eCNAMallCardExtraLIZJ6 = eCHybridListItemVO.LIZJ();
            if (eCNAMallCardExtraLIZJ6 != null) {
                sliceActions = eCNAMallCardExtraLIZJ6.getSliceActions();
            } else {
                sliceActions = null;
            }
            abstractC597140NNl.b = C0DZG.LIZ(sliceActions);
            ECNAMallCardExtra eCNAMallCardExtraLIZJ7 = eCHybridListItemVO.LIZJ();
            if (eCNAMallCardExtraLIZJ7 != null) {
                sliceItemStates = eCNAMallCardExtraLIZJ7.getSliceItemStates();
            } else {
                sliceItemStates = null;
            }
            abstractC597140NNl.d = C0DZG.LIZJ(sliceItemStates);
            ECNAMallCardExtra eCNAMallCardExtraLIZJ8 = eCHybridListItemVO.LIZJ();
            if (eCNAMallCardExtraLIZJ8 != null) {
                sliceItemExtra2 = eCNAMallCardExtraLIZJ8.getSliceItemExtra();
            }
            abstractC597140NNl.c = C0DZG.LIZIZ(sliceItemExtra2);
            ECNAMallCardExtra eCNAMallCardExtraLIZJ9 = eCHybridListItemVO.LIZJ();
            if (eCNAMallCardExtraLIZJ9 != null) {
                eCNAMallCardExtraLIZJ9.getSliceItemType();
            }
            abstractC597140NNl.f = sectionVO.getSectionId();
        }
    }

    public static final void LJ(final C0NMQ c0nmq, ECHybridListVO originVO, final boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(c0nmq, "<this>");
        Intrinsics.checkNotNullParameter(originVO, "originVO");
        ECLogService.INSTANCE.tag("测试轻览").d("processECHybridListVO");
        ArrayList<ECHybridListSectionVO> sections = originVO.getSections();
        if (sections != null) {
            Iterator<ECHybridListSectionVO> it = sections.iterator();
            while (it.hasNext()) {
                final ECHybridListSectionVO next = it.next();
                c0nmq.getClass();
                if (Intrinsics.areEqual(next.getSectionId(), "__CLOTHES_PREVIEW_SECTION__")) {
                    final int iIntValue = 3;
                    try {
                        Gson gson = GsonHelper.get();
                        Map<String, String> extra = originVO.getExtra();
                        if (extra != null) {
                            str = extra.get("clothes_preview_config");
                        } else {
                            str = null;
                        }
                        Integer numLIZ = ((C361101Lq) gson.fromJson(str, C361101Lq.class)).LIZ();
                        if (numLIZ != null) {
                            iIntValue = numLIZ.intValue();
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.hyb4.ext1.ShopHybridTabExtKt", "processECHybridListVO", "java/lang/Exception", ProfileManager.VERSION);
                        ILogger.DefaultImpls.e$default(ECLogService.INSTANCE.tag("ECShopHybridProductListPresenter"), e.toString(), null, 2, null);
                    }
                    final ArrayList<ECHybridListItemVO> arrayList = new ArrayList<>();
                    ArrayList<ECHybridListItemVO> items = next.getItems();
                    if (items != null) {
                        CollectionsKt___CollectionsKt.chunked(items, iIntValue, new Function1<List<? extends ECHybridListItemVO>, Object>() { // from class: com.bytedance.android.shopping.store.hybridproduct.extension.ShopHybridTabExtKt$processECHybridListVO$1$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(List<? extends ECHybridListItemVO> list) {
                                ECHybridListItemVO eCHybridListItemVO;
                                ShopSlcProductItemV2 shopSlcProductItemV2;
                                Map<String, ? extends Object> mapEmptyMap;
                                Map<String, ? extends Object> mapEmptyMap2;
                                Map<String, ? extends Object> mapEmptyMap3;
                                Map<String, Object> mapEmptyMap4;
                                List<String> listEmptyList;
                                List<? extends ECHybridListItemVO> threeItems = list;
                                Intrinsics.checkNotNullParameter(threeItems, "threeItems");
                                if (threeItems.size() != iIntValue && z) {
                                    c0nmq.getClass();
                                    return null;
                                }
                                int i = 0;
                                ECHybridListItemVO eCHybridListItemVO2 = (ECHybridListItemVO) CollectionsKt___CollectionsKt.getOrNull(threeItems, 0);
                                if (eCHybridListItemVO2 != null) {
                                    eCHybridListItemVO = eCHybridListItemVO2.clone();
                                } else {
                                    eCHybridListItemVO = new ECHybridListItemVO();
                                }
                                eCHybridListItemVO.setSpanSize(2);
                                eCHybridListItemVO.setItemType(Integer.valueOf(ECHybridListItemType.SHOP_SLICE_CLOTHES_PREVIEW.getType()));
                                C597110NNi c597110NNi = new C597110NNi();
                                try {
                                    for (Object obj : threeItems) {
                                        int i2 = i + 1;
                                        if (i < 0) {
                                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                                        }
                                        Object itemData = ((ECHybridListItemVO) obj).getItemData();
                                        if (itemData instanceof ShopSlcProductItemV2) {
                                            shopSlcProductItemV2 = (ShopSlcProductItemV2) itemData;
                                        } else {
                                            shopSlcProductItemV2 = null;
                                        }
                                        List<Map<String, Object>> list2 = c597110NNi.a;
                                        if (shopSlcProductItemV2 != null) {
                                            mapEmptyMap = shopSlcProductItemV2.a;
                                        } else {
                                            mapEmptyMap = null;
                                        }
                                        if (mapEmptyMap == null) {
                                            mapEmptyMap = MapsKt__MapsKt.emptyMap();
                                        }
                                        ((ArrayList) list2).add(i, mapEmptyMap);
                                        Map<Integer, Map<String, Object>> map = c597110NNi.b;
                                        Integer numValueOf = Integer.valueOf(i);
                                        if (shopSlcProductItemV2 != null) {
                                            mapEmptyMap2 = shopSlcProductItemV2.b;
                                        } else {
                                            mapEmptyMap2 = null;
                                        }
                                        if (mapEmptyMap2 == null) {
                                            mapEmptyMap2 = MapsKt__MapsKt.emptyMap();
                                        }
                                        map.put(numValueOf, mapEmptyMap2);
                                        Map<Integer, Map<String, Object>> map2 = c597110NNi.c;
                                        Integer numValueOf2 = Integer.valueOf(i);
                                        if (shopSlcProductItemV2 != null) {
                                            mapEmptyMap3 = shopSlcProductItemV2.c;
                                        } else {
                                            mapEmptyMap3 = null;
                                        }
                                        if (mapEmptyMap3 == null) {
                                            mapEmptyMap3 = MapsKt__MapsKt.emptyMap();
                                        }
                                        map2.put(numValueOf2, mapEmptyMap3);
                                        Map<Integer, Map<String, Object>> map3 = c597110NNi.d;
                                        Integer numValueOf3 = Integer.valueOf(i);
                                        if (shopSlcProductItemV2 != null) {
                                            mapEmptyMap4 = shopSlcProductItemV2.d;
                                        } else {
                                            mapEmptyMap4 = null;
                                        }
                                        if (mapEmptyMap4 == null) {
                                            mapEmptyMap4 = MapsKt__MapsKt.emptyMap();
                                        }
                                        map3.put(numValueOf3, mapEmptyMap4);
                                        List<String> list3 = c597110NNi.i;
                                        if (shopSlcProductItemV2 == null || (listEmptyList = shopSlcProductItemV2.n) == null) {
                                            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                                        }
                                        ((ArrayList) list3).addAll(listEmptyList);
                                        c597110NNi.h = "103";
                                        i = i2;
                                    }
                                } catch (Exception e2) {
                                    CatcherTrace.reportThrowable(e2, "c.b.a.sh.sto.hyb4.ext1.ShopHybridTabExtKt$processECHybridListVO$1$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                                }
                                eCHybridListItemVO.setItemData(c597110NNi);
                                eCHybridListItemVO.LJIIZILJ(ECHybridGsonUtilKt.toJSONString(c597110NNi));
                                return Boolean.valueOf(arrayList.add(eCHybridListItemVO));
                            }
                        });
                    }
                    next.setItems(arrayList);
                }
            }
        }
    }
}
