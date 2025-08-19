package com.ss.android.ugc.aweme.homepage.dot;

import X.C1017803rh;
import X.C14ED;
import X.C1BN0;
import X.C2209671BTm;
import X.InterfaceC1234520i7b;
import Y.AObserverS240S0100000_8;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes54.dex */
public final class TabBadgeStyleMonitorManager {
    public final FragmentActivity LIZ;
    public final CoroutineScope LIZIZ;
    public Job LIZJ;
    public final Lazy LIZLLL;
    public final TabBadgeStyleMonitorManager$topTabChangeListener$1 LJ;
    public final AObserverS240S0100000_8 LJFF;

    public final void LIZLLL() {
        CoroutineScopeKt.cancel$default(this.LIZIZ, null, 1, null);
    }

    public final void LIZIZ() {
        C2209671BTm viewModel;
        MutableLiveData<Boolean> mutableLiveData;
        C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
        if (mPFTabChangeAbility != null) {
            mPFTabChangeAbility.yV(this.LJ, "homepage_home");
        }
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null && (viewModel = topTabAbility.getViewModel()) != null && (mutableLiveData = viewModel.b) != null) {
            mutableLiveData.observe(this.LIZ, this.LJFF);
        }
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [com.ss.android.ugc.aweme.homepage.dot.TabBadgeStyleMonitorManager$topTabChangeListener$1] */
    public TabBadgeStyleMonitorManager(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        this.LIZIZ = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(552));
        this.LJ = new InterfaceC1234520i7b() { // from class: com.ss.android.ugc.aweme.homepage.dot.TabBadgeStyleMonitorManager$topTabChangeListener$1
            @Override // X.InterfaceC1234520i7b
            public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
                Integer numLIZJ;
                Integer numLJ;
                Intrinsics.checkNotNullParameter(tabId, "tabId");
                Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
                Job job = this.a.LIZJ;
                if (job != null) {
                    Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                }
                C1017803rh c1017803rh = (C1017803rh) this.a.LIZLLL.getValue();
                if (c1017803rh != null && (numLIZJ = c1017803rh.LIZJ()) != null) {
                    long jIntValue = numLIZJ.intValue() * 1000;
                    C1017803rh c1017803rh2 = (C1017803rh) this.a.LIZLLL.getValue();
                    if (c1017803rh2 != null && (numLJ = c1017803rh2.LJ()) != null) {
                        int iIntValue = numLJ.intValue();
                        TabBadgeStyleMonitorManager tabBadgeStyleMonitorManager = this.a;
                        tabBadgeStyleMonitorManager.LIZJ = BuildersKt__Builders_commonKt.launch$default(tabBadgeStyleMonitorManager.LIZIZ, Dispatchers.getMain(), null, new TabBadgeStyleMonitorManager$topTabChangeListener$1$onChange$1(iIntValue, jIntValue, this.a, tabId, null), 2, null);
                    }
                }
            }
        };
        this.LJFF = new AObserverS240S0100000_8(this, 8);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(kotlin.coroutines.Continuation<? super java.lang.Double> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.ss.android.ugc.aweme.homepage.dot.TabBadgeStyleMonitorManager$getContrastRatio$1
            if (r0 == 0) goto L89
            r5 = r7
            com.ss.android.ugc.aweme.homepage.dot.TabBadgeStyleMonitorManager$getContrastRatio$1 r5 = (com.ss.android.ugc.aweme.homepage.dot.TabBadgeStyleMonitorManager$getContrastRatio$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L89
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r1 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r3 = 1
            if (r0 == 0) goto L61
            if (r0 != r3) goto L8f
            java.lang.Object r0 = r5.L$0
            com.ss.android.ugc.aweme.homepage.dot.TabBadgeStyleMonitorManager r0 = (com.ss.android.ugc.aweme.homepage.dot.TabBadgeStyleMonitorManager) r0
            kotlin.ResultKt.throwOnFailure(r1)
        L26:
            java.lang.Integer r1 = (java.lang.Integer) r1
            if (r1 == 0) goto L97
            int r4 = r1.intValue()
            androidx.fragment.app.FragmentActivity r1 = r0.LIZ
            r0 = 2131099990(0x7f060156, float:1.7812349E38)
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r1, r0)
            double r2 = androidx.core.graphics.ColorUtils.calculateContrast(r0, r4)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "getContrastRatio, ratio: "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = ", backgroundColor: "
            r1.append(r0)
            java.lang.String r0 = java.lang.Integer.toHexString(r4)
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "TabBadgeStyleMonitorManager"
            com.ss.android.agilelogger.ALog.i(r0, r1)
            java.lang.Double r0 = kotlin.coroutines.jvm.internal.Boxing.boxDouble(r2)
            return r0
        L61:
            kotlin.ResultKt.throwOnFailure(r1)
            kotlin.Lazy r0 = r6.LIZLLL
            java.lang.Object r0 = r0.getValue()
            X.03rh r0 = (X.C1017803rh) r0
            if (r0 == 0) goto L97
            java.lang.Integer r0 = r0.LIZLLL()
            if (r0 == 0) goto L97
            int r2 = r0.intValue()
            com.ss.android.ugc.aweme.homepage.dot.utils.BadgeStyleColorUtil r1 = com.ss.android.ugc.aweme.homepage.dot.utils.BadgeStyleColorUtil.LIZ
            androidx.fragment.app.FragmentActivity r0 = r6.LIZ
            r5.L$0 = r6
            r5.label = r3
            java.lang.Object r1 = r1.LIZJ(r0, r2, r5)
            if (r1 != r4) goto L87
            return r4
        L87:
            r0 = r6
            goto L26
        L89:
            com.ss.android.ugc.aweme.homepage.dot.TabBadgeStyleMonitorManager$getContrastRatio$1 r5 = new com.ss.android.ugc.aweme.homepage.dot.TabBadgeStyleMonitorManager$getContrastRatio$1
            r5.<init>(r6, r7)
            goto L12
        L8f:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L97:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.dot.TabBadgeStyleMonitorManager.LIZ(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x022f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(java.lang.String r15, java.lang.String r16, kotlin.coroutines.Continuation<? super kotlin.Unit> r17) {
        /*
            Method dump skipped, instructions count: 574
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.dot.TabBadgeStyleMonitorManager.LIZJ(java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
