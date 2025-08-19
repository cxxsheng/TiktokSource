package com.ss.android.ugc.aweme.wavepublish.infini.tasks.common;

import X.AbstractC753930Tb2;
import X.C751810TUi;
import com.bytedance.retrofit2.SsResponse;
import com.ss.android.ugc.aweme.shortvideo.CreateBaseAwemeResponse;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class InfiniCreateAwemeTask extends AbstractC753930Tb2 {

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

    public static final class PermissionStateError extends Throwable {
        public final int errorCode;

        public final int getErrorCode() {
            return this.errorCode;
        }

        public PermissionStateError() {
            super("PermissionStateError");
            this.errorCode = -4;
        }
    }

    public InfiniCreateAwemeTask() {
        new C751810TUi("InfiniCreateAwemeTask");
    }

    /* JADX WARN: Code restructure failed: missing block: B:212:0x0475, code lost:
    
        throw new java.lang.NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.publish.PublishModel");
     */
    @Override // X.AbstractC753930Tb2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(X.C0T42 r28, X.C0R93 r29) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1345
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.wavepublish.infini.tasks.common.InfiniCreateAwemeTask.LIZJ(X.0T42, X.0R93):void");
    }
}
