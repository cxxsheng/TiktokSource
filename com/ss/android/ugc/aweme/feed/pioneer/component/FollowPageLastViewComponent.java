package com.ss.android.ugc.aweme.feed.pioneer.component;

import X.AbstractC21647719h2;
import X.C039G;
import X.C0O4K;
import X.C1024430cek;
import X.C1318760kJT;
import X.C140P;
import X.C1669240tQl;
import X.C20192513su;
import X.C20205213ux;
import X.C20206113v6;
import X.C20234613zh;
import X.C565630M0g;
import X.InterfaceC1400260mQv;
import X.InterfaceC1971307h6;
import X.InterfaceC20137713k4;
import Y.AConsumerS127S0100000_40;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.feed.adapter.FeedRecallHelper;
import com.ss.android.ugc.aweme.feed.pioneer.FollowPageState;
import com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent;
import com.ss.android.ugc.aweme.feed.pioneer.impl.FollowFeedDataContextImpl;
import com.ss.android.ugc.aweme.feed.ui.lastreadview.FollowFeedLastReadViewDelegate;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeedList;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeedListWrapper;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class FollowPageLastViewComponent extends AbsFollowPageComponent implements InterfaceC1400260mQv {
    public static final /* synthetic */ Collection j;
    public C1318760kJT d;
    public FollowFeedLastReadViewDelegate e;
    public Disposable f;
    public Disposable g;
    public Disposable h;
    public final C20205213ux i = new InterfaceC1971307h6() { // from class: X.13ux
        @Override // X.InterfaceC1971307h6
        public final void LLLLLJLJLL(Set<String> aidSet) {
            Intrinsics.checkNotNullParameter(aidSet, "aidSet");
            FollowFeedLastReadViewDelegate followFeedLastReadViewDelegate = this.a.e;
            if (followFeedLastReadViewDelegate != null) {
                followFeedLastReadViewDelegate.LIZIZ(true);
            }
        }
    };

    static {
        ArrayList arrayList = new ArrayList(4);
        j = arrayList;
        arrayList.add(new C0O4K(101, 0, FollowPageState.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(102, 0, FollowPageState.ON_DESTROY_VIEW, false, "onDestroyView"));
        arrayList.add(new C0O4K(103, 0, FollowPageState.ON_HANDLE_PAGE_STOP, false, "handlePageStop"));
        arrayList.add(new C0O4K(104, 0, FollowPageState.ON_PAUSE, false, "onPause"));
    }

    @Override // com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent, X.C0O4J
    public final Collection<C0O4K<FollowPageState>> getComponentMessages() {
        return j;
    }

    @Override // com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent, X.C0O4J
    public final String key() {
        return "FollowPageLastViewComponent";
    }

    @Override // X.InterfaceC1400260mQv
    public final boolean RI() {
        FollowFeedLastReadViewDelegate followFeedLastReadViewDelegate = this.e;
        if (followFeedLastReadViewDelegate != null) {
            return followFeedLastReadViewDelegate.LIZJ;
        }
        return false;
    }

    public final InterfaceC20137713k4 LJIIZILJ() {
        C140P c140p = (C140P) LJIIJ(C140P.class);
        if (c140p != null) {
            return c140p.gZ0();
        }
        return null;
    }

    public final void LJIJ(boolean z) {
        FollowFeedList followFeedListLIZJ;
        C20234613zh c20234613zhLIZIZ;
        int iLIZLLL;
        FollowFeedDataContextImpl dataContext;
        C1024430cek c1024430cek;
        C20206113v6 c20206113v6LIZJ;
        FollowFeedDataContextImpl dataContext2;
        InterfaceC20137713k4 interfaceC20137713k4LJIIZILJ = LJIIZILJ();
        C1024430cek c1024430cek2 = null;
        if (interfaceC20137713k4LJIIZILJ != null && (dataContext2 = interfaceC20137713k4LJIIZILJ.getDataContext()) != null) {
            followFeedListLIZJ = dataContext2.LIZJ();
        } else {
            followFeedListLIZJ = null;
        }
        InterfaceC20137713k4 interfaceC20137713k4LJIIZILJ2 = LJIIZILJ();
        if (interfaceC20137713k4LJIIZILJ2 != null && (c20206113v6LIZJ = interfaceC20137713k4LJIIZILJ2.LIZJ()) != null) {
            c20234613zhLIZIZ = c20206113v6LIZJ.LIZIZ();
        } else {
            c20234613zhLIZIZ = null;
        }
        if (followFeedListLIZJ != null && followFeedListLIZJ.getItems() != null) {
            C1024430cek lastViewData = followFeedListLIZJ.getLastViewData();
            C1024430cek xDaysGuide = followFeedListLIZJ.getXDaysGuide();
            if (!z) {
                FollowFeedLastReadViewDelegate followFeedLastReadViewDelegate = this.e;
                if (followFeedLastReadViewDelegate != null) {
                    c1024430cek = followFeedLastReadViewDelegate.LIZLLL;
                } else {
                    c1024430cek = null;
                }
                if (Intrinsics.areEqual(lastViewData, c1024430cek)) {
                    FollowFeedLastReadViewDelegate followFeedLastReadViewDelegate2 = this.e;
                    if (followFeedLastReadViewDelegate2 != null) {
                        c1024430cek2 = followFeedLastReadViewDelegate2.LJ;
                    }
                    if (Intrinsics.areEqual(xDaysGuide, c1024430cek2)) {
                        return;
                    }
                }
            }
            FollowFeedLastReadViewDelegate followFeedLastReadViewDelegate3 = this.e;
            if (followFeedLastReadViewDelegate3 != null) {
                followFeedLastReadViewDelegate3.LIZLLL = lastViewData;
                followFeedLastReadViewDelegate3.LJ = xDaysGuide;
                if (c20234613zhLIZIZ != null) {
                    c20234613zhLIZIZ.getCurrentAweme();
                }
            }
            InterfaceC20137713k4 interfaceC20137713k4LJIIZILJ3 = LJIIZILJ();
            if (interfaceC20137713k4LJIIZILJ3 != null && (dataContext = interfaceC20137713k4LJIIZILJ3.getDataContext()) != null) {
                iLIZLLL = dataContext.LIZLLL();
            } else {
                iLIZLLL = -1;
            }
            if (iLIZLLL != -1) {
                C1318760kJT c1318760kJT = this.d;
                if (c1318760kJT != null) {
                    c1318760kJT.bl1(Integer.valueOf(iLIZLLL), "key_last_read_Index");
                    return;
                }
                return;
            }
            C1318760kJT c1318760kJT2 = this.d;
            if (c1318760kJT2 == null) {
                return;
            }
            c1318760kJT2.bl1(0, "key_last_read_Index");
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent
    public final void LJIILL(int i, Bundle bundle, C039G c039g) {
        FollowFeedLastReadViewDelegate followFeedLastReadViewDelegate;
        View view;
        Disposable disposableSubscribe;
        Disposable disposableSubscribe2;
        C20206113v6 c20206113v6LIZJ;
        PublishSubject publishSubjectLIZLLL;
        Observable<T> observableDoOnNext;
        FollowFeedDataContextImpl dataContext;
        PublishSubject<FollowFeedListWrapper> publishSubject;
        Observable<FollowFeedListWrapper> observableDoOnNext2;
        FollowFeedDataContextImpl dataContext2;
        PublishSubject<FollowFeedListWrapper> publishSubject2;
        Observable<FollowFeedListWrapper> observableDoOnNext3;
        if (i == 101) {
            Fragment fragment = this.b;
            if (fragment != null) {
                this.d = C1318760kJT.Yk1(C1669240tQl.LIZ(fragment, fragment), fragment.getViewLifecycleOwner());
            }
            FeedRecallHelper feedRecallHelper = FeedRecallHelper.LIZ;
            C20205213ux c20205213ux = this.i;
            feedRecallHelper.getClass();
            FeedRecallHelper.LJII(c20205213ux);
            C20192513su c20192513su = FollowFeedLastReadViewDelegate.LJIILIIL;
            Fragment fragment2 = this.b;
            Disposable disposableSubscribe3 = null;
            if (fragment2 != null) {
                view = fragment2.getView();
            } else {
                view = null;
            }
            Intrinsics.checkNotNull(view);
            C565630M0g c565630M0g = AbstractC21647719h2.w;
            FragmentActivity fragmentActivityLJIILIIL = LJIILIIL();
            Intrinsics.checkNotNull(fragmentActivityLJIILIIL);
            c565630M0g.getClass();
            AbstractC21647719h2 stateManager = C565630M0g.LIZ(fragmentActivityLJIILIIL);
            c20192513su.getClass();
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(stateManager, "stateManager");
            this.e = new FollowFeedLastReadViewDelegate(view, stateManager);
            InterfaceC20137713k4 interfaceC20137713k4LJIIZILJ = LJIIZILJ();
            if (interfaceC20137713k4LJIIZILJ != null && (dataContext2 = interfaceC20137713k4LJIIZILJ.getDataContext()) != null && (publishSubject2 = dataContext2.LIZIZ) != null && (observableDoOnNext3 = publishSubject2.doOnNext(new AConsumerS127S0100000_40((Function1) new ALambdaS924S0100000_40(this, 90), 38))) != null) {
                disposableSubscribe = observableDoOnNext3.subscribe();
            } else {
                disposableSubscribe = null;
            }
            this.f = disposableSubscribe;
            InterfaceC20137713k4 interfaceC20137713k4LJIIZILJ2 = LJIIZILJ();
            if (interfaceC20137713k4LJIIZILJ2 != null && (dataContext = interfaceC20137713k4LJIIZILJ2.getDataContext()) != null && (publishSubject = dataContext.LIZJ) != null && (observableDoOnNext2 = publishSubject.doOnNext(new AConsumerS127S0100000_40((Function1) new ALambdaS924S0100000_40(this, 91), 38))) != null) {
                disposableSubscribe2 = observableDoOnNext2.subscribe();
            } else {
                disposableSubscribe2 = null;
            }
            this.g = disposableSubscribe2;
            InterfaceC20137713k4 interfaceC20137713k4LJIIZILJ3 = LJIIZILJ();
            if (interfaceC20137713k4LJIIZILJ3 != null && (c20206113v6LIZJ = interfaceC20137713k4LJIIZILJ3.LIZJ()) != null && (publishSubjectLIZLLL = c20206113v6LIZJ.LIZLLL()) != null && (observableDoOnNext = publishSubjectLIZLLL.doOnNext(new AConsumerS127S0100000_40((Function1) new ALambdaS924S0100000_40(this, 92), 38))) != 0) {
                disposableSubscribe3 = observableDoOnNext.subscribe();
            }
            this.h = disposableSubscribe3;
            return;
        }
        if (i == 102) {
            Disposable disposable = this.f;
            if (disposable != null) {
                disposable.dispose();
            }
            Disposable disposable2 = this.g;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            Disposable disposable3 = this.h;
            if (disposable3 != null) {
                disposable3.dispose();
            }
            FeedRecallHelper feedRecallHelper2 = FeedRecallHelper.LIZ;
            C20205213ux c20205213ux2 = this.i;
            feedRecallHelper2.getClass();
            FeedRecallHelper.LJIIIZ(c20205213ux2);
            return;
        }
        if (i == 103) {
            FollowFeedLastReadViewDelegate followFeedLastReadViewDelegate2 = this.e;
            if (followFeedLastReadViewDelegate2 != null) {
                followFeedLastReadViewDelegate2.LIZIZ(true);
                return;
            }
            return;
        }
        if (i == 104 && (followFeedLastReadViewDelegate = this.e) != null) {
            followFeedLastReadViewDelegate.LIZIZ(true);
        }
    }
}
