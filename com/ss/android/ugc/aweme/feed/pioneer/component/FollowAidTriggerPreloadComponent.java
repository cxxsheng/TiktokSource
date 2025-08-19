package com.ss.android.ugc.aweme.feed.pioneer.component;

import X.C039G;
import X.C0O4K;
import X.C140P;
import X.C20132613jF;
import X.C202377140m;
import X.InterfaceC20137713k4;
import Y.AConsumerS127S0100000_40;
import android.os.Bundle;
import com.ss.android.ugc.aweme.feed.pioneer.FollowPageState;
import com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent;
import com.ss.android.ugc.aweme.feed.pioneer.impl.FollowFeedDataContextImpl;
import com.ss.android.ugc.aweme.follow.preload.player.FollowAidPreloadPlayDataMgr;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeedListWrapper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS398S0000000_40;

/* loaded from: classes36.dex */
public final class FollowAidTriggerPreloadComponent extends AbsFollowPageComponent {
    public static final /* synthetic */ Collection f;
    public final C20132613jF d = new ActivityStack.OnAppBackGroundListener() { // from class: X.13jF
        @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
        public final void onAppForeground() {
        }

        @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
        public final void onAppBackground() {
            FollowAidPreloadPlayDataMgr followAidPreloadPlayDataMgr = FollowAidPreloadPlayDataMgr.LIZ;
            FollowAidPreloadPlayDataMgr.LIZLLL("app_background");
        }
    };
    public final CompositeDisposable e = new CompositeDisposable();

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
        return "FollowAidTriggerPreloadComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent
    public final void LJIILL(int i, Bundle bundle, C039G c039g) {
        C140P c140p;
        InterfaceC20137713k4 interfaceC20137713k4GZ0;
        FollowFeedDataContextImpl dataContext;
        PublishSubject<FollowFeedListWrapper> publishSubject;
        Disposable disposableSubscribe;
        if (i == 101) {
            if (C202377140m.LJIIIZ) {
                ActivityStack.addAppBackGroundListener(this.d);
            }
            if (C202377140m.LJIIJ && (c140p = (C140P) LJIIJ(C140P.class)) != null && (interfaceC20137713k4GZ0 = c140p.gZ0()) != null && (dataContext = interfaceC20137713k4GZ0.getDataContext()) != null && (publishSubject = dataContext.LIZJ) != null && (disposableSubscribe = publishSubject.subscribe(new AConsumerS127S0100000_40((Function1) AFLambdaS398S0000000_40.get$arr$(53), 31))) != null) {
                this.e.add(disposableSubscribe);
                return;
            }
            return;
        }
        if (i == 102) {
            if (C202377140m.LJIIIZ) {
                ActivityStack.removeAppBackGroundListener(this.d);
            }
            this.e.dispose();
        }
    }
}
