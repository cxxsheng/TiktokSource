package com.ss.android.ugc.aweme.following.ui.viewmodel;

import X.AbstractC851310XLa;
import X.AnonymousClass1106;
import X.C01AY;
import X.C0G0B;
import X.C111L;
import X.C111O;
import X.C111Q;
import X.C1294110jfi;
import X.C1489270okU;
import X.C19343610fH;
import X.C19347810fx;
import X.C19461310yG;
import X.C19465710yy;
import X.C19469710zc;
import X.C194760111n;
import X.C194764111r;
import X.C194765111s;
import X.C194799113a;
import X.C3192015n;
import X.C412220FzF;
import X.C429301ey;
import Y.AConsumerS125S0100000_38;
import Y.AFunctionS470S0100000_38;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.keva.Keva;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.following.experiment.FollowingListFiltersExperiment;
import com.ss.android.ugc.aweme.following.group.FollowingGroupApi;
import com.ss.android.ugc.aweme.following.group.QueryFollowingGroupListResponse;
import com.ss.android.ugc.aweme.following.model.FollowingCleanResp;
import com.ss.android.ugc.aweme.following.model.FollowingItemList;
import com.ss.android.ugc.aweme.following.model.FollowingListFilter;
import com.ss.android.ugc.aweme.following.model.FollowingListFilterType;
import com.ss.android.ugc.aweme.following.model.FollowingListFiltersResp;
import com.ss.android.ugc.aweme.following.repository.FollowingCategoryApi;
import com.ss.android.ugc.aweme.following.repository.FollowingCleanApi;
import com.ss.android.ugc.aweme.following.repository.FollowingListFiltersApi;
import com.ss.android.ugc.aweme.following.repository.FollowingRelationRepository;
import com.ss.android.ugc.aweme.following.repository.RelationListPreLoadData;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.functions.Action;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.ALambdaS10S1010000_38;
import kotlin.jvm.internal.ALambdaS137S0101000_38;
import kotlin.jvm.internal.ALambdaS261S0300000_38;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.ALambdaS51S0001000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes33.dex */
public final class SelfFollowingRelationViewModel extends FollowingRelationViewModel<C194760111n> {
    public static final /* synthetic */ int D = 0;
    public final NextLiveData<List<FollowingListFilter>> A;
    public final MutableLiveData<Integer> B;
    public final NextLiveData<Integer> C;

    /* renamed from: m, reason: collision with root package name */
    public final NextLiveData<SelfFollowingRelationSearchState> f10248m;
    public long n;
    public SelfFollowingRelationSearchState o;
    public final int p;
    public int q;
    public int r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f10249t;
    public boolean u;
    public boolean v;
    public final NextLiveData<C194760111n> w;
    public final NextLiveData<FollowingCleanResp> x;
    public final NextLiveData<QueryFollowingGroupListResponse> y;
    public final NextLiveData<C111O> z;

    @Override // com.ss.android.ugc.aweme.following.ui.viewmodel.FollowingRelationViewModel
    public final NextLiveData<C194760111n> fl1() {
        return this.w;
    }

    @Override // com.ss.android.ugc.aweme.following.ui.viewmodel.FollowingRelationViewModel
    public final void Zk1() {
        pl1(AFLambdaS396S0000000_38.get$arr$(214));
    }

    public final String sl1() {
        if (TextUtils.isEmpty(this.a.LJ)) {
            return "";
        }
        return this.a.LJ;
    }

    @Override // com.ss.android.ugc.aweme.following.ui.viewmodel.FollowingRelationViewModel
    /* renamed from: ul1, reason: merged with bridge method [inline-methods] */
    public final C194760111n dl1() {
        C194760111n value = this.w.getValue();
        if (value == null) {
            return new C194760111n(0);
        }
        return value;
    }

    public final void zl1() {
        Companion.LIZ().doOnNext(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 463), 86)).subscribe();
    }

    public static final class Companion {
        public static Observable LIZ() {
            FollowingCleanApi.LIZ.getClass();
            Observable observableOnErrorReturn = C0G0B.LIZ(C412220FzF.LIZ().fetchFollowingCleanList(0, 20, 0, 0, 0)).onErrorReturn(new AFunctionS470S0100000_38(AFLambdaS396S0000000_38.get$arr$(212), 18));
            Intrinsics.checkNotNullExpressionValue(observableOnErrorReturn, "onErrorReturn(...)");
            return observableOnErrorReturn;
        }

        public static List LIZIZ(FollowingRelationRepository repo, String uid, String secUid, int i, int i2, String str, String insertUnreadUids, int i3, int i4) {
            int i5;
            Observable observableCreate;
            int i6 = i3;
            Intrinsics.checkNotNullParameter(repo, "repo");
            Intrinsics.checkNotNullParameter(uid, "uid");
            Intrinsics.checkNotNullParameter(secUid, "secUid");
            Intrinsics.checkNotNullParameter(insertUnreadUids, "insertUnreadUids");
            int iLIZIZ = C19343610fH.LIZIZ.LIZIZ().LIZIZ();
            int iLIZIZ2 = C1294110jfi.LIZIZ();
            FollowingListFilterType followingListFilterType = FollowingListFilterType.FollowTogether;
            if (i6 == followingListFilterType.getId()) {
                i5 = 1;
            } else {
                i5 = 0;
            }
            if (i6 == followingListFilterType.getId()) {
                i6 = 0;
            }
            Observable observableLIZ = C0G0B.LIZ(repo.LJJ(new C194799113a(uid, secUid, 0L, 0, i, iLIZIZ, iLIZIZ2, 0, i2, 0L, i5, str, insertUnreadUids, i6, 4096)));
            if (i4 == 1) {
                return CollectionsKt__CollectionsJVMKt.listOf(observableLIZ);
            }
            boolean z = C3192015n.LIZ;
            if (!z) {
                FollowingGroupApi.LIZ.getClass();
                observableCreate = C0G0B.LIZ(C1489270okU.LIZ().queryFollowingGroupList(0L, 20, 6, secUid, 1, 1, 0)).onErrorReturn(new AFunctionS470S0100000_38(AFLambdaS378S0000000_20.get$arr$(144), 18));
                Intrinsics.checkNotNullExpressionValue(observableCreate, "onErrorReturn(...)");
            } else {
                observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.0XLB
                    @Override // io.reactivex.ObservableOnSubscribe
                    public final void subscribe(ObservableEmitter<QueryFollowingGroupListResponse> it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        it.onNext(new QueryFollowingGroupListResponse(-1, "", new ArrayList(), new ArrayList(), 0, 0L, 0L, 0));
                    }
                });
                Intrinsics.checkNotNull(observableCreate);
            }
            List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(observableLIZ, observableCreate);
            if (!z) {
                listMutableListOf.add(LIZ());
                if (((Number) FollowingListFiltersExperiment.LIZ.getValue()).intValue() > 0) {
                    FollowingListFiltersApi.LIZ.getClass();
                    Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(FollowingListFiltersApi.class);
                    Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
                    Observable observableOnErrorReturn = C0G0B.LIZ(((FollowingListFiltersApi) objCreate).fetchFollowingListFilters(secUid)).onErrorReturn(new AFunctionS470S0100000_38(AFLambdaS396S0000000_38.get$arr$(213), 18));
                    Intrinsics.checkNotNullExpressionValue(observableOnErrorReturn, "onErrorReturn(...)");
                    listMutableListOf.add(observableOnErrorReturn);
                }
            }
            return listMutableListOf;
        }
    }

    public final void rl1() {
        List<Object> listCl1 = cl1();
        if (listCl1 == null) {
            listCl1 = new ArrayList<>();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listCl1) {
            if (obj instanceof AnonymousClass1106) {
                arrayList.add(obj);
            }
        }
        pl1(new ALambdaS511S0200000_38(this, (SelfFollowingRelationViewModel) arrayList, (List<Object>) 66));
    }

    @Override // com.ss.android.ugc.aweme.following.ui.viewmodel.FollowingRelationViewModel
    public final Observable<FollowingItemList> el1() {
        long j;
        int id;
        int i;
        C194760111n c194760111nDl1 = dl1();
        int i2 = this.r;
        long j2 = 0;
        if (i2 != 3 && i2 != 4) {
            j = c194760111nDl1.LJIILJJIL;
        } else {
            j = 0;
        }
        C194760111n c194760111nDl12 = dl1();
        int i3 = this.r;
        if (i3 != 1 && i3 != 4 && i3 != 6) {
            j2 = c194760111nDl12.LJIILL;
        }
        Integer value = this.B.getValue();
        if (value != null) {
            id = value.intValue();
        } else {
            id = FollowingListFilterType.Default.getId();
        }
        FollowingRelationRepository followingRelationRepository = this.f;
        C194765111s c194765111s = this.a;
        String str = c194765111s.LIZ;
        String str2 = c194765111s.LIZIZ;
        int i4 = dl1().LJIILIIL;
        int i5 = this.r;
        int iLIZIZ = C19343610fH.LIZIZ.LIZIZ().LIZIZ();
        int iLIZIZ2 = C1294110jfi.LIZIZ();
        int i6 = dl1().LJIIJ;
        int i7 = this.d;
        FollowingListFilterType followingListFilterType = FollowingListFilterType.FollowTogether;
        if (id == followingListFilterType.getId()) {
            i = 1;
        } else {
            i = 0;
        }
        String str3 = dl1().LJIL;
        if (id == followingListFilterType.getId()) {
            id = 0;
        }
        return followingRelationRepository.LJJ(new C194799113a(str, str2, j, i4, i5, iLIZIZ, iLIZIZ2, i6, i7, j2, i, str3, null, id, 20480));
    }

    public final void tl1() {
        int i = !TextUtils.isEmpty(this.a.LJ) ? 1 : 0;
        String curUserId = AccountProxyService.userService().getCurUserId();
        FollowingCategoryApi.LIZ.getClass();
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(FollowingCategoryApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        Intrinsics.checkNotNull(curUserId);
        Observable observableOnErrorReturn = C0G0B.LIZ(((FollowingCategoryApi) objCreate).fetchCategoryInfo(curUserId, i)).onErrorReturn(new AFunctionS470S0100000_38(AFLambdaS396S0000000_38.get$arr$(216), 18));
        Intrinsics.checkNotNullExpressionValue(observableOnErrorReturn, "onErrorReturn(...)");
        C0G0B.LIZ(observableOnErrorReturn).onErrorReturn(new AFunctionS470S0100000_38(AFLambdaS396S0000000_38.get$arr$(215), 18)).doOnNext(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 457), 86)).subscribe();
    }

    @Override // com.ss.android.ugc.aweme.following.ui.viewmodel.FollowingRelationViewModel
    public final void hl1(FollowingItemList resp) {
        Intrinsics.checkNotNullParameter(resp, "resp");
        super.hl1(resp);
        C19469710zc.LIZ(resp.getItems());
    }

    @Override // com.ss.android.ugc.aweme.following.ui.viewmodel.FollowingRelationViewModel
    public final void il1(FollowingItemList resp) {
        Intrinsics.checkNotNullParameter(resp, "resp");
        super.il1(resp);
        C19469710zc.LIZ(resp.getItems());
    }

    @Override // com.ss.android.ugc.aweme.following.ui.viewmodel.FollowingRelationViewModel
    public final void ql1(Function1<? super List<Object>, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        List<Object> listCl1 = cl1();
        if (listCl1 == null) {
            listCl1 = new ArrayList<>();
        }
        pl1(new ALambdaS261S0300000_38(this, (SelfFollowingRelationViewModel) listCl1, (List<? extends Object>) block, (Function1<? super List<Object>, Unit>) 17));
    }

    public final void Cl1(int i) {
        List<Object> listCl1 = cl1();
        if (listCl1 != null) {
            C111Q.LIZ(3);
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listCl1);
            if (i >= 0 && i <= CollectionsKt__CollectionsKt.getLastIndex(mutableList)) {
                mutableList.remove(i);
                pl1(new ALambdaS511S0200000_38(this, (SelfFollowingRelationViewModel) mutableList, (List<Object>) 68));
            }
        }
    }

    public final void xl1(FollowStatus followStatus) {
        C194760111n value;
        int i;
        int iLIZ;
        Intrinsics.checkNotNullParameter(followStatus, "followStatus");
        Integer value2 = this.B.getValue();
        int id = FollowingListFilterType.Default.getId();
        if (value2 != null && value2.intValue() == id && (value = this.w.getValue()) != null && i != (iLIZ = C19347810fx.LIZ((i = value.LJJII), followStatus))) {
            pl1(new ALambdaS51S0001000_38(iLIZ, 3));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelfFollowingRelationViewModel(C194765111s param) {
        int i;
        super(param);
        Intrinsics.checkNotNullParameter(param, "param");
        this.f10248m = new NextLiveData<>();
        boolean z = C3192015n.LIZ;
        if (!z) {
            i = 4;
        } else {
            i = 1;
        }
        this.p = i;
        Keva keva = C429301ey.LIZ;
        Object objLIZIZ = C429301ey.LIZIZ(Integer.valueOf(i), "following_order", true);
        Intrinsics.checkNotNull(objLIZIZ, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) objLIZIZ).intValue();
        this.q = iIntValue;
        this.r = -1;
        this.s = z ? 1 : iIntValue;
        this.w = new NextLiveData<>();
        this.x = new NextLiveData<>();
        this.y = new NextLiveData<>();
        this.z = new NextLiveData<>();
        this.A = new NextLiveData<>();
        this.B = new MutableLiveData<>(Integer.valueOf(FollowingListFilterType.Default.getId()));
        this.C = new NextLiveData<>();
    }

    public final void Bl1(int i) {
        if (SettingsManager.getInstance().getBooleanValue("fix_following_list_search", false)) {
            SelfFollowingRelationSearchState selfFollowingRelationSearchState = this.o;
            if (selfFollowingRelationSearchState != null && selfFollowingRelationSearchState.getSearchState() == i) {
                return;
            }
        } else {
            SelfFollowingRelationSearchState value = this.f10248m.getValue();
            if (value != null && value.getSearchState() == i) {
                return;
            }
        }
        long j = this.n + 1;
        this.n = j;
        this.o = new SelfFollowingRelationSearchState(i, j);
        ALambdaS137S0101000_38 aLambdaS137S0101000_38 = new ALambdaS137S0101000_38(i, this, 6);
        SelfFollowingRelationSearchState value2 = this.f10248m.getValue();
        if (value2 == null) {
            value2 = new SelfFollowingRelationSearchState(0, 0L);
        }
        this.f10248m.postValue(aLambdaS137S0101000_38.invoke(value2));
    }

    public final FollowingItemList yl1(Object[] objArr) {
        FollowingCleanResp followingCleanResp;
        Object obj;
        FollowingItemList followingItemList;
        Object obj2;
        QueryFollowingGroupListResponse queryFollowingGroupListResponse;
        Object obj3;
        FollowingListFiltersResp followingListFiltersResp;
        List<User> items;
        User user;
        List<FollowingListFilter> listLJJLIIIJLJLI;
        Object obj4;
        int length = objArr.length;
        boolean z = false;
        int i = 0;
        while (true) {
            followingCleanResp = null;
            if (i < length) {
                obj = objArr[i];
                if (obj instanceof FollowingItemList) {
                    break;
                }
                i++;
            } else {
                obj = null;
                break;
            }
        }
        if (obj instanceof FollowingItemList) {
            followingItemList = (FollowingItemList) obj;
        } else {
            followingItemList = null;
        }
        int length2 = objArr.length;
        int i2 = 0;
        while (true) {
            if (i2 < length2) {
                obj2 = objArr[i2];
                if (obj2 instanceof QueryFollowingGroupListResponse) {
                    break;
                }
                i2++;
            } else {
                obj2 = null;
                break;
            }
        }
        if (obj2 instanceof QueryFollowingGroupListResponse) {
            queryFollowingGroupListResponse = (QueryFollowingGroupListResponse) obj2;
        } else {
            queryFollowingGroupListResponse = null;
        }
        int length3 = objArr.length;
        int i3 = 0;
        while (true) {
            if (i3 < length3) {
                obj3 = objArr[i3];
                if (obj3 instanceof FollowingListFiltersResp) {
                    break;
                }
                i3++;
            } else {
                obj3 = null;
                break;
            }
        }
        if (obj3 instanceof FollowingListFiltersResp) {
            followingListFiltersResp = (FollowingListFiltersResp) obj3;
        } else {
            followingListFiltersResp = null;
        }
        if (!C3192015n.LIZ) {
            int length4 = objArr.length;
            int i4 = 0;
            while (true) {
                if (i4 < length4) {
                    obj4 = objArr[i4];
                    if (obj4 instanceof FollowingCleanResp) {
                        break;
                    }
                    i4++;
                } else {
                    obj4 = null;
                    break;
                }
            }
            if (obj4 instanceof FollowingCleanResp) {
                followingCleanResp = (FollowingCleanResp) obj4;
            }
            this.v = true;
            this.x.postValue(followingCleanResp);
            C111Q.LJFF(followingCleanResp);
        }
        this.y.postValue(queryFollowingGroupListResponse);
        C111Q.LJII(queryFollowingGroupListResponse);
        if (this.A.getValue() == null) {
            ArrayList arrayList = new ArrayList();
            if (followingListFiltersResp != null && (listLJJLIIIJLJLI = followingListFiltersResp.LJJLIIIJLJLI()) != null) {
                Iterator<T> it = listLJJLIIIJLJLI.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next());
                }
            }
            FollowingListFilter followingListFilter = new FollowingListFilter("全部", FollowingListFilterType.Default.getId(), true, 0L);
            if (!arrayList.isEmpty()) {
                arrayList.add(0, followingListFilter);
            }
            this.A.postValue(arrayList);
        }
        if (C19465710yy.LIZ()) {
            C111Q.LJ(followingItemList, true);
            C111Q.LJI(followingItemList);
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.111c
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C111Q.LJIIIIZZ();
                }
            });
            if (followingItemList != null && (items = followingItemList.getItems()) != null && (user = (User) CollectionsKt___CollectionsKt.firstOrNull((List) items)) != null && user.isCache) {
                z = true;
            }
            C111Q.LJIIIIZZ = z;
            CrashlyticsWrapper.log("FollowingListCache", "getRefreshOb use network isUsingCache = " + C111Q.LJIIIIZZ);
        }
        return followingItemList;
    }

    public final void Al1(String hotsoonText, boolean z) {
        Intrinsics.checkNotNullParameter(hotsoonText, "hotsoonText");
        pl1(new ALambdaS10S1010000_38(z, hotsoonText, 0));
    }

    public final void vl1(LifecycleOwner owner, Function0<Unit> observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        C19461310yG.LIZJ(this.w, owner, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.following.ui.viewmodel.SelfFollowingRelationViewModel$observeListOrderChanged$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C194760111n) obj).LJJIFFI);
            }
        }, new ALambdaS511S0200000_38(this, (SelfFollowingRelationViewModel) observer, (Function0<Unit>) 67));
    }

    public final void wl1(LifecycleOwner owner, final Function1<? super Integer, Unit> observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        C19461310yG.LIZJ(this.w, owner, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.following.ui.viewmodel.SelfFollowingRelationViewModel$observeTotalChanged$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C194760111n) obj).LJJII);
            }
        }, new Function1<Integer, Unit>() { // from class: com.ss.android.ugc.aweme.following.ui.viewmodel.SelfFollowingRelationViewModel$observeTotalChanged$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                observer.invoke(Integer.valueOf(num.intValue()));
                return Unit.INSTANCE;
            }
        });
    }

    public final void Dl1(int i, int i2) {
        if (cl1() == null || i == i2) {
            return;
        }
        List<Object> listCl1 = cl1();
        Intrinsics.checkNotNull(listCl1);
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listCl1);
        mutableList.add(i2, mutableList.remove(i));
        C111Q.LIZ(5);
        pl1(new ALambdaS511S0200000_38(this, (SelfFollowingRelationViewModel) mutableList, (List<Object>) 69));
    }

    @Override // com.ss.android.ugc.aweme.following.ui.viewmodel.FollowingRelationViewModel
    public final Observable<FollowingItemList> gl1(int i, int i2) {
        FollowingCleanResp followingCleanRespLIZIZ;
        int id;
        AbstractC851310XLa abstractC851310XLa = RelationListPreLoadData.LIZ;
        boolean z = C01AY.LIZ;
        if ((!z || !RelationListPreLoadData.LIZLLL) && i2 == 0 && C19465710yy.LIZ() && this.s == this.r) {
            ArrayList arrayList = new ArrayList();
            FollowingItemList followingItemListLIZJ = C111Q.LIZJ();
            if (followingItemListLIZJ != null) {
                Observable observableJust = Observable.just(followingItemListLIZJ);
                Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
                arrayList.add(observableJust);
            }
            QueryFollowingGroupListResponse queryFollowingGroupListResponseLIZLLL = C111Q.LIZLLL();
            if (queryFollowingGroupListResponseLIZLLL != null) {
                Observable observableJust2 = Observable.just(queryFollowingGroupListResponseLIZLLL);
                Intrinsics.checkNotNullExpressionValue(observableJust2, "just(...)");
                arrayList.add(observableJust2);
            }
            if (!C3192015n.LIZ && (followingCleanRespLIZIZ = C111Q.LIZIZ()) != null) {
                Observable observableJust3 = Observable.just(followingCleanRespLIZIZ);
                Intrinsics.checkNotNullExpressionValue(observableJust3, "just(...)");
                arrayList.add(observableJust3);
            }
            Observable observableZip = Observable.zip(arrayList, new AFunctionS470S0100000_38(new ALambdaS922S0100000_38(this, 458), 18));
            Intrinsics.checkNotNullExpressionValue(observableZip, "zip(...)");
            C0G0B.LIZ(observableZip).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 459), 86), new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 460), 86), new Action() { // from class: X.112E
                @Override // io.reactivex.functions.Action
                public final void run() {
                }
            }, new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 461), 86));
        }
        if (i == 0) {
            boolean z2 = RelationListPreLoadData.LJ;
            RelationListPreLoadData.LJ = false;
            if (z && z2 && i2 == 0) {
                Observable map = RelationListPreLoadData.LJFF.map(new AFunctionS470S0100000_38(new ALambdaS922S0100000_38(this, 462), 18));
                Intrinsics.checkNotNull(map);
                return map;
            }
        }
        FollowingRelationRepository followingRelationRepository = this.f;
        C194765111s c194765111s = this.a;
        String str = c194765111s.LIZ;
        String str2 = c194765111s.LIZIZ;
        int i3 = this.r;
        int i4 = this.d;
        String str3 = dl1().LJIL;
        String strSl1 = sl1();
        Integer value = this.B.getValue();
        if (value != null) {
            id = value.intValue();
        } else {
            id = FollowingListFilterType.Default.getId();
        }
        Observable<FollowingItemList> observableZip2 = Observable.zip(Companion.LIZIZ(followingRelationRepository, str, str2, i3, i4, str3, strSl1, id, i2), new AFunctionS470S0100000_38(new ALambdaS137S0101000_38(i2, this, 5), 18));
        Intrinsics.checkNotNull(observableZip2);
        return observableZip2;
    }

    @Override // com.ss.android.ugc.aweme.following.ui.viewmodel.FollowingRelationViewModel
    public final C111L bl1(List list, FollowingItemList resp, boolean z) {
        boolean z2;
        String strLJJLIIIJLJLI;
        int i;
        int size;
        int total;
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(resp, "resp");
        C194760111n c194760111nDl1 = dl1();
        if (!c194760111nDl1.LJIIIIZZ && !resp.LJJLL()) {
            z2 = false;
        } else {
            z2 = true;
        }
        int iLJJLJLI = resp.LJJLJLI();
        String strLJJLIIIJLJLI2 = resp.LJJLIIIJLJLI();
        if (strLJJLIIIJLJLI2 != null && strLJJLIIIJLJLI2.length() != 0) {
            strLJJLIIIJLJLI = resp.LJJLIIIJLJLI();
            if (strLJJLIIIJLJLI == null) {
                strLJJLIIIJLJLI = "";
            }
        } else {
            strLJJLIIIJLJLI = c194760111nDl1.LJIIJJI;
        }
        boolean zIsHasMore = resp.isHasMore();
        boolean z3 = resp.o;
        boolean z4 = resp.n;
        int offset = resp.getOffset();
        long minTime = resp.getMinTime();
        long maxTime = resp.getMaxTime();
        boolean zLJJLIIJ = resp.LJJLIIJ();
        if (z) {
            i = 1;
        } else {
            i = dl1().LJIIZILJ + 1;
        }
        List<User> items = resp.getItems();
        if (items != null) {
            size = items.size();
        } else {
            size = 0;
        }
        LogPbBean logPbBean = resp.getLogPbBean();
        C194764111r c194764111r = new C194764111r(list, !z, 4);
        if (z) {
            total = resp.getTotal();
        } else {
            total = c194760111nDl1.LJJII;
        }
        return C194760111n.LJIIIIZZ(c194760111nDl1, z2, iLJJLJLI, strLJJLIIIJLJLI, zIsHasMore, offset, minTime, maxTime, zLJJLIIJ, i, size, logPbBean, c194764111r, 0, resp.LJJLJ(), z3, z4, 0, total, resp.LJJLIIIJLLLLLLLZ(), 1712130);
    }
}
