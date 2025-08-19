package com.ss.android.ugc.aweme.teen.profile.mine.viewhelper;

import X.AbstractC1307870k1u;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes5.dex */
public /* synthetic */ class TeenProfileMineTitleBarViewHelper$initViewModel$1 extends FunctionReferenceImpl implements Function1<Float, Unit> {
    public TeenProfileMineTitleBarViewHelper$initViewModel$1(Object obj) {
        super(1, obj, TeenProfileMineTitleBarViewHelper.class, "updateScrollPercent", "updateScrollPercent(F)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Float f) {
        invoke(f.floatValue());
        return Unit.INSTANCE;
    }

    public final void invoke(float f) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view;
        TeenAmeBaseFragment teenAmeBaseFragment = ((AbstractC1307870k1u) this.receiver).a;
        if (teenAmeBaseFragment != null && (view = teenAmeBaseFragment.getView()) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z4f);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        DmtTextView dmtTextView = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (dmtTextView != null) {
            dmtTextView.setAlpha(f);
        }
    }
}
