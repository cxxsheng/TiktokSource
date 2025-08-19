package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;

@ABKey("inspire_detail_page_shootsame_btn_opt")
/* loaded from: classes2.dex */
public final class InspireDetailPageShootSameBtnOpt {

    @Group(isDefault = true, value = "默认，线上")
    public static final int DEFAULT = 0;
    public static final InspireDetailPageShootSameBtnOpt INSTANCE = new InspireDetailPageShootSameBtnOpt();

    @Group("方案一，收藏小，拍同款大，拍同款红")
    public static final int INSPIRE_DETAIL_BOTTOM_BTN_STRATEGY_1 = 1;

    @Group("方案二，收藏&拍同款等大，拍同款红")
    public static final int INSPIRE_DETAIL_BOTTOM_BTN_STRATEGY_2 = 2;

    @Group("方案三，收藏小，拍同款大，拍同款白")
    public static final int INSPIRE_DETAIL_BOTTOM_BTN_STRATEGY_3 = 3;

    @Group("方案四，收藏&拍同款等大，拍同款白")
    public static final int INSPIRE_DETAIL_BOTTOM_BTN_STRATEGY_4 = 4;
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(540));

    public final int getDEFAULT() {
        return DEFAULT;
    }

    public final int getINSPIRE_DETAIL_BOTTOM_BTN_STRATEGY_1() {
        return INSPIRE_DETAIL_BOTTOM_BTN_STRATEGY_1;
    }

    public final int getINSPIRE_DETAIL_BOTTOM_BTN_STRATEGY_2() {
        return INSPIRE_DETAIL_BOTTOM_BTN_STRATEGY_2;
    }

    public final int getINSPIRE_DETAIL_BOTTOM_BTN_STRATEGY_3() {
        return INSPIRE_DETAIL_BOTTOM_BTN_STRATEGY_3;
    }

    public final int getINSPIRE_DETAIL_BOTTOM_BTN_STRATEGY_4() {
        return INSPIRE_DETAIL_BOTTOM_BTN_STRATEGY_4;
    }

    public final int getValue() {
        return ((Number) value$delegate.getValue()).intValue();
    }
}
