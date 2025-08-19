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
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public class DuxMultiSelectionPanelView extends DuxSelectionPanelView {
    @Override // com.bytedance.dux.selection.DuxSelectionPanelView
    public final boolean LJFF() {
        return true;
    }

    @Override // com.bytedance.dux.selection.DuxSelectionPanelView
    public void LJ() {
        if (getItemViews().size() > 6) {
            setScrollViewHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 336, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        } else {
            setScrollViewHeight(-2);
        }
    }

    public final List<Integer> getSelectedItems() {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : getItemViews()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            if (((DuxSelectionPanelItemView) obj).D1()) {
                arrayList.add(Integer.valueOf(i));
            }
            i = i2;
        }
        return arrayList;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public DuxMultiSelectionPanelView(Context context) {
        int i = R.style.__res_0x7f1203c0;
        Intrinsics.checkNotNullParameter(context, "context");
        super(i, 32, context, (AttributeSet) null, (Boolean) (0 == true ? 1 : 0), false);
    }

    @Override // com.bytedance.dux.selection.DuxSelectionPanelView
    public final void select(int i) {
        if (i >= 0 && i < getItemViews().size()) {
            getItemViews().get(i).setItemSelected(true);
        }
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
                CatcherTrace.reportThrowable(e, "c.b.du.sel5.DuxMultiSelectionPanelView", "com_bytedance_dux_selection_DuxMultiSelectionPanelView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
