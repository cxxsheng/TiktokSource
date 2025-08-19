package kotlinx.coroutines.sync;

import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes6.dex */
public /* synthetic */ class MutexImpl$onLock$2 extends FunctionReferenceImpl implements Function3<MutexImpl, Object, Object, Object> {
    public static final MutexImpl$onLock$2 INSTANCE = new MutexImpl$onLock$2();

    public MutexImpl$onLock$2() {
        super(3, MutexImpl.class, "onLockProcessResult", "onLockProcessResult(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", 0);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(MutexImpl mutexImpl, Object obj, Object obj2) {
        mutexImpl.onLockProcessResult(obj, obj2);
        return mutexImpl;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(MutexImpl mutexImpl, Object obj, Object obj2) {
        MutexImpl mutexImpl2 = mutexImpl;
        invoke2(mutexImpl2, obj, obj2);
        return mutexImpl2;
    }
}
