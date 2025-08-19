package com.ss.android.ugc.aweme.im.utils;

import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.abtest.RecallCloseFriendApplyRetryCntSetting;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class RemoveCloseFriendRequestUtil {
    public final String LIZ;
    public final String LIZIZ = "chat_room";
    public final int LIZJ = 4;
    public final int LIZLLL = 1;
    public final int LJ = ((Number) RecallCloseFriendApplyRetryCntSetting.LIZ.getValue()).intValue();

    public final void LIZ() {
        if (this.LIZLLL > this.LJ) {
            return;
        }
        String str = this.LIZ;
        ALambdaS865S0100000_34 aLambdaS865S0100000_34 = new ALambdaS865S0100000_34(this, 948);
        String enterFrom = this.LIZIZ;
        int i = this.LIZJ;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        PlatformAbility.LIZIZ.getFriends().LJJIZ();
        CloseFriendRelationUtils.LJFF(str, 0, null, aLambdaS865S0100000_34, enterFrom, i);
    }

    public RemoveCloseFriendRequestUtil(String str) {
        this.LIZ = str;
    }
}
