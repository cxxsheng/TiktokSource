package kotlin.jvm.internal;

import X.InterfaceC1681770tky;
import X.InterfaceC202373140i;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.feed.FeedAdIdentifyHelper;
import com.ss.android.ugc.aweme.commercialize.service.CommercializeGlueService;
import com.ss.android.ugc.aweme.commercialize.service.preload.FeedAdComponentPreloadPositionThreshold;
import com.ss.android.ugc.aweme.feed.adapter.FeedTypeConfig;
import com.ss.android.ugc.aweme.feed.adapter.snapshot.VideoSnapshotAdapter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes28.dex */
public class ALambdaS122S0201000_33 extends Lambda implements Function0 {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS122S0201000_33 aLambdaS122S0201000_33) {
        FeedTypeConfig typeConfigByType = ((VideoSnapshotAdapter) aLambdaS122S0201000_33.l1).getTypeConfigByType(aLambdaS122S0201000_33.i2);
        View viewCreateItemView = ((VideoSnapshotAdapter) aLambdaS122S0201000_33.l1).createItemView(typeConfigByType, (ViewGroup) aLambdaS122S0201000_33.l0, false);
        viewCreateItemView.setTag(R.id.iim, Integer.valueOf(aLambdaS122S0201000_33.i2));
        viewCreateItemView.setTag(R.id.iih, typeConfigByType.LIZ());
        return viewCreateItemView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS122S0201000_33 aLambdaS122S0201000_33) {
        InterfaceC1681770tky interfaceC1681770tky;
        IBaseListFragmentPanel iBaseListFragmentPanelLl;
        InterfaceC202373140i adapter;
        int i;
        Aweme item;
        Fragment fragment = (Fragment) aLambdaS122S0201000_33.l1;
        int i2 = aLambdaS122S0201000_33.i2;
        Function2 function2 = (Function2) aLambdaS122S0201000_33.l0;
        try {
            Lazy lazy = FeedAdIdentifyHelper.LIZ;
            boolean zLIZ = FeedAdIdentifyHelper.LIZ(fragment);
            for (int iIntValue = ((Number) FeedAdIdentifyHelper.LIZ.getValue()).intValue(); -1 < iIntValue; iIntValue--) {
                Lazy lazy2 = FeedAdIdentifyHelper.LIZ;
                if ((fragment instanceof InterfaceC1681770tky) && (interfaceC1681770tky = (InterfaceC1681770tky) fragment) != null && (iBaseListFragmentPanelLl = interfaceC1681770tky.Ll()) != null && (adapter = iBaseListFragmentPanelLl.getAdapter()) != null) {
                    if (zLIZ) {
                        i = i2 + iIntValue;
                    } else {
                        i = i2 - iIntValue;
                    }
                    if (i >= 0 && i < adapter.getCount() && (item = adapter.getItem(i)) != null && i2 >= ((Number) FeedAdComponentPreloadPositionThreshold.LIZIZ.getValue()).intValue() && CommercializeGlueService.LJJIFFI().LJIILIIL(item)) {
                        function2.invoke(item, Integer.valueOf(iIntValue));
                    }
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.f.FeedAdIdentifyHelper$onFeedPageStatChange$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS122S0201000_33 r4) {
        /*
            java.lang.Object r0 = r4.l0
            com.ss.android.ugc.aweme.kiwi.ui.QUIModule r0 = (com.ss.android.ugc.aweme.kiwi.ui.QUIModule) r0
            com.ss.android.ugc.aweme.kiwi.ui.QUIModule r1 = r0.getParent()
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.kiwi.ui.GraduallyRenderUIModule
            r2 = 1
            if (r0 == 0) goto Laa
            com.ss.android.ugc.aweme.kiwi.ui.GraduallyRenderUIModule r1 = (com.ss.android.ugc.aweme.kiwi.ui.GraduallyRenderUIModule) r1
            boolean r0 = r1.shouldGraduallyRender()
            if (r0 == 0) goto Laa
        L15:
            java.lang.Object r0 = r4.l0
            com.ss.android.ugc.aweme.kiwi.ui.QUIModule r0 = (com.ss.android.ugc.aweme.kiwi.ui.QUIModule) r0
            r0.setViewCreated$kiwi_release(r2)
            java.lang.Object r1 = r4.l0
            com.ss.android.ugc.aweme.kiwi.ui.QUIModule r1 = (com.ss.android.ugc.aweme.kiwi.ui.QUIModule) r1
            android.view.View r0 = r1.getView()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r1.onViewCreated(r0)
            java.lang.Object r0 = r4.l1
            com.ss.android.ugc.aweme.kiwi.ui.QUIManager r0 = (com.ss.android.ugc.aweme.kiwi.ui.QUIManager) r0
            androidx.fragment.app.Fragment r0 = r0.getFragment()
            if (r0 == 0) goto L48
            java.lang.Object r0 = r4.l1
            com.ss.android.ugc.aweme.kiwi.ui.QUIManager r0 = (com.ss.android.ugc.aweme.kiwi.ui.QUIManager) r0
            androidx.fragment.app.Fragment r0 = r0.getFragment()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            androidx.fragment.app.FragmentActivity r0 = r0.getActivity()
            if (r0 != 0) goto L48
        L45:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L48:
            java.lang.Object r0 = r4.l0
            com.ss.android.ugc.aweme.kiwi.ui.QUIModule r0 = (com.ss.android.ugc.aweme.kiwi.ui.QUIModule) r0
            boolean r0 = r0.getPendingBind$kiwi_release()
            if (r0 == 0) goto L76
            java.lang.Object r0 = r4.l0
            com.ss.android.ugc.aweme.kiwi.ui.QUIModule r0 = (com.ss.android.ugc.aweme.kiwi.ui.QUIModule) r0
            com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter r3 = r0.getPresenter$kiwi_release()
            if (r3 == 0) goto L76
            java.lang.Object r0 = r4.l0
            com.ss.android.ugc.aweme.kiwi.ui.QUIModule r0 = (com.ss.android.ugc.aweme.kiwi.ui.QUIModule) r0
            com.ss.android.ugc.aweme.kiwi.model.QModel r2 = r0.getModel$kiwi_release()
            java.lang.Object r0 = r4.l0
            com.ss.android.ugc.aweme.kiwi.ui.QUIModule r0 = (com.ss.android.ugc.aweme.kiwi.ui.QUIModule) r0
            android.view.View r1 = r0.getView()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            java.lang.Object r0 = r4.l1
            com.ss.android.ugc.aweme.kiwi.ui.QUIManager r0 = (com.ss.android.ugc.aweme.kiwi.ui.QUIManager) r0
            r3.bind(r2, r1, r0)
        L76:
            java.lang.Object r0 = r4.l1
            com.ss.android.ugc.aweme.kiwi.ui.QUIManager r0 = (com.ss.android.ugc.aweme.kiwi.ui.QUIManager) r0
            java.util.Map<java.lang.String, java.lang.Integer> r2 = r0.visibilityTracker
            java.lang.Object r0 = r4.l0
            com.ss.android.ugc.aweme.kiwi.ui.QUIModule r0 = (com.ss.android.ugc.aweme.kiwi.ui.QUIModule) r0
            java.lang.String r1 = r0.moduleName()
            int r0 = r4.i2
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2.put(r1, r0)
            java.lang.Object r1 = r4.l0
            com.ss.android.ugc.aweme.kiwi.ui.QUIModule r1 = (com.ss.android.ugc.aweme.kiwi.ui.QUIModule) r1
            int r0 = r4.i2
            boolean r0 = r1.handleVisibility(r0)
            if (r0 != 0) goto L45
            java.lang.Object r0 = r4.l0
            com.ss.android.ugc.aweme.kiwi.ui.QUIModule r0 = (com.ss.android.ugc.aweme.kiwi.ui.QUIModule) r0
            android.view.View r1 = r0.getView()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            int r0 = r4.i2
            r1.setVisibility(r0)
            goto L45
        Laa:
            java.lang.Object r1 = r4.l1
            com.ss.android.ugc.aweme.kiwi.ui.QUIManager r1 = (com.ss.android.ugc.aweme.kiwi.ui.QUIManager) r1
            java.lang.Object r0 = r4.l0
            com.ss.android.ugc.aweme.kiwi.ui.QUIModule r0 = (com.ss.android.ugc.aweme.kiwi.ui.QUIModule) r0
            r1.addModuleView(r0)
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS122S0201000_33.invoke$2(kotlin.jvm.internal.ALambdaS122S0201000_33):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$3(kotlin.jvm.internal.ALambdaS122S0201000_33 r5) {
        /*
            java.lang.Object r0 = r5.l1
            com.ss.android.ugc.aweme.kiwi.ui.QUIManager r0 = (com.ss.android.ugc.aweme.kiwi.ui.QUIManager) r0
            androidx.fragment.app.Fragment r0 = r0.getFragment()
            if (r0 == 0) goto L1e
            java.lang.Object r0 = r5.l1
            com.ss.android.ugc.aweme.kiwi.ui.QUIManager r0 = (com.ss.android.ugc.aweme.kiwi.ui.QUIManager) r0
            androidx.fragment.app.Fragment r0 = r0.getFragment()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            androidx.fragment.app.FragmentActivity r0 = r0.getActivity()
            if (r0 != 0) goto L1e
        L1b:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L1e:
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.aweme.kiwi.ui.QUIModule r0 = (com.ss.android.ugc.aweme.kiwi.ui.QUIModule) r0
            boolean r0 = r0.getViewCreated$kiwi_release()
            if (r0 == 0) goto L1b
            int r1 = r5.i2
            r0 = 8
            if (r1 == r0) goto L5a
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.aweme.kiwi.ui.QUIModule r0 = (com.ss.android.ugc.aweme.kiwi.ui.QUIModule) r0
            com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter r0 = r0.getPresenter$kiwi_release()
            if (r0 == 0) goto L5a
            java.lang.Object r4 = r5.l0
            com.ss.android.ugc.aweme.kiwi.ui.QUIModule r4 = (com.ss.android.ugc.aweme.kiwi.ui.QUIModule) r4
            java.lang.Object r3 = r5.l1
            com.ss.android.ugc.aweme.kiwi.ui.QUIManager r3 = (com.ss.android.ugc.aweme.kiwi.ui.QUIManager) r3
            boolean r0 = r0.hasBind()
            if (r0 != 0) goto L5a
            com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter r2 = r4.getPresenter$kiwi_release()
            if (r2 == 0) goto L5a
            com.ss.android.ugc.aweme.kiwi.model.QModel r1 = r4.getModel$kiwi_release()
            android.view.View r0 = r4.getView()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r2.bind(r1, r0, r3)
        L5a:
            java.lang.Object r0 = r5.l1
            com.ss.android.ugc.aweme.kiwi.ui.QUIManager r0 = (com.ss.android.ugc.aweme.kiwi.ui.QUIManager) r0
            java.util.Map<java.lang.String, java.lang.Integer> r2 = r0.visibilityTracker
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.aweme.kiwi.ui.QUIModule r0 = (com.ss.android.ugc.aweme.kiwi.ui.QUIModule) r0
            java.lang.String r1 = r0.moduleName()
            int r0 = r5.i2
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2.put(r1, r0)
            java.lang.Object r1 = r5.l0
            com.ss.android.ugc.aweme.kiwi.ui.QUIModule r1 = (com.ss.android.ugc.aweme.kiwi.ui.QUIModule) r1
            int r0 = r5.i2
            boolean r0 = r1.handleVisibility(r0)
            if (r0 != 0) goto L1b
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.aweme.kiwi.ui.QUIModule r0 = (com.ss.android.ugc.aweme.kiwi.ui.QUIModule) r0
            android.view.View r0 = r0.getView()
            if (r0 == 0) goto L90
            int r1 = r0.getVisibility()
            int r0 = r5.i2
            if (r1 != r0) goto L90
            goto L1b
        L90:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "QUIManager:moduleVisibility "
            r1.append(r0)
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.aweme.kiwi.ui.QUIModule r0 = (com.ss.android.ugc.aweme.kiwi.ui.QUIModule) r0
            java.lang.Class r0 = r0.getClass()
            java.lang.String r0 = r0.getSimpleName()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            android.os.Trace.beginSection(r0)
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.aweme.kiwi.ui.QUIModule r0 = (com.ss.android.ugc.aweme.kiwi.ui.QUIModule) r0
            android.view.View r1 = r0.getView()
            if (r1 == 0) goto Lbe
            int r0 = r5.i2
            r1.setVisibility(r0)
        Lbe:
            android.os.Trace.endSection()
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS122S0201000_33.invoke$3(kotlin.jvm.internal.ALambdaS122S0201000_33):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS122S0201000_33(QUIManager qUIManager, QUIModule qUIModule, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = qUIManager;
        this.l0 = qUIModule;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS122S0201000_33(Fragment fragment, Fragment fragment2, int i, Function2<? super Aweme, ? super Integer, Unit> function2) {
        super(0);
        this.$t = function2;
        this.l1 = fragment;
        this.i2 = fragment2;
        this.l0 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS122S0201000_33(QUIModule qUIModule, QUIManager qUIManager, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = qUIModule;
        this.l1 = qUIManager;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS122S0201000_33(VideoSnapshotAdapter videoSnapshotAdapter, int i, ViewGroup viewGroup, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = videoSnapshotAdapter;
        this.i2 = i;
        this.l0 = viewGroup;
    }
}
