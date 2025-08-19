package com.ss.android.ugc.aweme.live.goodsshelves.service;

import X.C1015870cQw;
import X.C1015900cQz;
import X.C1GS9;
import X.C2340401Gcd;
import X.C2342311Gfi;
import X.C2343041Ggt;
import X.C2343121Gh1;
import X.C2343131Gh2;
import X.C857530Xdk;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.DisplayControl;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesCard;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveLocalLifeCardData;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.PoiInfo;
import com.ss.android.ugc.aweme.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel;
import com.ss.android.ugc.aweme.live.model.GroupPurchaseMinusSale;
import com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes48.dex */
public final class CardShowManager {
    public final Context LIZ;
    public final String LIZIZ;
    public final List<String> LIZJ;
    public final List<String> LIZLLL;
    public final List<String> LJ;
    public final List<String> LJFF;
    public String LJI;

    public final void setServerTime(long j) {
    }

    public final void clear() {
        ((ArrayList) this.LIZJ).clear();
        ((ArrayList) this.LIZLLL).clear();
        ((ArrayList) this.LJ).clear();
        ((ArrayList) this.LJFF).clear();
        this.LJI = "";
    }

    public CardShowManager(Context context, String uniqueKey) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        this.LIZ = context;
        this.LIZIZ = uniqueKey;
        this.LIZJ = new ArrayList();
        this.LIZLLL = new ArrayList();
        this.LJ = new ArrayList();
        this.LJFF = new ArrayList();
        this.LJI = "";
    }

    public final void reportShow(List<LiveGoodsShelvesCard> cardShowList, int i, boolean z, int i2, C1GS9 c1gs9, Boolean bool) throws JSONException {
        String grouponId;
        LiveLocalLifeCardData card_data;
        String grouponId2;
        String str;
        String str2;
        String str3;
        String str4;
        String grouponId3;
        boolean z2;
        LiveLocalLifeCardData card_data2;
        DisplayControl displayControl;
        Integer buttonJumpType;
        String str5;
        String grouponId4;
        String string;
        String string2;
        String string3;
        String poiId;
        PoiInfo poi;
        Long merchantAccountId;
        LiveLocalLifeCardData card_data3;
        GroupPurchaseMinusSale minusSale;
        String saleId;
        String str6;
        String grouponId5;
        String string4;
        String string5;
        String poiId2;
        PoiInfo poi2;
        String grouponId6;
        String string6;
        String string7;
        String poiId3;
        PoiInfo poi3;
        String str7;
        String str8;
        String grouponId7;
        String grouponId8;
        String string8;
        String string9;
        String str9;
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModelDl1;
        String poiId4;
        PoiInfo poi4;
        LiveLocalLifeCardData card_data4;
        Intrinsics.checkNotNullParameter(cardShowList, "cardShowList");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        String str10 = "";
        LiveGoodsShelvesCard liveGoodsShelvesCard = null;
        boolean z3 = false;
        for (LiveGoodsShelvesCard liveGoodsShelvesCard2 : cardShowList) {
            if (liveGoodsShelvesCard2 != null && (card_data4 = liveGoodsShelvesCard2.getCard_data()) != null) {
                grouponId3 = card_data4.getGrouponId();
            } else {
                grouponId3 = null;
            }
            if (liveGoodsShelvesCard2 != null && liveGoodsShelvesCard2.is_showing()) {
                if (i2 != 2 || liveGoodsShelvesCard2.isExplainingBar()) {
                    liveGoodsShelvesCard = liveGoodsShelvesCard2;
                }
                if (grouponId3 != null) {
                    str10 = grouponId3;
                }
            }
            String isPoiShow = C2343131Gh2.LJIIJ(liveGoodsShelvesCard2, i, c1gs9, bool);
            if (grouponId3 != null && grouponId3.length() != 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!z2 && !((ArrayList) this.LIZJ).contains(grouponId3) && !liveGoodsShelvesCard2.isExplainingBar()) {
                String uniqueKey = this.LIZIZ;
                Context context = this.LIZ;
                Boolean boolValueOf = Boolean.valueOf(z);
                Integer numValueOf = Integer.valueOf(i2);
                if (c1gs9 != null) {
                    str7 = c1gs9.LIZ;
                    str8 = c1gs9.LIZLLL;
                } else {
                    str7 = null;
                    str8 = null;
                }
                Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
                Intrinsics.checkNotNullParameter(isPoiShow, "isPoiShow");
                LiveLocalLifeCardData card_data5 = liveGoodsShelvesCard2.getCard_data();
                Pair[] pairArr = new Pair[9];
                if (card_data5 != null) {
                    grouponId7 = card_data5.getGrouponId();
                } else {
                    grouponId7 = null;
                }
                pairArr[0] = TuplesKt.to("product_id", grouponId7);
                if (card_data5 != null) {
                    grouponId8 = card_data5.getGrouponId();
                } else {
                    grouponId8 = null;
                }
                pairArr[1] = TuplesKt.to("spu_id", grouponId8);
                pairArr[2] = TuplesKt.to("order", Integer.valueOf(liveGoodsShelvesCard2.getLocalOrder()).toString());
                pairArr[3] = TuplesKt.to("is_poi_show", isPoiShow);
                pairArr[4] = TuplesKt.to("project_card_location", "shelf");
                LiveLocalLifeCardData card_data6 = liveGoodsShelvesCard2.getCard_data();
                if (card_data6 == null || (string8 = Integer.valueOf(card_data6.getProductType()).toString()) == null) {
                    string8 = "";
                }
                pairArr[5] = TuplesKt.to("product_type", string8);
                LiveLocalLifeCardData card_data7 = liveGoodsShelvesCard2.getCard_data();
                if (card_data7 == null || (string9 = Integer.valueOf(card_data7.getProductBizline()).toString()) == null) {
                    string9 = "";
                }
                pairArr[6] = TuplesKt.to("product_bizline", string9);
                pairArr[7] = TuplesKt.to("page_source", str7);
                pairArr[8] = TuplesKt.to("shelf_from_position", str8);
                Map map = MapsKt__MapsKt.mutableMapOf(pairArr);
                C2343131Gh2.LIZJ(map, liveGoodsShelvesCard2);
                C2343131Gh2.LJ(uniqueKey, map);
                C2343131Gh2.LJI(map, liveGoodsShelvesCard2);
                C2343131Gh2.LJIIIIZZ(map, liveGoodsShelvesCard2);
                C2343131Gh2.LJII(map, liveGoodsShelvesCard2, boolValueOf, numValueOf, isPoiShow, true);
                C2343131Gh2.LJIIIZ(context, liveGoodsShelvesCard2, map);
                Intrinsics.checkNotNullParameter(map, "map");
                map.put("is_selling_point_show", "0");
                if (Intrinsics.areEqual(isPoiShow, ProfileManager.VERSION)) {
                    if (card_data5 != null && (poi4 = card_data5.getPoi()) != null) {
                        poiId4 = poi4.getPoiId();
                    } else {
                        poiId4 = null;
                    }
                    map.put("poi_id", poiId4);
                }
                if (!C2342311Gfi.LJI()) {
                    C1015900cQz c1015900cQz = new C1015900cQz("c7378.d0", null);
                    LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(uniqueKey);
                    if (liveLocalLifeViewModelLIZ != null && (liveGoodsShelvesViewModelDl1 = liveLocalLifeViewModelLIZ.dl1(1)) != null) {
                        str9 = liveGoodsShelvesViewModelDl1.z;
                    } else {
                        str9 = null;
                    }
                    c1015900cQz.LIZIZ = str9;
                    c1015900cQz.LIZJ.setAddBtmChain(true);
                    C1015870cQw.LIZJ(map, c1015900cQz);
                }
                C2343131Gh2.LIZIZ(map, liveGoodsShelvesCard2, Boolean.TRUE, "icon");
                Map<String, String> extraMap = liveGoodsShelvesCard2.getExtraMap();
                if (extraMap != null) {
                    map.putAll(extraMap);
                }
                C2343041Ggt.LIZJ(uniqueKey, "mp_show", liveGoodsShelvesCard2, isPoiShow, null);
                C2343121Gh1.LJ(uniqueKey, map);
                C2340401Gcd.LIZ("live_life_project_card_show", map, true);
                z3 = true;
            }
            if (grouponId3 != null) {
                if (grouponId3.length() != 0 && C2343121Gh1.LJIJJ(liveGoodsShelvesCard2.getCard_data())) {
                    arrayList.add(grouponId3);
                    if (!((ArrayList) this.LIZLLL).contains(grouponId3)) {
                        Context context2 = this.LIZ;
                        Intrinsics.checkNotNullParameter(isPoiShow, "isPoiShow");
                        LiveLocalLifeCardData card_data8 = liveGoodsShelvesCard2.getCard_data();
                        Pair[] pairArr2 = new Pair[5];
                        if (card_data8 != null) {
                            grouponId6 = card_data8.getGrouponId();
                        } else {
                            grouponId6 = null;
                        }
                        pairArr2[0] = TuplesKt.to("product_id", grouponId6);
                        LiveLocalLifeCardData card_data9 = liveGoodsShelvesCard2.getCard_data();
                        if (card_data9 == null || (string6 = Integer.valueOf(card_data9.getProductType()).toString()) == null) {
                            string6 = "";
                        }
                        pairArr2[1] = TuplesKt.to("product_type", string6);
                        LiveLocalLifeCardData card_data10 = liveGoodsShelvesCard2.getCard_data();
                        if (card_data10 == null || (string7 = Integer.valueOf(card_data10.getProductBizline()).toString()) == null) {
                            string7 = "";
                        }
                        pairArr2[2] = TuplesKt.to("product_bizline", string7);
                        pairArr2[3] = TuplesKt.to("order", Integer.valueOf(liveGoodsShelvesCard2.getLocalOrder()).toString());
                        pairArr2[4] = TuplesKt.to("is_poi_show", isPoiShow);
                        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr2);
                        if (Intrinsics.areEqual(isPoiShow, ProfileManager.VERSION)) {
                            if (card_data8 != null && (poi3 = card_data8.getPoi()) != null) {
                                poiId3 = poi3.getPoiId();
                            } else {
                                poiId3 = null;
                            }
                            mapMutableMapOf.put("poi_id", poiId3);
                        }
                        C2343131Gh2.LIZLLL(context2, liveGoodsShelvesCard2, mapMutableMapOf);
                        C2343131Gh2.LIZ(mapMutableMapOf, liveGoodsShelvesCard2);
                        C2343131Gh2.LJIIIZ(context2, liveGoodsShelvesCard2, mapMutableMapOf);
                        Map<String, String> extraMap2 = liveGoodsShelvesCard2.getExtraMap();
                        if (extraMap2 != null) {
                            mapMutableMapOf.putAll(extraMap2);
                        }
                        C2340401Gcd.LIZ("live_life_project_seckill_card_show", mapMutableMapOf, true);
                    }
                }
                if (grouponId3 != null) {
                    if (grouponId3.length() != 0 && (card_data3 = liveGoodsShelvesCard2.getCard_data()) != null && (minusSale = card_data3.getMinusSale()) != null && (saleId = minusSale.getSaleId()) != null && saleId.length() > 0) {
                        arrayList2.add(grouponId3);
                        if (!((ArrayList) this.LJ).contains(grouponId3)) {
                            Context context3 = this.LIZ;
                            if (c1gs9 != null) {
                                str6 = c1gs9.LIZLLL;
                            } else {
                                str6 = null;
                            }
                            Intrinsics.checkNotNullParameter(isPoiShow, "isPoiShow");
                            LiveLocalLifeCardData card_data11 = liveGoodsShelvesCard2.getCard_data();
                            Pair[] pairArr3 = new Pair[6];
                            if (card_data11 != null) {
                                grouponId5 = card_data11.getGrouponId();
                            } else {
                                grouponId5 = null;
                            }
                            pairArr3[0] = TuplesKt.to("product_id", grouponId5);
                            LiveLocalLifeCardData card_data12 = liveGoodsShelvesCard2.getCard_data();
                            if (card_data12 == null || (string4 = Integer.valueOf(card_data12.getProductType()).toString()) == null) {
                                string4 = "";
                            }
                            pairArr3[1] = TuplesKt.to("product_type", string4);
                            LiveLocalLifeCardData card_data13 = liveGoodsShelvesCard2.getCard_data();
                            if (card_data13 == null || (string5 = Integer.valueOf(card_data13.getProductBizline()).toString()) == null) {
                                string5 = "";
                            }
                            pairArr3[2] = TuplesKt.to("product_bizline", string5);
                            pairArr3[3] = TuplesKt.to("order", Integer.valueOf(liveGoodsShelvesCard2.getLocalOrder()).toString());
                            pairArr3[4] = TuplesKt.to("is_poi_show", isPoiShow);
                            pairArr3[5] = TuplesKt.to("shelf_from_position", str6);
                            Map mapMutableMapOf2 = MapsKt__MapsKt.mutableMapOf(pairArr3);
                            if (Intrinsics.areEqual(isPoiShow, ProfileManager.VERSION)) {
                                if (card_data11 != null && (poi2 = card_data11.getPoi()) != null) {
                                    poiId2 = poi2.getPoiId();
                                } else {
                                    poiId2 = null;
                                }
                                mapMutableMapOf2.put("poi_id", poiId2);
                            }
                            C2343131Gh2.LJFF(mapMutableMapOf2, liveGoodsShelvesCard2);
                            C2343131Gh2.LJIIIZ(context3, liveGoodsShelvesCard2, mapMutableMapOf2);
                            Map<String, String> extraMap3 = liveGoodsShelvesCard2.getExtraMap();
                            if (extraMap3 != null) {
                                mapMutableMapOf2.putAll(extraMap3);
                            }
                            C2340401Gcd.LIZ("live_life_project_card_exclusive_show", mapMutableMapOf2, true);
                        }
                    }
                    if (grouponId3 != null && grouponId3.length() != 0 && (card_data2 = liveGoodsShelvesCard2.getCard_data()) != null && (displayControl = card_data2.getDisplayControl()) != null && (buttonJumpType = displayControl.getButtonJumpType()) != null && buttonJumpType.intValue() == 2) {
                        arrayList3.add(grouponId3);
                        if (!((ArrayList) this.LJFF).contains(grouponId3)) {
                            if (c1gs9 != null) {
                                str5 = c1gs9.LIZLLL;
                            } else {
                                str5 = null;
                            }
                            Intrinsics.checkNotNullParameter(isPoiShow, "isPoiShow");
                            LiveLocalLifeCardData card_data14 = liveGoodsShelvesCard2.getCard_data();
                            Pair[] pairArr4 = new Pair[8];
                            if (card_data14 != null) {
                                grouponId4 = card_data14.getGrouponId();
                            } else {
                                grouponId4 = null;
                            }
                            pairArr4[0] = TuplesKt.to("product_id", grouponId4);
                            LiveLocalLifeCardData card_data15 = liveGoodsShelvesCard2.getCard_data();
                            if (card_data15 == null || (string = Integer.valueOf(card_data15.getProductType()).toString()) == null) {
                                string = "";
                            }
                            pairArr4[1] = TuplesKt.to("product_type", string);
                            LiveLocalLifeCardData card_data16 = liveGoodsShelvesCard2.getCard_data();
                            if (card_data16 == null || (string2 = Integer.valueOf(card_data16.getProductBizline()).toString()) == null) {
                                string2 = "";
                            }
                            pairArr4[2] = TuplesKt.to("product_bizline", string2);
                            pairArr4[3] = TuplesKt.to("order", Integer.valueOf(liveGoodsShelvesCard2.getLocalOrder()).toString());
                            pairArr4[4] = TuplesKt.to("is_poi_show", isPoiShow);
                            pairArr4[5] = TuplesKt.to("shelf_from_position", str5);
                            pairArr4[6] = TuplesKt.to("entrance_type", "button");
                            LiveLocalLifeCardData card_data17 = liveGoodsShelvesCard2.getCard_data();
                            if (card_data17 == null || (merchantAccountId = card_data17.getMerchantAccountId()) == null || (string3 = merchantAccountId.toString()) == null) {
                                string3 = "";
                            }
                            pairArr4[7] = TuplesKt.to("life_account_id", string3);
                            Map mapMutableMapOf3 = MapsKt__MapsKt.mutableMapOf(pairArr4);
                            if (Intrinsics.areEqual(isPoiShow, ProfileManager.VERSION)) {
                                if (card_data14 != null && (poi = card_data14.getPoi()) != null) {
                                    poiId = poi.getPoiId();
                                } else {
                                    poiId = null;
                                }
                                mapMutableMapOf3.put("poi_id", poiId);
                            }
                            Map<String, String> extraMap4 = liveGoodsShelvesCard2.getExtraMap();
                            if (extraMap4 != null) {
                                mapMutableMapOf3.putAll(extraMap4);
                            }
                            C2340401Gcd.LIZ("life_member_entrance_show", mapMutableMapOf3, true);
                        }
                    }
                }
            }
        }
        if (liveGoodsShelvesCard != null) {
            String str11 = this.LJI;
            LiveLocalLifeCardData card_data18 = liveGoodsShelvesCard.getCard_data();
            if (card_data18 != null) {
                grouponId2 = card_data18.getGrouponId();
            } else {
                grouponId2 = null;
            }
            if (!Intrinsics.areEqual(str11, grouponId2)) {
                if (liveGoodsShelvesCard.isExplainingBar() && i2 == 2) {
                    Context context4 = this.LIZ;
                    String strLJIIJ = C2343131Gh2.LJIIJ(liveGoodsShelvesCard, i, c1gs9, bool);
                    Boolean boolValueOf2 = Boolean.valueOf(z);
                    Integer numValueOf2 = Integer.valueOf(i2);
                    if (c1gs9 != null) {
                        str3 = c1gs9.LIZ;
                        str4 = c1gs9.LIZLLL;
                    } else {
                        str3 = null;
                        str4 = null;
                    }
                    C2343131Gh2.LJIILIIL(context4, liveGoodsShelvesCard, strLJIIJ, "bar", boolValueOf2, numValueOf2, str3, str4);
                } else if (i2 != 2) {
                    Context context5 = this.LIZ;
                    String strLJIIJ2 = C2343131Gh2.LJIIJ(liveGoodsShelvesCard, i, c1gs9, bool);
                    Boolean boolValueOf3 = Boolean.valueOf(z);
                    Integer numValueOf3 = Integer.valueOf(i2);
                    if (c1gs9 != null) {
                        str = c1gs9.LIZ;
                        str2 = c1gs9.LIZLLL;
                    } else {
                        str = null;
                        str2 = null;
                    }
                    C2343131Gh2.LJIILIIL(context5, liveGoodsShelvesCard, strLJIIJ2, "card", boolValueOf3, numValueOf3, str, str2);
                }
            }
        }
        this.LJI = str10;
        if (z3) {
            ((ArrayList) this.LIZJ).clear();
            for (LiveGoodsShelvesCard liveGoodsShelvesCard3 : cardShowList) {
                List<String> list = this.LIZJ;
                if (liveGoodsShelvesCard3 != null && (card_data = liveGoodsShelvesCard3.getCard_data()) != null) {
                    grouponId = card_data.getGrouponId();
                } else {
                    grouponId = null;
                }
                ((ArrayList) list).add(grouponId);
            }
        }
        ((ArrayList) this.LIZLLL).clear();
        ((ArrayList) this.LIZLLL).addAll(arrayList);
        ((ArrayList) this.LJ).clear();
        ((ArrayList) this.LJ).addAll(arrayList2);
        ((ArrayList) this.LJFF).clear();
        ((ArrayList) this.LJFF).addAll(arrayList3);
    }
}
