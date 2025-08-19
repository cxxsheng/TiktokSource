package com.ss.android.ugc.aweme.shortvideo;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

@ABKey("tool_generic_template_shoot_same_use_preset_block_list")
/* loaded from: classes.dex */
public final class CutSameFollowRecordBlockList {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((CutSameFollowRecordBlockList$value$2) new Function0<List<? extends String>>() { // from class: com.ss.android.ugc.aweme.shortvideo.CutSameFollowRecordBlockList$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<? extends String> invoke() {
            String stringValue = ABManager.getInstance().getStringValue(true, "tool_generic_template_shoot_same_use_preset_block_list", 31744, "");
            Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
            return StringsKt__StringsKt.split$default((CharSequence) stringValue, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
        }
    });
}
