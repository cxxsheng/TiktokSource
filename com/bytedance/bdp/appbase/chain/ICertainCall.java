package com.bytedance.bdp.appbase.chain;

/* loaded from: classes4.dex */
public interface ICertainCall<T, R> {
    R call(T t2, Throwable th, Flow flow);
}
