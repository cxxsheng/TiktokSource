package com.ss.android.ugc.aweme.newdetail.component.feed.ugc;

import X.C086W;
import X.C095L;
import X.C0XNL;
import X.C1214150hak;
import X.C1908620zer;
import X.C1909360zg3;
import X.C1909420zg9;
import X.C1910320zhb;
import X.C1IWJ;
import X.C2226408h9;
import X.C946903gG;
import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.drawable.DrawableDslKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.dito.data.DitoNode;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.newdetail.widget.PoiRepeatTextureBgView;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiDetail;
import com.ss.android.ugc.aweme.poi.ugc.PoiUgcUiHelperKt;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.AFLambdaS395S0000000_37;
import kotlin.jvm.internal.ALambdaS3S0101001_37;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class PoiUgcMoreView extends BaseDitoView<C946903gG> {
    public C1909360zg3 A;
    public PoiRepeatTextureBgView B;
    public RelativeLayout C;
    public Map<Integer, View> v;
    public PoiBundle w;
    public PoiDetail x;
    public C1909420zg9 y;
    public C2226408h9 z;

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void LJJJJI() {
        Object rawData;
        Object rawData2;
        Object layoutParams;
        Typeface typeface;
        TextView textView;
        String strLIZ;
        C086W c086wLIZJ;
        C086W c086wLIZJ2;
        String strLIZ2;
        super.LJJJJI();
        C946903gG model = getModel();
        boolean z = false;
        if (model != null && (c086wLIZJ2 = model.LIZJ()) != null && (strLIZ2 = c086wLIZJ2.LIZ()) != null && strLIZ2.length() > 0) {
            z = true;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = null;
        if (z) {
            TextView textView2 = (TextView) LJJJJZI(R.id.rk8);
            if (textView2 != null) {
                C946903gG model2 = getModel();
                if (model2 != null && (c086wLIZJ = model2.LIZJ()) != null) {
                    strLIZ = c086wLIZJ.LIZ();
                } else {
                    strLIZ = null;
                }
                textView2.setText(strLIZ);
            }
            C2226408h9 c2226408h9 = this.z;
            if (c2226408h9 != null && (typeface = c2226408h9.LJI) != null && (textView = (TextView) LJJJJZI(R.id.rk8)) != null) {
                textView.setTypeface(typeface);
            }
        }
        if (PoiUgcUiHelperKt.LJFF(this.z)) {
            ArrayList arrayList = new ArrayList();
            C1910320zhb c1910320zhb = (C1910320zhb) ((LinkedHashMap) getDitoViewModel().q).get("body");
            if (c1910320zhb != null) {
                C1910320zhb.LJI(arrayList, AFLambdaS395S0000000_37.get$arr$(77), c1910320zhb);
            }
            if (arrayList.size() >= 2) {
                DitoNode ditoNode = ((C1910320zhb) arrayList.get(arrayList.size() - 1)).LIZ;
                if (ditoNode != null) {
                    rawData = ditoNode.getRawData();
                } else {
                    rawData = null;
                }
                if (rawData instanceof C086W) {
                    DitoNode ditoNode2 = ((C1910320zhb) arrayList.get(arrayList.size() - 2)).LIZ;
                    if (ditoNode2 != null) {
                        rawData2 = ditoNode2.getRawData();
                    } else {
                        rawData2 = null;
                    }
                    if (rawData2 instanceof C1908620zer) {
                        RelativeLayout relativeLayout = this.C;
                        if (relativeLayout != null) {
                            layoutParams = relativeLayout.getLayoutParams();
                        } else {
                            layoutParams = null;
                        }
                        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                            marginLayoutParams.topMargin = DimensUtilKt.LIZ(12);
                        }
                        RelativeLayout relativeLayout2 = this.C;
                        if (relativeLayout2 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayout2, marginLayoutParams);
                        }
                    }
                }
            }
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onCreate() throws Throwable {
        PoiBundle poiBundle;
        PoiDetail poiDetail;
        C1909420zg9 c1909420zg9;
        C2226408h9 c2226408h9;
        C1909360zg3 c1909360zg3;
        C1IWJ c1iwj;
        RelativeLayout relativeLayout;
        ViewGroup.LayoutParams layoutParams;
        super.onCreate();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d294b, this, false);
        this.B = (PoiRepeatTextureBgView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._0fc_res_0x7f0aac3c);
        this.C = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.container);
        C1910320zhb c1910320zhb = (C1910320zhb) ((LinkedHashMap) getDitoViewModel().q).get("poi_detail_coi_double_loop");
        ViewGroup.LayoutParams layoutParams2 = null;
        if ((c1910320zhb == null || c1910320zhb.LIZ == null) && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setBackground(DrawableDslKt.shapeDrawable(new ALambdaS3S0101001_37(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060226), this, C095L.LIZJ(this.y), 2)));
        }
        addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        Object obj = getDitoViewModel().z.get("poi_bundle");
        if (obj instanceof PoiBundle) {
            poiBundle = (PoiBundle) obj;
        } else {
            poiBundle = null;
        }
        this.w = poiBundle;
        Object obj2 = getDitoViewModel().z.get("poi_detail");
        if (obj2 instanceof PoiDetail) {
            poiDetail = (PoiDetail) obj2;
        } else {
            poiDetail = null;
        }
        this.x = poiDetail;
        Object obj3 = getDitoViewModel().z.get("card_style");
        if (obj3 instanceof C1909420zg9) {
            c1909420zg9 = (C1909420zg9) obj3;
        } else {
            c1909420zg9 = null;
        }
        this.y = c1909420zg9;
        Object obj4 = getDitoViewModel().z.get("skin_style");
        if (obj4 instanceof C2226408h9) {
            c2226408h9 = (C2226408h9) obj4;
        } else {
            c2226408h9 = null;
        }
        this.z = c2226408h9;
        if (!getDitoViewModel().z.contains("poi_ugc_sub_score_opt_experiment")) {
            C1909360zg3 c1909360zg32 = new C1909360zg3();
            this.A = c1909360zg32;
            c1909360zg32.LIZLLL((C1910320zhb) ((LinkedHashMap) getDitoViewModel().q).get("ugc_feeds"));
            ConcurrentHashMap<String, Object> concurrentHashMap = getDitoViewModel().z;
            C1909360zg3 c1909360zg33 = this.A;
            Intrinsics.checkNotNull(c1909360zg33);
            concurrentHashMap.put("poi_ugc_sub_score_opt_experiment", c1909360zg33);
        } else {
            Object obj5 = getDitoViewModel().z.get("poi_ugc_sub_score_opt_experiment");
            if (obj5 instanceof C1909360zg3) {
                c1909360zg3 = (C1909360zg3) obj5;
            } else {
                c1909360zg3 = null;
            }
            this.A = c1909360zg3;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.newdetail.component.feed.ugc.PoiUgcMoreView.onCreate.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, AnonymousClass1.class.getName());
                    LIZ(this, view);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:103:0x01c5  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public static void LIZ(com.ss.android.ugc.aweme.newdetail.component.feed.ugc.PoiUgcMoreView.AnonymousClass1 r16, android.view.View r17) {
                /*
                    Method dump skipped, instructions count: 897
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.newdetail.component.feed.ugc.PoiUgcMoreView.AnonymousClass1.LIZ(com.ss.android.ugc.aweme.newdetail.component.feed.ugc.PoiUgcMoreView$onCreate$1, android.view.View):void");
            }
        });
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        PoiRepeatTextureBgView poiRepeatTextureBgView = this.B;
        Intrinsics.checkNotNull(poiRepeatTextureBgView, "null cannot be cast to non-null type com.ss.android.ugc.aweme.newdetail.widget.PoiRepeatTextureBgView");
        PoiUgcUiHelperKt.LJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, poiRepeatTextureBgView, this.z);
        if (PoiUgcUiHelperKt.LJFF(this.z)) {
            C1214150hak.LJI(this.C, DimensUtilKt.LIZ(16));
            C1214150hak.LJII(this.C, DimensUtilKt.LIZ(16));
            C1214150hak.LJFF(this.C, DimensUtilKt.LIZ(16));
            RelativeLayout relativeLayout2 = this.C;
            if (relativeLayout2 != null) {
                layoutParams = relativeLayout2.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.height = DimensUtilKt.LIZ(45);
                }
            } else {
                layoutParams = null;
            }
            RelativeLayout relativeLayout3 = this.C;
            if (relativeLayout3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayout3, layoutParams);
            }
        }
        C2226408h9 c2226408h92 = this.z;
        if (c2226408h92 != null && (c1iwj = c2226408h92.LIZJ) != null && Integer.valueOf(c1iwj.LIZLLL()) != null && (relativeLayout = this.C) != null) {
            relativeLayout.setBackground(DrawableDslKt.shapeDrawable(new ALambdaS921S0100000_37(this, 407)));
        }
        C1909360zg3 c1909360zg34 = this.A;
        if (c1909360zg34 != null && c1909360zg34.LIZJ() && !PoiUgcUiHelperKt.LJFF(this.z)) {
            C1214150hak.LJI(this.C, DimensUtilKt.LIZ(16));
            C1214150hak.LJII(this.C, DimensUtilKt.LIZ(16));
            C1214150hak.LJFF(this.C, DimensUtilKt.LIZ(16));
            RelativeLayout relativeLayout4 = this.C;
            if (relativeLayout4 != null && (layoutParams2 = relativeLayout4.getLayoutParams()) != null) {
                layoutParams2.height = DimensUtilKt.LIZ(40);
            }
            RelativeLayout relativeLayout5 = this.C;
            if (relativeLayout5 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayout5, layoutParams2);
            }
            RelativeLayout relativeLayout6 = this.C;
            if (relativeLayout6 != null) {
                relativeLayout6.setBackground(DrawableDslKt.shapeDrawable(new ALambdaS921S0100000_37(this, 408)));
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setBackground(DrawableDslKt.shapeDrawable(new ALambdaS921S0100000_37(this, 410)));
        }
    }

    public final View LJJJJZI(int i) {
        if (this.v == null) {
            this.v = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) ((LinkedHashMap) this.v).get(Integer.valueOf(R.id.rk8));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.rk8);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.v.put(Integer.valueOf(R.id.rk8), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.com3.f.u.poi187", "com_ss_android_ugc_aweme_newdetail_component_feed_ugc_PoiUgcMoreView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiUgcMoreView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.v = new LinkedHashMap();
    }
}
