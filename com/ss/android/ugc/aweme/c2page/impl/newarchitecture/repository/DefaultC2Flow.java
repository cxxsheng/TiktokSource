package com.ss.android.ugc.aweme.c2page.impl.newarchitecture.repository;

import X.C09I5;
import X.C0ME0;
import X.C0ME1;
import X.C0ME2;
import X.C0ME3;
import X.C1B4T;
import X.C552230LeU;
import X.C552270LeY;
import X.C552300Leb;
import X.C554320Lhr;
import X.C554370Lhw;
import X.C555760LkB;
import X.C555770LkC;
import X.C569180MDx;
import X.C569200MDz;
import X.InterfaceC551120Lch;
import android.content.Context;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.aha.util.coroutines.ResultKt;
import com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow;
import com.ss.android.ugc.aweme.c2page.common.flow.RequestType;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.viewmodel.FlowAwemeSet;
import com.ss.android.ugc.aweme.o.c2feed.core.mob.C2RequestMethod;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class DefaultC2Flow extends C2FeedAbsFlow<C0ME0, C09I5<? extends C569200MDz>, FlowAwemeSet> implements C1B4T {
    public C0ME1 K;
    public final Lazy L;

    @Override // X.C1B4T
    public final void Gd0() {
        cl1();
        al1();
    }

    public final C0ME3 Xl1() {
        return (C0ME3) this.L.getValue();
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow
    public final String getEventType() {
        return Xl1().getScene().getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final C554370Lhw ql1() {
        final C0ME1 c0me1 = null;
        Object[] objArr = 0;
        if (Xl1().getArguments().LIZ.LIZIZ.LJIIJ) {
            final C0ME1 c0me12 = this.K;
            if (c0me12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("realRepository");
                c0me12 = null;
            }
            final Object[] objArr2 = objArr == true ? 1 : 0;
            return new FlowAwemeSet(c0me12, objArr2) { // from class: X.0MDy
                public final C0ME1 LJ;

                @Override // com.ss.android.ugc.aweme.feed.viewmodel.FlowAwemeSet, X.C554370Lhw
                public final void LIZLLL(List<Aweme> list) {
                    Intrinsics.checkNotNullParameter(list, "list");
                    super.LIZLLL(list);
                    this.LJ.LIZ().M70(new C0LOG(list), IDispatcher.EventType.NONE);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(objArr2);
                    Intrinsics.checkNotNullParameter(c0me12, "repository");
                    this.LJ = c0me12;
                }
            };
        }
        C0ME1 c0me13 = this.K;
        if (c0me13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("realRepository");
        } else {
            c0me1 = c0me13;
        }
        final DefaultFlowAwemeSet$1 defaultFlowAwemeSet$1 = (DefaultFlowAwemeSet$1) new Function1<Aweme, String>() { // from class: com.ss.android.ugc.aweme.c2page.impl.newarchitecture.repository.DefaultFlowAwemeSet$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ String invoke(Aweme aweme) {
                Aweme it = aweme;
                Intrinsics.checkNotNullParameter(it, "it");
                String aid = it.getAid();
                if (aid == null) {
                    return "";
                }
                return aid;
            }
        };
        return new FlowAwemeSet(c0me1, defaultFlowAwemeSet$1) { // from class: X.0MDy
            public final C0ME1 LJ;

            @Override // com.ss.android.ugc.aweme.feed.viewmodel.FlowAwemeSet, X.C554370Lhw
            public final void LIZLLL(List<Aweme> list) {
                Intrinsics.checkNotNullParameter(list, "list");
                super.LIZLLL(list);
                this.LJ.LIZ().M70(new C0LOG(list), IDispatcher.EventType.NONE);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(defaultFlowAwemeSet$1);
                Intrinsics.checkNotNullParameter(c0me1, "repository");
                this.LJ = c0me1;
            }
        };
    }

    @Override // X.C1B4T
    public final void Hm0(HashMap<String, Object> map) {
        rl1(map);
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow
    public final InterfaceC551120Lch Nl1(HashMap map) {
        return new C0ME0(RequestType.LOAD_MORE, map);
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow
    public final InterfaceC551120Lch Ol1(HashMap map) {
        return new C0ME0(RequestType.REFRESH, map);
    }

    public final List<Aweme> Yl1(List<? extends Aweme> list) {
        if (list == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return Xl1().getArguments().LIZ.LIZ.LJI.LIZJ.LIZ(list);
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow, X.AbstractC552260LeX
    public final void Fl1(List newData) {
        Intrinsics.checkNotNullParameter(newData, "newData");
        super.Fl1(newData);
        C0ME1 c0me1 = this.K;
        if (c0me1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("realRepository");
            c0me1 = null;
        }
        c0me1.LIZJ(newData);
        Xl1().M70(new C569180MDx(newData), IDispatcher.EventType.NONE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.Map] */
    @Override // com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow
    public final C09I5<? extends C569200MDz> Pl1(InterfaceC551120Lch interfaceC551120Lch) {
        C0ME0 requestParams = (C0ME0) interfaceC551120Lch;
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        HashMap<String, Object> map = requestParams.b;
        HashMap<String, Object> map2 = map;
        HashMap<String, Object> map3 = map;
        if (this.A.LIZJ.LIZ) {
            if (map == null) {
                map2 = new HashMap<>();
            }
            map2.put("first_request_prefetch", 1);
            map3 = map2;
        }
        C0ME1 c0me1 = this.K;
        C0ME1 c0me12 = c0me1;
        if (c0me1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("realRepository");
            c0me12 = null;
        }
        RequestType requestType = requestParams.a;
        HashMap<String, Object> mapEmptyMap = map3;
        if (map3 == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        return c0me12.LIZIZ(requestType, mapEmptyMap);
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow, com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void yl1(List<Aweme> list, boolean z) {
        Context context;
        List<Aweme> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) Yl1(list));
        if (mutableList.isEmpty() && (context = Xl1().getContext()) != null) {
            DuxToast.showText(context, "暂时没有更多了");
        }
        super.yl1(mutableList, z);
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow
    public final void Rl1(InterfaceC551120Lch requestParams, Object obj) {
        List mutableList;
        boolean z;
        List<Aweme> list;
        C09I5 response = (C09I5) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        if (ResultKt.LJ(response)) {
            C569200MDz c569200MDz = (C569200MDz) ResultKt.LIZJ(response);
            if (c569200MDz != null && (list = c569200MDz.LIZ) != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    C552300Leb.LJ((Aweme) it.next(), C2RequestMethod.LOAD_MORE.getValue());
                }
                mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
            } else {
                mutableList = null;
            }
            C569200MDz c569200MDz2 = (C569200MDz) ResultKt.LIZJ(response);
            if (c569200MDz2 != null) {
                z = c569200MDz2.LIZIZ;
            } else {
                z = false;
            }
            yl1(mutableList, z);
            return;
        }
        xl1();
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow
    /* renamed from: Sl1 */
    public final void Xl1(InterfaceC551120Lch requestParams, Object obj) {
        List mutableList;
        boolean z;
        List<Aweme> list;
        C09I5 response = (C09I5) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        if (ResultKt.LJ(response)) {
            C569200MDz c569200MDz = (C569200MDz) ResultKt.LIZJ(response);
            if (c569200MDz != null && (list = c569200MDz.LIZ) != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    C552300Leb.LJ((Aweme) it.next(), C2RequestMethod.REFRESH.getValue());
                }
                mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
            } else {
                mutableList = null;
            }
            C569200MDz c569200MDz2 = (C569200MDz) ResultKt.LIZJ(response);
            if (c569200MDz2 != null) {
                z = c569200MDz2.LIZIZ;
            } else {
                z = false;
            }
            Dl1(mutableList, z, false);
            return;
        }
        bC0();
    }

    @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void pl1(List<Aweme> list, boolean z, boolean z2) {
        super.pl1(CollectionsKt___CollectionsKt.toMutableList((Collection) Yl1(list)), true, false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultC2Flow(C552230LeU retryConfig, C552270LeY fastRefreshConfig, C555770LkC requestPoolConfig) {
        super(null, new C554320Lhr(true, true, false, false, 16), new C555760LkB(retryConfig, fastRefreshConfig, requestPoolConfig, false, false, 24));
        Intrinsics.checkNotNullParameter(retryConfig, "retryConfig");
        Intrinsics.checkNotNullParameter(fastRefreshConfig, "fastRefreshConfig");
        Intrinsics.checkNotNullParameter(requestPoolConfig, "requestPoolConfig");
        this.L = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 107));
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow, X.AbstractC552260LeX, com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final void Dl1(List<Aweme> list, boolean z, boolean z2) {
        Context context;
        List<Aweme> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) Yl1(list));
        if (mutableList.isEmpty() && (context = Xl1().getContext()) != null) {
            DuxToast.showText(context, "暂时没有更多了");
        }
        if (mutableList.isEmpty() && (!Xl1().getDataContext().isEmpty())) {
            bC0();
        } else {
            super.Dl1(mutableList, z, false);
        }
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow
    public final void Ul1(InterfaceC551120Lch interfaceC551120Lch, C2FeedAbsFlow flow, Object obj) {
        List<Aweme> listEmptyList;
        C09I5 response = (C09I5) obj;
        C0ME0 requestParams = (C0ME0) interfaceC551120Lch;
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(flow, "flow");
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        super.Ul1(requestParams, flow, response);
        C0ME1 c0me1 = this.K;
        if (c0me1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("realRepository");
            c0me1 = null;
        }
        C0ME3 c0me3LIZ = c0me1.LIZ();
        RequestType requestType = requestParams.a;
        C569200MDz c569200MDz = (C569200MDz) ResultKt.LIZJ(response);
        if (c569200MDz == null || (listEmptyList = c569200MDz.LIZ) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        c0me3LIZ.M70(new C0ME2(requestType, listEmptyList), IDispatcher.EventType.NONE);
    }
}
