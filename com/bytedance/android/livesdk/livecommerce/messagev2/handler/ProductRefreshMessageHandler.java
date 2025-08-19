package com.bytedance.android.livesdk.livecommerce.messagev2.handler;

import X.C0A3F;
import X.C0ONV;
import X.C0OP6;
import X.C0OV6;
import X.C623060OPd;
import X.C623070OPe;
import X.C623160OPn;
import X.C623220OPt;
import X.C980220bVR;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.model.promotion.ECUIPromotionV2;
import com.bytedance.android.ec.model.response.ECAuctionAtmosphere;
import com.bytedance.android.ec.model.response.ECAuctionCurrentUserInfo;
import com.bytedance.android.ec.model.response.ECAuctionInfo;
import com.bytedance.android.ec.model.response.PriceDescriptionText;
import com.bytedance.android.livesdk.livecommerce.model.AuctionAtmosphere;
import com.bytedance.android.livesdk.livecommerce.model.AuctionInfo;
import com.bytedance.android.livesdk.livecommerce.model.AuctionUser;
import com.bytedance.android.livesdk.livecommerce.model.ECV2HotAtmosphere;
import com.bytedance.android.livesdk.livecommerce.model.ProductInfo;
import com.bytedance.android.livesdk.livecommerce.model.ProductRefreshMessage;
import com.bytedance.android.livesdk.livecommerce.model.Request;
import com.bytedance.android.livesdk.livecommerce.model.RequestInfo;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS11S0501000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public abstract class ProductRefreshMessageHandler {
    public static final /* synthetic */ int LIZIZ = 0;
    public final C980220bVR LIZ = new C980220bVR();

    public abstract int LIZ();

    public abstract int LIZIZ();

    public boolean LIZJ(int i) {
        return true;
    }

    public abstract void LIZLLL(int i, String str);

    public abstract void LJFF(String str, Map<String, String> map, List<String> list, Function1<? super C0OP6, Unit> function1, C0OV6 c0ov6);

    public final void LJ(ProductRefreshMessage message, List<? extends C0OP6> list, Function2<? super C0OP6, ? super Integer, Unit> function2, C0OV6 c0ov6) {
        Map<Integer, Request> map;
        Request request;
        ECUIPromotionV2 eCUIPromotionV2;
        C623160OPn c623160OPnLIZJ;
        C623070OPe c623070OPe;
        PriceDescriptionText priceDescriptionTextLIZLLL;
        ECAuctionAtmosphere eCAuctionAtmosphereLIZ;
        ECUIPromotion eCUIPromotion;
        ECAuctionAtmosphere eCAuctionAtmosphereLIZ2;
        ECAuctionCurrentUserInfo eCAuctionCurrentUserInfo;
        ECUIPromotionV2 eCUIPromotionV22;
        C0ONV image;
        ECUIPromotion eCUIPromotion2;
        Intrinsics.checkNotNullParameter(message, "message");
        if (!LIZJ(message.e)) {
            return;
        }
        int i = message.e;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            AuctionAtmosphere auctionAtmosphere = message.j;
                            if (auctionAtmosphere != null && list != null) {
                                for (C0OP6 c0op6 : list) {
                                    if ((c0op6 instanceof ECUIPromotion) && (eCUIPromotion2 = (ECUIPromotion) c0op6) != null) {
                                        AuctionAtmosphere.Companion.getClass();
                                        eCUIPromotion2.auctionAtmosphere = C0A3F.LIZ(auctionAtmosphere);
                                    }
                                    if ((c0op6 instanceof ECUIPromotionV2) && (eCUIPromotionV22 = (ECUIPromotionV2) c0op6) != null && (image = eCUIPromotionV22.getImage()) != null) {
                                        AuctionAtmosphere.Companion.getClass();
                                        image.LJIIIIZZ(C0A3F.LIZ(auctionAtmosphere));
                                    }
                                }
                            }
                            LIZLLL(5, String.valueOf(message.b));
                            return;
                        }
                        return;
                    }
                    AuctionInfo auctionInfo = message.i;
                    if (auctionInfo != null && list != null) {
                        for (C0OP6 c0op62 : list) {
                            if ((c0op62 instanceof ECUIPromotion) && (eCUIPromotion = (ECUIPromotion) c0op62) != null) {
                                ECAuctionInfo eCAuctionInfo = eCUIPromotion.auctionV2;
                                if (eCAuctionInfo != null) {
                                    eCAuctionInfo.setPrice(auctionInfo.price);
                                }
                                ECAuctionInfo eCAuctionInfo2 = eCUIPromotion.auctionV2;
                                if (eCAuctionInfo2 != null) {
                                    eCAuctionInfo2.setPriceLabel(auctionInfo.priceLabel);
                                }
                                ECAuctionInfo eCAuctionInfo3 = eCUIPromotion.auctionV2;
                                if (eCAuctionInfo3 != null) {
                                    eCAuctionInfo3.setEndTime(auctionInfo.endTime);
                                }
                                ECAuctionInfo eCAuctionInfo4 = eCUIPromotion.auctionV2;
                                if (eCAuctionInfo4 != null) {
                                    AuctionUser auctionUser = auctionInfo.currentUser;
                                    if (auctionUser != null) {
                                        AuctionUser.Companion.getClass();
                                        eCAuctionCurrentUserInfo = new ECAuctionCurrentUserInfo(null, null, 0L, false);
                                        eCAuctionCurrentUserInfo.setSelf(auctionUser.isSelf);
                                        eCAuctionCurrentUserInfo.setUserName(auctionUser.name);
                                        ECUrlModel eCUrlModel = new ECUrlModel();
                                        String str = auctionUser.profile;
                                        if (str == null) {
                                            str = "";
                                        }
                                        eCUrlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(str));
                                        eCAuctionCurrentUserInfo.setUserPic(eCUrlModel);
                                    } else {
                                        eCAuctionCurrentUserInfo = null;
                                    }
                                    eCAuctionInfo4.setCurrentUserInfo(eCAuctionCurrentUserInfo);
                                }
                                AuctionAtmosphere auctionAtmosphere2 = auctionInfo.atmosphere;
                                if (auctionAtmosphere2 != null) {
                                    AuctionAtmosphere.Companion.getClass();
                                    eCAuctionAtmosphereLIZ2 = C0A3F.LIZ(auctionAtmosphere2);
                                } else {
                                    eCAuctionAtmosphereLIZ2 = null;
                                }
                                eCUIPromotion.auctionAtmosphere = eCAuctionAtmosphereLIZ2;
                            }
                            if ((c0op62 instanceof ECUIPromotionV2) && (eCUIPromotionV2 = (ECUIPromotionV2) c0op62) != null) {
                                C0ONV image2 = eCUIPromotionV2.getImage();
                                if (image2 != null) {
                                    AuctionAtmosphere auctionAtmosphere3 = auctionInfo.atmosphere;
                                    if (auctionAtmosphere3 != null) {
                                        AuctionAtmosphere.Companion.getClass();
                                        eCAuctionAtmosphereLIZ = C0A3F.LIZ(auctionAtmosphere3);
                                    } else {
                                        eCAuctionAtmosphereLIZ = null;
                                    }
                                    image2.LJIIIIZZ(eCAuctionAtmosphereLIZ);
                                }
                                C623060OPd price = eCUIPromotionV2.getPrice();
                                if (price != null && (c623160OPnLIZJ = price.LIZJ()) != null) {
                                    C623220OPt c623220OPtLIZIZ = c623160OPnLIZJ.LIZIZ();
                                    if (c623220OPtLIZIZ != null) {
                                        c623220OPtLIZIZ.LIZLLL(auctionInfo.price);
                                    }
                                    List<C623070OPe> listLIZ = c623160OPnLIZJ.LIZ();
                                    if (listLIZ != null && (c623070OPe = (C623070OPe) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ)) != null && (priceDescriptionTextLIZLLL = c623070OPe.LIZLLL()) != null) {
                                        priceDescriptionTextLIZLLL.LIZIZ(auctionInfo.priceLabel);
                                    }
                                }
                                eCUIPromotionV2.setAuctionV2EndTime(auctionInfo.endTime);
                            }
                        }
                    }
                    LIZLLL(4, String.valueOf(message.b));
                    return;
                }
                ECV2HotAtmosphere eCV2HotAtmosphere = message.h;
                if (eCV2HotAtmosphere != null && list != null) {
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        ((C0OP6) it.next()).updateHotAtmosphere(eCV2HotAtmosphere);
                    }
                }
                LIZLLL(3, String.valueOf(message.b));
                return;
            }
            ProductInfo productInfo = message.g;
            if (productInfo != null) {
                String str2 = productInfo.title;
                if (str2 != null && list != null) {
                    Iterator<T> it2 = list.iterator();
                    while (it2.hasNext()) {
                        ((C0OP6) it2.next()).setTitle(str2);
                    }
                }
                String str3 = productInfo.cover;
                if (str3 != null && list != null) {
                    Iterator<T> it3 = list.iterator();
                    while (it3.hasNext()) {
                        ((C0OP6) it3.next()).setCover(str3);
                    }
                }
                LIZLLL(2, String.valueOf(message.b));
                return;
            }
            return;
        }
        RequestInfo requestInfo = message.f;
        if (requestInfo != null) {
            int iLIZ = LIZ();
            if (iLIZ != 1) {
                if (iLIZ == 2) {
                    map = requestInfo.pop;
                } else {
                    return;
                }
            } else {
                map = requestInfo.list;
            }
            if (map != null && (request = map.get(Integer.valueOf(LIZIZ()))) != null) {
                Pair pair = new Pair(Integer.valueOf(LIZIZ()), request);
                int iIntValue = ((Number) pair.getFirst()).intValue();
                Request request2 = (Request) pair.getSecond();
                UtilityKotlinExtentionsKt.LIZLLL(request2.path, request2.params, new ALambdaS11S0501000_14(request2, (Request) this, (ProductRefreshMessageHandler) message, (ProductRefreshMessage) c0ov6, (C0OV6) function2, (Function2<? super C0OP6, ? super Integer, Unit>) iIntValue, 1));
            }
        }
    }
}
