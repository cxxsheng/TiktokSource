package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.multicolumn;

import X.AbstractC887860YlZ;
import X.C0Y2B;
import X.C0Z12;
import X.C0Z4H;
import X.C0ZHL;
import X.C883280YeB;
import X.C883510YeY;
import X.C886210Yiu;
import X.C897930Z4i;
import X.C898070Z4w;
import X.C898510Z6o;
import X.InterfaceC883500YeX;
import X.InterfaceC883520YeZ;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.GlobalDoodleConfig;
import com.ss.android.ugc.aweme.discover.ui.MultiColumnViewModel;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.rank.SearchMixOutFeedRankModule;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAutoMultiColumnExperiment;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.SearchMultiColumnHittingArea;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.MixMultiColumnExperiment;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.model.card.ISearchData;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.HashSet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class MultiColumnModule extends BaseModule implements C0Y2B {
    public MultiColumnViewModel d;
    public long e;
    public C0Z4H<C898510Z6o> f;
    public AbstractC887860YlZ<Object> g;
    public C0Z12 h;
    public SearchMixOutFeedRankModule i;
    public String j = "";
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 686));
    public final Function1<Integer, Unit> l = new ALambdaS905S0100000_21(this, 101);

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC883520YeZ f9525m;
    public C883280YeB n;
    public SearchMultiColumnHittingArea o;
    public final HashSet<Integer> p;

    @Override // X.C0Y2B
    public final String LLIFFJFJJ() {
        return this.j;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onDestroy() {
        boolean zPush = SceneContextTracker.push(this, "onDestroy", "business");
        super.onDestroy();
        SceneContextTracker.pop(zPush);
        InterfaceC883500YeX interfaceC883500YeXI0 = I0();
        if (interfaceC883500YeXI0 != null) {
            interfaceC883500YeXI0.onDestroy();
        }
    }

    public MultiColumnModule() {
        new HashSet();
        this.p = new HashSet<>();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.InterfaceC883500YeX I0() {
        /*
            r4 = this;
            X.0ZHL r0 = r4.B0()
            r3 = 0
            if (r0 == 0) goto L44
            X.0YAt r0 = r0.LIZLLL
            if (r0 == 0) goto L44
            java.util.List r0 = r0.LIZIZ()
            java.util.Iterator r2 = r0.iterator()
        L13:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L42
            java.lang.Object r1 = r2.next()
            boolean r0 = r1 instanceof X.InterfaceC887430Yks
            if (r0 == 0) goto L13
        L21:
            boolean r0 = r1 instanceof X.InterfaceC887430Yks
            if (r0 != 0) goto L26
            r1 = r3
        L26:
            X.0Yks r1 = (X.InterfaceC887430Yks) r1
            if (r1 == 0) goto L44
            com.ss.android.ugc.aweme.flowfeed.utils.a0 r1 = r1.getScrollStateManager()
            if (r1 == 0) goto L45
            com.ss.android.ugc.aweme.flowfeed.utils.IHittingArea r0 = r1.LJII
        L32:
            boolean r0 = r0 instanceof X.InterfaceC883500YeX
            if (r0 == 0) goto L41
            if (r1 == 0) goto L3a
            com.ss.android.ugc.aweme.flowfeed.utils.IHittingArea r3 = r1.LJII
        L3a:
            java.lang.String r0 = "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.ISearchMultiColumnHittingArea"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r0)
            X.0YeX r3 = (X.InterfaceC883500YeX) r3
        L41:
            return r3
        L42:
            r1 = r3
            goto L21
        L44:
            r1 = r3
        L45:
            r0 = r3
            goto L32
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.multicolumn.MultiColumnModule.I0():X.0YeX");
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0156  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void L0() {
        /*
            Method dump skipped, instructions count: 369
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.multicolumn.MultiColumnModule.L0():void");
    }

    @Override // X.C0Y2B
    public final boolean LLLLLLJ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bindPosition:");
        sb.append(i);
        sb.append(", isFullSpan:");
        sb.append(!this.p.contains(Integer.valueOf(i)));
        StringBuilderCache.release(sb);
        return !this.p.contains(Integer.valueOf(i));
    }

    public final void K0(C898510Z6o c898510Z6o) {
        GlobalDoodleConfig globalDoodleConfigLJFF;
        FragmentActivity fragmentActivity;
        int i;
        if (MixMultiColumnExperiment.LIZIZ) {
            SearchResultParam searchResultParamLJIIIZ = null;
            if (c898510Z6o != null && (globalDoodleConfigLJFF = C898070Z4w.LJFF(c898510Z6o)) != null) {
                Lazy<Keva> lazy = MultiColumnViewModel.f9482m;
                C0ZHL c0zhlB0 = B0();
                if (c0zhlB0 != null) {
                    fragmentActivity = c0zhlB0.LIZJ;
                } else {
                    fragmentActivity = null;
                }
                MultiColumnViewModel multiColumnViewModelLIZIZ = C886210Yiu.LIZIZ(fragmentActivity);
                if (multiColumnViewModelLIZIZ != null) {
                    Integer numValueOf = Integer.valueOf(globalDoodleConfigLJFF.getDoubleColumnButtonStyle());
                    C0ZHL c0zhlB02 = B0();
                    if (c0zhlB02 != null) {
                        searchResultParamLJIIIZ = C897930Z4i.LJIIIZ(c0zhlB02);
                    }
                    if (numValueOf != null) {
                        numValueOf.intValue();
                        multiColumnViewModelLIZIZ.b.setValue(numValueOf);
                        if (!Intrinsics.areEqual(numValueOf, multiColumnViewModelLIZIZ.c.getValue())) {
                            multiColumnViewModelLIZIZ.c.setValue(numValueOf);
                        }
                        if (multiColumnViewModelLIZIZ.gl1() && SearchAutoMultiColumnExperiment.LIZ()) {
                            if (numValueOf.intValue() == 1) {
                                i = 1;
                            } else {
                                i = 2;
                            }
                            if (searchResultParamLJIIIZ != null && searchResultParamLJIIIZ.getDoubleColumnMode() != i) {
                                searchResultParamLJIIIZ.setDoubleColumnMode(i);
                            }
                            C883510YeY value = multiColumnViewModelLIZIZ.fl1().getValue();
                            if (value != null && value.LIZ == i) {
                                return;
                            }
                            multiColumnViewModelLIZIZ.fl1().setValue(new C883510YeY(null, i, false, false, 28));
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:174:0x02ab  */
    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLLLLLZIL(X.C0ZHL r8) {
        /*
            Method dump skipped, instructions count: 696
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.multicolumn.MultiColumnModule.LLLLLLLZIL(X.0ZHL):void");
    }

    @Override // X.C0Y2B
    public final void R(FeedStructModel feedStructModel, int i) {
        ISearchData iSearchData;
        Intrinsics.checkNotNullParameter(feedStructModel, "feedStructModel");
        BusinessDataItem businessDataItem = feedStructModel.getBusinessDataItem();
        Object data = null;
        if (businessDataItem != null) {
            data = businessDataItem.getData();
        }
        if ((data instanceof ISearchData) && (iSearchData = (ISearchData) data) != null && !iSearchData.isFullSpan()) {
            this.p.add(Integer.valueOf(i));
            return;
        }
        InterfaceC883500YeX interfaceC883500YeXI0 = I0();
        if (interfaceC883500YeXI0 == null) {
            return;
        }
        interfaceC883500YeXI0.LJI(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ce  */
    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r6, android.os.Bundle r7) {
        /*
            r5 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r1 = "onViewCreated"
            java.lang.String r0 = "business"
            boolean r0 = com.bytedance.timon.scenecontext.SceneContextTracker.push(r5, r1, r0)
            super.onViewCreated(r6, r7)
            com.bytedance.timon.scenecontext.SceneContextTracker.pop(r0)
            X.0ZHL r0 = r5.B0()
            r4 = 0
            if (r0 == 0) goto Lce
            X.0YAt r0 = r0.LIZLLL
            if (r0 == 0) goto Lce
            java.util.List r0 = r0.LIZIZ()
            java.util.Iterator r2 = r0.iterator()
        L26:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Lcb
            java.lang.Object r1 = r2.next()
            boolean r0 = r1 instanceof X.InterfaceC891850Ys0
            if (r0 == 0) goto L26
        L34:
            boolean r0 = r1 instanceof X.InterfaceC891850Ys0
            if (r0 != 0) goto L39
            r1 = r4
        L39:
            X.0Ys0 r1 = (X.InterfaceC891850Ys0) r1
            if (r1 == 0) goto Lce
            android.view.View r3 = r1.LJJIJL()
        L41:
            boolean r0 = r3 instanceof androidx.recyclerview.widget.RecyclerView
            if (r0 == 0) goto Lc8
            androidx.recyclerview.widget.RecyclerView r3 = (androidx.recyclerview.widget.RecyclerView) r3
        L47:
            X.0ZHL r0 = r5.B0()
            if (r0 == 0) goto Lc6
            X.0YAt r0 = r0.LIZLLL
            if (r0 == 0) goto Lc6
            java.util.List r0 = r0.LIZIZ()
            java.util.Iterator r2 = r0.iterator()
        L59:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Lc4
            java.lang.Object r1 = r2.next()
            boolean r0 = r1 instanceof X.InterfaceC899590ZAs
            if (r0 == 0) goto L59
        L67:
            boolean r0 = r1 instanceof X.InterfaceC899590ZAs
            if (r0 != 0) goto L6c
            r1 = r4
        L6c:
            X.0ZAs r1 = (X.InterfaceC899590ZAs) r1
            if (r1 == 0) goto Lc6
            com.google.android.material.appbar.AppBarLayout r1 = r1.LJIILL()
        L74:
            if (r3 == 0) goto Lc1
            if (r1 == 0) goto Lc1
            kotlin.Lazy r0 = r5.k
            java.lang.Object r0 = r0.getValue()
            X.0gdb r0 = (X.InterfaceC1177480gdb) r0
            r0.rW0(r3, r1)
            boolean r0 = X.C860140Xhx.LIZ()
            if (r0 == 0) goto Lc1
            kotlin.Lazy r0 = r5.k
            java.lang.Object r3 = r0.getValue()
            X.0gdb r3 = (X.InterfaceC1177480gdb) r3
            X.0ZHL r0 = r5.B0()
            if (r0 == 0) goto Lbe
            X.0YAt r0 = r0.LIZLLL
            if (r0 == 0) goto Lbe
            java.util.List r0 = r0.LIZIZ()
            java.util.Iterator r2 = r0.iterator()
        La3:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Lc2
            java.lang.Object r1 = r2.next()
            boolean r0 = r1 instanceof X.InterfaceC891850Ys0
            if (r0 == 0) goto La3
        Lb1:
            boolean r0 = r1 instanceof X.InterfaceC891850Ys0
            if (r0 != 0) goto Lb6
            r1 = r4
        Lb6:
            X.0Ys0 r1 = (X.InterfaceC891850Ys0) r1
            if (r1 == 0) goto Lbe
            android.view.View r4 = r1.LJJIJL()
        Lbe:
            r3.Xb1(r4)
        Lc1:
            return
        Lc2:
            r1 = r4
            goto Lb1
        Lc4:
            r1 = r4
            goto L67
        Lc6:
            r1 = r4
            goto L74
        Lc8:
            r3 = r4
            goto L47
        Lcb:
            r1 = r4
            goto L34
        Lce:
            r3 = r4
            goto L41
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.multicolumn.MultiColumnModule.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x0094 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x000b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0134  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void J0(int r8, com.ss.ugc.android.cachalot.core.model.FeedModel r9, boolean r10) {
        /*
            Method dump skipped, instructions count: 344
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.multicolumn.MultiColumnModule.J0(int, com.ss.ugc.android.cachalot.core.model.FeedModel, boolean):void");
    }
}
