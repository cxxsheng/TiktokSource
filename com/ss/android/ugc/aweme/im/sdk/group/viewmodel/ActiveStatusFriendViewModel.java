package com.ss.android.ugc.aweme.im.sdk.group.viewmodel;

import X.AbstractC397190Fb0;
import X.C0FQE;
import X.C397640Fbj;
import X.InterfaceC1845330y0m;
import X.InterfaceC1845390y0s;
import Y.AActionS574S0100000_8;
import Y.ACallableS4S1100000_8;
import Y.AConsumerS96S0100000_8;
import Y.AContinuationS660S0100000_8;
import Y.AFunctionS442S0100000_8;
import Y.AOSubscribeS761S0100000_8;
import androidx.lifecycle.MutableLiveData;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class ActiveStatusFriendViewModel extends AbstractC397190Fb0<Object> implements InterfaceC1845330y0m<IMContact>, InterfaceC1845390y0s {
    public List<IMUser> A;
    public List<IMUser> B;
    public final List<IMContact> C;

    /* renamed from: t, reason: collision with root package name */
    public int f10735t;
    public List<String> u;
    public List<String> v;
    public List<IMUser> w;
    public List<IMUser> x;
    public List<IMUser> y;
    public List<IMUser> z;

    public final void xl1() {
        Observable.create(new AOSubscribeS761S0100000_8(this, 1)).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: X.04ZN
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
            }
        }, new AConsumerS96S0100000_8(AFLambdaS360S0000000_8.get$arr$(216), 18), new AActionS574S0100000_8(this, 0));
    }

    public ActiveStatusFriendViewModel() {
        new ArrayList();
        new ArrayList();
        this.f10735t = 1;
        this.u = new ArrayList();
        this.v = new ArrayList();
        this.w = new ArrayList();
        this.x = new ArrayList();
        this.y = new ArrayList();
        this.z = new ArrayList();
        this.A = new ArrayList();
        this.B = new ArrayList();
        this.C = new ArrayList();
    }

    @Override // X.AbstractC397190Fb0
    public final void refresh() {
        Observable<C397640Fbj> observableLJJIFFI = PlatformAbility.LIZIZ.getFriends().LJJIFFI();
        if (observableLJJIFFI != null) {
            observableLJJIFFI.subscribeOn(ImThreadManager.LIZLLL()).map(new AFunctionS442S0100000_8(new ALambdaS892S0100000_8(this, 259), 3)).observeOn(AndroidSchedulers.mainThread()).onErrorResumeNext(Observable.empty()).subscribe(new AConsumerS96S0100000_8(new ALambdaS892S0100000_8(this, 260), 18));
        }
    }

    @Override // X.InterfaceC1845330y0m
    public final void d6(Throwable t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
    }

    @Override // X.InterfaceC1845330y0m
    public final void onLoadError(Throwable t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
    }

    @Override // X.InterfaceC1845390y0s
    public final void D2(Throwable t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
        this.g.postValue(new ArrayList());
        CrashlyticsWrapper.logException(t2);
    }

    @Override // X.AbstractC397190Fb0
    public final void search(String str) {
        if (str != null) {
            this.n.postValue(str);
            ImTask.callInBackground("PanelType_doRealSearch", new ACallableS4S1100000_8(this.w, str, 7)).onSuccess(new AContinuationS660S0100000_8(this, 8));
        } else {
            this.n.postValue("");
            this.i.postValue(CollectionsKt__CollectionsKt.emptyList());
        }
    }

    @Override // X.InterfaceC1845330y0m
    public final void Dh(List<IMContact> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
    }

    public static List yl1(List list, List list2) {
        ArrayList arrayList = new ArrayList();
        Set set = CollectionsKt___CollectionsKt.toSet(list2);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            IMContact iMContact = (IMContact) it.next();
            if (CollectionsKt___CollectionsKt.contains(set, iMContact.getSecUid())) {
                arrayList.add(iMContact);
            }
        }
        return arrayList;
    }

    @Override // X.InterfaceC1845390y0s
    public final void LLI(String keyword, List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        String secUid = C0FQE.LIZIZ().getSecUid();
        MutableLiveData<List<IMContact>> mutableLiveData = this.i;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!Intrinsics.areEqual(((IMContact) obj).getSecUid(), secUid)) {
                arrayList.add(obj);
            }
        }
        mutableLiveData.postValue(arrayList);
    }

    @Override // X.InterfaceC1845330y0m
    public final void CO(List<IMContact> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (this.f == 32) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(this.C);
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                IMContact iMContact = (IMContact) obj;
                List<IMContact> list2 = this.C;
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                Iterator it = ((ArrayList) list2).iterator();
                while (it.hasNext()) {
                    arrayList3.add(((IMContact) it.next()).getSecUid());
                }
                if (!arrayList3.contains(iMContact.getSecUid())) {
                    arrayList2.add(obj);
                }
            }
            arrayList.addAll(arrayList2);
            this.g.postValue(arrayList);
        }
    }
}
