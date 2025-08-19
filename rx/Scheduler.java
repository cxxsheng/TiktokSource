package rx;

import X.C1H53;
import X.C1HAL;
import X.InterfaceC2214731BfQ;
import X.InterfaceC2356081H4p;
import rx.internal.schedulers.SchedulerWhen;

/* loaded from: classes48.dex */
public abstract class Scheduler {
    public abstract C1HAL createWorker();

    public long now() {
        return System.currentTimeMillis();
    }

    public <S extends Scheduler & InterfaceC2356081H4p> S when(InterfaceC2214731BfQ<Observable<Observable<C1H53>>, C1H53> interfaceC2214731BfQ) {
        return new SchedulerWhen(interfaceC2214731BfQ, this);
    }
}
