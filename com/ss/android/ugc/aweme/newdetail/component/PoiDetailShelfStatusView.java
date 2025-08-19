package com.ss.android.ugc.aweme.newdetail.component;

import X.C0XNL;
import X.C943503fi;
import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.newdetail.component.PoiDetailShelfStatusView;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class PoiDetailShelfStatusView extends BaseDitoView<C943503fi> {
    public Map<Integer, View> v;
    public View w;
    public View x;

    public final View getEmptyView() {
        View view = this.x;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("emptyView");
        return null;
    }

    public final View getErrorView() {
        View view = this.w;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("errorView");
        return null;
    }

    private final DmtStatusView.Builder getDefaultPageStatusViewBuilder() {
        final Context context = getContext();
        LinearLayout linearLayout = new LinearLayout(context) { // from class: X.0449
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.com3.PoiDetailShelfStatusView$getDefaultPageStatusViewBuilder$errorViewContainer$1", "com_ss_android_ugc_aweme_newdetail_component_PoiDetailShelfStatusView$getDefaultPageStatusViewBuilder$errorViewContainer$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            @Override // android.view.View
            public final void onVisibilityChanged(View changedView, int i) {
                Intrinsics.checkNotNullParameter(changedView, "changedView");
                super.onVisibilityChanged(changedView, i);
                if (i == 0) {
                    this.a.getErrorView().setVisibility(i);
                }
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new FrameLayout.LayoutParams(-1, -1));
        linearLayout.setGravity(80);
        linearLayout.setOrientation(1);
        linearLayout.setVisibility(8);
        ViewStub viewStub = new ViewStub(getContext());
        viewStub.setLayoutResource(R.layout.__res_0x7f0d28b0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewStub, new FrameLayout.LayoutParams(-1, -1));
        viewStub.setOnInflateListener(new ViewStub.OnInflateListener() { // from class: X.08Qn
            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub2, View view) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x73);
                PoiDetailShelfStatusView poiDetailShelfStatusView = this.LIZ;
                AppCompatTextView appCompatTextView = (AppCompatTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                appCompatTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF161823"));
                appCompatTextView.setBackgroundResource(R.drawable.__res_0x7f084d01);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appCompatTextView, new ACListenerS42S0100000_4(poiDetailShelfStatusView, 442));
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_title)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF161823"));
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_desc)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99161823"));
            }
        });
        setErrorView(viewStub);
        linearLayout.addView(getErrorView());
        final Context context2 = getContext();
        LinearLayout linearLayout2 = new LinearLayout(context2) { // from class: X.0448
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.com3.PoiDetailShelfStatusView$getDefaultPageStatusViewBuilder$emptyViewContainer$1", "com_ss_android_ugc_aweme_newdetail_component_PoiDetailShelfStatusView$getDefaultPageStatusViewBuilder$emptyViewContainer$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            @Override // android.view.View
            public final void onVisibilityChanged(View changedView, int i) {
                Intrinsics.checkNotNullParameter(changedView, "changedView");
                super.onVisibilityChanged(changedView, i);
                if (i == 0) {
                    this.a.getEmptyView().setVisibility(i);
                }
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, new FrameLayout.LayoutParams(-1, UIUtils.getScreenHeight(linearLayout2.getContext())));
        linearLayout2.setGravity(80);
        linearLayout2.setOrientation(1);
        linearLayout2.setVisibility(8);
        ViewStub viewStub2 = new ViewStub(getContext());
        viewStub2.setLayoutResource(R.layout.__res_0x7f0d28b0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewStub2, new FrameLayout.LayoutParams(-1, UIUtils.getScreenHeight(viewStub2.getContext())));
        viewStub2.setOnInflateListener(new ViewStub.OnInflateListener() { // from class: X.08Qo
            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub3, View view) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x73);
                PoiDetailShelfStatusView poiDetailShelfStatusView = this.LIZ;
                AppCompatTextView appCompatTextView = (AppCompatTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                appCompatTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF161823"));
                appCompatTextView.setBackgroundResource(R.drawable.__res_0x7f084d01);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appCompatTextView, new ACListenerS42S0100000_4(poiDetailShelfStatusView, 443));
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_title)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF161823"));
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_desc)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99161823"));
            }
        });
        setEmptyView(viewStub2);
        linearLayout2.addView(getEmptyView());
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
        builderCreateDefaultBuilder.setEmptyView(linearLayout2);
        builderCreateDefaultBuilder.setErrorView(linearLayout);
        return builderCreateDefaultBuilder;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00fe A[Catch: FileNotFoundException -> 0x013e, TryCatch #0 {FileNotFoundException -> 0x013e, blocks: (B:29:0x00f2, B:34:0x010f, B:36:0x011d, B:37:0x012a, B:32:0x00fe), top: B:43:0x00f2 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x010f A[Catch: FileNotFoundException -> 0x013e, PHI: r0
      0x010f: PHI (r0v20 java.lang.Float) = (r0v18 java.lang.Float), (r0v31 java.lang.Float) binds: [B:30:0x00fa, B:33:0x010d] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {FileNotFoundException -> 0x013e, blocks: (B:29:0x00f2, B:34:0x010f, B:36:0x011d, B:37:0x012a, B:32:0x00fe), top: B:43:0x00f2 }] */
    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate() {
        /*
            Method dump skipped, instructions count: 341
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.newdetail.component.PoiDetailShelfStatusView.onCreate():void");
    }

    public final void setEmptyView(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.x = view;
    }

    public final void setErrorView(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.w = view;
    }

    public final View LJJJJZI(int i) {
        if (this.v == null) {
            this.v = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.v.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.v.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView, com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.com3.poi231", "com_ss_android_ugc_aweme_newdetail_component_PoiDetailShelfStatusView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiDetailShelfStatusView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.v = new LinkedHashMap();
    }
}
