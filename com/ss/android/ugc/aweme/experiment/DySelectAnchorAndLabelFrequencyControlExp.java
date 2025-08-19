package com.ss.android.ugc.aweme.experiment;

import X.C20027913Hu;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JxAnchorMonthlyRankingAuthorsExp;
import com.ss.ugc.aweme.AnchorAction;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import com.ss.ugc.aweme.CommonAnchorStruct;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.text.StringsKt__StringsKt;

@ABKey("douyin_select_anchor_and_label_frequency_control_exp")
/* loaded from: classes36.dex */
public final class DySelectAnchorAndLabelFrequencyControlExp {

    @Group(isDefault = true, value = "默认状态")
    public static final C20027913Hu LIZ = new C20027913Hu(false, false, false, 15, CollectionsKt__CollectionsJVMKt.listOf("yumme_anchor"), CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"daily_recommend", "weekly_recommend"}));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(279));

    public static C20027913Hu LIZIZ() {
        return (C20027913Hu) LIZIZ.getValue();
    }

    public static String LIZ(Aweme aweme) {
        Integer type;
        String openUrl;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
        AnchorAction anchorAction;
        String str;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct2;
        if (aweme != null) {
            CommonAnchorStruct commonAnchorStruct = aweme.commonAnchor;
            AnchorInfo anchorInfo = aweme.getAnchorInfo();
            if ((commonAnchorStruct != null && (commonAnchorBasicInfoStruct2 = commonAnchorStruct.basicInfo) != null && commonAnchorBasicInfoStruct2.type == 13051) || (anchorInfo != null && (type = anchorInfo.getType()) != null && type.intValue() == 13051)) {
                if (aweme != null) {
                    CommonAnchorStruct commonAnchorStruct2 = aweme.commonAnchor;
                    if (commonAnchorStruct2 != null && (commonAnchorBasicInfoStruct = commonAnchorStruct2.basicInfo) != null && (anchorAction = commonAnchorBasicInfoStruct.action) != null && (str = anchorAction.schema) != null && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) JxAnchorMonthlyRankingAuthorsExp.LIZ.getValue(), false, 2, (Object) null)) {
                        return "monthly_ranking_anchor";
                    }
                    AnchorInfo anchorInfo2 = aweme.getAnchorInfo();
                    if (anchorInfo2 != null && (openUrl = anchorInfo2.getOpenUrl()) != null && StringsKt__StringsKt.contains$default((CharSequence) openUrl, (CharSequence) JxAnchorMonthlyRankingAuthorsExp.LIZ.getValue(), false, 2, (Object) null)) {
                        return "monthly_ranking_anchor";
                    }
                    return "yumme_anchor";
                }
                return "yumme_anchor";
            }
            return "non_select_anchor";
        }
        return "non_select_anchor";
    }

    public static boolean LIZJ(String str, String str2, int i) {
        boolean z;
        boolean z2;
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if (str2 != null && (!LIZIZ().LIZ().isEmpty()) && LIZIZ().LIZ().contains(str2)) {
            z = true;
        } else {
            z = false;
        }
        if (str != null && (!LIZIZ().LIZLLL().isEmpty()) && LIZIZ().LIZLLL().contains(str)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (LIZIZ().LIZJ() && LIZIZ().LIZIZ()) {
            if (z || z2) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LIZLLL(String str, String str2, int i) {
        boolean z;
        boolean z2;
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if (str2 != null && (!LIZIZ().LIZ().isEmpty()) && LIZIZ().LIZ().contains(str2)) {
            z = true;
        } else {
            z = false;
        }
        if (str != null && (!LIZIZ().LIZLLL().isEmpty()) && LIZIZ().LIZLLL().contains(str)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (LIZIZ().LIZJ() && LIZIZ().LJI()) {
            if (z || z2) {
                return true;
            }
            return false;
        }
        return false;
    }
}
