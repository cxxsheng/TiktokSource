package com.ss.android.ugc.aweme.xsearch.stacklist;

import X.C0Y11;
import X.C21629419e5;
import X.C873440Y8d;
import X.C878160YQh;
import X.C881520YbL;
import X.C881530YbM;
import X.C885260YhN;
import X.C885310YhS;
import X.C885400Yhb;
import X.C885510Yhm;
import X.InterfaceC872300Y3t;
import X.InterfaceC885350YhW;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.component.ActivityUtil;
import com.ss.android.ugc.aweme.discover.alading.ScrollToOpenLayout;
import com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoSubHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.delegates.SearchScrollStateManager;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.xsearch.horizontallist.SearchHorizontalSubHolder;
import com.ss.android.ugc.aweme.xsearch.stacklist.StackCardLayoutManager;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes15.dex */
public final class SearchStackSubHolder extends SearchHorizontalSubHolder {
    public static final /* synthetic */ int B = 0;
    public int A;
    public float u;
    public final Lazy v;
    public StackCardLayoutManager w;
    public final Lazy x;
    public boolean y;
    public boolean z;

    @Override // com.ss.android.ugc.aweme.xsearch.horizontallist.SearchHorizontalSubHolder
    public final SearchMultiVideoSubHolder LJIJJLI() {
        final RecyclerView recyclerViewLJIIZILJ = LJIIZILJ();
        final View viewLJIILL = LJIILL();
        final C0Y11 c0y11 = this.e;
        final InterfaceC872300Y3t interfaceC872300Y3t = this.d;
        return new C885310YhS(recyclerViewLJIIZILJ, viewLJIILL, c0y11, interfaceC872300Y3t, this) { // from class: X.0YhN
            @Override // X.C885310YhS, com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoSubHolder
            public final a0 LIZ() {
                a0 a0VarLIZ = super.LIZ();
                a0VarLIZ.LJII = this.o;
                return a0VarLIZ;
            }

            @Override // X.C885310YhS
            public final void LIZJ(View view, a0 manager) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(manager, "manager");
                this.o = new C881530YbM((RecyclerView) view, (SearchScrollStateManager) manager);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(recyclerViewLJIIZILJ, viewLJIILL, c0y11, interfaceC872300Y3t, true, this);
                Intrinsics.checkNotNullParameter(recyclerViewLJIIZILJ, "listView");
                Intrinsics.checkNotNullParameter(viewLJIILL, "itemView");
                Intrinsics.checkNotNullParameter(this, "updateVideoCardUIListener");
            }
        };
    }

    public final StackCardLayoutManager LJJII() {
        C885510Yhm c885510Yhm = (C885510Yhm) this.v.getValue();
        StackCardLayoutManager.StackDirection stackDirection = StackCardLayoutManager.StackDirection.RIGHT;
        c885510Yhm.getClass();
        Intrinsics.checkNotNullParameter(stackDirection, "<set-?>");
        c885510Yhm.LJFF = stackDirection;
        Context context = LJIILL().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        StackCardLayoutManager stackCardLayoutManager = new StackCardLayoutManager(context, c885510Yhm);
        this.w = stackCardLayoutManager;
        return stackCardLayoutManager;
    }

    @Override // com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoAladdinCard, X.InterfaceC873680Y9b
    public final void LJJLIIIJLJLI() {
        super.LJJLIIIJLJLI();
        if (this.z && this.y) {
            TimonTransmit.android_view_View_removeCallbacks(this.a.itemView, (Runnable) this.x.getValue());
            TimonTransmit.android_view_View_postDelayed(this.a.itemView, (Runnable) this.x.getValue(), 300L);
        }
    }

    @Override // com.ss.android.ugc.aweme.xsearch.horizontallist.SearchHorizontalSubHolder
    public final void LJIJJ(boolean z) {
        ScrollToOpenLayout scrollToOpenLayout = this.a.c;
        if (scrollToOpenLayout != null) {
            if (z) {
                scrollToOpenLayout.setOnScrollToEndListener(this);
                scrollToOpenLayout.setEnable(true);
            } else {
                scrollToOpenLayout.setOnScrollToEndListener(null);
                scrollToOpenLayout.setEnable(true);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.xsearch.horizontallist.SearchHorizontalSubHolder, com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoAladdinCard
    public void onVideoEvent(C21629419e5 event) {
        Aweme aweme;
        int iLJIL;
        StackCardLayoutManager stackCardLayoutManager;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!ViewCompat.isAttachedToWindow(this.a.itemView)) {
            if (C873440Y8d.LIZ) {
                ActivityUtil activityUtilActivity = AhaUtil.Companion.activity();
                Context context = this.a.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                Activity activityByContext = activityUtilActivity.getActivityByContext(context);
                if ((activityByContext == null || activityByContext.hashCode() != event.LJIJJ) && event.LJIJJ != -1) {
                    return;
                }
            } else {
                return;
            }
        }
        if (event.LIZ == 21) {
            if (LJIILL() != null) {
                C878160YQh.LIZ.LIZ(null);
            }
            Object obj = event.LIZIZ;
            if ((obj instanceof Aweme) && (aweme = (Aweme) obj) != null && (iLJIL = LJIL(aweme)) >= 0 && (stackCardLayoutManager = this.w) != null) {
                stackCardLayoutManager.scrollToPosition(iLJIL);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchStackSubHolder(Context context, final C885400Yhb viewHolder, InterfaceC872300Y3t interfaceC872300Y3t, C0Y11 c0y11) {
        super(context, viewHolder, interfaceC872300Y3t, c0y11);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        viewHolder.itemView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0YhQ
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                TimonTransmit.android_view_View_removeCallbacks(viewHolder.itemView, (Runnable) this.x.getValue());
            }
        });
        this.v = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(625));
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 1108));
        this.y = true;
        this.A = -1;
    }

    @Override // com.ss.android.ugc.aweme.xsearch.horizontallist.SearchHorizontalSubHolder, X.AbstractC873540Y8n
    public final void LJIIJJI(List<? extends Object> list, RecyclerView.Adapter<?> adapter, ItemMobParam itemMobParam, boolean z) {
        C885310YhS c885310YhS;
        C881530YbM c881530YbM;
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(itemMobParam, "itemMobParam");
        LJJII();
        this.c = itemMobParam;
        StackCardLayoutManager stackCardLayoutManager = this.w;
        if (stackCardLayoutManager != null) {
            stackCardLayoutManager.r = new InterfaceC885350YhW() { // from class: X.0YhP
                /* JADX WARN: Removed duplicated region for block: B:31:0x0076  */
                @Override // X.InterfaceC885350YhW
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZ(int r7) throws org.json.JSONException {
                    /*
                        r6 = this;
                        com.ss.android.ugc.aweme.xsearch.stacklist.SearchStackSubHolder r1 = r6.LIZ
                        int r0 = r1.A
                        if (r7 != r0) goto L7
                        return
                    L7:
                        r1.A = r7
                        com.ss.android.ugc.aweme.xsearch.stacklist.StackCardLayoutManager r2 = r1.w
                        r5 = 0
                        if (r2 == 0) goto L76
                        int r1 = r2.LJIJI()
                        androidx.recyclerview.widget.RecyclerView$Recycler r0 = r2.i
                        if (r0 == 0) goto L76
                        android.view.View r1 = r0.getViewForPosition(r1)
                        if (r1 == 0) goto L76
                        r1.getTag()
                        androidx.recyclerview.widget.RecyclerView r0 = r2.h
                        if (r0 == 0) goto L76
                        androidx.recyclerview.widget.RecyclerView$ViewHolder r4 = r0.getChildViewHolder(r1)
                    L27:
                        boolean r0 = r4 instanceof X.C889060YnV
                        if (r0 == 0) goto L74
                        X.0YnV r4 = (X.C889060YnV) r4
                    L2d:
                        com.ss.android.ugc.aweme.xsearch.stacklist.SearchStackSubHolder r0 = r6.LIZ
                        com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoSubHolder r0 = r0.LJIJ()
                        com.ss.android.ugc.aweme.flowfeed.utils.a0 r0 = r0.LIZ()
                        if (r0 == 0) goto L3c
                        r0.LJIJ()
                    L3c:
                        com.ss.android.ugc.aweme.xsearch.stacklist.SearchStackSubHolder r0 = r6.LIZ
                        X.0Yh9 r0 = r0.n
                        if (r0 == 0) goto L5a
                        X.0O5b r3 = r0.LIZJ
                        if (r3 == 0) goto L5a
                        kotlin.Pair r2 = new kotlin.Pair
                        java.lang.String r1 = "index"
                        java.lang.Integer r0 = java.lang.Integer.valueOf(r7)
                        r2.<init>(r1, r0)
                        java.util.Map r1 = kotlin.collections.MapsKt.mapOf(r2)
                        java.lang.String r0 = "scrolltoactive"
                        r3.onEvent(r0, r1, r5)
                    L5a:
                        if (r4 == 0) goto L73
                        com.ss.android.ugc.aweme.discover.lynx.delegate.SearchBulletDelegate r3 = r4.s2()
                        if (r3 == 0) goto L73
                        org.json.JSONObject r2 = new org.json.JSONObject
                        r2.<init>()
                        java.lang.String r1 = "type"
                        java.lang.String r0 = "totallyShow"
                        r2.put(r1, r0)
                        java.lang.String r0 = "pageScroll"
                        r3.LJJZZI(r0, r2)
                    L73:
                        return
                    L74:
                        r4 = r5
                        goto L2d
                    L76:
                        r4 = r5
                        goto L27
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C885280YhP.LIZ(int):void");
                }
            };
        }
        ScrollToOpenLayout scrollToOpenLayout = this.a.c;
        if (scrollToOpenLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(scrollToOpenLayout, new FrameLayout.LayoutParams((int) this.u, -2));
        }
        this.a.b.setOverScrollMode(2);
        this.a.b.setLayoutManager(this.w);
        RecyclerView recyclerView = this.a.b;
        StackCardLayoutManager stackCardLayoutManager2 = this.w;
        RecyclerView.ViewCacheExtension viewCacheExtension = null;
        if (stackCardLayoutManager2 != null) {
            viewCacheExtension = (RecyclerView.ViewCacheExtension) stackCardLayoutManager2.z.getValue();
        }
        recyclerView.setViewCacheExtension(viewCacheExtension);
        this.a.h2(adapter);
        SearchMultiVideoSubHolder searchMultiVideoSubHolderLJIJ = LJIJ();
        if ((searchMultiVideoSubHolderLJIJ instanceof C885260YhN) && (c885310YhS = (C885310YhS) searchMultiVideoSubHolderLJIJ) != null) {
            StackCardLayoutManager stackCardLayoutManager3 = this.w;
            if (stackCardLayoutManager3 == null) {
                stackCardLayoutManager3 = LJJII();
            }
            Intrinsics.checkNotNullParameter(stackCardLayoutManager3, "stackCardLayoutManager");
            C881520YbL c881520YbL = c885310YhS.o;
            if ((c881520YbL instanceof C881530YbM) && (c881530YbM = (C881530YbM) c881520YbL) != null) {
                c881530YbM.f2609m = stackCardLayoutManager3;
            }
        }
        for (Object obj : list) {
            if (obj instanceof Aweme) {
                C878160YQh.LIZ.getClass();
                ConcurrentHashMap<String, WeakReference<ItemMobParam>> concurrentHashMap = C878160YQh.LJJJJ;
                String aid = ((Aweme) obj).getAid();
                if (aid == null) {
                    aid = "";
                }
                concurrentHashMap.put(aid, new WeakReference<>(itemMobParam));
            }
        }
    }
}
