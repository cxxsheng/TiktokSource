package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;

@ABKey("tool_record_inspire_one_click_film_icon_type")
/* loaded from: classes2.dex */
public final class RecordInspireOneClickFilmIconType {

    @Group("橘色")
    public static final int ORANGE = 1;

    @Group(isDefault = true, value = "白色")
    public static final int WHITE = 0;
    public static final RecordInspireOneClickFilmIconType INSTANCE = new RecordInspireOneClickFilmIconType();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(545));

    public final int getValue() {
        return ((Number) value$delegate.getValue()).intValue();
    }
}
