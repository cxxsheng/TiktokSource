package com.bytedance.ies.ezlist.paging;

import X.C0XH2;
import X.C0XK7;
import X.C383960Eul;
import X.C850190XGs;
import X.InterfaceC850180XGr;
import X.InterfaceC850250XGy;
import com.bytedance.ies.ezlist.paging.EzPagingFetcher;
import com.bytedance.ies.ezlist.paging.EzPagingLoadType;
import com.bytedance.ies.ezlist.paging.EzPagingSource;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes14.dex */
public final class EzPagingFetcher<Key, Value> extends C850190XGs<Key> implements CoroutineScope {
    public final EzPagingSource<Key, Value> a;
    public final InterfaceC850250XGy<Value> b;
    public final EzPagingConfig<Key, Value> c;
    public final InterfaceC850180XGr<Value> d;
    public final C0XH2<Key> e;
    public final CoroutineContext f;
    public final MainCoroutineDispatcher g;
    public String h;
    public Job i;
    public boolean j;

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.f;
    }

    public final void LJ(boolean z) {
        if (this.e.LJ.LIZ(true, false)) {
            this.e.LIZJ = null;
        }
        if (z) {
            this.e.LIZLLL = null;
        }
    }

    public final boolean LIZLLL(boolean z) {
        if (z && !this.e.LJ.LIZ(false, true)) {
            return false;
        }
        this.i = BuildersKt__Builders_commonKt.launch$default(this, this.g, null, new EzPagingFetcher$refresh$1$1(this, z, null), 2, null);
        return true;
    }

    public final boolean LIZ(boolean z, int i) {
        if (z && !this.e.LJ.LIZ(false, true)) {
            return false;
        }
        if (!this.e.LIZIZ()) {
            if (this.j) {
                LJ(false);
            }
            return false;
        }
        this.i = BuildersKt__Builders_commonKt.launch$default(this, this.g, null, new EzPagingFetcher$loadLatest$1$1(this, z, i, null), 2, null);
        return true;
    }

    public final boolean LIZIZ(boolean z, int i) {
        if (z && !this.e.LJ.LIZ(false, true)) {
            return false;
        }
        if (!this.e.LIZ()) {
            if (this.j) {
                LJ(false);
            }
            return false;
        }
        this.i = BuildersKt__Builders_commonKt.launch$default(this, this.g, null, new EzPagingFetcher$loadMore$1$1(this, z, i, null), 2, null);
        return true;
    }

    public final void LIZJ(Throwable th, EzPagingLoadType ezPagingLoadType, Object obj) {
        this.e.LIZLLL = ezPagingLoadType;
        InterfaceC850180XGr<Value> interfaceC850180XGr = this.d;
        if (interfaceC850180XGr != null) {
            C383960Eul c383960Eul = new C383960Eul(th, ezPagingLoadType);
            c383960Eul.LIZ = null;
            interfaceC850180XGr.onEvent(c383960Eul);
        }
    }

    public EzPagingFetcher(final EzPagingSource dataSource, C0XK7 pagingData, EzPagingConfig config, InterfaceC850180XGr pagingListener, C0XH2 state) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        Intrinsics.checkNotNullParameter(pagingData, "pagingData");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(pagingListener, "pagingListener");
        Intrinsics.checkNotNullParameter(state, "state");
        this.a = dataSource;
        this.b = pagingData;
        this.c = config;
        this.d = pagingListener;
        this.e = state;
        this.f = SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(new CoroutineExceptionHandler(this, dataSource) { // from class: X.0XH5
            public final EzPagingSource<Key, Value> a;
            public final CoroutineExceptionHandler.Key b;
            public final /* synthetic */ EzPagingFetcher<Key, Value> c;

            @Override // kotlin.coroutines.CoroutineContext.Element
            public final CoroutineContext.Key getKey() {
                return this.b;
            }

            @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
            public final <E extends CoroutineContext.Element> E get(CoroutineContext.Key<E> key) {
                return (E) CoroutineExceptionHandler.DefaultImpls.get(this, key);
            }

            @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
            public final CoroutineContext minusKey(CoroutineContext.Key<?> key) {
                return CoroutineExceptionHandler.DefaultImpls.minusKey(this, key);
            }

            @Override // kotlin.coroutines.CoroutineContext
            public final CoroutineContext plus(CoroutineContext coroutineContext) {
                return CoroutineExceptionHandler.DefaultImpls.plus(this, coroutineContext);
            }

            @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
            public final <R> R fold(R r, Function2<? super R, ? super CoroutineContext.Element, ? extends R> function2) {
                return (R) CoroutineExceptionHandler.DefaultImpls.fold(this, r, function2);
            }

            {
                Intrinsics.checkNotNullParameter(dataSource, "dataSource");
                this.c = this;
                this.a = dataSource;
                this.b = CoroutineExceptionHandler.Key;
            }

            @Override // kotlinx.coroutines.CoroutineExceptionHandler
            public final void handleException(CoroutineContext context, Throwable exception) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(exception, "exception");
                if (this.c.e.LIZJ != null) {
                    EzPagingFetcher<Key, Value> ezPagingFetcher = this.c;
                    EzPagingLoadType ezPagingLoadType = ezPagingFetcher.e.LIZJ;
                    Intrinsics.checkNotNull(ezPagingLoadType);
                    ezPagingFetcher.LIZJ(exception, ezPagingLoadType, null);
                }
                this.c.LJ(false);
            }
        });
        this.g = Dispatchers.getMain().getImmediate();
        this.h = "ezlist_unknown_scene";
    }
}
