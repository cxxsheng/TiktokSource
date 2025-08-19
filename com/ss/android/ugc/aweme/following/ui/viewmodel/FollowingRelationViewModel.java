package com.ss.android.ugc.aweme.following.ui.viewmodel;

import X.AbstractC851310XLa;
import X.C0G0B;
import X.C0G0D;
import X.C0XKX;
import X.C0XLZ;
import X.C111L;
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
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.following.model.FollowingItemList;
import com.ss.android.ugc.aweme.following.repository.FollowingRelationRepository;
import com.ss.android.ugc.aweme.following.repository.RelationListPreLoadData;
import com.ss.android.ugc.aweme.userservice.BasicUserService;
import com.ss.android.ugc.aweme.userservice.api.SyncConfig;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import java.util.Collection;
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

/* loaded from: classes33.dex */
public abstract class FollowingRelationViewModel<T extends C111L> extends ViewModel {
    public static final /* synthetic */ int l = 0;
    public final C194765111s a;
    public boolean b;
    public final NextLiveData<AbstractC851310XLa> c;
    public int d;
    public int e;
    public final FollowingRelationRepository f;
    public Disposable g;
    public int h;
    public int i;
    public int j;
    public int k;

    public abstract void Zk1();

    public abstract T bl1(List<? extends Object> list, FollowingItemList followingItemList, boolean z);

    public abstract T dl1();

    public abstract Observable<FollowingItemList> el1();

    public abstract NextLiveData<T> fl1();

    public abstract Observable<FollowingItemList> gl1(int i, int i2);

    public abstract void ql1(Function1<? super List<Object>, Unit> function1);

    public final List<Object> cl1() {
        C194764111r<Object> c194764111rLJI;
        T value = fl1().getValue();
        if (value != null && (c194764111rLJI = value.LJI()) != null) {
            return c194764111rLJI.LIZ;
        }
        return null;
    }

    public final void jl1() {
        List<Object> listCl1 = cl1();
        if (listCl1 != null && (!(listCl1 instanceof Collection) || !listCl1.isEmpty())) {
            for (Object obj : listCl1) {
                if ((obj instanceof C0XKX) && ((C0XKX) obj).LIZ == 9) {
                    return;
                }
            }
        }
        ql1(new ALambdaS922S0100000_38(this, 444));
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [T, kotlin.Unit] */
    public final void loadMore() {
        if (Intrinsics.areEqual(this.c.getValue(), C0XLZ.LIZ)) {
            return;
        }
        this.b = false;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            this.g = C0G0B.LIZ(el1()).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 445), 84), new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 446), 84), new Action() { // from class: X.112A
                @Override // io.reactivex.functions.Action
                public final void run() {
                }
            }, new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 447), 84));
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    public FollowingRelationViewModel(C194765111s param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.a = param;
        this.b = true;
        this.c = new NextLiveData<>();
        this.f = new FollowingRelationRepository();
    }

    public final void pl1(Function1<? super T, ? extends T> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        fl1().setValue(block.invoke(dl1()));
    }

    public final void al1(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.onCleared();
        Disposable disposable = this.g;
        if (disposable != null) {
            disposable.dispose();
        }
        AbstractC851310XLa abstractC851310XLa = RelationListPreLoadData.LIZ;
        RelationListPreLoadData.LIZLLL = false;
        RelationListPreLoadData.LJ = false;
        C194751111e c194751111e = C194751111e.LIZ;
        RelationListPreLoadData.LIZ = c194751111e;
        RelationListPreLoadData.LJIIIIZZ = c194751111e;
        this.f.getClass();
        this.f.release();
        fl1().removeObservers(owner);
    }

    public final void kl1(String des) {
        Intrinsics.checkNotNullParameter(des, "des");
        List<Object> listCl1 = cl1();
        if (listCl1 != null && (!(listCl1 instanceof Collection) || !listCl1.isEmpty())) {
            for (Object obj : listCl1) {
                if ((obj instanceof C0XKX) && ((C0XKX) obj).LIZ == 7) {
                    return;
                }
            }
        }
        ql1(new ALambdaS163S1100000_38((FollowingRelationViewModel) this, des, (String) 10));
    }

    public final void ml1(String des) {
        Intrinsics.checkNotNullParameter(des, "des");
        List<Object> listCl1 = cl1();
        if (listCl1 != null && (!(listCl1 instanceof Collection) || !listCl1.isEmpty())) {
            for (Object obj : listCl1) {
                if ((obj instanceof C0XKX) && ((C0XKX) obj).LIZ == 12) {
                    return;
                }
            }
        }
        ql1(new ALambdaS163S1100000_38((FollowingRelationViewModel) this, des, (String) 12));
    }

    public void hl1(FollowingItemList resp) {
        Intrinsics.checkNotNullParameter(resp, "resp");
        C556160Lkp.LIZ.LJJJJJ();
        BasicUserService basicUserService = BasicUserService.LIZ;
        C19343010fB c19343010fB = SyncConfig.Companion;
        AFLambdaS396S0000000_38 aFLambdaS396S0000000_38 = AFLambdaS396S0000000_38.get$arr$(208);
        c19343010fB.getClass();
        basicUserService.LJ(C19343010fB.LIZ(aFLambdaS396S0000000_38), C0G0D.LIZ(resp.getItems()));
        pl1(new ALambdaS511S0200000_38(resp, (FollowingItemList) this, (FollowingRelationViewModel<C111L>) 57));
        NextLiveData<AbstractC851310XLa> nextLiveData = this.c;
        List<Object> listCl1 = cl1();
        if (listCl1 == null) {
            listCl1 = CollectionsKt__CollectionsKt.emptyList();
        }
        nextLiveData.setValue(new C194747111a(new C972630bJC(listCl1, resp.isHasMore(), false)));
    }

    public void il1(FollowingItemList resp) {
        Intrinsics.checkNotNullParameter(resp, "resp");
        C556160Lkp.LIZ.LJJJJJ();
        BasicUserService basicUserService = BasicUserService.LIZ;
        C19343010fB c19343010fB = SyncConfig.Companion;
        AFLambdaS396S0000000_38 aFLambdaS396S0000000_38 = AFLambdaS396S0000000_38.get$arr$(208);
        c19343010fB.getClass();
        basicUserService.LJ(C19343010fB.LIZ(aFLambdaS396S0000000_38), C0G0D.LIZ(resp.getItems()));
        pl1(new ALambdaS511S0200000_38(resp, (FollowingItemList) this, (FollowingRelationViewModel<C111L>) 57));
        NextLiveData<AbstractC851310XLa> nextLiveData = this.c;
        List<Object> listCl1 = cl1();
        if (listCl1 == null) {
            listCl1 = CollectionsKt__CollectionsKt.emptyList();
        }
        nextLiveData.setValue(new C194747111a(new C972630bJC(listCl1, resp.isHasMore(), true)));
        if (C1767106pG.LIZ(resp.getItems())) {
            C568710MCc.LIZ(1, "aweme_following_list_fetch_empty_log");
        }
    }

    public final void ll1(String des) {
        Intrinsics.checkNotNullParameter(des, "des");
        List<Object> listCl1 = cl1();
        if (listCl1 != null && (!(listCl1 instanceof Collection) || !listCl1.isEmpty())) {
            for (Object obj : listCl1) {
                if ((obj instanceof C0XKX) && ((C0XKX) obj).LIZ == 12) {
                    return;
                }
            }
        }
        List<Object> listCl12 = cl1();
        if (listCl12 != null && (!(listCl12 instanceof Collection) || !listCl12.isEmpty())) {
            for (Object obj2 : listCl12) {
                if ((obj2 instanceof C0XKX) && ((C0XKX) obj2).LIZ == 9) {
                    return;
                }
            }
        }
        ql1(new ALambdaS163S1100000_38((FollowingRelationViewModel) this, des, (String) 11));
    }

    public final void nl1(LifecycleOwner owner, Function0<Unit> observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        C19461310yG.LIZ(fl1(), owner, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.following.ui.viewmodel.FollowingRelationViewModel$observeFooterInserted$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C111L) obj).LIZ());
            }
        }, true, AFLambdaS451S0000000_38.get$arr$(5), new ALambdaS511S0200000_38(this, observer, (Function0<Unit>) 58));
    }

    public final void ol1(int i, int i2) {
        if (Intrinsics.areEqual(this.c.getValue(), C0XLZ.LIZ)) {
            return;
        }
        this.b = true;
        this.e = i2;
        this.g = C0G0B.LIZ(gl1(i, i2)).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 448), 84), new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 449), 84), new Action() { // from class: X.112B
            @Override // io.reactivex.functions.Action
            public final void run() {
            }
        }, new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 450), 84));
    }

    public final boolean Yk1(int i, int i2, boolean z) {
        String str;
        if (z) {
            if (i == 1) {
                if (i2 >= 15) {
                    return false;
                }
            } else if (i != 2 || i2 >= 5) {
                return false;
            }
            if (this.a.LIZJ) {
                str = "self_following_list";
            } else {
                str = "other_following_list";
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("following_list_type", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("following_list_enter_check_need_another_fetch", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.ui.viewmodel.FollowingRelationViewModel", "com.ss.android.ugc.aweme.following.ui.viewmodel.FollowingRelationViewModel", "checkNeedAnotherFetch", "(ZII)Z", "0");
            loadMore();
            return true;
        }
        return false;
    }
}
