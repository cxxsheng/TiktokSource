package com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.performance;

import X.AbstractC552260LeX;
import X.C098S;
import X.C0G0D;
import X.C1252150ia2;
import X.C1748690vUu;
import X.C1B63;
import X.C1B8J;
import X.C1BBR;
import X.C1BBY;
import X.C2204521B9r;
import X.C554370Lhw;
import X.InterfaceC551120Lch;
import X.InterfaceC552180LeP;
import Y.ACallableS110S0200000_13;
import Y.AObjectS151S0100000_13;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.c2page.common.c2_image.ab.C2ImageDiskCacheOpt;
import com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.android.ugc.aweme.feed.viewmodel.FlowAwemeSet;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.exp.C2FeedDiskCacheOpt;
import com.ss.ugc.aweme.FallCardStruct;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.reflect.KClass;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes6.dex */
public final class CommonDiskCacheComponent extends C1B8J {
    public long g;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 103));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 102));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 105));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(56));
    public final AObjectS151S0100000_13 f = new AObjectS151S0100000_13(this, 14);
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 104));
    public volatile List<? extends Aweme> i = CollectionsKt__CollectionsKt.emptyList();

    public final int LJJIIZI() {
        return ((Number) this.h.getValue()).intValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C1B8J
    public final void LJJ() {
        List list;
        MutableLiveData mutableLiveDataOl1;
        C554370Lhw c554370Lhw;
        if (!((Boolean) C2FeedDiskCacheOpt.LIZJ.getValue()).booleanValue()) {
            BaseDataFlowViewModel baseDataFlowViewModel = (BaseDataFlowViewModel) this.b.getValue();
            if (baseDataFlowViewModel != null && (mutableLiveDataOl1 = baseDataFlowViewModel.ol1()) != null && (c554370Lhw = (C554370Lhw) mutableLiveDataOl1.getValue()) != null) {
                list = c554370Lhw.LIZIZ;
            } else {
                list = null;
            }
            LJJIJ(list);
            if (((Boolean) this.d.getValue()).booleanValue()) {
                LJJIJL();
            } else {
                LJJIJIIJI();
            }
        }
    }

    public final void LJJIJIIJI() {
        List<C2ItemViewHolder> listLJI;
        C1B63 c1b63 = LJIILIIL().getViewContext().LIZ;
        Integer numValueOf = null;
        if (c1b63 != null && (listLJI = c1b63.LJI()) != null) {
            Iterator<T> it = listLJI.iterator();
            if (it.hasNext()) {
                numValueOf = Integer.valueOf(((RecyclerView.ViewHolder) it.next()).getAdapterPosition());
                while (it.hasNext()) {
                    Integer numValueOf2 = Integer.valueOf(((RecyclerView.ViewHolder) it.next()).getAdapterPosition());
                    if (numValueOf.compareTo(numValueOf2) > 0) {
                        numValueOf = numValueOf2;
                    }
                }
            }
        }
        int iLJI = C0G0D.LJI(numValueOf);
        ArrayList arrayList = new ArrayList();
        int iLJJIIZI = LJJIIZI() + iLJI;
        while (iLJI < iLJJIIZI) {
            Aweme aweme = (Aweme) CollectionsKt___CollectionsKt.getOrNull(LJIILIIL().getDataContext(), iLJI);
            if (aweme != null && LJJIIJZLJL(aweme)) {
                arrayList.add(aweme);
            }
            iLJI++;
        }
        LJJIJIIJIL(arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJIJL() {
        MutableLiveData mutableLiveDataOl1;
        C554370Lhw c554370Lhw;
        List<C2ItemViewHolder> listLJI;
        C1B63 c1b63 = LJIILIIL().getViewContext().LIZ;
        Integer numValueOf = null;
        if (c1b63 != null && (listLJI = c1b63.LJI()) != null) {
            Iterator<T> it = listLJI.iterator();
            if (it.hasNext()) {
                numValueOf = Integer.valueOf(((RecyclerView.ViewHolder) it.next()).getAdapterPosition());
                while (it.hasNext()) {
                    Integer numValueOf2 = Integer.valueOf(((RecyclerView.ViewHolder) it.next()).getAdapterPosition());
                    if (numValueOf.compareTo(numValueOf2) > 0) {
                        numValueOf = numValueOf2;
                    }
                }
            }
        }
        int iLJI = C0G0D.LJI(numValueOf);
        BaseDataFlowViewModel baseDataFlowViewModel = (BaseDataFlowViewModel) this.b.getValue();
        if (baseDataFlowViewModel != null && (mutableLiveDataOl1 = baseDataFlowViewModel.ol1()) != null && (c554370Lhw = (C554370Lhw) mutableLiveDataOl1.getValue()) != null) {
            Collection collection = c554370Lhw.LIZIZ;
            ArrayList arrayList = new ArrayList();
            Iterator it2 = ((ArrayList) collection).iterator();
            int i = 0;
            while (it2.hasNext()) {
                Object next = it2.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                Aweme aweme = (Aweme) next;
                if (i >= iLJI && !aweme.isLive()) {
                    arrayList.add(next);
                }
                i = i2;
            }
            if (arrayList.size() < LJJIIZI()) {
                return;
            }
            List<E> list = c554370Lhw.LIZIZ;
            AbstractC552260LeX abstractC552260LeX = (AbstractC552260LeX) this.b.getValue();
            Intrinsics.checkNotNull(abstractC552260LeX);
            Object orNull = CollectionsKt___CollectionsKt.getOrNull(list, abstractC552260LeX.y);
            Iterator it3 = arrayList.iterator();
            int i3 = 0;
            while (true) {
                if (it3.hasNext()) {
                    if (it3.next() == orNull) {
                        break;
                    } else {
                        i3++;
                    }
                } else {
                    i3 = -1;
                    break;
                }
            }
            int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(i3, 0);
            if (LJJIIZI() + iCoerceAtLeast > arrayList.size()) {
                iCoerceAtLeast = arrayList.size() - LJJIIZI();
            }
            LJJIJIIJIL(arrayList.subList(iCoerceAtLeast, LJJIIZI() + iCoerceAtLeast));
        }
    }

    public static boolean LJJIIJZLJL(Aweme aweme) {
        Map<Object, KClass<? extends C2Section>> map = C2204521B9r.LIZ;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        FallCardStruct fallCardStruct = aweme.fallCardStruct;
        if (fallCardStruct != null && fallCardStruct.isTidy) {
            return false;
        }
        if ((C2204521B9r.LJII(aweme) || C2204521B9r.LJIIIIZZ(aweme)) && !Intrinsics.areEqual(aweme.getOtherParam("NOT_CACHE"), Boolean.TRUE)) {
            return true;
        }
        return false;
    }

    public final void LJJIJIIJIL(List<? extends Aweme> list) {
        this.g = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!this.i.contains(obj)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        this.i = list;
        C2ImageDiskCacheOpt c2ImageDiskCacheOpt = C2ImageDiskCacheOpt.LIZ;
        String value = LJIILIIL().getScene().getValue();
        c2ImageDiskCacheOpt.getClass();
        if (C2ImageDiskCacheOpt.LIZIZ(value)) {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new CommonDiskCacheComponent$storeCacheValue$3(this, list, null), 2, null);
        }
        Task.callInBackground(new ACallableS110S0200000_13(list, this, 0));
    }

    public final void LJJIJIL(List<? extends Aweme> list) {
        LJJIJ(list);
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                it.next();
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (LJJIIJZLJL((Aweme) obj)) {
                    arrayList.add(obj);
                }
            }
            int iMin = Math.min(arrayList.size(), LJJIIZI());
            if (iMin <= 0) {
                return;
            }
            LJJIJIIJIL(arrayList.subList(0, iMin));
        }
    }

    public final void LJJIJ(List<? extends Aweme> list) {
        Boolean boolValueOf;
        int i = 0;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                Aweme aweme = (Aweme) obj;
                Map<Object, KClass<? extends C2Section>> map = C2204521B9r.LIZ;
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                FallCardStruct fallCardStruct = aweme.fallCardStruct;
                if (fallCardStruct != null && fallCardStruct.isTidy) {
                    arrayList.add(obj);
                }
            }
            boolValueOf = Boolean.valueOf(C1748690vUu.LIZIZ(arrayList));
        } else {
            boolValueOf = null;
        }
        boolean zLIZIZ = C098S.LIZIZ(boolValueOf);
        C1BBY pageMobInfo = C1BBR.LJII(this);
        if (list == null || list.isEmpty()) {
            i = 1;
        }
        Intrinsics.checkNotNullParameter(pageMobInfo, "pageMobInfo");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        C1BBR.LIZIZ(eventMapBuilderNewBuilder, pageMobInfo);
        eventMapBuilderNewBuilder.appendParam("is_tidy", zLIZIZ ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("is_empty", i);
        C1252150ia2.LIZ(AppContextManager.INSTANCE.getApplicationContext());
        eventMapBuilderNewBuilder.appendParam("is_new", C1252150ia2.LIZ ? 1 : 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("c2_try_store_cache", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.mob.MobEventsKt", "com.ss.android.ugc.aweme.c2page.impl.newarchitecture.mob.MobEventsKt", "c2MobTryStoreCache", "(Lcom/ss/android/ugc/aweme/c2page/common/newarchitecture/mob/PageMobInfo;ZZ)V", ProfileManager.VERSION);
    }

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        C2FeedAbsFlow c2FeedAbsFlow;
        Intrinsics.checkNotNullParameter(view, "view");
        if (((Boolean) C2FeedDiskCacheOpt.LIZJ.getValue()).booleanValue()) {
            LifecycleOwner viewLifecycleOwner = LJIILIIL().getFragment().getViewLifecycleOwner();
            AbstractC552260LeX abstractC552260LeX = (AbstractC552260LeX) this.b.getValue();
            if ((abstractC552260LeX instanceof C2FeedAbsFlow) && (c2FeedAbsFlow = (C2FeedAbsFlow) abstractC552260LeX) != null) {
                c2FeedAbsFlow.H.observe(viewLifecycleOwner, this.f);
                c2FeedAbsFlow.Il1(new InterfaceC552180LeP<InterfaceC551120Lch, Object, FlowAwemeSet>() { // from class: X.0Le4
                    @Override // X.InterfaceC552180LeP
                    public final void onRequestFailed(Throwable throwable) {
                        Intrinsics.checkNotNullParameter(throwable, "throwable");
                    }

                    @Override // X.InterfaceC552180LeP
                    public final void beforeRequest(C2FeedAbsFlow<InterfaceC551120Lch, Object, FlowAwemeSet> c2FeedAbsFlow2, InterfaceC551120Lch interfaceC551120Lch) {
                        C551130Lci.LIZIZ(c2FeedAbsFlow2, interfaceC551120Lch);
                    }

                    @Override // X.InterfaceC552180LeP
                    public final void afterLoadMoreSuccess(C2FeedAbsFlow<InterfaceC551120Lch, Object, FlowAwemeSet> flow, List<Aweme> list) {
                        Intrinsics.checkNotNullParameter(flow, "flow");
                    }

                    @Override // X.InterfaceC552180LeP
                    public final void beforeLoadMoreSuccess(C2FeedAbsFlow<InterfaceC551120Lch, Object, FlowAwemeSet> flow, List<Aweme> list) {
                        Intrinsics.checkNotNullParameter(flow, "flow");
                    }

                    @Override // X.InterfaceC552180LeP
                    public final void beforeRefreshSuccess(C2FeedAbsFlow<InterfaceC551120Lch, Object, FlowAwemeSet> flow, List<Aweme> list) {
                        Intrinsics.checkNotNullParameter(flow, "flow");
                    }

                    @Override // X.InterfaceC552180LeP
                    public final void afterRefreshSuccess(C2FeedAbsFlow<InterfaceC551120Lch, Object, FlowAwemeSet> flow, List<Aweme> list) {
                        Intrinsics.checkNotNullParameter(flow, "flow");
                        this.a.LJJIJIL(list);
                    }

                    @Override // X.InterfaceC552180LeP
                    public final void afterRequest(InterfaceC551120Lch interfaceC551120Lch, C2FeedAbsFlow<InterfaceC551120Lch, Object, FlowAwemeSet> c2FeedAbsFlow2, Object obj) {
                        C551130Lci.LIZ(c2FeedAbsFlow2, interfaceC551120Lch);
                    }

                    @Override // X.InterfaceC552180LeP
                    public final void processNewResponse(Object obj, C2FeedAbsFlow<InterfaceC551120Lch, Object, FlowAwemeSet> c2FeedAbsFlow2, InterfaceC551120Lch interfaceC551120Lch) {
                        C551130Lci.LIZJ(c2FeedAbsFlow2, interfaceC551120Lch);
                    }
                });
            }
        }
    }
}
