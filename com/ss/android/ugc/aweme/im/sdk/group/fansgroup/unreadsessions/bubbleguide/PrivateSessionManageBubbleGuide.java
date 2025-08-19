package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.unreadsessions.bubbleguide;

import X.AbstractC1835890xlY;
import X.C1435805cv;
import X.C1740710vI2;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.popover.DuxPopover;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class PrivateSessionManageBubbleGuide extends AbstractC1835890xlY {
    public final View LIZJ;
    public DuxPopover LIZLLL;
    public final Lazy LJ;

    @Override // X.InterfaceC1835880xlX
    public final boolean LIZJ() {
        return true;
    }

    @Override // X.InterfaceC1835880xlX
    public final void LJ() {
    }

    @Override // X.InterfaceC1835880xlX
    public final String getKey() {
        return "KEY_PRIVATE_MANAGE_BUBBLE";
    }

    @Override // X.InterfaceC1835880xlX
    public final int getPriority() {
        return 1;
    }

    @Override // X.InterfaceC1835880xlX
    public final Long LIZ() {
        return 0L;
    }

    @Override // X.InterfaceC1835880xlX
    public final Long LIZIZ() {
        return 1L;
    }

    @Override // X.InterfaceC1835880xlX
    public final void LIZLLL() {
        Activity activity;
        Context context = this.LIZJ.getContext();
        DuxPopover duxPopoverBuild = null;
        if (context instanceof FragmentActivity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        if (activity != null) {
            DuxPopover.Builder builder = new DuxPopover.Builder(activity);
            builder.LJIILL = R.string.__res_0x7f114290;
            builder.setOutSideTouchable(true);
            builder.setAutoDismissDelayMillis(5000L);
            duxPopoverBuild = builder.build();
        }
        this.LIZLLL = duxPopoverBuild;
        if (duxPopoverBuild != null) {
            Intrinsics.checkNotNull(duxPopoverBuild);
            if (!duxPopoverBuild.isShowing()) {
                int[] iArr = new int[2];
                View view = (View) this.LJ.getValue();
                if (view != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
                }
                int iLJFF = (int) DuxUnitExtensionKt.LJFF(16);
                int i = iArr[1];
                View view2 = (View) this.LJ.getValue();
                Intrinsics.checkNotNull(view2);
                int measuredHeight = i + view2.getMeasuredHeight();
                float fLJFF = DuxUnitExtensionKt.LJFF(25);
                DuxPopover duxPopover = this.LIZLLL;
                Intrinsics.checkNotNull(duxPopover);
                View view3 = (View) this.LJ.getValue();
                Intrinsics.checkNotNull(view3);
                duxPopover.LJIILL(fLJFF, 80, iLJFF, measuredHeight, view3);
            }
        }
        C1435805cv.LIZ(this.LIZJ, C1740710vI2.LIZJ().getString(R.string.__res_0x7f114290));
    }

    public PrivateSessionManageBubbleGuide(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.LIZJ = itemView;
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 499));
    }
}
