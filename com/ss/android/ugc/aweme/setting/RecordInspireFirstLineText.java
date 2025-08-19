package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("tool_record_inspire_first_line_text")
/* loaded from: classes.dex */
public final class RecordInspireFirstLineText {
    public static final RecordInspireFirstLineText INSTANCE = new RecordInspireFirstLineText();

    @Group(isDefault = true, value = "默认")
    public static final String DEFAULT = "Hi";
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy((RecordInspireFirstLineText$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.setting.RecordInspireFirstLineText$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return ABManager.getInstance().getStringValue(true, "tool_record_inspire_first_line_text", 31744, "Hi");
        }
    });

    public final String getValue() {
        return (String) value$delegate.getValue();
    }
}
