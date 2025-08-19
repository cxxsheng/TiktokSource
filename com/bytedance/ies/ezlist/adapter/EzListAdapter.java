package com.bytedance.ies.ezlist.adapter;

import X.AbstractC565410Lzk;
import X.C0XEW;
import X.C0XEX;
import X.C0XGX;
import X.C0XKB;
import X.C374370EfI;
import X.C383960Eul;
import X.C383970Eum;
import X.C847730X7g;
import X.C847760X7j;
import X.C850010XGa;
import X.C850030XGc;
import X.C850070XGg;
import X.C850080XGh;
import X.C850100XGj;
import X.C850110XGk;
import X.C850140XGn;
import X.C850910XJm;
import X.C859030XgA;
import Y.AObjectS490S0100000_8;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.ListUpdateCallback;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ezlist.EzListConfig;
import com.bytedance.ies.ezlist.EzListPerformanceConfig;
import com.bytedance.ies.ezlist.adapter.footer.EzFooterViewHolder;
import com.bytedance.ies.ezlist.adapter.footer.FooterState;
import com.bytedance.ies.ezlist.adapter.multi.EzMultiTypeAdapter;
import com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder;
import com.bytedance.ies.ezlist.adapter.multi.holder.HolderTypePoll;
import com.bytedance.ies.ezlist.paging.EzPagingEvent;
import com.bytedance.ies.ezviewmodel.EzViewModel;
import com.bytedance.ies.ezviewmodel.list.EzListViewModel;
import com.bytedance.ies.performance.EzPreloadViewHolderAbility;
import com.bytedance.ies.performance.EzPreloadViewHolderAbility$preCreateVH$1;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* loaded from: classes14.dex */
public class EzListAdapter<Key, Value> extends EzMultiTypeAdapter implements CoroutineScope {
    public final EzListConfig<Value> b;
    public final LifecycleOwner c;
    public final CoroutineContext d;
    public EzListViewModel<Key, Value> e;
    public volatile Job f;
    public final C0XKB<Value> g;
    public C850010XGa<Key, Value> h;
    public C850030XGc<Key, Value> i;
    public C0XGX<Key, Value> j;
    public final C850100XGj k;
    public final C850080XGh l;

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.d;
    }

    public final void LLLLIL() {
        C850110XGk.LIZ.LIZ(this.b.LJI);
    }

    public final EzListViewModel<Key, Value> LLLLJI() {
        EzListViewModel<Key, Value> ezListViewModel = this.e;
        if (ezListViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            return null;
        }
        return ezListViewModel;
    }

    public final boolean LLLLLJLJLL() {
        EzListViewModel<Key, Value> ezListViewModel = this.e;
        if (ezListViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            ezListViewModel = null;
        }
        return ezListViewModel.retry();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i;
        EzListViewModel<Key, Value> ezListViewModel = this.e;
        if (ezListViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            ezListViewModel = null;
        }
        int size = ezListViewModel.size();
        C850030XGc<Key, Value> c850030XGc = this.i;
        int i2 = 0;
        if (c850030XGc != null) {
            i = c850030XGc.LIZJ;
        } else {
            i = 0;
        }
        int i3 = size + i;
        C850010XGa<Key, Value> c850010XGa = this.h;
        if (c850010XGa != null) {
            i2 = c850010XGa.LIZJ;
        }
        return i3 + i2;
    }

    public static void LLLLL(EzListAdapter ezListAdapter) {
        EzListViewModel<Key, Value> ezListViewModel = ezListAdapter.e;
        if (ezListViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            ezListViewModel = null;
        }
        ezListViewModel.loadLatest(true, 1);
    }

    public static void LLLLLIL(EzListAdapter ezListAdapter) {
        EzListViewModel<Key, Value> ezListViewModel = ezListAdapter.e;
        if (ezListViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            ezListViewModel = null;
        }
        ezListViewModel.loadMore(true, 1);
    }

    public static void LLLLLJIL(EzListAdapter ezListAdapter) {
        EzListViewModel<Key, Value> ezListViewModel = ezListAdapter.e;
        if (ezListViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            ezListViewModel = null;
        }
        ezListViewModel.refresh(true);
    }

    public void LLLLLLL(EzListViewModel<Key, Value> newViewModel) {
        Intrinsics.checkNotNullParameter(newViewModel, "newViewModel");
        this.e = newViewModel;
        newViewModel.setMonitorSceneName$ezlist_release(this.b.LJI);
    }

    @DebugMetadata(c = "com.bytedance.ies.ezlist.adapter.EzListAdapter$observeViewModel$2", f = "EzListAdapter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.ies.ezlist.adapter.EzListAdapter$observeViewModel$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<EzPagingEvent<Value>, Continuation<? super Unit>, Object> {
        public /* synthetic */ Object L$0;
        public int label;
        public final /* synthetic */ EzListAdapter<Key, Value> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(EzListAdapter<Key, Value> ezListAdapter, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = ezListAdapter;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(EzPagingEvent<Value> ezPagingEvent, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(ezPagingEvent, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                EzPagingEvent<Value> ezPagingEvent = (EzPagingEvent) this.L$0;
                CoroutineScopeKt.ensureActive(this.this$0);
                this.this$0.onPagingEvent(ezPagingEvent);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final EzListAdapter<Key, Value> observeViewModel(EzListViewModel<Key, Value> viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        LLLLLLL(viewModel);
        EzListViewModel<Key, Value> ezListViewModel = null;
        this.f = EzViewModel.al1(viewModel, new PropertyReference1Impl() { // from class: com.bytedance.ies.ezlist.adapter.EzListAdapter.observeViewModel.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C374370EfI) obj).b;
            }
        }, new AnonymousClass2(this, null));
        C847730X7g c847730X7g = this.b.LIZ;
        if (c847730X7g != null) {
            EzListViewModel<Key, Value> ezListViewModel2 = this.e;
            if (ezListViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                ezListViewModel = ezListViewModel2;
            }
            this.j = new C0XGX<>(ezListViewModel, c847730X7g.LIZ, c847730X7g.LIZIZ);
        }
        return this;
    }

    @Override // com.bytedance.ies.ezlist.adapter.multi.EzMultiTypeAdapter
    public final Object getItem(int i) {
        int i2;
        C850070XGg c850070XGg;
        C850140XGn c850140XGn;
        C850030XGc<Key, Value> c850030XGc = this.i;
        if (c850030XGc != null && c850030XGc.LIZJ) {
            i2 = i - 1;
        } else {
            i2 = i;
        }
        C850030XGc<Key, Value> c850030XGc2 = this.i;
        EzListViewModel<Key, Value> ezListViewModel = null;
        if (c850030XGc2 == null || !c850030XGc2.LIZJ || i != 0 || (c850140XGn = c850030XGc2.LIZLLL) == null) {
            C850010XGa<Key, Value> c850010XGa = this.h;
            if (c850010XGa == null || i < 0 || !c850010XGa.LIZJ || i != c850010XGa.LIZ.getItemCount() - 1 || (c850070XGg = c850010XGa.LIZLLL) == null) {
                EzListViewModel<Key, Value> ezListViewModel2 = this.e;
                if (ezListViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    ezListViewModel = ezListViewModel2;
                }
                Value value = ezListViewModel.get(i2);
                Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.Any");
                return value;
            }
            return c850070XGg;
        }
        return c850140XGn;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
        LLLLIL();
        C0XGX<Key, Value> c0xgx = this.j;
        if (c0xgx != null) {
            ViewPager2 viewPager2 = c0xgx.d;
            if (viewPager2 != null) {
                viewPager2.unregisterOnPageChangeCallback(c0xgx);
            }
            c0xgx.d = null;
        }
        C850080XGh c850080XGh = this.l;
        c850080XGh.getClass();
        ViewPager2 viewPager22 = c850080XGh.LIZ;
        if (viewPager22 != null) {
            viewPager22.unregisterOnPageChangeCallback(c850080XGh.LIZLLL);
        }
        c850080XGh.LIZ = null;
        c850080XGh.LIZIZ = null;
        EzListPerformanceConfig ezListPerformanceConfig = this.b.LJ;
        if (ezListPerformanceConfig != null) {
            C850100XGj c850100XGj = this.k;
            c850100XGj.getClass();
            Integer num = ezListPerformanceConfig.LIZLLL;
            if (num != null) {
                num.intValue();
                EzPreloadViewHolderAbility ezPreloadViewHolderAbility = c850100XGj.LIZJ;
                if (ezPreloadViewHolderAbility != null) {
                    Job.DefaultImpls.cancel$default((Job) ezPreloadViewHolderAbility.e, (CancellationException) null, 1, (Object) null);
                    ezPreloadViewHolderAbility.i.clear();
                    ezPreloadViewHolderAbility.b.removeOnScrollListener(ezPreloadViewHolderAbility);
                    ezPreloadViewHolderAbility.b.setViewCacheExtension(null);
                }
                c850100XGj.LIZJ = null;
            }
        }
    }

    public final void onPagingEvent(EzPagingEvent<Value> ezPagingEvent) {
        FooterState footerState;
        if (ezPagingEvent instanceof C383970Eum) {
            int i = C847760X7j.LIZ[((C383970Eum) ezPagingEvent).LIZIZ.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    return;
                } else {
                    C850010XGa<Key, Value> c850010XGa = this.h;
                    if (c850010XGa != null) {
                        c850010XGa.LIZ(FooterState.LOAD_STATE_LOADING);
                        return;
                    }
                    return;
                }
            }
            return;
        }
        if (ezPagingEvent instanceof C383960Eul) {
            C383960Eul c383960Eul = (C383960Eul) ezPagingEvent;
            int i2 = C847760X7j.LIZ[c383960Eul.LIZJ.ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        Throwable t2 = c383960Eul.LIZIZ;
                        Intrinsics.checkNotNullParameter(t2, "t");
                        return;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                Throwable t3 = c383960Eul.LIZIZ;
                Intrinsics.checkNotNullParameter(t3, "t");
                C850010XGa<Key, Value> c850010XGa2 = this.h;
                if (c850010XGa2 != null) {
                    c850010XGa2.LIZ(FooterState.LOAD_STATE_ERROR);
                    return;
                }
                return;
            }
            Throwable t4 = c383960Eul.LIZIZ;
            Intrinsics.checkNotNullParameter(t4, "t");
            return;
        }
        this.g.onEvent(ezPagingEvent);
        if (ezPagingEvent instanceof C0XEW) {
            return;
        }
        if (ezPagingEvent instanceof C0XEX) {
            boolean z = ((C0XEX) ezPagingEvent).LIZLLL;
            C850010XGa<Key, Value> c850010XGa3 = this.h;
            if (c850010XGa3 != null) {
                if (z) {
                    footerState = FooterState.LOAD_STATE_HAS_MORE;
                } else {
                    footerState = FooterState.LOAD_STATE_NO_MORE;
                }
                c850010XGa3.LIZ(footerState);
                return;
            }
            return;
        }
        if (ezPagingEvent instanceof EzPagingEvent.Success.Refresh) {
            EzPagingEvent.Success.Refresh refresh = (EzPagingEvent.Success.Refresh) ezPagingEvent;
            LLLLLILLIL(refresh.LIZLLL, refresh.LJ);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        EzListAdapter ezListAdapter;
        C0XGX<Key, Value> c0xgx;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        C850080XGh c850080XGh = this.l;
        c850080XGh.getClass();
        c850080XGh.LIZIZ = recyclerView;
        Class<?> cls = recyclerView.getClass();
        if (Intrinsics.areEqual(cls.getName(), "androidx.viewpager2.widget.ViewPager2$RecyclerViewImpl")) {
            try {
                Field declaredField = cls.getDeclaredField("this$0");
                declaredField.setAccessible(true);
                c850080XGh.LIZ = (ViewPager2) declaredField.get(recyclerView);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.ezl.ada.mul11.ezv", "trgvpag1", "java/lang/Throwable", ProfileManager.VERSION);
                c850080XGh.LIZ = null;
            }
        }
        ViewPager2 viewPager2 = c850080XGh.LIZ;
        if (viewPager2 != null) {
            viewPager2.registerOnPageChangeCallback(c850080XGh.LIZLLL);
        }
        LLLLIL();
        final C850030XGc<Key, Value> c850030XGc = this.i;
        if (c850030XGc != null) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if (layoutManager instanceof GridLayoutManager) {
                final GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
                final GridLayoutManager.SpanSizeLookup spanSizeLookup = gridLayoutManager.getSpanSizeLookup();
                gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: X.0XGf
                    @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                    public final int getSpanSize(int i) {
                        if (i < 0) {
                            return 1;
                        }
                        int iIntValue = c850030XGc.LIZIZ.LIZ.invoke(Integer.valueOf(i)).intValue();
                        if (c850030XGc.LIZJ && iIntValue == 0) {
                            GridLayoutManager gridLayoutManager2 = gridLayoutManager;
                            if (gridLayoutManager2 == null) {
                                return 1;
                            }
                            return gridLayoutManager2.getSpanCount();
                        }
                        GridLayoutManager.SpanSizeLookup spanSizeLookup2 = spanSizeLookup;
                        if (spanSizeLookup2 == null) {
                            return 1;
                        }
                        return spanSizeLookup2.getSpanSize(i);
                    }
                });
            }
        }
        final C850010XGa<Key, Value> c850010XGa = this.h;
        if (c850010XGa != null) {
            c850010XGa.LJ = recyclerView;
            RecyclerView.LayoutManager layoutManager2 = recyclerView.getLayoutManager();
            if (layoutManager2 instanceof GridLayoutManager) {
                final GridLayoutManager gridLayoutManager2 = (GridLayoutManager) layoutManager2;
                final GridLayoutManager.SpanSizeLookup spanSizeLookup2 = gridLayoutManager2.getSpanSizeLookup();
                gridLayoutManager2.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: X.0XGe
                    @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                    public final int getSpanSize(int i) {
                        if (i < 0) {
                            return 1;
                        }
                        int iIntValue = c850010XGa.LIZIZ.LIZ.invoke(Integer.valueOf(i)).intValue();
                        C850010XGa<Object, Object> c850010XGa2 = c850010XGa;
                        if (iIntValue >= 0) {
                            if (c850010XGa2.LIZJ && iIntValue == c850010XGa2.LIZ.getItemCount() - 1) {
                                GridLayoutManager gridLayoutManager3 = gridLayoutManager2;
                                if (gridLayoutManager3 == null) {
                                    return 1;
                                }
                                return gridLayoutManager3.getSpanCount();
                            }
                        } else {
                            c850010XGa2.getClass();
                        }
                        GridLayoutManager.SpanSizeLookup spanSizeLookup3 = spanSizeLookup2;
                        if (spanSizeLookup3 == null) {
                            return 1;
                        }
                        return spanSizeLookup3.getSpanSize(i);
                    }
                });
            }
        }
        ViewPager2 viewPager22 = this.l.LIZ;
        if (viewPager22 != null && (c0xgx = this.j) != null) {
            c0xgx.d = viewPager22;
            viewPager22.registerOnPageChangeCallback(c0xgx);
        }
        EzListPerformanceConfig ezListPerformanceConfig = this.b.LJ;
        if (ezListPerformanceConfig != null) {
            C850100XGj c850100XGj = this.k;
            c850100XGj.getClass();
            Integer num = ezListPerformanceConfig.LIZLLL;
            if (num != null) {
                num.intValue();
                if (c850100XGj.LIZJ == null) {
                    c850100XGj.LIZJ = new EzPreloadViewHolderAbility(ezListPerformanceConfig.LIZLLL.intValue(), recyclerView, c850100XGj.LIZ, ezListPerformanceConfig.LJ);
                }
                EzPreloadViewHolderAbility ezPreloadViewHolderAbility = c850100XGj.LIZJ;
                if (ezPreloadViewHolderAbility != null) {
                    RecyclerView.Adapter adapter = ezPreloadViewHolderAbility.b.getAdapter();
                    if ((adapter instanceof EzListAdapter) && (ezListAdapter = (EzListAdapter) adapter) != null) {
                        BuildersKt__Builders_commonKt.launch$default(ezPreloadViewHolderAbility, null, null, new EzPreloadViewHolderAbility$preCreateVH$1(ezListAdapter, ezPreloadViewHolderAbility, null), 3, null);
                    }
                }
                EzPreloadViewHolderAbility ezPreloadViewHolderAbility2 = c850100XGj.LIZJ;
                if (ezPreloadViewHolderAbility2 != null) {
                    ezPreloadViewHolderAbility2.b.addOnScrollListener(ezPreloadViewHolderAbility2);
                    ezPreloadViewHolderAbility2.b.setViewCacheExtension(ezPreloadViewHolderAbility2.h);
                }
            }
            if (!c850100XGj.LIZIZ) {
                c850100XGj.LIZIZ = true;
                Integer num2 = ezListPerformanceConfig.LIZ;
                if (num2 != null) {
                    recyclerView.setItemViewCacheSize(num2.intValue());
                }
                Boolean bool = ezListPerformanceConfig.LIZJ;
                if (bool != null) {
                    recyclerView.setHasFixedSize(bool.booleanValue());
                }
                Map<Class<? extends EzViewHolder<?>>, Integer> map = ezListPerformanceConfig.LIZIZ;
                if (map != null) {
                    Iterator<T> it = map.entrySet().iterator();
                    while (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        Object item = entry.getKey();
                        int iIntValue = ((Number) entry.getValue()).intValue();
                        HolderTypePoll realPool = getTypePool().getRealPool();
                        realPool.getClass();
                        Intrinsics.checkNotNullParameter(item, "item");
                        ArrayList arrayList = new ArrayList();
                        Iterator it2 = ((ArrayList) realPool.LIZ).iterator();
                        int i = 0;
                        while (it2.hasNext()) {
                            Object next = it2.next();
                            int i2 = i + 1;
                            if (i < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            if (Intrinsics.areEqual(((C850910XJm) next).LIZIZ, item)) {
                                arrayList.add(Integer.valueOf(i));
                            }
                            i = i2;
                        }
                        int size = arrayList.size();
                        if (size != 0) {
                            int i3 = iIntValue / size;
                            Iterator it3 = arrayList.iterator();
                            while (it3.hasNext()) {
                                recyclerView.getRecycledViewPool().setMaxRecycledViews(((Number) it3.next()).intValue(), i3);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // com.bytedance.ies.ezlist.adapter.multi.EzMultiTypeAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* bridge */ /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return onCreateViewHolder(viewGroup, i);
    }

    public void LLLLLILLIL(boolean z, boolean z2) {
        FooterState footerState;
        C850010XGa<Key, Value> c850010XGa = this.h;
        if (c850010XGa != null) {
            if (z2) {
                footerState = FooterState.LOAD_STATE_HAS_MORE;
            } else {
                footerState = FooterState.LOAD_STATE_NO_MORE;
            }
            c850010XGa.LIZ(footerState);
        }
    }

    public static void LLLLLLJ(C859030XgA c859030XgA, boolean z) {
        C850030XGc<Key, Value> c850030XGc = c859030XgA.i;
        if (c850030XGc != null && c850030XGc.LIZJ != z) {
            c850030XGc.LIZJ = z;
            if (c850030XGc.LIZJ) {
                c850030XGc.LIZ.notifyItemInserted(0);
            } else {
                c850030XGc.LIZ.notifyItemRemoved(0);
            }
        }
    }

    @Override // com.bytedance.ies.ezlist.adapter.multi.EzMultiTypeAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final EzViewHolder<Object> onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        LLLLIL();
        EzViewHolder<Object> ezViewHolderOnCreateViewHolder = super.onCreateViewHolder(parent, i);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type com.bytedance.ies.ezlist.adapter.EzListAdapter<kotlin.Any, kotlin.Any>");
        ezViewHolderOnCreateViewHolder.setAdapter(this);
        ezViewHolderOnCreateViewHolder.setParent$ezlist_release(this.c);
        LLLLIL();
        return ezViewHolderOnCreateViewHolder;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLLLL(boolean r5, boolean r6) {
        /*
            r4 = this;
            X.0XGa<Key, Value> r3 = r4.h
            if (r3 == 0) goto L32
            X.0XGc<Key, Value> r0 = r4.i
            if (r0 == 0) goto L33
            boolean r0 = r0.LIZJ
            r2 = 1
            if (r0 != r2) goto L33
        Ld:
            boolean r0 = r3.LIZJ
            if (r0 == r5) goto L32
            r3.LIZJ = r5
            if (r6 == 0) goto L32
            com.bytedance.ies.ezlist.adapter.EzListAdapter<Key, Value> r0 = r3.LIZ
            com.bytedance.ies.ezviewmodel.list.EzListViewModel<Key, Value> r0 = r0.e
            if (r0 != 0) goto L21
            java.lang.String r0 = "viewModel"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        L21:
            int r1 = r0.size()
            if (r2 == 0) goto L29
            int r1 = r1 + 1
        L29:
            boolean r0 = r3.LIZJ
            if (r0 == 0) goto L35
            com.bytedance.ies.ezlist.adapter.EzListAdapter<Key, Value> r0 = r3.LIZ
            r0.notifyItemInserted(r1)
        L32:
            return
        L33:
            r2 = 0
            goto Ld
        L35:
            com.bytedance.ies.ezlist.adapter.EzListAdapter<Key, Value> r0 = r3.LIZ
            r0.notifyItemRemoved(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ezlist.adapter.EzListAdapter.LLLLLL(boolean, boolean):void");
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0QZL] */
    public EzListAdapter(EzListConfig<Value> config, LifecycleOwner lifecycleOwner) {
        boolean z;
        Intrinsics.checkNotNullParameter(config, "config");
        this.b = config;
        this.c = lifecycleOwner;
        this.d = JobKt__JobKt.Job$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain());
        final AObjectS490S0100000_8 aObjectS490S0100000_8 = new AObjectS490S0100000_8(this, 7);
        ?? r2 = new ListUpdateCallback(this, aObjectS490S0100000_8) { // from class: X.0QZL
            public final RecyclerView.Adapter<?> a;
            public final Function0<Boolean> b;

            {
                Intrinsics.checkNotNullParameter(this, "adapter");
                Intrinsics.checkNotNullParameter(aObjectS490S0100000_8, "isHeaderShow");
                this.a = this;
                this.b = aObjectS490S0100000_8;
            }

            @Override // androidx.recyclerview.widget.ListUpdateCallback
            public final void onInserted(int i, int i2) {
                if (this.b.invoke().booleanValue()) {
                    i++;
                }
                this.a.notifyItemRangeInserted(i, i2);
            }

            @Override // androidx.recyclerview.widget.ListUpdateCallback
            public final void onRemoved(int i, int i2) {
                if (this.b.invoke().booleanValue()) {
                    i++;
                }
                this.a.notifyItemRangeRemoved(i, i2);
            }

            @Override // androidx.recyclerview.widget.ListUpdateCallback
            public final void onMoved(int i, int i2) {
                if (this.b.invoke().booleanValue()) {
                    i++;
                }
                if (this.b.invoke().booleanValue()) {
                    i2++;
                }
                this.a.notifyItemMoved(i, i2);
            }

            @Override // androidx.recyclerview.widget.ListUpdateCallback
            public final void onChanged(int i, int i2, Object obj) {
                if (this.b.invoke().booleanValue()) {
                    i++;
                }
                this.a.notifyItemRangeChanged(i, i2, obj);
            }
        };
        DiffUtil.ItemCallback<Value> itemCallback = config.LIZIZ;
        EzListPerformanceConfig ezListPerformanceConfig = config.LJ;
        if (ezListPerformanceConfig != null) {
            z = ezListPerformanceConfig.LJFF;
        } else {
            z = false;
        }
        this.g = new C0XKB<>(r2, itemCallback, lifecycleOwner, z);
        this.k = new C850100XGj(config.LJI);
        this.l = new C850080XGh();
        Class<? extends EzFooterViewHolder> cls = config.LIZJ;
        if (cls != null) {
            getTypePool().getRealPool().register(C850070XGg.class, cls, null);
            this.h = new C850010XGa<>(this, config.LJFF);
        }
        Class<? extends AbstractC565410Lzk> cls2 = config.LIZLLL;
        if (cls2 != null) {
            getTypePool().getRealPool().register(C850140XGn.class, cls2, null);
            this.i = new C850030XGc<>(this, config.LJFF);
        }
    }

    @Override // com.bytedance.ies.ezlist.adapter.multi.EzMultiTypeAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List list) {
        onBindViewHolder((EzViewHolder<Object>) viewHolder, i, (List<Object>) list);
    }

    @Override // com.bytedance.ies.ezlist.adapter.multi.EzMultiTypeAdapter
    public void onBindViewHolder(EzViewHolder<Object> holder, int i, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        LLLLIL();
        super.onBindViewHolder(holder, i, payloads);
        C0XGX<Key, Value> c0xgx = this.j;
        if (c0xgx != null && c0xgx.d == null) {
            c0xgx.LIZIZ(i);
        }
        LLLLIL();
    }
}
