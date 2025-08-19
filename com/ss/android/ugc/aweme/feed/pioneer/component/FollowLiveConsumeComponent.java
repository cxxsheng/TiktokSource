package com.ss.android.ugc.aweme.feed.pioneer.component;

import X.C039G;
import X.C03WC;
import X.C0O4K;
import X.C140P;
import X.C20206113v6;
import X.InterfaceC20137713k4;
import Y.AConsumerS127S0100000_40;
import android.os.Bundle;
import com.ss.android.ugc.aweme.feed.pioneer.FollowPageState;
import com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS924S0100000_40;

/* loaded from: classes36.dex */
public final class FollowLiveConsumeComponent extends AbsFollowPageComponent {
    public static final /* synthetic */ Collection f;
    public PthreadTimer d;
    public long e;

    static {
        ArrayList arrayList = new ArrayList(2);
        f = arrayList;
        arrayList.add(new C0O4K(101, 0, FollowPageState.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(102, 0, FollowPageState.ON_DESTROY_VIEW, false, "onDestroyView"));
    }

    @Override // com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent, X.C0O4J
    public final Collection<C0O4K<FollowPageState>> getComponentMessages() {
        return f;
    }

    @Override // com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent, X.C0O4J
    public final String key() {
        return "FollowLiveConsumeComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent
    public final void LJIILL(int i, Bundle bundle, C039G c039g) {
        InterfaceC20137713k4 interfaceC20137713k4GZ0;
        C20206113v6 c20206113v6LIZJ;
        PublishSubject publishSubjectLIZLLL;
        Disposable disposableSubscribe;
        if (i == 101) {
            C140P c140p = (C140P) LJIIJ(C140P.class);
            if (c140p != null && (interfaceC20137713k4GZ0 = c140p.gZ0()) != null && (c20206113v6LIZJ = interfaceC20137713k4GZ0.LIZJ()) != null && (publishSubjectLIZLLL = c20206113v6LIZJ.LIZLLL()) != null && (disposableSubscribe = publishSubjectLIZLLL.subscribe(new AConsumerS127S0100000_40((Function1) new ALambdaS924S0100000_40(this, 87), 36))) != null) {
                C03WC.LIZIZ(disposableSubscribe, this.b);
                return;
            }
            return;
        }
        if (i == 102) {
            PthreadTimer pthreadTimer = this.d;
            if (pthreadTimer != null) {
                pthreadTimer.cancel();
            }
            this.d = null;
            this.e = 0L;
        }
    }
}
