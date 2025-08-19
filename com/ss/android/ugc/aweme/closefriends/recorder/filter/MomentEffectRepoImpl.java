package com.ss.android.ugc.aweme.closefriends.recorder.filter;

import X.C1368260lbJ;
import X.C1771850w6G;
import X.InterfaceC1368210lbE;
import Y.AConsumerS116S0100000_29;
import Y.AFunctionS462S0100000_29;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.services.camera.IMomentEffectRepo;
import com.ss.android.ugc.aweme.services.camera.MomentEffectRepoConfig;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS554S0200000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MomentEffectRepoImpl implements IMomentEffectRepo {
    public final MomentEffectRepoConfig LIZ;
    public C1368260lbJ LIZIZ;
    public final Set<Integer> LIZJ;
    public final Set<Integer> LIZLLL;
    public final PublishSubject<List<FilterBean>> LJ;
    public final Lazy LJFF;
    public final Lazy LJI;

    public final List<FilterBean> LIZ() {
        List listEmptyList = (List) ((InterfaceC1368210lbE) this.LJI.getValue()).LJIIL().C9().getValue();
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listEmptyList) {
            if (this.LIZJ.contains(Integer.valueOf(((FilterBean) obj).getId()))) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.services.camera.IMomentEffectRepo
    public final Observable<List<FilterBean>> fetchFilter() {
        C1771850w6G.LJI("moment_filter", "fetch: ");
        if (this.LIZ.getFilterPanel().length() == 0) {
            Observable<List<FilterBean>> observableError = Observable.error(new RuntimeException("no panel"));
            Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
            return observableError;
        }
        Observable<List<FilterBean>> observableSubscribeOn = ((InterfaceC1368210lbE) this.LJI.getValue()).LIZIZ().doOnNext(new AConsumerS116S0100000_29((Function1) new ALambdaS913S0100000_29(this, 270), 44)).observeOn(Schedulers.io()).flatMap(new AFunctionS462S0100000_29((Function1) new ALambdaS913S0100000_29(this, 271), 4)).subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        return observableSubscribeOn;
    }

    @Override // com.ss.android.ugc.aweme.services.camera.IMomentEffectRepo
    public final void preObserve(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        C1771850w6G.LJI("moment_filter", "preObserve");
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS554S0200000_29(this, lifecycleOwner, 29));
    }

    public MomentEffectRepoImpl(MomentEffectRepoConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
        this.LIZJ = new LinkedHashSet();
        this.LIZLLL = new LinkedHashSet();
        PublishSubject<List<FilterBean>> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LJ = publishSubjectCreate;
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(216));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 199));
    }
}
