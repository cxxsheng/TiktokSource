package com.bytedance.ies.fluent;

import X.C0NTU;
import X.C10F1;
import X.C10F7;
import X.C10FE;
import X.C192274103x;
import X.C1ADK;
import X.C1ADU;
import X.C1AFV;
import X.C1AG5;
import X.C1AGE;
import X.C1AJ9;
import X.C1AJW;
import X.C21759619z5;
import X.C2180481AFf;
import X.C2180611AFs;
import X.C2180621AFt;
import X.C2180671AFy;
import X.InterfaceC2180601AFr;
import X.InterfaceC431330Goy;
import Y.AConsumerS133S0100000_46;
import Y.AConsumerS195S0000000_46;
import Y.AObserverS273S0100000_46;
import android.os.Looper;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.paging.LivePagedListBuilder;
import androidx.paging.PagedList;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.fluent.cache.CacheConfig;
import com.bytedance.ies.fluent.cache.ListCache;
import com.bytedance.ies.fluent.cache.ListCacheHolder;
import com.bytedance.ies.fluent.datasource.FluentDataSource;
import com.bytedance.ies.fluent.lifecycle.FluentType;
import com.bytedance.ies.fluent.status.RefreshStatus;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS355S0300000_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class FluentBuilder<Item, Response, RequestParam> {
    public final RecyclerView LIZ;
    public final InterfaceC2180601AFr<Item, Response, RequestParam> LIZIZ;
    public LifecycleOwner LIZJ;
    public C10F1<Item> LIZLLL;
    public int LJ;
    public int LJFF;
    public final List<InterfaceC431330Goy<Item, Response>> LJI;
    public final C2180671AFy LJII;
    public final C21759619z5 LJIIIIZZ;
    public final boolean LJIIIZ;
    public final boolean LJIIJ;

    /* JADX WARN: Type inference failed for: r2v0, types: [X.1AFu] */
    public final C2180481AFf<Item, Response, RequestParam> LIZ() {
        RefreshStatus refreshStatus;
        if (this.LIZJ == null) {
            if (this.LIZ.getContext() instanceof LifecycleOwner) {
                Object context = this.LIZ.getContext();
                if (context != null) {
                    LifecycleOwner lifecycleOwner = (LifecycleOwner) context;
                    Intrinsics.checkNotNullParameter(lifecycleOwner, "<set-?>");
                    this.LIZJ = lifecycleOwner;
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
                }
            } else {
                throw new IllegalArgumentException("please call FluentBuilder.attachLifecycleOwner() method");
            }
        }
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            CacheConfig<V> cacheConfig = new CacheConfig<>();
            Lazy lazy = ListCacheHolder.LIZ;
            ListCache listCache = new ListCache(0);
            if (this.LIZJ == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lifecycleOwner");
            }
            listCache.LIZLLL = cacheConfig;
            final C1ADK c1adk = new C1ADK();
            if (listCache.LIZ != null) {
                refreshStatus = RefreshStatus.SUCCESS;
            } else {
                refreshStatus = RefreshStatus.INIT;
            }
            Intrinsics.checkNotNullParameter(refreshStatus, "<set-?>");
            c1adk.LJ = refreshStatus;
            C10F1<Item> c10f1 = this.LIZLLL;
            LifecycleOwner owner = null;
            if (c10f1 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewHolderRegistry");
                c10f1 = null;
            }
            for (Object obj : c10f1.LIZ) {
                if ((obj instanceof C10FE) || (obj instanceof C10F7)) {
                    break;
                }
            }
            ?? r2 = new Object(this.LIZIZ) { // from class: X.1AFu
                public static final /* synthetic */ int LIZ = 0;
            };
            C10F1<Item> c10f12 = this.LIZLLL;
            if (c10f12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewHolderRegistry");
                c10f12 = null;
            }
            c10f12.getClass();
            Intrinsics.checkNotNullParameter(this.LJII, "<set-?>");
            final C2180481AFf<Item, Response, RequestParam> c2180481AFf = new C2180481AFf<>(r2, c1adk, listCache, FluentType.ORIGINAL);
            LifecycleOwner lifecycleOwner2 = this.LIZJ;
            if (lifecycleOwner2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lifecycleOwner");
                lifecycleOwner2 = null;
            }
            Intrinsics.checkNotNullParameter(lifecycleOwner2, "lifecycleOwner");
            Lifecycle lifecycle = lifecycleOwner2.getLifecycle();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C2180481AFf.class.getSimpleName());
            sb.append('_');
            sb.append(c2180481AFf.hashCode());
            lifecycle.addObserver(new C2180621AFt(c2180481AFf, lifecycleOwner2, StringBuilderCache.release(sb)));
            cacheConfig.LIZJ = new ALambdaS355S0300000_46(c2180481AFf, c1adk, cacheConfig.LIZJ, 0);
            final C10F1<Item> c10f13 = this.LIZLLL;
            if (c10f13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewHolderRegistry");
                c10f13 = null;
            }
            final C2180671AFy c2180671AFy = this.LJII;
            C1AG5<Item, Item> c1ag5 = new C1AG5<Item, Item>(c10f13, c2180671AFy, c2180481AFf) { // from class: X.1AG4
                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final int getItemCount() {
                    return this.d.LIZLLL(getItems());
                }

                @Override // X.C1AG2
                public final List<Item> getItems() {
                    C1AJ0<PageItem> c1aj0 = this.j;
                    List<Item> list = c1aj0.LJI;
                    if (list == null) {
                        List<Item> list2 = c1aj0.LJFF;
                        if (list2 == null) {
                            List<Item> listEmptyList = Collections.emptyList();
                            Intrinsics.checkNotNullExpressionValue(listEmptyList, "emptyList()");
                            return listEmptyList;
                        }
                        return list2;
                    }
                    return list;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(c10f13, c2180671AFy, c2180481AFf, new C1AG1(c10f13, new C1AG3(), c2180481AFf));
                    Intrinsics.checkNotNullParameter(c10f13, "viewHolderRegistry");
                    Intrinsics.checkNotNullParameter(c2180671AFy, "itemDiffer");
                    Intrinsics.checkNotNullParameter(c2180481AFf, "fluentManager");
                }
            };
            c1ag5.f = this.LJIIJ;
            Disposable disposableSubscribe = listCache.LJII.subscribe(new AConsumerS133S0100000_46(c1ag5, 137), new AConsumerS195S0000000_46(2));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "cache.update\n           …pdate\", it)\n            }");
            C2180611AFs.LIZ(disposableSubscribe, c1ag5.a);
            Disposable disposableSubscribe2 = c1adk.LIZJ.observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46(c1ag5, 142), new AConsumerS195S0000000_46(3));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "eventDispatcher.provideR…ading\", it)\n            }");
            C2180611AFs.LIZ(disposableSubscribe2, c1ag5.a);
            Disposable disposableSubscribe3 = c1adk.LIZLLL.subscribe(new AConsumerS133S0100000_46(c1ag5, 141), new AConsumerS195S0000000_46(3));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe3, "eventDispatcher.provideL…round\", it)\n            }");
            C2180611AFs.LIZ(disposableSubscribe3, c1ag5.a);
            this.LIZ.setAdapter(c1ag5);
            C0NTU c0ntu = new C0NTU();
            c0ntu.LIZIZ(this.LJ);
            c0ntu.LIZLLL = true;
            c0ntu.LIZIZ = this.LJFF;
            C1AJW c1ajwLIZ = c0ntu.LIZ();
            Intrinsics.checkNotNullExpressionValue(c1ajwLIZ, "Builder().setPageSize(ma…nce)\n            .build()");
            final C1AFV c1afv = new C1AFV(listCache);
            final C1ADU c1adu = new C1ADU(c1adk);
            final InterfaceC2180601AFr<Item, Response, RequestParam> interfaceC2180601AFr = this.LIZIZ;
            final List<InterfaceC431330Goy<Item, Response>> list = this.LJI;
            LiveData<PagedList<Item>> liveDataLIZ = new LivePagedListBuilder(new C1AJ9<RequestParam, Item>() { // from class: X.1AFo
                @Override // X.C1AJ9
                public final C1AJ8<RequestParam, Item> LIZ() {
                    return new FluentDataSource(interfaceC2180601AFr, list, c1adk, c1afv, c1adu, this.LJIIIZ);
                }
            }, c1ajwLIZ).LIZ();
            Intrinsics.checkNotNullExpressionValue(liveDataLIZ, "LivePagedListBuilder(dat…tory, pageConfig).build()");
            c2180481AFf.LJFF = liveDataLIZ;
            C21759619z5 c21759619z5 = this.LJIIIIZZ;
            LifecycleOwner lifecycleOwner3 = this.LIZJ;
            if (lifecycleOwner3 != null) {
                owner = lifecycleOwner3;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("lifecycleOwner");
            }
            new ALambdaS877S0100000_46(c1adk, 20);
            c21759619z5.getClass();
            Intrinsics.checkNotNullParameter(owner, "owner");
            liveDataLIZ.observe(owner, new AObserverS273S0100000_46(c1ag5, 57));
            return c2180481AFf;
        }
        throw new IllegalStateException("Only the main thread can call FluentBuilder.build() method");
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.19z5] */
    public FluentBuilder(RecyclerView recyclerView, C192274103x repository) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.LIZ = recyclerView;
        this.LIZIZ = repository;
        this.LJ = 10;
        this.LJFF = 5;
        this.LJI = new ArrayList();
        this.LJII = new C1AGE<Item>() { // from class: X.1AFy
            @Override // X.C1AGE
            public final void LIZ() {
            }

            @Override // X.C1AGE
            public final void LIZIZ() {
            }
        };
        this.LJIIIIZZ = new Object() { // from class: X.19z5
        };
        this.LJIIIZ = true;
        this.LJIIJ = true;
    }
}
