package com.bytedance.locallife.live.goodsshelves.service;

import X.C1GSS;
import X.C2343111Gh0;
import android.content.Context;
import com.bytedance.locallife.live.goodsshelves.bean.DisplayControl;
import com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesCard;
import com.bytedance.locallife.live.goodsshelves.bean.LiveLocalLifeCardData;
import com.bytedance.locallife.live.model.GroupPurchaseMinusSale;
import com.bytedance.locallife.live.tracker.LiveGoodShelvesShowAndClickTrackerKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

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

    public final void reportShow(List<LiveGoodsShelvesCard> cardShowList, int i, boolean z, int i2, C1GSS c1gss, Boolean bool) {
        String grouponId;
        LiveLocalLifeCardData card_data;
        String grouponId2;
        int i3;
        String str;
        String str2;
        String str3;
        String str4;
        String grouponId3;
        LiveLocalLifeCardData card_data2;
        DisplayControl displayControl;
        Integer buttonJumpType;
        String str5;
        GroupPurchaseMinusSale minusSale;
        String saleId;
        String str6;
        String str7;
        String str8;
        LiveLocalLifeCardData card_data3;
        Intrinsics.checkNotNullParameter(cardShowList, "cardShowList");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        String str9 = "";
        LiveGoodsShelvesCard liveGoodsShelvesCard = null;
        boolean z2 = false;
        for (LiveGoodsShelvesCard liveGoodsShelvesCard2 : cardShowList) {
            if (liveGoodsShelvesCard2 != null && (card_data3 = liveGoodsShelvesCard2.getCard_data()) != null) {
                grouponId3 = card_data3.getGrouponId();
            } else {
                grouponId3 = null;
            }
            if (liveGoodsShelvesCard2 != null && liveGoodsShelvesCard2.is_showing()) {
                if (i2 != 2 || liveGoodsShelvesCard2.isExplainingBar()) {
                    liveGoodsShelvesCard = liveGoodsShelvesCard2;
                }
                if (grouponId3 != null) {
                    str9 = grouponId3;
                }
            }
            String strIsPoiShow = LiveGoodShelvesShowAndClickTrackerKt.isPoiShow(liveGoodsShelvesCard2, i, c1gss, bool);
            if (grouponId3 != null && grouponId3.length() != 0 && !((ArrayList) this.LIZJ).contains(grouponId3) && !liveGoodsShelvesCard2.isExplainingBar()) {
                String str10 = this.LIZIZ;
                Context context = this.LIZ;
                Boolean boolValueOf = Boolean.valueOf(z);
                Integer numValueOf = Integer.valueOf(i2);
                if (c1gss != null) {
                    str7 = c1gss.LIZ;
                    str8 = c1gss.LIZLLL;
                } else {
                    str7 = null;
                    str8 = null;
                }
                LiveGoodShelvesShowAndClickTrackerKt.sendCardShowLog(str10, context, liveGoodsShelvesCard2, strIsPoiShow, "shelf", boolValueOf, numValueOf, str7, str8);
                z2 = true;
            }
            if (grouponId3 != null) {
                if (grouponId3.length() != 0) {
                    if (C2343111Gh0.LJIJJ(liveGoodsShelvesCard2.getCard_data())) {
                        arrayList.add(grouponId3);
                        if (!((ArrayList) this.LIZLLL).contains(grouponId3)) {
                            LiveGoodShelvesShowAndClickTrackerKt.sendFlashSaleShowLog(this.LIZ, liveGoodsShelvesCard2, strIsPoiShow);
                        }
                    }
                    if (grouponId3 != null) {
                    }
                }
                if (grouponId3.length() != 0) {
                    LiveLocalLifeCardData card_data4 = liveGoodsShelvesCard2.getCard_data();
                    if (card_data4 != null && (minusSale = card_data4.getMinusSale()) != null && (saleId = minusSale.getSaleId()) != null && saleId.length() > 0) {
                        arrayList2.add(grouponId3);
                        if (!((ArrayList) this.LJ).contains(grouponId3)) {
                            Context context2 = this.LIZ;
                            if (c1gss != null) {
                                str6 = c1gss.LIZLLL;
                            } else {
                                str6 = null;
                            }
                            LiveGoodShelvesShowAndClickTrackerKt.sendMinusSaleShow(context2, liveGoodsShelvesCard2, strIsPoiShow, str6);
                        }
                    }
                    if (grouponId3 != null) {
                    }
                }
                if (grouponId3.length() != 0 && (card_data2 = liveGoodsShelvesCard2.getCard_data()) != null && (displayControl = card_data2.getDisplayControl()) != null && (buttonJumpType = displayControl.getButtonJumpType()) != null && buttonJumpType.intValue() == 2) {
                    arrayList3.add(grouponId3);
                    if (!((ArrayList) this.LJFF).contains(grouponId3)) {
                        Context context3 = this.LIZ;
                        if (c1gss != null) {
                            str5 = c1gss.LIZLLL;
                        } else {
                            str5 = null;
                        }
                        LiveGoodShelvesShowAndClickTrackerKt.sendMemberExclusiveShow(context3, liveGoodsShelvesCard2, strIsPoiShow, str5);
                    }
                }
            }
        }
        if (liveGoodsShelvesCard != null) {
            String str11 = this.LJI;
            LiveLocalLifeCardData card_data5 = liveGoodsShelvesCard.getCard_data();
            if (card_data5 != null) {
                grouponId2 = card_data5.getGrouponId();
            } else {
                grouponId2 = null;
            }
            if (!Intrinsics.areEqual(str11, grouponId2)) {
                if (liveGoodsShelvesCard.isExplainingBar()) {
                    i3 = 2;
                    if (i2 == 2) {
                        Context context4 = this.LIZ;
                        String strIsPoiShow2 = LiveGoodShelvesShowAndClickTrackerKt.isPoiShow(liveGoodsShelvesCard, i, c1gss, bool);
                        Boolean boolValueOf2 = Boolean.valueOf(z);
                        Integer numValueOf2 = Integer.valueOf(i2);
                        if (c1gss != null) {
                            str3 = c1gss.LIZ;
                            str4 = c1gss.LIZLLL;
                        } else {
                            str3 = null;
                            str4 = null;
                        }
                        LiveGoodShelvesShowAndClickTrackerKt.sendExplainShow(context4, liveGoodsShelvesCard, strIsPoiShow2, "bar", boolValueOf2, numValueOf2, str3, str4);
                    }
                } else {
                    i3 = 2;
                }
                if (i2 != i3) {
                    Context context5 = this.LIZ;
                    String strIsPoiShow3 = LiveGoodShelvesShowAndClickTrackerKt.isPoiShow(liveGoodsShelvesCard, i, c1gss, bool);
                    Boolean boolValueOf3 = Boolean.valueOf(z);
                    Integer numValueOf3 = Integer.valueOf(i2);
                    if (c1gss != null) {
                        str = c1gss.LIZ;
                        str2 = c1gss.LIZLLL;
                    } else {
                        str = null;
                        str2 = null;
                    }
                    LiveGoodShelvesShowAndClickTrackerKt.sendExplainShow(context5, liveGoodsShelvesCard, strIsPoiShow3, "card", boolValueOf3, numValueOf3, str, str2);
                }
            }
        }
        this.LJI = str9;
        if (z2) {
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
