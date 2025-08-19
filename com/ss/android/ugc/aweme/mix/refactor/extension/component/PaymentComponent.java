package com.ss.android.ugc.aweme.mix.refactor.extension.component;

import X.C1351710lAc;
import X.C1681230tk6;
import X.C1693640u47;
import X.C1693980u4f;
import X.C1694070u4o;
import X.C1694520u5X;
import X.C1694890u68;
import X.C1695620u7J;
import X.C1696450u8e;
import X.C1696590u8s;
import X.C1697760uAl;
import X.C1699660uDp;
import X.C510160Jsp;
import X.C619802Nd;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStatisStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.android.ugc.aweme.feed.viewmodel.FlowAwemeSet;
import com.ss.android.ugc.aweme.feed.widget.LoadMoreFrameLayout;
import com.ss.android.ugc.aweme.mix.api.CompilationFlow;
import com.ss.android.ugc.aweme.mix.api.Source;
import com.ss.android.ugc.aweme.mix.refactor.extension.component.PaymentComponent;
import com.ss.android.ugc.aweme.mix.refactor.inner.CompilationInnerPageFragment;
import com.ss.android.ugc.aweme.mix.refactor.param.CompilationPageParam;
import com.ss.android.ugc.aweme.payment.mix.MixPaymentSetting;
import com.ss.android.ugc.aweme.payment.util.AdChargeMonitor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.LongRange;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public final class PaymentComponent extends AbsCompilationComponent {
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public boolean h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaymentComponent(IDetailFeedContext<CompilationPageParam> detailFeedContext) {
        super(detailFeedContext);
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 596));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 595));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(detailFeedContext, 630));
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [T, X.0u98] */
    public final void LJIIIZ(final String str, final List list) {
        final CompilationFlow compilationFlowLIZ;
        String str2;
        Aweme second;
        MixStruct mixInfo;
        MixStatisStruct mixStatisStruct;
        C1699660uDp c1699660uDpLJFF = LJFF();
        if (c1699660uDpLJFF != null && (compilationFlowLIZ = c1699660uDpLJFF.LIZ()) != null) {
            HashMap<String, Object> map = new HashMap<>();
            map.put("is_from_payment_success", Boolean.TRUE);
            final Ref.LongRef longRef = new Ref.LongRef();
            longRef.element = -1L;
            Pair<Source, Aweme> value = LIZLLL().c.getValue();
            if (value != null && (second = value.getSecond()) != null && (mixInfo = second.getMixInfo()) != null && (mixStatisStruct = mixInfo.statis) != null) {
                long j = mixStatisStruct.currentEpisode;
                longRef.element = j;
                compilationFlowLIZ.w = j;
            }
            if (compilationFlowLIZ.E < list.size()) {
                compilationFlowLIZ.E = list.size();
            }
            Pair[] pairArr = new Pair[2];
            pairArr[0] = TuplesKt.to(Scene.SCENE_SERVICE, "load_multiple_mix_video");
            if (str == null) {
                str2 = "";
            } else {
                str2 = str;
            }
            pairArr[1] = TuplesKt.to("charge_aid", str2);
            C1695620u7J.LIZIZ.LJIILIIL(null, MapsKt__MapsKt.mutableMapOf(pairArr));
            compilationFlowLIZ.qU(map);
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = new Observer() { // from class: X.0u98
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    C554370Lhw c554370Lhw;
                    Collection collection;
                    Integer numJl1;
                    C554370Lhw c554370Lhw2 = (C554370Lhw) obj;
                    PaymentComponent paymentComponent = this.a;
                    if (paymentComponent.h) {
                        AbstractC554380Lhx<T> abstractC554380Lhx = null;
                        if (c554370Lhw2 != null) {
                            abstractC554380Lhx = c554370Lhw2.LIZJ.LIZIZ;
                        }
                        if (abstractC554380Lhx instanceof C554420Li1) {
                            paymentComponent.h = false;
                            Observer<FlowAwemeSet> observer = objectRef.element;
                            if (observer != null) {
                                compilationFlowLIZ.ol1().removeObserver(observer);
                            }
                            long j2 = longRef.element;
                            if (j2 > 0 && (numJl1 = compilationFlowLIZ.Jl1(j2)) != null) {
                                PaymentComponent paymentComponent2 = this.a;
                                final int iIntValue = numJl1.intValue();
                                final VerticalViewPager verticalViewPagerLJFF = paymentComponent2.getDetailFeedContext().getFeedContext().feedViewPagerContext().LJFF();
                                if ((verticalViewPagerLJFF instanceof VerticalViewPager) && verticalViewPagerLJFF != null) {
                                    TimonTransmit.android_view_View_post(verticalViewPagerLJFF, new Runnable() { // from class: X.0i4U
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            verticalViewPagerLJFF.LJJIL(iIntValue, false);
                                        }
                                    });
                                }
                            }
                            LiveData liveDataOl1 = compilationFlowLIZ.ol1();
                            if (liveDataOl1 != null && (c554370Lhw = (C554370Lhw) liveDataOl1.getValue()) != null && (collection = c554370Lhw.LIZIZ) != null) {
                                List<Integer> list2 = list;
                                ArrayList arrayList = new ArrayList();
                                Iterator it = ((ArrayList) collection).iterator();
                                while (it.hasNext()) {
                                    Object next = it.next();
                                    if (list2.contains(Integer.valueOf((int) C1694890u68.LJFF((Aweme) next)))) {
                                        arrayList.add(next);
                                    }
                                }
                                if (!arrayList.isEmpty()) {
                                    CompilationFlow compilationFlow = compilationFlowLIZ;
                                    Iterator it2 = arrayList.iterator();
                                    while (it2.hasNext()) {
                                        Aweme aweme = (Aweme) it2.next();
                                        C1697760uAl c1697760uAl = C1697760uAl.LIZIZ;
                                        if (c1697760uAl.LJIIZILJ(aweme)) {
                                            C1694070u4o.LIZJ(true, Boolean.valueOf(c1697760uAl.LJIILLIIL(aweme)), aweme, null, null, compilationFlow.u, null);
                                        } else if (C1694520u5X.LIZIZ.LJIIJJI(aweme)) {
                                            AdChargeMonitor adChargeMonitor = AdChargeMonitor.LIZ;
                                            String str3 = compilationFlow.u;
                                            String mixId = aweme.getMixId();
                                            Intrinsics.checkNotNullExpressionValue(mixId, "getMixId(...)");
                                            adChargeMonitor.LIZIZ(aweme, str3, mixId, "mix payAfterRefresh");
                                        }
                                    }
                                    return;
                                }
                            }
                            PaymentComponent paymentComponent3 = this.a;
                            String str4 = str;
                            String str5 = compilationFlowLIZ.u;
                            paymentComponent3.getClass();
                            PaymentComponent.LJIIIIZZ(str4, str5, "mix payAfterRefresh, newAwemes isNullOrEmpty");
                        }
                    }
                }
            };
            Observer observer = new Observer() { // from class: X.0u99
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    PaymentComponent paymentComponent = this.a;
                    if (paymentComponent.h) {
                        paymentComponent.h = false;
                        PaymentComponent.LJIIIIZZ(str, compilationFlowLIZ.u, "mix payAfterRefresh, request error");
                    }
                }
            };
            LifecycleOwner fragmentP = getDetailFeedContext().getFeedContext().getFragmentP();
            if (fragmentP != null) {
                compilationFlowLIZ.ol1().observe(fragmentP, (androidx.lifecycle.Observer) objectRef.element);
                BaseDataFlowViewModel.this.i.observe(fragmentP, observer);
            }
            this.h = true;
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent, com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void afterOnViewCreated(View view, Bundle bundle) {
        NextLiveData<C1693980u4f> nextLiveData;
        NextLiveData<C1351710lAc> nextLiveData2;
        NextLiveData<C1693640u47> nextLiveData3;
        NextLiveData<C1696450u8e> nextLiveData4;
        Intrinsics.checkNotNullParameter(view, "view");
        if (MixPaymentSetting.LIZ()) {
            C1696590u8s c1696590u8s = (C1696590u8s) this.e.getValue();
            if (c1696590u8s != null && (nextLiveData4 = c1696590u8s.a) != null) {
                nextLiveData4.observe(getDetailFeedContext().getActivity(), new C510160Jsp(new ALambdaS917S0100000_33(this, 417)));
            }
            C1681230tk6 c1681230tk6 = (C1681230tk6) this.f.getValue();
            if (c1681230tk6 != null && (nextLiveData3 = c1681230tk6.b) != null) {
                nextLiveData3.observe(getDetailFeedContext().getActivity(), new C510160Jsp(new ALambdaS917S0100000_33(this, 418)));
            }
        }
        if (MixPaymentSetting.LIZ()) {
            C1696590u8s c1696590u8s2 = (C1696590u8s) this.e.getValue();
            if (c1696590u8s2 != null && (nextLiveData2 = c1696590u8s2.b) != null) {
                nextLiveData2.observe(getDetailFeedContext().getActivity(), new C510160Jsp(new Function1<C1351710lAc, Unit>() { // from class: com.ss.android.ugc.aweme.mix.refactor.extension.component.PaymentComponent$observeLoginResult$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(C1351710lAc c1351710lAc) {
                        Integer numValueOf;
                        C1699660uDp c1699660uDpLJFF;
                        CompilationFlow compilationFlowLIZ;
                        if (c1351710lAc != null) {
                            FragmentActivity fragmentActivityLIZ = this.this$0.LIZ();
                            if (fragmentActivityLIZ != null) {
                                numValueOf = Integer.valueOf(fragmentActivityLIZ.hashCode());
                            } else {
                                numValueOf = null;
                            }
                            if (TextUtils.equals(null, String.valueOf(numValueOf))) {
                                Aweme awemeLIZJ = this.this$0.LIZJ();
                                if (awemeLIZJ != null && (c1699660uDpLJFF = this.this$0.LJFF()) != null && (compilationFlowLIZ = c1699660uDpLJFF.LIZ()) != null) {
                                    compilationFlowLIZ.al1();
                                    compilationFlowLIZ.bl1();
                                    Boolean value = compilationFlowLIZ.e.getValue();
                                    Boolean bool = Boolean.TRUE;
                                    if (Intrinsics.areEqual(value, bool)) {
                                        compilationFlowLIZ.gl1();
                                        C619802Nd.LIZ(compilationFlowLIZ.e, Boolean.FALSE);
                                    }
                                    if (Intrinsics.areEqual(compilationFlowLIZ.f.getValue(), bool)) {
                                        compilationFlowLIZ.hl1();
                                        C619802Nd.LIZ(compilationFlowLIZ.f, Boolean.FALSE);
                                    }
                                    Integer numValueOf2 = Integer.valueOf(((ArrayList) compilationFlowLIZ.nl1()).indexOf(awemeLIZJ));
                                    int iIntValue = numValueOf2.intValue();
                                    boolean z = false;
                                    if (iIntValue >= 0 && iIntValue + 1 < ((ArrayList) compilationFlowLIZ.nl1()).size()) {
                                        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) ((ArrayList) compilationFlowLIZ.nl1()).subList(0, numValueOf2.intValue() + 1));
                                        if (!mutableList.isEmpty()) {
                                            compilationFlowLIZ.y = new LongRange(compilationFlowLIZ.y.getFirst(), C1694890u68.LJFF((Aweme) CollectionsKt___CollectionsKt.last(mutableList)) - 1);
                                            if (mutableList.size() < ((ArrayList) compilationFlowLIZ.nl1()).size() || BaseDataFlowViewModel.this.q) {
                                                z = true;
                                            }
                                            compilationFlowLIZ.Dl1(mutableList, z, BaseDataFlowViewModel.this.r);
                                        }
                                    }
                                }
                                boolean z2 = this.this$0.getDetailFeedContext().getFeedContext().getFragmentP() instanceof CompilationInnerPageFragment;
                                LoadMoreFrameLayout loadMoreFrameLayout = (LoadMoreFrameLayout) this.this$0.g.getValue();
                                if (loadMoreFrameLayout != null) {
                                    loadMoreFrameLayout.LJIIIZ();
                                }
                            }
                        }
                        return Unit.INSTANCE;
                    }
                }));
            }
            C1681230tk6 c1681230tk62 = (C1681230tk6) this.f.getValue();
            if (c1681230tk62 != null && (nextLiveData = c1681230tk62.f) != null) {
                nextLiveData.observe(getDetailFeedContext().getActivity(), new C510160Jsp(new ALambdaS917S0100000_33(this, 416)));
            }
        }
    }

    public static void LJIIIIZZ(String str, String str2, String str3) {
        Aweme awemeById = AwemeService.LJIJI().getAwemeById(str);
        if (awemeById == null) {
            return;
        }
        if (C1697760uAl.LIZIZ.LJIIZILJ(awemeById)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mix_");
            sb.append(awemeById.getMixId());
            C1694070u4o.LIZJ(false, Boolean.FALSE, null, null, null, str2, StringBuilderCache.release(sb));
            return;
        }
        if (!C1694520u5X.LIZIZ.LJIIJJI(awemeById)) {
            return;
        }
        String mixId = awemeById.getMixId();
        Intrinsics.checkNotNullExpressionValue(mixId, "getMixId(...)");
        AdChargeMonitor.LIZ(102, -1, awemeById, str2, mixId, str3, null);
    }
}
