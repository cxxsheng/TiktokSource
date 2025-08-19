package com.bytedance.android.shopping.store.tabkit.view;

import X.AbstractC603220NeX;
import X.C0XNL;
import X.C599090NUy;
import X.C603250Nea;
import X.InterfaceC599080NUx;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.store.tabkit.TabKitAbilityConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class CustomTopItemConstraintLayout extends ConstraintLayout implements InterfaceC599080NUx {
    public CustomTopItemConstraintLayout() {
        throw null;
    }

    @Override // X.InterfaceC599080NUx
    public AbstractC603220NeX getTabkitFragment() {
        return C599090NUy.LIZ(this);
    }

    public C603250Nea getViewModel() {
        AbstractC603220NeX tabkitFragment = getTabkitFragment();
        if (tabkitFragment != null) {
            return tabkitFragment.c;
        }
        return null;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.tab1.v.CustomTopItemConstraintLayout", "com_bytedance_android_shopping_store_tabkit_view_CustomTopItemConstraintLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomTopItemConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i, int i2) throws Resources.NotFoundException, NumberFormatException {
        TabKitAbilityConfig tabKitAbilityConfigCl1;
        C603250Nea viewModel = getViewModel();
        if (viewModel != null && (tabKitAbilityConfigCl1 = viewModel.cl1()) != null && tabKitAbilityConfigCl1.LIZIZ("disable_new_top_bar")) {
            super.onMeasure(i, i2);
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0cp_res_0x7f0aabd0);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.measure(i, i2);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getMeasuredWidth(), View.MeasureSpec.getMode(i)), i2);
    }
}
