package com.bytedance.android.livesdk.livecommerce.promotionlist.repository.datasource;

import X.C0OP6;
import X.C0OQ3;
import X.C2345421Gkj;
import X.C621910OKs;
import X.C623060OPd;
import X.C623160OPn;
import X.C623220OPt;
import X.C623230OPu;
import X.InterfaceC623250OPw;
import android.text.TextUtils;
import com.bytedance.android.ec.model.promotion.ECUILotteryInfo;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.model.promotion.ECUIPromotionV2;
import com.bytedance.android.livesdk.livecommerce.model.ECV2AuctionInfo;
import com.bytedance.android.livesdk.livecommerce.model.ECV2HotAtmosphere;
import com.bytedance.android.livesdk.livecommerce.model.ECV2InteractionData;
import com.bytedance.android.livesdk.livecommerce.model.ECV2LotteryInfoList;
import com.bytedance.android.livesdk.livecommerce.model.ECV2UpdatedCommentaryVideoInfo;
import com.bytedance.android.livesdk.livecommerce.promotionlist.repository.LivePromotionListCacheCenter;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS418S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class LivePromotionListLocalDataSourceUpdateDelegate implements InterfaceC623250OPw {
    public final LivePromotionListLocalDataSource LIZ;
    public final LivePromotionListCacheCenter LIZIZ;

    /* JADX WARN: Removed duplicated region for block: B:35:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<X.C0OP6> LJI() {
        /*
            r4 = this;
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            com.bytedance.android.livesdk.livecommerce.promotionlist.repository.datasource.LivePromotionListLocalDataSource r0 = r4.LIZ
            java.util.List r0 = r0.LJIIJ()
            r3.addAll(r0)
            com.bytedance.android.livesdk.livecommerce.promotionlist.repository.LivePromotionListCacheCenter r2 = r4.LIZIZ
            if (r2 == 0) goto L5d
            X.1Gkj r0 = r2.LJ
            if (r0 != 0) goto L20
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
            if (r1 == 0) goto L5d
        L1c:
            r3.addAll(r1)
            return r3
        L20:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            X.1Gkj r0 = r2.LJ
            if (r0 == 0) goto L30
            java.util.List<? extends X.0OP6> r0 = r0.LIZ
            if (r0 == 0) goto L30
            r1.addAll(r0)
        L30:
            X.1Gkj r0 = r2.LJ
            if (r0 == 0) goto L3b
            java.util.List<? extends X.0OP6> r0 = r0.LIZIZ
            if (r0 == 0) goto L3b
            r1.addAll(r0)
        L3b:
            X.1Gkj r0 = r2.LJ
            if (r0 == 0) goto L46
            X.0OP6 r0 = r0.LIZJ
            if (r0 == 0) goto L46
            r1.add(r0)
        L46:
            X.1Gkj r0 = r2.LJ
            if (r0 == 0) goto L51
            X.0OP6 r0 = r0.LIZLLL
            if (r0 == 0) goto L51
            r1.add(r0)
        L51:
            X.1Gkj r0 = r2.LJ
            if (r0 == 0) goto L1c
            java.util.List<? extends X.0OP6> r0 = r0.LJ
            if (r0 == 0) goto L1c
            r1.addAll(r0)
            goto L1c
        L5d:
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.promotionlist.repository.datasource.LivePromotionListLocalDataSourceUpdateDelegate.LJI():java.util.List");
    }

    @Override // X.InterfaceC623250OPw
    public final void LIZ(ECV2AuctionInfo auctionInfo) {
        ECUIPromotionV2 eCUIPromotionV2;
        C623160OPn c623160OPnLIZJ;
        C623220OPt c623220OPtLIZIZ;
        Intrinsics.checkNotNullParameter(auctionInfo, "auctionInfo");
        Iterator it = ((ArrayList) LJI()).iterator();
        while (it.hasNext()) {
            C0OP6 c0op6 = (C0OP6) it.next();
            if ((c0op6 instanceof ECUIPromotionV2) && (eCUIPromotionV2 = (ECUIPromotionV2) c0op6) != null && Intrinsics.areEqual(eCUIPromotionV2.getProductId(), String.valueOf(auctionInfo.productId)) && eCUIPromotionV2.isAuction()) {
                eCUIPromotionV2.setAuctionInfo(auctionInfo.toECPromotionAuctionInfo());
                C623060OPd price = eCUIPromotionV2.getPrice();
                if (price != null && (c623160OPnLIZJ = price.LIZJ()) != null && (c623220OPtLIZIZ = c623160OPnLIZJ.LIZIZ()) != null) {
                    c623220OPtLIZIZ.LIZLLL(auctionInfo.price);
                }
            }
        }
    }

    @Override // X.InterfaceC623250OPw
    public final void LJFF(ECV2AuctionInfo auctionInfo) {
        Intrinsics.checkNotNullParameter(auctionInfo, "auctionInfo");
        Iterator it = ((ArrayList) LJI()).iterator();
        while (it.hasNext()) {
            C0OP6 c0op6 = (C0OP6) it.next();
            if ((c0op6 instanceof ECUIPromotion) && c0op6 != null && Intrinsics.areEqual(c0op6.getProductId(), String.valueOf(auctionInfo.productId))) {
                ECUIPromotion eCUIPromotion = (ECUIPromotion) c0op6;
                if (eCUIPromotion.isAuction()) {
                    c0op6.setAuctionInfo(auctionInfo.toECPromotionAuctionInfo());
                    eCUIPromotion.campaign.auctionInfo = auctionInfo.toECPromotionAuctionInfo();
                }
            }
        }
    }

    @Override // X.InterfaceC623250OPw
    public final void LJ(List<? extends C0OP6> promotions) {
        C0OP6 next;
        C0OP6 next2;
        C0OP6 next3;
        List<? extends C0OP6> mutableList;
        C0OP6 next4;
        List<? extends C0OP6> mutableList2;
        C0OP6 next5;
        List<? extends C0OP6> list;
        C0OP6 next6;
        C2345421Gkj c2345421Gkj;
        C0OP6 c0op6;
        String uniTag;
        C0OP6 c0op62;
        C2345421Gkj c2345421Gkj2;
        C0OP6 next7;
        C0OP6 c0op6LIZ;
        C0OP6 next8;
        C0OP6 c0op6LIZ2;
        Intrinsics.checkNotNullParameter(promotions, "promotions");
        LivePromotionListLocalDataSource livePromotionListLocalDataSource = this.LIZ;
        livePromotionListLocalDataSource.getClass();
        Iterator<? extends C0OP6> it = promotions.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next.isOnTopExplaining()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C0OP6 c0op63 = next;
        if (c0op63 != null) {
            livePromotionListLocalDataSource.LJIJ(c0op63, CollectionsKt__CollectionsKt.emptyList(), false);
        }
        Iterator it2 = ((ArrayList) livePromotionListLocalDataSource.LJIIZILJ()).iterator();
        while (it2.hasNext()) {
            C623230OPu c623230OPu = (C623230OPu) ((Pair) it2.next()).getSecond();
            c623230OPu.getClass();
            List<? extends C0OP6> mutableList3 = CollectionsKt___CollectionsKt.toMutableList((Collection) c623230OPu.LIZ);
            int i = 0;
            for (Object obj : mutableList3) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C0OP6 c0op64 = (C0OP6) obj;
                Iterator<? extends C0OP6> it3 = promotions.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        next8 = it3.next();
                        C0OP6 c0op65 = next8;
                        if (Intrinsics.areEqual(c0op65.getUniTag(), c0op64.getUniTag()) && !c0op65.isOnTopExplaining()) {
                            break;
                        }
                    } else {
                        next8 = null;
                        break;
                    }
                }
                C0OP6 c0op66 = next8;
                if (c0op66 != null && (c0op6LIZ2 = C621910OKs.LIZ(c0op66)) != null) {
                    c0op6LIZ2.setIronIndex(c0op64.getIronIndex());
                    c0op6LIZ2.setRealIndex(c0op64.getRealIndex());
                    c0op6LIZ2.setRelatedInfo(c0op64.isRelatedInfo());
                    c0op6LIZ2.setDynamicRecommendIndex(c0op64.getDynamicRecommendIndex());
                    c0op6LIZ2.copyIconDataFromPromotion(c0op64);
                    c0op6LIZ2.setDynamicSlot(c0op64.getDynamicSlot());
                    mutableList3.set(i, c0op6LIZ2);
                }
                i = i2;
            }
            c623230OPu.LIZ = mutableList3;
            for (C0OQ3 c0oq3 : c623230OPu.LJ) {
                Iterator<? extends C0OP6> it4 = promotions.iterator();
                while (true) {
                    if (it4.hasNext()) {
                        next7 = it4.next();
                        if (Intrinsics.areEqual(next7.getUniTag(), c0oq3.LIZIZ.getUniTag()) && !c0oq3.LIZIZ.isOnTopExplaining()) {
                            break;
                        }
                    } else {
                        next7 = null;
                        break;
                    }
                }
                C0OP6 c0op67 = next7;
                if (c0op67 != null && (c0op6LIZ = C621910OKs.LIZ(c0op67)) != null) {
                    c0op6LIZ.setIronIndex(c0oq3.LIZIZ.getIronIndex());
                    c0op6LIZ.setRealIndex(c0oq3.LIZIZ.getRealIndex());
                    c0op6LIZ.setRelatedInfo(c0oq3.LIZIZ.isRelatedInfo());
                    c0op6LIZ.setDynamicRecommendIndex(c0oq3.LIZIZ.getDynamicRecommendIndex());
                    c0op6LIZ.copyIconDataFromPromotion(c0oq3.LIZIZ);
                    c0op6LIZ.setDynamicSlot(c0oq3.LIZIZ.getDynamicSlot());
                    c0oq3.LIZIZ = c0op6LIZ;
                }
            }
        }
        LivePromotionListCacheCenter livePromotionListCacheCenter = this.LIZIZ;
        if (livePromotionListCacheCenter != null) {
            Iterator<? extends C0OP6> it5 = promotions.iterator();
            while (true) {
                if (it5.hasNext()) {
                    next2 = it5.next();
                    if (next2.isOnTopExplaining()) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            C0OP6 c0op68 = next2;
            if (c0op68 != null && (c2345421Gkj2 = livePromotionListCacheCenter.LJ) != null) {
                c2345421Gkj2.LIZJ = c0op68;
            }
            Iterator<? extends C0OP6> it6 = promotions.iterator();
            while (true) {
                if (it6.hasNext()) {
                    next3 = it6.next();
                    String uniTag2 = next3.getUniTag();
                    C2345421Gkj c2345421Gkj3 = livePromotionListCacheCenter.LJ;
                    if (c2345421Gkj3 != null && (c0op62 = c2345421Gkj3.LIZLLL) != null) {
                        uniTag = c0op62.getUniTag();
                    } else {
                        uniTag = null;
                    }
                    if (Intrinsics.areEqual(uniTag2, uniTag)) {
                        break;
                    }
                } else {
                    next3 = null;
                    break;
                }
            }
            C0OP6 c0op69 = next3;
            if (c0op69 != null && (c2345421Gkj = livePromotionListCacheCenter.LJ) != null && (c0op6 = c2345421Gkj.LIZLLL) != null) {
                C0OP6 c0op6LIZ3 = C621910OKs.LIZ(c0op69);
                if (c0op6LIZ3 != null) {
                    c0op6LIZ3.setRelatedInfo(c0op6.isRelatedInfo());
                    c0op6LIZ3.copyIconDataFromPromotion(c0op6);
                    c0op6LIZ3.setDynamicSlot(c0op6.getDynamicSlot());
                } else {
                    c0op6LIZ3 = null;
                }
                c2345421Gkj.LIZLLL = c0op6LIZ3;
            }
            C2345421Gkj c2345421Gkj4 = livePromotionListCacheCenter.LJ;
            if (c2345421Gkj4 != null && (list = c2345421Gkj4.LJ) != null) {
                ArrayList arrayList = new ArrayList();
                for (C0OP6 c0op610 : list) {
                    Iterator<? extends C0OP6> it7 = promotions.iterator();
                    while (true) {
                        if (it7.hasNext()) {
                            next6 = it7.next();
                            if (Intrinsics.areEqual(next6.getUniTag(), c0op610.getUniTag())) {
                                break;
                            }
                        } else {
                            next6 = null;
                            break;
                        }
                    }
                    C0OP6 c0op6LIZ4 = C621910OKs.LIZ(next6);
                    if (c0op6LIZ4 != null) {
                        c0op6LIZ4.setDynamicRecommendIndex(c0op610.getDynamicRecommendIndex());
                        c0op6LIZ4.setRelatedInfo(c0op610.isRelatedInfo());
                        c0op6LIZ4.copyIconDataFromPromotion(c0op610);
                        c0op6LIZ4.setDynamicSlot(c0op610.getDynamicSlot());
                        arrayList.add(c0op6LIZ4);
                    }
                }
                c2345421Gkj4.LJ = arrayList;
            }
            C2345421Gkj c2345421Gkj5 = livePromotionListCacheCenter.LJ;
            if (c2345421Gkj5 != null) {
                List<? extends C0OP6> list2 = c2345421Gkj5.LIZIZ;
                if (list2 != null && (mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) list2)) != null) {
                    int i3 = 0;
                    for (Object obj2 : mutableList2) {
                        int i4 = i3 + 1;
                        if (i3 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        C0OP6 c0op611 = (C0OP6) obj2;
                        Iterator<? extends C0OP6> it8 = promotions.iterator();
                        while (true) {
                            if (it8.hasNext()) {
                                next5 = it8.next();
                                if (Intrinsics.areEqual(next5.getUniTag(), c0op611.getUniTag())) {
                                    break;
                                }
                            } else {
                                next5 = null;
                                break;
                            }
                        }
                        C0OP6 c0op612 = next5;
                        if (c0op612 != null) {
                            c0op612.setIronIndex(c0op611.getIronIndex());
                            c0op612.setRealIndex(c0op611.getRealIndex());
                            c0op612.setRelatedInfo(c0op611.isRelatedInfo());
                            c0op612.copyIconDataFromPromotion(c0op611);
                            c0op612.setDynamicSlot(c0op611.getDynamicSlot());
                            mutableList2.set(i3, c0op612);
                        }
                        i3 = i4;
                    }
                } else {
                    mutableList2 = null;
                }
                c2345421Gkj5.LIZIZ = mutableList2;
            }
            C2345421Gkj c2345421Gkj6 = livePromotionListCacheCenter.LJ;
            if (c2345421Gkj6 != null) {
                List<? extends C0OP6> list3 = c2345421Gkj6.LIZ;
                if (list3 != null && (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list3)) != null) {
                    int i5 = 0;
                    for (Object obj3 : mutableList) {
                        int i6 = i5 + 1;
                        if (i5 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        C0OP6 c0op613 = (C0OP6) obj3;
                        Iterator<? extends C0OP6> it9 = promotions.iterator();
                        while (true) {
                            if (it9.hasNext()) {
                                next4 = it9.next();
                                if (Intrinsics.areEqual(next4.getUniTag(), c0op613.getUniTag())) {
                                    break;
                                }
                            } else {
                                next4 = null;
                                break;
                            }
                        }
                        C0OP6 c0op614 = next4;
                        if (c0op614 != null) {
                            c0op614.setIronIndex(c0op613.getIronIndex());
                            c0op614.setRealIndex(c0op613.getRealIndex());
                            c0op614.setRelatedInfo(c0op613.isRelatedInfo());
                            c0op614.copyIconDataFromPromotion(c0op613);
                            c0op614.setDynamicSlot(c0op613.getDynamicSlot());
                            mutableList.set(i5, c0op614);
                        }
                        i5 = i6;
                    }
                } else {
                    mutableList = null;
                }
                c2345421Gkj6.LIZ = mutableList;
            }
        }
    }

    public LivePromotionListLocalDataSourceUpdateDelegate(LivePromotionListLocalDataSource localDataSource, LivePromotionListCacheCenter livePromotionListCacheCenter) {
        Intrinsics.checkNotNullParameter(localDataSource, "localDataSource");
        this.LIZ = localDataSource;
        this.LIZIZ = livePromotionListCacheCenter;
    }

    @Override // X.InterfaceC623250OPw
    public final void LIZIZ(ECV2LotteryInfoList eCV2LotteryInfoList, boolean z) {
        ECUILotteryInfo lotteryInfo;
        Iterator it = ((ArrayList) LJI()).iterator();
        while (it.hasNext()) {
            C0OP6 c0op6 = (C0OP6) it.next();
            if ((c0op6 instanceof ECUIPromotion) && c0op6 != null && (lotteryInfo = c0op6.getLotteryInfo()) != null && lotteryInfo.getActivityId() != null && Intrinsics.areEqual(lotteryInfo.getActivityId(), eCV2LotteryInfoList.activityId) && (lotteryInfo.isNotIn() || !z)) {
                lotteryInfo.setTaskType((int) eCV2LotteryInfoList.taskType);
                lotteryInfo.setUserActivityStatus((int) eCV2LotteryInfoList.userActivityStatus);
                lotteryInfo.setWinRecordId(eCV2LotteryInfoList.winRecordId);
                lotteryInfo.setResultLabel(eCV2LotteryInfoList.resultLabel);
                lotteryInfo.setButtonLabel(eCV2LotteryInfoList.buttonLabel);
                lotteryInfo.setText(eCV2LotteryInfoList.text);
                lotteryInfo.setJumpUrl(eCV2LotteryInfoList.jumpUrl);
                lotteryInfo.setElasticTitle(eCV2LotteryInfoList.elasticTitle);
            }
        }
    }

    @Override // X.InterfaceC623250OPw
    public final void LIZJ(ECV2UpdatedCommentaryVideoInfo eCV2UpdatedCommentaryVideoInfo, List<Long> list) {
        boolean z;
        ECUIPromotion eCUIPromotion;
        ECUIPromotion eCUIPromotion2;
        if (list == null) {
            return;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Iterator it = ((ArrayList) LJI()).iterator();
            while (it.hasNext()) {
                C0OP6 c0op6 = (C0OP6) it.next();
                if (TextUtils.equals(c0op6.getProductId(), String.valueOf(list.get(i))) && eCV2UpdatedCommentaryVideoInfo != null) {
                    if (eCV2UpdatedCommentaryVideoInfo.action == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        if ((c0op6 instanceof ECUIPromotion) && (eCUIPromotion = (ECUIPromotion) c0op6) != null) {
                            eCUIPromotion.hasCommentaryVideo = true;
                        }
                    } else if (eCV2UpdatedCommentaryVideoInfo != null && eCV2UpdatedCommentaryVideoInfo.action == 1 && (c0op6 instanceof ECUIPromotion) && (eCUIPromotion2 = (ECUIPromotion) c0op6) != null) {
                        eCUIPromotion2.hasCommentaryVideo = false;
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC623250OPw
    public final boolean LIZLLL(ECV2HotAtmosphere eCV2HotAtmosphere, ECV2InteractionData eCV2InteractionData, List<Long> list) {
        if (list == null) {
            return false;
        }
        int size = list.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            String strValueOf = String.valueOf(list.get(i));
            Iterator it = ((ArrayList) LJI()).iterator();
            while (it.hasNext()) {
                C0OP6 c0op6 = (C0OP6) it.next();
                if (TextUtils.equals(c0op6.getProductId(), strValueOf) && eCV2HotAtmosphere != null) {
                    c0op6.updateHotAtmosphere(eCV2HotAtmosphere);
                    UtilityKotlinExtentionsKt.LIZLLL(eCV2InteractionData, c0op6.getAtmosphereHeaderStateOrDefault(), AFLambdaS418S0000000_5.get$arr$(3));
                    z = true;
                }
            }
        }
        return z;
    }
}
