package com.bytedance.ies.im.core.opt;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_sdk_conversation_check_page_num")
/* loaded from: classes.dex */
public final class SdkOptionsConversationCheckPageNum {
    public static final SdkOptionsConversationCheckPageNum INSTANCE = new SdkOptionsConversationCheckPageNum();

    @Group(isDefault = true)
    public static final int DEFAULT = 1;
    public static final Lazy checkConversationNum$delegate = LazyKt__LazyJVMKt.lazy((SdkOptionsConversationCheckPageNum$checkConversationNum$2) new Function0<Integer>() { // from class: com.bytedance.ies.im.core.opt.SdkOptionsConversationCheckPageNum$checkConversationNum$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(SettingsManager.getInstance().getIntValue("im_sdk_conversation_check_page_num", 1));
        }
    });

    public final int getDEFAULT() {
        return DEFAULT;
    }

    public final int getCheckConversationNum() {
        return ((Number) checkConversationNum$delegate.getValue()).intValue();
    }
}
