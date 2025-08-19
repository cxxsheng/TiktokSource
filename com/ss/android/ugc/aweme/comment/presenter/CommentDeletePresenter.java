package com.ss.android.ugc.aweme.comment.presenter;

import X.C1049940dJt;
import X.C1049950dJu;
import X.C2244551CmQ;
import X.InterfaceC1049990dJy;
import com.ss.android.ugc.aweme.comment.param.CommentDeleteData;
import com.ss.android.ugc.aweme.feed.api.GlobalApiKt;
import java.util.Arrays;
import kotlin.jvm.internal.ALambdaS961S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentDeletePresenter extends C2244551CmQ<C1049940dJt, InterfaceC1049990dJy> {
    public boolean a;
    public boolean b;
    public CommentDeleteData c = new CommentDeleteData(null, null, null, null);

    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onSuccess() {
        GlobalApiKt.ifNotNull(this.mView, this.mModel, new ALambdaS961S0100000_24(this, 21));
    }

    @Override // X.C2244551CmQ
    public final boolean sendRequest(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Object obj = params[0];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.comment.param.CommentDeleteParameters");
        C1049950dJu c1049950dJu = (C1049950dJu) obj;
        this.a = c1049950dJu.LIZLLL;
        this.b = c1049950dJu.LJFF;
        C1049940dJt model = getModel();
        if (model != null) {
            model.e = c1049950dJu.LIZIZ;
        }
        return super.sendRequest(Arrays.copyOf(params, params.length));
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0055 A[PHI: r12
      0x0055: PHI (r12v1 java.lang.Integer) = (r12v0 java.lang.Integer), (r12v3 java.lang.Integer) binds: [B:24:0x0045, B:26:0x0053] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onFailed(java.lang.Exception r15) {
        /*
            r14 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
            boolean r0 = r14.a
            if (r0 == 0) goto L75
            boolean r0 = r14.b
            if (r0 == 0) goto L6b
            K extends X.08jI r0 = r14.mView
            X.0dJy r0 = (X.InterfaceC1049990dJy) r0
            if (r0 == 0) goto L16
            r0.FD()
        L16:
            T extends X.0G80 r2 = r14.mModel
            X.0dJt r2 = (X.C1049940dJt) r2
            if (r2 == 0) goto L5f
            com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException r1 = X.C819590Vyk.LIZJ(r15)
            X.0dRb r3 = new X.0dRb
            boolean r0 = r14.a
            if (r0 == 0) goto L68
            java.lang.String r4 = "multi_delete"
        L28:
            com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam r0 = r2.d
            r12 = 0
            if (r0 == 0) goto L66
            java.lang.String r5 = r0.getEnterFrom()
        L31:
            com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam r0 = r2.d
            if (r0 == 0) goto L64
            java.lang.String r6 = r0.getGroupId()
        L39:
            boolean r0 = r14.a
            if (r0 == 0) goto L60
            r7 = r12
            java.lang.String r8 = r2.b
        L40:
            int r9 = r2.e
            int r10 = r2.c
            r11 = 0
            if (r1 == 0) goto L55
            int r0 = r1.getErrorCode()
            java.lang.Integer r12 = java.lang.Integer.valueOf(r0)
            java.lang.String r13 = r1.getErrorMsg()
            if (r13 != 0) goto L59
        L55:
            java.lang.String r13 = r15.getMessage()
        L59:
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            X.C1054680dRX.LIZJ(r3)
        L5f:
            return
        L60:
            java.lang.String r7 = r2.b
            r8 = r12
            goto L40
        L64:
            r6 = r12
            goto L39
        L66:
            r5 = r12
            goto L31
        L68:
            java.lang.String r4 = "delete"
            goto L28
        L6b:
            K extends X.08jI r0 = r14.mView
            X.0dJy r0 = (X.InterfaceC1049990dJy) r0
            if (r0 == 0) goto L16
            r0.RN0()
            goto L16
        L75:
            K extends X.08jI r0 = r14.mView
            X.0dJy r0 = (X.InterfaceC1049990dJy) r0
            if (r0 == 0) goto L16
            r0.p90(r15)
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.presenter.CommentDeletePresenter.onFailed(java.lang.Exception):void");
    }
}
