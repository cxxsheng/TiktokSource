package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.live.base.model.user.UserIdCompat;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ILinkmicRoomBattleRandomMatchSuccessContentKt {
    public static final String getOperatorUserId(ILinkmicRoomBattleRandomMatchSuccessContent iLinkmicRoomBattleRandomMatchSuccessContent) {
        Intrinsics.checkNotNullParameter(iLinkmicRoomBattleRandomMatchSuccessContent, "<this>");
        return UserIdCompat.Companion.userId(iLinkmicRoomBattleRandomMatchSuccessContent.get_operatorUserId(), iLinkmicRoomBattleRandomMatchSuccessContent.get_operatorOpenId());
    }

    public static final String getRivalAnchorId(ILinkmicRoomBattleRandomMatchSuccessContent iLinkmicRoomBattleRandomMatchSuccessContent) {
        Intrinsics.checkNotNullParameter(iLinkmicRoomBattleRandomMatchSuccessContent, "<this>");
        return UserIdCompat.Companion.userId(iLinkmicRoomBattleRandomMatchSuccessContent.get_rivalAnchorId(), iLinkmicRoomBattleRandomMatchSuccessContent.get_rivalAnchorOpenId());
    }
}
