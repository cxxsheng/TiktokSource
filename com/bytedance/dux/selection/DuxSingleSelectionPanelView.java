package com.bytedance.dux.selection;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public class DuxSingleSelectionPanelView extends DuxSelectionPanelView {

    public interface OnItemSelectListener {
        void onItemSelected(DuxSelectionPanelItemView duxSelectionPanelItemView, int i);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DuxSingleSelectionPanelView(Context context, AttributeSet attributeSet) {
        this(0, 60, context, attributeSet, null, false, false);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.dux.selection.DuxSelectionPanelView
    public final boolean LJFF() {
        return false;
    }

    @Override // com.bytedance.dux.selection.DuxSelectionPanelView
    public final void LJ() {
        if (getItemViews().size() > 6) {
            setScrollViewHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 340, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        } else {
            setScrollViewHeight(-2);
        }
    }

    public final int getSelectedItem() {
        int i = 0;
        for (Object obj : getItemViews()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            if (((DuxSelectionPanelItemView) obj).D1()) {
                return i;
            }
            i = i2;
        }
        return -1;
    }

    public final void registerItemSelectListener(OnItemSelectListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        setOnItemSelectListener(listener);
    }

    @Override // com.bytedance.dux.selection.DuxSelectionPanelView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.du.sel5.DuxSingleSelectionPanelView", "com_bytedance_dux_selection_DuxSingleSelectionPanelView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.dux.selection.DuxSelectionPanelView
    public void select(int i) {
        if (i >= 0 && i < getItemViews().size()) {
            int i2 = 0;
            for (Object obj : getItemViews()) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                DuxSelectionPanelItemView duxSelectionPanelItemView = (DuxSelectionPanelItemView) obj;
                if (i2 == i) {
                    duxSelectionPanelItemView.setItemSelected(true);
                } else {
                    duxSelectionPanelItemView.setItemSelected(false);
                }
                i2 = i3;
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public DuxSingleSelectionPanelView(int i, int i2, Context context, AttributeSet attributeSet, Boolean bool, boolean z, boolean z2) {
        boolean z3 = z2;
        boolean z4 = z;
        int i3 = i;
        AttributeSet attributeSet2 = (i2 & 2) != 0 ? null : attributeSet;
        i3 = (i2 & 4) != 0 ? R.style.__res_0x7f1203c0 : i3;
        Boolean bool2 = (i2 & 8) == 0 ? bool : null;
        z4 = (i2 & 16) != 0 ? false : z4;
        z3 = (i2 & 32) != 0 ? false : z3;
        Intrinsics.checkNotNullParameter(context, "context");
        super(i3, context, attributeSet2, bool2, z4, z3);
    }
}
