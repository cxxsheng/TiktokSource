package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("tool_record_inspire_second_line_text")
/* loaded from: classes.dex */
public final class RecordInspireSecondLineText {
    public static final RecordInspireSecondLineText INSTANCE = new RecordInspireSecondLineText();

    @Group(isDefault = true, value = "默认")
    public static final String DEFAULT = "在这里，寻找灵感尽情创作吧";
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy((RecordInspireSecondLineText$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.setting.RecordInspireSecondLineText$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return ABManager.getInstance().getStringValue(true, "tool_record_inspire_second_line_text", 31744, "在这里，寻找灵感尽情创作吧");
        }
    });

    public final String getValue() {
        return (String) value$delegate.getValue();
    }
}
