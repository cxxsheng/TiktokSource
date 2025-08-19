package com.ss.android.ugc.aweme.bizmodule.guide.bubble.base;

import X.AbstractC1022380cbR;
import X.AnonymousClass0184;
import X.C1003980c7l;
import X.C1004400c8R;
import X.C1004750c90;
import X.C1004880c9D;
import X.C1004930c9I;
import X.C112J;
import X.C507770Joy;
import X.C549160LYx;
import X.C788130Up6;
import X.C980830bWQ;
import X.InterfaceC1005090c9Y;
import X.InterfaceC1005250c9o;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.popviewmanager.PopViewState;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct;
import com.ss.android.ugc.aweme.main.BaseMainPageExperimentHelper;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public abstract class NearbyBaseBubbleTask extends AbstractC1022380cbR {
    public boolean a;
    public boolean b;
    public C112J c;

    public abstract int LJFF();

    public abstract String LJI();

    public abstract int LJII();

    public abstract NearbyGeneralBubbleStruct LJIIIIZZ();

    public abstract NearbyPageType LJIIIZ();

    public abstract void LJIIL(C112J c112j);

    @Override // X.InterfaceC1022390cbS
    public final boolean canShowByAppEnvironment(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    @Override // X.AbstractC19821912aE, X.C11DT
    public final boolean canShowWithOtherTriggerPop() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01ed  */
    @Override // X.AbstractC19821912aE
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void dismiss() {
        /*
            Method dump skipped, instructions count: 505
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bizmodule.guide.bubble.base.NearbyBaseBubbleTask.dismiss():void");
    }

    @Override // X.InterfaceC549150LYw
    public final void runAsyncTask(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        FragmentActivity fragmentActivityLIZJ = context.LIZJ();
        if (fragmentActivityLIZJ == null) {
            C549160LYx.LIZ(this, false);
            return;
        }
        C788130Up6.LIZ.getClass();
        InterfaceC1005090c9Y interfaceC1005090c9Y = (InterfaceC1005090c9Y) C788130Up6.LJFF(InterfaceC1005090c9Y.class, fragmentActivityLIZJ);
        if (interfaceC1005090c9Y == null) {
            C549160LYx.LIZ(this, false);
            return;
        }
        if (interfaceC1005090c9Y.wO0()) {
            C549160LYx.LIZ(this, true);
            return;
        }
        C1004400c8R viewModel = interfaceC1005090c9Y.getViewModel();
        if (viewModel == null) {
            C549160LYx.LIZ(this, false);
        } else {
            viewModel.a.observe(fragmentActivityLIZJ, new C507770Joy(new ALambdaS907S0100000_23(this, 292)));
        }
    }

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        boolean zLJIJ;
        Intrinsics.checkNotNullParameter(context, "context");
        FragmentActivity fragmentActivityLIZJ = context.LIZJ();
        if (fragmentActivityLIZJ == null) {
            return false;
        }
        NearbyBubbleStructBaseTask nearbyBubbleStructBaseTask = (NearbyBubbleStructBaseTask) this;
        FragmentActivity fragmentActivityLIZJ2 = context.LIZJ();
        if (fragmentActivityLIZJ2 != null) {
            if (!nearbyBubbleStructBaseTask.LJIJ(fragmentActivityLIZJ2)) {
                CrashlyticsWrapper.log(4, "NearbyGeneralBubbleTag", "isCanShow: preCheck false");
                zLJIJ = false;
            } else {
                Keva keva = C1003980c7l.LIZ;
                zLJIJ = C1003980c7l.LJIJ(nearbyBubbleStructBaseTask.d, nearbyBubbleStructBaseTask.LJIIIZ());
            }
        } else {
            zLJIJ = false;
        }
        this.a = zLJIJ;
        if (zLJIJ) {
            if (!C1004880c9D.LIZJ(LJIIIZ())) {
                LJIIJ("reason_beyond_frequency_global", false);
                this.a = false;
                return false;
            }
            C788130Up6.LIZ.getClass();
            InterfaceC1005250c9o interfaceC1005250c9o = (InterfaceC1005250c9o) C788130Up6.LJFF(InterfaceC1005250c9o.class, fragmentActivityLIZJ);
            if (interfaceC1005250c9o != null && interfaceC1005250c9o.q3()) {
                LJIIJ("reason_other_bubble_is_showing", false);
                this.a = false;
                return false;
            }
            if (LJI().length() == 0) {
                LJIIJ("reason_data_is_invalid", false);
                this.a = false;
                return false;
            }
            if (LJIIIZ() == NearbyPageType.TAB_GROUP_BUY) {
                if (C980830bWQ.LIZ()) {
                    LJIIJ("reason_current_is_in_group_on_tab", false);
                    this.a = false;
                    return false;
                }
            } else {
                InterfaceC1005090c9Y interfaceC1005090c9Y = (InterfaceC1005090c9Y) C788130Up6.LJFF(InterfaceC1005090c9Y.class, fragmentActivityLIZJ);
                if (BaseMainPageExperimentHelper.LIZJ() && interfaceC1005090c9Y != null && interfaceC1005090c9Y.pV() != null) {
                    if (C980830bWQ.LIZIZ()) {
                        LJIIJ("reason_current_is_in_nearby_tab", false);
                        this.a = false;
                        return false;
                    }
                } else {
                    LJIIJ("reason_trigger_nearby_main_tab_not_exist", false);
                    this.a = false;
                    return false;
                }
            }
            if (AnonymousClass0184.LIZ == 2) {
                LJIIJ("reason_reverse_experiment", false);
                this.a = false;
                return false;
            }
        }
        return this.a;
    }

    public void LJIIJ(String str, boolean z) {
        C1004930c9I c1004930c9I = new C1004930c9I();
        c1004930c9I.LIZ = LJII();
        c1004930c9I.LIZIZ = z;
        c1004930c9I.LIZJ = str;
        c1004930c9I.LJFF = Integer.valueOf(LJFF());
        c1004930c9I.LJIIIZ = LJIIIIZZ();
        C1004750c90.LIZIZ(c1004930c9I.LIZ());
    }

    public final void LJIIJJI(String str, boolean z) {
        C1004930c9I c1004930c9I = new C1004930c9I();
        c1004930c9I.LIZ = LJII();
        c1004930c9I.LIZIZ = z;
        c1004930c9I.LIZJ = str;
        c1004930c9I.LJFF = Integer.valueOf(LJFF());
        c1004930c9I.LJI = true;
        c1004930c9I.LJII = 1;
        c1004930c9I.LJIIIIZZ = false;
        c1004930c9I.LJIIIZ = LJIIIIZZ();
        C1004750c90.LIZIZ(c1004930c9I.LIZ());
    }

    @Override // X.AbstractC856610XcG
    public final void onPopViewStateChanged(PopViewState fromState, PopViewState toState) {
        Intrinsics.checkNotNullParameter(fromState, "fromState");
        Intrinsics.checkNotNullParameter(toState, "toState");
        super.onPopViewStateChanged(fromState, toState);
        if (toState == PopViewState.ON_IGNORED && this.a) {
            LJIIJ("reason_trigger_ignored_for_other_show", false);
            this.a = false;
        }
        if (toState == PopViewState.ON_FAILED && this.a && fromState == PopViewState.ON_PENDING) {
            LJIIJ("reason_trigger_task_time_out", false);
            this.a = false;
        }
    }
}
