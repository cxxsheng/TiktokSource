package com.ss.android.ugc.aweme.c2page.common.flow;

import X.AbstractC552260LeX;
import X.C0MEF;
import X.C1B9D;
import X.C552210LeS;
import X.C552220LeT;
import X.C552240LeV;
import X.C552300Leb;
import X.C554320Lhr;
import X.C555760LkB;
import X.InterfaceC551120Lch;
import X.InterfaceC552180LeP;
import androidx.lifecycle.ViewModelKt;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.android.ugc.aweme.feed.viewmodel.FlowAwemeSet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS538S0200000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.Job;

/* loaded from: classes6.dex */
public abstract class C2FeedAbsFlow<PARAM extends InterfaceC551120Lch, RESP, K extends FlowAwemeSet> extends AbstractC552260LeX<K> {
    public final C555760LkB A;
    public int B;
    public final List<InterfaceC552180LeP<PARAM, RESP, K>> C;
    public int D;
    public Job E;
    public Job F;
    public RESP G;
    public final NextLiveData<C0MEF> H;
    public final C552210LeS I;

    /* renamed from: J, reason: collision with root package name */
    public final C552220LeT f8794J;

    public void Ll1(HashMap<String, Object> map) {
    }

    public abstract PARAM Nl1(HashMap<String, Object> map);

    public abstract PARAM Ol1(HashMap<String, Object> map);

    public abstract RESP Pl1(PARAM param);

    public void Rl1(InterfaceC551120Lch requestParams, Object obj) {
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
    }

    /* renamed from: Sl1 */
    public void Xl1(InterfaceC551120Lch requestParams, Object obj) {
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
    }

    public void Vl1(RESP resp) {
    }

    public abstract String getEventType();

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public void ll1(HashMap<String, Object> map) {
    }

    public final int mV() {
        return this.D;
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public void fl1() {
        Job job = this.E;
        if (job != null && job.isActive()) {
            Job job2 = this.E;
            if (job2 != null) {
                Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
            }
            this.E = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public void jl1() {
        Job job = this.F;
        if (job != null && job.isActive()) {
            Job job2 = this.F;
            if (job2 != null) {
                Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
            }
            this.F = null;
        }
    }

    public final void Kl1() {
        if (this.A.LIZ.LIZLLL && this.a.LIZIZ && Intrinsics.areEqual(BaseDataFlowViewModel.this.e.getValue(), Boolean.FALSE) && BaseDataFlowViewModel.this.q) {
            kl1(MapsKt__MapsKt.hashMapOf(TuplesKt.to("req_from", "feed_loadmore")));
        }
    }

    public final void Il1(InterfaceC552180LeP<PARAM, RESP, K> handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        ((ArrayList) this.C).add(handler);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Ql1(final Function1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Il1(new InterfaceC552180LeP<InterfaceC551120Lch, Object, FlowAwemeSet>() { // from class: X.0Le1
            @Override // X.InterfaceC552180LeP
            public final void onRequestFailed(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
            }

            @Override // X.InterfaceC552180LeP
            public final void beforeRequest(C2FeedAbsFlow<InterfaceC551120Lch, Object, FlowAwemeSet> c2FeedAbsFlow, InterfaceC551120Lch interfaceC551120Lch) {
                C551130Lci.LIZIZ(c2FeedAbsFlow, interfaceC551120Lch);
            }

            @Override // X.InterfaceC552180LeP
            public final void afterLoadMoreSuccess(C2FeedAbsFlow<InterfaceC551120Lch, Object, FlowAwemeSet> flow, List<Aweme> list) {
                Intrinsics.checkNotNullParameter(flow, "flow");
            }

            @Override // X.InterfaceC552180LeP
            public final void afterRefreshSuccess(C2FeedAbsFlow<InterfaceC551120Lch, Object, FlowAwemeSet> flow, List<Aweme> list) {
                Intrinsics.checkNotNullParameter(flow, "flow");
            }

            @Override // X.InterfaceC552180LeP
            public final void beforeLoadMoreSuccess(C2FeedAbsFlow<InterfaceC551120Lch, Object, FlowAwemeSet> flow, List<Aweme> list) {
                Intrinsics.checkNotNullParameter(flow, "flow");
            }

            @Override // X.InterfaceC552180LeP
            public final void beforeRefreshSuccess(C2FeedAbsFlow<InterfaceC551120Lch, Object, FlowAwemeSet> flow, List<Aweme> list) {
                Intrinsics.checkNotNullParameter(flow, "flow");
                callback.invoke(list);
            }

            @Override // X.InterfaceC552180LeP
            public final void afterRequest(InterfaceC551120Lch interfaceC551120Lch, C2FeedAbsFlow<InterfaceC551120Lch, Object, FlowAwemeSet> c2FeedAbsFlow, Object obj) {
                C551130Lci.LIZ(c2FeedAbsFlow, interfaceC551120Lch);
            }

            @Override // X.InterfaceC552180LeP
            public final void processNewResponse(Object obj, C2FeedAbsFlow<InterfaceC551120Lch, Object, FlowAwemeSet> c2FeedAbsFlow, InterfaceC551120Lch interfaceC551120Lch) {
                C551130Lci.LIZJ(c2FeedAbsFlow, interfaceC551120Lch);
            }
        });
    }

    @Override // X.AbstractC552260LeX
    public void Fl1(List newData) {
        Intrinsics.checkNotNullParameter(newData, "newData");
        Iterator it = newData.iterator();
        while (it.hasNext()) {
            C552300Leb.LJ((Aweme) it.next(), "local_refresh");
        }
    }

    public void Tl1(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Iterator<InterfaceC552180LeP<PARAM, RESP, K>> it = this.C.iterator();
        while (it.hasNext()) {
            it.next().onRequestFailed(throwable);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public void kl1(HashMap<String, Object> map) {
        this.E = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), this.I, null, new C2FeedAbsFlow$doLoadMoreDownwards$1(this, map, null), 2, null);
    }

    public void Ml1(PARAM requestParams) {
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        Iterator it = ((ArrayList) this.C).iterator();
        while (it.hasNext()) {
            ((InterfaceC552180LeP) it.next()).beforeRequest(this, requestParams);
        }
        this.D++;
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public void ml1(HashMap<String, Object> map) {
        long jLongValue;
        Long l;
        Object obj = null;
        if (Gl1(map)) {
            if (map != null) {
                obj = map.get(this.w);
            }
            if ((obj instanceof Long) && (l = (Long) obj) != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = this.u.LIZ.LIZJ;
            }
            Kl1();
            this.x.postDelayed(new Runnable() { // from class: X.0LeQ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC552260LeX<FlowAwemeSet> abstractC552260LeX = this;
                    int i = abstractC552260LeX.y;
                    if (i > 0 && i < ((ArrayList) abstractC552260LeX.nl1()).size()) {
                        List<Aweme> listNl1 = this.nl1();
                        AbstractC552260LeX<FlowAwemeSet> abstractC552260LeX2 = this;
                        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) ((ArrayList) listNl1).subList(abstractC552260LeX2.y, ((ArrayList) abstractC552260LeX2.nl1()).size()));
                        this.Fl1(mutableList);
                        this.Dl1(mutableList, true, false);
                        return;
                    }
                    this.bC0();
                }
            }, jLongValue);
            return;
        }
        Ll1(map);
        this.F = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), this.f8794J.plus(new C552240LeV(new ALambdaS538S0200000_13(this, map, (HashMap<String, Object>) 2))), null, new C2FeedAbsFlow$doRefresh$2(this, map, null), 2, null);
    }

    public void Jl1(PARAM requestParams, RESP resp) {
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        Iterator it = ((ArrayList) this.C).iterator();
        while (it.hasNext()) {
            ((InterfaceC552180LeP) it.next()).afterRequest(requestParams, this, resp);
        }
        Vl1(resp);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public void yl1(List<Aweme> list, boolean z) {
        Iterator it = ((ArrayList) this.C).iterator();
        while (it.hasNext()) {
            ((InterfaceC552180LeP) it.next()).beforeLoadMoreSuccess(this, list);
        }
        super.yl1(list, z);
        Iterator it2 = ((ArrayList) this.C).iterator();
        while (it2.hasNext()) {
            ((InterfaceC552180LeP) it2.next()).afterLoadMoreSuccess(this, list);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object Wl1(PARAM r7, kotlin.coroutines.Continuation<? super RESP> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow$request$1
            if (r0 == 0) goto L4d
            r5 = r8
            com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow$request$1 r5 = (com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow$request$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L4d
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r1 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r3 = 1
            if (r0 == 0) goto L2e
            if (r0 != r3) goto L53
            java.lang.Object r7 = r5.L$1
            X.0Lch r7 = (X.InterfaceC551120Lch) r7
            java.lang.Object r0 = r5.L$0
            com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow r0 = (com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow) r0
            kotlin.ResultKt.throwOnFailure(r1)
        L2a:
            r0.Jl1(r7, r1)
            return r1
        L2e:
            kotlin.ResultKt.throwOnFailure(r1)
            r6.Ml1(r7)
            kotlinx.coroutines.CoroutineDispatcher r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow$request$response$1 r1 = new com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow$request$response$1
            r0 = 0
            r1.<init>(r6, r7, r0)
            r5.L$0 = r6
            r5.L$1 = r7
            r5.label = r3
            java.lang.Object r1 = kotlinx.coroutines.BuildersKt.withContext(r2, r1, r5)
            if (r1 != r4) goto L4b
            return r4
        L4b:
            r0 = r6
            goto L2a
        L4d:
            com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow$request$1 r5 = new com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow$request$1
            r5.<init>(r6, r8)
            goto L12
        L53:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow.Wl1(X.0Lch, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // X.AbstractC552260LeX, com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public void Dl1(List<Aweme> list, boolean z, boolean z2) {
        Iterator it = ((ArrayList) this.C).iterator();
        while (it.hasNext()) {
            ((InterfaceC552180LeP) it.next()).beforeRefreshSuccess(this, list);
        }
        super.Dl1(list, z, false);
        this.B = 0;
        Iterator it2 = ((ArrayList) this.C).iterator();
        while (it2.hasNext()) {
            ((InterfaceC552180LeP) it2.next()).afterRefreshSuccess(this, list);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void Ul1(InterfaceC551120Lch requestParams, C2FeedAbsFlow flow, Object obj) {
        Intrinsics.checkNotNullParameter(flow, "flow");
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        this.G = obj;
        Iterator it = ((ArrayList) this.C).iterator();
        while (it.hasNext()) {
            ((InterfaceC552180LeP) it.next()).processNewResponse(obj, flow, requestParams);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2FeedAbsFlow(C1B9D c1b9d, C554320Lhr config, C555760LkB c2Config) {
        Aweme aweme;
        super(config, c2Config);
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(c2Config, "c2Config");
        this.A = c2Config;
        this.C = new ArrayList();
        this.H = new NextLiveData<>();
        if (c1b9d != null && (aweme = c1b9d.b) != null) {
            pl1(CollectionsKt__CollectionsKt.mutableListOf(aweme), true, false);
        }
        CoroutineExceptionHandler.Key key = CoroutineExceptionHandler.Key;
        this.I = new C552210LeS(key, this);
        this.f8794J = new C552220LeT(key, this);
    }
}
