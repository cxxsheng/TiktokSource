package com.ss.android.ugc.aweme.following.ui.viewmodel;

import X.AbstractC851310XLa;
import X.AnonymousClass1106;
import X.AnonymousClass1110;
import X.C0G0B;
import X.C0G0D;
import X.C0XKX;
import X.C0XLZ;
import X.C1767106pG;
import X.C19343010fB;
import X.C19461310yG;
import X.C194747111a;
import X.C194751111e;
import X.C194764111r;
import X.C194765111s;
import X.C556160Lkp;
import X.C568710MCc;
import X.C972630bJC;
import Y.AConsumerS125S0100000_38;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.following.model.FollowerItemList;
import com.ss.android.ugc.aweme.following.repository.FollowerRelationRepository;
import com.ss.android.ugc.aweme.following.repository.RelationListPreLoadData;
import com.ss.android.ugc.aweme.hotsoon.core.api.follow.HtsFollowRelationItemList;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.BasicUserService;
import com.ss.android.ugc.aweme.userservice.api.SyncConfig;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.AFLambdaS451S0000000_38;
import kotlin.jvm.internal.ALambdaS163S1100000_38;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes33.dex */
public abstract class FollowerRelationViewModel<T extends AnonymousClass1110> extends ViewModel {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f10245m = 0;
    public final C194765111s a;
    public boolean b;
    public final FollowerRelationRepository c;
    public boolean d;
    public final NextLiveData<AbstractC851310XLa> e;
    public Disposable f;
    public FollowerItemList g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;

    public abstract void Zk1();

    public abstract void al1();

    public abstract T cl1(List<? extends Object> list, FollowerItemList followerItemList, boolean z);

    public abstract Observable<HtsFollowRelationItemList> dl1();

    public abstract T fl1();

    public abstract Observable<FollowerItemList> gl1();

    public abstract NextLiveData<T> hl1();

    public abstract Observable<FollowerItemList> il1(int i);

    public abstract void ol1();

    public abstract void rl1(Function1<? super List<Object>, Unit> function1);

    public final List<Object> el1() {
        C194764111r<Object> c194764111rLJII;
        T value = hl1().getValue();
        if (value != null && (c194764111rLJII = value.LJII()) != null) {
            return c194764111rLJII.LIZ;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v44, types: [T, java.lang.Boolean] */
    public final void loadMore() {
        if (Intrinsics.areEqual(this.e.getValue(), C0XLZ.LIZ)) {
            return;
        }
        this.d = false;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        if (!((Boolean) callScope.getCallResult().value).booleanValue()) {
            this.f = C0G0B.LIZ(gl1()).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, (FollowerRelationViewModel<AnonymousClass1110>) 428), 82), new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, (FollowerRelationViewModel<AnonymousClass1110>) 429), 82), new Action() { // from class: X.1127
                @Override // io.reactivex.functions.Action
                public final void run() {
                }
            }, new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, (FollowerRelationViewModel<AnonymousClass1110>) 430), 82));
            return;
        }
        if (fl1().LJFF()) {
            this.f = C0G0B.LIZ(gl1()).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, (FollowerRelationViewModel<AnonymousClass1110>) 431), 82), new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, (FollowerRelationViewModel<AnonymousClass1110>) 432), 82), new Action() { // from class: X.1128
                @Override // io.reactivex.functions.Action
                public final void run() {
                }
            }, new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, (FollowerRelationViewModel<AnonymousClass1110>) 433), 82));
            return;
        }
        FollowerItemList followerItemList = new FollowerItemList();
        followerItemList.s = fl1().LJFF();
        followerItemList.f10220t = fl1().LJI();
        followerItemList.LJLIL(fl1().LIZJ());
        followerItemList.setHasMore(fl1().LIZIZ());
        followerItemList.LJLIIL(fl1().LJIIIIZZ() ? 1 : 0);
        this.f = Observable.just(followerItemList).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, (FollowerRelationViewModel<AnonymousClass1110>) 434), 82), new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, (FollowerRelationViewModel<AnonymousClass1110>) 426), 82), new Action() { // from class: X.1126
            @Override // io.reactivex.functions.Action
            public final void run() {
            }
        }, new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, (FollowerRelationViewModel<AnonymousClass1110>) 427), 82));
    }

    public FollowerRelationViewModel(C194765111s param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.a = param;
        this.c = new FollowerRelationRepository();
        this.d = true;
        this.e = new NextLiveData<>();
    }

    public final void pl1(Function1<? super T, ? extends T> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        hl1().setValue(block.invoke(fl1()));
    }

    public void bl1(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.onCleared();
        Disposable disposable = this.f;
        if (disposable != null) {
            disposable.dispose();
        }
        AbstractC851310XLa abstractC851310XLa = RelationListPreLoadData.LIZ;
        RelationListPreLoadData.LIZLLL = false;
        RelationListPreLoadData.LJ = false;
        C194751111e c194751111e = C194751111e.LIZ;
        RelationListPreLoadData.LIZ = c194751111e;
        RelationListPreLoadData.LJIIIIZZ = c194751111e;
        this.c.release();
        hl1().removeObservers(owner);
    }

    public final void ll1(String des) {
        Intrinsics.checkNotNullParameter(des, "des");
        List<Object> listEl1 = el1();
        if (listEl1 != null && (!(listEl1 instanceof Collection) || !listEl1.isEmpty())) {
            for (Object obj : listEl1) {
                if ((obj instanceof C0XKX) && ((C0XKX) obj).LIZ == 11) {
                    return;
                }
            }
        }
        rl1(new ALambdaS163S1100000_38((FollowerRelationViewModel) this, des, (String) 9));
    }

    public void jl1(FollowerItemList resp) {
        Intrinsics.checkNotNullParameter(resp, "resp");
        this.g = resp;
        C556160Lkp.LIZ.LJJJJJ();
        BasicUserService basicUserService = BasicUserService.LIZ;
        C19343010fB c19343010fB = SyncConfig.Companion;
        AFLambdaS396S0000000_38 aFLambdaS396S0000000_38 = AFLambdaS396S0000000_38.get$arr$(207);
        c19343010fB.getClass();
        basicUserService.LJ(C19343010fB.LIZ(aFLambdaS396S0000000_38), C0G0D.LIZ(resp.getItems()));
        pl1(new ALambdaS511S0200000_38(resp, (FollowerItemList) this, (FollowerRelationViewModel<AnonymousClass1110>) 55));
        NextLiveData<AbstractC851310XLa> nextLiveData = this.e;
        List<Object> listEl1 = el1();
        if (listEl1 == null) {
            listEl1 = CollectionsKt__CollectionsKt.emptyList();
        }
        nextLiveData.setValue(new C194747111a(new C972630bJC(listEl1, resp.isHasMore(), false)));
    }

    public void kl1(FollowerItemList resp) {
        Intrinsics.checkNotNullParameter(resp, "resp");
        this.g = resp;
        C556160Lkp.LIZ.LJJJJJ();
        BasicUserService basicUserService = BasicUserService.LIZ;
        C19343010fB c19343010fB = SyncConfig.Companion;
        AFLambdaS396S0000000_38 aFLambdaS396S0000000_38 = AFLambdaS396S0000000_38.get$arr$(207);
        c19343010fB.getClass();
        basicUserService.LJ(C19343010fB.LIZ(aFLambdaS396S0000000_38), C0G0D.LIZ(resp.getItems()));
        pl1(new ALambdaS511S0200000_38(resp, (FollowerItemList) this, (FollowerRelationViewModel<AnonymousClass1110>) 55));
        NextLiveData<AbstractC851310XLa> nextLiveData = this.e;
        List<Object> listEl1 = el1();
        if (listEl1 == null) {
            listEl1 = CollectionsKt__CollectionsKt.emptyList();
        }
        nextLiveData.setValue(new C194747111a(new C972630bJC(listEl1, resp.isHasMore(), true)));
        if (C1767106pG.LIZ(resp.getItems())) {
            C568710MCc.LIZ(1, "aweme_follower_list_fetch_empty_log");
        }
    }

    public final void nl1(int i) {
        if (Intrinsics.areEqual(this.e.getValue(), C0XLZ.LIZ)) {
            return;
        }
        this.d = true;
        this.f = C0G0B.LIZ(il1(i)).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, (FollowerRelationViewModel<AnonymousClass1110>) 435), 82), new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, (FollowerRelationViewModel<AnonymousClass1110>) 436), 82), new Action() { // from class: X.1129
            @Override // io.reactivex.functions.Action
            public final void run() {
            }
        }, new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, (FollowerRelationViewModel<AnonymousClass1110>) 437), 82));
    }

    public final void ml1(LifecycleOwner owner, Function0<Unit> observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        C19461310yG.LIZ(hl1(), owner, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.following.ui.viewmodel.FollowerRelationViewModel$observeFooterInserted$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((AnonymousClass1110) obj).LIZ());
            }
        }, true, AFLambdaS451S0000000_38.get$arr$(5), new ALambdaS511S0200000_38(this, observer, (Function0<Unit>) 56));
    }

    public final void ql1(String str, Function1<? super User, Unit> syncAction) {
        Object next;
        AnonymousClass1106 anonymousClass1106;
        User user;
        Intrinsics.checkNotNullParameter(syncAction, "syncAction");
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            List<Object> listEl1 = el1();
            if (listEl1 != null) {
                Iterator<T> it = listEl1.iterator();
                while (it.hasNext()) {
                    next = it.next();
                    if ((next instanceof AnonymousClass1106) && Intrinsics.areEqual(((AnonymousClass1106) next).LIZIZ.getUid(), str)) {
                        break;
                    }
                }
                next = null;
            } else {
                next = null;
            }
            if ((next instanceof AnonymousClass1106) && (anonymousClass1106 = (AnonymousClass1106) next) != null && (user = anonymousClass1106.LIZIZ) != null) {
                syncAction.invoke(user);
            }
        }
    }

    public boolean Yk1(int i, int i2, boolean z) {
        if (z) {
            if (i == 1) {
                if (i2 >= 15) {
                    return false;
                }
            } else if (i != 2 || i2 >= 5) {
                return false;
            }
            loadMore();
            return true;
        }
        return false;
    }
}
