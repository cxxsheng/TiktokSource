package com.ss.android.ugc.aweme.im.group.impl.business.album.repo;

import X.C0LT3;
import X.C0LT6;
import X.C0LTB;
import X.C556930Lm4;
import com.GlobalProxyLancet;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes6.dex */
public final class SharedAlbumRepository implements C0LT3 {
    public final String a;
    public final CoroutineContext b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null));
    public final List<C556930Lm4> c;
    public final Lazy d;
    public long e;
    public boolean f;
    public boolean g;
    public final MutableStateFlow<C0LT6> h;

    @Override // X.C0LT3
    public final MutableStateFlow Nh0() {
        return this.h;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.b;
    }

    @Override // X.C0LT3
    public final boolean hasMore() {
        return this.f;
    }

    @Override // X.C0LT3
    public final boolean isLoading() {
        return this.g;
    }

    @Override // X.C0LT3
    public final List<C556930Lm4> wc() {
        return this.c;
    }

    public final void ni0() {
        LIZIZ(0L);
    }

    @Override // X.C0LT3
    public final void loadMore() {
        if (this.f) {
            LIZIZ(this.e);
        }
    }

    public final void LIZ(String str) {
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new SharedAlbumRepository$delete$1(this, str, null), 3, null);
    }

    public final void LIZIZ(long j) {
        boolean z = true;
        this.g = true;
        if (j != 0) {
            z = false;
        }
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new SharedAlbumRepository$loadData$1(this, j, z, null), 3, null);
    }

    public SharedAlbumRepository(String str, C0LTB c0ltb) {
        this.a = str;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(273));
        this.h = StateFlowKt.MutableStateFlow(null);
        if (c0ltb != null) {
            List<C556930Lm4> listLJFF = c0ltb.LJFF();
            if (listLJFF != null) {
                arrayList.addAll(listLJFF);
            }
            this.f = c0ltb.LJ();
            this.e = c0ltb.LJI();
        }
    }
}
