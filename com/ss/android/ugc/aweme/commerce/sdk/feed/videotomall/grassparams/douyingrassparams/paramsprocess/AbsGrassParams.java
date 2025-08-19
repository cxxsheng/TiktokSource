package com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.grassparams.douyingrassparams.paramsprocess;

import X.C1026570ciC;
import X.C1026580ciD;
import X.C1026590ciE;
import X.C1026600ciF;
import X.C1026610ciG;
import X.C1026620ciH;
import X.C1026630ciI;
import X.C1026660ciL;
import X.C1027390cjW;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.ProductInfo;
import com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.grassparams.douyingrassparams.NoticeFeedAndStoreGrassParams;
import com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.grassparams.douyingrassparams.predictproduct.PredictProductDataCenter;
import com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.p020enum.GrassTypeForKind;
import com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.p020enum.JumpMallMethodType;
import com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.p020enum.MallCarryType;
import com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.p020enum.MallNeedGrassParams;
import com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.p020enum.ToMallLogParams;
import com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.p020enum.TomallSourceType;
import com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.p020enum.TrafficFromSecondEnum;
import com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.p020enum.VideoType;
import com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.pitayamachine.PitayaInfo;
import com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.pitayamachine.RecommendFeedGrassEventMachine;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.business.BusinessTabLandGuideEventParamsKey;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes18.dex */
public abstract class AbsGrassParams {
    public final C1026620ciH LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;

    public final C1026590ciE LJII() {
        return (C1026590ciE) this.LIZJ.getValue();
    }

    public final C1026580ciD LJIILIIL() {
        return (C1026580ciD) this.LIZIZ.getValue();
    }

    public static Map LJI() {
        Lazy lazy = PitayaInfo.LIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("pitaya_analyze_interest_on_good_version", PitayaInfo.LIZLLL);
        linkedHashMap.put("ecom_act_after_video_version", PitayaInfo.LJ);
        linkedHashMap.put("xtab_nn_version", PitayaInfo.LJFF);
        return linkedHashMap;
    }

    public final String LIZIZ() {
        String strLJIIJJI = LJIIJJI(this.LIZ.LIZJ);
        String strLJIIIIZZ = LJIIIIZZ(this.LIZ.LIZJ);
        if (strLJIIJJI.length() > 0 && strLJIIIIZZ.length() > 0) {
            return MallCarryType.RECOMMEND_CARRY.getType();
        }
        if (strLJIIJJI.length() > 0) {
            return MallCarryType.RECOMMEND_FIRST_HOLE_CARRY.getType();
        }
        return MallCarryType.EMPTY_CARRY.getType();
    }

    public final String LJIIIZ() {
        String string;
        String aid;
        Aweme aweme = NoticeFeedAndStoreGrassParams.LIZ;
        HashMap<String, LinkedHashMap<String, Integer>> map = NoticeFeedAndStoreGrassParams.LJIILJJIL;
        String str = this.LIZ.LJFF;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        LinkedHashMap<String, Integer> linkedHashMap = map.get(str);
        if (linkedHashMap != null) {
            Aweme aweme2 = this.LIZ.LIZIZ;
            if (aweme2 != null && (aid = aweme2.getAid()) != null) {
                str2 = aid;
            }
            Integer num = linkedHashMap.get(str2);
            if (num != null && (string = num.toString()) != null) {
                return string;
            }
            return "0";
        }
        return "0";
    }

    public final Map<String, String> LJ() {
        String strLJIILL;
        String strLJII;
        String strLJIIL;
        String strLJIILIIL;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String value = MallNeedGrassParams.IS_STRONGLY_RECOMMEND.getValue();
        C1026630ciI c1026630ciI = this.LIZ.LJI;
        String str = "";
        if (c1026630ciI == null || (strLJIILL = c1026630ciI.LJIILL()) == null) {
            strLJIILL = "";
        }
        linkedHashMap.put(value, strLJIILL);
        String value2 = MallNeedGrassParams.SAME_BLOCK_NAME.getValue();
        C1026630ciI c1026630ciI2 = this.LIZ.LJI;
        if (c1026630ciI2 == null || (strLJII = c1026630ciI2.LJII()) == null) {
            strLJII = "";
        }
        linkedHashMap.put(value2, strLJII);
        String value3 = MallNeedGrassParams.TRAFFIC_FROM.getValue();
        C1026630ciI c1026630ciI3 = this.LIZ.LJI;
        if (c1026630ciI3 != null && (strLJIILIIL = c1026630ciI3.LJIILIIL()) != null) {
            str = strLJIILIIL;
        }
        linkedHashMap.put(value3, str);
        String value4 = MallNeedGrassParams.TAB_ID.getValue();
        C1026630ciI c1026630ciI4 = this.LIZ.LJI;
        if (c1026630ciI4 == null || (strLJIIL = c1026630ciI4.LJIIL()) == null) {
            strLJIIL = "0";
        }
        linkedHashMap.put(value4, strLJIIL);
        return linkedHashMap;
    }

    public final String LIZJ() {
        C1026660ciL c1026660ciLLJIIIIZZ;
        Integer numLJI;
        Integer numLIZLLL;
        Integer numLIZLLL2;
        Integer numLJII;
        String type;
        Integer numLIZLLL3;
        Integer numLIZLLL4;
        String type2;
        Integer numLJ;
        Integer numLJ2;
        Long lLJIIJJI;
        int i = this.LIZ.LJIILL;
        String string = null;
        if (i == GrassTypeForKind.PREDICT_PRODUCT_ACTION.getKind()) {
            Lazy lazy = PredictProductDataCenter.LIZ;
            C1026570ciC c1026570ciC = this.LIZ.LIZLLL;
            if (c1026570ciC != null && (lLJIIJJI = c1026570ciC.LJIIJJI()) != null) {
                string = lLJIIJJI.toString();
            }
            C1026600ciF c1026600ciFLIZ = PredictProductDataCenter.LIZ(string);
            if (c1026600ciFLIZ != null && c1026600ciFLIZ.LIZLLL() != null) {
                Integer numLIZ = LJII().LIZ();
                if (numLIZ != null && numLIZ.intValue() == 1 && ((numLJ2 = LJII().LJ()) == null || numLJ2.intValue() != 1)) {
                    type2 = MallCarryType.RECOMMEND_FIRST_HOLE_CARRY.getType();
                } else {
                    Integer numLIZ2 = LJII().LIZ();
                    if (numLIZ2 != null && numLIZ2.intValue() == 1 && (numLJ = LJII().LJ()) != null && numLJ.intValue() == 1) {
                        type2 = MallCarryType.RECOMMEND_CARRY.getType();
                    } else {
                        type2 = MallCarryType.EMPTY_CARRY.getType();
                    }
                }
                if (type2 != null) {
                    return type2;
                }
            }
            return MallCarryType.EMPTY_CARRY.getType();
        }
        if (i == GrassTypeForKind.SPECIAL_IMPLICIT_ACTION.getKind()) {
            if (this.LIZ.LIZLLL == null && (numLJII = LJIILIIL().LJII()) != null && numLJII.intValue() == 1) {
                Gson gson = RecommendFeedGrassEventMachine.LIZ;
                if (RecommendFeedGrassEventMachine.LJ.length() > 0) {
                    Integer numLIZ3 = LJIILIIL().LIZ();
                    if (numLIZ3 != null && numLIZ3.intValue() == 1 && ((numLIZLLL4 = LJIILIIL().LIZLLL()) == null || numLIZLLL4.intValue() != 1)) {
                        type = MallCarryType.RECOMMEND_FIRST_HOLE_CARRY.getType();
                    } else {
                        Integer numLIZ4 = LJIILIIL().LIZ();
                        if (numLIZ4 != null && numLIZ4.intValue() == 1 && (numLIZLLL3 = LJIILIIL().LIZLLL()) != null && numLIZLLL3.intValue() == 1) {
                            type = MallCarryType.RECOMMEND_CARRY.getType();
                        } else {
                            type = MallCarryType.EMPTY_CARRY.getType();
                        }
                    }
                    if (type != null) {
                        return type;
                    }
                }
                return MallCarryType.EMPTY_CARRY.getType();
            }
            return MallCarryType.EMPTY_CARRY.getType();
        }
        if (i == GrassTypeForKind.NMIN_ACTION.getKind()) {
            if (this.LIZ.LIZLLL == null && (numLJI = LJIILIIL().LJI()) != null && numLJI.intValue() > 0) {
                Integer numLIZ5 = LJIILIIL().LIZ();
                if (numLIZ5 != null && numLIZ5.intValue() == 1 && ((numLIZLLL2 = LJIILIIL().LIZLLL()) == null || numLIZLLL2.intValue() != 1)) {
                    return MallCarryType.RECOMMEND_FIRST_HOLE_CARRY.getType();
                }
                Integer numLIZ6 = LJIILIIL().LIZ();
                if (numLIZ6 != null && numLIZ6.intValue() == 1 && (numLIZLLL = LJIILIIL().LIZLLL()) != null && numLIZLLL.intValue() == 1) {
                    return MallCarryType.RECOMMEND_CARRY.getType();
                }
                return MallCarryType.EMPTY_CARRY.getType();
            }
            return MallCarryType.EMPTY_CARRY.getType();
        }
        if (i != GrassTypeForKind.INTEREST_ACTION.getKind() && i != GrassTypeForKind.IMPLICIT_ACTION.getKind()) {
            return MallCarryType.EMPTY_CARRY.getType();
        }
        C1026570ciC c1026570ciC2 = this.LIZ.LIZJ;
        if (c1026570ciC2 != null && (c1026660ciLLJIIIIZZ = c1026570ciC2.LJIIIIZZ()) != null) {
            if (Intrinsics.areEqual(c1026660ciLLJIIIIZZ.LIZ(), Boolean.TRUE)) {
                if (Intrinsics.areEqual(c1026660ciLLJIIIIZZ.LIZJ(), Boolean.FALSE)) {
                    return MallCarryType.RECOMMEND_FIRST_HOLE_CARRY.getType();
                }
            } else if (c1026660ciLLJIIIIZZ != null) {
            }
            if (Intrinsics.areEqual(c1026660ciLLJIIIIZZ.LIZ(), Boolean.TRUE) && Intrinsics.areEqual(c1026660ciLLJIIIIZZ.LIZJ(), Boolean.TRUE)) {
                return MallCarryType.RECOMMEND_CARRY.getType();
            }
        }
        return MallCarryType.EMPTY_CARRY.getType();
    }

    public final Map<String, String> LJIILLIIL() {
        Long lLJIL;
        int awemeType;
        C1026570ciC c1026570ciC;
        String productId;
        ProductInfo productInfo;
        boolean z;
        Object objCreateFailure;
        Object objCreateFailure2;
        String strLIZLLL;
        String aid;
        String strLIZIZ;
        String strLIZIZ2;
        String authorUid;
        C1026570ciC c1026570ciC2;
        Long lLJIIJJI;
        Long lLJIIJJI2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C1026570ciC c1026570ciC3 = this.LIZ.LIZLLL;
        Object obj = null;
        if (c1026570ciC3 != null) {
            lLJIL = c1026570ciC3.LJIL();
        } else {
            lLJIL = null;
        }
        Aweme aweme = this.LIZ.LIZIZ;
        if (aweme != null) {
            awemeType = aweme.getAwemeType();
        } else {
            awemeType = -1;
        }
        String strLJIILJJIL = LJIILJJIL(awemeType, lLJIL);
        linkedHashMap.put(MallNeedGrassParams.VIDEO_TYPE.getValue(), strLJIILJJIL);
        C1026570ciC c1026570ciC4 = this.LIZ.LIZLLL;
        String str = "";
        if ((c1026570ciC4 == null || (lLJIIJJI2 = c1026570ciC4.LJIIJJI()) == null || (productId = lLJIIJJI2.toString()) == null) && ((c1026570ciC = this.LIZ.LIZLLL) == null || (productInfo = c1026570ciC.LJJIJ) == null || (productId = productInfo.getProductId()) == null)) {
            productId = "";
        }
        Lazy lazy = PredictProductDataCenter.LIZ;
        boolean zContains = PredictProductDataCenter.LJ.contains(productId);
        if (C1027390cjW.LIZ(productId) && !zContains) {
            z = true;
        } else {
            z = false;
        }
        PredictProductDataCenter.LIZIZ();
        try {
            objCreateFailure = (C1026600ciF) CollectionsKt___CollectionsKt.lastOrNull((List) PredictProductDataCenter.LJI);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.f.vid16.gra.dou3.pre76.pre77", "glaslivpre4pro5i", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        C1026600ciF c1026600ciF = (C1026600ciF) objCreateFailure;
        PredictProductDataCenter.LIZIZ();
        try {
            objCreateFailure2 = (C1026600ciF) CollectionsKt___CollectionsKt.lastOrNull((List) PredictProductDataCenter.LJFF);
            Result.m1866constructorimpl(objCreateFailure2);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.com2.sd.f.vid16.gra.dou3.pre76.pre77", "glasvipro5i", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure2 = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure2);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure2)) {
            obj = objCreateFailure2;
        }
        C1026600ciF c1026600ciF2 = (C1026600ciF) obj;
        if (!z ? !Intrinsics.areEqual(strLJIILJJIL, String.valueOf(VideoType.LIVE.getType())) ? c1026600ciF2 == null || (strLIZLLL = c1026600ciF2.LIZLLL()) == null : c1026600ciF == null || (strLIZLLL = c1026600ciF.LIZLLL()) == null : (c1026570ciC2 = this.LIZ.LIZLLL) == null || (lLJIIJJI = c1026570ciC2.LJIIJJI()) == null || (strLIZLLL = lLJIIJJI.toString()) == null) {
            strLIZLLL = "";
        }
        linkedHashMap.put(MallNeedGrassParams.PRODUCT_ID.getValue(), strLIZLLL);
        String value = MallNeedGrassParams.TRAFFIC_EXTRA.getValue();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Aweme aweme2 = this.LIZ.LIZIZ;
        if (aweme2 == null || (aid = aweme2.getAid()) == null) {
            aid = "";
        }
        if (z) {
            if (Intrinsics.areEqual(strLJIILJJIL, String.valueOf(VideoType.LIVE.getType()))) {
                linkedHashMap2.put(MallNeedGrassParams.ROOM_ID.getValue(), aid);
            } else {
                linkedHashMap2.put(MallNeedGrassParams.VIDEO_ID_UNDERLINE.getValue(), aid);
            }
        } else if (Intrinsics.areEqual(strLJIILJJIL, String.valueOf(VideoType.LIVE.getType()))) {
            String value2 = MallNeedGrassParams.ROOM_ID.getValue();
            if (c1026600ciF != null && (strLIZIZ2 = c1026600ciF.LIZIZ()) != null) {
                aid = strLIZIZ2;
            }
            linkedHashMap2.put(value2, aid);
        } else {
            String value3 = MallNeedGrassParams.VIDEO_ID_UNDERLINE.getValue();
            if (c1026600ciF2 != null && (strLIZIZ = c1026600ciF2.LIZIZ()) != null) {
                aid = strLIZIZ;
            }
            linkedHashMap2.put(value3, aid);
        }
        String value4 = MallNeedGrassParams.AUTHOR_ID.getValue();
        Aweme aweme3 = this.LIZ.LIZIZ;
        if (aweme3 != null && (authorUid = aweme3.getAuthorUid()) != null) {
            str = authorUid;
        }
        linkedHashMap2.put(value4, str);
        linkedHashMap2.put(MallNeedGrassParams.VIDEO_TYPE_UNDERLINE.getValue(), strLJIILJJIL);
        linkedHashMap.put(value, FormatExtensionKtKt.toJSONString(linkedHashMap2));
        return linkedHashMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x01fc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.Map<java.lang.String, java.lang.String> LIZLLL() {
        /*
            Method dump skipped, instructions count: 520
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.grassparams.douyingrassparams.paramsprocess.AbsGrassParams.LIZLLL():java.util.Map");
    }

    public Map<String, String> LJFF() {
        String jSONString;
        Long lLJIL;
        int awemeType;
        String type;
        String aid;
        String requestId;
        String strLIZJ;
        String string;
        Long lLJIL2;
        int awemeType2;
        List<String> listLJ;
        String jSONString2;
        String strLIZLLL;
        Long lLJIIJJI;
        Long lLJIL3;
        int awemeType3;
        Long lLJIL4;
        int awemeType4;
        HashSet<String> hashSet = NoticeFeedAndStoreGrassParams.LJIIL;
        String str = "";
        if (hashSet.size() != 0) {
            jSONString = FormatExtensionKtKt.toJSONString(hashSet);
        } else {
            HashSet<String> hashSet2 = NoticeFeedAndStoreGrassParams.LJIILIIL;
            if (hashSet2.size() == 0) {
                jSONString = "";
            } else {
                jSONString = FormatExtensionKtKt.toJSONString(hashSet2);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(BusinessTabLandGuideEventParamsKey.KEY_CONTENT_RECOMMEND_BEHAVIOR_LEVEL.getValue(), LIZ(""));
        int i = this.LIZ.LJIILL;
        GrassTypeForKind grassTypeForKind = GrassTypeForKind.INTEREST_ACTION;
        int awemeType5 = -1;
        Long lLJIL5 = null;
        if (i != grassTypeForKind.getKind() && i != GrassTypeForKind.IMPLICIT_ACTION.getKind()) {
            if (i == GrassTypeForKind.NMIN_ACTION.getKind()) {
                String value = BusinessTabLandGuideEventParamsKey.KEY_ECOM_CONTENT_TYPE.getValue();
                C1026570ciC c1026570ciC = this.LIZ.LIZLLL;
                if (c1026570ciC != null) {
                    lLJIL4 = c1026570ciC.LJIL();
                } else {
                    lLJIL4 = null;
                }
                Aweme aweme = this.LIZ.LIZIZ;
                if (aweme != null) {
                    awemeType4 = aweme.getAwemeType();
                } else {
                    awemeType4 = -1;
                }
                linkedHashMap.put(value, LJIILL(awemeType4, lLJIL4));
            } else if (i == GrassTypeForKind.SPECIAL_IMPLICIT_ACTION.getKind()) {
                Gson gson = RecommendFeedGrassEventMachine.LIZ;
                Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(RecommendFeedGrassEventMachine.LJ);
                if (longOrNull != null) {
                    linkedHashMap.put(BusinessTabLandGuideEventParamsKey.KEY_PRODUCT_ID_GROUP.getValue(), FormatExtensionKtKt.toJSONString(CollectionsKt__CollectionsKt.mutableListOf(Long.valueOf(longOrNull.longValue()))));
                }
                String value2 = BusinessTabLandGuideEventParamsKey.KEY_ECOM_CONTENT_TYPE.getValue();
                C1026570ciC c1026570ciC2 = this.LIZ.LIZLLL;
                if (c1026570ciC2 != null) {
                    lLJIL3 = c1026570ciC2.LJIL();
                } else {
                    lLJIL3 = null;
                }
                Aweme aweme2 = this.LIZ.LIZIZ;
                if (aweme2 != null) {
                    awemeType3 = aweme2.getAwemeType();
                } else {
                    awemeType3 = -1;
                }
                linkedHashMap.put(value2, LJIILL(awemeType3, lLJIL3));
                String str2 = RecommendFeedGrassEventMachine.LJFF;
                if (str2.length() > 0) {
                    linkedHashMap.put(ToMallLogParams.IMPLICIT_BEHAVIOR_LIST.getValue(), str2);
                }
            } else if (i == GrassTypeForKind.PREDICT_PRODUCT_ACTION.getKind()) {
                Lazy lazy = PredictProductDataCenter.LIZ;
                C1026570ciC c1026570ciC3 = this.LIZ.LIZLLL;
                if (c1026570ciC3 != null && (lLJIIJJI = c1026570ciC3.LJIIJJI()) != null) {
                    string = lLJIIJJI.toString();
                } else {
                    string = null;
                }
                C1026600ciF c1026600ciFLIZ = PredictProductDataCenter.LIZ(string);
                if (c1026600ciFLIZ != null && (strLIZLLL = c1026600ciFLIZ.LIZLLL()) != null) {
                    linkedHashMap.put(BusinessTabLandGuideEventParamsKey.KEY_PRODUCT_ID_GROUP.getValue(), FormatExtensionKtKt.toJSONString(CollectionsKt__CollectionsKt.mutableListOf(strLIZLLL)));
                }
                String value3 = BusinessTabLandGuideEventParamsKey.KEY_ECOM_CONTENT_TYPE.getValue();
                C1026570ciC c1026570ciC4 = this.LIZ.LIZLLL;
                if (c1026570ciC4 != null) {
                    lLJIL2 = c1026570ciC4.LJIL();
                } else {
                    lLJIL2 = null;
                }
                Aweme aweme3 = this.LIZ.LIZIZ;
                if (aweme3 != null) {
                    awemeType2 = aweme3.getAwemeType();
                } else {
                    awemeType2 = -1;
                }
                linkedHashMap.put(value3, LJIILL(awemeType2, lLJIL2));
                if (c1026600ciFLIZ != null && (listLJ = c1026600ciFLIZ.LJ()) != null && (jSONString2 = FormatExtensionKtKt.toJSONString(listLJ)) != null) {
                    linkedHashMap.put(ToMallLogParams.PREDICT_PRODUCT_BEHAVIOR_LIST.getValue(), jSONString2);
                }
            }
        } else {
            linkedHashMap.put(BusinessTabLandGuideEventParamsKey.KEY_CONTENT_RECOMMEND_BEHAVIOR.getValue(), jSONString);
            linkedHashMap.put(BusinessTabLandGuideEventParamsKey.KEY_PRODUCT_ID_GROUP.getValue(), FormatExtensionKtKt.toJSONString(LJIIJ(this.LIZ.LIZJ)));
            String value4 = BusinessTabLandGuideEventParamsKey.KEY_ECOM_CONTENT_TYPE.getValue();
            C1026570ciC c1026570ciC5 = this.LIZ.LIZJ;
            if (c1026570ciC5 != null) {
                lLJIL = c1026570ciC5.LJIL();
            } else {
                lLJIL = null;
            }
            Aweme aweme4 = this.LIZ.LIZIZ;
            if (aweme4 != null) {
                awemeType = aweme4.getAwemeType();
            } else {
                awemeType = -1;
            }
            linkedHashMap.put(value4, LJIILL(awemeType, lLJIL));
        }
        linkedHashMap.put(BusinessTabLandGuideEventParamsKey.KEY_PRODUCT_POTENTIAL_BEHAVIOR_LEVEL.getValue(), LJIIIZ());
        String value5 = BusinessTabLandGuideEventParamsKey.KEY_TOMALL_SOURCE.getValue();
        int i2 = this.LIZ.LJIILL;
        if (i2 == GrassTypeForKind.NMIN_ACTION.getKind()) {
            type = TomallSourceType.NMIN_GRASS.getType();
        } else if (i2 == GrassTypeForKind.SPECIAL_IMPLICIT_ACTION.getKind()) {
            type = TomallSourceType.SPECIAL_IMPLICIT_GRASS.getType();
        } else if (i2 == GrassTypeForKind.PREDICT_PRODUCT_ACTION.getKind()) {
            type = TomallSourceType.PREDICT_PRODUCT_GRASS.getType();
        } else if (i2 == grassTypeForKind.getKind()) {
            type = TomallSourceType.GRASS.getType();
        } else if (i2 == GrassTypeForKind.IMPLICIT_ACTION.getKind()) {
            type = TomallSourceType.IMPLICIT_GRASS.getType();
        } else {
            type = TomallSourceType.NO_CARRY.getType();
        }
        linkedHashMap.put(value5, type);
        C1026570ciC c1026570ciC6 = this.LIZ.LIZJ;
        if (c1026570ciC6 != null) {
            Long lLJIL6 = c1026570ciC6.LJIL();
            long type2 = VideoType.CONFIG_VIDEO.getType();
            if (lLJIL6 != null && lLJIL6.longValue() == type2) {
                String value6 = BusinessTabLandGuideEventParamsKey.KEY_ACTIVITY_ID.getValue();
                String strLIZ = this.LIZ.LIZJ.LIZ();
                if (strLIZ == null) {
                    strLIZ = "";
                }
                linkedHashMap.put(value6, strLIZ);
            }
        }
        linkedHashMap.putAll(LJI());
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        C1026620ciH c1026620ciH = NoticeFeedAndStoreGrassParams.LJI;
        if (c1026620ciH == null) {
            c1026620ciH = this.LIZ;
        }
        if (c1026620ciH.LJIILL != GrassTypeForKind.SPECIAL_IMPLICIT_ACTION.getKind() && c1026620ciH.LJIILL != GrassTypeForKind.PREDICT_PRODUCT_ACTION.getKind()) {
            Aweme aweme5 = c1026620ciH.LIZ;
            String value7 = ToMallLogParams.INTEREST_GROUP_ID.getValue();
            if (aweme5 == null || (aid = aweme5.getAid()) == null) {
                aid = "";
            }
            linkedHashMap2.put(value7, aid);
            String value8 = ToMallLogParams.INTEREST_REQUEST_ID.getValue();
            if (aweme5 == null || (requestId = aweme5.getRequestId()) == null) {
                requestId = "";
            }
            linkedHashMap2.put(value8, requestId);
            String value9 = ToMallLogParams.INTEREST_CID.getValue();
            if (aweme5 == null) {
                strLIZJ = "";
            } else {
                strLIZJ = AwemeRawAdExtensions.LIZJ(aweme5);
            }
            linkedHashMap2.put(value9, strLIZJ);
            String value10 = ToMallLogParams.INTEREST_CHNID.getValue();
            String str3 = c1026620ciH.LJ;
            if (str3 != null) {
                str = str3;
            }
            linkedHashMap2.put(value10, str);
            String value11 = ToMallLogParams.INTEREST_CONTENT_TYPE.getValue();
            C1026570ciC c1026570ciC7 = c1026620ciH.LIZJ;
            if (c1026570ciC7 != null) {
                lLJIL5 = c1026570ciC7.LJIL();
            }
            Aweme aweme6 = c1026620ciH.LIZ;
            if (aweme6 != null) {
                awemeType5 = aweme6.getAwemeType();
            }
            linkedHashMap2.put(value11, LJIILL(awemeType5, lLJIL5));
            linkedHashMap2.put(ToMallLogParams.INTEREST_PRODUCT_ID_GROUP.getValue(), FormatExtensionKtKt.toJSONString(LJIIJ(c1026620ciH.LIZJ)));
            linkedHashMap2.put(ToMallLogParams.INTEREST_CONTENT_RECOMMEND_BEHAVIOR.getValue(), c1026620ciH.LJIIIZ);
        }
        linkedHashMap.putAll(linkedHashMap2);
        return linkedHashMap;
    }

    public static List LJIIJ(C1026570ciC c1026570ciC) {
        if (c1026570ciC != null) {
            List<Long> list = c1026570ciC.LJJIJIIJI;
            List<Long> listLJIILIIL = c1026570ciC.LJIILIIL();
            if (listLJIILIIL != null) {
                if (list == null || list.isEmpty()) {
                    return listLJIILIIL;
                }
                return list;
            }
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x000b A[PHI: r2
      0x000b: PHI (r2v1 java.lang.String) = (r2v0 java.lang.String), (r2v2 java.lang.String) binds: [B:5:0x0006, B:7:0x0009] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LJIIJJI(X.C1026570ciC r3) {
        /*
            java.lang.String r0 = ""
            if (r3 == 0) goto L19
            java.lang.String r2 = r3.LJJIJIIJIL
            if (r2 != 0) goto Lb
            r2 = r0
            if (r3 == 0) goto L19
        Lb:
            java.lang.String r1 = r3.LJIILJJIL()
            if (r1 == 0) goto L19
            int r0 = r2.length()
            if (r0 <= 0) goto L18
            return r2
        L18:
            return r1
        L19:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.grassparams.douyingrassparams.paramsprocess.AbsGrassParams.LJIIJJI(X.0ciC):java.lang.String");
    }

    public AbsGrassParams(C1026620ciH params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = params;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(169));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(248));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0011 A[PHI: r2
      0x0011: PHI (r2v1 java.lang.String) = (r2v0 java.lang.String), (r2v2 java.lang.String) binds: [B:9:0x000f, B:7:0x000c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LJIIIIZZ(X.C1026570ciC r4) {
        /*
            java.lang.String r3 = ""
            if (r4 == 0) goto L23
            com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.ProductInfo r0 = r4.LJJIJ
            if (r0 == 0) goto Le
            java.lang.String r2 = r0.getProductId()
            if (r2 != 0) goto L11
        Le:
            r2 = r3
            if (r4 == 0) goto L23
        L11:
            java.lang.Long r1 = r4.LJIIJJI()
            if (r1 == 0) goto L23
            int r0 = r2.length()
            if (r0 <= 0) goto L1e
            return r2
        L1e:
            java.lang.String r3 = r1.toString()
            return r3
        L23:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.grassparams.douyingrassparams.paramsprocess.AbsGrassParams.LJIIIIZZ(X.0ciC):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Map LJIIZILJ(X.C1026660ciL r4) {
        /*
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
            if (r4 == 0) goto L47
            java.lang.Boolean r1 = r4.LIZ()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
        L11:
            java.lang.String r2 = ""
            if (r0 == 0) goto L3b
            com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.enum.MallNeedGrassParams r0 = com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.p020enum.MallNeedGrassParams.SAME_ITEMS
            java.lang.String r1 = r0.getValue()
            java.lang.String r0 = r4.LIZIZ()
            if (r0 != 0) goto L22
            r0 = r2
        L22:
            r3.put(r1, r0)
        L25:
            java.lang.Boolean r1 = r4.LIZJ()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L3a
        L31:
            com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.enum.MallNeedGrassParams r0 = com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.p020enum.MallNeedGrassParams.PRODUCT_ID
            java.lang.String r0 = r0.getValue()
            r3.put(r0, r2)
        L3a:
            return r3
        L3b:
            com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.enum.MallNeedGrassParams r0 = com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.p020enum.MallNeedGrassParams.SAME_ITEMS
            java.lang.String r0 = r0.getValue()
            r3.put(r0, r2)
            if (r4 == 0) goto L31
            goto L25
        L47:
            r0 = 0
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.grassparams.douyingrassparams.paramsprocess.AbsGrassParams.LJIIZILJ(X.0ciL):java.util.Map");
    }

    public final String LIZ(String jumpMallMethodType) {
        Intrinsics.checkNotNullParameter(jumpMallMethodType, "jumpMallMethodType");
        C1026570ciC c1026570ciC = this.LIZ.LIZJ;
        if (c1026570ciC != null) {
            Long lLJIL = c1026570ciC.LJIL();
            long type = VideoType.CONFIG_VIDEO.getType();
            if (lLJIL != null && lLJIL.longValue() == type) {
                return MallCarryType.OPERA_CONFIG_CARRY.getType();
            }
        }
        C1026570ciC c1026570ciC2 = this.LIZ.LIZJ;
        if (c1026570ciC2 != null && Intrinsics.areEqual(c1026570ciC2.LJIJI(), Boolean.TRUE) && C1027390cjW.LIZ(this.LIZ.LIZJ.LJIILLIIL()) && (Intrinsics.areEqual(jumpMallMethodType, JumpMallMethodType.CLICK_GUIDE_TAB.getJumpType()) || Intrinsics.areEqual(jumpMallMethodType, JumpMallMethodType.CLICK_BUBBLE.getJumpType()))) {
            return MallCarryType.SEARCH_PAGE_CARRY.getType();
        }
        C1026570ciC c1026570ciC3 = this.LIZ.LIZJ;
        if (c1026570ciC3 != null && Intrinsics.areEqual(c1026570ciC3.LJIJ(), Boolean.TRUE) && Intrinsics.areEqual(jumpMallMethodType, JumpMallMethodType.OTHERS.getJumpType())) {
            return MallCarryType.SEARCH_CARD_CARRY.getType();
        }
        int i = this.LIZ.LJIILL;
        String strLJFF = null;
        if (i == GrassTypeForKind.INTEREST_ACTION.getKind()) {
            C1026630ciI c1026630ciI = this.LIZ.LJI;
            if (c1026630ciI != null) {
                strLJFF = c1026630ciI.LJIIL();
            }
            if (Intrinsics.areEqual(strLJFF, "-10")) {
                return MallCarryType.VIDEO_GOOD_PRODUCT_CARRY.getType();
            }
            if (Intrinsics.areEqual(this.LIZ.LJIILIIL, Boolean.TRUE) && Intrinsics.areEqual(jumpMallMethodType, JumpMallMethodType.OTHERS.getJumpType())) {
                return LIZJ();
            }
            return LIZIZ();
        }
        if (i == GrassTypeForKind.IMPLICIT_ACTION.getKind()) {
            C1026610ciG c1026610ciG = this.LIZ.LJII;
            if (c1026610ciG != null) {
                strLJFF = c1026610ciG.LJFF();
            }
            if (Intrinsics.areEqual(strLJFF, "-10")) {
                return MallCarryType.VIDEO_GOOD_PRODUCT_CARRY.getType();
            }
            if (Intrinsics.areEqual(this.LIZ.LJIILIIL, Boolean.TRUE) && Intrinsics.areEqual(jumpMallMethodType, JumpMallMethodType.OTHERS.getJumpType())) {
                return LIZJ();
            }
            return LIZIZ();
        }
        if (Intrinsics.areEqual(this.LIZ.LJIILIIL, Boolean.TRUE) && Intrinsics.areEqual(jumpMallMethodType, JumpMallMethodType.OTHERS.getJumpType())) {
            return LIZJ();
        }
        return MallCarryType.NO_CARRY.getType();
    }

    public static String LJIILJJIL(int i, Long l) {
        String string;
        if (l == null || (string = l.toString()) == null) {
            if (i == 101) {
                return String.valueOf(VideoType.LIVE.getType());
            }
            return String.valueOf(VideoType.OTHER_VIDEO.getType());
        }
        return string;
    }

    public static Map LJIIL(String jumpType, Map grassParams) {
        Intrinsics.checkNotNullParameter(grassParams, "grassParams");
        Intrinsics.checkNotNullParameter(jumpType, "jumpType");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (grassParams.containsKey(MallNeedGrassParams.TRAFFIC_FROM.getValue())) {
            if (Intrinsics.areEqual(jumpType, JumpMallMethodType.CLICK_GUIDE_TAB.getJumpType())) {
                linkedHashMap.put(MallNeedGrassParams.TRAFFIC_FROM_SECOND.getValue(), TrafficFromSecondEnum.MALL_STROLL_BUTTON.getType());
            } else if (Intrinsics.areEqual(jumpType, JumpMallMethodType.OTHERS.getJumpType())) {
                linkedHashMap.put(MallNeedGrassParams.TRAFFIC_FROM_SECOND.getValue(), TrafficFromSecondEnum.MALL_XTAB_BAR.getType());
                return linkedHashMap;
            }
        }
        return linkedHashMap;
    }

    public static String LJIILL(int i, Long l) {
        VideoType videoType = VideoType.INTENTION_VIDEO;
        long type = videoType.getType();
        if (l != null && l.longValue() == type) {
            return videoType.getTypeName();
        }
        VideoType videoType2 = VideoType.CART_VIDEO;
        long type2 = videoType2.getType();
        if (l != null && l.longValue() == type2) {
            return videoType2.getTypeName();
        }
        VideoType videoType3 = VideoType.CONFIG_VIDEO;
        long type3 = videoType3.getType();
        if (l != null && l.longValue() == type3) {
            return videoType3.getTypeName();
        }
        VideoType videoType4 = VideoType.STAR_VIDEO;
        long type4 = videoType4.getType();
        if (l != null && l.longValue() == type4) {
            return videoType4.getTypeName();
        }
        VideoType videoType5 = VideoType.LIVE;
        long type5 = videoType5.getType();
        if (l != null && l.longValue() == type5) {
            return videoType5.getTypeName();
        }
        if (i == 101) {
            return videoType5.getTypeName();
        }
        return VideoType.OTHER_VIDEO.getTypeName();
    }
}
