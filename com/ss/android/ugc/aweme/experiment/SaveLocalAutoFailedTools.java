package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.internal.Intrinsics;

@ABKey("save_local_auto_failed_tools")
/* loaded from: classes.dex */
public final class SaveLocalAutoFailedTools {
    public static final /* synthetic */ int LIZ = 0;

    public static final class AutoFailedException extends Exception {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AutoFailedException(String message) {
            super(message);
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }
}
