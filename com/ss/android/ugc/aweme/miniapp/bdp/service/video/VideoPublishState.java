package com.ss.android.ugc.aweme.miniapp.bdp.service.video;

import com.ss.android.ugc.aweme.services.external.miniapp.MiniAppVideoPublishResult;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public abstract class VideoPublishState implements Serializable {

    public static final class Cancel extends VideoPublishState {
        public static final Cancel INSTANCE = new Cancel();
    }

    public static final class Publishing extends VideoPublishState {
        public static final Publishing INSTANCE = new Publishing();
    }

    public static final class Start extends VideoPublishState {
        public static final Start INSTANCE = new Start();
    }

    public static final class Finished extends VideoPublishState {
        public final MiniAppVideoPublishResult result;

        public final MiniAppVideoPublishResult getResult() {
            return this.result;
        }

        public Finished(MiniAppVideoPublishResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            this.result = result;
        }
    }
}
