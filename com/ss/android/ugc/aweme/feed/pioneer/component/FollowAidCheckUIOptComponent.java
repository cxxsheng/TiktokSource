package com.ss.android.ugc.aweme.feed.pioneer.component;

import X.C039G;
import X.C083V;
import X.C0O4K;
import X.C140P;
import X.C20234613zh;
import X.C2127808Fd;
import X.InterfaceC20137713k4;
import Y.AConsumerS127S0100000_40;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.listener.DeleteParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.pioneer.FollowPageState;
import com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent;
import com.ss.android.ugc.aweme.feed.pioneer.impl.FollowFeedDataContextImpl;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeedListWrapper;
import io.reactivex.Maybe;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class FollowAidCheckUIOptComponent extends AbsFollowPageComponent {
    public static final /* synthetic */ Collection e;
    public final CompositeDisposable d = new CompositeDisposable();

    static {
        ArrayList arrayList = new ArrayList(2);
        e = arrayList;
        arrayList.add(new C0O4K(101, 0, FollowPageState.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(102, 0, FollowPageState.ON_DESTROY_VIEW, false, "onDestroyView"));
    }

    @Override // com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent, X.C0O4J
    public final Collection<C0O4K<FollowPageState>> getComponentMessages() {
        return e;
    }

    @Override // com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent, X.C0O4J
    public final String key() {
        return "FollowAidCheckUIOptComponent";
    }

    public final InterfaceC20137713k4 gZ0() {
        C140P c140p = (C140P) LJIIJ(C140P.class);
        if (c140p != null) {
            return c140p.gZ0();
        }
        return null;
    }

    public final void LJIIZILJ(String str) {
        C20234613zh feedContext;
        IFeedDataContext iFeedDataContextFeedDataContext;
        Aweme currentItem;
        String aid;
        C083V c083vLIZ;
        FollowFeedDataContextImpl dataContext;
        C20234613zh feedContext2;
        IFeedDataContext iFeedDataContextFeedDataContext2;
        int currentPosition = 0;
        if (str.length() == 0) {
            return;
        }
        InterfaceC20137713k4 interfaceC20137713k4GZ0 = gZ0();
        if (interfaceC20137713k4GZ0 != null && (feedContext2 = interfaceC20137713k4GZ0.getFeedContext()) != null && (iFeedDataContextFeedDataContext2 = feedContext2.feedDataContext()) != null) {
            currentPosition = iFeedDataContextFeedDataContext2.getCurrentPosition();
        }
        InterfaceC20137713k4 interfaceC20137713k4GZ02 = gZ0();
        if (interfaceC20137713k4GZ02 != null && (feedContext = interfaceC20137713k4GZ02.getFeedContext()) != null && (iFeedDataContextFeedDataContext = feedContext.feedDataContext()) != null && (currentItem = iFeedDataContextFeedDataContext.getCurrentItem()) != null && (aid = currentItem.getAid()) != null) {
            C2127808Fd c2127808Fd = new C2127808Fd();
            DeleteParams deleteParams = c2127808Fd.LIZ;
            deleteParams.LIZ = 1;
            deleteParams.LIZIZ = 4;
            deleteParams.LIZJ = currentPosition;
            deleteParams.LIZLLL = aid;
            c2127808Fd.LIZIZ(str);
            DeleteParams deleteParamsLIZ = c2127808Fd.LIZ();
            InterfaceC20137713k4 interfaceC20137713k4GZ03 = gZ0();
            Integer numValueOf = null;
            if (interfaceC20137713k4GZ03 != null && (dataContext = interfaceC20137713k4GZ03.getDataContext()) != null) {
                Intrinsics.checkNotNull(deleteParamsLIZ);
                c083vLIZ = dataContext.LIZ(deleteParamsLIZ);
            } else {
                c083vLIZ = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("deleteResult: ");
            if (c083vLIZ != null) {
                numValueOf = Integer.valueOf(c083vLIZ.LIZJ);
            }
            sb.append(numValueOf);
            StringBuilderCache.release(sb);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent
    public final void LJIILL(int i, Bundle bundle, C039G c039g) {
        FollowFeedDataContextImpl dataContext;
        PublishSubject<FollowFeedListWrapper> publishSubject;
        Maybe<FollowFeedListWrapper> maybeFirstElement;
        Disposable disposableSubscribe;
        if (i == 101) {
            InterfaceC20137713k4 interfaceC20137713k4GZ0 = gZ0();
            if (interfaceC20137713k4GZ0 != null && (dataContext = interfaceC20137713k4GZ0.getDataContext()) != null && (publishSubject = dataContext.LIZIZ) != null && (maybeFirstElement = publishSubject.firstElement()) != null && (disposableSubscribe = maybeFirstElement.subscribe(new AConsumerS127S0100000_40((Function1) new ALambdaS924S0100000_40(this, 79), 30))) != null) {
                this.d.add(disposableSubscribe);
                return;
            }
            return;
        }
        if (i == 102) {
            this.d.dispose();
        }
    }
}
