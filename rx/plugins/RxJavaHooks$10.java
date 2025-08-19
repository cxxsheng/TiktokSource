package rx.plugins;

import X.C1H51;
import X.InterfaceC2214731BfQ;

/* loaded from: classes48.dex */
public final class RxJavaHooks$10 implements InterfaceC2214731BfQ<Throwable, Throwable> {
    @Override // X.InterfaceC2214731BfQ
    public /* bridge */ /* synthetic */ Throwable call(Throwable th) {
        Throwable th2 = th;
        call2(th2);
        return th2;
    }

    /* renamed from: call, reason: avoid collision after fix types in other method */
    public Throwable call2(Throwable th) {
        C1H51.LJFF.LJFF().getClass();
        return th;
    }
}
