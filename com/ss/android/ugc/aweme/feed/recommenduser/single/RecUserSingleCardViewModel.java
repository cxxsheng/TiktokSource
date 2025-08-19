package com.ss.android.ugc.aweme.feed.recommenduser.single;

import X.AbstractC19387810mP;
import X.C0G0B;
import X.C407640Frr;
import X.C439301ga;
import Y.AConsumerS125S0100000_38;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.ugc.aweme.network.ext.RetrofitFactoryExtKt;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.feed.recommenduser.RecUserCardApi;
import com.ss.android.ugc.aweme.profile.model.User;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS163S1100000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class RecUserSingleCardViewModel extends ViewModel {
    public static final /* synthetic */ int l = 0;
    public Disposable a;
    public final NextLiveData<AbstractC19387810mP> b = new NextLiveData<>();
    public final MutableLiveData<C439301ga> c = new MutableLiveData<>();
    public int d = -1;
    public final MutableLiveData<Boolean> e = new MutableLiveData<>();
    public final MutableLiveData<Pair<Boolean, Boolean>> f = new MutableLiveData<>();
    public final MutableLiveData<Boolean> g = new MutableLiveData<>();
    public final C407640Frr h = new C407640Frr(null);
    public final HashSet<String> i = new HashSet<>();
    public final HashSet<String> j = new HashSet<>();
    public boolean k;

    public final List<C439301ga> Yk1() {
        List<C439301ga> listSubList;
        String uid;
        if (this.h.LIZ.size() > 20) {
            listSubList = this.h.LIZ.subList(0, 20);
        } else {
            listSubList = this.h.LIZ;
        }
        List listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(listSubList);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listFilterNotNull) {
            HashSet<String> hashSet = this.i;
            User userLIZIZ = ((C439301ga) obj).LIZIZ();
            if (userLIZIZ != null) {
                uid = userLIZIZ.getUid();
            } else {
                uid = null;
            }
            if (!CollectionsKt___CollectionsKt.contains(hashSet, uid)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final boolean al1() {
        List<C439301ga> listSubList;
        String uid;
        if (this.h.LIZ.size() > 20) {
            listSubList = this.h.LIZ.subList(0, 20);
        } else {
            listSubList = this.h.LIZ;
        }
        C407640Frr c407640Frr = this.h;
        List listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(listSubList);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listFilterNotNull) {
            HashSet<String> hashSet = this.j;
            User userLIZIZ = ((C439301ga) obj).LIZIZ();
            if (userLIZIZ != null) {
                uid = userLIZIZ.getUid();
            } else {
                uid = null;
            }
            if (CollectionsKt___CollectionsKt.contains(hashSet, uid)) {
                arrayList.add(obj);
            }
        }
        c407640Frr.getClass();
        c407640Frr.LIZ = arrayList;
        this.i.clear();
        this.j.clear();
        return this.h.LIZ.isEmpty();
    }

    public final void Zk1(String str) {
        if (str == null) {
            return;
        }
        this.k = false;
        RecUserCardApi.LIZ.getClass();
        String API_URL_PREFIX_SI = CommonConstants.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(API_URL_PREFIX_SI, "API_URL_PREFIX_SI");
        Object objCreate = RetrofitFactoryExtKt.createRetrofit(API_URL_PREFIX_SI).create(RecUserCardApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        this.a = C0G0B.LIZ(((RecUserCardApi) objCreate).request(3, null, 0, "")).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS163S1100000_38(this, str, 6), 60), new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 345), 60), new Action() { // from class: X.10mN
            @Override // io.reactivex.functions.Action
            public final void run() {
            }
        }, new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 346), 60));
    }
}
