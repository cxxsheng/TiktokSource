package com.google.android.material.internal;

import X.C0XNL;
import X.C1CJC;
import X.C1CJJ;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import defpackage.v2;

/* loaded from: classes23.dex */
public class NavigationMenuView extends RecyclerView implements C1CJC {
    public boolean com_google_android_material_internal_NavigationMenuView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // X.C1CJC
    public void initialize(C1CJJ c1cjj) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_google_android_material_internal_NavigationMenuView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public NavigationMenuView(Context context) {
        this(context, null);
    }

    public NavigationMenuView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public static boolean com_google_android_material_internal_NavigationMenuView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(NavigationMenuView navigationMenuView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(navigationMenuView.com_google_android_material_internal_NavigationMenuView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, navigationMenuView);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public NavigationMenuView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setLayoutManager(new LinearLayoutManager(context, 1, false));
    }
}
