package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.autoplay;

import X.AbstractC881270Yaw;
import X.C0Y1F;
import X.C0YQR;
import X.C0YR8;
import X.C0Z2H;
import X.C1181120gjT;
import X.C867380Xtd;
import X.C867740XuD;
import X.C880740Ya5;
import X.C880790YaA;
import X.C881100Yaf;
import X.C883510YeY;
import X.C886210Yiu;
import X.InterfaceC884120YfX;
import X.InterfaceC887870Yla;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchCardUiInfo;
import com.ss.android.ugc.aweme.discover.ui.MultiColumnViewModel;
import com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchMultiColumnOptV1;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.MixMultiColumnExperiment;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.MixSearchReRankExperiment;
import com.ss.android.ugc.aweme.search.adapter.phone.SearchMultiColumnUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class TwoColumnPlayManager extends C880740Ya5 {

    /* renamed from: t, reason: collision with root package name */
    public final C0Z2H f9517t;
    public final Lazy u;
    public final Lazy v;
    public Function1<? super Integer, Unit> w;

    public final MultiColumnViewModel LJIJI() {
        Context context;
        Lazy<Keva> lazy = MultiColumnViewModel.f9482m;
        Fragment fragment = this.b;
        if (fragment != null) {
            context = fragment.getContext();
        } else {
            context = null;
        }
        return C886210Yiu.LIZIZ(context);
    }

    public final int LJIJJ() {
        NextLiveData<C883510YeY> nextLiveDataFl1;
        C883510YeY value;
        if (SearchMultiColumnOptV1.LIZ()) {
            Fragment fragment = this.b;
            Intrinsics.checkNotNullExpressionValue(fragment, "fragment");
            return SearchMultiColumnUtils.LIZIZ(fragment);
        }
        MultiColumnViewModel multiColumnViewModelLJIJI = LJIJI();
        if (multiColumnViewModelLJIJI != null && (nextLiveDataFl1 = multiColumnViewModelLJIJI.fl1()) != null && (value = nextLiveDataFl1.getValue()) != null) {
            return value.LIZ;
        }
        return 2;
    }

    @Override // X.C880740Ya5
    public final int LIZJ(int i) {
        C867740XuD c867740XuDLIZ;
        boolean z;
        boolean zLIZ;
        Fragment fragment = this.b;
        if (fragment != null) {
            c867740XuDLIZ = C867380Xtd.LIZ(fragment);
        } else {
            c867740XuDLIZ = null;
        }
        if (c867740XuDLIZ != null && c867740XuDLIZ.a == i) {
            z = true;
        } else {
            z = false;
        }
        if ((!z || LJIJJ() != 2) && SettingsManager.getInstance().getIntValue("search_multi_column_scroll", 1) == 1) {
            SearchCardUiInfo searchCardUiInfoLJ = LJ(i);
            MultiColumnViewModel multiColumnViewModelLJIJI = LJIJI();
            if (SearchMultiColumnOptV1.LIZ()) {
                zLIZ = C0Y1F.LIZIZ(searchCardUiInfoLJ);
            } else {
                zLIZ = C0YQR.LIZ(multiColumnViewModelLJIJI);
            }
            if (MixMultiColumnExperiment.LIZJ && zLIZ && i > 0 && searchCardUiInfoLJ != null && searchCardUiInfoLJ.getAlignStyleLayout() == 2) {
                return i - 1;
            }
            return i;
        }
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIJJLI(int r8) {
        /*
            r7 = this;
            boolean r0 = com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.MultiColumnInnerReRankExperiment.LIZ()
            r6 = 1
            if (r0 == 0) goto Laa
            int r1 = r7.LJIJJ()
            r0 = 2
            if (r1 != r0) goto Laa
            r4 = 1
        Lf:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.MultiColumnAnchorFix.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto La8
            kotlin.Lazy r0 = r7.u
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L2f
            boolean r0 = r7.l
            if (r0 == 0) goto La8
        L2f:
            com.ss.android.ugc.aweme.discover.mixfeed.SearchCardUiInfo r1 = r7.LJ(r8)
            com.ss.android.ugc.aweme.discover.ui.MultiColumnViewModel r0 = r7.LJIJI()
            boolean r0 = X.C0YQR.LIZIZ(r1, r0)
            if (r0 == 0) goto La8
            r5 = 1
        L3e:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.detail.MixSearchReRankAnchorSettings.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto La6
            X.0Z2H r0 = r7.f9517t
            if (r0 == 0) goto La4
            java.lang.String r1 = r0.LIZLLL
        L52:
            java.lang.String r0 = "general"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto La6
            X.0Yaw r1 = com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.MixSearchReRankExperiment.LIZ
            X.0Yaf r0 = X.C881100Yaf.LIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto La6
            kotlin.Lazy r0 = r7.u
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L76
            boolean r0 = r7.l
            if (r0 == 0) goto La6
        L76:
            r3 = 1
        L77:
            java.lang.String r2 = "AutoPlayManager"
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "noNeedToAnchor: condition1--"
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = "   condition2--"
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = "   condition3--"
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1181120gjT.LIZLLL(r2, r0)
            if (r4 != 0) goto La3
            if (r5 != 0) goto La3
            if (r3 != 0) goto La3
            r6 = 0
        La3:
            return r6
        La4:
            r1 = 0
            goto L52
        La6:
            r3 = 0
            goto L77
        La8:
            r5 = 0
            goto L3e
        Laa:
            r4 = 0
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.autoplay.TwoColumnPlayManager.LJIJJLI(int):boolean");
    }

    @Override // X.C880740Ya5
    public final void LJIILLIIL(int i, int i2) {
        if (LJIJJLI(i)) {
            AbstractC881270Yaw abstractC881270Yaw = MixSearchReRankExperiment.LIZ;
            if (Intrinsics.areEqual(MixSearchReRankExperiment.LIZ, C881100Yaf.LIZ)) {
                LJIILL(true);
            }
            C1181120gjT.LIZLLL("AutoPlayManager", "tryScroll: hit noNeedToAnchor");
            return;
        }
        super.LJIILLIIL(i, i2);
    }

    @Override // X.C880740Ya5
    public final void LJIIZILJ(int i, boolean z, boolean z2) {
        if (LJIJJLI(i)) {
            Function1<? super Integer, Unit> function1 = this.w;
            if (function1 != null) {
                C880790YaA c880790YaA = (C880790YaA) this.v.getValue();
                if (c880790YaA != null) {
                    i = c880790YaA.a;
                }
                function1.invoke(Integer.valueOf(i));
            }
            C880790YaA c880790YaA2 = (C880790YaA) this.v.getValue();
            if (c880790YaA2 != null) {
                c880790YaA2.a = -1;
            }
            if (Intrinsics.areEqual(MixSearchReRankExperiment.LIZ, C881100Yaf.LIZ)) {
                LJIILL(true);
            }
            C1181120gjT.LIZLLL("AutoPlayManager", "tryScrollToAnchor: hit noNeedToAnchor");
            return;
        }
        Function1<? super Integer, Unit> function12 = this.w;
        if (function12 != null) {
            function12.invoke(Integer.valueOf(i));
        }
        super.LJIIZILJ(i, z, z2);
    }

    public TwoColumnPlayManager(C0Z2H c0z2h, Fragment fragment, View view, RecyclerViewAbstract recyclerViewAbstract, InterfaceC884120YfX interfaceC884120YfX, TabFeedModel tabFeedModel, InterfaceC887870Yla<Object> interfaceC887870Yla, C0YR8 c0yr8) {
        super(c0z2h, fragment, view, recyclerViewAbstract, interfaceC884120YfX, tabFeedModel, interfaceC887870Yla, c0yr8);
        this.f9517t = c0z2h;
        this.u = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(319));
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(fragment, 417));
    }
}
