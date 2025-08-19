package com.ss.android.ugc.aweme.discover.widget;

import X.C0XNL;
import X.C1167720gNr;
import X.C1196020h7V;
import X.C1196550h8M;
import X.C850710XIs;
import android.content.Context;
import android.content.res.Resources;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.FeedbackEntranceIconStruct;
import com.ss.android.ugc.aweme.search.utils.FeelGoodEntranceParams;
import com.ss.android.ugc.aweme.search.utils.ISearchFeelGoodEntranceViewCompanion;
import defpackage.v2;
import kotlin.jvm.internal.AFLambdaS384S0000000_26;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes20.dex */
public final class VisualSearchFeelGoodEntranceView extends C1196020h7V {

    /* renamed from: m, reason: collision with root package name */
    public static final Companion f9559m = new Companion();
    public static int n;

    @Override // X.C1196020h7V, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final int getShadowSize() {
        return (int) C850710XIs.LIZIZ(8);
    }

    @Override // X.C1196020h7V
    public int getEntranceViewInitRadius() {
        int iconRadius;
        FeedbackEntranceIconStruct feedbackEntranceIconStruct;
        FeelGoodEntranceParams params = getParams();
        if (params != null && (feedbackEntranceIconStruct = params.LJIIJ) != null) {
            iconRadius = feedbackEntranceIconStruct.getIconRadius();
        } else {
            iconRadius = 18;
        }
        return ((int) C850710XIs.LIZIZ(iconRadius)) + getShadowSize();
    }

    @Override // X.C1196020h7V
    public final void LIZJ() {
        ViewGroup viewGroup;
        LIZLLL(true);
        animate().cancel();
        this.a = null;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        ViewParent parent = getParent();
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this);
        }
    }

    @Override // X.C1196020h7V, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.w.VisualSearchFeelGoodEntranceView", "com_ss_android_ugc_aweme_discover_widget_VisualSearchFeelGoodEntranceView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VisualSearchFeelGoodEntranceView(FeelGoodEntranceParams feelGoodEntranceParams, Context context) {
        super(feelGoodEntranceParams, context, null, 0, null, 16);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final class Companion implements ISearchFeelGoodEntranceViewCompanion {
        @Override // com.ss.android.ugc.aweme.search.utils.ISearchFeelGoodEntranceViewCompanion
        public final void hideEntrance(FrameLayout frameLayout, Integer num) {
            int iIntValue;
            Intrinsics.checkNotNullParameter(frameLayout, "frameLayout");
            AFLambdaS384S0000000_26 aFLambdaS384S0000000_26 = AFLambdaS384S0000000_26.get$arr$(38);
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = R.id.rd4;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, iIntValue);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                aFLambdaS384S0000000_26.invoke(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            }
        }

        @Override // com.ss.android.ugc.aweme.search.utils.ISearchFeelGoodEntranceViewCompanion
        public final void showEntrance(FrameLayout framentLayout, Integer num) {
            int iIntValue;
            Intrinsics.checkNotNullParameter(framentLayout, "framentLayout");
            AFLambdaS384S0000000_26 aFLambdaS384S0000000_26 = AFLambdaS384S0000000_26.get$arr$(39);
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = R.id.rd4;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(framentLayout, iIntValue);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                aFLambdaS384S0000000_26.invoke(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            }
        }

        @Override // com.ss.android.ugc.aweme.search.utils.ISearchFeelGoodEntranceViewCompanion
        public final void showFeelGood(LifecycleOwner lifecycleOwner, FrameLayout frameLayout, FeelGoodEntranceParams params, Integer num) throws JSONException, Resources.NotFoundException {
            int iIntValue;
            C1196020h7V c1196020h7V;
            Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
            Intrinsics.checkNotNullParameter(frameLayout, "frameLayout");
            Intrinsics.checkNotNullParameter(params, "params");
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = R.id.rd4;
            }
            C1196020h7V c1196020h7V2 = (C1196020h7V) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, iIntValue);
            if (c1196020h7V2 == null) {
                Context context = frameLayout.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                VisualSearchFeelGoodEntranceView visualSearchFeelGoodEntranceView = new VisualSearchFeelGoodEntranceView(params, context);
                lifecycleOwner.getLifecycle().addObserver(visualSearchFeelGoodEntranceView);
                visualSearchFeelGoodEntranceView.setId(iIntValue);
                SceneContextHookUtil.setViewInvokePoint(visualSearchFeelGoodEntranceView, "com.ss.android.ugc.aweme.discover.widget.VisualSearchFeelGoodEntranceView$Companion.showFeelGood()");
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, 8388693);
                int iDip2Px = ((int) UIUtils.dip2Px(frameLayout.getContext(), 12.0f)) - visualSearchFeelGoodEntranceView.getShadowSize();
                layoutParams.bottomMargin = ((int) UIUtils.dip2Px(frameLayout.getContext(), VisualSearchFeelGoodEntranceView.n + 16.0f)) - visualSearchFeelGoodEntranceView.getShadowSize();
                layoutParams.rightMargin = iDip2Px;
                layoutParams.leftMargin = iDip2Px;
                frameLayout.addView(visualSearchFeelGoodEntranceView, layoutParams);
                c1196020h7V = visualSearchFeelGoodEntranceView;
            } else {
                c1196020h7V2.setVisibility(0);
                c1196020h7V = c1196020h7V2;
            }
            c1196020h7V.setParams(params);
            C1196550h8M.LJIIZILJ(C1196550h8M.a, params);
            c1196020h7V.LJII();
        }
    }

    @Override // X.C1196020h7V
    public final void LJI(float f, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        C1167720gNr.LIZ(view, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFFFF"), view.getLayoutParams().width, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26000000"), getShadowSize(), 0);
    }
}
