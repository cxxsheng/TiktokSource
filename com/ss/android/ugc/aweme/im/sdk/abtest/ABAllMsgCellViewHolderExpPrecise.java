package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@ABKey(preciseExperiment = true, value = "im_chat_vh_use_cell_for_all_msg")
/* loaded from: classes29.dex */
public final class ABAllMsgCellViewHolderExpPrecise {
    public static final int TYPE_TEST_OPEN = 2;
    public static final int TYPE_USE_NEW_CELL = 1;
    public static final int TYPE_USE_NEW_CELL_WITH_WHITE_LIST = 4;
    public static final ABAllMsgCellViewHolderExpPrecise INSTANCE = new ABAllMsgCellViewHolderExpPrecise();

    @Group(isDefault = true, value = "线上逻辑")
    public static final int DEFAULT = 1;
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(480));

    public final boolean isEnable() {
        return isOpen(1);
    }

    public final boolean isTestOpen() {
        return isOpen(2);
    }

    public final boolean isWhiteListOpen() {
        return isOpen(4);
    }

    private final int getValue() {
        return ((Number) value$delegate.getValue()).intValue();
    }

    private final boolean isOpen(int i) {
        if ((getValue() & i) == i) {
            return true;
        }
        return false;
    }
}
