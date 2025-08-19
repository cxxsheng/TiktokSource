package com.bytedance.ies.ugc.aweme.learning.page;

import X.AbstractC19824012aZ;
import X.C0LNW;
import X.C0X6E;
import X.C1109150erO;
import X.C112J;
import X.C1359760lNb;
import X.C1364190lUk;
import X.C2251521Cxf;
import X.C549160LYx;
import X.InterfaceC2181201AHz;
import android.os.BaseBundle;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.ugc.aweme.learning.model.InterestLabelModel;
import com.bytedance.ies.ugc.aweme.learning.page.quickaction.InterestLabelPresenter;
import com.bytedance.ies.ugc.aweme.learning.setting.InterestSelectionDialogConfigFetcher;
import com.ss.android.ugc.aweme.xtab.guidemanager.EnterLearnPageTrigger;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class LearnPageInterestSelectionTask extends AbstractC19824012aZ<XTabInterestSelectionDialogFragment> {
    public final long e;
    public C2251521Cxf f;
    public C2251521Cxf g;
    public final InterestLabelModel h;

    public LearnPageInterestSelectionTask() {
        long jIntValue;
        Integer numLIZJ;
        C1109150erO c1109150erOLIZ = InterestSelectionDialogConfigFetcher.LIZ();
        if (c1109150erOLIZ != null && (numLIZJ = c1109150erOLIZ.LIZJ()) != null) {
            jIntValue = numLIZJ.intValue();
        } else {
            jIntValue = 14;
        }
        this.e = Math.max(jIntValue, 14L);
        this.h = new InterestLabelModel();
    }

    public final void LJFF(boolean z) {
        if (!z) {
            C2251521Cxf c2251521Cxf = this.f;
            if (c2251521Cxf != null) {
                c2251521Cxf.LIZIZ();
            }
            C2251521Cxf c2251521Cxf2 = this.g;
            if (c2251521Cxf2 != null) {
                c2251521Cxf2.LIZIZ();
            }
            InterestSelectionRegistry.LIZIZ = null;
            return;
        }
        InterestSelectionRegistry interestSelectionRegistry = InterestSelectionRegistry.LIZ;
        InterestSelectionRegistry.LIZIZ = new WeakReference<>(this.h.LIZ);
    }

    @Override // X.InterfaceC1022390cbS
    public final boolean canShowByAppEnvironment(C112J context) {
        String string;
        Intrinsics.checkNotNullParameter(context, "context");
        if (C1364190lUk.LIZ(this.h.LIZ)) {
            EnterLearnPageTrigger enterLearnPageTrigger = EnterLearnPageTrigger.LIZ;
            enterLearnPageTrigger.getClass();
            BaseBundle baseBundle = (BaseBundle) PopViewManager.LIZLLL(C0LNW.LIZ(enterLearnPageTrigger));
            if (baseBundle != null) {
                string = baseBundle.getString("event_type");
            } else {
                string = null;
            }
            if (Intrinsics.areEqual(string, "homepage_learn")) {
                return true;
            }
            LJFF(true);
        }
        return false;
    }

    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
    public final Object LIZLLL(C112J context) {
        FragmentManager fragmentManager;
        Intrinsics.checkNotNullParameter(context, "context");
        XTabInterestSelectionDialogFragment xTabInterestSelectionDialogFragment = new XTabInterestSelectionDialogFragment();
        InterestLabelPresenter interestLabelPresenter = new InterestLabelPresenter(xTabInterestSelectionDialogFragment);
        InterestLabelModel model = this.h;
        Intrinsics.checkNotNullParameter(model, "model");
        interestLabelPresenter.b = model;
        xTabInterestSelectionDialogFragment.setInterestLabelPresenter(interestLabelPresenter);
        EnterLearnPageTrigger enterLearnPageTrigger = EnterLearnPageTrigger.LIZ;
        enterLearnPageTrigger.getClass();
        BaseBundle baseBundle = (BaseBundle) PopViewManager.LIZLLL(C0LNW.LIZ(enterLearnPageTrigger));
        if (baseBundle != null && baseBundle.getBoolean("feed_learning_open_status")) {
            if (context.LJ() instanceof InterfaceC2181201AHz) {
                InterestLabelModel interestLabelModel = this.h;
                ActivityResultCaller activityResultCallerLJ = context.LJ();
                Intrinsics.checkNotNull(activityResultCallerLJ, "null cannot be cast to non-null type com.bytedance.ies.ugc.aweme.learning.model.InterestLabelModel.Companion.OnRefreshListener");
                InterfaceC2181201AHz listener = (InterfaceC2181201AHz) activityResultCallerLJ;
                interestLabelModel.getClass();
                Intrinsics.checkNotNullParameter(listener, "listener");
                interestLabelModel.LIZIZ = listener;
            }
            Fragment fragmentLJ = context.LJ();
            if (fragmentLJ != null && (fragmentManager = fragmentLJ.getFragmentManager()) != null) {
                xTabInterestSelectionDialogFragment.showNow(fragmentManager, "homepage_learn");
            }
            LJFF(false);
            new C1359760lNb("show").LIZ();
        }
        return xTabInterestSelectionDialogFragment;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0058, code lost:
    
        if (r0.LIZ() != false) goto L6;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0044  */
    @Override // X.InterfaceC1022400cbT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean canShowBySync(X.C112J r9) {
        /*
            r8 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r7 = "learning_interest_selection_once_many_day"
            long r1 = r8.e
            r0 = 24
            long r3 = (long) r0
            long r1 = r1 * r3
            r0 = 60
            long r3 = (long) r0
            long r1 = r1 * r3
            long r3 = r3 * r1
            android.content.Context r5 = r9.LIZ
            X.1Cxj r6 = X.C2251551Cxi.LIZ
            X.1Cxf r2 = new X.1Cxf
            r2.<init>(r3, r5, r6, r7)
            r8.f = r2
            java.lang.String r7 = "learning_page_dialog_once_1_day"
            r3 = 86400(0x15180, double:4.26873E-319)
            android.content.Context r5 = r9.LIZ
            X.1Cxf r2 = new X.1Cxf
            r2.<init>(r3, r5, r6, r7)
            r8.g = r2
            java.lang.ref.WeakReference<java.util.List<X.0X6E>> r0 = com.bytedance.ies.ugc.aweme.learning.page.InterestSelectionRegistry.LIZIZ
            r2 = 1
            r1 = 0
            if (r0 == 0) goto L44
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.Object r0 = r0.get()
            java.util.List r0 = (java.util.List) r0
            boolean r0 = X.C1364190lUk.LIZ(r0)
            if (r0 == 0) goto L44
        L40:
            com.bytedance.ies.ugc.aweme.learning.setting.InterestSelectionDialogConfigFetcher.LIZ()
            return r2
        L44:
            X.1Cxf r0 = r8.f
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.LIZ()
            if (r0 == 0) goto L5b
            X.1Cxf r0 = r8.g
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.LIZ()
            if (r0 == 0) goto L5b
            goto L40
        L5b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.learning.page.LearnPageInterestSelectionTask.canShowBySync(X.112J):boolean");
    }

    @Override // X.InterfaceC549150LYw
    public final void runAsyncTask(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        WeakReference<List<C0X6E>> weakReference = InterestSelectionRegistry.LIZIZ;
        if (weakReference != null) {
            Intrinsics.checkNotNull(weakReference);
            if (C1364190lUk.LIZ(weakReference.get())) {
                InterestLabelModel interestLabelModel = this.h;
                WeakReference<List<C0X6E>> weakReference2 = InterestSelectionRegistry.LIZIZ;
                Intrinsics.checkNotNull(weakReference2);
                List<C0X6E> list = weakReference2.get();
                Intrinsics.checkNotNull(list);
                List<C0X6E> list2 = list;
                interestLabelModel.getClass();
                Intrinsics.checkNotNullParameter(list2, "<set-?>");
                interestLabelModel.LIZ = list2;
                C549160LYx.LIZ(this, true);
                return;
            }
        }
        this.h.LIZ(new ALambdaS879S0100000_48(this, 15));
    }
}
