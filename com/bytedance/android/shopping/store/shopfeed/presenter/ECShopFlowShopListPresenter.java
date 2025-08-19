package com.bytedance.android.shopping.store.shopfeed.presenter;

import X.AbstractC615760Nyl;
import X.C0NMO;
import X.C344370DVg;
import X.C613810Nvc;
import Y.AObserverS244S0100000_14;
import Y.ASListenerS7S0100000_14;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.paging.PagedList;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.shopping.store.shopfeed.list.ShopFeedLayoutManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECShopFlowShopListPresenter extends QPresenter {
    public final Fragment a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final ASListenerS7S0100000_14 f;

    public ECShopFlowShopListPresenter(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 522));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 521));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 520));
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(710));
        this.f = new ASListenerS7S0100000_14(this, 19);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        final RecyclerView recyclerView = (RecyclerView) C0NMO.LIZ(getQuery().find(R.id.x8m));
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new ShopFeedLayoutManager(getQContext().context()));
            recyclerView.setItemAnimator(null);
            recyclerView.addItemDecoration((RecyclerView.ItemDecoration) this.e.getValue());
            recyclerView.addOnScrollListener(this.f);
            RecyclerView.Adapter adapter = (RecyclerView.Adapter) this.d.getValue();
            adapter.registerAdapterDataObserver(new RecyclerView.AdapterDataObserver() { // from class: X.0Nyn
                @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
                public final void onItemRangeInserted(int i, int i2) {
                    if (i == 0) {
                        recyclerView.scrollToPosition(0);
                    }
                }
            });
            recyclerView.setAdapter(adapter);
            try {
                ((C344370DVg) this.c.getValue()).attachToRecyclerView(recyclerView);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.shopfeed.pre.ECShopFlowShopListPresenter", "initRecyclerView", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        LiveData<PagedList<AbstractC615760Nyl>> liveData = ((C613810Nvc) this.b.getValue()).h;
        if (liveData != null) {
            liveData.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObserverS244S0100000_14(this, 3));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0050 A[Catch: all -> 0x0079, TryCatch #0 {all -> 0x0079, blocks: (B:2:0x0000, B:11:0x0040, B:19:0x005e, B:18:0x0050, B:21:0x0067), top: B:26:0x0000 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void T(X.C0NK3 r12, androidx.recyclerview.widget.RecyclerView r13, java.lang.String r14) {
        /*
            int r1 = r12.getBottom()     // Catch: java.lang.Throwable -> L79
            int r0 = r13.getHeight()     // Catch: java.lang.Throwable -> L79
            int r1 = kotlin.ranges.RangesKt.coerceAtMost(r1, r0)     // Catch: java.lang.Throwable -> L79
            int r0 = r12.getTop()     // Catch: java.lang.Throwable -> L79
            r7 = 0
            int r0 = kotlin.ranges.RangesKt.coerceAtLeast(r0, r7)     // Catch: java.lang.Throwable -> L79
            int r1 = r1 - r0
            double r0 = (double) r1     // Catch: java.lang.Throwable -> L79
            int r2 = r12.getHeight()     // Catch: java.lang.Throwable -> L79
            double r2 = (double) r2     // Catch: java.lang.Throwable -> L79
            double r0 = r0 / r2
            r5 = 0
            double r0 = kotlin.ranges.RangesKt.coerceAtLeast(r0, r5)     // Catch: java.lang.Throwable -> L79
            r3 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r1 = kotlin.ranges.RangesKt.coerceAtMost(r0, r3)     // Catch: java.lang.Throwable -> L79
            int r0 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            java.lang.String r9 = "scroll_direction"
            java.lang.String r8 = "show_percent"
            java.lang.String r6 = "ecom.shop_flow.card_scroll"
            if (r0 <= 0) goto L67
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 >= 0) goto L67
            r10 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            int r0 = (r1 > r10 ? 1 : (r1 == r10 ? 0 : -1))
            if (r0 > 0) goto L3f
            r5 = 1
            goto L40
        L3f:
            r5 = 0
        L40:
            double r3 = r12.getShowPercent()     // Catch: java.lang.Throwable -> L79
            int r0 = (r3 > r10 ? 1 : (r3 == r10 ? 0 : -1))
            if (r0 > 0) goto L49
            r7 = 1
        L49:
            if (r5 == 0) goto L4e
            if (r7 == 0) goto L50
            goto L5e
        L4e:
            if (r7 == 0) goto L5e
        L50:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L79
            r0.<init>()     // Catch: java.lang.Throwable -> L79
            r0.put(r8, r1)     // Catch: java.lang.Throwable -> L79
            r0.put(r9, r14)     // Catch: java.lang.Throwable -> L79
            r12.LIZJ(r6, r0)     // Catch: java.lang.Throwable -> L79
        L5e:
            r12.setShowPercent(r1)     // Catch: java.lang.Throwable -> L79
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L79
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L79
            return
        L67:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L79
            r0.<init>()     // Catch: java.lang.Throwable -> L79
            r0.put(r8, r1)     // Catch: java.lang.Throwable -> L79
            r0.put(r9, r14)     // Catch: java.lang.Throwable -> L79
            r12.LIZJ(r6, r0)     // Catch: java.lang.Throwable -> L79
            r12.setShowPercent(r1)     // Catch: java.lang.Throwable -> L79
            return
        L79:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.sh.sto.shopfeed.pre.ECShopFlowShopListPresenter"
            java.lang.String r2 = "trySendScrollEvent"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.store.shopfeed.presenter.ECShopFlowShopListPresenter.T(X.0NK3, androidx.recyclerview.widget.RecyclerView, java.lang.String):void");
    }
}
