package com.ss.android.ugc.aweme.following.group.viewModel;

import X.AbstractC851310XLa;
import X.C01OM;
import X.C0G0B;
import X.C0XLI;
import X.C0XLP;
import X.C0XLX;
import X.C1489270okU;
import X.C407870FsE;
import X.C776040UPn;
import Y.AComparatorS803S0100000_20;
import Y.AConsumerS107S0100000_20;
import android.text.TextUtils;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.following.group.FollowingGroupApi;
import com.ss.android.ugc.aweme.following.group.viewModel.FollowingGroupSelectViewModel;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.BiFunction;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS421S0000000_8;
import kotlin.jvm.internal.ALambdaS35S0001000_20;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class FollowingGroupSelectViewModel extends ViewModel {
    public C0XLI n;
    public Disposable p;
    public final NextLiveData<C776040UPn> a = new NextLiveData<>();
    public final NextLiveData<AbstractC851310XLa> b = new NextLiveData<>();
    public final NextLiveData<AbstractC851310XLa> c = new NextLiveData<>();
    public final NextLiveData<AbstractC851310XLa> d = new NextLiveData<>();
    public final NextLiveData<AbstractC851310XLa> e = new NextLiveData<>();
    public final NextLiveData<AbstractC851310XLa> f = new NextLiveData<>();
    public final C407870FsE g = new C407870FsE(null);
    public List<? extends IMUser> h = CollectionsKt__CollectionsKt.emptyList();
    public final List<String> i = new ArrayList();
    public final List<Integer> j = new ArrayList();
    public Set<String> k = new LinkedHashSet();
    public long l = -1;

    /* renamed from: m, reason: collision with root package name */
    public String f10218m = "";
    public String o = "全部";

    public final void refresh() {
        Observable observableSubscribeOn = Observable.create(new ObservableOnSubscribe() { // from class: X.0Erp
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<List<IMUser>> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                emitter.onNext(IMProxy.get().getContactService().LJIILIIL("FollowingGroupSelectViewModel-refresh"));
            }
        }).subscribeOn(Schedulers.io());
        long j = this.l;
        FollowingGroupApi.LIZ.getClass();
        this.p = Observable.zip(C0G0B.LIZ(C1489270okU.LIZ().queryFollowingGroupUserIds(j)), observableSubscribeOn, new BiFunction() { // from class: X.0XLM
            @Override // io.reactivex.functions.BiFunction
            public final Object apply(Object obj, Object obj2) {
                C01OM rep = (C01OM) obj;
                List userList = (List) obj2;
                Intrinsics.checkNotNullParameter(rep, "rep");
                Intrinsics.checkNotNullParameter(userList, "userList");
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : userList) {
                    IMUser iMUser = (IMUser) obj3;
                    if (!TextUtils.equals(iMUser.getUid(), AccountProxyService.userService().getCurUserId()) && iMUser.getFollowStatus() != 4) {
                        arrayList.add(obj3);
                    }
                }
                List<IMUser> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
                this.LIZ.Zk1(mutableList);
                FollowingGroupSelectViewModel followingGroupSelectViewModel = this.LIZ;
                followingGroupSelectViewModel.getClass();
                Intrinsics.checkNotNullParameter(mutableList, "<set-?>");
                followingGroupSelectViewModel.h = mutableList;
                FollowingGroupSelectViewModel followingGroupSelectViewModel2 = this.LIZ;
                Set<String> mutableSet = CollectionsKt___CollectionsKt.toMutableSet(C0G0D.LIZ(rep.LIZ()));
                followingGroupSelectViewModel2.getClass();
                Intrinsics.checkNotNullParameter(mutableSet, "<set-?>");
                followingGroupSelectViewModel2.k = mutableSet;
                return mutableList;
            }
        }).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS107S0100000_20((Function1) new ALambdaS904S0100000_20(this, 194), 31), new AConsumerS107S0100000_20((Function1) new ALambdaS904S0100000_20(this, 195), 31), new Action() { // from class: X.0XLO
            @Override // io.reactivex.functions.Action
            public final void run() {
            }
        }, new AConsumerS107S0100000_20((Function1) new ALambdaS904S0100000_20(this, 196), 31));
    }

    public final void al1(int i) {
        C776040UPn value = this.a.getValue();
        if (value != null && value.LIZ == i) {
            return;
        }
        ALambdaS35S0001000_20 aLambdaS35S0001000_20 = new ALambdaS35S0001000_20(i, 2);
        C776040UPn value2 = this.a.getValue();
        if (value2 == null) {
            value2 = new C776040UPn(0);
        }
        this.a.postValue(aLambdaS35S0001000_20.invoke(value2));
    }

    public final void Zk1(List<IMUser> list) {
        ((ArrayList) this.i).clear();
        ((ArrayList) this.j).clear();
        int size = list.size();
        CollectionsKt__MutableCollectionsJVMKt.sortWith(list, new AComparatorS803S0100000_20(AFLambdaS421S0000000_8.get$arr$(86), 0));
        String str = null;
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            String initialLetter = list.get(i2).getInitialLetter();
            if (!TextUtils.isEmpty(initialLetter)) {
                if (str != null && !TextUtils.equals(initialLetter, str)) {
                    ((ArrayList) this.i).add(str);
                    ((ArrayList) this.j).add(Integer.valueOf(i));
                    i = 1;
                } else {
                    i++;
                }
                if (i2 == list.size() - 1) {
                    List<String> list2 = this.i;
                    Intrinsics.checkNotNull(initialLetter);
                    ((ArrayList) list2).add(initialLetter);
                    ((ArrayList) this.j).add(Integer.valueOf(i));
                }
                str = initialLetter;
            }
        }
    }

    public final void Yk1(final int i, final long j) {
        List<IMUser> list = this.g.LIZ.get(i).LIZIZ;
        if (list != null) {
            Zk1(list);
            NextLiveData<AbstractC851310XLa> nextLiveData = this.d;
            List<IMUser> list2 = this.g.LIZ.get(i).LIZIZ;
            Intrinsics.checkNotNull(list2, "null cannot be cast to non-null type kotlin.collections.List<com.ss.android.ugc.aweme.im.service.model.IMUser>");
            nextLiveData.setValue(new C0XLX(new C0XLP(null, list2, false, false, 13)));
            return;
        }
        FollowingGroupApi.LIZ.getClass();
        Single.fromObservable(C1489270okU.LIZ().queryFollowingGroupUserIds(j)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<C01OM>() { // from class: X.0XLL
            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
                this.a.d.setValue(C0XLZ.LIZ);
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                FollowingGroupSelectViewModel followingGroupSelectViewModel = this.a;
                followingGroupSelectViewModel.n = new C0XLI(null, i, j, 1);
                followingGroupSelectViewModel.d.setValue(new C0XLY(e));
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(C01OM c01om) {
                C01OM t2 = c01om;
                Intrinsics.checkNotNullParameter(t2, "t");
                List<? extends IMUser> list3 = this.a.h;
                ArrayList arrayList = new ArrayList();
                for (Object obj : list3) {
                    if (CollectionsKt___CollectionsKt.contains(C0G0D.LIZ(t2.LIZ()), ((IMUser) obj).getUid())) {
                        arrayList.add(obj);
                    }
                }
                this.a.g.LIZ.get(i).LIZIZ = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
                FollowingGroupSelectViewModel followingGroupSelectViewModel = this.a;
                List<IMUser> list4 = followingGroupSelectViewModel.g.LIZ.get(i).LIZIZ;
                Intrinsics.checkNotNull(list4);
                followingGroupSelectViewModel.Zk1(list4);
                FollowingGroupSelectViewModel followingGroupSelectViewModel2 = this.a;
                NextLiveData<AbstractC851310XLa> nextLiveData2 = followingGroupSelectViewModel2.d;
                List<IMUser> list5 = followingGroupSelectViewModel2.g.LIZ.get(i).LIZIZ;
                Intrinsics.checkNotNull(list5, "null cannot be cast to non-null type kotlin.collections.List<com.ss.android.ugc.aweme.im.service.model.IMUser>");
                nextLiveData2.setValue(new C0XLX(new C0XLP(null, list5, false, false, 13)));
            }
        });
    }
}
