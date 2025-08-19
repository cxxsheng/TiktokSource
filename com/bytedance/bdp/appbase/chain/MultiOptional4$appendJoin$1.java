package com.bytedance.bdp.appbase.chain;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS948S0100000_11;

/* loaded from: classes4.dex */
public final class MultiOptional4$appendJoin$1 extends MultiOptional5<Object, Object, Object, Object, Object, Object> {
    public final /* synthetic */ MultiOptional4<Object, Object, Object, Object, Object> LIZJ;
    public final /* synthetic */ Function2<Flow, Object, Chain<Object>> LIZLLL;

    @Override // com.bytedance.bdp.appbase.chain.MultiOptional5
    public final Chain<Object> LIZIZ(Object obj) {
        return this.LIZJ.LIZ(obj);
    }

    @Override // com.bytedance.bdp.appbase.chain.MultiOptional5
    public final Chain<Object> LIZJ(Object obj) {
        return this.LIZJ.LIZIZ(obj);
    }

    @Override // com.bytedance.bdp.appbase.chain.MultiOptional5
    public final Chain<Object> LIZLLL(Object obj) {
        return this.LIZJ.LIZJ(obj);
    }

    @Override // com.bytedance.bdp.appbase.chain.MultiOptional5
    public final Chain<Object> LJ(Object obj) {
        return this.LIZJ.LIZLLL(obj);
    }

    @Override // com.bytedance.bdp.appbase.chain.MultiOptional5
    public final Chain<Object> LJFF(Object obj) {
        Chain chainSimple = Chain.Companion.simple(obj);
        this.LIZJ.getClass();
        return chainSimple.join(new ALambdaS948S0100000_11((Function2) this.LIZLLL, 216));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MultiOptional4$appendJoin$1(MultiOptional4<Object, Object, Object, Object, Object> multiOptional4, Function2<? super Flow, Object, Chain<Object>> function2, Chain<Object> chain, boolean z) {
        super(chain, z);
        this.LIZJ = multiOptional4;
        this.LIZLLL = function2;
    }
}
