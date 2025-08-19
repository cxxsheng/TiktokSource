package com.ss.android.ugc.aweme.feed.adapter;

import X.C1021230cZa;
import X.C1025120cfr;
import X.C1277010jE8;
import X.C1654390t2o;
import X.C800620VMb;
import X.C818850VxY;
import com.bytedance.ies.ugc.nunki.impl.Nunki;
import com.bytedance.ies.ugc.nunki.impl.monitor.NunkiLog;
import com.bytedance.ies.ugc.nunki.utils.NunkiKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.degrade.experiment.FeedModuleBindDelayExp;
import com.ss.android.ugc.aweme.degrade.experiment.FeedModuleInitDelayExp;
import com.ss.android.ugc.aweme.experiment.QContextLifecycleLeakFix;
import com.ss.android.ugc.aweme.experiment.UIManagerBindStateCheckExp;
import com.ss.android.ugc.aweme.feed.experiment.TopViewFeedModuleDelayOpt;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.nunki.FeedBindDelayForDynamicScoreAB;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchInnerInteractionDelayExperiment;
import java.lang.ref.SoftReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS209S1100000_33;
import kotlin.jvm.internal.ALambdaS307S0300000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public class AsyncQUIManager {
    public static boolean LJIIJJI;
    public static int LJIIL = -1;
    public final QUIManager LIZ;
    public Runnable LIZIZ;
    public String LIZJ;
    public final SoftReference<Set<Pair<QUIManager, Class<? extends QUIModule>>>> LIZLLL;
    public final C1021230cZa LJ;
    public final C1654390t2o LJFF;
    public int LJI;
    public int LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;

    public final void LJ() {
        Runnable runnable = this.LIZIZ;
        if (runnable != null) {
            Intrinsics.checkNotNull(runnable);
            runnable.run();
            this.LIZIZ = null;
        }
    }

    public AsyncQUIManager() {
        QUIManager qUIManager = new QUIManager();
        Lazy lazy = QContextLifecycleLeakFix.LIZ;
        boolean z = true;
        if (((Number) lazy.getValue()).intValue() != 1 && ((Number) lazy.getValue()).intValue() != 2) {
            z = false;
        }
        qUIManager.setQContextLifecycleLeakFix(z);
        qUIManager.setInnerCheckBindState(((Boolean) UIManagerBindStateCheckExp.LIZIZ.getValue()).booleanValue());
        this.LIZ = qUIManager;
        this.LIZLLL = new SoftReference<>(new LinkedHashSet());
        this.LJ = (C1021230cZa) FeedModuleBindDelayExp.LIZIZ.getValue();
        this.LJFF = (C1654390t2o) FeedModuleInitDelayExp.LIZIZ.getValue();
        this.LJI = -1;
    }

    public boolean LIZLLL() {
        if (this.LJ.LIZIZ() && Intrinsics.areEqual(this.LIZJ, "homepage_hot")) {
            C1021230cZa c1021230cZa = FeedModuleBindDelayExp.LIZ;
            if (FeedModuleBindDelayExp.LIZJ && this.LJI >= this.LJ.LIZLLL() && this.LJI < this.LJ.LIZ()) {
                return true;
            }
        }
        if (Intrinsics.areEqual(this.LIZJ, "general_search")) {
            Lazy lazy = SearchInnerInteractionDelayExperiment.LIZ;
            if (((Boolean) SearchInnerInteractionDelayExperiment.LIZ.getValue()).booleanValue()) {
                return true;
            }
        }
        if (!TopViewFeedModuleDelayOpt.LIZ(this.LJI, this.LIZJ)) {
            return false;
        }
        return true;
    }

    public <T extends QUIModule> void LJI(Class<T> moduleClass) {
        Intrinsics.checkNotNullParameter(moduleClass, "moduleClass");
        LJ();
        this.LIZ.unbind(moduleClass);
        Set<Pair<QUIManager, Class<? extends QUIModule>>> set = this.LIZLLL.get();
        if (set != null && (!set.isEmpty())) {
            Iterator<Pair<QUIManager, Class<? extends QUIModule>>> it = set.iterator();
            while (it.hasNext()) {
                Pair<QUIManager, Class<? extends QUIModule>> next = it.next();
                QUIManager first = next.getFirst();
                Class<? extends QUIModule> second = next.getSecond();
                LJ();
                first.unbind(second);
                it.remove();
            }
        }
    }

    public final void LIZJ(Class cls, QModel qModel) {
        C1025120cfr c1025120cfr;
        if ((qModel instanceof VideoItemParams) && ((c1025120cfr = ((VideoItemParams) qModel).feedItemFragment) == null || c1025120cfr.getActivity() == null)) {
            return;
        }
        LJ();
        this.LIZ.bind(cls, qModel);
        Set<Pair<QUIManager, Class<? extends QUIModule>>> set = this.LIZLLL.get();
        if (set != null) {
            set.add(new Pair<>(this.LIZ, cls));
        }
    }

    public void LIZIZ(final Class moduleClass, final VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(moduleClass, "moduleClass");
        if (TopViewFeedModuleDelayOpt.LIZ(this.LJI, this.LIZJ)) {
            NunkiKt.LIZ(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.feed.adapter.AsyncQUIManager$bindDelay$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    C1025120cfr c1025120cfr;
                    QModel qModel = videoItemParams;
                    if (!(qModel instanceof VideoItemParams) || ((c1025120cfr = ((VideoItemParams) qModel).feedItemFragment) != null && c1025120cfr.getActivity() != null)) {
                        this.LJ();
                        this.LIZ.bind(moduleClass, videoItemParams);
                        Set<Pair<QUIManager, Class<? extends QUIModule>>> set = this.LIZLLL.get();
                        if (set != null) {
                            set.add(new Pair<>(this.LIZ, moduleClass));
                        }
                    }
                    return Unit.INSTANCE;
                }
            });
            return;
        }
        if (((Boolean) FeedBindDelayForDynamicScoreAB.LIZ.getValue()).booleanValue()) {
            NunkiKt.LIZ(new ALambdaS307S0300000_33(this, (AsyncQUIManager) videoItemParams, (QModel) moduleClass, (Class<Object>) 0));
            return;
        }
        ALambdaS307S0300000_33 aLambdaS307S0300000_33 = new ALambdaS307S0300000_33(this, (AsyncQUIManager) videoItemParams, (QModel) moduleClass, (Class<Object>) 1);
        Nunki nunki = C818850VxY.LIZ;
        if (nunki.LJIIIIZZ && nunki.LJII) {
            if (!C800620VMb.LIZ()) {
                aLambdaS307S0300000_33.invoke();
                return;
            } else {
                C1277010jE8.LIZLLL(aLambdaS307S0300000_33, new ALambdaS209S1100000_33("feed_module_bind_new", aLambdaS307S0300000_33, 8));
                return;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("nunki is not working!!!hasInit:");
        sb.append(nunki.LJII);
        NunkiLog.LIZIZ(StringBuilderCache.release(sb));
        aLambdaS307S0300000_33.invoke();
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0073, code lost:
    
        if (r10.LJI >= com.bytedance.ies.abmock.ABManager.getInstance().getIntValue(true, "quick_bind_scatter_num_ab", 31744, 2)) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x007e, code lost:
    
        if (com.bytedance.ies.abmock.ABManager.getInstance().getIntValue(true, "quick_bind_scatter_ab", 31744, 0) != 3) goto L80;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(final java.lang.Class r11, final com.ss.android.ugc.aweme.feed.model.VideoItemParams r12) {
        /*
            Method dump skipped, instructions count: 450
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.adapter.AsyncQUIManager.LIZ(java.lang.Class, com.ss.android.ugc.aweme.feed.model.VideoItemParams):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(com.ss.android.ugc.aweme.kiwi.ui.QUIModule r12, android.content.Context r13, androidx.fragment.app.Fragment r14, boolean r15) {
        /*
            r11 = this;
            java.lang.String r0 = "root"
            r7 = r12
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "context"
            r8 = r13
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            r6 = r11
            java.lang.String r0 = r6.LIZJ
            java.lang.String r1 = "homepage_hot"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            r3 = 1
            if (r0 == 0) goto L1e
            int r0 = com.ss.android.ugc.aweme.feed.adapter.AsyncQUIManager.LJIIL
            int r0 = r0 + 1
            com.ss.android.ugc.aweme.feed.adapter.AsyncQUIManager.LJIIL = r0
        L1e:
            boolean r0 = r6.LJIIJ
            r9 = r15
            r5 = r14
            if (r0 != 0) goto L4c
            X.0t2o r0 = r6.LJFF
            boolean r0 = r0.LIZIZ()
            if (r0 == 0) goto L4c
            java.lang.String r0 = r6.LIZJ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L4c
            boolean r0 = com.ss.android.ugc.aweme.degrade.experiment.FeedModuleBindDelayExp.LIZJ
            if (r0 == 0) goto L4c
            int r1 = com.ss.android.ugc.aweme.feed.adapter.AsyncQUIManager.LJIIL
            X.0t2o r0 = r6.LJFF
            int r0 = r0.LIZLLL()
            if (r1 < r0) goto L4c
            int r1 = com.ss.android.ugc.aweme.feed.adapter.AsyncQUIManager.LJIIL
            X.0t2o r0 = r6.LJFF
            int r0 = r0.LIZ()
            if (r1 < r0) goto L75
        L4c:
            java.lang.String r1 = r6.LIZJ
            int r0 = com.ss.android.ugc.aweme.feed.adapter.AsyncQUIManager.LJIIL
            boolean r0 = com.ss.android.ugc.aweme.feed.experiment.TopViewFeedModuleDelayOpt.LIZIZ(r0, r1)
            if (r0 != 0) goto L75
            com.ss.android.ugc.aweme.kiwi.ui.QUIManager r0 = r6.LIZ
            r0.init(r7, r8, r5, r9)
        L5b:
            boolean r0 = com.ss.android.ugc.aweme.feed.adapter.AsyncQUIManager.LJIIJJI
            if (r0 != 0) goto L74
            X.0t2n r1 = com.ss.android.ugc.aweme.kiwi.ui.QUIManager.Companion
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.experiment.QuickFrameworkOptAB.LIZIZ
            java.lang.Object r0 = r0.getValue()
            X.0t2m r0 = (X.C1654370t2m) r0
            boolean r0 = r0.LIZ()
            r1.getClass()
            com.ss.android.ugc.aweme.kiwi.ui.QUIManager.bindInnerGlobalOpt = r0
            com.ss.android.ugc.aweme.feed.adapter.AsyncQUIManager.LJIIJJI = r3
        L74:
            return
        L75:
            r6.LJIIIZ = r3
            java.lang.String r1 = r6.LIZJ
            int r0 = com.ss.android.ugc.aweme.feed.adapter.AsyncQUIManager.LJIIL
            boolean r0 = com.ss.android.ugc.aweme.feed.experiment.TopViewFeedModuleDelayOpt.LIZIZ(r0, r1)
            if (r0 == 0) goto L8e
            com.ss.android.ugc.aweme.feed.experiment.TopViewFeedModuleDelayOpt.LIZJ(r5, r3)
            kotlin.jvm.internal.ALambdaS27S0410000_33 r4 = new kotlin.jvm.internal.ALambdaS27S0410000_33
            r10 = 0
            r4.<init>(r5, r6, r7, r8, r9, r10)
            com.bytedance.ies.ugc.nunki.utils.NunkiKt.LIZ(r4)
            goto L5b
        L8e:
            kotlin.jvm.internal.ALambdaS27S0410000_33 r4 = new kotlin.jvm.internal.ALambdaS27S0410000_33
            r10 = 1
            r4.<init>(r5, r6, r7, r8, r9, r10)
            com.bytedance.ies.ugc.nunki.impl.Nunki r2 = X.C818850VxY.LIZ
            boolean r0 = r2.LJIIIIZZ
            if (r0 == 0) goto Lb5
            boolean r0 = r2.LJII
            if (r0 == 0) goto Lb5
            boolean r0 = X.C800620VMb.LIZ()
            if (r0 != 0) goto La8
            r4.invoke()
            goto L5b
        La8:
            kotlin.jvm.internal.ALambdaS209S1100000_33 r2 = new kotlin.jvm.internal.ALambdaS209S1100000_33
            java.lang.String r1 = "feed_module_bind_new"
            r0 = 9
            r2.<init>(r1, r4, r0)
            X.C1277010jE8.LIZLLL(r4, r2)
            goto L5b
        Lb5:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "nunki is not working!!!hasInit:"
            r1.append(r0)
            boolean r0 = r2.LJII
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.ies.ugc.nunki.impl.monitor.NunkiLog.LIZIZ(r0)
            r4.invoke()
            goto L5b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.adapter.AsyncQUIManager.LJFF(com.ss.android.ugc.aweme.kiwi.ui.QUIModule, android.content.Context, androidx.fragment.app.Fragment, boolean):void");
    }
}
