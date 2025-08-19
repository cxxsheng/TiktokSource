package com.ss.android.ugc.aweme.newdetail.component;

import X.C0XNL;
import X.C1002310c54;
import X.C1299540joT;
import X.C1910320zhb;
import X.C1917470zt8;
import X.C2263108n4;
import X.C2263308n6;
import X.C2263408n7;
import X.C2320308wI;
import X.C943903fm;
import X.C944603ft;
import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.poi.ui.PoiLoadingMode;
import com.ss.android.ugc.aweme.poi.ui.PoiSkinMode;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class PoiDetailStatusView extends BaseDitoView<C943903fm> {
    public Map<Integer, View> v;
    public View w;
    public View x;
    public C2263108n4 y;

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void LJJJJI() {
        super.LJJJJI();
        setVisibility(8);
        Pair<String, Integer> value = getDataCenter().LJZ().getValue();
        if (value != null) {
            LJJJLIIL(value.getSecond().intValue(), value.getFirst());
        }
    }

    private final DmtStatusView.Builder getDefaultPageStatusViewBuilder() {
        final Context context = getContext();
        LinearLayout linearLayout = new LinearLayout(context) { // from class: X.041b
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.com3.PoiDetailStatusView$getDefaultPageStatusViewBuilder$errorViewContainer$1", "com_ss_android_ugc_aweme_newdetail_component_PoiDetailStatusView$getDefaultPageStatusViewBuilder$errorViewContainer$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            @Override // android.view.View
            public final void onVisibilityChanged(View changedView, int i) {
                View view;
                Intrinsics.checkNotNullParameter(changedView, "changedView");
                super.onVisibilityChanged(changedView, i);
                if (i == 0 && (view = this.a.w) != null) {
                    view.setVisibility(i);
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
        viewStub.setOnInflateListener(new ViewStub.OnInflateListener() { // from class: X.08Qp
            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub2, View view) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x73), new ACListenerS42S0100000_4(this.LIZ, 444));
            }
        });
        this.w = viewStub;
        linearLayout.addView(viewStub);
        final Context context2 = getContext();
        LinearLayout linearLayout2 = new LinearLayout(context2) { // from class: X.041a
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.com3.PoiDetailStatusView$getDefaultPageStatusViewBuilder$emptyViewContainer$1", "com_ss_android_ugc_aweme_newdetail_component_PoiDetailStatusView$getDefaultPageStatusViewBuilder$emptyViewContainer$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            @Override // android.view.View
            public final void onVisibilityChanged(View changedView, int i) {
                View view;
                Intrinsics.checkNotNullParameter(changedView, "changedView");
                super.onVisibilityChanged(changedView, i);
                if (i == 0 && (view = this.a.x) != null) {
                    view.setVisibility(i);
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
        viewStub2.setOnInflateListener(new ViewStub.OnInflateListener() { // from class: X.08Qq
            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub3, View view) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x73), new ACListenerS42S0100000_4(this.LIZ, 445));
            }
        });
        this.x = viewStub2;
        linearLayout2.addView(viewStub2);
        DmtStatusView.Builder builder = new DmtStatusView.Builder(getContext());
        builder.LJIIIZ(this.y);
        builder.setEmptyView(linearLayout2);
        builder.setErrorView(linearLayout);
        return builder;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onCreate() {
        C1299540joT c1299540joT;
        PoiLoadingMode poiLoadingModeLIZ;
        PoiSkinMode poiSkinModeLIZ;
        PoiDetailPageSwitchData poiDetailPageSwitchDataLIZJ;
        PoiDetailPageSwitchData poiDetailPageSwitchDataLIZJ2;
        String str;
        Object objCreateFailure;
        super.onCreate();
        C2320308wI.LIZIZ(this);
        Object obj = getDitoViewModel().z.get("inflater_manager");
        if (obj instanceof C1299540joT) {
            c1299540joT = (C1299540joT) obj;
        } else {
            c1299540joT = null;
        }
        if (c1299540joT == null) {
            LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d28a7, this);
        } else {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            addView(c1299540joT.LIZ(context, R.layout.__res_0x7f0d28a7, this));
        }
        Object obj2 = getDitoViewModel().z.get("poi_detail_status_view_bg_color");
        if ((obj2 instanceof String) && (str = (String) obj2) != null) {
            try {
                setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.new1.com3.poi232", "oc", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
        }
        View viewLJJJJZI = LJJJJZI(R.id.y1o);
        ViewGroup.LayoutParams layoutParams = LJJJJZI(R.id.y1o).getLayoutParams();
        layoutParams.height = UIUtils.getScreenHeight(getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLJJJJZI, layoutParams);
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        C943903fm model = getModel();
        if (model == null || (poiDetailPageSwitchDataLIZJ2 = model.LIZJ()) == null || (poiLoadingModeLIZ = C2263308n6.LIZ(poiDetailPageSwitchDataLIZJ2.getPoiLoadingMode())) == null) {
            poiLoadingModeLIZ = PoiLoadingMode.FORCE_DOUBLE_BALL;
        }
        C943903fm model2 = getModel();
        if (model2 == null || (poiDetailPageSwitchDataLIZJ = model2.LIZJ()) == null || (poiSkinModeLIZ = C2263408n7.LIZ(poiDetailPageSwitchDataLIZJ.getPoiSkinMode())) == null) {
            poiSkinModeLIZ = PoiSkinMode.AUTO_SKIN;
        }
        this.y = new C2263108n4(context2, poiLoadingModeLIZ, poiSkinModeLIZ);
        ((DmtStatusView) LJJJJZI(R.id.uje)).setBuilder(getDefaultPageStatusViewBuilder());
        ((DmtStatusView) LJJJJZI(R.id.uje)).setForceLightTheme(Boolean.TRUE);
        getDataCenter().LJZ().observe(this, new C944603ft(new ALambdaS885S0100000_1(this, 228)));
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void LJJJJL(int i) {
        C2263108n4 c2263108n4;
        super.LJJJJL(i);
        Pair<String, Integer> value = getDataCenter().LJZ().getValue();
        if (value != null && value.getSecond().intValue() == 0 && (c2263108n4 = this.y) != null && c2263108n4.LIZJ() && getVisibility() == 0) {
            C1002310c54.LIZJ("life_slogan_show", C1917470zt8.LIZJ(getDitoViewModel()));
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.com3.poi232", "com_ss_android_ugc_aweme_newdetail_component_PoiDetailStatusView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJJJLIIL(int i, String str) {
        String str2;
        C1910320zhb c1910320zhb;
        if (str != null) {
            C943903fm model = getModel();
            if (model != null && (c1910320zhb = model.LIZIZ) != null) {
                str2 = c1910320zhb.LIZIZ;
            } else {
                str2 = null;
            }
            if (!Intrinsics.areEqual(str, str2)) {
                return;
            }
        }
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        setVisibility(0);
                        ((DmtStatusView) LJJJJZI(R.id.uje)).showEmpty();
                        return;
                    }
                    return;
                }
                setVisibility(0);
                ((DmtStatusView) LJJJJZI(R.id.uje)).showError();
                return;
            }
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = UIUtils.getScreenHeight(getContext());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
            }
            ((DmtStatusView) LJJJJZI(R.id.uje)).reset();
            setVisibility(8);
            return;
        }
        setVisibility(0);
        ((DmtStatusView) LJJJJZI(R.id.uje)).showLoading();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiDetailStatusView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.v = new LinkedHashMap();
    }
}
