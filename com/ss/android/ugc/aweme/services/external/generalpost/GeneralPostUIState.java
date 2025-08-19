package com.ss.android.ugc.aweme.services.external.generalpost;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public abstract class GeneralPostUIState {
    public final String reason;

    public final String getReason() {
        return this.reason;
    }

    public static final class LOADING extends GeneralPostUIState {
        public static final LOADING INSTANCE = new LOADING();

        public LOADING() {
            super("");
        }
    }

    public static final class SUCCESS extends GeneralPostUIState {
        public static final SUCCESS INSTANCE = new SUCCESS();

        public SUCCESS() {
            super("");
        }
    }

    public GeneralPostUIState(String str) {
        this.reason = str;
    }

    public static final class FAIL_AND_RETRY extends GeneralPostUIState {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FAIL_AND_RETRY(String reason) {
            super(reason);
            Intrinsics.checkNotNullParameter(reason, "reason");
        }
    }
}
