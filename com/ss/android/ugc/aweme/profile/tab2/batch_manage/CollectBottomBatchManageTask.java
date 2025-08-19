package com.ss.android.ugc.aweme.profile.tab2.batch_manage;

import X.AbstractC19824012aZ;
import X.C0LNW;
import X.C10RN;
import X.C1115700f1x;
import X.C112J;
import X.C19274310Ly;
import X.C2209211BRs;
import X.C395360FVj;
import X.C549160LYx;
import Y.AObjectS163S0100000_25;
import android.app.Activity;
import android.os.BaseBundle;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.collection.ProfileIndividualCollectionActivity;
import com.ss.android.ugc.aweme.profile.ProfileCollectSubTabChangeTrigger;
import com.ss.android.ugc.aweme.profile.api.CollectionType;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.ALambdaS312S0300000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class CollectBottomBatchManageTask extends AbstractC19824012aZ<DuxPopover> {
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(835));
    public final AObjectS163S0100000_25 f = new AObjectS163S0100000_25(this, 13);

    @Override // com.bytedance.ies.popviewmanager.BasePopViewTask, X.C11DT
    public final boolean canShowWithOtherTriggerPop() {
        return false;
    }

    @Override // X.InterfaceC1022390cbS
    public final boolean canShowByAppEnvironment(C112J context) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(context, "context");
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) currentActivity;
        } else {
            fragmentActivity = null;
        }
        if (fragmentActivity == null) {
            return false;
        }
        if (!C2209211BRs.LIZ(fragmentActivity).f.LIZJ("USER") && (!C19274310Ly.LIZ() || !(fragmentActivity instanceof ProfileIndividualCollectionActivity))) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC549150LYw
    public final void runAsyncTask(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (C1115700f1x.LIZ(100)) {
            C549160LYx.LIZ(this, true);
            return;
        }
        Fragment fragmentLJ = context.LJ();
        if (fragmentLJ != null) {
            C395360FVj.LIZ(new ALambdaS312S0300000_38((C10RN) ViewModelProviders.of(fragmentLJ).get(C10RN.class), this, fragmentLJ, 14));
        }
    }

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (C1115700f1x.LIZ(100)) {
            return true;
        }
        ProfileCollectSubTabChangeTrigger profileCollectSubTabChangeTrigger = ProfileCollectSubTabChangeTrigger.LIZ;
        profileCollectSubTabChangeTrigger.getClass();
        Object objLIZLLL = PopViewManager.LIZLLL(C0LNW.LIZ(profileCollectSubTabChangeTrigger));
        if ((objLIZLLL instanceof Bundle) && ((BaseBundle) objLIZLLL).getInt("selected_tab_client_id", -1) != CollectionType.AwemeCollectionType.getClientType()) {
            return false;
        }
        return !((Keva) this.e.getValue()).getBoolean("batch_manage_video_guide", false);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00e8  */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [T, com.bytedance.dux.popover.DuxPopover] */
    /* JADX WARN: Type inference failed for: r5v4 */
    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZLLL(X.C112J r13) {
        /*
            r12 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            kotlin.jvm.internal.Ref$ObjectRef r2 = new kotlin.jvm.internal.Ref$ObjectRef
            r2.<init>()
            androidx.fragment.app.Fragment r1 = r13.LJ()
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.profile.tab.ui.CollectTabParentFragment
            r5 = 0
            if (r0 == 0) goto Le8
            com.ss.android.ugc.aweme.profile.tab.ui.CollectTabParentFragment r1 = (com.ss.android.ugc.aweme.profile.tab.ui.CollectTabParentFragment) r1
            if (r1 == 0) goto Le8
            X.10OQ r1 = r1.JV()
            com.ss.android.ugc.aweme.profile.api.CollectionType r0 = com.ss.android.ugc.aweme.profile.api.CollectionType.AwemeCollectionType
            int r0 = r0.getClientType()
            com.ss.android.ugc.aweme.profile.subtab.SubTabItemDataWrapper r0 = r1.LIZ(r0)
            if (r0 == 0) goto Le5
            X.10OS r1 = r0.LIZIZ
        L29:
            boolean r0 = r1 instanceof X.AbstractC19287710Rc
            if (r0 == 0) goto Le8
            X.10Rc r1 = (X.AbstractC19287710Rc) r1
            if (r1 == 0) goto Le8
            java.lang.Class<X.10RM> r0 = X.C10RM.class
            com.ss.android.ugc.aweme.ability.interf.IAbility r0 = r1.uV(r0)
            X.10RM r0 = (X.C10RM) r0
            if (r0 == 0) goto Le8
            X.1DZJ r0 = r0.xn()
            if (r0 == 0) goto Le8
            androidx.recyclerview.widget.RecyclerView r0 = r0.LJIJI()
            if (r0 == 0) goto Le8
            androidx.recyclerview.widget.RecyclerView$LayoutManager r1 = r0.getLayoutManager()
            if (r1 == 0) goto Le8
            r0 = 0
            android.view.View r6 = r1.findViewByPosition(r0)
        L52:
            android.graphics.Rect r3 = new android.graphics.Rect
            r3.<init>()
            if (r6 == 0) goto L5c
            r6.getGlobalVisibleRect(r3)
        L5c:
            int r4 = r3.bottom
            int r0 = r3.top
            int r4 = r4 - r0
            r0 = 100
            float r1 = (float) r0
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            r8 = 1
            float r0 = android.util.TypedValue.applyDimension(r8, r1, r0)
            int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            if (r4 < r0) goto Le4
            androidx.fragment.app.FragmentActivity r0 = r13.LIZJ()
            if (r0 == 0) goto Lb4
            com.bytedance.dux.popover.DuxPopover$Builder r4 = new com.bytedance.dux.popover.DuxPopover$Builder
            r4.<init>(r0)
            r4.setUseDefaultView(r8)
            r4.setNeedArrow(r8)
            java.lang.String r0 = "长按支持批量管理"
            r4.setBubbleText(r0)
            r0 = 0
            r4.setArrowOffset(r0)
            r0 = 3000(0xbb8, double:1.482E-320)
            r4.setAutoDismissDelayMillis(r0)
            r0 = 2131100114(0x7f0601d2, float:1.78126E38)
            int r0 = com.bytedance.commerce.base.res.ResUtilKt.getColor(r0)
            r4.setBgColor(r0)
            X.0XVw r0 = new X.0XVw
            r0.<init>()
            r4.setOnClickListener(r0)
            X.10RL r0 = new X.10RL
            r0.<init>()
            r4.setOnDismissListener(r0)
            com.bytedance.dux.popover.DuxPopover r5 = r4.build()
        Lb4:
            r2.element = r5
            if (r5 == 0) goto Le2
            if (r6 == 0) goto Le2
            r7 = 8388613(0x800005, float:1.175495E-38)
            r9 = 0
            int r1 = r3.left
            int r0 = r3.right
            int r1 = r1 - r0
            int r10 = r1 / 2
            r0 = 80
            float r1 = (float) r0
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r8, r1, r0)
            int r11 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            int r0 = r6.getMeasuredHeight()
            int r0 = r0 / 2
            int r11 = r11 - r0
            r5.show(r6, r7, r8, r9, r10, r11)
        Le2:
            T r5 = r2.element
        Le4:
            return r5
        Le5:
            r1 = r5
            goto L29
        Le8:
            r6 = r5
            goto L52
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.tab2.batch_manage.CollectBottomBatchManageTask.LIZLLL(X.112J):java.lang.Object");
    }
}
