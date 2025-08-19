package com.ss.android.ugc.aweme.closefriends;

import X.C03WC;
import X.C102H;
import X.C103Y;
import X.C112Y;
import X.C113C;
import X.C113D;
import X.C113G;
import X.C194774112b;
import X.InterfaceC19383210lf;
import Y.AConsumerS125S0100000_38;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.closefriends.api.CloseFriendsRepo;
import com.ss.android.ugc.aweme.closefriends.api.ReverseCloseFriendsApi;
import com.ss.android.ugc.aweme.closefriends.exp.CloseFriendsPanelMigrateUCExperiments;
import com.ss.android.ugc.aweme.friends.adapter.FriendList;
import com.ss.android.ugc.aweme.friends.viewmodel.RawFamiliarFriendsViewModel;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS105S0110000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class CloseFriendsManageViewModel extends ViewModel implements InterfaceC19383210lf {
    public static final C113C n = C113C.a;
    public final int a;
    public final RawFamiliarFriendsViewModel b;
    public final C113G c;
    public final MediatorLiveData<C113D> d;
    public final Map<String, Boolean> e;
    public final List<String> f;
    public boolean g;
    public final MutableLiveData<Integer> h;
    public C113D i;
    public final CompositeDisposable j;
    public final C102H k;
    public final C112Y l;

    /* renamed from: m, reason: collision with root package name */
    public C194774112b f8910m;

    @Override // X.InterfaceC19383210lf
    public final MutableLiveData<Integer> GP0() {
        return this.h;
    }

    @Override // X.InterfaceC19383210lf
    public final Map<String, Boolean> XX() {
        return this.e;
    }

    @Override // X.InterfaceC19383210lf
    public final int Zb1() {
        return this.a;
    }

    @Override // X.InterfaceC19383210lf
    public final MediatorLiveData<C113D> q31() {
        return this.d;
    }

    @Override // X.InterfaceC19383210lf
    public final List<String> rj0() {
        return this.f;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.j.dispose();
    }

    @Override // X.InterfaceC19383210lf
    public final String LLLZZIL() {
        String str;
        C113G c113g = this.c;
        if (c113g != null && (str = c113g.LIZ) != null && str.length() > 0) {
            return str;
        }
        return "close_friends_moment_popup";
    }

    public final void Zk1() {
        Lazy lazy = CloseFriendsRepo.LIZ;
        C03WC.LIZ(((ReverseCloseFriendsApi) CloseFriendsRepo.LIZ.getValue()).getReverseCloseFriends(0, 0, 0).subscribeOn(Schedulers.io()).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 156), 24), new AConsumerS125S0100000_38((Function1) AFLambdaS356S0000000_4.get$arr$(196), 24)), this.j);
    }

    public final void Yk1() {
        if (((Boolean) CloseFriendsPanelMigrateUCExperiments.LIZ.getValue()).booleanValue() || !this.f8910m.getHasMore().getValue()) {
            return;
        }
        C03WC.LIZ(this.b.il1(Integer.valueOf(this.i.LIZ.size())).doOnNext(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 151), 24)).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 152), 24), new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 153), 24), new Action() { // from class: X.113F
            @Override // io.reactivex.functions.Action
            public final void run() {
            }
        }, new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 154), 24)), this.j);
    }

    public final void bl1(C113D c113d) {
        this.i = c113d;
        CloseFriendsManageViewModelKt.LJFF(this.d, c113d);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x018a  */
    @Override // X.InterfaceC19383210lf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void qp(int r10) {
        /*
            Method dump skipped, instructions count: 499
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.closefriends.CloseFriendsManageViewModel.qp(int):void");
    }

    public final void al1(List<? extends FriendList> list, boolean z) {
        boolean z2;
        C102H c102h = this.k;
        ALambdaS105S0110000_38 aLambdaS105S0110000_38 = new ALambdaS105S0110000_38(this, z, 0);
        c102h.getClass();
        if (c102h.LIZIZ && c102h.LIZ) {
            if (!c102h.LIZLLL && z) {
                z2 = false;
            } else {
                z2 = true;
            }
            c102h.LIZLLL = z2;
            ((ArrayList) c102h.LJFF).clear();
            if (list != null) {
                ((ArrayList) c102h.LJFF).addAll(list);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("notifyFriendsRefreshSuccess, hasMore=");
            sb.append(z);
            C103Y.LIZ(StringBuilderCache.release(sb));
            if (z) {
                if (list == null) {
                    list = CollectionsKt__CollectionsKt.emptyList();
                }
            } else {
                if (list == null) {
                    list = CollectionsKt__CollectionsKt.emptyList();
                }
                list = c102h.LIZ(list, c102h.LJ);
            }
            aLambdaS105S0110000_38.invoke(list);
            return;
        }
        if (list == null) {
            list = CollectionsKt__CollectionsKt.emptyList();
        }
        aLambdaS105S0110000_38.invoke(list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CloseFriendsManageViewModel(int i, RawFamiliarFriendsViewModel familiarFriendsVM, C113G c113g) {
        Intrinsics.checkNotNullParameter(familiarFriendsVM, "familiarFriendsVM");
        this.a = i;
        this.b = familiarFriendsVM;
        this.c = c113g;
        this.d = new MediatorLiveData<>();
        this.e = new LinkedHashMap();
        this.f = new ArrayList();
        this.h = new MutableLiveData<>(-1);
        this.i = new C113D(0);
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.j = compositeDisposable;
        this.k = new C102H();
        this.l = new C112Y();
        this.f8910m = new C194774112b(false, null == true ? 1 : 0, null == true ? 1 : 0, null == true ? 1 : 0, null, 0L, null == true ? 1 : 0, null == true ? 1 : 0, null == true ? 1 : 0, null == true ? 1 : 0, 1023);
        C03WC.LIZ(CloseFriendsDataService.INSTANCE.LIZJ(null, new ALambdaS922S0100000_38(this, 157)), compositeDisposable);
    }
}
