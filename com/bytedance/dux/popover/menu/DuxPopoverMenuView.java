package com.bytedance.dux.popover.menu;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.view.ViewGroupKt;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.api.DuxComponent;
import com.bytedance.dux.largefont.DuxLargeFontHelper;
import com.bytedance.dux.popover.DuxPopoverLayout;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS602S0200000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public abstract class DuxPopoverMenuView extends LinearLayout {
    public static final DuxComponent i = DuxComponent.POPOVER_MENU;
    public boolean a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public int g;
    public boolean h;

    public final boolean getAdaptLargeFont() {
        return this.e;
    }

    public final boolean getForceDark() {
        return this.a;
    }

    public final boolean getForceLight() {
        return this.b;
    }

    public final boolean getIgnoreWidthConstraint() {
        return this.d;
    }

    public final boolean getLimitLargeFontScale() {
        return this.f;
    }

    public final int getMinWidth() {
        return this.g;
    }

    public final boolean getPressedWithArrow() {
        return this.c;
    }

    public final void setAdaptLargeFont(boolean z) {
        this.e = z;
    }

    public final void setForceDark(boolean z) {
        this.a = z;
    }

    public final void setForceLight(boolean z) {
        this.b = z;
    }

    public final void setIgnoreWidthConstraint(boolean z) {
        this.d = z;
    }

    public final void setLimitLargeFontScale(boolean z) {
        this.f = z;
    }

    public final void setMinWidth(int i2) {
        this.g = i2;
    }

    public final void setPressedWithArrow(boolean z) {
        this.c = z;
    }

    public final void setAdaptLargeFont(Boolean bool) {
        Lazy lazy = DuxLargeFontHelper.LIZ;
        this.e = DuxLargeFontHelper.LIZ(i, bool);
    }

    public final void LIZJ(PopoverMenuLinearLayout itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        if (this.c) {
            itemView.setNotifyPressedCallback(new ALambdaS602S0200000_26(this, itemView, 0));
        }
    }

    public static DuxPopoverLayout LIZIZ(View view) {
        if (view != null) {
            if (view instanceof DuxPopoverLayout) {
                return (DuxPopoverLayout) view;
            }
            if (view.getParent() != null) {
                Object parent = view.getParent();
                Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                return LIZIZ((View) parent);
            }
            return null;
        }
        return null;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.du.pop.men.DuxPopoverMenuView", "com_bytedance_dux_popover_menu_DuxPopoverMenuView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static void LIZ(View view, List list) {
        if (view instanceof PopoverMenuLinearLayout) {
            ((ArrayList) list).add(view);
        } else if (view instanceof ViewGroup) {
            Iterator<View> it = ViewGroupKt.getChildren((ViewGroup) view).iterator();
            while (it.hasNext()) {
                LIZ(it.next(), list);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DuxPopoverMenuView(Context context, AttributeSet attributeSet, int i2, Boolean bool) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy lazy = DuxLargeFontHelper.LIZ;
        this.e = DuxLargeFontHelper.LIZ(i, bool);
        this.g = -1;
    }

    @Override // android.view.View
    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        if (i2 > 0 && !this.h) {
            this.h = true;
            ArrayList arrayList = new ArrayList();
            LIZ(this, arrayList);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                View view = (View) it.next();
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.width = i2;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
            }
        }
    }
}
