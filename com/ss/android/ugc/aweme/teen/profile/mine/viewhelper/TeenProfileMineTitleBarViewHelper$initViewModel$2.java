package com.ss.android.ugc.aweme.teen.profile.mine.viewhelper;

import X.AbstractC1307870k1u;
import X.C1CI9;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.views.MorphVectorView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public /* synthetic */ class TeenProfileMineTitleBarViewHelper$initViewModel$2 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    public TeenProfileMineTitleBarViewHelper$initViewModel$2(Object obj) {
        super(1, obj, TeenProfileMineTitleBarViewHelper.class, "updateScroll", "updateScroll(I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        TeenAmeBaseFragment teenAmeBaseFragment = ((AbstractC1307870k1u) this.receiver).a;
        if (teenAmeBaseFragment != null) {
            boolean z = true;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = null;
            if (i > UnitUtils.dp2px(80)) {
                View view = teenAmeBaseFragment.getView();
                if (view != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z4e);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = null;
                }
                MorphVectorView morphVectorView = (MorphVectorView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
                if (morphVectorView != null && !morphVectorView.a) {
                    if (morphVectorView.getDrawable() != null && (morphVectorView.getDrawable() instanceof C1CI9)) {
                        Drawable drawable = morphVectorView.getDrawable();
                        Intrinsics.checkNotNull(drawable, "null cannot be cast to non-null type androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat");
                        if (((C1CI9) drawable).isRunning()) {
                            Drawable drawable2 = morphVectorView.getDrawable();
                            Intrinsics.checkNotNull(drawable2, "null cannot be cast to non-null type androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat");
                            ((C1CI9) drawable2).stop();
                        }
                    }
                    morphVectorView.setImageDrawable(morphVectorView.d);
                    C1CI9 c1ci9 = morphVectorView.d;
                    if (c1ci9 != null) {
                        c1ci9.start();
                    }
                    morphVectorView.a = !morphVectorView.a;
                }
            } else {
                View view2 = teenAmeBaseFragment.getView();
                if (view2 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.z4e);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                }
                MorphVectorView morphVectorView2 = (MorphVectorView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                if (morphVectorView2 != null && morphVectorView2.a) {
                    if (morphVectorView2.getDrawable() != null && (morphVectorView2.getDrawable() instanceof C1CI9)) {
                        Drawable drawable3 = morphVectorView2.getDrawable();
                        Intrinsics.checkNotNull(drawable3, "null cannot be cast to non-null type androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat");
                        if (((C1CI9) drawable3).isRunning()) {
                            Drawable drawable4 = morphVectorView2.getDrawable();
                            Intrinsics.checkNotNull(drawable4, "null cannot be cast to non-null type androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat");
                            ((C1CI9) drawable4).stop();
                        }
                    }
                    morphVectorView2.setImageDrawable(morphVectorView2.e);
                    C1CI9 c1ci92 = morphVectorView2.e;
                    if (c1ci92 != null) {
                        c1ci92.start();
                    }
                    morphVectorView2.a = !morphVectorView2.a;
                }
            }
            float fMin = 1 - Math.min(Math.max(0.0f, i / 64.0f), 1.0f);
            View view3 = teenAmeBaseFragment.getView();
            if (view3 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.z34);
            }
            DmtTextView dmtTextView = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
            if (dmtTextView != null) {
                dmtTextView.setAlpha(fMin);
            }
            View view4 = teenAmeBaseFragment.getView();
            if (view4 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.z33)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setAlpha(fMin);
            }
            boolean zIsTeenModeQuickSwitchEnableInTeenMode = ComplianceServiceProvider.teenModeService().isTeenModeQuickSwitchEnableInTeenMode();
            View view5 = teenAmeBaseFragment.getView();
            if (view5 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.z34)) != null) {
                if (!zIsTeenModeQuickSwitchEnableInTeenMode || fMin == 0.0f) {
                    z = false;
                }
                UiExtKt.LJJIFFI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, z);
            }
        }
    }
}
