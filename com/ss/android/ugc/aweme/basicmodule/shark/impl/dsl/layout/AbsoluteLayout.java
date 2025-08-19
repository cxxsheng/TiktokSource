package com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout;

import X.AbstractC993540bqv;
import X.C0XNL;
import X.C822070W6o;
import X.C969670bEQ;
import X.InterfaceC969680bER;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.basicmodule.shark.api.model.AbsElement;
import com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexAbsoluteLayoutParam;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class AbsoluteLayout extends CoordinatorLayout implements InterfaceC969680bER {
    public ViewGroup a;
    public boolean b;
    public final Map<AbsElement<? extends View>, View> c;
    public final Lazy d;

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return generateDefaultLayoutParams();
    }

    private final RoundClipHelper getHelper() {
        return (RoundClipHelper) this.d.getValue();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.ViewGroup
    public final CoordinatorLayout.LayoutParams generateDefaultLayoutParams() {
        if (this.b) {
            return new FlexAbsoluteLayoutParam(-2, -2);
        }
        CoordinatorLayout.LayoutParams layoutParamsGenerateDefaultLayoutParams = super.generateDefaultLayoutParams();
        Intrinsics.checkNotNull(layoutParamsGenerateDefaultLayoutParams);
        return layoutParamsGenerateDefaultLayoutParams;
    }

    public void setRadius(List<Float> list) {
        C969670bEQ.LIZ(this, list);
    }

    public void setBorderColor(int i) {
        getHelper().LJIIJ = i;
    }

    public void setBorderWidth(float f) {
        getHelper().LJIIIZ = f;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        getHelper().LJ(canvas);
        super.onDraw(canvas);
        getHelper().LIZIZ(canvas);
    }

    public void setRadius(int i) {
        getHelper().LJFF(i);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bas2.sha1.im.dsl.lay.AbsoluteLayout", "com_ss_android_ugc_aweme_basicmodule_shark_impl_dsl_layout_AbsoluteLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(ViewGroup view, AbstractC993540bqv<ViewGroup> element) throws Exception {
        CoordinatorLayout.LayoutParams layoutParams;
        int id;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(element, "element");
        this.a = view;
        view.setId(View.generateViewId());
        SceneContextHookUtil.setViewInvokePoint(view, "com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.AbsoluteLayout.createAnchorView()");
        addView(this.a);
        Iterator it = ((ArrayList) element.LJIJ).iterator();
        while (it.hasNext()) {
            AbsElement<? extends View> absElement = (AbsElement) it.next();
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            View viewLIZJ = absElement.LIZJ(context);
            ViewGroup.LayoutParams layoutParams2 = viewLIZJ.getLayoutParams();
            if ((layoutParams2 instanceof CoordinatorLayout.LayoutParams) && (layoutParams = (CoordinatorLayout.LayoutParams) layoutParams2) != null) {
                ViewGroup viewGroup = this.a;
                if (viewGroup != null) {
                    id = viewGroup.getId();
                } else {
                    id = -1;
                }
                layoutParams.setAnchorId(id);
            }
            addView(viewLIZJ);
            this.c.put(absElement, viewLIZJ);
        }
        ((ArrayList) element.LJIJ).clear();
        this.b = element.LIZLLL;
        Float fLJJII = element.LJJII();
        if (fLJJII != null) {
            float fFloatValue = fLJJII.floatValue();
            getHelper().LJI(fFloatValue, fFloatValue, fFloatValue, fFloatValue);
        }
        Float fLJJIII = element.LJJIII();
        if (fLJJIII != null) {
            setBorderWidth(fLJJIII.floatValue());
        }
        String str = (String) element.LJ("border-color");
        if (str != null) {
            setBorderColor(C822070W6o.LIZ(str));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsoluteLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = new LinkedHashMap();
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 183));
    }

    @Override // X.InterfaceC969680bER
    public final void setRadius(int i, int i2, int i3, int i4) {
        getHelper().LJI(i, i2, i3, i4);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        ((RectF) getHelper().LIZIZ.getValue()).set(0.0f, 0.0f, i, i2);
    }
}
