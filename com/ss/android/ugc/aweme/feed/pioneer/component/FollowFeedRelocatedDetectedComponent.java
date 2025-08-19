package com.ss.android.ugc.aweme.feed.pioneer.component;

import X.C039G;
import X.C0O4K;
import X.C140P;
import X.C20206113v6;
import X.InterfaceC20137713k4;
import Y.AConsumerS127S0100000_40;
import android.os.Bundle;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.feed.pioneer.FollowPageState;
import com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS385S0000000_27;

/* loaded from: classes36.dex */
public final class FollowFeedRelocatedDetectedComponent extends AbsFollowPageComponent {
    public static final /* synthetic */ Collection d;

    static {
        ArrayList arrayList = new ArrayList(1);
        d = arrayList;
        arrayList.add(new C0O4K(101, 0, FollowPageState.ON_VIEW_CREATED, false, "onViewCreated"));
    }

    @Override // com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent, X.C0O4J
    public final Collection<C0O4K<FollowPageState>> getComponentMessages() {
        return d;
    }

    @Override // com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent, X.C0O4J
    public final String key() {
        return "FollowFeedRelocatedDetectedComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent
    public final void LJIILL(int i, Bundle bundle, C039G c039g) {
        C140P c140p;
        InterfaceC20137713k4 interfaceC20137713k4GZ0;
        C20206113v6 c20206113v6LIZJ;
        PublishSubject publishSubjectLIZLLL;
        Disposable disposableSubscribe;
        if (i == 101 && (c140p = (C140P) LJIIJ(C140P.class)) != null && (interfaceC20137713k4GZ0 = c140p.gZ0()) != null && (c20206113v6LIZJ = interfaceC20137713k4GZ0.LIZJ()) != null && (publishSubjectLIZLLL = c20206113v6LIZJ.LIZLLL()) != null && (disposableSubscribe = publishSubjectLIZLLL.subscribe(new AConsumerS127S0100000_40((Function1) AFLambdaS385S0000000_27.get$arr$(69), 34))) != null) {
            IMExtKt.autoDispose(disposableSubscribe, this.b);
        }
    }
}
