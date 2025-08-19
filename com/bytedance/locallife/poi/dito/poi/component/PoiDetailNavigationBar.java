package com.bytedance.locallife.poi.dito.poi.component;

import X.AnonymousClass1640;
import X.C096Q;
import X.C0WZ5;
import X.C0XNL;
import X.C1015280cPz;
import X.C1015820cQr;
import X.C1345910l1G;
import X.C160N;
import X.C1907050zcK;
import X.C1908980zfR;
import X.C1909230zfq;
import X.C1909310zfy;
import X.C1918330zuW;
import X.C20744315zi;
import X.C207542163d;
import X.C207548163j;
import X.C207549163k;
import X.C207611165u;
import X.C412020Fyv;
import X.C412030Fyw;
import X.C434101fk;
import X.C785450Ukm;
import X.C835750Wji;
import X.C960390azS;
import X.InterfaceC1507250pDU;
import X.InterfaceC1915310zpe;
import X.InterfaceC20744215zh;
import X.InterfaceC207658167p;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.popover.PopoverHelper;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.biz.mob.EventType;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.locallife.model.poi.resp.PoiDetail;
import com.bytedance.locallife.poi.newdetail.widget.lynx.PoiSimpleLynxView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import defpackage.v2;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS0S0201001_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class PoiDetailNavigationBar extends BaseDitoView<C1908980zfR> {
    public Boolean A;
    public Boolean B;
    public Boolean C;
    public DuxPopover D;
    public String E;
    public final int F;
    public PoiDetail G;
    public PoiBundle H;
    public boolean H0;
    public String I;

    /* renamed from: J, reason: collision with root package name */
    public View f8037J;
    public View K;
    public View L;
    public LinearLayout M;
    public AppCompatImageView N;

    /* renamed from: O, reason: collision with root package name */
    public PoiSimpleLynxView f8038O;
    public FrameLayout P;
    public int Q;
    public boolean R;
    public boolean S;
    public String T;
    public boolean U;
    public boolean V;
    public int W;
    public boolean v;
    public int w;
    public int x;
    public int y;
    public final int z;

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void onDestroy() {
        super.onDestroy();
        if (this.S && !TextUtils.isEmpty(this.T)) {
            InterfaceC1507250pDU interfaceC1507250pDULJJJJI = HostServiceUtilsKt.LJJJJI();
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            String str = this.T;
            Intrinsics.checkNotNull(str);
            interfaceC1507250pDULJJJJI.LJFF(context, str).LIZ();
        }
        PoiSimpleLynxView poiSimpleLynxView = this.f8038O;
        if (poiSimpleLynxView != null) {
            poiSimpleLynxView.LJFF();
        }
        C207611165u.LIZJ(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00f3  */
    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate() {
        /*
            r4 = this;
            super.onCreate()
            com.bytedance.locallife.dito.core.viewmodel.DitoViewModel r0 = r4.getDitoViewModel()
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Object> r1 = r0.A
            java.lang.String r0 = "inflater_manager"
            java.lang.Object r2 = r1.get(r0)
            boolean r0 = r2 instanceof X.C1018920cVr
            r3 = 0
            if (r0 == 0) goto Lf6
            X.0cVr r2 = (X.C1018920cVr) r2
            if (r2 == 0) goto Lf6
            android.content.Context r1 = r4.getContext()
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r0 = 2131569942(0x7f0d2d16, float:1.8765525E38)
            android.view.View r2 = r2.LIZ(r1, r0, r4)
            if (r2 == 0) goto Lf7
            r0 = 2131395482(0x7f0a839a, float:1.8411678E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r2, r0)
        L31:
            r4.f8037J = r0
            if (r2 == 0) goto Lf3
            r0 = 2131395662(0x7f0a844e, float:1.8412043E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r2, r0)
        L3c:
            r4.K = r0
            if (r2 == 0) goto Lf0
            r0 = 2131395660(0x7f0a844c, float:1.8412039E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r2, r0)
        L47:
            r4.L = r0
            if (r2 == 0) goto Led
            r0 = 2131395661(0x7f0a844d, float:1.841204E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r2, r0)
            android.widget.LinearLayout r0 = (android.widget.LinearLayout) r0
        L54:
            r4.M = r0
            com.bytedance.locallife.dito.core.viewmodel.DitoViewModel r0 = r4.getDitoViewModel()
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Object> r1 = r0.A
            java.lang.String r0 = "skin_style"
            java.lang.Object r1 = r1.get(r0)
            boolean r0 = r1 instanceof X.C2226608hB
            if (r0 == 0) goto Lea
            X.08hB r1 = (X.C2226608hB) r1
            if (r1 == 0) goto Leb
            X.1IWK r0 = r1.LIZJ
            if (r0 == 0) goto Leb
            java.lang.String r0 = r0.LIZ()
        L72:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto Ld9
            android.content.Context r1 = r4.getContext()
            r0 = 2131100198(0x7f060226, float:1.781277E38)
            int r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r1, r0)
        L83:
            android.view.View r0 = r4.K
            if (r0 == 0) goto L8a
            r0.setBackgroundColor(r1)
        L8a:
            android.view.View r0 = r4.L
            if (r0 == 0) goto L91
            r0.setBackgroundColor(r1)
        L91:
            android.view.View r0 = r4.K
            if (r0 == 0) goto La6
            android.view.ViewGroup$LayoutParams r1 = r0.getLayoutParams()
            if (r1 == 0) goto La6
            int r0 = r4.F
            r1.height = r0
            android.view.View r0 = r4.K
            if (r0 == 0) goto La6
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r0, r1)
        La6:
            r4.addView(r2)
            com.bytedance.locallife.dito.core.viewmodel.DitoDataCenter r0 = r4.getDataCenter()
            X.0zqe r2 = r0.LJIJJLI()
            Y.AObserverS271S0100000_42 r1 = new Y.AObserverS271S0100000_42
            r0 = 28
            r1.<init>(r4, r0)
            r2.observe(r4, r1)
            com.bytedance.locallife.dito.core.viewmodel.DitoDataCenter r0 = r4.getDataCenter()
            X.0zqe r2 = r0.LJJJJI()
            Y.AObserverS271S0100000_42 r1 = new Y.AObserverS271S0100000_42
            r0 = 29
            r1.<init>(r4, r0)
            r2.observe(r4, r1)
            X.0UT1 r0 = new X.0UT1
            r0.<init>()
            X.C207611165u.LIZ(r0)
            X.C207611165u.LIZIZ(r4)
            return
        Ld9:
            kotlin.text.Regex r0 = X.C1345910l1G.LIZ
            if (r1 == 0) goto Le5
            X.1IWK r0 = r1.LIZJ
            if (r0 == 0) goto Le5
            java.lang.String r3 = r0.LIZ()
        Le5:
            int r1 = X.C1345910l1G.LIZIZ(r3)
            goto L83
        Lea:
            r1 = r3
        Leb:
            r0 = r3
            goto L72
        Led:
            r0 = r3
            goto L54
        Lf0:
            r0 = r3
            goto L47
        Lf3:
            r0 = r3
            goto L3c
        Lf6:
            r2 = r3
        Lf7:
            r0 = r3
            goto L31
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.poi.dito.poi.component.PoiDetailNavigationBar.onCreate():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0192 A[PHI: r4
      0x0192: PHI (r4v2 java.lang.String) = (r4v1 java.lang.String), (r4v1 java.lang.String), (r4v4 java.lang.String) binds: [B:74:0x0113, B:76:0x0119, B:104:0x0190] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final X.C1909230zfq getPOIShareMobParamsBuilder() {
        /*
            Method dump skipped, instructions count: 413
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.poi.dito.poi.component.PoiDetailNavigationBar.getPOIShareMobParamsBuilder():X.0zfq");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0152  */
    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIL() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 925
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.poi.dito.poi.component.PoiDetailNavigationBar.LJJIL():void");
    }

    public static Drawable LJJJJJL(PoiDetailNavigationBar poiDetailNavigationBar) {
        C1909310zfy c1909310zfy = C1909310zfy.LIZIZ;
        poiDetailNavigationBar.getClass();
        return C835750Wji.LIZ(new ALambdaS0S0201001_37(c1909310zfy, 0.0f, poiDetailNavigationBar, R.color.__res_0x7f060183, 0));
    }

    public final boolean LJJJJLI(JsonElement jsonElement) {
        if (jsonElement == null) {
            return false;
        }
        try {
            if (!jsonElement.isJsonPrimitive()) {
                return false;
            }
            if (!jsonElement.getAsBoolean()) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.p.dit.p.com3.poi32", "safgboo", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onPopupEvent(C434101fk sendEvent) {
        Intrinsics.checkNotNullParameter(sendEvent, "sendEvent");
        if (Intrinsics.areEqual(sendEvent.LIZ, "poi_moreview_collect_popup_send")) {
            C207611165u.LIZ(new C960390azS());
        }
    }

    private final void setHeaderIconColor(boolean z) {
        String str;
        Drawable drawable;
        if (z) {
            str = "#161823";
        } else {
            str = "#F0FFFFFF";
        }
        if (Intrinsics.areEqual(this.C, Boolean.valueOf(z))) {
            return;
        }
        this.C = Boolean.valueOf(z);
        AppCompatImageView appCompatImageView = this.N;
        if (appCompatImageView != null && (drawable = appCompatImageView.getDrawable()) != null) {
            DrawableCompat.setTint(drawable, C1345910l1G.LIZIZ(str));
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onBackBtnClickEvent(C207548163j event) {
        Intrinsics.checkNotNullParameter(event, "event");
        PoiBundle poiBundle = this.H;
        if (poiBundle == null || !TextUtils.equals(event.LIZ, poiBundle.sessionId)) {
            return;
        }
        getDataCenter().LJFF().setValue(Boolean.TRUE);
        this.S = true;
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView, com.bytedance.locallife.dito.baseview.RoundFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.lo.p.dit.p.com3.poi32", "com_bytedance_locallife_poi_dito_poi_component_PoiDetailNavigationBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJJJJL(boolean z) {
        if (this.Q == 3 && !this.v && Intrinsics.areEqual(Boolean.valueOf(z), this.A)) {
            return;
        }
        this.A = Boolean.valueOf(z);
        int i = this.Q;
        if (i != 1 && i != 2 && i != 4) {
            if (z) {
                LJJJJLL(true, false);
                return;
            } else {
                LJJJJLL(false, false);
                return;
            }
        }
        if (z) {
            LJJJJLL(true, false);
            int iDip2Px = (int) UIUtils.dip2Px(getContext(), 4.0f);
            AppCompatImageView appCompatImageView = this.N;
            if (appCompatImageView != null) {
                appCompatImageView.setPadding(iDip2Px, iDip2Px, iDip2Px, iDip2Px);
            }
            AppCompatImageView appCompatImageView2 = this.N;
            if (appCompatImageView2 == null) {
                return;
            }
            appCompatImageView2.setBackground(null);
            return;
        }
        LJJJJLL(false, false);
        AppCompatImageView appCompatImageView3 = this.N;
        if (appCompatImageView3 != null) {
            int i2 = this.z;
            appCompatImageView3.setPadding(i2, i2, i2, i2);
        }
        AppCompatImageView appCompatImageView4 = this.N;
        if (appCompatImageView4 == null) {
            return;
        }
        appCompatImageView4.setBackground(LJJJJJL(this));
    }

    public final void LJJJJJ(String str) {
        AnonymousClass1640 anonymousClass1640LIZJ;
        JsonObject jsonObjectLIZIZ;
        JsonElement jsonElement;
        String string;
        String str2;
        AnonymousClass1640 anonymousClass1640LIZJ2;
        JsonObject jsonObjectLIZIZ2;
        PoiSimpleLynxView poiSimpleLynxView = this.f8038O;
        if (poiSimpleLynxView != null) {
            poiSimpleLynxView.LJIIIZ(false, this);
        }
        PoiSimpleLynxView poiSimpleLynxView2 = this.f8038O;
        String asString = null;
        if (poiSimpleLynxView2 != null) {
            C1908980zfR model = getModel();
            if (model != null && (anonymousClass1640LIZJ2 = model.LIZJ()) != null && (jsonObjectLIZIZ2 = anonymousClass1640LIZJ2.LIZIZ()) != null) {
                string = jsonObjectLIZIZ2.toString();
            } else {
                string = null;
            }
            PoiBundle poiBundle = this.H;
            if (poiBundle != null) {
                str2 = poiBundle.sessionId;
            } else {
                str2 = null;
            }
            Pair[] pairArr = new Pair[2];
            String str3 = getDitoViewModel().z.get("dito_trace_session_id");
            if (str3 == null) {
                str3 = "";
            }
            pairArr[0] = TuplesKt.to("trace_session_id", str3);
            pairArr[1] = TuplesKt.to("font_scale", String.valueOf(HostServiceUtilsKt.LJIL().getCurrentFontScale()));
            poiSimpleLynxView2.LIZ(str, string, str2, MapsKt__MapsKt.mapOf(pairArr), new InterfaceC1915310zpe() { // from class: X.0zrc
                @Override // X.InterfaceC1915310zpe
                public final Map<String, Object> LIZ() {
                    return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("nav_bar_change_icon_threshold", Integer.valueOf(UIUtils.px2dip(this.LIZ.getContext(), this.LIZ.y))));
                }

                @Override // X.InterfaceC1915310zpe
                public final Map<String, Object> getGlobalProps() {
                    int i = C1918330zuW.LIZJ;
                    if (i > 0) {
                        int iLIZLLL = C1906080zal.LIZLLL(Integer.valueOf(i));
                        DuxWindowAdaptManager.INSTANCE.getClass();
                        return MapsKt__MapsKt.mapOf(TuplesKt.to("screenWidth", Integer.valueOf(iLIZLLL)), TuplesKt.to("contentWidth", Integer.valueOf(iLIZLLL)), TuplesKt.to("cubeScreenWidth", Integer.valueOf(iLIZLLL)), TuplesKt.to("padAndFoldPercent", Integer.valueOf(MathKt__MathJVMKt.roundToInt((iLIZLLL / DuxWindowAdaptManager.LJI(null).getWidth()) * 100))));
                    }
                    return MapsKt__MapsKt.emptyMap();
                }
            });
        }
        try {
            C1908980zfR model2 = getModel();
            if (model2 != null && (anonymousClass1640LIZJ = model2.LIZJ()) != null && (jsonObjectLIZIZ = anonymousClass1640LIZJ.LIZIZ()) != null && (jsonElement = jsonObjectLIZIZ.get("navigation_back_schema")) != null) {
                asString = jsonElement.getAsString();
            }
            this.T = asString;
            if (!TextUtils.isEmpty(asString)) {
                setFocusableInTouchMode(true);
                requestFocus();
                setOnKeyListener(new View.OnKeyListener() { // from class: X.163n
                    @Override // android.view.View.OnKeyListener
                    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
                        if (i == 4 && keyEvent != null && keyEvent.getAction() == 0) {
                            this.a.S = true;
                        }
                        return false;
                    }
                });
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.p.dit.p.com3.poi32", "bilynavbar", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C207542163d event) {
        String str;
        String str2;
        String str3;
        String str4;
        HashMap<String, String> map;
        HashMap<String, String> map2;
        HashMap<String, String> map3;
        String str5;
        String str6;
        String str7;
        String strOptString;
        String valueStr;
        Intrinsics.checkNotNullParameter(event, "event");
        String str8 = event.LIZ;
        PoiBundle poiBundle = this.H;
        String str9 = null;
        if (poiBundle != null) {
            str = poiBundle.sessionId;
        } else {
            str = null;
        }
        if (TextUtils.equals(str8, str)) {
            Activity activityLIZ = C096Q.LIZ(this);
            PoiDetail poiDetail = this.G;
            if (poiDetail != null && poiDetail.poiStruct != null && activityLIZ != null) {
                String str10 = this.I;
                if (str10 != null) {
                    HostServiceUtilsKt.LJJJJLL().LJJJJZI(activityLIZ, str10, this.H, event.LIZIZ);
                }
                C1909230zfq c1909230zfq = new C1909230zfq();
                c1909230zfq.LJ("label", "poi_page");
                PoiBundle poiBundle2 = this.H;
                if (poiBundle2 != null) {
                    str5 = poiBundle2.poiId;
                } else {
                    str5 = null;
                }
                c1909230zfq.LJ("poi_id", str5);
                Map<String, String> map4 = c1909230zfq.LIZ;
                Intrinsics.checkNotNullExpressionValue(map4, "newBuilder()\n           …               .builder()");
                C1015280cPz.LIZJ("click_share_button", map4);
                JSONObject jSONObject = event.LIZIZ;
                boolean z = false;
                if (jSONObject != null && jSONObject.optBoolean("disable_native_click_track", false)) {
                    z = true;
                }
                if (!z) {
                    C1909230zfq pOIShareMobParamsBuilder = getPOIShareMobParamsBuilder();
                    C1015280cPz.LIZ(pOIShareMobParamsBuilder, EventType.CLICK);
                    Gson gson = C785450Ukm.LIZ;
                    JSONObject jSONObject2 = event.LIZIZ;
                    if (jSONObject2 != null) {
                        strOptString = jSONObject2.optString("log_params");
                    } else {
                        strOptString = null;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    if (strOptString != null) {
                        try {
                            Object objFromJson = C785450Ukm.LIZ.fromJson(strOptString, new TypeToken<Map<String, Object>>() { // from class: X.01lX
                            }.getType());
                            Intrinsics.checkNotNullExpressionValue(objFromJson, "gson.fromJson<Map<String, Any>>(json, typeToken)");
                            for (Map.Entry entry : MapsKt__MapsKt.toMap((Map) objFromJson).entrySet()) {
                                Object value = entry.getValue();
                                if (value instanceof String) {
                                    valueStr = (String) value;
                                } else {
                                    valueStr = C785450Ukm.LIZ.toJson(value);
                                }
                                Object key = entry.getKey();
                                Intrinsics.checkNotNullExpressionValue(valueStr, "valueStr");
                                linkedHashMap.put(key, valueStr);
                            }
                            Result.m1866constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.lo.biz.com.ut.JsonUtil", "jsontstrma", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                    }
                    Intrinsics.checkNotNullParameter(pOIShareMobParamsBuilder, "<this>");
                    for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                        pOIShareMobParamsBuilder.LIZLLL((String) entry2.getKey(), (String) entry2.getValue());
                    }
                    Map<String, String> map5 = pOIShareMobParamsBuilder.LIZ;
                    Intrinsics.checkNotNullExpressionValue(map5, "getPOIShareMobParamsBuil…               .builder()");
                    C1907050zcK.LIZ(this, "click_share_poi_button", map5);
                }
                C1909230zfq pOIShareMobParamsBuilder2 = getPOIShareMobParamsBuilder();
                C1015280cPz.LIZ(pOIShareMobParamsBuilder2, EventType.CLICK);
                Map<String, String> map6 = pOIShareMobParamsBuilder2.LIZ;
                Intrinsics.checkNotNullExpressionValue(map6, "getPOIShareMobParamsBuil…               .builder()");
                C1907050zcK.LIZ(this, "life_share_show", map6);
                HostServiceUtilsKt.LJJJLZIJ().LIZ();
                C160N c160nLIZ = HostServiceUtilsKt.LJII().LIZ();
                if (c160nLIZ != null) {
                    Context context = getContext();
                    PoiBundle poiBundle3 = this.H;
                    if (poiBundle3 != null) {
                        str6 = poiBundle3.awemeid;
                        str7 = poiBundle3.poiId;
                    } else {
                        str6 = null;
                        str7 = null;
                    }
                    c160nLIZ.LIZLLL(context, str6, str7);
                }
            }
            C160N c160nLIZ2 = HostServiceUtilsKt.LJII().LIZ();
            if (c160nLIZ2 != null) {
                PoiBundle poiBundle4 = this.H;
                if (poiBundle4 != null && (map3 = poiBundle4.adParams) != null) {
                    str2 = map3.get("creative_id");
                } else {
                    str2 = null;
                }
                PoiBundle poiBundle5 = this.H;
                if (poiBundle5 != null && (map2 = poiBundle5.adParams) != null) {
                    str3 = map2.get("log_extra");
                } else {
                    str3 = null;
                }
                PoiBundle poiBundle6 = this.H;
                if (poiBundle6 != null && (map = poiBundle6.adParams) != null) {
                    str4 = map.get("group_id");
                } else {
                    str4 = null;
                }
                PoiBundle poiBundle7 = this.H;
                if (poiBundle7 != null) {
                    str9 = poiBundle7.adExtraData;
                }
                c160nLIZ2.LIZIZ("poi_share_click", "poi_share", str2, str3, str4, str9);
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C207549163k event) {
        String str;
        C1908980zfR model;
        AnonymousClass1640 anonymousClass1640LIZJ;
        String str2;
        String str3;
        String str4;
        String strLJI;
        Integer numValueOf;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        C412020Fyv c412020FyvLIZ;
        AnonymousClass1640 anonymousClass1640LIZJ2;
        List<C0WZ5> listLIZ;
        String strLJI2;
        AnonymousClass1640 anonymousClass1640LIZJ3;
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        String str17;
        String str18;
        String str19;
        String strLJI3;
        String str20;
        C412020Fyv c412020FyvLIZ2;
        AnonymousClass1640 anonymousClass1640LIZJ4;
        Intrinsics.checkNotNullParameter(event, "event");
        String str21 = event.LIZ;
        PoiBundle poiBundle = this.H;
        if (poiBundle != null) {
            str = poiBundle.sessionId;
        } else {
            str = null;
        }
        if (TextUtils.equals(str21, str)) {
            DuxPopover duxPopover = this.D;
            String str22 = ProfileManager.VERSION;
            if ((duxPopover == null || !duxPopover.isShowing()) && (model = getModel()) != null && (anonymousClass1640LIZJ = model.LIZJ()) != null) {
                Activity activityLIZ = C096Q.LIZ(this);
                if (activityLIZ != null && (listLIZ = anonymousClass1640LIZJ.LIZ()) != null && this.D == null) {
                    PoiBundle poiBundle2 = this.H;
                    C1908980zfR model2 = getModel();
                    if (model2 != null && (anonymousClass1640LIZJ3 = model2.LIZJ()) != null) {
                        strLJI2 = anonymousClass1640LIZJ3.LJI();
                    } else {
                        strLJI2 = null;
                    }
                    C20744315zi c20744315zi = new C20744315zi(activityLIZ, listLIZ, poiBundle2, strLJI2, new InterfaceC20744215zh() { // from class: X.163m
                        @Override // X.InterfaceC20744215zh
                        public final void LIZ() {
                            DuxPopover duxPopover2 = this.LIZ.D;
                            if (duxPopover2 != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover2);
                            }
                        }
                    });
                    DuxPopover.Builder builder = new DuxPopover.Builder(activityLIZ);
                    builder.setUseDefaultView(false);
                    builder.setView(c20744315zi);
                    int iDip2Px = (int) UIUtils.dip2Px(activityLIZ, 106.0f);
                    int iDip2Px2 = (int) UIUtils.dip2Px(activityLIZ, c20744315zi.getPopHeight());
                    int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f06023d);
                    builder.setBgColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                    builder.LJJIIZI = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
                    builder.LIZJ(iDip2Px);
                    builder.LIZIZ(iDip2Px2);
                    DuxPopover duxPopoverBuild = builder.build();
                    this.D = duxPopoverBuild;
                    if (duxPopoverBuild != null) {
                        duxPopoverBuild.setFocusable(true);
                    }
                    DuxPopover duxPopover2 = this.D;
                    if (duxPopover2 != null) {
                        duxPopover2.setEnableAutoDismiss(false);
                    }
                    this.E = c20744315zi.getMobValueOptionList();
                }
                DuxPopover duxPopover3 = this.D;
                View view = this.f8037J;
                if (duxPopover3 != null && view != null) {
                    PopoverHelper.LIZ.autoOffsetShow(duxPopover3, view, 80, true, 0, 0);
                    String str23 = this.E;
                    C1909230zfq c1909230zfq = new C1909230zfq();
                    c1909230zfq.LJ("enter_from", "poi_page");
                    PoiBundle poiBundle3 = this.H;
                    if (poiBundle3 != null) {
                        str2 = poiBundle3.backendType;
                    } else {
                        str2 = null;
                    }
                    c1909230zfq.LJ("poi_backend_type", str2);
                    PoiBundle poiBundle4 = this.H;
                    if (poiBundle4 != null) {
                        str3 = poiBundle4.bizCode;
                    } else {
                        str3 = null;
                    }
                    c1909230zfq.LJ("biz_code", str3);
                    PoiBundle poiBundle5 = this.H;
                    if (poiBundle5 != null) {
                        str4 = poiBundle5.previousPageExtra;
                    } else {
                        str4 = null;
                    }
                    c1909230zfq.LJ("previous_page", str4);
                    c1909230zfq.LJ("option_list", str23);
                    C1908980zfR model3 = getModel();
                    if (model3 != null && (anonymousClass1640LIZJ2 = model3.LIZJ()) != null) {
                        strLJI = anonymousClass1640LIZJ2.LJI();
                    } else {
                        strLJI = null;
                    }
                    c1909230zfq.LJ("user_type", strLJI);
                    PoiBundle poiBundle6 = this.H;
                    if (poiBundle6 != null) {
                        numValueOf = Integer.valueOf(poiBundle6.poiPicStatus);
                    } else {
                        numValueOf = null;
                    }
                    c1909230zfq.LIZJ(numValueOf, "poi_pic_status");
                    PoiBundle poiBundle7 = this.H;
                    if (poiBundle7 != null) {
                        str5 = poiBundle7.enterId;
                    } else {
                        str5 = null;
                    }
                    c1909230zfq.LJ("poi_enter_id", str5);
                    PoiBundle poiBundle8 = this.H;
                    if (poiBundle8 != null) {
                        str6 = poiBundle8.poiId;
                    } else {
                        str6 = null;
                    }
                    c1909230zfq.LJ("poi_id", str6);
                    PoiBundle poiBundle9 = this.H;
                    if (poiBundle9 != null) {
                        str7 = poiBundle9.cityCode;
                    } else {
                        str7 = null;
                    }
                    c1909230zfq.LJ("poi_city", str7);
                    InterfaceC207658167p interfaceC207658167pLJIILL = HostServiceUtilsKt.LJIILL();
                    PoiBundle poiBundle10 = this.H;
                    if (poiBundle10 != null) {
                        str8 = poiBundle10.cityCode;
                    } else {
                        str8 = null;
                    }
                    if (!interfaceC207658167pLJIILL.LIZ(str8)) {
                        str9 = "0";
                    } else {
                        str9 = ProfileManager.VERSION;
                    }
                    c1909230zfq.LJ("poi_device_samecity", str9);
                    HashMap<String, String> map = new HashMap<>(c1909230zfq.LIZ);
                    PoiBundle poiBundle11 = this.H;
                    if (poiBundle11 != null && (str10 = poiBundle11.sessionId) != null && (c412020FyvLIZ = C412030Fyw.LIZ(str10)) != null) {
                        c412020FyvLIZ.LIZ(null, map);
                    }
                    C1015280cPz.LIZJ("poi_more_option_show", map);
                }
            }
            C1909230zfq c1909230zfq2 = new C1909230zfq();
            c1909230zfq2.LJ("enter_from", "poi_page");
            PoiBundle poiBundle12 = this.H;
            if (poiBundle12 != null) {
                str11 = poiBundle12.backendType;
            } else {
                str11 = null;
            }
            c1909230zfq2.LJ("poi_backend_type", str11);
            PoiBundle poiBundle13 = this.H;
            if (poiBundle13 != null) {
                str12 = poiBundle13.bizCode;
            } else {
                str12 = null;
            }
            c1909230zfq2.LJ("biz_code", str12);
            PoiBundle poiBundle14 = this.H;
            if (poiBundle14 != null) {
                str13 = poiBundle14.from;
            } else {
                str13 = null;
            }
            c1909230zfq2.LJ("poi_enter_page", str13);
            PoiBundle poiBundle15 = this.H;
            if (poiBundle15 != null) {
                str14 = poiBundle15.previousPageExtra;
            } else {
                str14 = null;
            }
            c1909230zfq2.LJ("previous_page", str14);
            PoiBundle poiBundle16 = this.H;
            if (poiBundle16 == null || (str15 = poiBundle16.enterId) == null) {
                str15 = "";
            }
            c1909230zfq2.LJ("poi_enter_id", str15);
            PoiBundle poiBundle17 = this.H;
            if (poiBundle17 != null) {
                str16 = poiBundle17.searchParams;
            } else {
                str16 = null;
            }
            c1909230zfq2.LJ("search_params", str16);
            PoiBundle poiBundle18 = this.H;
            if (poiBundle18 != null) {
                str17 = poiBundle18.poiId;
            } else {
                str17 = null;
            }
            c1909230zfq2.LJ("poi_id", str17);
            PoiBundle poiBundle19 = this.H;
            if (poiBundle19 != null) {
                str18 = poiBundle19.cityCode;
            } else {
                str18 = null;
            }
            c1909230zfq2.LJ("poi_city", str18);
            InterfaceC207658167p interfaceC207658167pLJIILL2 = HostServiceUtilsKt.LJIILL();
            PoiBundle poiBundle20 = this.H;
            if (poiBundle20 != null) {
                str19 = poiBundle20.cityCode;
            } else {
                str19 = null;
            }
            if (!interfaceC207658167pLJIILL2.LIZ(str19)) {
                str22 = "0";
            }
            c1909230zfq2.LJ("poi_device_samecity", str22);
            C1908980zfR model4 = getModel();
            if (model4 != null && (anonymousClass1640LIZJ4 = model4.LIZJ()) != null) {
                strLJI3 = anonymousClass1640LIZJ4.LJI();
            } else {
                strLJI3 = null;
            }
            c1909230zfq2.LJ("user_type", strLJI3);
            C1015820cQr.LIZIZ(c1909230zfq2, this, "c20487.d8351");
            C1015280cPz.LIZ(c1909230zfq2, EventType.CLICK);
            HashMap<String, String> map2 = new HashMap<>(c1909230zfq2.LIZ);
            PoiBundle poiBundle21 = this.H;
            if (poiBundle21 != null && (str20 = poiBundle21.sessionId) != null && (c412020FyvLIZ2 = C412030Fyw.LIZ(str20)) != null) {
                c412020FyvLIZ2.LIZ(null, map2);
            }
            C1015280cPz.LIZJ("click_poi_more_button", map2);
        }
    }

    public final void LJJJJIZL(float f, boolean z) {
        if (!this.U) {
            return;
        }
        if (this.Q == 3 && !z && !this.v) {
            return;
        }
        if (f == 0.0f) {
            View view = this.L;
            if (view != null) {
                view.setAlpha(f);
            }
            View view2 = this.L;
            if (view2 != null) {
                view2.setVisibility(4);
            }
            if (!this.V) {
                View view3 = this.K;
                if (view3 != null) {
                    view3.setAlpha(f);
                }
                View view4 = this.K;
                if (view4 != null) {
                    view4.setVisibility(4);
                    return;
                }
                return;
            }
            return;
        }
        View view5 = this.L;
        if (view5 != null) {
            view5.setAlpha(f);
        }
        View view6 = this.L;
        if (view6 != null) {
            view6.setVisibility(0);
        }
        if (this.V) {
            return;
        }
        View view7 = this.K;
        if (view7 != null) {
            view7.setAlpha(f);
        }
        View view8 = this.K;
        if (view8 == null) {
            return;
        }
        view8.setVisibility(0);
    }

    public final void LJJJJLL(boolean z, boolean z2) throws JSONException {
        int i = this.Q;
        if (i <= 2 || i == 4 || this.R || z2) {
            setHeaderIconColor(z);
            if (!Intrinsics.areEqual(this.B, Boolean.valueOf(z))) {
                this.B = Boolean.valueOf(z);
                Activity activityLIZ = C096Q.LIZ(this);
                if (activityLIZ != null) {
                    ImmersionBar immersionBarWith = ImmersionBar.with(activityLIZ);
                    immersionBarWith.statusBarDarkFont(z);
                    immersionBarWith.init();
                    MutableLiveData mutableLiveDataLJJJJZI = getDataCenter().LJJJJZI(1, "status_bar_font_dark");
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("status_bar_font_dark", z);
                    mutableLiveDataLJJJJZI.setValue(jSONObject);
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiDetailNavigationBar(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        int iLJII = C1918330zuW.LJII(context);
        this.x = iLJII;
        this.y = iLJII / 2;
        UIUtils.dip2Px(context, 32.0f);
        this.z = (int) UIUtils.dip2Px(context, 6.0f);
        this.E = "";
        this.F = UIUtils.getStatusBarHeight(context);
        this.U = true;
    }
}
