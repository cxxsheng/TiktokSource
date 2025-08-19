package com.ss.android.ugc.aweme.homepage.edit.editpanel;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.homepage.edit.editpanel.experiment.EditPanelAdaptLargeFontExp;
import com.ss.android.ugc.aweme.homepage.experiment.HomepageEditPanelStyleOptExpr;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class EditPanelRecyclerView extends RecyclerView {
    public EditPanelRecyclerView() {
        throw null;
    }

    private final int getMaxShowItemCount() {
        return 6;
    }

    public final float getItemHeight() {
        if (EditPanelAdaptLargeFontExp.LIZ()) {
            return TypedValue.applyDimension(2, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) + TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        }
        return TypedValue.applyDimension(1, 56, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.edi.edi9.EditPanelRecyclerView", "com_ss_android_ugc_aweme_homepage_edit_editpanel_EditPanelRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setAdapter(RecyclerView.Adapter<?> adapter) {
        int itemCount;
        float itemHeight;
        float itemHeight2;
        super.setAdapter(adapter);
        if (!HomepageEditPanelStyleOptExpr.LIZ()) {
            if (adapter != null) {
                itemCount = adapter.getItemCount();
            } else {
                itemCount = 0;
            }
            if (itemCount > getMaxShowItemCount()) {
                itemHeight2 = getItemHeight();
                itemHeight = getMaxShowItemCount() + 0.5f;
            } else {
                itemHeight = getItemHeight();
                itemHeight2 = itemCount;
            }
            getLayoutParams().height = (int) (itemHeight2 * itemHeight);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditPanelRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
