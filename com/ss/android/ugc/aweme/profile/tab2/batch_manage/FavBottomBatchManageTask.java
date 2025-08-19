package com.ss.android.ugc.aweme.profile.tab2.batch_manage;

import X.AbstractC19287710Rc;
import X.AbstractC19824012aZ;
import X.AbstractC2262411Da8;
import X.C10RN;
import X.C1115700f1x;
import X.C112J;
import X.C1DZN;
import X.C2209211BRs;
import X.C395360FVj;
import X.C549160LYx;
import X.InterfaceC2263211DbQ;
import Y.AObjectS163S0100000_25;
import android.app.Activity;
import android.graphics.Rect;
import android.util.TypedValue;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.ALambdaS312S0300000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes33.dex */
public final class FavBottomBatchManageTask extends AbstractC19824012aZ<DuxPopover> {
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(836));
    public final String f = "batch_manage_video_guide";
    public final AObjectS163S0100000_25 g = new AObjectS163S0100000_25(this, 14);

    @Override // com.bytedance.ies.popviewmanager.BasePopViewTask, X.C11DT
    public final boolean canShowWithOtherTriggerPop() {
        return false;
    }

    @Override // X.InterfaceC1022390cbS
    public final boolean canShowByAppEnvironment(C112J context) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(context, "context");
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if ((currentActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) currentActivity) != null) {
            return C2209211BRs.LIZ(fragmentActivity).f.LIZJ("USER");
        }
        return false;
    }

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (C1115700f1x.LIZ(LivePhotoEditExperiments.DEFAULT)) {
            return true;
        }
        return !((Keva) this.e.getValue()).getBoolean(this.f, false);
    }

    @Override // X.InterfaceC549150LYw
    public final void runAsyncTask(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (C1115700f1x.LIZ(LivePhotoEditExperiments.DEFAULT)) {
            C549160LYx.LIZ(this, true);
            return;
        }
        Fragment fragmentLJ = context.LJ();
        if (fragmentLJ != null) {
            C395360FVj.LIZ(new ALambdaS312S0300000_38((C10RN) ViewModelProviders.of(fragmentLJ).get(C10RN.class), this, fragmentLJ, 15));
        }
    }

    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [T, com.bytedance.dux.popover.DuxPopover] */
    /* JADX WARN: Type inference failed for: r5v4 */
    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
    public final Object LIZLLL(C112J context) {
        View viewFindViewByPosition;
        AbstractC19287710Rc abstractC19287710Rc;
        InterfaceC2263211DbQ interfaceC2263211DbQ;
        C1DZN c1dznJq;
        RecyclerView recyclerViewLJIJI;
        RecyclerView.LayoutManager layoutManager;
        Intrinsics.checkNotNullParameter(context, "context");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Fragment fragmentLJ = context.LJ();
        ?? Build = 0;
        if ((fragmentLJ instanceof AbstractC2262411Da8) && (abstractC19287710Rc = (AbstractC19287710Rc) fragmentLJ) != null && (interfaceC2263211DbQ = (InterfaceC2263211DbQ) abstractC19287710Rc.uV(InterfaceC2263211DbQ.class)) != null && (c1dznJq = interfaceC2263211DbQ.jq()) != null && (recyclerViewLJIJI = c1dznJq.LJIJI()) != null && (layoutManager = recyclerViewLJIJI.getLayoutManager()) != null) {
            viewFindViewByPosition = layoutManager.findViewByPosition(0);
        } else {
            viewFindViewByPosition = null;
        }
        Rect rect = new Rect();
        if (viewFindViewByPosition != null) {
            viewFindViewByPosition.getGlobalVisibleRect(rect);
        }
        if (rect.bottom - rect.top < MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 100, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
            return null;
        }
        FragmentActivity fragmentActivityLIZJ = context.LIZJ();
        if (fragmentActivityLIZJ != null) {
            DuxPopover.Builder builder = new DuxPopover.Builder(fragmentActivityLIZJ);
            builder.setUseDefaultView(true);
            builder.setNeedArrow(true);
            builder.setBubbleText("长按支持批量管理");
            builder.setArrowOffset(0.0f);
            builder.setAutoDismissDelayMillis(PageSessionHandleDelay.DEFAULT);
            builder.setBgColor(ResUtilKt.getColor(R.color.__res_0x7f0601d2));
            builder.setOnClickListener(new DuxPopover.OnBubbleClickListener() { // from class: X.0XVx
                @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleClickListener
                public final void clickBubble() {
                    DuxPopover duxPopover = objectRef.element;
                    if (duxPopover != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover);
                    }
                }
            });
            builder.setOnDismissListener(new DuxPopover.OnBubbleDismissListener() { // from class: X.10RO
                @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleDismissListener
                public final void bubbleDismiss() {
                    ((Keva) this.LIZ.e.getValue()).storeBoolean(this.LIZ.f, true);
                }
            });
            Build = builder.build();
        }
        objectRef.element = Build;
        if (Build != 0 && viewFindViewByPosition != null) {
            Build.show(viewFindViewByPosition, 8388613, true, 0.0f, (rect.left - rect.right) / 2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 80, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) - (viewFindViewByPosition.getMeasuredHeight() / 2));
        }
        return objectRef.element;
    }
}
