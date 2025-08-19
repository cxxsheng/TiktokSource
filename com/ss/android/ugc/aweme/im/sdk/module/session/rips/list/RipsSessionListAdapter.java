package com.ss.android.ugc.aweme.im.sdk.module.session.rips.list;

import X.AbstractC1860840yPn;
import X.C0FTY;
import X.C0FX1;
import X.C1753510vcg;
import X.C1754210vdo;
import X.C1849320y7D;
import X.C1857940yL7;
import X.C1857970yLA;
import X.C1859870yOE;
import X.C1861370yQe;
import X.C1862040yRj;
import X.C1865870yXu;
import X.C1866710yZG;
import X.C19527011Ld;
import X.C503710JiQ;
import X.C504220JjF;
import X.InterfaceC1334190kiM;
import X.InterfaceC1857730yKm;
import Y.ACListenerS48S0200000_36;
import android.app.Activity;
import android.content.Context;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.im.compatible.MessageListPerfMonitor;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMInitSessionLoadMore;
import com.ss.android.ugc.aweme.im.sdk.module.session.event.SessionPageEventUtils;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh.BaseSessionViewHolder;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh.NewRipsSessionViewHolder;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.ALambdaS123S0201000_34;
import kotlin.jvm.internal.ALambdaS180S0101000_36;
import kotlin.jvm.internal.ALambdaS20S0202000_36;
import kotlin.jvm.internal.ALambdaS26S0401000_36;
import kotlin.jvm.internal.ALambdaS2S0500100_12;
import kotlin.jvm.internal.ALambdaS5S0500100_12;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes31.dex */
public final class RipsSessionListAdapter extends BaseAdapter<Object> {
    public static boolean R = true;
    public final Lazy A;
    public final Lazy B;
    public LifecycleOwner C;
    public BaseSessionListLogic D;
    public RecyclerView E;
    public String F;
    public String G;
    public C1859870yOE H;
    public final List<C0FTY> I;

    /* renamed from: J, reason: collision with root package name */
    public C503710JiQ f10751J;
    public final TransmitHandler K;
    public final C504220JjF<Object> L;
    public final C1861370yQe M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public final List<InterfaceC1857730yKm> f10752O;
    public final ArrayDeque<RecyclerView.ViewHolder> P;
    public final Lazy Q;
    public final Context x;
    public final RipsScene y;
    public final C19527011Ld z;

    public final SessionListLogicApi LLLLZLLIL() {
        return (SessionListLogicApi) this.A.getValue();
    }

    @Override // X.AbstractC1334170kiK
    public final void showLoadMoreError() {
        super.showLoadMoreError();
        if (R) {
            R = false;
            Task.callInBackground(new Callable() { // from class: X.0bH4
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    C1866710yZG.LJFF("homepage_message_load_fail_show", MapsKt__MapsKt.hashMapOf(TuplesKt.to("fail_code", "api_fail")));
                    return Unit.INSTANCE;
                }
            });
        }
    }

    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i;
        Lazy lazy = IMInitSessionLoadMore.LIZ;
        if (!IMInitSessionLoadMore.LIZIZ || ((i = this.a) != 0 && i != 2)) {
            return super.getItemCount();
        }
        if (this.mShowFooter) {
            return getBasicItemCount() + 1;
        }
        return getBasicItemCount();
    }

    @Override // X.AbstractC1334170kiK
    public final void LLLLLLJ(InterfaceC1334190kiM interfaceC1334190kiM) {
        if (!IMInitSessionLoadMore.LIZIZ) {
            this.h = interfaceC1334190kiM;
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    public final void LLLLLZIL(List<Object> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.mItems = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        Object obj = this.mItems.get(i);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        return C1857970yLA.LIZ(obj);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    public final void setData(List<Object> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        super.setData(CollectionsKt___CollectionsKt.toMutableList((Collection) list));
    }

    @Override // X.AbstractC1334170kiK
    public final int LLLLIL(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Lazy lazy = IMInitSessionLoadMore.LIZ;
        if (!IMInitSessionLoadMore.LIZIZ) {
            return super.LLLLIL(view);
        }
        return -2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder holder) {
        BaseSessionViewHolder baseSessionViewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if ((holder instanceof BaseSessionViewHolder) && (baseSessionViewHolder = (BaseSessionViewHolder) holder) != null) {
            baseSessionViewHolder.u2();
        }
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        if (holder instanceof BaseSessionViewHolder) {
            BaseSessionViewHolder baseSessionViewHolder = (BaseSessionViewHolder) holder;
            String strS2 = baseSessionViewHolder.s2();
            SessionListLogicApi sessionListLogicApiLLLLZLLIL = LLLLZLLIL();
            if (sessionListLogicApiLLLLZLLIL != null) {
                int layoutPosition = baseSessionViewHolder.getLayoutPosition();
                if (strS2 == null) {
                    strS2 = "";
                }
                sessionListLogicApiLLLLZLLIL.onDetachToWindow(holder, layoutPosition, strS2);
            }
        }
    }

    public final void LLLLZIL(int i) {
        Activity activity;
        View viewLIZ;
        if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            NoticeSessionUtilsKt.runOnMain(this, new ALambdaS180S0101000_36(this, i, 10));
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImLog_Perf create  viewholder cache count = ");
        sb.append(i);
        IMLog.LIZ(StringBuilderCache.release(sb));
        Context context = this.x;
        if ((context instanceof Activity) && (activity = (Activity) context) != null) {
            for (int i2 = 0; i2 < i; i2++) {
                C1857940yL7 c1857940yL7 = C1857940yL7.LJ;
                c1857940yL7.getClass();
                String strLJII = c1857940yL7.LJII(R.layout.__res_0x7f0d1a48);
                if (strLJII != null && (viewLIZ = C1865870yXu.LIZ(activity, R.layout.__res_0x7f0d1a48, strLJII)) != null) {
                    this.P.add(new NewRipsSessionViewHolder(viewLIZ, this.F, this.G));
                }
            }
        }
    }

    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateFooterViewHolder(ViewGroup parent) {
        DmtStatusView dmtStatusView;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (!IMInitSessionLoadMore.LIZIZ) {
            RecyclerView.ViewHolder viewHolderOnCreateFooterViewHolder = super.onCreateFooterViewHolder(parent);
            Intrinsics.checkNotNullExpressionValue(viewHolderOnCreateFooterViewHolder, "onCreateFooterViewHolder(...)");
            return viewHolderOnCreateFooterViewHolder;
        }
        RecyclerView.ViewHolder viewHolderOnCreateFooterViewHolder2 = super.onCreateFooterViewHolder(parent);
        View view = viewHolderOnCreateFooterViewHolder2.itemView;
        if (view instanceof DmtStatusView) {
            dmtStatusView = (DmtStatusView) view;
        } else {
            dmtStatusView = null;
        }
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.__res_0x7f0d1b36, (ViewGroup) null);
        DuxButton duxButton = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.la0);
        if (duxButton != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, new ACListenerS48S0200000_36(duxButton, this, 15));
        }
        Intrinsics.checkNotNull(viewInflate);
        if (dmtStatusView != null) {
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(parent.getContext());
            builderCreateDefaultBuilder.setEmptyView(this.g);
            builderCreateDefaultBuilder.setErrorView(viewInflate);
            dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        }
        Intrinsics.checkNotNull(viewHolderOnCreateFooterViewHolder2);
        return viewHolderOnCreateFooterViewHolder2;
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        User user;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (holder instanceof BaseSessionViewHolder) {
            BaseSessionViewHolder baseSessionViewHolder = (BaseSessionViewHolder) holder;
            String strR2 = baseSessionViewHolder.r2();
            SessionListLogicApi sessionListLogicApiLLLLZLLIL = LLLLZLLIL();
            if (sessionListLogicApiLLLLZLLIL != null) {
                int layoutPosition = baseSessionViewHolder.getLayoutPosition();
                if (strR2 == null) {
                    strR2 = "";
                }
                sessionListLogicApiLLLLZLLIL.onAttachToWindow(holder, layoutPosition, strR2);
                return;
            }
            return;
        }
        if (!(holder instanceof C0FX1)) {
            return;
        }
        C0FX1 c0fx1 = (C0FX1) holder;
        BaseSessionListLogic baseSessionListLogic = this.D;
        String uid = null;
        if (baseSessionListLogic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listLogic");
            baseSessionListLogic = null;
        }
        String strLIZ = C1862040yRj.LIZ(baseSessionListLogic.getTag());
        C0FTY c0fty = c0fx1.d;
        if (c0fty != null && (user = c0fty.LIZIZ) != null) {
            uid = user.getUid();
        }
        ConcurrentHashMap<String, Boolean> concurrentHashMap = SessionPageEventUtils.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLIZ);
        sb.append(uid);
        String strLIZ2 = SessionPageEventUtils.LIZ("show_recommend_message_module", StringBuilderCache.release(sb));
        if (SessionPageEventUtils.LIZIZ(strLIZ2)) {
            return;
        }
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("tab_name", strLIZ);
        c1849320y7D.LJJIFFI("status_version", "企业版");
        c1849320y7D.LJJIFFI("uid", uid);
        C1866710yZG.LJFF("show_recommend_message_module", c1849320y7D.builder());
        SessionPageEventUtils.LJIILLIIL(strLIZ2);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        int basicItemViewType = getBasicItemViewType(i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RipsSessionListAdapter_onBindBasicViewHolder_");
        sb.append(basicItemViewType);
        C1753510vcg.LIZ(StringBuilderCache.release(sb), new ALambdaS20S0202000_36(this, holder, i, basicItemViewType, 1));
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        MessageListPerfMonitor messageListPerfMonitor = MessageListPerfMonitor.LIZ;
        if (MessageListPerfMonitor.LJII) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            C1754210vdo c1754210vdo = MessageListPerfMonitor.LIZIZ.get(MessageListPerfMonitor.LJIILJJIL(messageListPerfMonitor));
            if (c1754210vdo != null) {
                c1754210vdo.LJIIZILJ = jCurrentTimeMillis;
            }
            MessageListPerfMonitor.LJII = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RipsSessionListAdapter_onCreateBasicViewHolder_");
        sb.append(i);
        return (RecyclerView.ViewHolder) C1753510vcg.LIZ(StringBuilderCache.release(sb), new ALambdaS123S0201000_34(i, this, parent, 20));
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View LLLLZLL(int r10, android.view.ViewGroup r11) throws java.lang.Throwable {
        /*
            r9 = this;
            long r4 = java.lang.System.nanoTime()
            android.content.Context r2 = r9.x
            boolean r1 = r2 instanceof android.app.Activity
            r0 = 0
            if (r1 == 0) goto L61
            android.app.Activity r2 = (android.app.Activity) r2
        Ld:
            r1 = 2131381666(0x7f0a4da2, float:1.8383656E38)
            r3 = 0
            if (r2 == 0) goto L4d
            X.0yL7 r0 = X.C1857940yL7.LJ
            r0.getClass()
            java.lang.String r0 = r0.LJII(r10)
            if (r0 == 0) goto L4d
            android.view.View r2 = X.C1865870yXu.LIZ(r2, r10, r0)
            if (r2 == 0) goto L4d
            r0 = 1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2.setTag(r1, r0)
        L2c:
            long r6 = java.lang.System.nanoTime()
            java.lang.Object r1 = r2.getTag(r1)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L4a
            com.ss.android.ugc.im.fps.ActionType r3 = com.ss.android.ugc.im.fps.ActionType.TAB_CREATE_HOLDER_FROM_NEW
        L40:
            java.util.List<java.lang.Long> r0 = com.ss.android.ugc.im.fps.ImDropMonitor.LIZ
            r8 = 0
            com.ss.android.ugc.im.fps.ImDropMonitor.LIZIZ(r3, r4, r6, r8)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            return r2
        L4a:
            com.ss.android.ugc.im.fps.ActionType r3 = com.ss.android.ugc.im.fps.ActionType.TAB_CREATE_HOLDER_FROM_CACHE
            goto L40
        L4d:
            android.content.Context r0 = r9.x
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r0)
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r0, r10, r11, r3)
            if (r2 == 0) goto L2c
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            r2.setTag(r1, r0)
            goto L2c
        L61:
            r2 = r0
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.RipsSessionListAdapter.LLLLZLL(int, android.view.ViewGroup):android.view.View");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LLLLZLLLI(TraceLog traceLog, Function0<Unit> function0) {
        Long lValueOf;
        Integer numValueOf;
        String string;
        String string2;
        Integer numValueOf2;
        Long lValueOf2;
        List listEmptyList = this.mItems;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        if (!((ArrayList) this.f10752O).isEmpty()) {
            arrayList.add(this.M);
        }
        arrayList.addAll(this.f10752O);
        C1859870yOE c1859870yOE = this.H;
        if (c1859870yOE != null) {
            arrayList.add(c1859870yOE);
        }
        C503710JiQ c503710JiQ = this.f10751J;
        if (c503710JiQ != null) {
            arrayList.add(c503710JiQ);
        }
        arrayList.addAll(this.I);
        IMModuleTag iMModuleTag = IMModuleTag.SESSION_LIST;
        Pair[] pairArr = new Pair[5];
        String strLIZ = null;
        if (traceLog != null) {
            lValueOf = Long.valueOf(traceLog.LIZ);
        } else {
            lValueOf = null;
        }
        pairArr[0] = TuplesKt.to("opID", lValueOf);
        List<InterfaceC1857730yKm> list = this.f10752O;
        if (list != null) {
            numValueOf = Integer.valueOf(((ArrayList) list).size());
        } else {
            numValueOf = null;
        }
        pairArr[1] = TuplesKt.to("cachedSessionListSize", numValueOf);
        C1859870yOE c1859870yOE2 = this.H;
        if (c1859870yOE2 != null) {
            string = c1859870yOE2.toString();
        } else {
            string = null;
        }
        pairArr[2] = TuplesKt.to("cachedFoldLabelData", string);
        C503710JiQ c503710JiQ2 = this.f10751J;
        if (c503710JiQ2 != null) {
            string2 = c503710JiQ2.toString();
        } else {
            string2 = null;
        }
        pairArr[3] = TuplesKt.to("cacheLoadMoreData", string2);
        List<C0FTY> list2 = this.I;
        if (list2 != null) {
            numValueOf2 = Integer.valueOf(((ArrayList) list2).size());
        } else {
            numValueOf2 = null;
        }
        pairArr[4] = TuplesKt.to("cachedRecommendDataSize", numValueOf2);
        IMLog2.LJIIJ(iMModuleTag, "RipsSessionListAdapter_combineNewDataList", MapsKt__MapsKt.mapOf(pairArr));
        if ((!listEmptyList.isEmpty()) && (!arrayList.isEmpty())) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.L.LIZ(listEmptyList, arrayList, traceLog, new ALambdaS5S0500100_12(traceLog, (TraceLog) jCurrentTimeMillis, (long) listEmptyList, (List<? extends Object>) arrayList, (List<? extends Object>) this, (RipsSessionListAdapter) function0, (Function0<Unit>) 1), new ALambdaS2S0500100_12(traceLog, (TraceLog) jCurrentTimeMillis, (long) listEmptyList, (List<? extends Object>) arrayList, (List<? extends Object>) this, (RipsSessionListAdapter) function0, (Function0<Unit>) 0));
            return;
        }
        int iIncrementAndGet = this.L.LIZIZ.incrementAndGet();
        Pair[] pairArr2 = new Pair[6];
        if (traceLog != null) {
            lValueOf2 = Long.valueOf(traceLog.LIZ);
        } else {
            lValueOf2 = null;
        }
        pairArr2[0] = TuplesKt.to("opID", lValueOf2);
        pairArr2[1] = TuplesKt.to("oldSize", Integer.valueOf(listEmptyList.size()));
        pairArr2[2] = TuplesKt.to("newSize", Integer.valueOf(arrayList.size()));
        if (traceLog != null) {
            strLIZ = traceLog.LIZ();
        }
        pairArr2[3] = TuplesKt.to("callPath", strLIZ);
        pairArr2[4] = TuplesKt.to("mMaxScheduledGeneration", Integer.valueOf(iIncrementAndGet));
        pairArr2[5] = TuplesKt.to("hashCode", Integer.toHexString(hashCode()));
        IMLog2.LJIIJ(iMModuleTag, "RipsSessionListAdapter_updateAllDataByDiff all diff use full refresh", MapsKt__MapsKt.mapOf(pairArr2));
        setData(arrayList);
        if (function0 == null) {
            return;
        }
        function0.invoke();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List<Object> payloads) {
        Long l;
        List list;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        System.nanoTime();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        Object tag = null;
        if ((!payloads.isEmpty()) && payloads.size() == 1) {
            Object obj = payloads.get(0);
            if (obj instanceof List) {
                list = (List) obj;
            } else {
                list = null;
            }
            Object obj2 = this.mItems.get(i);
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.rips.CommonSessionItemState");
            int basicItemViewType = getBasicItemViewType(i);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("RipsSessionListAdapter_onBindViewHolderWithPayloads_");
            sb.append(basicItemViewType);
            C1753510vcg.LIZ(StringBuilderCache.release(sb), new ALambdaS26S0401000_36(list, (List<? extends AbstractC1860840yPn>) objectRef, (Ref.ObjectRef<String>) i, (int) obj2, (InterfaceC1857730yKm) holder, (RecyclerView.ViewHolder) 1));
        } else {
            onBindViewHolder(holder, i);
        }
        System.nanoTime();
        if (((Boolean) this.Q.getValue()).booleanValue()) {
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.lbr);
            StringBuilder sb2 = new StringBuilder("p-");
            if (textView != null) {
                tag = textView.getTag(R.id.lep);
            }
            if ((tag instanceof Long) && (l = (Long) tag) != null) {
                l.longValue();
            }
            sb2.append(i);
            sb2.append(Constants.COLON_SEPARATOR);
            sb2.append(this.mItems.get(i).getClass().getSimpleName());
            if (textView != null) {
                textView.setText(sb2.toString());
                textView.setVisibility(0);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [X.0yQe] */
    public RipsSessionListAdapter(Context context, String relationKey, RipsScene scene, C19527011Ld ripsTimeStatistics) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(relationKey, "relationKey");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(ripsTimeStatistics, "ripsTimeStatistics");
        this.x = context;
        this.y = scene;
        this.z = ripsTimeStatistics;
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 582));
        this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 583));
        this.I = new ArrayList();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "RipsSessionListAdapter_<init>_uiHandler");
        this.K = transmitHandler;
        new C504220JjF(SessionDiffCallbackProviderKt.LIZ);
        this.L = new C504220JjF<>(SessionDiffCallbackProviderKt.LIZIZ);
        this.M = new Object() { // from class: X.0yQe
        };
        this.N = true;
        this.f10752O = new ArrayList();
        new AtomicInteger(0);
        this.P = new ArrayDeque<>();
        this.Q = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(582));
    }
}
