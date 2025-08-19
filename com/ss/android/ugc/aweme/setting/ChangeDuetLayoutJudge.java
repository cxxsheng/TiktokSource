package com.ss.android.ugc.aweme.setting;

import com.ss.android.ugc.aweme.shortvideo.CameraComponentModel;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ChangeDuetLayoutJudge {
    public static final ChangeDuetLayoutJudge INSTANCE = new ChangeDuetLayoutJudge();

    @JvmStatic
    public static final boolean supportChangeDuetLayout(CameraComponentModel shortVideoContext, boolean z) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        if (shortVideoContext.LJII() && z) {
            return true;
        }
        return false;
    }
}
