package com.ss.android.ugc.aweme.kiwi.viewpager.internal;

import X.C0XH2;
import X.C2372909Bk;
import X.C383960Eul;
import X.C383970Eum;
import X.InterfaceC2373609Br;
import X.InterfaceC850180XGr;
import X.InterfaceC850250XGy;
import com.bytedance.ies.ezlist.paging.EzPagingConfig;
import com.bytedance.ies.ezlist.paging.EzPagingLoadType;
import com.bytedance.ies.ezlist.paging.EzPagingSource;
import com.ss.android.ugc.aweme.kiwi.viewpager.internal.QPagingFetcher;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* loaded from: classes14.dex */
public final class QPagingFetcher<Key, Value> implements CoroutineScope, InterfaceC2373609Br<Key, Value> {
    public final EzPagingSource<Key, Value> a;
    public final InterfaceC850250XGy<Value> b;
    public final EzPagingConfig<Key, Value> c;
    public final InterfaceC850180XGr<Value> d;
    public final C0XH2<Key> e;
    public boolean f;
    public final CoroutineContext g;
    public final MainCoroutineDispatcher h;

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.g;
    }

    @Override // X.InterfaceC2373609Br
    public final void release() {
        this.f = true;
        JobKt__JobKt.cancel$default(this.g, (CancellationException) null, 1, (Object) null);
    }

    @Override // X.InterfaceC2373609Br
    public final boolean LJ() {
        InterfaceC850180XGr<Value> interfaceC850180XGr = this.d;
        if (interfaceC850180XGr != null) {
            C383970Eum c383970Eum = new C383970Eum(EzPagingLoadType.LOAD_LATEST);
            c383970Eum.LIZ = this.a.getKey();
            interfaceC850180XGr.onEvent(c383970Eum);
        }
        this.e.LIZJ = EzPagingLoadType.LOAD_LATEST;
        BuildersKt__Builders_commonKt.launch$default(this, this.h, null, new QPagingFetcher$loadLatest$1$2(this, null), 2, null);
        return true;
    }

    @Override // X.InterfaceC2373609Br
    public final boolean LJFF() {
        InterfaceC850180XGr<Value> interfaceC850180XGr = this.d;
        if (interfaceC850180XGr != null) {
            C383970Eum c383970Eum = new C383970Eum(EzPagingLoadType.LOAD_MORE);
            c383970Eum.LIZ = this.a.getKey();
            interfaceC850180XGr.onEvent(c383970Eum);
        }
        this.e.LIZJ = EzPagingLoadType.LOAD_MORE;
        BuildersKt__Builders_commonKt.launch$default(this, this.h, null, new QPagingFetcher$loadMore$1$2(this, null), 2, null);
        return true;
    }

    public final void LIZJ(boolean z) {
        if (this.e.LJ.LIZ(true, false)) {
            this.e.LIZJ = null;
        }
        if (z) {
            this.e.LIZLLL = null;
        }
    }

    @Override // X.InterfaceC2373609Br
    public final boolean LIZ(boolean z) {
        InterfaceC850180XGr<Value> interfaceC850180XGr = this.d;
        if (interfaceC850180XGr != null) {
            C383970Eum c383970Eum = new C383970Eum(EzPagingLoadType.REFRESH);
            c383970Eum.LIZ = this.a.getKey();
            interfaceC850180XGr.onEvent(c383970Eum);
        }
        this.e.LIZJ = EzPagingLoadType.REFRESH;
        BuildersKt__Builders_commonKt.launch$default(this, this.h, null, new QPagingFetcher$refresh$1$2(this, null), 2, null);
        return true;
    }

    public final void LIZIZ(Throwable th, EzPagingLoadType ezPagingLoadType, Object obj) {
        this.e.LIZLLL = ezPagingLoadType;
        InterfaceC850180XGr<Value> interfaceC850180XGr = this.d;
        if (interfaceC850180XGr != null) {
            C383960Eul c383960Eul = new C383960Eul(th, ezPagingLoadType);
            c383960Eul.LIZ = obj;
            interfaceC850180XGr.onEvent(c383960Eul);
        }
    }

    public QPagingFetcher(final EzPagingSource dataSource, C2372909Bk pagingData, EzPagingConfig config, C2372909Bk pagingListener, C0XH2 state) {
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
        this.g = JobKt__JobKt.Job$default((Job) null, 1, (Object) null).plus(new CoroutineExceptionHandler(this, dataSource) { // from class: X.0XH4
            public final EzPagingSource<Key, Value> a;
            public final CoroutineExceptionHandler.Key b;
            public final /* synthetic */ QPagingFetcher<Key, Value> c;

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
                    QPagingFetcher<Key, Value> qPagingFetcher = this.c;
                    EzPagingLoadType ezPagingLoadType = qPagingFetcher.e.LIZJ;
                    Intrinsics.checkNotNull(ezPagingLoadType);
                    qPagingFetcher.LIZIZ(exception, ezPagingLoadType, this.a.getKey());
                }
                this.c.LIZJ(false);
            }
        });
        this.h = Dispatchers.getMain();
    }
}
