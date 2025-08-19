package com.bytedance.ies.ugc.aweme.dito.view;

import X.C0XNL;
import X.C2263308n6;
import X.C2263408n7;
import X.C944903fw;
import X.C945303g0;
import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.dito.data.DitoPageStatusData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.poi.PoiViewServiceImpl;
import com.ss.android.ugc.aweme.poi.service.IPoiViewService;
import com.ss.android.ugc.aweme.poi.ui.PoiLoadingMode;
import com.ss.android.ugc.aweme.poi.ui.PoiSkinMode;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class DitoDefaultStatusView extends BaseDitoView<C944903fw> {
    public int A;
    public Map<Integer, View> v;
    public View w;
    public View x;
    public final IPoiViewService y;
    public View z;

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
        LinearLayout linearLayout = new LinearLayout(context) { // from class: X.041d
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
                        CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.dit.v.DitoDefaultStatusView$getDefaultPageStatusViewBuilder$errorViewContainer$1", "com_bytedance_ies_ugc_aweme_dito_view_DitoDefaultStatusView$getDefaultPageStatusViewBuilder$errorViewContainer$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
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
        final ViewStub viewStub = new ViewStub(getContext());
        viewStub.setLayoutResource(R.layout.__res_0x7f0d28e4);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewStub, new FrameLayout.LayoutParams(-1, -1));
        viewStub.setOnInflateListener(new ViewStub.OnInflateListener() { // from class: X.08Zc
            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub2, View view) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x73), new ACListenerS42S0100000_4(this, 74));
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x73)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_desc)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80161823"));
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_title)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_empty);
                Context context2 = viewStub.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(C12ZW.LIZJ(context2, R.drawable.__res_0x7f0840bf));
                view.setId(R.id.t0g);
                SceneContextHookUtil.setViewInvokePoint(view, "com.bytedance.ies.ugc.aweme.dito.view.DitoDefaultStatusView$getDefaultPageStatusViewBuilder$1$1.onInflate()");
                this.LJJJJI();
            }
        });
        setErrorView(viewStub);
        linearLayout.addView(getErrorView());
        final Context context2 = getContext();
        LinearLayout linearLayout2 = new LinearLayout(context2) { // from class: X.041c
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
                        CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.dit.v.DitoDefaultStatusView$getDefaultPageStatusViewBuilder$emptyViewContainer$1", "com_bytedance_ies_ugc_aweme_dito_view_DitoDefaultStatusView$getDefaultPageStatusViewBuilder$emptyViewContainer$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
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
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, new FrameLayout.LayoutParams(-1, -1));
        linearLayout2.setGravity(80);
        linearLayout2.setOrientation(1);
        linearLayout2.setVisibility(8);
        final ViewStub viewStub2 = new ViewStub(getContext());
        viewStub2.setLayoutResource(R.layout.__res_0x7f0d28e3);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewStub2, new FrameLayout.LayoutParams(-1, -1));
        viewStub2.setOnInflateListener(new ViewStub.OnInflateListener() { // from class: X.08Zd
            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub3, View view) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x73), new ACListenerS42S0100000_4(this, 75));
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x73)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_desc)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80161823"));
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_title)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_empty);
                Context context3 = viewStub2.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(C12ZW.LIZJ(context3, R.drawable.__res_0x7f0840bf));
                view.setId(R.id.t0f);
                SceneContextHookUtil.setViewInvokePoint(view, "com.bytedance.ies.ugc.aweme.dito.view.DitoDefaultStatusView$getDefaultPageStatusViewBuilder$2$1.onInflate()");
                this.LJJJJI();
            }
        });
        setEmptyView(viewStub2);
        linearLayout2.addView(getEmptyView());
        DmtStatusView.Builder builder = new DmtStatusView.Builder(getContext());
        builder.LJIIIZ(this.z);
        builder.setEmptyView(linearLayout2);
        builder.setErrorView(linearLayout);
        return builder;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void LJJJJI() {
        DitoPageStatusData ditoPageStatusDataLIZJ;
        boolean z;
        boolean z2;
        boolean z3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        TextView textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        TextView textView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        TextView textView3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        TextView textView4;
        super.LJJJJI();
        LJJJJZI(R.id.uje).setBackgroundColor(0);
        C944903fw model = getModel();
        if (model != null && (ditoPageStatusDataLIZJ = model.LIZJ()) != null) {
            if (ditoPageStatusDataLIZJ.getHasBackground()) {
                LJJJJZI(R.id.uje).setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f060226));
            }
            String errorTitle = ditoPageStatusDataLIZJ.getErrorTitle();
            if (errorTitle != null && errorTitle.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t0g)) != null && (textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, R.id.tv_title)) != null) {
                textView4.setText(ditoPageStatusDataLIZJ.getErrorTitle());
            }
            String errorSubTitle = ditoPageStatusDataLIZJ.getErrorSubTitle();
            if (errorSubTitle != null && errorSubTitle.length() > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2 && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t0g)) != null && (textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, R.id.tv_desc)) != null) {
                textView3.setText(ditoPageStatusDataLIZJ.getErrorSubTitle());
            }
            String emptyTitle = ditoPageStatusDataLIZJ.getEmptyTitle();
            if (emptyTitle != null && emptyTitle.length() > 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3 && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t0f)) != null && (textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, R.id.tv_title)) != null) {
                textView2.setText(ditoPageStatusDataLIZJ.getEmptyTitle());
            }
            String emptySubTitle = ditoPageStatusDataLIZJ.getEmptySubTitle();
            if (emptySubTitle != null && emptySubTitle.length() > 0 && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t0f)) != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.tv_desc)) != null) {
                textView.setText(ditoPageStatusDataLIZJ.getEmptySubTitle());
            }
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onCreate() {
        PoiLoadingMode poiLoadingModeLIZ;
        PoiSkinMode poiSkinModeLIZ;
        PoiSkinMode poiSkinModeLIZ2;
        DitoPageStatusData ditoPageStatusDataLIZJ;
        DitoPageStatusData ditoPageStatusDataLIZJ2;
        DitoPageStatusData ditoPageStatusDataLIZJ3;
        super.onCreate();
        LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d28e7, this);
        IPoiViewService iPoiViewService = this.y;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C944903fw model = getModel();
        if (model == null || (ditoPageStatusDataLIZJ3 = model.LIZJ()) == null || (poiLoadingModeLIZ = C2263308n6.LIZ(ditoPageStatusDataLIZJ3.getPoiLoadingMode())) == null) {
            poiLoadingModeLIZ = PoiLoadingMode.FORCE_DOUBLE_BALL;
        }
        C944903fw model2 = getModel();
        if (model2 == null || (ditoPageStatusDataLIZJ2 = model2.LIZJ()) == null || (poiSkinModeLIZ = C2263408n7.LIZ(ditoPageStatusDataLIZJ2.getPoiSkinMode())) == null) {
            poiSkinModeLIZ = PoiSkinMode.AUTO_SKIN;
        }
        this.z = iPoiViewService.LIZIZ(context, poiLoadingModeLIZ, poiSkinModeLIZ);
        ((DmtStatusView) LJJJJZI(R.id.uje)).setBuilder(getDefaultPageStatusViewBuilder());
        C944903fw model3 = getModel();
        if (model3 != null && (ditoPageStatusDataLIZJ = model3.LIZJ()) != null) {
            poiSkinModeLIZ2 = C2263408n7.LIZ(ditoPageStatusDataLIZJ.getPoiSkinMode());
        } else {
            poiSkinModeLIZ2 = null;
        }
        if (poiSkinModeLIZ2 == PoiSkinMode.FORCE_WHITE) {
            ((DmtStatusView) LJJJJZI(R.id.uje)).setForceLightTheme(Boolean.TRUE);
        }
        getDataCenter().LJJLJLI().observe(this, new C945303g0(new ALambdaS888S0100000_4(this, 94)));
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
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) ((LinkedHashMap) this.v).get(Integer.valueOf(R.id.uje));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.uje);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.v.put(Integer.valueOf(R.id.uje), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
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
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.dit.v.DitoDefaultStatusView", "com_bytedance_ies_ugc_aweme_dito_view_DitoDefaultStatusView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DitoDefaultStatusView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.v = new LinkedHashMap();
        this.y = PoiViewServiceImpl.LJFF();
        this.A = -1;
    }
}
