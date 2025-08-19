package com.ss.android.ugc.aweme.following.ui.viewmodel;

import X.AnonymousClass1106;
import X.AnonymousClass1110;
import X.C01AY;
import X.C0G0B;
import X.C0G0D;
import X.C0XLZ;
import X.C111J;
import X.C1294110jfi;
import X.C1352590lC2;
import X.C19343610fH;
import X.C19353510gs;
import X.C19461310yG;
import X.C194761111o;
import X.C194764111r;
import X.C194765111s;
import X.C194767111u;
import X.C194801113c;
import X.C411090FxQ;
import X.C964380b5t;
import Y.ACallableS29S0110000_38;
import Y.AConsumerS125S0100000_38;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.following.experiment.FollowerListReplaceRemoveWithMoreAB;
import com.ss.android.ugc.aweme.following.model.FollowerItemList;
import com.ss.android.ugc.aweme.following.repository.FollowerGroupApi;
import com.ss.android.ugc.aweme.following.repository.FollowerRelationRepository;
import com.ss.android.ugc.aweme.following.repository.RelationListPreLoadData;
import com.ss.android.ugc.aweme.framework.services.LocalBasicUserService;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.framework.storage.util.SceneType;
import com.ss.android.ugc.aweme.hotsoon.core.api.IAwemeHotsoonService;
import com.ss.android.ugc.aweme.hotsoon.core.api.follow.HtsFollowRelationItemList;
import com.ss.android.ugc.aweme.profile.model.User;
import io.reactivex.Observable;
import io.reactivex.functions.Action;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.ALambdaS137S0101000_38;
import kotlin.jvm.internal.ALambdaS261S0300000_38;
import kotlin.jvm.internal.ALambdaS45S0010000_38;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.ALambdaS51S0001000_38;
import kotlin.jvm.internal.ALambdaS55S1000000_4;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes33.dex */
public final class SelfFollowerRelationViewModel extends FollowerRelationViewModel<C194761111o> {
    public static final /* synthetic */ int v = 0;
    public final NextLiveData<C194761111o> n;
    public final Map<Integer, String> o;
    public final NextLiveData<SelfFollowerRelationSearchState> p;
    public List<? extends User> q;
    public final List<String> r;
    public Integer s;

    /* renamed from: t, reason: collision with root package name */
    public final NextLiveData<Integer> f10247t;
    public final MutableLiveData<Integer> u;

    @Override // com.ss.android.ugc.aweme.following.ui.viewmodel.FollowerRelationViewModel
    public final NextLiveData<C194761111o> hl1() {
        return this.n;
    }

    @Override // com.ss.android.ugc.aweme.following.ui.viewmodel.FollowerRelationViewModel
    public final void Zk1() {
        pl1(AFLambdaS396S0000000_38.get$arr$(211));
    }

    @Override // com.ss.android.ugc.aweme.following.ui.viewmodel.FollowerRelationViewModel
    public final void al1() {
        pl1(new ALambdaS922S0100000_38(this, 452));
    }

    @Override // com.ss.android.ugc.aweme.following.ui.viewmodel.FollowerRelationViewModel
    public final void ol1() {
        pl1(new ALambdaS45S0010000_38(false, 1));
    }

    @Override // com.ss.android.ugc.aweme.following.ui.viewmodel.FollowerRelationViewModel
    public final Observable<HtsFollowRelationItemList> dl1() {
        if (this.h != 0) {
            fl1();
        }
        IAwemeHotsoonService iAwemeHotsoonService = (IAwemeHotsoonService) ServiceManager.get().getService(IAwemeHotsoonService.class);
        C194765111s c194765111s = this.a;
        return iAwemeHotsoonService.LIZLLL(c194765111s.LIZ, c194765111s.LIZIZ);
    }

    @Override // com.ss.android.ugc.aweme.following.ui.viewmodel.FollowerRelationViewModel
    /* renamed from: ul1, reason: merged with bridge method [inline-methods] */
    public final C194761111o fl1() {
        C194761111o value = this.n.getValue();
        if (value == null) {
            return new C194761111o(0);
        }
        return value;
    }

    public final void tl1() {
        List<Object> listEl1 = el1();
        if (listEl1 == null) {
            listEl1 = new ArrayList<>();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listEl1) {
            if (obj instanceof AnonymousClass1106) {
                arrayList.add(obj);
            }
        }
        pl1(new ALambdaS511S0200000_38(this, (SelfFollowerRelationViewModel) arrayList, (List<Object>) 61));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.following.ui.viewmodel.FollowerRelationViewModel
    public final Observable<FollowerItemList> gl1() {
        FollowerItemList followerItemList;
        List<? extends User> list;
        C194761111o c194761111oFl1 = fl1();
        List<? extends User> list2 = this.q;
        int i = 1;
        if (list2 != null && !list2.isEmpty() && (followerItemList = this.g) != 0 && (list = this.q) != null && !list.isEmpty()) {
            this.q = null;
            followerItemList.setItems(list);
            Observable<FollowerItemList> observableJust = Observable.just(followerItemList);
            Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
            return observableJust;
        }
        FollowerRelationRepository followerRelationRepository = this.c;
        C194765111s c194765111s = this.a;
        String str = c194765111s.LIZ;
        String str2 = c194765111s.LIZIZ;
        long j = c194761111oFl1.LIZJ;
        int i2 = c194761111oFl1.LIZIZ;
        if (c194761111oFl1.LJ) {
            i = 2;
        }
        return followerRelationRepository.LJJ(new C194801113c(str, str2, j, i2, i, C19343610fH.LIZIZ.LIZIZ().LIZIZ(), C1294110jfi.LIZIZ(), c194761111oFl1.LJIIIZ, c194761111oFl1.LJIILIIL));
    }

    public final void Al1(List<? extends Object> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        pl1(new ALambdaS511S0200000_38(this, (SelfFollowerRelationViewModel) list, (List<Object>) 65));
    }

    @Override // com.ss.android.ugc.aweme.following.ui.viewmodel.FollowerRelationViewModel
    public final void bl1(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.f10247t.removeObservers(owner);
        List<String> list = this.r;
        if (list != null) {
            ((ArrayList) list).clear();
        }
        super.bl1(owner);
    }

    @Override // com.ss.android.ugc.aweme.following.ui.viewmodel.FollowerRelationViewModel
    public final Observable<FollowerItemList> il1(int i) {
        if (C01AY.LIZ && i == 0 && !this.b) {
            return RelationListPreLoadData.LJIIL;
        }
        FollowerRelationRepository followerRelationRepository = this.c;
        C194765111s c194765111s = this.a;
        return C194767111u.LIZ(followerRelationRepository, c194765111s.LIZ, c194765111s.LIZIZ, fl1().LJIILIIL);
    }

    @Override // com.ss.android.ugc.aweme.following.ui.viewmodel.FollowerRelationViewModel
    public final void rl1(Function1<? super List<Object>, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        List<Object> listEl1 = el1();
        if (listEl1 == null) {
            listEl1 = new ArrayList<>();
        }
        pl1(new ALambdaS261S0300000_38(this, (SelfFollowerRelationViewModel) listEl1, (List<? extends Object>) block, (Function1<? super List<Object>, Unit>) 16));
    }

    public final void zl1(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        pl1(new ALambdaS511S0200000_38(this, (SelfFollowerRelationViewModel) new ALambdaS55S1000000_4(uid, 5), (Function1<? super List<? extends Object>, ? extends List<? extends Object>>) 64));
    }

    public final void Bl1(int i) {
        SelfFollowerRelationSearchState value = this.p.getValue();
        if (value != null && value.getSearchState() == i) {
            return;
        }
        ALambdaS51S0001000_38 aLambdaS51S0001000_38 = new ALambdaS51S0001000_38(i, 2);
        SelfFollowerRelationSearchState value2 = this.p.getValue();
        if (value2 == null) {
            value2 = new SelfFollowerRelationSearchState(0);
        }
        this.p.postValue(aLambdaS51S0001000_38.invoke(value2));
    }

    @Override // com.ss.android.ugc.aweme.following.ui.viewmodel.FollowerRelationViewModel
    public final void jl1(FollowerItemList resp) {
        Intrinsics.checkNotNullParameter(resp, "resp");
        if (C19353510gs.LIZIZ(SceneType.FOLLOWER_LIST)) {
            LocalBasicUserService.INSTANCE.updateCacheFollowStatus(C0G0D.LIZ(resp.getItems()));
        }
        Keva keva = C1352590lC2.LIZ;
        if (FollowerListReplaceRemoveWithMoreAB.LIZIZ) {
            Task.callInBackground(new ACallableS29S0110000_38(resp, false, 1));
        }
        super.jl1(resp);
    }

    @Override // com.ss.android.ugc.aweme.following.ui.viewmodel.FollowerRelationViewModel
    public final void kl1(FollowerItemList resp) {
        Intrinsics.checkNotNullParameter(resp, "resp");
        if (C19353510gs.LIZIZ(SceneType.FOLLOWER_LIST)) {
            LocalBasicUserService.INSTANCE.updateCacheFollowStatus(C0G0D.LIZ(resp.getItems()));
        }
        Keva keva = C1352590lC2.LIZ;
        if (FollowerListReplaceRemoveWithMoreAB.LIZIZ) {
            Task.callInBackground(new ACallableS29S0110000_38(resp, true, 1));
        }
        super.kl1(resp);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelfFollowerRelationViewModel(C194765111s param) {
        super(param);
        Intrinsics.checkNotNullParameter(param, "param");
        this.n = new NextLiveData<>();
        this.o = MapsKt__MapsKt.mapOf(TuplesKt.to(0, "全部粉丝"), TuplesKt.to(1, "铁粉"), TuplesKt.to(2, "粉丝团"), TuplesKt.to(3, "会员"), TuplesKt.to(4, "会员"));
        NextLiveData<SelfFollowerRelationSearchState> nextLiveData = new NextLiveData<>();
        nextLiveData.setValue(new SelfFollowerRelationSearchState(0));
        this.p = nextLiveData;
        this.r = new ArrayList();
        this.f10247t = new NextLiveData<>();
        this.u = new MutableLiveData<>(2);
    }

    public final void vl1(int i) {
        if (Intrinsics.areEqual(this.e.getValue(), C0XLZ.LIZ)) {
            return;
        }
        this.d = false;
        FollowerGroupApi.LIZ.getClass();
        this.f = C0G0B.LIZ(C411090FxQ.LIZ().getGroupMember(this.a.LIZ, 20, i, fl1().LIZIZ)).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS137S0101000_38(this, i, 3), 85), new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 453), 85), new Action() { // from class: X.112C
            @Override // io.reactivex.functions.Action
            public final void run() {
            }
        }, new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 454), 85));
    }

    public final void yl1(int i) {
        if (Intrinsics.areEqual(this.e.getValue(), C0XLZ.LIZ)) {
            return;
        }
        this.d = true;
        FollowerGroupApi.LIZ.getClass();
        this.f = C0G0B.LIZ(C411090FxQ.LIZ().getGroupMember(this.a.LIZ, 20, i, 0)).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS137S0101000_38(this, i, 4), 85), new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 455), 85), new Action() { // from class: X.112D
            @Override // io.reactivex.functions.Action
            public final void run() {
            }
        }, new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 456), 85));
    }

    public final void wl1(LifecycleOwner owner, Function0<Unit> observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        C19461310yG.LIZJ(this.n, owner, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.following.ui.viewmodel.SelfFollowerRelationViewModel$observeFollowerAdded$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C194761111o) obj).LJIJ);
            }
        }, new ALambdaS511S0200000_38(this, (SelfFollowerRelationViewModel) observer, (Function0<Unit>) 62));
    }

    public final void xl1(LifecycleOwner owner, Function0<Unit> observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        C19461310yG.LIZJ(this.n, owner, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.following.ui.viewmodel.SelfFollowerRelationViewModel$observeFollowerRemoved$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C194761111o) obj).LJIILLIIL);
            }
        }, new ALambdaS511S0200000_38(this, (SelfFollowerRelationViewModel) observer, (Function0<Unit>) 63));
    }

    public final void sl1(int i, AnonymousClass1106 any) {
        Intrinsics.checkNotNullParameter(any, "any");
        List<Object> listEl1 = el1();
        if (listEl1 != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listEl1) {
                if (!(obj instanceof AnonymousClass1106) || !Intrinsics.areEqual(((AnonymousClass1106) obj).LIZIZ.getUid(), any.LIZIZ.getUid())) {
                    arrayList.add(obj);
                }
            }
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
            if (mutableList != null) {
                if (i >= mutableList.size()) {
                    mutableList.add(any);
                } else if (i < 0) {
                    mutableList.add(0, any);
                } else {
                    mutableList.add(i, any);
                }
                pl1(new ALambdaS511S0200000_38(this, (SelfFollowerRelationViewModel) mutableList, (List<Object>) 60));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.following.ui.viewmodel.FollowerRelationViewModel
    public final boolean Yk1(int i, int i2, boolean z) {
        Integer value;
        if (z) {
            if (i == 1) {
                if (i2 >= 15) {
                    return false;
                }
            } else if (i != 2 || i2 >= 5) {
                return false;
            }
            if (this.f10247t.getValue() == null || ((value = this.f10247t.getValue()) != null && value.intValue() == 0)) {
                loadMore();
                return true;
            }
            Integer value2 = this.f10247t.getValue();
            Intrinsics.checkNotNull(value2);
            vl1(value2.intValue());
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.following.ui.viewmodel.FollowerRelationViewModel
    public final AnonymousClass1110 cl1(List list, FollowerItemList resp, boolean z) {
        int i;
        int size;
        boolean z2;
        String strLJJLIIJ;
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(resp, "resp");
        C194761111o c194761111oFl1 = fl1();
        boolean zIsHasMore = resp.isHasMore();
        int offset = resp.getOffset();
        long minTime = resp.getMinTime();
        boolean zLJLI = resp.LJLI();
        if (z) {
            i = 1;
        } else {
            i = c194761111oFl1.LJFF + 1;
        }
        List<User> items = resp.getItems();
        if (items != null) {
            size = items.size();
        } else {
            size = 0;
        }
        if (!c194761111oFl1.LJIIIIZZ && !resp.LJJZZIII()) {
            z2 = false;
        } else {
            z2 = true;
        }
        boolean z3 = resp.f10220t;
        boolean z4 = resp.s;
        int iLJJZZI = resp.LJJZZI();
        String strLJJLIIJ2 = resp.LJJLIIJ();
        if (strLJJLIIJ2 != null && strLJJLIIJ2.length() != 0) {
            strLJJLIIJ = resp.LJJLIIJ();
            if (strLJJLIIJ == null) {
                strLJJLIIJ = "";
            }
        } else {
            strLJJLIIJ = c194761111oFl1.LJIIJ;
        }
        C194764111r c194764111r = new C194764111r(list, !z, 4);
        List<Integer> listLJJLIIIJLLLLLLLZ = resp.LJJLIIIJLLLLLLLZ();
        if (listLJJLIIIJLLLLLLLZ == null) {
            listLJJLIIIJLLLLLLLZ = CollectionsKt__CollectionsKt.emptyList();
        }
        String strLJJZ = resp.LJJZ();
        int iLJJLJ = resp.LJJLJ();
        C111J c111jLJJLJLI = resp.LJJLJLI();
        C964380b5t c964380b5tLJJLIIIJLJLI = resp.LJJLIIIJLJLI();
        List<String> list2 = c194761111oFl1.LJIL;
        if (list2 != null) {
            List<String> listLJJLL = resp.LJJLL();
            if (listLJJLL != null) {
                list2.addAll(listLJJLL);
            }
        } else {
            list2 = null;
        }
        return C194761111o.LJIIIZ(c194761111oFl1, zIsHasMore, offset, minTime, zLJLI, i, size, z2, iLJJZZI, strLJJLIIJ, c194764111r, 0, strLJJZ, z3, z4, 0, listLJJLIIIJLLLLLLLZ, 0, iLJJLJ, c111jLJJLJLI, c964380b5tLJJLIIIJLJLI, list2, 331912);
    }
}
