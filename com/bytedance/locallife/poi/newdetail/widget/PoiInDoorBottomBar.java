package com.bytedance.locallife.poi.newdetail.widget;

import X.C09FK;
import X.C0XNL;
import X.C1015280cPz;
import X.C1906080zal;
import X.C1909230zfq;
import X.C1IWK;
import X.C1IWL;
import X.C2226608hB;
import X.C677520Qb5;
import X.C835750Wji;
import X.RunnableC1908230zeE;
import Y.ACListenerS49S0200000_37;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.model.poi.resp.PoiDetail;
import com.bytedance.locallife.model.poi.resp.PoiStruct;
import com.bytedance.locallife.model.poi.resp.PoiUgcBottomBarIconStruct;
import com.bytedance.locallife.model.poi.resp.PoiUgcBottomBarStruct;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiImageUrlModel;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS136S0101000_37;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes32.dex */
public final class PoiInDoorBottomBar extends FrameLayout {
    public PoiUgcBottomBarStruct a;
    public PoiStruct b;
    public PoiBundle c;
    public PoiDetail d;
    public final String e;
    public boolean f;
    public final View g;
    public final LinearLayout h;
    public final SimpleDraweeView i;
    public final DuxTextView j;
    public boolean k;
    public final TransmitHandler l;

    /* renamed from: m, reason: collision with root package name */
    public final RunnableC1908230zeE f8046m;

    private final View getLineView() {
        View view = new View(getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new FrameLayout.LayoutParams(C1906080zal.LIZIZ(Double.valueOf(0.5d)), C1906080zal.LIZIZ(28)));
        view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.__res_0x7f06022e));
        return view;
    }

    public final void LIZ() {
        ViewPropertyAnimator viewPropertyAnimatorTranslationY;
        ViewPropertyAnimator duration;
        if (this.k) {
            return;
        }
        this.k = true;
        QmiHandler.removeCallbacks2(this.l, this.f8046m);
        setVisibility(0);
        ViewPropertyAnimator viewPropertyAnimatorAnimate = animate();
        if (viewPropertyAnimatorAnimate != null && (viewPropertyAnimatorTranslationY = viewPropertyAnimatorAnimate.translationY(0.0f)) != null && (duration = viewPropertyAnimatorTranslationY.setDuration(300L)) != null) {
            duration.start();
        }
    }

    public final void LIZJ(String str) {
        String str2;
        String str3;
        C1909230zfq c1909230zfq = new C1909230zfq();
        c1909230zfq.LJ("enter_from", "poi_page");
        PoiBundle poiBundle = this.c;
        String str4 = null;
        if (poiBundle == null || (str2 = poiBundle.sessionId) == null) {
            str2 = "";
        }
        c1909230zfq.LJ("poi_enter_id", str2);
        PoiBundle poiBundle2 = this.c;
        if (poiBundle2 != null) {
            str3 = poiBundle2.poiId;
        } else {
            str3 = null;
        }
        c1909230zfq.LJ("poi_id", str3);
        PoiBundle poiBundle3 = this.c;
        if (poiBundle3 != null) {
            str4 = poiBundle3.backendType;
        }
        c1909230zfq.LJ("poi_backend_type", str4);
        Map<String, String> map = c1909230zfq.LIZ;
        Intrinsics.checkNotNullExpressionValue(map, "newBuilder()\n           …               .builder()");
        C1015280cPz.LIZJ(str, map);
    }

    public final void LIZLLL(String str) {
        String str2;
        C1909230zfq c1909230zfq = new C1909230zfq();
        c1909230zfq.LJ("enter_from", "poi_page");
        c1909230zfq.LJ("entrance_name", "at_poi_button");
        c1909230zfq.LIZ(7, "source_type");
        c1909230zfq.LJ("creation_id", this.e);
        if (this.f) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        c1909230zfq.LJ("if_ratable", str2);
        Map<String, String> map = c1909230zfq.LIZ;
        Intrinsics.checkNotNullExpressionValue(map, "newBuilder()\n           …               .builder()");
        C1015280cPz.LIZJ(str, map);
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
                CatcherTrace.reportThrowable(e, "c.b.lo.p.new1.w.PoiInDoorBottomBar", "com_bytedance_locallife_poi_newdetail_widget_PoiInDoorBottomBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0zeE] */
    public PoiInDoorBottomBar(Context context) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = HostServiceUtilsKt.LJJJJL().LIZ();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PoiInDoorBottomBar_<init>_mHandler");
        this.l = transmitHandler;
        this.f8046m = new Runnable() { // from class: X.0zeE
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.setVisibility(8);
            }
        };
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2d3b, this, true);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setVisibility(0);
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.container);
        this.h = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.t3r);
        this.i = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.t3q);
        this.j = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.t3s);
    }

    public final void LIZIZ(PoiUgcBottomBarStruct bottomBarStruct, PoiStruct poiStruct, PoiBundle poiBundle, PoiDetail poiDetail, C2226608hB c2226608hB) {
        String strLJFF;
        String strLIZ;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        String str;
        String str2;
        List<String> urlList;
        List<String> urlList2;
        String strLIZ2;
        C1IWL c1iwl;
        C1IWL c1iwl2;
        String strLJFF2;
        C1IWK c1iwk;
        C1IWK c1iwk2;
        Intrinsics.checkNotNullParameter(bottomBarStruct, "bottomBarStruct");
        this.a = bottomBarStruct;
        this.b = poiStruct;
        this.c = poiBundle;
        this.d = poiDetail;
        this.f = bottomBarStruct.getHasUserRated();
        DuxTextView duxTextView = this.j;
        if (duxTextView != null) {
            duxTextView.setText(bottomBarStruct.getTitle());
        }
        if (c2226608hB != null && (c1iwk2 = c2226608hB.LIZJ) != null) {
            strLJFF = c1iwk2.LJFF();
        } else {
            strLJFF = null;
        }
        if (!TextUtils.isEmpty(strLJFF)) {
            DuxTextView duxTextView2 = this.j;
            if (duxTextView2 != null) {
                if (c2226608hB != null && (c1iwk = c2226608hB.LIZJ) != null) {
                    strLJFF2 = c1iwk.LJFF();
                } else {
                    strLJFF2 = null;
                }
                duxTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLJFF2));
            }
        } else {
            DuxTextView duxTextView3 = this.j;
            if (duxTextView3 != null) {
                duxTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f06023a));
            }
        }
        DuxTextView duxTextView4 = this.j;
        if (duxTextView4 != null) {
            C09FK.LIZ(duxTextView4, 13.0f);
        }
        if (c2226608hB != null && (c1iwl2 = c2226608hB.LIZLLL) != null) {
            strLIZ = c1iwl2.LIZ();
        } else {
            strLIZ = null;
        }
        if (!TextUtils.isEmpty(strLIZ)) {
            if (c2226608hB != null && (c1iwl = c2226608hB.LIZLLL) != null) {
                strLIZ2 = c1iwl.LIZ();
            } else {
                strLIZ2 = null;
            }
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLIZ2);
        } else {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57FE2C55");
        }
        View view = this.g;
        if (view != null) {
            view.setBackground(C835750Wji.LIZ(new ALambdaS136S0101000_37(this, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, 2)));
        }
        View view2 = this.g;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new View.OnClickListener() { // from class: X.04fX
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    ViewEventTracker.onViewClick(view3);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view3);
                    } else {
                        OperateMonitor.onClick(view3, ViewOnClickListenerC1197204fX.class.getName());
                        LIZ(this, view3);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1197204fX viewOnClickListenerC1197204fX, View view3) {
                    String simpleName;
                    viewOnClickListenerC1197204fX.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ3 = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1197204fX.toString());
                            sb.append(',');
                            if (view3 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view3.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ3);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.lo.p.new1.w.PoiInDoorBottomBar$bind$2", "com_bytedance_locallife_poi_newdetail_widget_PoiInDoorBottomBar$bind$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        SimpleDraweeView simpleDraweeView = this.i;
        PoiImageUrlModel backgroundImageUrl = bottomBarStruct.getBackgroundImageUrl();
        if (backgroundImageUrl != null && (urlList2 = backgroundImageUrl.getUrlList()) != null) {
            str = urlList2.get(0);
        } else {
            str = null;
        }
        C677520Qb5.LIZIZ(simpleDraweeView, str, -1, -1);
        LinearLayout linearLayout = this.h;
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout);
        }
        List<PoiUgcBottomBarIconStruct> iconList = bottomBarStruct.getIconList();
        if (iconList == null) {
            iconList = new ArrayList<>();
        }
        View lineView = null;
        for (PoiUgcBottomBarIconStruct poiUgcBottomBarIconStruct : iconList) {
            if (poiUgcBottomBarIconStruct != null) {
                LinearLayout linearLayout2 = this.h;
                if (linearLayout2 != null) {
                    int type = poiUgcBottomBarIconStruct.getType();
                    if (type != 1) {
                        if (type != 2) {
                            if (type == 3) {
                                LIZJ("show_upload_image_button");
                            }
                        } else {
                            LIZJ("show_shoot_button");
                        }
                    } else {
                        LIZJ("show_rate_button");
                        LIZLLL("show_to_comment_entrance");
                    }
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "context");
                    DuxTextView duxTextView5 = new DuxTextView(context, null, 0);
                    duxTextView5.setTextSize(12.0f);
                    duxTextView5.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxTextView5.getContext(), R.color.__res_0x7f060245));
                    duxTextView5.setText(poiUgcBottomBarIconStruct.getText());
                    duxTextView5.setGravity(17);
                    duxTextView5.setPadding(0, C1906080zal.LIZIZ(2), 0, 0);
                    C09FK.LIZ(duxTextView5, 12.0f);
                    SimpleDraweeView simpleDraweeView2 = new SimpleDraweeView(getContext());
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(simpleDraweeView2, new LinearLayout.LayoutParams(C1906080zal.LIZIZ(24), C1906080zal.LIZIZ(24)));
                    PoiImageUrlModel iconImageUrl = poiUgcBottomBarIconStruct.getIconImageUrl();
                    if (iconImageUrl != null && (urlList = iconImageUrl.getUrlList()) != null) {
                        str2 = urlList.get(0);
                    } else {
                        str2 = null;
                    }
                    C677520Qb5.LIZIZ(simpleDraweeView2, str2, -1, -1);
                    LinearLayout linearLayout3 = new LinearLayout(getContext());
                    linearLayout3.setOrientation(1);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -1);
                    layoutParams.weight = 1.0f;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout3, layoutParams);
                    linearLayout3.setGravity(17);
                    linearLayout3.addView(simpleDraweeView2);
                    linearLayout3.addView(duxTextView5);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout3, new ACListenerS49S0200000_37(this, poiUgcBottomBarIconStruct, 1));
                    linearLayout2.addView(linearLayout3);
                }
                lineView = getLineView();
                LinearLayout linearLayout4 = this.h;
                if (linearLayout4 != null) {
                    linearLayout4.addView(lineView);
                }
            }
        }
        LinearLayout linearLayout5 = this.h;
        if (linearLayout5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(linearLayout5, lineView);
        }
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0zeH
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.setTranslationY(r1.getHeight());
                this.a.setVisibility(0);
                this.a.LIZ();
            }
        });
    }
}
