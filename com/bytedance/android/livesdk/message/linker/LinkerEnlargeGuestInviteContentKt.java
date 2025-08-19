package com.bytedance.android.livesdk.message.linker;

import com.bytedance.android.live.base.model.user.UserIdCompat;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LinkerEnlargeGuestInviteContentKt {
    public static final String getFromUid(LinkerEnlargeGuestInviteContent linkerEnlargeGuestInviteContent) {
        Intrinsics.checkNotNullParameter(linkerEnlargeGuestInviteContent, "<this>");
        return UserIdCompat.Companion.userId(Long.valueOf(linkerEnlargeGuestInviteContent.get_fromUid()), linkerEnlargeGuestInviteContent.get_fromOpenId());
    }
}
