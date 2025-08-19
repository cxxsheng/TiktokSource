package com.ss.android.ugc.aweme.poi.ui.detail.component;

import X.C0XNL;
import X.C1002310c54;
import X.C1111404Gf;
import X.C167H;
import X.C1IWJ;
import X.C1IWM;
import X.C2226408h9;
import X.RunnableC1908240zeF;
import Y.ACListenerS49S0200000_37;
import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.commerce.base.drawable.DrawableDslKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiDetail;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.model.PoiUgcBottomBarIconStruct;
import com.ss.android.ugc.aweme.poi.model.PoiUgcBottomBarStruct;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS112S0101000_7;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes32.dex */
public final class PoiInDoorBottomBar extends FrameLayout {
    public Map<Integer, View> a;
    public PoiUgcBottomBarStruct b;
    public PoiStruct c;
    public PoiBundle d;
    public PoiDetail e;
    public final String f;
    public boolean g;
    public final View h;
    public boolean i;
    public final TransmitHandler j;
    public final RunnableC1908240zeF k;

    public final Handler getMHandler() {
        return this.j;
    }

    public final Runnable getRunnable() {
        return this.k;
    }

    public final boolean getStateOpen() {
        return this.i;
    }

    private final View getLineView() {
        View view = new View(getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new FrameLayout.LayoutParams(DimensUtilKt.getDp(Double.valueOf(0.5d)), DimensUtilKt.getDp(28)));
        view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.__res_0x7f06022e));
        return view;
    }

    public final void LIZIZ() {
        ViewPropertyAnimator viewPropertyAnimatorTranslationY;
        ViewPropertyAnimator duration;
        if (this.i) {
            return;
        }
        this.i = true;
        QmiHandler.removeCallbacks2(this.j, this.k);
        setVisibility(0);
        ViewPropertyAnimator viewPropertyAnimatorAnimate = animate();
        if (viewPropertyAnimatorAnimate != null && (viewPropertyAnimatorTranslationY = viewPropertyAnimatorAnimate.translationY(0.0f)) != null && (duration = viewPropertyAnimatorTranslationY.setDuration(300L)) != null) {
            duration.start();
        }
    }

    public final void setStateOpen(boolean z) {
        this.i = z;
    }

    public final View LIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void LIZLLL(String str) {
        String str2;
        String str3;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "poi_page");
        PoiBundle poiBundle = this.d;
        if (poiBundle == null || (str2 = poiBundle.sessionId) == null) {
            str2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("poi_enter_id", str2);
        PoiBundle poiBundle2 = this.d;
        String str4 = null;
        if (poiBundle2 != null) {
            str3 = poiBundle2.poiId;
        } else {
            str3 = null;
        }
        eventMapBuilderNewBuilder.appendParam("poi_id", str3);
        PoiBundle poiBundle3 = this.d;
        if (poiBundle3 != null) {
            str4 = poiBundle3.backendType;
        }
        eventMapBuilderNewBuilder.appendParam("poi_backend_type", str4);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ(str, mapBuilder);
    }

    public final void LJ(String str) {
        String str2;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "poi_page");
        eventMapBuilderNewBuilder.appendParam("entrance_name", "at_poi_button");
        eventMapBuilderNewBuilder.appendParam("source_type", 7);
        eventMapBuilderNewBuilder.appendParam("creation_id", this.f);
        if (this.g) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("if_ratable", str2);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ(str, mapBuilder);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ui.de.com3.PoiInDoorBottomBar", "com_ss_android_ugc_aweme_poi_ui_detail_component_PoiInDoorBottomBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0zeF] */
    public PoiInDoorBottomBar(Context context) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        this.f = C167H.LIZJ();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PoiInDoorBottomBar_<init>_mHandler");
        this.j = transmitHandler;
        this.k = new Runnable() { // from class: X.0zeF
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.setVisibility(8);
            }
        };
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2961, this, true);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setVisibility(0);
        this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.container);
    }

    public final void LIZJ(PoiUgcBottomBarStruct bottomBarStruct, PoiStruct poiStruct, PoiBundle poiBundle, PoiDetail poiDetail, C2226408h9 c2226408h9) {
        String strLJI;
        String strLJIIIZ;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        String strLJIIIZ2;
        C1IWM c1iwm;
        C1IWM c1iwm2;
        String strLJI2;
        C1IWJ c1iwj;
        C1IWJ c1iwj2;
        Intrinsics.checkNotNullParameter(bottomBarStruct, "bottomBarStruct");
        this.b = bottomBarStruct;
        this.c = poiStruct;
        this.d = poiBundle;
        this.e = poiDetail;
        this.g = bottomBarStruct.getHasUserRated();
        ((TextView) LIZ(R.id.t3s)).setText(bottomBarStruct.getTitle());
        View lineView = null;
        if (c2226408h9 != null && (c1iwj2 = c2226408h9.LIZJ) != null) {
            strLJI = c1iwj2.LJI();
        } else {
            strLJI = null;
        }
        if (!TextUtils.isEmpty(strLJI)) {
            TextView textView = (TextView) LIZ(R.id.t3s);
            if (c2226408h9 != null && (c1iwj = c2226408h9.LIZJ) != null) {
                strLJI2 = c1iwj.LJI();
            } else {
                strLJI2 = null;
            }
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLJI2));
        } else {
            ((TextView) LIZ(R.id.t3s)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f06023a));
        }
        C1111404Gf.LIZ((TextView) LIZ(R.id.t3s), 13.0f);
        if (c2226408h9 != null && (c1iwm2 = c2226408h9.LIZLLL) != null) {
            strLJIIIZ = c1iwm2.LJIIIZ();
        } else {
            strLJIIIZ = null;
        }
        if (!TextUtils.isEmpty(strLJIIIZ)) {
            if (c2226408h9 != null && (c1iwm = c2226408h9.LIZLLL) != null) {
                strLJIIIZ2 = c1iwm.LJIIIZ();
            } else {
                strLJIIIZ2 = null;
            }
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLJIIIZ2);
        } else {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57FE2C55");
        }
        View view = this.h;
        if (view != null) {
            view.setBackground(DrawableDslKt.shapeDrawable(new ALambdaS112S0101000_7(this, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, 17)));
        }
        View view2 = this.h;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new View.OnClickListener() { // from class: X.04hi
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    ViewEventTracker.onViewClick(view3);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view3);
                    } else {
                        OperateMonitor.onClick(view3, ViewOnClickListenerC1210704hi.class.getName());
                        LIZ(this, view3);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1210704hi viewOnClickListenerC1210704hi, View view3) {
                    String simpleName;
                    viewOnClickListenerC1210704hi.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1210704hi.toString());
                            sb.append(',');
                            if (view3 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view3.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ui.de.com3.PoiInDoorBottomBar$bind$2", "com_ss_android_ugc_aweme_poi_ui_detail_component_PoiInDoorBottomBar$bind$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        FrescoHelper.LJIIJJI(bottomBarStruct.getBackgroundImageUrl(), (RemoteImageView) LIZ(R.id.t3q));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((ViewGroup) LIZ(R.id.t3r));
        List<PoiUgcBottomBarIconStruct> iconList = bottomBarStruct.getIconList();
        if (iconList == null) {
            iconList = new ArrayList<>();
        }
        for (PoiUgcBottomBarIconStruct poiUgcBottomBarIconStruct : iconList) {
            if (poiUgcBottomBarIconStruct != null) {
                ViewGroup viewGroup = (ViewGroup) LIZ(R.id.t3r);
                int type = poiUgcBottomBarIconStruct.getType();
                if (type != 1) {
                    if (type != 2) {
                        if (type == 3) {
                            LIZLLL("show_upload_image_button");
                        }
                    } else {
                        LIZLLL("show_shoot_button");
                    }
                } else {
                    LIZLLL("show_rate_button");
                    LJ("show_to_comment_entrance");
                }
                DmtTextView dmtTextView = new DmtTextView(getContext());
                dmtTextView.setTextSize(12.0f);
                dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView.getContext(), R.color.__res_0x7f060245));
                dmtTextView.setText(poiUgcBottomBarIconStruct.getText());
                dmtTextView.setGravity(17);
                dmtTextView.setPadding(0, DimensUtilKt.getDp(2), 0, 0);
                C1111404Gf.LIZ(dmtTextView, 12.0f);
                RemoteImageView remoteImageView = new RemoteImageView(getContext());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(remoteImageView, new LinearLayout.LayoutParams(DimensUtilKt.getDp(24), DimensUtilKt.getDp(24)));
                FrescoHelper.LJIIJJI(poiUgcBottomBarIconStruct.getIconImageUrl(), remoteImageView);
                LinearLayout linearLayout = new LinearLayout(getContext());
                linearLayout.setOrientation(1);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -1);
                layoutParams.weight = 1.0f;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams);
                linearLayout.setGravity(17);
                linearLayout.addView(remoteImageView);
                linearLayout.addView(dmtTextView);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS49S0200000_37(this, poiUgcBottomBarIconStruct, 7));
                viewGroup.addView(linearLayout);
                lineView = getLineView();
                ((ViewGroup) LIZ(R.id.t3r)).addView(lineView);
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) LIZ(R.id.t3r), lineView);
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0zeG
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.setTranslationY(r1.getHeight());
                this.a.setVisibility(0);
                this.a.LIZIZ();
            }
        });
    }
}
