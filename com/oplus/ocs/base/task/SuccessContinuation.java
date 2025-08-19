package com.oplus.ocs.base.task;

/* loaded from: classes46.dex */
public interface SuccessContinuation<TResult, TContinuationResult> {
    Task<TContinuationResult> then(TResult tresult);
}
