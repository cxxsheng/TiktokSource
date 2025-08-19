package com.ss.android.ugc.aweme.pad_impl.sidebar.view.base;

import X.C0IIG;
import X.C0XNL;
import X.C1EAQ;
import X.C831220WcP;
import X.InterfaceC829900WaH;
import Y.AConsumerS107S0100000_20;
import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.ActivityOptionsCompat;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.AbsOpenResultCallback;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public abstract class BaseSideBarItemView extends ConstraintLayout {
    public boolean a;
    public Disposable b;
    public final C831220WcP c;

    public abstract void D1();

    public final void setExposureCallback(InterfaceC829900WaH callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    public final void setMinEffectiveMills(int i) {
    }

    public final void setMinEffectivePercentage(float f) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
        this.b = null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.b = AppMonitor.INSTANCE.getActivityCreatedOb().subscribe(new AConsumerS107S0100000_20((Function1) new ALambdaS904S0100000_20(this, 263), 45));
    }

    @Override // android.view.View
    public final void onVisibilityAggregated(boolean z) {
        super.onVisibilityAggregated(z);
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.si.v.ba.BaseSideBarItemView", "com_ss_android_ugc_aweme_pad_impl_sidebar_view_base_BaseSideBarItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0WcP] */
    public BaseSideBarItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = new AbsOpenResultCallback() { // from class: X.0WcP
            @Override // com.bytedance.router.AbsOpenResultCallback, com.bytedance.router.OpenResultCallback
            public final void onSuccess() throws JSONException {
                super.onSuccess();
                this.LIZ.a = true;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("extra_info", "");
                ApmAgent.monitorStatusAndEvent("schema_router", 0, jSONObject, null, null);
            }

            @Override // com.bytedance.router.AbsOpenResultCallback, com.bytedance.router.OpenResultCallback
            public final void onFail(String str, String str2) throws JSONException {
                super.onFail(str, str2);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("url:");
                sb.append(str);
                sb.append(", error:");
                sb.append(str2);
                sb.append('}');
                String extraInfo = StringBuilderCache.release(sb);
                Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("extra_info", extraInfo);
                ApmAgent.monitorStatusAndEvent("schema_router", 1, jSONObject, null, null);
            }
        };
        D1();
    }

    public final void E1(FragmentActivity activity, Bundle params, String moduleName, String schema) {
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(params, "params");
        C1EAQ c1eaqLIZIZ = ActivityOptionsCompat.LIZIZ(R.anim.slide_in_right, R.anim.slide_out_left, activity);
        Intrinsics.checkNotNullExpressionValue(c1eaqLIZIZ, "makeCustomAnimation(...)");
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(getContext(), schema);
        smartRouteBuildRoute.withBundleAnimation(c1eaqLIZIZ.toBundle());
        smartRouteBuildRoute.withParam(params);
        Intrinsics.checkNotNull(smartRouteBuildRoute);
        C0IIG.LIZIZ("pad_side_bar", moduleName, schema, smartRouteBuildRoute, this.c);
    }
}
