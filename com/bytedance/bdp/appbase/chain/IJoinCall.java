package com.bytedance.bdp.appbase.chain;

/* loaded from: classes4.dex */
public interface IJoinCall<T, R> {
    Chain<R> call(T t2, Flow flow);
}
