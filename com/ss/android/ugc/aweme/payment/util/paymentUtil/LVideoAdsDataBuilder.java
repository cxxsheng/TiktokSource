package com.ss.android.ugc.aweme.payment.util.paymentUtil;

import X.C1693090u3E;
import X.C1695250u6i;
import X.C1695330u6q;
import X.C1695370u6u;
import X.C1695390u6w;
import X.C1695410u6y;
import X.C1695420u6z;
import X.C1695480u75;
import X.C1695530u7A;
import X.C2021807pF;
import X.C960000ayp;
import X.InterfaceC1695490u76;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.payment.model.PreviewConfig;
import com.ss.ugc.aweme.AdEpisodeAwardInfo;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.ItemEntRightDetail;
import com.ss.ugc.aweme.ItemEntRightInfo;
import com.ss.ugc.aweme.ItemEntVIPChargeInfo;
import com.ss.ugc.aweme.ItemEntVIPConfig;
import com.ss.ugc.aweme.LVideoAdChargeInfo;
import com.ss.ugc.aweme.LVideoBriefStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS34S0102000_33;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes28.dex */
public final class LVideoAdsDataBuilder implements InterfaceC1695490u76 {
    public static final LVideoAdsDataBuilder LIZ = new LVideoAdsDataBuilder();

    @Override // X.InterfaceC1695490u76
    public final boolean LIZ(Set<? extends PaymentType> types) {
        Intrinsics.checkNotNullParameter(types, "types");
        return types.contains(PaymentType.LVIDEO_IAA);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [kotlin.jvm.internal.ALambdaS34S0102000_33] */
    /* JADX WARN: Type inference failed for: r7v11, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v12, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v13, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v3, types: [X.0u7A, java.lang.Object] */
    @Override // X.InterfaceC1695490u76
    public final C1695330u6q LIZIZ(Aweme aweme, C1695330u6q paymentData) {
        boolean z;
        ArrayList arrayList;
        String str;
        Long lValueOf;
        String str2;
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        Long lValueOf2;
        Long lValueOf3;
        int i;
        List<AdEpisodeAwardInfo> list;
        LVideoAdChargeInfo lVideoAdChargeInfo;
        List<AdEpisodeAwardInfo> list2;
        AdEpisodeAwardInfo adEpisodeAwardInfo;
        EpisodeInfoStructNew episodeInfoStructNew;
        List<AdEpisodeAwardInfo> list3;
        long j;
        List<AdEpisodeAwardInfo> list4;
        AdEpisodeAwardInfo adEpisodeAwardInfo2;
        List<AdEpisodeAwardInfo> list5;
        AdEpisodeAwardInfo adEpisodeAwardInfo3;
        int size;
        int i2;
        int size2;
        int i3;
        AdEpisodeAwardInfo adEpisodeAwardInfo4;
        ?? arrayList2;
        Long lValueOf4;
        Long lValueOf5;
        Long lValueOf6;
        Long lValueOf7;
        String str3;
        int i4;
        Integer numValueOf4;
        Long lValueOf8;
        Long lValueOf9;
        Long lValueOf10;
        EpisodeInfoStructNew episodeInfoStructNew2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(paymentData, "paymentData");
        PreviewConfig previewConfig = new PreviewConfig();
        Pair pairLIZJ = C1695390u6w.LIZJ(aweme);
        previewConfig.LIZJ = new ALambdaS832S0100000_1(pairLIZJ, (Pair<Long, Long>) 370);
        previewConfig.LIZLLL = new ALambdaS832S0100000_1(pairLIZJ, (Pair<Long, Long>) 371);
        int i5 = 0;
        int i6 = 1;
        if (!C1693090u3E.LJIILLIIL(aweme) && !C1693090u3E.LJIIIZ(aweme)) {
            z = false;
        } else {
            z = true;
        }
        previewConfig.LIZ = z;
        previewConfig.LIZIZ = 0;
        paymentData.LJFF = previewConfig;
        ItemEntRightInfo itemEntRightInfo = aweme.entRightInfo;
        if (itemEntRightInfo != null) {
            C1695250u6i c1695250u6i = new C1695250u6i();
            List<ItemEntRightDetail> list6 = itemEntRightInfo.entRights;
            if (list6 != null) {
                arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list6, 10));
                for (ItemEntRightDetail itemEntRightDetail : list6) {
                    arrayList4.add(new C960000ayp(itemEntRightDetail.rightType, itemEntRightDetail.rightStatus));
                }
            } else {
                arrayList4 = null;
            }
            c1695250u6i.LIZ = arrayList4;
            paymentData.LJIIJJI = c1695250u6i;
        }
        ItemEntVIPChargeInfo itemEntVIPChargeInfo = aweme.entVipChargeInfo;
        if (itemEntVIPChargeInfo != null) {
            C1695370u6u c1695370u6u = new C1695370u6u(0);
            List<ItemEntVIPConfig> list7 = itemEntVIPChargeInfo.entVipConfigs;
            if (list7 != null) {
                arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list7, 10));
                for (ItemEntVIPConfig itemEntVIPConfig : list7) {
                    arrayList3.add(new C2021807pF(itemEntVIPConfig.vipType, itemEntVIPConfig.hasPaid));
                }
            } else {
                arrayList3 = null;
            }
            c1695370u6u.LIZ = arrayList3;
            paymentData.LJIIJ = c1695370u6u;
        }
        C1695420u6z c1695420u6z = new C1695420u6z();
        LVideoAdChargeInfo lVideoAdChargeInfo2 = aweme.lvideoAdChargeConfig;
        if (lVideoAdChargeInfo2 != null) {
            arrayList = new ArrayList();
            int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast((int) (lVideoAdChargeInfo2.totalAdCount - lVideoAdChargeInfo2.remainedAdCount), 0) + 1;
            List<AdEpisodeAwardInfo> list8 = lVideoAdChargeInfo2.awards;
            if (list8 != null) {
                Iterator it = list8.iterator();
                int i7 = 0;
                while (it.hasNext()) {
                    it.next();
                    String str4 = null;
                    ?? c1695530u7A = new C1695530u7A(null, null, null, null, null, 0L);
                    List<AdEpisodeAwardInfo> list9 = lVideoAdChargeInfo2.awards;
                    if (list9 != null) {
                        size = list9.size();
                    } else {
                        size = 1;
                    }
                    if (i7 == size - i6) {
                        i2 = 1;
                    } else {
                        i2 = 0;
                    }
                    List<AdEpisodeAwardInfo> list10 = lVideoAdChargeInfo2.awards;
                    if (list10 != null) {
                        size2 = list10.size();
                    } else {
                        size2 = 1;
                    }
                    if (i7 == size2 - 2) {
                        i3 = 1;
                    } else {
                        i3 = 0;
                    }
                    ?? aLambdaS34S0102000_33 = new ALambdaS34S0102000_33((C1695530u7A) c1695530u7A, i2, i3, 1);
                    LVideoAdChargeInfo lVideoAdChargeInfo3 = aweme.lvideoAdChargeConfig;
                    if (lVideoAdChargeInfo3 == null) {
                        arrayList2 = CollectionsKt__CollectionsKt.emptyList();
                    } else {
                        List<AdEpisodeAwardInfo> list11 = lVideoAdChargeInfo3.awards;
                        if (list11 != null && list11.isEmpty() == i6) {
                            arrayList2 = CollectionsKt__CollectionsKt.emptyList();
                        } else {
                            List<AdEpisodeAwardInfo> list12 = lVideoAdChargeInfo3.awards;
                            if (list12 != null) {
                                adEpisodeAwardInfo4 = list12.get(i7);
                            } else {
                                adEpisodeAwardInfo4 = null;
                            }
                            arrayList2 = new ArrayList();
                            if (adEpisodeAwardInfo4 != null) {
                                lValueOf4 = Long.valueOf(adEpisodeAwardInfo4.watchDuration);
                            } else {
                                lValueOf4 = null;
                            }
                            aLambdaS34S0102000_33.invoke(lValueOf4);
                            if (adEpisodeAwardInfo4 != null) {
                                str4 = adEpisodeAwardInfo4.sendUniqId;
                                lValueOf5 = Long.valueOf(adEpisodeAwardInfo4.spuId);
                            } else {
                                lValueOf5 = null;
                            }
                            String strValueOf = String.valueOf(lValueOf5);
                            if (adEpisodeAwardInfo4 != null) {
                                lValueOf6 = Long.valueOf(adEpisodeAwardInfo4.skuId);
                            } else {
                                lValueOf6 = null;
                            }
                            String strValueOf2 = String.valueOf(lValueOf6);
                            String aid = aweme.getAid();
                            if (adEpisodeAwardInfo4 != null) {
                                lValueOf7 = Long.valueOf(adEpisodeAwardInfo4.timestamp);
                                str3 = adEpisodeAwardInfo4.sign;
                            } else {
                                lValueOf7 = null;
                                str3 = null;
                            }
                            LVideoBriefStruct lVideoBriefStruct = aweme.lvideoBrief;
                            if (lVideoBriefStruct != null && (episodeInfoStructNew2 = lVideoBriefStruct.episodeInfo) != null) {
                                i4 = episodeInfoStructNew2.rank;
                            } else {
                                i4 = 1;
                            }
                            Long lValueOf11 = Long.valueOf(i4);
                            if (adEpisodeAwardInfo4 != null) {
                                numValueOf4 = Integer.valueOf(adEpisodeAwardInfo4.bizType);
                            } else {
                                numValueOf4 = null;
                            }
                            Integer numValueOf5 = Integer.valueOf(i2);
                            if (adEpisodeAwardInfo4 != null) {
                                lValueOf8 = Long.valueOf(adEpisodeAwardInfo4.watchDuration);
                            } else {
                                lValueOf8 = null;
                            }
                            Integer numValueOf6 = Integer.valueOf(iCoerceAtLeast);
                            Integer numValueOf7 = Integer.valueOf((int) lVideoAdChargeInfo3.totalAdCount);
                            if (adEpisodeAwardInfo4 != null) {
                                lValueOf9 = Long.valueOf(adEpisodeAwardInfo4.startTime);
                                lValueOf10 = Long.valueOf(adEpisodeAwardInfo4.endTime);
                            } else {
                                lValueOf9 = null;
                                lValueOf10 = null;
                            }
                            arrayList2.add(new C1695410u6y(str4, strValueOf, strValueOf2, aid, lValueOf7, str3, lValueOf11, numValueOf4, numValueOf5, lValueOf8, numValueOf6, numValueOf7, lValueOf9, lValueOf10, null, null, null, null, null));
                        }
                    }
                    c1695530u7A.LJI(arrayList2);
                    iCoerceAtLeast++;
                    i7++;
                    arrayList.add(c1695530u7A);
                    i5 = 0;
                    i6 = 1;
                }
            }
        } else {
            arrayList = null;
        }
        c1695420u6z.LIZLLL = arrayList;
        LVideoAdChargeInfo lVideoAdChargeInfo4 = aweme.lvideoAdChargeConfig;
        if (lVideoAdChargeInfo4 == null || (str = lVideoAdChargeInfo4.adFrom) == null) {
            str = "";
        }
        c1695420u6z.LJ = str;
        if (lVideoAdChargeInfo4 != null) {
            lValueOf = Long.valueOf(lVideoAdChargeInfo4.creatorId);
        } else {
            lValueOf = null;
        }
        c1695420u6z.LJFF = lValueOf;
        LVideoAdChargeInfo lVideoAdChargeInfo5 = aweme.lvideoAdChargeConfig;
        if (lVideoAdChargeInfo5 != null) {
            str2 = lVideoAdChargeInfo5.creatorIdStr;
        } else {
            str2 = null;
        }
        c1695420u6z.LJI = str2;
        if (lVideoAdChargeInfo5 != null) {
            numValueOf = Integer.valueOf(lVideoAdChargeInfo5.rit);
        } else {
            numValueOf = null;
        }
        c1695420u6z.LJII = numValueOf;
        LVideoAdChargeInfo lVideoAdChargeInfo6 = aweme.lvideoAdChargeConfig;
        if (lVideoAdChargeInfo6 != null) {
            numValueOf2 = Integer.valueOf((int) lVideoAdChargeInfo6.totalAdCount);
        } else {
            numValueOf2 = null;
        }
        c1695420u6z.LJIIIIZZ = numValueOf2;
        LVideoAdChargeInfo lVideoAdChargeInfo7 = aweme.lvideoAdChargeConfig;
        if (lVideoAdChargeInfo7 != null) {
            numValueOf3 = Integer.valueOf((int) lVideoAdChargeInfo7.remainedAdCount);
        } else {
            numValueOf3 = null;
        }
        c1695420u6z.LJIIIZ = numValueOf3;
        LVideoAdChargeInfo lVideoAdChargeInfo8 = aweme.lvideoAdChargeConfig;
        if (lVideoAdChargeInfo8 != null) {
            lValueOf2 = Long.valueOf(lVideoAdChargeInfo8.remainedCanWatchDuration);
        } else {
            lValueOf2 = null;
        }
        c1695420u6z.LJIIJ = lValueOf2;
        c1695420u6z.LJIJI = i6;
        LVideoAdChargeInfo lVideoAdChargeInfo9 = aweme.lvideoAdChargeConfig;
        if (lVideoAdChargeInfo9 != null && (list3 = lVideoAdChargeInfo9.awards) != null && (!list3.isEmpty() ? 1 : 0) == i6) {
            LVideoAdChargeInfo lVideoAdChargeInfo10 = aweme.lvideoAdChargeConfig;
            long j2 = 0;
            if (lVideoAdChargeInfo10 != null && (list5 = lVideoAdChargeInfo10.awards) != null && (adEpisodeAwardInfo3 = list5.get(i5)) != null) {
                j = adEpisodeAwardInfo3.startTime;
            } else {
                j = 0;
            }
            c1695420u6z.LJIIJJI = j;
            LVideoAdChargeInfo lVideoAdChargeInfo11 = aweme.lvideoAdChargeConfig;
            if (lVideoAdChargeInfo11 != null && (list4 = lVideoAdChargeInfo11.awards) != null && (adEpisodeAwardInfo2 = list4.get(i5)) != null) {
                j2 = adEpisodeAwardInfo2.endTime;
            }
            c1695420u6z.LJIIL = j2;
        }
        LVideoAdChargeInfo lVideoAdChargeInfo12 = aweme.lvideoAdChargeConfig;
        if (lVideoAdChargeInfo12 != null) {
            lValueOf3 = Long.valueOf(lVideoAdChargeInfo12.unlockType);
        } else {
            lValueOf3 = null;
        }
        c1695420u6z.LJIILL = lValueOf3;
        LVideoBriefStruct lVideoBriefStruct2 = aweme.lvideoBrief;
        if (lVideoBriefStruct2 != null && (episodeInfoStructNew = lVideoBriefStruct2.episodeInfo) != null) {
            i = episodeInfoStructNew.rank;
        } else {
            i = 1;
        }
        c1695420u6z.LIZJ = Integer.valueOf(i);
        paymentData.LJI = c1695420u6z;
        C1695480u75 c1695480u75 = new C1695480u75();
        LVideoAdChargeInfo lVideoAdChargeInfo13 = aweme.lvideoAdChargeConfig;
        if (lVideoAdChargeInfo13 != null && (list = lVideoAdChargeInfo13.awards) != null && (!list.isEmpty() ? 1 : 0) == i6 && (lVideoAdChargeInfo = aweme.lvideoAdChargeConfig) != null && (list2 = lVideoAdChargeInfo.awards) != null && (adEpisodeAwardInfo = list2.get(0)) != null) {
            c1695480u75.LIZLLL = Long.valueOf(adEpisodeAwardInfo.skuId);
            c1695480u75.LIZ = Integer.valueOf(adEpisodeAwardInfo.bizType);
            c1695480u75.LIZIZ = Long.valueOf(adEpisodeAwardInfo.spuId);
            c1695480u75.LIZJ = String.valueOf(adEpisodeAwardInfo.spuId);
            String strValueOf3 = String.valueOf(adEpisodeAwardInfo.skuId);
            Intrinsics.checkNotNullParameter(strValueOf3, "<set-?>");
            c1695480u75.LJ = strValueOf3;
        }
        paymentData.LJIIIZ = c1695480u75;
        return paymentData;
    }
}
