package com.ss.android.ugc.aweme.shortvideo.exclude;

import X.C0G5C;
import X.C0G5E;
import X.C0G5F;
import X.C0G5G;
import X.C0G5H;
import X.C0G5I;
import X.C0G5J;
import X.C0G5P;
import X.C0G5R;
import Y.AConsumerS97S0100000_9;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.shortvideo.api.ExcludeUserResponse;
import com.ss.android.ugc.aweme.shortvideo.api.PublishPermissionApi;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS179S1200000_9;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS534S0200000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS946S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class ExcludeListViewModel extends ListViewModel<Object> {
    public int k;
    public final List<User> e = new ArrayList();
    public final List<User> f = new ArrayList();
    public final List<User> g = new ArrayList();
    public final List<User> h = new ArrayList();
    public final List<User> i = new ArrayList();
    public final List<Object> j = new ArrayList();
    public boolean l = true;

    /* renamed from: m, reason: collision with root package name */
    public boolean f12470m = true;
    public final C0G5E n = new C0G5E();
    public final C0G5C o = new C0G5C();
    public final C0G5I p = new C0G5I();
    public final C0G5J q = new C0G5J();
    public final Lazy r = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(574));
    public final Lazy s = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(572));

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f12471t = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(573));
    public final Lazy u = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(571));

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        this.n.LIZJ.clear();
        this.o.LJFF.dispose();
        this.p.LJI.dispose();
        this.q.LJI.dispose();
    }

    public final void loadMore(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        this.q.LIZIZ(dl1(this, new ALambdaS946S0100000_9(this, 44)));
                        return;
                    }
                    return;
                }
                this.p.LIZIZ(dl1(this, new ALambdaS946S0100000_9(this, 42)));
                return;
            }
            this.o.LIZIZ(dl1(this, new ALambdaS946S0100000_9(this, 46)));
            return;
        }
        int i2 = this.k;
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    return;
                }
                if (this.l) {
                    ((ArrayList) this.j).addAll(this.q.LJFF);
                    this.l = false;
                }
                this.q.LIZIZ(dl1(this, new ALambdaS946S0100000_9(this, 45)));
                return;
            }
            if (this.l) {
                ((ArrayList) this.j).addAll(this.p.LJFF);
                this.l = false;
            }
            this.p.LIZIZ(dl1(this, new ALambdaS946S0100000_9(this, 43)));
            return;
        }
        if (this.l) {
            ((ArrayList) this.j).addAll(this.o.LJ);
            this.l = false;
        }
        this.o.LIZIZ(dl1(this, new ALambdaS946S0100000_9(this, 47)));
    }

    public static C0G5F dl1(ExcludeListViewModel excludeListViewModel, Function2 function2) {
        excludeListViewModel.getClass();
        return C0G5R.LIZ(new ALambdaS534S0200000_9((Function0) null, (Function0<Unit>) excludeListViewModel, (ExcludeListViewModel) 29), new ALambdaS482S0200000_9((Function1) null, (Function1<? super Throwable, Unit>) excludeListViewModel, (ExcludeListViewModel) 96), function2);
    }

    public static C0G5F fl1(ExcludeListViewModel excludeListViewModel, Function2 function2) {
        excludeListViewModel.getClass();
        return C0G5R.LIZ(new ALambdaS534S0200000_9((Function0) null, (Function0<Unit>) excludeListViewModel, (ExcludeListViewModel) 30), new ALambdaS482S0200000_9((Function1) null, (Function1<? super Throwable, Unit>) excludeListViewModel, (ExcludeListViewModel) 97), function2);
    }

    public final void el1(int i, String str, List<? extends User> list) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        C0G5J c0g5j = this.q;
                        C0G5F c0g5fFl1 = fl1(this, new ALambdaS946S0100000_9(this, 49));
                        if (!CollectionUtils.isEmpty(c0g5j.LJFF)) {
                            c0g5fFl1.LIZ(c0g5j.LJFF, c0g5j.LIZLLL);
                            return;
                        } else if (!c0g5j.LJ) {
                            C0G5J.LIZ(c0g5j, 0, c0g5fFl1, null, 4);
                            return;
                        } else {
                            c0g5fFl1.LIZ(null, c0g5j.LIZLLL);
                            return;
                        }
                    }
                    return;
                }
                C0G5I c0g5i = this.p;
                C0G5F c0g5fFl12 = fl1(this, new ALambdaS946S0100000_9(this, 48));
                if (!CollectionUtils.isEmpty(c0g5i.LJFF)) {
                    c0g5fFl12.LIZ(c0g5i.LJFF, c0g5i.LIZLLL);
                    return;
                } else if (!c0g5i.LJ) {
                    C0G5I.LIZ(c0g5i, 0, c0g5fFl12, null, 4);
                    return;
                } else {
                    c0g5fFl12.LIZ(null, c0g5i.LIZLLL);
                    return;
                }
            }
            C0G5C c0g5c = this.o;
            C0G5F c0g5fFl13 = fl1(this, new ALambdaS946S0100000_9(this, 50));
            if (!CollectionUtils.isEmpty(c0g5c.LJ)) {
                c0g5fFl13.LIZ(c0g5c.LJ, c0g5c.LIZIZ);
                return;
            } else if (!c0g5c.LIZLLL) {
                C0G5C.LIZ(c0g5c, 0, c0g5fFl13, null, 4);
                return;
            } else {
                c0g5fFl13.LIZ(null, c0g5c.LIZIZ);
                return;
            }
        }
        if (!CollectionUtils.isEmpty(this.j)) {
            cl1(this.j, this.f12470m);
            return;
        }
        ((ArrayList) this.j).clear();
        C0G5E c0g5e = this.n;
        C0G5F c0g5fFl14 = fl1(this, new ALambdaS179S1200000_9(this, (ExcludeListViewModel) list, (List<? extends User>) str, (String) 2));
        if (!CollectionUtils.isEmpty(c0g5e.LIZ)) {
            c0g5fFl14.LIZ(c0g5e.LIZ, false);
            return;
        }
        boolean z = c0g5e.LIZIZ;
        if (!z) {
            C0G5G.LIZIZ(0, c0g5fFl14, null);
            PublishPermissionApi.LIZ.getClass();
            Observable<ExcludeUserResponse> observableObserveOn = C0G5P.LIZ().getExcludeUserList(0, str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
            Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
            c0g5e.LIZJ.add(observableObserveOn.subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS482S0200000_9((C0G5H) c0g5fFl14, (C0G5H<User>) c0g5e, (C0G5E) 98), 54), new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(c0g5fFl14, (C0G5H<User>) 527), 54)));
            return;
        }
        c0g5fFl14.LIZ(null, z);
    }
}
