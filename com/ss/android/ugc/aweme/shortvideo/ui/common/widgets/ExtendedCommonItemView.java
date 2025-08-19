package com.ss.android.ugc.aweme.shortvideo.ui.common.widgets;

import X.C0XNL;
import X.C1431905cI;
import X.C1432005cJ;
import X.C427150GiE;
import X.InterfaceC1432105cK;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import defpackage.v2;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class ExtendedCommonItemView extends CommonItemView {
    public LinearLayout H;
    public final HashMap<String, C1431905cI> I;

    public final void setOnExtendItemSelectStateChangeListener(InterfaceC1432105cK listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // com.bytedance.ies.dmt.ui.common.views.CommonItemView
    public final void LJIIIIZZ() {
        RelativeLayout.LayoutParams layoutParams;
        RelativeLayout.LayoutParams layoutParams2;
        super.LJIIIIZZ();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.pvo);
        ViewGroup.LayoutParams layoutParams3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams4 = null;
        if (layoutParams3 instanceof RelativeLayout.LayoutParams) {
            layoutParams = (RelativeLayout.LayoutParams) layoutParams3;
        } else {
            layoutParams = null;
        }
        if (layoutParams != null) {
            layoutParams.addRule(15, -1);
        } else {
            layoutParams = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.pvr);
        ViewGroup.LayoutParams layoutParams5 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
        if ((layoutParams5 instanceof RelativeLayout.LayoutParams) && (layoutParams2 = (RelativeLayout.LayoutParams) layoutParams5) != null) {
            layoutParams2.addRule(15, -1);
            layoutParams4 = layoutParams2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, layoutParams4);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams6.rightMargin = C427150GiE.LIZ(18.0d);
        layoutParams6.addRule(15, -1);
        layoutParams6.addRule(11, -1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams6);
        this.H = linearLayout;
        addView(linearLayout);
    }

    @Override // com.bytedance.ies.dmt.ui.common.views.CommonItemView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.com.wid.ExtendedCommonItemView", "com_ss_android_ugc_aweme_shortvideo_ui_common_widgets_ExtendedCommonItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setExtendItems(List<C1432005cJ> itemsData) {
        Intrinsics.checkNotNullParameter(itemsData, "itemsData");
        LinearLayout linearLayout = this.H;
        LinearLayout linearLayout2 = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("extendedItemsContainer");
            linearLayout = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout);
        this.I.clear();
        if (itemsData.isEmpty()) {
            return;
        }
        Iterator<T> it = itemsData.iterator();
        if (!it.hasNext()) {
            setRightText(null);
            LinearLayout linearLayout3 = this.H;
            if (linearLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("extendedItemsContainer");
            } else {
                linearLayout2 = linearLayout3;
            }
            ObjectAnimator.ofFloat(linearLayout2, (Property<LinearLayout, Float>) View.ALPHA, 0.0f, 1.0f).setDuration(300L).start();
            return;
        }
        final C1432005cJ c1432005cJ = (C1432005cJ) it.next();
        final ImageView imageView = new ImageView(getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, new LinearLayout.LayoutParams(C427150GiE.LIZ(42.0d), C427150GiE.LIZ(42.0d)));
        int iLIZ = C427150GiE.LIZ(6.0d);
        imageView.setPadding(iLIZ, iLIZ, iLIZ, iLIZ);
        HashMap<String, C1431905cI> map = this.I;
        c1432005cJ.getClass();
        map.put(null, new Object(imageView, c1432005cJ) { // from class: X.05cI
            public final View LIZ;
            public final C1432005cJ LIZIZ;

            public final Object[] LIZ() {
                return new Object[]{this.LIZ, this.LIZIZ};
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof C1431905cI) {
                    return CheckNpe.checkEqual(((C1431905cI) obj).LIZ(), LIZ());
                }
                return false;
            }

            public final int hashCode() {
                return Objects.hash(LIZ());
            }

            public final String toString() {
                return CheckNpe.toStringFormat("ExtendedCommonItemView$ItemHolder:%s,%s", LIZ());
            }

            {
                Intrinsics.checkNotNullParameter(imageView, "view");
                Intrinsics.checkNotNullParameter(c1432005cJ, "data");
                this.LIZ = imageView;
                this.LIZIZ = c1432005cJ;
            }
        });
        imageView.setSelected(false);
        LJIILLIIL(imageView, c1432005cJ);
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExtendedCommonItemView(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.I = new HashMap<>();
    }

    public static void LJIILLIIL(View view, C1432005cJ c1432005cJ) {
        if (view.isSelected()) {
            c1432005cJ.getClass();
        } else {
            c1432005cJ.getClass();
        }
        if (view instanceof ImageView) {
            throw null;
        }
        throw null;
    }

    @Override // com.bytedance.ies.dmt.ui.common.views.CommonItemView
    public final void LJIILJJIL(int i, CharSequence charSequence) {
        LinearLayout linearLayout = this.H;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("extendedItemsContainer");
            linearLayout = null;
        }
        if (linearLayout.getChildCount() > 0) {
            super.LJIILJJIL(i, null);
        } else {
            super.LJIILJJIL(i, charSequence);
        }
    }
}
