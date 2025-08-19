package com.ss.android.ugc.aweme.profile.tab2.collect_tab.comment;

import X.C371790Eb8;
import X.C374910EgA;
import X.InterfaceC371780Eb7;
import X.InterfaceC371800Eb9;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.tab2.collect_tab.comment.api.ProfileCollectUserInfoApi;
import com.ss.android.ugc.aweme.utils.BaseViewModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes54.dex */
public final class CollectUserInfoViewModel extends BaseViewModel implements InterfaceC371780Eb7<C374910EgA>, InterfaceC371800Eb9<C374910EgA> {
    public long i;
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(314));
    public String f = "";
    public int g = 2;
    public String h = "";
    public final MutableLiveData<Long> j = new MutableLiveData<>();
    public final List<User> k = new ArrayList();
    public final MutableLiveData<List<User>> l = new MutableLiveData<>();

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<List<User>> f11867m = new MutableLiveData<>();
    public final MutableLiveData<Boolean> n = new MutableLiveData<>();
    public final MutableLiveData<Boolean> o = new MutableLiveData<>();

    @Override // X.InterfaceC371800Eb9
    public final Unit a41() {
        this.n.postValue(Boxing.boxBoolean(true));
        return Unit.INSTANCE;
    }

    @Override // X.InterfaceC371800Eb9
    public final void IT0() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new CollectUserInfoViewModel$onLoadMoreEmpty$1(this, null), 3, null);
    }

    @Override // X.InterfaceC371780Eb7
    public final void q() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new CollectUserInfoViewModel$onRefreshEmpty$1(this, null), 3, null);
    }

    @Override // X.InterfaceC371800Eb9
    public final boolean gp(C371790Eb8 c371790Eb8) {
        return el1(c371790Eb8);
    }

    @Override // X.InterfaceC371780Eb7
    public final boolean x30(C371790Eb8 c371790Eb8) {
        return fl1(c371790Eb8);
    }

    public final boolean el1(C371790Eb8 c371790Eb8) {
        List<User> listLJFF;
        C374910EgA c374910EgA = (C374910EgA) c371790Eb8;
        if (c374910EgA != null && (listLJFF = c374910EgA.LJFF()) != null && !listLJFF.isEmpty()) {
            return false;
        }
        return true;
    }

    public final boolean fl1(C371790Eb8 c371790Eb8) {
        List<User> listLJFF;
        C374910EgA c374910EgA = (C374910EgA) c371790Eb8;
        if (c374910EgA != null && (listLJFF = c374910EgA.LJFF()) != null && !listLJFF.isEmpty()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC371780Eb7
    public final Object e40(Continuation<? super C374910EgA> continuation) {
        if (!NetworkStateManager.getInstance().LIZ()) {
            return null;
        }
        return ((ProfileCollectUserInfoApi) this.e.getValue()).getAwemeCollectInfoData(this.f, this.g, 0L, 0L, 20, this.h, continuation);
    }

    @Override // X.InterfaceC371800Eb9
    public final Object g7(Continuation<? super C374910EgA> continuation) {
        if (!NetworkStateManager.getInstance().LIZ()) {
            return null;
        }
        return ((ProfileCollectUserInfoApi) this.e.getValue()).getAwemeCollectInfoData(this.f, this.g, this.i, 0L, 12, this.h, continuation);
    }

    @Override // X.InterfaceC371780Eb7
    public final Object zt(Throwable th, Continuation<? super Unit> continuation) {
        this.o.postValue(Boxing.boxBoolean(true));
        return Unit.INSTANCE;
    }

    @Override // X.InterfaceC371800Eb9
    public final Object Mf1(C371790Eb8 c371790Eb8, Continuation continuation) {
        Intrinsics.checkNotNull(c371790Eb8, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.utils.base.LoadMoreAction");
        Object objCl1 = cl1(c371790Eb8, continuation);
        if (objCl1 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return Unit.INSTANCE;
        }
        return objCl1;
    }

    @Override // X.InterfaceC371780Eb7
    public final Object Yh1(C371790Eb8 c371790Eb8, Continuation continuation) {
        Intrinsics.checkNotNull(c371790Eb8, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.utils.base.RefreshAction");
        Object objDl1 = dl1(c371790Eb8, continuation);
        if (objDl1 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return Unit.INSTANCE;
        }
        return objDl1;
    }

    public final Object cl1(C371790Eb8 c371790Eb8, Continuation continuation) {
        C374910EgA c374910EgA = (C374910EgA) c371790Eb8;
        this.i = c374910EgA.LJI();
        if (!c374910EgA.LJ()) {
            return Unit.INSTANCE;
        }
        List<User> listLJFF = c374910EgA.LJFF();
        if (listLJFF == null) {
            listLJFF = CollectionsKt__CollectionsKt.emptyList();
        }
        List<User> list = this.k;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            arrayList.add(((User) it.next()).getUid());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listLJFF) {
            if (!arrayList.contains(((User) obj).getUid())) {
                arrayList2.add(obj);
            }
        }
        ((ArrayList) this.k).addAll(arrayList2);
        this.f11867m.postValue(arrayList2);
        c374910EgA.LJIIIIZZ(arrayList2);
        return Unit.INSTANCE;
    }

    public final Object dl1(C371790Eb8 c371790Eb8, Continuation continuation) {
        C374910EgA c374910EgA = (C374910EgA) c371790Eb8;
        this.i = c374910EgA.LJI();
        if (!c374910EgA.LJ()) {
            return Unit.INSTANCE;
        }
        List<User> listLJFF = c374910EgA.LJFF();
        if (listLJFF == null) {
            listLJFF = CollectionsKt__CollectionsKt.emptyList();
        }
        ((ArrayList) this.k).clear();
        ((ArrayList) this.k).addAll(listLJFF);
        this.l.postValue(listLJFF);
        long jLJII = c374910EgA.LJII();
        Long value = this.j.getValue();
        if (value == null || jLJII != value.longValue()) {
            this.j.postValue(Boxing.boxLong(c374910EgA.LJII()));
        }
        return Unit.INSTANCE;
    }

    public final void gl1(int i, String awemeAid, String fromUsers) {
        Intrinsics.checkNotNullParameter(awemeAid, "awemeAid");
        Intrinsics.checkNotNullParameter(fromUsers, "fromUsers");
        this.f = awemeAid;
        this.g = i;
        this.h = fromUsers;
        loadMore();
    }
}
