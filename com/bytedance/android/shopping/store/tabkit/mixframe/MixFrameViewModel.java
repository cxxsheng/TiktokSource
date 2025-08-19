package com.bytedance.android.shopping.store.tabkit.mixframe;

import X.C0NKY;
import X.C603290Nee;
import Y.AActionS578S0100000_14;
import Y.AConsumerS101S0100000_14;
import com.bytedance.android.ec.core.arch.viewmodel.BaseViewModel;
import com.bytedance.android.ec.core.async.DisposableScope;
import com.bytedance.android.ec.core.async.DisposableScopeKt;
import com.bytedance.android.ec.core.event.EventActionImpl;
import com.bytedance.android.ec.hybrid.list.util.ECHybridListSession;
import com.bytedance.android.ec.store.shopping.paging.LoadStatus;
import com.bytedance.android.shopping.store.tabkit.monitor.TabkitFirstFramePref;
import com.bytedance.android.shopping.store.tabkit.monitor.TabkitFramePref;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.ALambdaS42S0210000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class MixFrameViewModel extends BaseViewModel {
    public String a;
    public Map<String, ? extends Object> b;
    public List<String> c;
    public Map<String, String> d;
    public final ECHybridListSession e;
    public final QLiveData<ECTabKitMixFrameResponse> f;
    public boolean g;
    public long h;
    public boolean i;
    public final QLiveData<LoadStatus> j;
    public boolean k;
    public final String l;

    /* renamed from: m, reason: collision with root package name */
    public C603290Nee f7283m;
    public boolean n;
    public int o;
    public boolean p;
    public boolean q;
    public String r;

    public MixFrameViewModel() {
        super(new DisposableScope(), new EventActionImpl(null, 1, null));
        this.e = new ECHybridListSession();
        this.f = new QLiveData<>();
        this.i = true;
        this.j = new QLiveData<>();
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.l = string;
        this.n = true;
    }

    public final Map<String, Object> bl1(boolean z) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, ? extends Object> map = this.b;
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        List<String> list = this.c;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                it.next();
            }
        }
        linkedHashMap.putAll(linkedHashMap2);
        if (z) {
            linkedHashMap.putAll(new LinkedHashMap());
            Map<String, String> map2 = this.d;
            if (map2 != null) {
                linkedHashMap.putAll(map2);
            }
        }
        linkedHashMap.put("feed_back", null);
        return linkedHashMap;
    }

    public final void cl1(int i) {
        TabkitFirstFramePref tabkitFirstFramePref;
        if (this.n) {
            C603290Nee c603290Nee = this.f7283m;
            if (c603290Nee != null && (tabkitFirstFramePref = c603290Nee.LIZIZ) != null) {
                TabkitFramePref.recordTime$default(tabkitFirstFramePref, "t_page_show", null, 2, null);
            }
        } else {
            C603290Nee c603290Nee2 = this.f7283m;
            if (c603290Nee2 != null) {
                TabkitFramePref.recordTime$default(c603290Nee2.LIZJ(this.o), "t_page_show", null, 2, null);
            }
        }
        if (this.n) {
            C603290Nee c603290Nee3 = this.f7283m;
            if (c603290Nee3 != null) {
                c603290Nee3.LJ(i, null, null);
                return;
            }
            return;
        }
        C603290Nee c603290Nee4 = this.f7283m;
        if (c603290Nee4 == null) {
            return;
        }
        c603290Nee4.LJFF(this.o, i, null, null);
    }

    public final void al1(Function1 callback, boolean z) {
        C603290Nee c603290Nee;
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.k) {
            return;
        }
        this.k = true;
        this.j.setValue(LoadStatus.Initialize);
        this.e.setHybridListNetStart(Long.valueOf(new Date().getTime()));
        Yk1(bl1(false), callback, !z);
        if (!z && (c603290Nee = this.f7283m) != null) {
            TabkitFramePref.recordTime$default(c603290Nee.LIZJ(this.o), "t_tab_request_start", null, 2, null);
        }
    }

    public final void Yk1(Map apiConfig, Function1 callback, boolean z) {
        Observable<ECTabKitMixFrameResponse> mixFrameData;
        Observable observableIo2main;
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(apiConfig, "apiConfig");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String str = this.a;
        if (str == null) {
            return;
        }
        TabKitMixFrameApi.LIZ.getClass();
        TabKitMixFrameApi tabKitMixFrameApi = C0NKY.LIZIZ;
        if (tabKitMixFrameApi != null && (mixFrameData = tabKitMixFrameApi.getMixFrameData(str, Long.valueOf(this.h), (HashMap) apiConfig)) != null && (observableIo2main = SchedulerUtilKt.io2main(mixFrameData)) != null && (disposableSubscribe = observableIo2main.subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS42S0210000_14(callback, (Function1<? super Boolean, Unit>) this, (MixFrameViewModel) z, true), 78), new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(this, 389), 78), new AActionS578S0100000_14(this, 5))) != null) {
            DisposableScopeKt.addTo(disposableSubscribe, this);
        }
    }

    public final void Zk1(String str, Map<String, Object> map, List<String> list, int i, boolean z, C603290Nee c603290Nee) {
        this.a = str;
        this.b = map;
        this.c = list;
        this.f7283m = c603290Nee;
        this.n = z;
        this.o = i;
        al1(AFLambdaS368S0000000_14.get$arr$(179), false);
    }
}
