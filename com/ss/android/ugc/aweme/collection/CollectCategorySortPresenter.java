package com.ss.android.ugc.aweme.collection;

import X.C0G80;
import X.C10PV;
import X.C1113910ez4;
import X.C1341480ku7;
import X.C20744015zf;
import X.C2244551CmQ;
import X.C562860Lvd;
import X.C567680M8d;
import X.InterfaceC567690M8e;
import Y.AConsumerS100S0100000_13;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.ies.ugc.aweme.knowledge.api.IKnowledgeService;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.profile.api.CollectTabCategorySortApi;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes6.dex */
public final class CollectCategorySortPresenter extends C2244551CmQ<C0G80<Object>, InterfaceC567690M8e> implements Observer<Object>, ByteXGenericLifecycleObserver {
    public String b;
    public String c;
    public Disposable d;
    public List<C562860Lvd> e;
    public boolean f;
    public boolean g;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(157));
    public final QLiveData<Object> h = new QLiveData<>();

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            resume();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            destroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    private final void destroy() {
        EventBusWrapper.unregister(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    private final void resume() {
        this.h.postValue(new Object());
    }

    public final void LJJJJLI() {
        List<C562860Lvd> list = C10PV.LIZ;
        ((IKnowledgeService) ServiceManager.get().getService(IKnowledgeService.class)).LIZ();
        List<String> list2 = C10PV.LIZIZ;
        list2.remove("12");
        if (!list2.contains("11")) {
            list2.add("11");
        }
        if (!list2.contains("15")) {
            list2.add("15");
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        for (Object obj : list2) {
            List<C562860Lvd> list3 = C10PV.LIZ;
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10)), 16));
            for (Object obj2 : list3) {
                linkedHashMap.put(String.valueOf(((C562860Lvd) obj2).LIZJ), obj2);
            }
            arrayList.add(linkedHashMap.get(obj));
        }
        List listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(arrayList);
        Object value = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        CollectTabCategorySortApi collectTabCategorySortApi = (CollectTabCategorySortApi) value;
        String str = this.b;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String str3 = this.c;
        if (str3 != null) {
            str2 = str3;
        }
        this.d = C1113910ez4.LIZ(collectTabCategorySortApi, str, str2, false, null, 56).timeout(2L, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS100S0100000_13((Function1) new ALambdaS486S0200000_13(this, (CollectCategorySortPresenter) listFilterNotNull, (List<C562860Lvd>) 27), 21), new AConsumerS100S0100000_13((Function1) new ALambdaS486S0200000_13(this, (CollectCategorySortPresenter) listFilterNotNull, (List<C562860Lvd>) 28), 21));
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
        if (!this.g) {
            this.g = true;
            LJJJJLI();
        }
    }

    @Subscribe
    public final void onPoiCollectEvent(C20744015zf event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.h.postValue(new Object());
    }

    @Subscribe
    public final void onUserCollectEvent(C1341480ku7 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.h.postValue(new Object());
    }

    @Subscribe
    public final void onCollectTabVisibleChangeEvent(C567680M8d event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ) {
            this.h.postValue(new Object());
        }
    }

    @Override // X.C2244551CmQ
    /* renamed from: LJJJJL, reason: merged with bridge method [inline-methods] */
    public final void LJJ(InterfaceC567690M8e view) {
        List<C562860Lvd> list;
        InterfaceC567690M8e interfaceC567690M8e;
        Intrinsics.checkNotNullParameter(view, "view");
        super.LJJ(view);
        if (this.e == null && (interfaceC567690M8e = (InterfaceC567690M8e) this.mView) != null) {
            interfaceC567690M8e.rn();
        }
        if (this.f && (list = this.e) != null) {
            view.ih0(list);
        }
    }
}
