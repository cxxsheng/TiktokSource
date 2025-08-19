package com.ss.android.ugc.luckybird.pendant.core.data.parser;

import X.C1126140fIn;
import X.C1133690fUy;
import X.C1134270fVu;
import X.C1134280fVv;
import X.C1134310fVy;
import X.C1134320fVz;
import X.C1134330fW0;
import X.C1134350fW2;
import X.C1134380fW5;
import X.C1134410fW8;
import X.C1134720fWd;
import X.C1137170faa;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantBackground;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantCapsule;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfCenterText;
import com.ss.android.ugc.campaign.api.coin.fusion.FlameBubbleStruct;
import com.ss.android.ugc.campaign.api.coin.fusion.FusionCoinAdapterBean;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;

/* loaded from: classes19.dex */
public final class FusionCoinExtensionsKt {
    public static final C1134380fW5 LIZIZ(CoinPendantConfCenterText coinPendantConfCenterText) {
        if (coinPendantConfCenterText == null) {
            return null;
        }
        return new C1134380fW5(coinPendantConfCenterText.getText(), null, coinPendantConfCenterText.getTextSize(), coinPendantConfCenterText.getTextColor(), null, coinPendantConfCenterText.getNeedBold(), null, null, null, null, null, null, null, true, null);
    }

    public static final C1134280fVv LJ(CoinPendantCapsule coinPendantCapsule) {
        String color;
        CoinPendantBackground background = coinPendantCapsule.getBackground();
        Float fValueOf = null;
        if (background != null) {
            color = background.getColor();
        } else {
            color = null;
        }
        CoinPendantBackground background2 = coinPendantCapsule.getBackground();
        if (background2 != null) {
            fValueOf = Float.valueOf(background2.getAlpha());
        }
        return new C1134280fVv(new C1134320fVz(null, new C1134380fW5(null, GsonUtil.toList(GsonUtil.toJson(coinPendantCapsule.getTextList()), C1134410fW8[].class), null, null, null, Boolean.FALSE, null, null, null, null, null, null, null, true, null), null, null, null, null, null), new C1134270fVu(color, null, fValueOf, null, null), null, null, null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.String, java.util.List] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    public static final C1134720fWd LIZLLL(FusionCoinAdapterBean fusionCoinAdapterBean) {
        C1133690fUy c1133690fUy;
        C1133690fUy c1133690fUy2;
        C1133690fUy c1133690fUy3;
        C1134350fW2 c1134350fW2LJ;
        C1134350fW2 c1134350fW2LJ2;
        C1134350fW2 c1134350fW2LJ3;
        C1134330fW0 c1134330fW0LIZLLL;
        C1134350fW2 c1134350fW2LJ4;
        C1134330fW0 c1134330fW0LIZLLL2;
        int iIntValue;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        boolean z = false;
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            Integer goldCount = fusionCoinAdapterBean.getGoldCount();
            if (goldCount != null) {
                iIntValue = goldCount.intValue();
            } else {
                iIntValue = 0;
            }
            callResult.value = Integer.valueOf(iIntValue);
        }
        int iIntValue2 = ((Number) callScope.getCallResult().value).intValue();
        C1137170faa.LIZ(4, "dataApply", "12FusionCoinAdapterBean?.toPendantAmountUIData");
        C1134720fWd c1134720fWdLIZJ = LIZJ(fusionCoinAdapterBean.getCoinPendantConf(), iIntValue2, fusionCoinAdapterBean.getNextCycleTime());
        String schemaUrl = fusionCoinAdapterBean.getSchemaUrl();
        if (schemaUrl != null && StringExtKt.isNotNullOrEmpty(schemaUrl)) {
            z = true;
        }
        String str = 0;
        str = 0;
        str = 0;
        str = 0;
        str = 0;
        str = 0;
        str = 0;
        str = 0;
        str = 0;
        str = 0;
        if (z && (c1133690fUy2 = c1134720fWdLIZJ.LIZ) != null && c1133690fUy2.LJ() != null && ((c1133690fUy3 = c1134720fWdLIZJ.LIZ) == null || (c1134350fW2LJ4 = c1133690fUy3.LJ()) == null || (c1134330fW0LIZLLL2 = c1134350fW2LJ4.LIZLLL()) == null || c1134330fW0LIZLLL2.LIZIZ() == null)) {
            C1133690fUy c1133690fUy4 = c1134720fWdLIZJ.LIZ;
            if (c1133690fUy4 != null && (c1134350fW2LJ2 = c1133690fUy4.LJ()) != null && c1134350fW2LJ2.LIZLLL() != null) {
                C1133690fUy c1133690fUy5 = c1134720fWdLIZJ.LIZ;
                if (c1133690fUy5 != null && (c1134350fW2LJ3 = c1133690fUy5.LJ()) != null && (c1134330fW0LIZLLL = c1134350fW2LJ3.LIZLLL()) != null) {
                    c1134330fW0LIZLLL.LIZJ(fusionCoinAdapterBean.getSchemaUrl());
                }
            } else {
                C1133690fUy c1133690fUy6 = c1134720fWdLIZJ.LIZ;
                if (c1133690fUy6 != null && (c1134350fW2LJ = c1133690fUy6.LJ()) != null) {
                    str = 0;
                    c1134350fW2LJ.LJIIJ(new C1134330fW0(fusionCoinAdapterBean.getSchemaUrl(), null, null, null, false, null, null));
                }
            }
        }
        C1133690fUy c1133690fUy7 = c1134720fWdLIZJ.LIZ;
        if ((c1133690fUy7 == null || c1133690fUy7.LIZLLL() == null) && fusionCoinAdapterBean.getBubble() != null && (c1133690fUy = c1134720fWdLIZJ.LIZ) != null) {
            FlameBubbleStruct bubble = fusionCoinAdapterBean.getBubble();
            C1134310fVy c1134310fVy = str;
            if (bubble != null) {
                c1134310fVy = new C1134310fVy("bubble", new C1134380fW5(bubble.getText(), str, 15, "#FFFFFF", str, Boolean.FALSE, str, str, str, str, str, str, str, true, str), new C1134380fW5(bubble.getSubText(), str, 12, "#FFFFFF", str, Boolean.FALSE, str, str, str, str, str, str, str, true, str), str, new C1126140fIn(Integer.valueOf((int) bubble.getDuration()), str), str, str, str, 0, str, str, str);
            }
            c1133690fUy.LJIIIIZZ(c1134310fVy);
        }
        return c1134720fWdLIZJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00cb A[PHI: r7 r12
      0x00cb: PHI (r7v4 boolean) = (r7v3 boolean), (r7v3 boolean), (r7v8 boolean) binds: [B:19:0x006f, B:21:0x0075, B:27:0x00c9] A[DONT_GENERATE, DONT_INLINE]
      0x00cb: PHI (r12v5 X.0fW5) = 
      (r12v10 ?? I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY])
      (r12v11 ?? I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY])
      (r12v7 ??)
     binds: [B:19:0x006f, B:21:0x0075, B:27:0x00c9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0265 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0316  */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.lang.Integer, java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v5, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r12v6, types: [X.0fW5, X.0fYV, X.0fZ3, java.lang.String, java.util.List] */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r1v14, types: [T, java.util.List<X.03hC>] */
    /* JADX WARN: Type inference failed for: r1v15, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r5v5, types: [T, X.0fYe] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.List<X.C1134810fWm> LIZ(int r27, com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf r28) {
        /*
            Method dump skipped, instructions count: 801
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.luckybird.pendant.core.data.parser.FusionCoinExtensionsKt.LIZ(int, com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf):java.util.List");
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final X.C1134720fWd LIZJ(com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf r58, int r59, java.lang.Long r60) {
        /*
            Method dump skipped, instructions count: 2030
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.luckybird.pendant.core.data.parser.FusionCoinExtensionsKt.LIZJ(com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf, int, java.lang.Long):X.0fWd");
    }
}
