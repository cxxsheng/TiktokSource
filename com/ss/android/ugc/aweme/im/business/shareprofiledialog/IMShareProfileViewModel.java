package com.ss.android.ugc.aweme.im.business.shareprofiledialog;

import X.C1844660xzh;
import X.C1847100y3d;
import X.C1847120y3f;
import X.C1847710y4c;
import X.C781600UeZ;
import X.C786670Umk;
import X.InterfaceC1844670xzi;
import X.InterfaceC502450JgO;
import Y.AConsumerS123S0100000_36;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS509S0200000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class IMShareProfileViewModel extends ViewModel {
    public final MutableLiveData<C1847120y3f> a;
    public final MutableLiveData<C1847120y3f> c;
    public final C1847710y4c b = new C1847710y4c();
    public final C786670Umk d = new InterfaceC502450JgO<C781600UeZ>() { // from class: X.0Umk
        @Override // X.InterfaceC502450JgO
        public final Observable<C781600UeZ> loadMore() {
            BehaviorSubject behaviorSubjectCreate = BehaviorSubject.create();
            behaviorSubjectCreate.onNext(new C781600UeZ(CollectionsKt__CollectionsKt.emptyList(), false));
            return behaviorSubjectCreate;
        }

        @Override // X.InterfaceC502450JgO
        public final Observable<C781600UeZ> yb(final String str) {
            Observable<C781600UeZ> observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.0VeF
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(ObservableEmitter<C781600UeZ> source) {
                    Intrinsics.checkNotNullParameter(source, "source");
                    try {
                        List listLJFF = C1849540y7Z.LJFF(str);
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : listLJFF) {
                            if (!((IMUser) obj).isSecret()) {
                                arrayList.add(obj);
                            }
                        }
                        source.onNext(new C781600UeZ(arrayList, false));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.shareprofiledialog.FTSShareProfileDataLoader$refresh$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
                        IMLog2.LJI(e);
                        source.onError(e);
                    }
                }
            });
            Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
            return observableCreate;
        }
    };

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0Umk] */
    public IMShareProfileViewModel() {
        int i = 0;
        this.a = new MutableLiveData<>(new C1847120y3f(i));
        this.c = new MutableLiveData<>(new C1847120y3f(i));
    }

    public static C1847120y3f Yk1(C781600UeZ c781600UeZ) {
        IMShareProfileDataState iMShareProfileDataState;
        ArrayList arrayList;
        if (c781600UeZ.LIZIZ) {
            iMShareProfileDataState = IMShareProfileDataState.MORE;
        } else {
            iMShareProfileDataState = IMShareProfileDataState.NO_MORE;
        }
        List<InterfaceC1844670xzi> list = c781600UeZ.LIZ;
        if (list != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new C1844660xzh((InterfaceC1844670xzi) it.next()));
            }
        } else {
            arrayList = new ArrayList();
        }
        return new C1847120y3f(iMShareProfileDataState, arrayList);
    }

    public final Disposable Zk1(DataType type, String str) {
        InterfaceC502450JgO interfaceC502450JgO;
        MutableLiveData<C1847120y3f> mutableLiveData;
        C1847120y3f c1847120y3fLIZ;
        Observable observableYb;
        Observable observableSubscribeOn;
        Observable observableObserveOn;
        Intrinsics.checkNotNullParameter(type, "type");
        int[] iArr = C1847100y3d.LIZ;
        int i = iArr[type.ordinal()];
        if (i != 1) {
            if (i == 2) {
                interfaceC502450JgO = this.d;
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            interfaceC502450JgO = this.b;
        }
        int i2 = iArr[type.ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                mutableLiveData = this.c;
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            mutableLiveData = this.a;
        }
        C1847120y3f value = mutableLiveData.getValue();
        if (value != null) {
            c1847120y3fLIZ = C1847120y3f.LIZ(value, IMShareProfileDataState.REFRESH);
        } else {
            c1847120y3fLIZ = null;
        }
        mutableLiveData.setValue(c1847120y3fLIZ);
        if (interfaceC502450JgO == null || (observableYb = interfaceC502450JgO.yb(str)) == null || (observableSubscribeOn = observableYb.subscribeOn(Schedulers.io())) == null || (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) == null) {
            return null;
        }
        return observableObserveOn.subscribe(new AConsumerS123S0100000_36((Function1) new ALambdaS509S0200000_36((MutableLiveData) mutableLiveData, (MutableLiveData<C1847120y3f>) this, (IMShareProfileViewModel) 23), 17), new AConsumerS123S0100000_36((Function1) new ALambdaS920S0100000_36(mutableLiveData, (MutableLiveData<C1847120y3f>) 146), 17));
    }
}
