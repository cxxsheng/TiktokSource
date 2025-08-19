package com.bytedance.ies.ugc.aweme.dito.view;

import X.C0XNL;
import X.C1912510zl8;
import X.C1EBG;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewGroupKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.dito.Dito;
import com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.dito.data.DitoNode;
import com.bytedance.ies.ugc.aweme.dito.data.DitoStyle;
import com.bytedance.ies.ugc.aweme.dito.data.LayoutTypology;
import com.bytedance.ies.ugc.aweme.dito.interact.CustomBottomBehavior;
import com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel;
import com.bytedance.ies.ugc.aweme.dito.view.DitoFloatLayout;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes32.dex */
public final class DitoFloatLayout extends FrameLayout {
    public Integer a;
    public boolean b;

    public static boolean LIZJ(View view) {
        BaseDitoModel model;
        DitoNode ditoNode;
        C1912510zl8 config;
        if (!(view instanceof BaseDitoView) || ((model = ((BaseDitoView) view).getModel()) != null && (ditoNode = model.LIZIZ.LIZ) != null && (config = ditoNode.getConfig()) != null && config.LJI())) {
            return false;
        }
        return true;
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.dit.v.DitoFloatLayout", "com_bytedance_ies_ugc_aweme_dito_view_DitoFloatLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(BaseDitoView<?> baseDitoView) {
        Integer num;
        DitoNode ditoNode;
        DitoStyle style;
        String floatGravity;
        if (baseDitoView.getHeight() > baseDitoView.getMinimumHeight() && (num = this.a) != null) {
            int iIntValue = num.intValue();
            BaseDitoModel model = baseDitoView.getModel();
            if (model != null && (ditoNode = model.LIZIZ.LIZ) != null && (style = ditoNode.getStyle()) != null && (floatGravity = style.getFloatGravity()) != null && StringsKt__StringsKt.contains$default((CharSequence) floatGravity, (CharSequence) "bottom", false, 2, (Object) null)) {
                baseDitoView.offsetTopAndBottom(-iIntValue);
            }
            BaseDitoModel model2 = baseDitoView.getModel();
            if (model2 != null) {
                model2.LJIIIZ(Boolean.TRUE, "float_view_has_init_offset");
            }
            BaseDitoModel model3 = baseDitoView.getModel();
            if (model3 != null) {
                model3.LJIIIZ(Integer.valueOf(iIntValue), "float_frame_init_top");
            }
            BaseDitoModel model4 = baseDitoView.getModel();
            if (model4 != null) {
                model4.LJIIIZ(Integer.valueOf(baseDitoView.getTop()), "float_view_init_top");
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DitoFloatLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void LIZIZ(CustomBottomBehavior<View> behavior, LayoutTypology layoutTypology) {
        boolean z;
        Intrinsics.checkNotNullParameter(behavior, "behavior");
        Dito dito = Dito.LIZ;
        if (Dito.LIZJ().getEnableMoveFloatNode() && layoutTypology == LayoutTypology.FULL_PAGE_AS_POPUP) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
        if (z) {
            behavior.LJFF(new C1EBG() { // from class: X.0zjc
                @Override // X.C1EBG
                public final void LIZ(int i) {
                }

                @Override // X.C1EBG
                public final void LIZIZ(int i) {
                }

                @Override // X.C1EBG
                public final void LJ() {
                }

                @Override // X.C1EBG
                public final void LJFF() {
                }

                @Override // X.C1EBG
                public final void LJI(View bottomSheet, int i) {
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                }

                @Override // X.C1EBG
                public final void LIZLLL(int i, View bottomSheet) {
                    Object objLJ;
                    int iIntValue;
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                    this.LIZ.a = Integer.valueOf(i);
                    Sequence<View> children = ViewGroupKt.getChildren(this.LIZ);
                    DitoFloatLayout ditoFloatLayout = this.LIZ;
                    for (View view : children) {
                        ditoFloatLayout.getClass();
                        if (DitoFloatLayout.LIZJ(view)) {
                            BaseDitoView<?> baseDitoView = (BaseDitoView) view;
                            BaseDitoModel model = baseDitoView.getModel();
                            int iIntValue2 = 0;
                            if (model != null && Intrinsics.areEqual(model.LJ("float_view_has_init_offset"), Boolean.TRUE)) {
                                BaseDitoModel model2 = baseDitoView.getModel();
                                Object objLJ2 = null;
                                if (model2 != null) {
                                    objLJ = model2.LJ("float_frame_init_top");
                                } else {
                                    objLJ = null;
                                }
                                if (objLJ instanceof Integer) {
                                    iIntValue = ((Number) objLJ).intValue();
                                } else {
                                    iIntValue = 0;
                                }
                                BaseDitoModel model3 = baseDitoView.getModel();
                                if (model3 != null) {
                                    objLJ2 = model3.LJ("float_view_init_top");
                                }
                                if (objLJ2 instanceof Integer) {
                                    iIntValue2 = ((Number) objLJ2).intValue();
                                }
                                baseDitoView.offsetTopAndBottom((iIntValue - i) - (baseDitoView.getTop() - iIntValue2));
                            } else {
                                ditoFloatLayout.LIZ(baseDitoView);
                            }
                        }
                    }
                }
            });
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        BaseDitoView baseDitoView;
        BaseDitoModel model;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (this.b) {
            for (View view : ViewGroupKt.getChildren(this)) {
                if (LIZJ(view) && ViewCompat.isLaidOut(view) && (model = (baseDitoView = (BaseDitoView) view).getModel()) != null && Intrinsics.areEqual(model.LJ("float_view_has_init_offset"), Boolean.TRUE)) {
                    linkedHashMap.put(view, Integer.valueOf(baseDitoView.getTop()));
                }
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        if (this.b) {
            for (View view2 : ViewGroupKt.getChildren(this)) {
                if (LIZJ(view2)) {
                    Integer num = (Integer) linkedHashMap.get(view2);
                    if (num != null) {
                        RoundFrameLayout roundFrameLayout = (RoundFrameLayout) view2;
                        roundFrameLayout.offsetTopAndBottom(num.intValue() - roundFrameLayout.getTop());
                    } else {
                        LIZ((BaseDitoView) view2);
                    }
                }
            }
        }
    }
}
