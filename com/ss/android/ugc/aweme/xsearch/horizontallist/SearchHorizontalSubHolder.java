package com.ss.android.ugc.aweme.xsearch.horizontallist;

import X.AnonymousClass0135;
import X.C0Y11;
import X.C0YD0;
import X.C0YYK;
import X.C1363440lTX;
import X.C21629419e5;
import X.C617840O5b;
import X.C619340OAv;
import X.C873440Y8d;
import X.C878160YQh;
import X.C881520YbL;
import X.C885120Yh9;
import X.C885310YhS;
import X.C885400Yhb;
import X.InterfaceC10860046l;
import X.InterfaceC549410LZw;
import X.InterfaceC872300Y3t;
import X.InterfaceC885490Yhk;
import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.component.ActivityUtil;
import com.ss.android.ugc.aweme.discover.alading.ScrollToOpenLayout;
import com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoAladdinCard;
import com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoSubHolder;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.xsearch.abtest.FixSearchSubHolderCardAnchor;
import com.ss.android.ugc.aweme.xsearch.base.list.InterceptableRecyclerView;
import com.ss.android.ugc.aweme.xsearch.horizontallist.SearchHorizontalSubHolder;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class SearchHorizontalSubHolder extends SearchMultiVideoAladdinCard implements InterfaceC549410LZw, InterfaceC885490Yhk {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f13722t = 0;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public C619340OAv f13723m;
    public C885120Yh9 n;
    public final Lazy o;
    public final SearchHorizontalSubAdapter p;
    public View q;
    public int r;
    public int s;

    @Override // X.InterfaceC549410LZw
    public final void LIZ(int i, View view, Aweme aweme, List<? extends Aweme> awemeList) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
    }

    @Override // X.InterfaceC549410LZw
    public final void LIZJ(int i, View view, Aweme aweme, List<? extends Aweme> awemeList) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
    }

    @Override // com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoAladdinCard
    public final RecyclerView LJIIZILJ() {
        return (RecyclerView) this.l.getValue();
    }

    @Override // com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoAladdinCard
    public final SearchMultiVideoSubHolder LJIJ() {
        return (SearchMultiVideoSubHolder) this.o.getValue();
    }

    @Override // X.InterfaceC1220630hlC
    public final void LJII() {
        C617840O5b c617840O5b;
        C885120Yh9 c885120Yh9 = this.n;
        if (c885120Yh9 != null && (c617840O5b = c885120Yh9.LIZJ) != null) {
            c617840O5b.onEvent("scrolltobounce", MapsKt__MapsKt.emptyMap(), new ALambdaS852S0100000_21(this, 1069));
        }
    }

    public SearchMultiVideoSubHolder LJIJJLI() {
        return new C885310YhS(LJIIZILJ(), LJIILL(), this.e, this.d, true, this);
    }

    @Override // X.InterfaceC885490Yhk
    public final void LJJIJIL(int i) {
        this.p.LJJIJIL(i);
    }

    public void LJIJJ(boolean z) {
        ScrollToOpenLayout scrollToOpenLayout = this.a.c;
        if (scrollToOpenLayout != null) {
            if (z) {
                scrollToOpenLayout.setOnScrollToEndListener(this);
                scrollToOpenLayout.setEnable(true);
            } else {
                scrollToOpenLayout.setOnScrollToEndListener(null);
                scrollToOpenLayout.setEnable(false);
            }
        }
    }

    public final void LJJ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.q = view;
        ViewGroup viewGroup = this.a.e;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 17;
            viewGroup.addView(this.q, layoutParams);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.0OAv, androidx.recyclerview.widget.RecyclerView$OnScrollListener] */
    public final void LJJI(C885120Yh9 c885120Yh9) {
        final C617840O5b c617840O5b;
        C885310YhS c885310YhS;
        this.n = c885120Yh9;
        this.p.f = c885120Yh9;
        SearchMultiVideoSubHolder searchMultiVideoSubHolderLJIJ = LJIJ();
        C617840O5b c617840O5b2 = null;
        if ((searchMultiVideoSubHolderLJIJ instanceof C885310YhS) && (c885310YhS = (C885310YhS) searchMultiVideoSubHolderLJIJ) != null) {
            c885310YhS.f2628m = c885120Yh9;
            C881520YbL c881520YbL = c885310YhS.o;
            if (c881520YbL != null) {
                if (c885120Yh9 != null) {
                    c617840O5b2 = c885120Yh9.LIZJ;
                }
                c881520YbL.k = c617840O5b2;
            }
        }
        C619340OAv c619340OAv = this.f13723m;
        if (c619340OAv != null) {
            LJIIZILJ().removeOnScrollListener(c619340OAv);
        }
        C885120Yh9 c885120Yh92 = this.n;
        if (c885120Yh92 != null && (c617840O5b = c885120Yh92.LIZJ) != null) {
            ?? r1 = new RecyclerView.OnScrollListener(c617840O5b) { // from class: X.0OAv
                public final C617840O5b a;
                public int b;
                public int c;

                {
                    this.a = c617840O5b;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
                    Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                    super.onScrolled(recyclerView, i, i2);
                    int i3 = this.b + i;
                    this.b = i3;
                    if (i3 != this.c) {
                        C617840O5b c617840O5b3 = this.a;
                        if (c617840O5b3 != null) {
                            c617840O5b3.onEvent("scroll", MapsKt__MapsJVMKt.mapOf(new Pair("scrollLeft", Integer.valueOf(i3))), null);
                        }
                        this.c = this.b;
                    }
                }
            };
            this.f13723m = r1;
            LJIIZILJ().addOnScrollListener(r1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJIL(com.ss.android.ugc.aweme.feed.model.Aweme r10) {
        /*
            r9 = this;
            java.lang.String r0 = "aweme"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = r10.getAid()
            r6 = 0
            r8 = 1
            if (r0 == 0) goto L34
            com.ss.android.ugc.aweme.xsearch.horizontallist.SearchHorizontalSubAdapter r0 = r9.p
            java.util.List<X.0YhH> r0 = r0.k
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r0, r6)
            X.0YhH r0 = (X.C885200YhH) r0
            if (r0 == 0) goto L34
            int r1 = r10.getSearchPosition()
            java.lang.Integer r0 = r0.LIZLLL
            if (r0 == 0) goto L34
            int r0 = r0.intValue()
            if (r1 != r0) goto L34
            int r1 = r10.getAwemeType()
            r0 = 106(0x6a, float:1.49E-43)
            if (r1 == r0) goto L34
            r0 = 0
        L30:
            r7 = -1
            if (r0 == 0) goto L36
            return r7
        L34:
            r0 = 1
            goto L30
        L36:
            boolean r0 = r10 instanceof com.ss.android.ugc.aweme.discover.model.AwemePositionHandler
            if (r0 == 0) goto L55
            r1 = r10
            com.ss.android.ugc.aweme.discover.model.AwemePositionHandler r1 = (com.ss.android.ugc.aweme.discover.model.AwemePositionHandler) r1
            boolean r0 = r1.enableCustomAwemeIndex()
            if (r0 == 0) goto L55
            int r1 = r1.getCustomAwemeIndex()
            com.ss.android.ugc.aweme.xsearch.horizontallist.SearchHorizontalSubAdapter r0 = r9.p
            java.util.List<X.0YhH> r0 = r0.k
            int r0 = r0.size()
            int r0 = r0 - r8
            int r0 = java.lang.Math.min(r1, r0)
            return r0
        L55:
            X.0Yh9 r0 = r9.n
            if (r0 == 0) goto Lca
            X.0YD0 r0 = r0.LIZ
            if (r0 == 0) goto Lca
            com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch r0 = r0.LIZ
            if (r0 == 0) goto Lca
            java.util.List r3 = r0.getAwemeList()
            if (r3 == 0) goto Lca
            com.ss.android.ugc.aweme.xsearch.horizontallist.SearchHorizontalSubAdapter r0 = r9.p
            java.util.List<X.0YhH> r5 = r0.k
            int r2 = r3.size()
            r4 = 0
        L70:
            if (r4 >= r2) goto Lc4
            java.lang.Object r0 = r3.get(r4)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            java.lang.String r1 = r0.getAid()
            java.lang.String r0 = r10.getAid()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Lb6
            java.util.Iterator r3 = r5.iterator()
            r2 = -1
        L8b:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto Lb9
            int r1 = r6 + 1
            java.lang.Object r0 = r3.next()
            X.0YhH r0 = (X.C885200YhH) r0
            com.ss.android.ugc.aweme.xsearch.horizontallist.LynxSearchHorizontalCardData r0 = r0.LIZ
            if (r0 == 0) goto Lb4
            java.lang.Integer r0 = r0.getAwemeIndex()
            if (r0 == 0) goto Lb4
            int r0 = r0.intValue()
            if (r0 == r7) goto Lb4
            if (r0 == r7) goto Lb4
            if (r0 == r4) goto Lba
            if (r0 < r4) goto Lb3
            if (r2 != r7) goto Lb4
            if (r0 <= r4) goto Lb4
        Lb3:
            r2 = r6
        Lb4:
            r6 = r1
            goto L8b
        Lb6:
            int r4 = r4 + 1
            goto L70
        Lb9:
            r6 = r2
        Lba:
            int r0 = r5.size()
            int r0 = r0 - r8
            int r0 = java.lang.Math.min(r6, r0)
            return r0
        Lc4:
            int r0 = r5.size()
            int r0 = r0 - r8
            return r0
        Lca:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.xsearch.horizontallist.SearchHorizontalSubHolder.LJIL(com.ss.android.ugc.aweme.feed.model.Aweme):int");
    }

    @Override // com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoAladdinCard
    public void onVideoEvent(C21629419e5 event) {
        String str;
        Aweme aweme;
        int iLJIL;
        LinearLayoutManager linearLayoutManager;
        C885120Yh9 c885120Yh9;
        C0YD0 c0yd0;
        DynamicPatch dynamicPatch;
        List<Aweme> awemeList;
        C0YD0 c0yd02;
        Intrinsics.checkNotNullParameter(event, "event");
        View itemView = this.a.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        C885120Yh9 c885120Yh92 = this.n;
        if (c885120Yh92 != null && (c0yd02 = c885120Yh92.LIZ) != null) {
            str = c0yd02.LJIILL;
        } else {
            str = null;
        }
        if (C0YYK.LIZ(itemView, str) && ViewCompat.isAttachedToWindow(this.a.itemView)) {
            if (C873440Y8d.LIZ) {
                ActivityUtil activityUtilActivity = AhaUtil.Companion.activity();
                Context context = this.a.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                Activity activityByContext = activityUtilActivity.getActivityByContext(context);
                if ((activityByContext == null || activityByContext.hashCode() != event.LJIJJ) && event.LJIJJ != -1) {
                    return;
                }
            }
            if (event.LIZ != 21 || !event.LJIIJ) {
                return;
            }
            if (LJIILL() != null) {
                C878160YQh.LIZ.LIZ(null);
            }
            Object obj = event.LIZIZ;
            if (!(obj instanceof Aweme) || (aweme = (Aweme) obj) == null || (iLJIL = LJIL(aweme)) < 0) {
                return;
            }
            if (!((Boolean) FixSearchSubHolderCardAnchor.LIZ.getValue()).booleanValue() || !event.LJIILLIIL || ((c885120Yh9 = this.n) != null && (c0yd0 = c885120Yh9.LIZ) != null && (dynamicPatch = c0yd0.LIZ) != null && (awemeList = dynamicPatch.getAwemeList()) != null && awemeList.contains(aweme))) {
                RecyclerView.LayoutManager layoutManagerLJIILLIIL = LJIILLIIL();
                if ((layoutManagerLJIILLIIL instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManagerLJIILLIIL) != null) {
                    linearLayoutManager.scrollToPositionWithOffset(iLJIL, 0);
                }
            }
        }
    }

    public final void LJJIFFI(int i, int i2) {
        ViewGroup.LayoutParams layoutParams;
        View view = this.q;
        if (view == null || (layoutParams = view.getLayoutParams()) == null) {
            layoutParams = new FrameLayout.LayoutParams(i, i2);
        }
        layoutParams.width = i;
        layoutParams.height = i2;
        View view2 = this.q;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
        }
        ViewGroup viewGroup = this.a.e;
        if (viewGroup != null) {
            ViewGroup.LayoutParams layoutParams2 = viewGroup.getLayoutParams();
            if (layoutParams2 == null) {
                layoutParams2 = new LinearLayout.LayoutParams(i, -1);
            }
            layoutParams2.width = i;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams2);
        }
    }

    @Override // X.AbstractC873540Y8n
    public void LJIIJJI(List<? extends Object> list, RecyclerView.Adapter<?> adapter, ItemMobParam itemMobParam, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(itemMobParam, "itemMobParam");
        this.c = itemMobParam;
        this.a.h2(adapter);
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchHorizontalSubHolder(Context context, final C885400Yhb viewHolder, InterfaceC872300Y3t interfaceC872300Y3t, C0Y11 c0y11) {
        InterceptableRecyclerView interceptableRecyclerView;
        super(viewHolder, interfaceC872300Y3t, c0y11);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(viewHolder, 1067));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 1068));
        SearchHorizontalSubAdapter searchHorizontalSubAdapter = new SearchHorizontalSubAdapter(context, this, (InterfaceC872300Y3t) LJIJ().i.getValue(), LJIJ().LIZ(), LJIIZILJ(), this.n);
        this.p = searchHorizontalSubAdapter;
        this.s = -1;
        LJIJ().g = searchHorizontalSubAdapter;
        LJIJJ(true);
        ScrollToOpenLayout scrollToOpenLayout = this.a.c;
        if (scrollToOpenLayout != null) {
            scrollToOpenLayout.setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: X.0YhG
                @Override // android.view.View.OnScrollChangeListener
                public final void onScrollChange(View view, int i, int i2, int i3, int i4) {
                    C885120Yh9 c885120Yh9;
                    C617840O5b c617840O5b;
                    C885120Yh9 c885120Yh92;
                    C617840O5b c617840O5b2;
                    SearchHorizontalSubHolder searchHorizontalSubHolder = this.LIZ;
                    int i5 = searchHorizontalSubHolder.r;
                    if (i5 == 0 && i > i5 && (c885120Yh92 = searchHorizontalSubHolder.n) != null && (c617840O5b2 = c885120Yh92.LIZJ) != null) {
                        c617840O5b2.onEvent("bounceViewStatus", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("type", "show")), null);
                    }
                    SearchHorizontalSubHolder searchHorizontalSubHolder2 = this.LIZ;
                    if (searchHorizontalSubHolder2.r > 0 && i <= 0 && (c885120Yh9 = searchHorizontalSubHolder2.n) != null && (c617840O5b = c885120Yh9.LIZJ) != null) {
                        c617840O5b.onEvent("bounceViewStatus", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("type", "hide")), null);
                    }
                    this.LIZ.r = i;
                }
            });
        }
        if (AnonymousClass0135.LIZ == 1) {
            LJIIZILJ().setEdgeEffectFactory(new C1363440lTX());
            RecyclerView recyclerViewLJIIZILJ = LJIIZILJ();
            if ((recyclerViewLJIIZILJ instanceof InterceptableRecyclerView) && (interceptableRecyclerView = (InterceptableRecyclerView) recyclerViewLJIIZILJ) != null) {
                interceptableRecyclerView.setOnDispatchTouchEventListener(new InterfaceC10860046l() { // from class: X.0YhJ
                    @Override // X.InterfaceC10860046l
                    public final void onDispatchTouchEvent(MotionEvent it) {
                        C1363440lTX c1363440lTX;
                        Intrinsics.checkNotNullParameter(it, "it");
                        RecyclerView.EdgeEffectFactory edgeEffectFactory = this.LIZ.LJIIZILJ().getEdgeEffectFactory();
                        if ((edgeEffectFactory instanceof C1363440lTX) && (c1363440lTX = (C1363440lTX) edgeEffectFactory) != null) {
                            c1363440lTX.onTouchEvent(this.LIZ.LJIIZILJ(), it);
                        }
                    }
                });
            }
            LJIIZILJ().addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: X.0YhI
                public int a;

                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
                    ScrollToOpenLayout scrollToOpenLayout2;
                    Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                    this.a += i;
                    RecyclerView recyclerViewLJIIZILJ2 = this.b.LJIIZILJ();
                    boolean z = false;
                    if (this.a >= 0 && (scrollToOpenLayout2 = viewHolder.c) != null && scrollToOpenLayout2.getEnable()) {
                        z = true;
                    }
                    recyclerViewLJIIZILJ2.setNestedScrollingEnabled(z);
                }
            });
        }
    }
}
