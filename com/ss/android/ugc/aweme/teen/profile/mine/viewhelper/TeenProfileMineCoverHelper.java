package com.ss.android.ugc.aweme.teen.profile.mine.viewhelper;

import X.AbstractC1307870k1u;
import X.C1307790k1m;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.view.DraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.profile.mine.TeenProfileMineViewModel;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenProfileMineCoverHelper extends AbstractC1307870k1u {
    public float d;
    public String e;

    @Override // X.AbstractC1307870k1u, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final int LIZLLL() {
        return (int) (UiExtKt.LJIILIIL() * 0.5625f);
    }

    @Override // X.AbstractC1307870k1u
    public final void LIZIZ(TeenProfileMineViewModel teenProfileMineViewModel) {
        Intrinsics.checkNotNullParameter(teenProfileMineViewModel, "<this>");
        LIZJ(teenProfileMineViewModel.b, new TeenProfileMineCoverHelper$initViewModel$1(this));
        LIZJ(teenProfileMineViewModel.e, new TeenProfileMineCoverHelper$initViewModel$2(this));
    }

    @Override // X.AbstractC1307870k1u
    public final void LIZ(TeenAmeBaseFragment teenAmeBaseFragment) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(teenAmeBaseFragment, "<this>");
        View view = teenAmeBaseFragment.getView();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z38)) != null) {
            UiExtKt.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ALambdaS912S0100000_28(this, 530));
        }
        this.d = (C1307790k1m.LIZJ() - LIZLLL()) / 2.0f;
        View view2 = teenAmeBaseFragment.getView();
        if (view2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.z37);
        }
        DraweeView draweeView = (DraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        if (draweeView != null) {
            UiExtKt.LIZLLL(draweeView, new ALambdaS912S0100000_28(this, 531));
            draweeView.setPivotX(UiExtKt.LJIILIIL() / 2.0f);
            draweeView.setPivotY(0.0f);
            draweeView.setTranslationY(this.d);
            GenericDraweeHierarchy genericDraweeHierarchy = (GenericDraweeHierarchy) draweeView.getHierarchy();
            if (genericDraweeHierarchy != null) {
                genericDraweeHierarchy.setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
            }
        }
        LJ(0);
    }

    public final void LJ(int i) {
        float f;
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        float f2 = this.d;
        float fLIZJ = 1.0f;
        if (i >= 0) {
            f = f2 - (i / 2);
        } else {
            float f3 = i / 2;
            if (((f2 + f3) + LIZLLL()) - C1307790k1m.LIZJ() >= 0.0f) {
                f = f2 - f3;
            } else {
                fLIZJ = ((-i) + C1307790k1m.LIZJ()) / LIZLLL();
                f = 0.0f;
            }
        }
        TeenAmeBaseFragment teenAmeBaseFragment = this.a;
        if (teenAmeBaseFragment != null && (view = teenAmeBaseFragment.getView()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z37)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setTranslationY(f);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setScaleX(fLIZJ);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setScaleY(fLIZJ);
        }
    }
}
