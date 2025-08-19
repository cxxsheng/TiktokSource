package com.bytedance.android.window.shop.innerflow.widget;

import X.C0XNL;
import X.C1873307Fg;
import X.C357840Dtj;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ECControllerViewGroup extends LinearLayout {
    public static final int a = C357840Dtj.LIZIZ(24);

    private final List<ControllerType> getChildControllers() {
        C1873307Fg c1873307Fg;
        ControllerType controllerType;
        ArrayList arrayList = new ArrayList();
        for (View view : ViewKt.getChildren(this)) {
            if ((view instanceof C1873307Fg) && (c1873307Fg = (C1873307Fg) view) != null && (controllerType = c1873307Fg.b) != null) {
                arrayList.add(controllerType);
            }
        }
        return arrayList;
    }

    public final boolean LIZIZ(List<? extends ControllerType> controllerTypes) {
        Intrinsics.checkNotNullParameter(controllerTypes, "controllerTypes");
        return Intrinsics.areEqual(CollectionsKt___CollectionsKt.sorted(controllerTypes), CollectionsKt___CollectionsKt.sorted(getChildControllers()));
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
                CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.inn5.w.ECControllerViewGroup", "com_bytedance_android_window_shop_innerflow_widget_ECControllerViewGroup_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECControllerViewGroup(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
    }

    public final void LIZJ(ControllerType controllerType, ControllerState state) {
        C1873307Fg c1873307Fg;
        Intrinsics.checkNotNullParameter(controllerType, "controllerType");
        Intrinsics.checkNotNullParameter(state, "state");
        for (View view : ViewKt.getChildren(this)) {
            if ((view instanceof C1873307Fg) && (c1873307Fg = (C1873307Fg) view) != null && c1873307Fg.b == controllerType) {
                C1873307Fg c1873307Fg2 = (C1873307Fg) view;
                c1873307Fg2.getClass();
                c1873307Fg2.d = state;
                Integer num = c1873307Fg2.a.get(state);
                if (num != null) {
                    c1873307Fg2.setImageResource(num.intValue());
                }
            }
        }
    }

    public final void LIZ(ControllerType controllerType, Map<ControllerState, Integer> statedResIds, ControllerState initState, Function1<? super ControllerState, ? extends ControllerState> stateTransformer, Function1<? super ControllerState, Unit> stateChangedCallback, Function0<Boolean> canClick) {
        Intrinsics.checkNotNullParameter(controllerType, "controllerType");
        Intrinsics.checkNotNullParameter(statedResIds, "statedResIds");
        Intrinsics.checkNotNullParameter(initState, "initState");
        Intrinsics.checkNotNullParameter(stateTransformer, "stateTransformer");
        Intrinsics.checkNotNullParameter(stateChangedCallback, "stateChangedCallback");
        Intrinsics.checkNotNullParameter(canClick, "canClick");
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C1873307Fg c1873307Fg = new C1873307Fg(context, initState, stateTransformer, stateChangedCallback, statedResIds, controllerType, canClick);
        int iLIZIZ = C357840Dtj.LIZIZ(4);
        c1873307Fg.setPadding(iLIZIZ, iLIZIZ, iLIZIZ, iLIZIZ);
        Integer num = statedResIds.get(initState);
        if (num != null) {
            c1873307Fg.setImageResource(num.intValue());
        }
        if (getChildCount() > 0) {
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(R.drawable.__res_0x7f081a97);
            LinearLayout.LayoutParams layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            layoutParamsGenerateDefaultLayoutParams.width = C357840Dtj.LIZIZ(1);
            layoutParamsGenerateDefaultLayoutParams.height = C357840Dtj.LIZIZ(12);
            layoutParamsGenerateDefaultLayoutParams.setMargins(C357840Dtj.LIZIZ(4), 0, C357840Dtj.LIZIZ(4), 0);
            addView(imageView, layoutParamsGenerateDefaultLayoutParams);
        }
        LinearLayout.LayoutParams layoutParamsGenerateDefaultLayoutParams2 = generateDefaultLayoutParams();
        int i = a;
        layoutParamsGenerateDefaultLayoutParams2.width = i;
        layoutParamsGenerateDefaultLayoutParams2.height = i;
        addView(c1873307Fg, layoutParamsGenerateDefaultLayoutParams2);
    }
}
