package com.bytedance.creativex.mediaimport.view.internal.viewmodel;

import X.AbstractC1633080sUR;
import X.C0M8V;
import X.C0M9D;
import X.C567520M7n;
import X.InterfaceC546960LQl;
import X.InterfaceC567750M8k;
import X.InterfaceC567940M9d;
import Y.AConsumerS100S0100000_13;
import Y.AFunctionS446S0100000_13;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.creativex.mediaimport.repository.api.IFolderItem;
import com.bytedance.creativex.mediaimport.view.internal.base.BaseMediaSelectListViewModel;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.BehaviorSubject;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class MediaSelectFolderListViewModel extends BaseMediaSelectListViewModel<IFolderItem> implements InterfaceC567940M9d<IFolderItem> {
    public final C0M9D d;
    public final Lazy e;
    public IFolderItem f;
    public final AbstractC1633080sUR<Triple<IFolderItem, Integer, Boolean>> g;
    public final Map<C567520M7n, IFolderItem> h;
    public final MutableLiveData<Pair<IFolderItem, Integer>> i;
    public final MutableLiveData<Map<InterfaceC546960LQl, Class<? extends InterfaceC567750M8k>>> j;

    @Override // com.bytedance.creativex.mediaimport.view.internal.base.BaseMediaSelectListViewModel, com.ss.android.ugc.tools.view.base.HumbleViewModel, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC567940M9d
    public final MutableLiveData FT0() {
        return this.i;
    }

    @Override // X.InterfaceC567940M9d
    public final MutableLiveData pH0() {
        return this.j;
    }

    @Override // X.InterfaceC567940M9d
    public final Observable<Triple<IFolderItem, Integer, Boolean>> Xy0() {
        Observable<Triple<IFolderItem, Integer, Boolean>> observableHide = this.g.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    @Override // com.bytedance.creativex.mediaimport.view.internal.base.BaseMediaSelectListViewModel
    public final Observable<List<IFolderItem>> Yk1() {
        Observable<List<IFolderItem>> observableDoOnNext = ((C0M8V) this.e.getValue()).LIZ().map(new AFunctionS446S0100000_13(AFLambdaS367S0000000_13.get$arr$(27), 9)).throttleLatest(500L, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doOnNext(new AConsumerS100S0100000_13((Function1) new ALambdaS897S0100000_13(this, 48), 16));
        Intrinsics.checkNotNullExpressionValue(observableDoOnNext, "doOnNext(...)");
        return observableDoOnNext;
    }

    @Override // X.InterfaceC567940M9d
    public final IFolderItem fO(C567520M7n folderKey) {
        Intrinsics.checkNotNullParameter(folderKey, "folderKey");
        return (IFolderItem) ((LinkedHashMap) this.h).get(folderKey);
    }

    public final void Zk1(IFolderItem iFolderItem) {
        int size;
        if (iFolderItem != null) {
            size = iFolderItem.getSize();
        } else {
            size = 0;
        }
        this.g.onNext(new Triple<>(iFolderItem, Integer.valueOf(size), Boolean.FALSE));
    }

    @Override // X.InterfaceC567940M9d
    public final void bz(Pair<? extends IFolderItem, Integer> folder) {
        Intrinsics.checkNotNullParameter(folder, "folder");
        if (this.i.getValue() != folder) {
            this.i.setValue(folder);
            Zk1(folder.getFirst());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaSelectFolderListViewModel(LifecycleOwner lifecycleOwner, C0M9D repository) {
        super(lifecycleOwner);
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.d = repository;
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 30));
        AbstractC1633080sUR serialized = BehaviorSubject.create().toSerialized();
        Intrinsics.checkNotNullExpressionValue(serialized, "toSerialized(...)");
        this.g = serialized;
        this.h = new LinkedHashMap();
        this.i = new MutableLiveData<>();
        this.j = new MutableLiveData<>();
    }
}
