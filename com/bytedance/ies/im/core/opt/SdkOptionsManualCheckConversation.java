package com.bytedance.ies.im.core.opt;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_sdk_manual_check_conversation")
/* loaded from: classes.dex */
public final class SdkOptionsManualCheckConversation {

    @Group(isDefault = true)
    public static final int DEFAULT = 0;
    public static final SdkOptionsManualCheckConversation INSTANCE = new SdkOptionsManualCheckConversation();
    public static final Lazy manualCheckConversation$delegate = LazyKt__LazyJVMKt.lazy((SdkOptionsManualCheckConversation$manualCheckConversation$2) new Function0<Integer>() { // from class: com.bytedance.ies.im.core.opt.SdkOptionsManualCheckConversation$manualCheckConversation$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(SettingsManager.getInstance().getIntValue("im_sdk_manual_check_conversation", 0));
        }
    });

    public final int getDEFAULT() {
        return DEFAULT;
    }

    public final int getManualCheckConversation() {
        return ((Number) manualCheckConversation$delegate.getValue()).intValue();
    }
}
