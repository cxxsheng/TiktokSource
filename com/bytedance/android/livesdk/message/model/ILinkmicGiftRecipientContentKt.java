package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.live.base.model.user.UserIdCompat;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ILinkmicGiftRecipientContentKt {
    public static final String getGiftRecipientUserIdStr(ILinkmicGiftRecipientContent iLinkmicGiftRecipientContent) {
        Intrinsics.checkNotNullParameter(iLinkmicGiftRecipientContent, "<this>");
        return UserIdCompat.Companion.userId(Long.valueOf(iLinkmicGiftRecipientContent.get_giftRecipientUserId()), iLinkmicGiftRecipientContent.get_giftRecipientOpenId());
    }
}
