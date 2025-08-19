package com.ss.android.ugc.aweme.setting.ab;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("mate_apply_notice_switch_text")
/* loaded from: classes.dex */
public final class MateApplyNoticeSwitchTextSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((MateApplyNoticeSwitchTextSettings$config$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.setting.ab.MateApplyNoticeSwitchTextSettings$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return ABManager.getInstance().getStringValue(true, "mate_apply_notice_switch_text", 31744, "朋友申请通知");
        }
    });
}
