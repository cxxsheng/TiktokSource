package com.ss.android.ugc.aweme.innerpush.manager.intercept.interceptors;

import com.ss.android.ugc.aweme.innerpush.api.handler.IInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.model.CheckResult;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushRequest;
import com.ss.android.ugc.aweme.innerpush.manager.intercept.model.AbsCommonInterceptor;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class InnerPushDidReverseInterceptor extends AbsCommonInterceptor {
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean checkHitDidReverseExp(com.ss.android.ugc.aweme.innerpush.api.request.InnerPushRequest r9) {
        /*
            Method dump skipped, instructions count: 330
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.innerpush.manager.intercept.interceptors.InnerPushDidReverseInterceptor.checkHitDidReverseExp(com.ss.android.ugc.aweme.innerpush.api.request.InnerPushRequest):boolean");
    }

    @Override // com.ss.android.ugc.aweme.innerpush.manager.intercept.model.AbsCommonInterceptor
    public CheckResult check(InnerPushRequest innerPushRequest, IInnerPushHandler handler) {
        Intrinsics.checkNotNullParameter(innerPushRequest, "innerPushRequest");
        Intrinsics.checkNotNullParameter(handler, "handler");
        if (checkHitDidReverseExp(innerPushRequest)) {
            return new CheckResult(false, "inner_push_did_reverse_exp");
        }
        return new CheckResult(true, "");
    }
}
