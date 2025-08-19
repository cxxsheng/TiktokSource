package com.ss.android.ugc.aweme.wavepublish.infini.tasks.singlevideo;

import X.AbstractC745160T4t;
import X.AbstractC753930Tb2;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.wave.core.WaveNode;
import com.ss.android.ugc.aweme.shortvideo.CreateBaseAwemeResponse;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class InfiniSingleVideoCreateAwemeTask extends AbstractC753930Tb2 {
    @Override // X.AbstractC753930Tb2
    public final boolean LIZ(AbstractC745160T4t cause, WaveNode.CancelCallback callback) {
        Intrinsics.checkNotNullParameter(cause, "cause");
        Intrinsics.checkNotNullParameter(callback, "callback");
        return false;
    }

    public static final class HttpError extends Throwable {
        public final int errorCode;

        public final int getErrorCode() {
            return this.errorCode;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HttpError(SsResponse<? extends CreateBaseAwemeResponse> response) {
            super("HttpError");
            Intrinsics.checkNotNullParameter(response, "response");
            this.errorCode = response.code();
        }
    }

    public static final class NullExecuteError extends Throwable {
        public final int errorCode;

        public final int getErrorCode() {
            return this.errorCode;
        }

        public NullExecuteError() {
            super("NullExecuteError");
            this.errorCode = -3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:211:0x03f9, code lost:
    
        throw new java.lang.NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.publish.PublishModel");
     */
    /* JADX WARN: Code restructure failed: missing block: B:213:0x0401, code lost:
    
        throw new java.lang.NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.StartPublishServiceFromContainer");
     */
    @Override // X.AbstractC753930Tb2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(X.C0T42 r32, X.C0R93 r33) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1311
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.wavepublish.infini.tasks.singlevideo.InfiniSingleVideoCreateAwemeTask.LIZJ(X.0T42, X.0R93):void");
    }
}
