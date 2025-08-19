package com.ss.android.ugc.aweme.feed.pioneer.component;

import X.C039G;
import X.C0O4K;
import X.C1233880i6Z;
import X.C140P;
import X.C20057313Tc;
import X.C20081513b0;
import X.C20091713ce;
import X.C20136113jo;
import X.C20136313jq;
import X.C217400lt;
import X.InterfaceC20137713k4;
import X.InterfaceC791210Uu4;
import Y.AConsumerS127S0100000_40;
import android.os.Bundle;
import com.ss.android.ugc.aweme.feed.pioneer.FollowPageState;
import com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent;
import com.ss.android.ugc.aweme.feed.pioneer.impl.FollowFeedDataContextImpl;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeedListWrapper;
import com.ss.android.ugc.aweme.utils.FamiliarFeedCommonExtensionsKt;
import io.reactivex.Maybe;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlinx.coroutines.Job;

/* loaded from: classes36.dex */
public final class FollowLaunchInfoRecordComponent extends AbsFollowPageComponent {
    public static final /* synthetic */ Collection i;
    public final CompositeDisposable d = new CompositeDisposable();
    public final C20136113jo e = new InterfaceC791210Uu4<C20081513b0>() { // from class: X.13jo
        @Override // X.InterfaceC791210Uu4
        public final void accept(C20081513b0 c20081513b0) {
            C1233880i6Z.LIZIZ("player_prepared");
            C20091713ce.LJIJI.LIZIZ.LIZLLL(this.a.g, this);
        }
    };
    public final C20136313jq f = new InterfaceC791210Uu4<C20057313Tc>() { // from class: X.13jq
        @Override // X.InterfaceC791210Uu4
        public final void accept(C20057313Tc c20057313Tc) {
            if (!C1233880i6Z.LIZ.contains("player_first_render")) {
                C1233880i6Z.LIZIZ("player_first_render");
                FamiliarFeedCommonExtensionsKt.LIZIZ(RunnableC1233870i6Y.a);
            }
            C20091713ce.LJIJI.LIZJ.LIZLLL(this.a.g, this);
        }
    };
    public String g = "";
    public Job h;

    static {
        ArrayList arrayList = new ArrayList(2);
        i = arrayList;
        arrayList.add(new C0O4K(101, 0, FollowPageState.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(102, 0, FollowPageState.ON_DESTROY_VIEW, false, "onDestroyView"));
    }

    @Override // com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent, X.C0O4J
    public final Collection<C0O4K<FollowPageState>> getComponentMessages() {
        return i;
    }

    @Override // com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent, X.C0O4J
    public final String key() {
        return "FollowLaunchInfoRecordComponent";
    }

    public final void LJIIZILJ() {
        String str = this.g;
        if (str.length() > 0) {
            C20091713ce c20091713ce = C20091713ce.LJIJI;
            c20091713ce.LIZIZ.LIZLLL(str, this.e);
            c20091713ce.LIZJ.LIZLLL(str, this.f);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent
    public final void LJIILL(int i2, Bundle bundle, C039G c039g) {
        C140P c140p;
        InterfaceC20137713k4 interfaceC20137713k4GZ0;
        FollowFeedDataContextImpl dataContext;
        PublishSubject<FollowFeedListWrapper> publishSubject;
        Maybe<FollowFeedListWrapper> maybeFirstElement;
        Disposable disposableSubscribe;
        if (i2 == 101) {
            if (!C217400lt.LIZ && (c140p = (C140P) LJIIJ(C140P.class)) != null && (interfaceC20137713k4GZ0 = c140p.gZ0()) != null && (dataContext = interfaceC20137713k4GZ0.getDataContext()) != null && (publishSubject = dataContext.LIZIZ) != null && (maybeFirstElement = publishSubject.firstElement()) != null && (disposableSubscribe = maybeFirstElement.subscribe(new AConsumerS127S0100000_40((Function1) new ALambdaS924S0100000_40(this, 86), 35))) != null) {
                this.d.add(disposableSubscribe);
                return;
            }
            return;
        }
        if (i2 == 102) {
            this.d.dispose();
            C1233880i6Z.LIZ.clear();
            C1233880i6Z.LIZIZ.clear();
            Job job = this.h;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            LJIIZILJ();
        }
    }
}
