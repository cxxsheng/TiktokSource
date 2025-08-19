package com.ss.android.ugc.aweme.teen.profile.mine;

import X.AbstractC1515405pl;
import X.C1307790k1m;
import X.C1307800k1n;
import X.C1307820k1p;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.teen.creation.api.TeenCreationPublishABTest;
import com.ss.android.ugc.aweme.teen.profile.api.TeenProfileApi;
import com.ss.android.ugc.aweme.teen.profile.api.model.TeenUserResponse;
import com.ss.android.ugc.aweme.teen.profile.api.model.TeenUserSelf;
import com.ss.android.ugc.aweme.teen.profile.awemelist.TeenAwemeListFragment;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenProfileMineViewModel extends ViewModel {
    public static final /* synthetic */ int f = 0;
    public final MutableLiveData<Float> a = new MutableLiveData<>();
    public final MutableLiveData<Integer> b = new MutableLiveData<>();
    public final List<C1307820k1p> c = new ArrayList();
    public int d;
    public final MutableLiveData<TeenUserSelf> e;

    public final TeenAwemeListFragment Yk1() {
        C1307820k1p c1307820k1p = (C1307820k1p) CollectionsKt___CollectionsKt.getOrNull(this.c, this.d);
        if (c1307820k1p != null) {
            return c1307820k1p.LIZ;
        }
        return null;
    }

    public TeenProfileMineViewModel() {
        int i;
        int value = TeenCreationPublishABTest.INSTANCE.getValue();
        if (value != 0 && value == 1) {
            i = 1;
        } else {
            i = 2;
        }
        Iterator it = ((ArrayList) C1307790k1m.LIZ()).iterator();
        int i2 = 0;
        while (true) {
            if (it.hasNext()) {
                if (((C1307800k1n) it.next()).LIZIZ == i) {
                    break;
                } else {
                    i2++;
                }
            } else {
                i2 = -1;
                break;
            }
        }
        Integer numValueOf = Integer.valueOf(i2);
        this.d = numValueOf.intValue() >= 0 ? numValueOf.intValue() : 0;
        this.e = new MutableLiveData<>();
    }

    public final void Zk1() {
        TeenProfileApi.LIZ.getClass();
        TeenProfileApi teenProfileApiLIZ = TeenProfileApi.Companion.LIZ();
        Object second = BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.teen.profile.mine.TeenProfileMineUtils$autoRequestTag$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 0;
            }
        }).second;
        Intrinsics.checkNotNullExpressionValue(second, "second");
        Observable<TeenUserResponse> teenProfile = teenProfileApiLIZ.getTeenProfile((String) second);
        final ALambdaS896S0100000_12 aLambdaS896S0100000_12 = new ALambdaS896S0100000_12(this, 959);
        final ALambdaS912S0100000_28 aLambdaS912S0100000_28 = new ALambdaS912S0100000_28(this, 529);
        Intrinsics.checkNotNullParameter(teenProfile, "<this>");
        teenProfile.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AbstractC1515405pl<Object>() { // from class: X.08mS
            @Override // X.AbstractC1515405pl, io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                Function1<Throwable, Unit> function1 = aLambdaS896S0100000_12;
                if (function1 != null) {
                    function1.invoke(e);
                }
            }

            @Override // X.AbstractC1515405pl, io.reactivex.Observer
            public final void onNext(Object t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
                aLambdaS912S0100000_28.invoke(t2);
            }
        });
    }
}
