package com.bytedance.locallife.poi.newdetail.component;

import X.AnonymousClass1641;
import X.C096Q;
import X.C0WZ5;
import X.C0XNL;
import X.C1015280cPz;
import X.C1015820cQr;
import X.C1019560cWt;
import X.C1345910l1G;
import X.C160N;
import X.C1907050zcK;
import X.C1907990zdq;
import X.C1908660zev;
import X.C1909010zfU;
import X.C1909230zfq;
import X.C1909310zfy;
import X.C1911920zkB;
import X.C1918350zuY;
import X.C1918370zua;
import X.C20744315zi;
import X.C207542163d;
import X.C207548163j;
import X.C207549163k;
import X.C207611165u;
import X.C835750Wji;
import X.InterfaceC1915310zpe;
import X.InterfaceC1918360zuZ;
import X.InterfaceC20744215zh;
import X.InterfaceC207658167p;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.popover.PopoverHelper;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.biz.mob.EventType;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.model.poi.resp.PoiDetail;
import com.bytedance.locallife.model.poi.resp.PoiExtension;
import com.bytedance.locallife.model.poi.resp.PoiServerAbmap;
import com.bytedance.locallife.model.poi.resp.PoiStruct;
import com.bytedance.locallife.model.poi.resp.ShareInfo;
import com.bytedance.locallife.poi.newdetail.widget.lynx.PoiSimpleLynxView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiPhoto;
import defpackage.v2;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS0S0201001_37;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public final class PoiQuickPageNavigationBar extends BaseDitoView<C1909010zfU> {
    public static final /* synthetic */ int H0 = 0;
    public View A;
    public boolean B;
    public View C;
    public View D;
    public AppCompatImageView E;
    public PoiSimpleLynxView F;
    public FrameLayout G;
    public boolean H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public int f8043J;
    public boolean K;
    public Boolean L;
    public DuxPopover M;
    public String N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f8044O;
    public int P;
    public int Q;
    public Function1<? super Integer, Unit> R;
    public boolean S;
    public boolean T;
    public int U;
    public String V;
    public boolean W;
    public InterfaceC1918360zuZ v;
    public final int w;
    public PoiDetail x;
    public PoiBundle y;
    public String z;

    public final String getPageLayoutStyle() {
        return this.V;
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void onDestroy() {
        super.onDestroy();
        PoiSimpleLynxView poiSimpleLynxView = this.F;
        if (poiSimpleLynxView != null) {
            poiSimpleLynxView.LJFF();
        }
        C207611165u.LIZJ(this);
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void LJJIL() {
        String str;
        DitoViewModel ditoViewModel = getDitoViewModel();
        C1909010zfU model = getModel();
        if (model != null) {
            str = model.LIZIZ.LIZIZ;
        } else {
            str = null;
        }
        C1019560cWt.LIZ(ditoViewModel, str, new ALambdaS922S0100000_38(this, 63));
    }

    public final void LJJJJL() {
        int iDip2Px = (int) UIUtils.dip2Px(getContext(), 6.0f);
        AppCompatImageView appCompatImageView = this.E;
        if (appCompatImageView != null) {
            appCompatImageView.setPadding(iDip2Px, iDip2Px, iDip2Px, iDip2Px);
        }
        AppCompatImageView appCompatImageView2 = this.E;
        if (appCompatImageView2 != null) {
            appCompatImageView2.setBackground(LJJJJIZL(this));
        }
    }

    public final void LJJJJJL() {
        ViewGroup.LayoutParams layoutParams;
        View view = this.C;
        if (view != null) {
            view.setVisibility(8);
        }
        FrameLayout frameLayout = this.G;
        if (frameLayout != null && (layoutParams = frameLayout.getLayoutParams()) != null) {
            if (this.U == 0) {
                this.U = layoutParams.height + this.w;
            }
            layoutParams.height = this.U;
            FrameLayout frameLayout2 = this.G;
            if (frameLayout2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, layoutParams);
            }
        }
        this.T = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01af  */
    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate() {
        /*
            Method dump skipped, instructions count: 447
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.poi.newdetail.component.PoiQuickPageNavigationBar.onCreate():void");
    }

    public final void LJJJJZ() {
        int poiDetailHeadOptV2;
        InterfaceC1918360zuZ c1918370zua;
        String asString;
        PoiDetail poiDetail;
        PoiExtension poiExtension;
        List<PoiPhoto> list;
        JsonObject jsonObjectLIZIZ;
        JsonElement jsonElement;
        JsonElement jsonElement2;
        Object objCreateFailure;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        AppCompatImageView appCompatImageView;
        AnonymousClass1641 anonymousClass1641LIZJ;
        String string;
        String str;
        InterfaceC1915310zpe interfaceC1915310zpeLIZ;
        AnonymousClass1641 anonymousClass1641LIZJ2;
        JsonObject jsonObjectLIZIZ2;
        AnonymousClass1641 anonymousClass1641LIZJ3;
        JsonObject jsonObjectLIZIZ3;
        JsonElement jsonElement3;
        InterfaceC1918360zuZ interfaceC1918360zuZ;
        AnonymousClass1641 anonymousClass1641LIZJ4;
        PoiServerAbmap poiServerAbmap;
        super.LJJIL();
        if (this.W) {
            return;
        }
        PoiDetail poiDetail2 = this.x;
        if (poiDetail2 != null && (poiServerAbmap = poiDetail2.abMap) != null) {
            poiDetailHeadOptV2 = poiServerAbmap.getPoiDetailHeadOptV2();
        } else {
            poiDetailHeadOptV2 = 0;
        }
        this.f8043J = poiDetailHeadOptV2;
        C1909010zfU model = getModel();
        String asString2 = null;
        if ((model == null || (anonymousClass1641LIZJ4 = model.LIZJ()) == null || anonymousClass1641LIZJ4.LJI() == null) && this.f8043J == 4) {
            c1918370zua = new C1918350zuY(this);
        } else {
            c1918370zua = new C1918370zua(this);
        }
        this.v = c1918370zua;
        c1918370zua.LIZIZ(getModel());
        C1907990zdq value = getDataCenter().LJIJJLI().getValue();
        if (value != null && (interfaceC1918360zuZ = this.v) != null) {
            interfaceC1918360zuZ.LIZJ(value);
        }
        try {
            C1909010zfU model2 = getModel();
            if (model2 != null && (anonymousClass1641LIZJ3 = model2.LIZJ()) != null && (jsonObjectLIZIZ3 = anonymousClass1641LIZJ3.LIZIZ()) != null && (jsonElement3 = jsonObjectLIZIZ3.get("lynx_url")) != null) {
                asString = jsonElement3.getAsString();
            } else {
                asString = null;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.p.new1.com3.poi38", "rea1bid", "java/lang/Exception", ProfileManager.VERSION);
            HostServiceUtilsKt.LIZ().LIZ(e);
            asString = null;
        }
        int i = this.f8043J;
        if ((i == 0 || i == 1) && (poiDetail = this.x) != null && (poiExtension = poiDetail.poiExtension) != null && ((list = poiExtension.photos) == null || list.isEmpty())) {
            int i2 = this.f8043J;
            if (i2 == 0) {
                this.H = true;
                this.I = true;
                setHeaderIconColor(true);
                LJJJLIIL(true, false);
            } else if (i2 == 1) {
                this.H = true;
                LJJJLIIL(true, false);
            }
        }
        PoiSimpleLynxView poiSimpleLynxView = this.F;
        if (poiSimpleLynxView != null) {
            poiSimpleLynxView.LJIIIZ(true, this);
        }
        PoiSimpleLynxView poiSimpleLynxView2 = this.F;
        String asString3 = "";
        if (poiSimpleLynxView2 != null) {
            C1909010zfU model3 = getModel();
            if (model3 != null && (anonymousClass1641LIZJ2 = model3.LIZJ()) != null && (jsonObjectLIZIZ2 = anonymousClass1641LIZJ2.LIZIZ()) != null) {
                string = jsonObjectLIZIZ2.toString();
            } else {
                string = null;
            }
            PoiBundle poiBundle = this.y;
            if (poiBundle != null) {
                str = poiBundle.sessionId;
            } else {
                str = null;
            }
            Pair[] pairArr = new Pair[2];
            String str2 = getDitoViewModel().z.get("dito_trace_session_id");
            if (str2 == null) {
                str2 = "";
            }
            pairArr[0] = TuplesKt.to("trace_session_id", str2);
            pairArr[1] = TuplesKt.to("font_scale", String.valueOf(HostServiceUtilsKt.LJIL().getCurrentFontScale()));
            Map<String, String> mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
            InterfaceC1918360zuZ interfaceC1918360zuZ2 = this.v;
            if (interfaceC1918360zuZ2 != null) {
                interfaceC1915310zpeLIZ = interfaceC1918360zuZ2.LIZ();
            } else {
                interfaceC1915310zpeLIZ = null;
            }
            poiSimpleLynxView2.LIZ(asString, string, str, mapMapOf, interfaceC1915310zpeLIZ);
        }
        C1909010zfU model4 = getModel();
        if (model4 != null && (anonymousClass1641LIZJ = model4.LIZJ()) != null) {
            jsonObjectLIZIZ = anonymousClass1641LIZJ.LIZIZ();
        } else {
            jsonObjectLIZIZ = null;
        }
        if (jsonObjectLIZIZ != null) {
            jsonElement = jsonObjectLIZIZ.get("should_hide_native_back_btn");
        } else {
            jsonElement = null;
        }
        if (LJJJJZI(jsonElement) && (appCompatImageView = this.E) != null) {
            appCompatImageView.setVisibility(8);
        }
        if (jsonObjectLIZIZ != null) {
            jsonElement2 = jsonObjectLIZIZ.get("should_hide_status_bar");
        } else {
            jsonElement2 = null;
        }
        if (LJJJJZI(jsonElement2)) {
            LJJJJJL();
        }
        if (jsonObjectLIZIZ != null && jsonObjectLIZIZ.has("enable_alpha_change")) {
            boolean zLJJJJZI = LJJJJZI(jsonObjectLIZIZ.get("enable_alpha_change"));
            this.S = zLJJJJZI;
            if (!zLJJJJZI) {
                if (!this.T) {
                    View view = this.C;
                    if (view != null) {
                        view.setVisibility(0);
                    }
                    View view2 = this.C;
                    if (view2 != null) {
                        view2.setAlpha(1.0f);
                    }
                }
                View view3 = this.D;
                if (view3 != null) {
                    view3.setVisibility(0);
                }
                View view4 = this.D;
                if (view4 != null) {
                    view4.setAlpha(1.0f);
                }
                setVisibility(0);
                setAlpha(1.0f);
            }
        }
        if (jsonObjectLIZIZ != null && jsonObjectLIZIZ.has("background_color")) {
            try {
                JsonElement jsonElement4 = jsonObjectLIZIZ.get("background_color");
                if (jsonElement4 != null && (asString2 = jsonElement4.getAsString()) != null && asString2.length() == 9) {
                    iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#" + ((Object) asString2.subSequence(7, 9)) + ((Object) asString2.subSequence(1, 7)));
                } else {
                    iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(asString2);
                }
                objCreateFailure = Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.p.new1.com3.poi38", "deawnav3actgr", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1873isSuccessimpl(objCreateFailure)) {
                int iIntValue = ((Number) objCreateFailure).intValue();
                View view5 = this.C;
                if (view5 != null) {
                    view5.setBackgroundColor(iIntValue);
                }
                View view6 = this.D;
                if (view6 != null) {
                    view6.setBackgroundColor(iIntValue);
                }
            }
        }
        if (jsonObjectLIZIZ != null && jsonObjectLIZIZ.has("poi_page_layout_style")) {
            JsonElement jsonElement5 = jsonObjectLIZIZ.get("poi_page_layout_style");
            if (jsonElement5 != null && jsonElement5.isJsonPrimitive()) {
                asString3 = jsonElement5.getAsString();
                Intrinsics.checkNotNullExpressionValue(asString3, "{\n            jsonElement.asString\n        }");
            }
            if (Intrinsics.areEqual(asString3, ProfileManager.VERSION)) {
                this.V = ProfileManager.VERSION;
                LJJJJJL();
                setTranslationY(-this.w);
            }
        }
        this.W = true;
    }

    public final void setPageLayoutStyle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.V = str;
    }

    public static Drawable LJJJJIZL(PoiQuickPageNavigationBar poiQuickPageNavigationBar) {
        C1909310zfy c1909310zfy = C1909310zfy.LIZIZ;
        poiQuickPageNavigationBar.getClass();
        return C835750Wji.LIZ(new ALambdaS0S0201001_37(c1909310zfy, 0.0f, poiQuickPageNavigationBar, R.color.__res_0x7f060183, 1));
    }

    public final void LJJJJLL(float f) {
        if (!this.S) {
            return;
        }
        if (f == 0.0f) {
            setVisibility(4);
        } else {
            setVisibility(0);
            setAlpha(f);
        }
    }

    public final boolean LJJJJZI(JsonElement jsonElement) {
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
            CatcherTrace.reportThrowable(e, "c.b.lo.p.new1.com3.poi38", "safgboo", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onBackBtnClickEvent(C207548163j event) {
        Intrinsics.checkNotNullParameter(event, "event");
        PoiBundle poiBundle = this.y;
        if (poiBundle == null || !TextUtils.equals(event.LIZ, poiBundle.sessionId)) {
            return;
        }
        getDataCenter().LJFF().setValue(Boolean.TRUE);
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
                CatcherTrace.reportThrowable(e, "c.b.lo.p.new1.com3.poi38", "com_bytedance_locallife_poi_newdetail_component_PoiQuickPageNavigationBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setHeaderIconColor(boolean z) {
        String str;
        AppCompatImageView appCompatImageView;
        Drawable drawable;
        if (z) {
            str = "#161823";
        } else {
            str = "#F0FFFFFF";
        }
        int iLIZIZ = C1345910l1G.LIZIZ(str);
        if (Intrinsics.areEqual(this.L, Boolean.valueOf(z))) {
            return;
        }
        if ((!this.I || z) && (appCompatImageView = this.E) != null && (drawable = appCompatImageView.getDrawable()) != null) {
            this.L = Boolean.valueOf(z);
            DrawableCompat.setTint(drawable, iLIZIZ);
        }
    }

    public final void LJJJJJ(float f) {
        View view;
        if (!this.S) {
            return;
        }
        if (f == 0.0f) {
            if (!this.T && (view = this.C) != null) {
                view.setVisibility(4);
            }
            View view2 = this.D;
            if (view2 != null) {
                view2.setVisibility(4);
            }
        } else {
            if (!this.T) {
                View view3 = this.C;
                if (view3 != null) {
                    view3.setVisibility(0);
                }
                View view4 = this.C;
                if (view4 != null) {
                    view4.setAlpha(f);
                }
            }
            View view5 = this.D;
            if (view5 != null) {
                view5.setVisibility(0);
            }
            View view6 = this.D;
            if (view6 != null) {
                view6.setAlpha(f);
            }
        }
        if (this.f8043J != 3) {
            C1911920zkB.LIZ(this, f);
        }
    }

    public final void LJJJJLI(boolean z) {
        if (z) {
            if (!this.B) {
                int iDip2Px = (int) UIUtils.dip2Px(getContext(), 4.0f);
                AppCompatImageView appCompatImageView = this.E;
                if (appCompatImageView != null) {
                    appCompatImageView.setPadding(iDip2Px, iDip2Px, iDip2Px, iDip2Px);
                }
                AppCompatImageView appCompatImageView2 = this.E;
                if (appCompatImageView2 != null) {
                    appCompatImageView2.setBackground(null);
                }
                this.B = !this.B;
                return;
            }
            return;
        }
        if (!this.B) {
            return;
        }
        int iDip2Px2 = (int) UIUtils.dip2Px(getContext(), 6.0f);
        AppCompatImageView appCompatImageView3 = this.E;
        if (appCompatImageView3 != null) {
            appCompatImageView3.setPadding(iDip2Px2, iDip2Px2, iDip2Px2, iDip2Px2);
        }
        AppCompatImageView appCompatImageView4 = this.E;
        if (appCompatImageView4 != null) {
            appCompatImageView4.setBackground(LJJJJIZL(this));
        }
        this.B = !this.B;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C207542163d event) {
        String str;
        PoiStruct poiStruct;
        String str2;
        String str3;
        String str4;
        HashMap<String, String> map;
        HashMap<String, String> map2;
        HashMap<String, String> map3;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        String str17;
        String str18;
        String str19;
        String str20;
        String str21;
        String str22;
        PoiStruct poiStruct2;
        ShareInfo shareInfo;
        String lifeShareExt;
        HashMap<String, String> map4;
        HashMap<String, String> map5;
        HashMap<String, String> map6;
        Intrinsics.checkNotNullParameter(event, "event");
        String str23 = event.LIZ;
        PoiBundle poiBundle = this.y;
        String str24 = null;
        if (poiBundle != null) {
            str = poiBundle.sessionId;
        } else {
            str = null;
        }
        if (TextUtils.equals(str23, str)) {
            Activity activityLIZ = C096Q.LIZ(this);
            PoiDetail poiDetail = this.x;
            if (poiDetail != null) {
                poiStruct = poiDetail.poiStruct;
            } else {
                poiStruct = null;
            }
            if (poiStruct != null && activityLIZ != null) {
                String str25 = this.z;
                if (str25 != null) {
                    HostServiceUtilsKt.LJJJJLL().LJJJJZI(activityLIZ, str25, this.y, event.LIZIZ);
                }
                C1909230zfq c1909230zfq = new C1909230zfq();
                c1909230zfq.LJ("label", "poi_page");
                PoiBundle poiBundle2 = this.y;
                if (poiBundle2 != null) {
                    str5 = poiBundle2.poiId;
                } else {
                    str5 = null;
                }
                c1909230zfq.LJ("poi_id", str5);
                Map<String, String> map7 = c1909230zfq.LIZ;
                Intrinsics.checkNotNullExpressionValue(map7, "newBuilder()\n           …               .builder()");
                C1015280cPz.LIZJ("click_share_button", map7);
                C1909230zfq c1909230zfq2 = new C1909230zfq();
                c1909230zfq2.LJ("enter_from", "poi_page");
                PoiBundle poiBundle3 = this.y;
                if (poiBundle3 != null) {
                    str6 = poiBundle3.previousEnterFrom;
                } else {
                    str6 = null;
                }
                c1909230zfq2.LJ("previous_enter_from", str6);
                PoiBundle poiBundle4 = this.y;
                if (poiBundle4 != null) {
                    str7 = poiBundle4.backendType;
                } else {
                    str7 = null;
                }
                c1909230zfq2.LJ("poi_backend_type", str7);
                PoiBundle poiBundle5 = this.y;
                if (poiBundle5 != null) {
                    str8 = poiBundle5.poiId;
                } else {
                    str8 = null;
                }
                c1909230zfq2.LJ("poi_id", str8);
                PoiBundle poiBundle6 = this.y;
                if (poiBundle6 != null) {
                    str9 = poiBundle6.poiType;
                } else {
                    str9 = null;
                }
                c1909230zfq2.LJ("poi_type", str9);
                PoiBundle poiBundle7 = this.y;
                if (poiBundle7 != null) {
                    str10 = poiBundle7.awemeid;
                } else {
                    str10 = null;
                }
                c1909230zfq2.LJ("group_id", str10);
                PoiBundle poiBundle8 = this.y;
                if (poiBundle8 != null) {
                    str11 = poiBundle8.authorId;
                } else {
                    str11 = null;
                }
                c1909230zfq2.LJ("author_id", str11);
                PoiBundle poiBundle9 = this.y;
                if (poiBundle9 == null || (str12 = poiBundle9.serviceType) == null) {
                    str12 = "";
                }
                c1909230zfq2.LJ("service_type", str12);
                PoiBundle poiBundle10 = this.y;
                if (poiBundle10 != null) {
                    str13 = poiBundle10.enterId;
                } else {
                    str13 = null;
                }
                c1909230zfq2.LJ("poi_enter_id", str13);
                PoiBundle poiBundle11 = this.y;
                if (poiBundle11 != null) {
                    str14 = poiBundle11.from;
                } else {
                    str14 = null;
                }
                c1909230zfq2.LJ("poi_enter_page", str14);
                PoiBundle poiBundle12 = this.y;
                if (poiBundle12 != null) {
                    str15 = poiBundle12.from;
                } else {
                    str15 = null;
                }
                c1909230zfq2.LJ("previous_page", str15);
                c1909230zfq2.LJ("enter_method", "click_button");
                PoiBundle poiBundle13 = this.y;
                if (poiBundle13 != null && (map6 = poiBundle13.adParams) != null) {
                    str16 = map6.get("creative_id");
                } else {
                    str16 = null;
                }
                c1909230zfq2.LJ("cid", str16);
                PoiBundle poiBundle14 = this.y;
                if (poiBundle14 != null && (map5 = poiBundle14.adParams) != null) {
                    str17 = map5.get("log_extra");
                } else {
                    str17 = null;
                }
                c1909230zfq2.LJ("log_extra", str17);
                PoiBundle poiBundle15 = this.y;
                if (poiBundle15 != null && (map4 = poiBundle15.adParams) != null) {
                    str18 = map4.get("is_other_channel");
                } else {
                    str18 = null;
                }
                c1909230zfq2.LJ("is_other_channel", str18);
                InterfaceC207658167p interfaceC207658167pLJIILL = HostServiceUtilsKt.LJIILL();
                PoiBundle poiBundle16 = this.y;
                if (poiBundle16 != null) {
                    str19 = poiBundle16.cityCode;
                } else {
                    str19 = null;
                }
                if (interfaceC207658167pLJIILL.LIZ(str19)) {
                    str20 = ProfileManager.VERSION;
                } else {
                    str20 = "0";
                }
                c1909230zfq2.LJ("poi_device_samecity", str20);
                PoiDetail poiDetail2 = this.x;
                if (poiDetail2 != null && (poiStruct2 = poiDetail2.poiStruct) != null && (shareInfo = poiStruct2.shareInfo) != null && (lifeShareExt = shareInfo.getLifeShareExt()) != null) {
                    c1909230zfq2.LIZLLL("life_share_ext", lifeShareExt);
                }
                C1015820cQr.LIZIZ(c1909230zfq2, this, "c20487.d4629");
                C1015280cPz.LIZ(c1909230zfq2, EventType.CLICK);
                Map<String, String> map8 = c1909230zfq2.LIZ;
                Intrinsics.checkNotNullExpressionValue(map8, "newBuilder()\n           …               .builder()");
                C1907050zcK.LIZ(this, "click_share_poi_button", map8);
                HostServiceUtilsKt.LJJJLZIJ().LIZ();
                C160N c160nLIZ = HostServiceUtilsKt.LJII().LIZ();
                if (c160nLIZ != null) {
                    Context context = getContext();
                    PoiBundle poiBundle17 = this.y;
                    if (poiBundle17 != null) {
                        str21 = poiBundle17.awemeid;
                        str22 = poiBundle17.poiId;
                    } else {
                        str21 = null;
                        str22 = null;
                    }
                    c160nLIZ.LIZLLL(context, str21, str22);
                }
            }
            C160N c160nLIZ2 = HostServiceUtilsKt.LJII().LIZ();
            if (c160nLIZ2 != null) {
                PoiBundle poiBundle18 = this.y;
                if (poiBundle18 != null && (map3 = poiBundle18.adParams) != null) {
                    str2 = map3.get("creative_id");
                } else {
                    str2 = null;
                }
                PoiBundle poiBundle19 = this.y;
                if (poiBundle19 != null && (map2 = poiBundle19.adParams) != null) {
                    str3 = map2.get("log_extra");
                } else {
                    str3 = null;
                }
                PoiBundle poiBundle20 = this.y;
                if (poiBundle20 != null && (map = poiBundle20.adParams) != null) {
                    str4 = map.get("group_id");
                } else {
                    str4 = null;
                }
                PoiBundle poiBundle21 = this.y;
                if (poiBundle21 != null) {
                    str24 = poiBundle21.adExtraData;
                }
                c160nLIZ2.LIZIZ("poi_share_click", "poi_share", str2, str3, str4, str24);
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C207549163k event) {
        String str;
        C1909010zfU model;
        AnonymousClass1641 anonymousClass1641LIZJ;
        String str2;
        String strLJII;
        Integer numValueOf;
        String str3;
        String str4;
        AnonymousClass1641 anonymousClass1641LIZJ2;
        List<C0WZ5> listLIZ;
        String strLJII2;
        AnonymousClass1641 anonymousClass1641LIZJ3;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String strLJII3;
        AnonymousClass1641 anonymousClass1641LIZJ4;
        Intrinsics.checkNotNullParameter(event, "event");
        String str10 = event.LIZ;
        PoiBundle poiBundle = this.y;
        if (poiBundle != null) {
            str = poiBundle.sessionId;
        } else {
            str = null;
        }
        if (TextUtils.equals(str10, str)) {
            DuxPopover duxPopover = this.M;
            if ((duxPopover == null || !duxPopover.isShowing()) && (model = getModel()) != null && (anonymousClass1641LIZJ = model.LIZJ()) != null) {
                Activity activityLIZ = C096Q.LIZ(this);
                if (activityLIZ != null && (listLIZ = anonymousClass1641LIZJ.LIZ()) != null && this.M == null) {
                    PoiBundle poiBundle2 = this.y;
                    C1909010zfU model2 = getModel();
                    if (model2 != null && (anonymousClass1641LIZJ3 = model2.LIZJ()) != null) {
                        strLJII2 = anonymousClass1641LIZJ3.LJII();
                    } else {
                        strLJII2 = null;
                    }
                    C20744315zi c20744315zi = new C20744315zi(activityLIZ, listLIZ, poiBundle2, strLJII2, new InterfaceC20744215zh() { // from class: X.10H2
                        @Override // X.InterfaceC20744215zh
                        public final void LIZ() {
                            DuxPopover duxPopover2 = this.LIZ.M;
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
                    this.M = duxPopoverBuild;
                    if (duxPopoverBuild != null) {
                        duxPopoverBuild.setFocusable(true);
                    }
                    DuxPopover duxPopover2 = this.M;
                    if (duxPopover2 != null) {
                        duxPopover2.setEnableAutoDismiss(false);
                    }
                    this.N = c20744315zi.getMobValueOptionList();
                }
                DuxPopover duxPopover3 = this.M;
                View view = this.A;
                if (duxPopover3 != null && view != null) {
                    PopoverHelper.LIZ.autoOffsetShow(duxPopover3, view, 80, true, 0, 0);
                    String str11 = this.N;
                    PoiBundle poiBundle3 = this.y;
                    C1909230zfq c1909230zfq = new C1909230zfq();
                    c1909230zfq.LJ("enter_from", "poi_page");
                    PoiBundle poiBundle4 = this.y;
                    if (poiBundle4 != null) {
                        str2 = poiBundle4.previousPageExtra;
                    } else {
                        str2 = null;
                    }
                    c1909230zfq.LJ("previous_page", str2);
                    c1909230zfq.LJ("option_list", str11);
                    C1909010zfU model3 = getModel();
                    if (model3 != null && (anonymousClass1641LIZJ2 = model3.LIZJ()) != null) {
                        strLJII = anonymousClass1641LIZJ2.LJII();
                    } else {
                        strLJII = null;
                    }
                    c1909230zfq.LJ("user_type", strLJII);
                    PoiBundle poiBundle5 = this.y;
                    if (poiBundle5 != null) {
                        numValueOf = Integer.valueOf(poiBundle5.poiPicStatus);
                    } else {
                        numValueOf = null;
                    }
                    c1909230zfq.LIZJ(numValueOf, "poi_pic_status");
                    PoiBundle poiBundle6 = this.y;
                    if (poiBundle6 != null) {
                        str3 = poiBundle6.enterId;
                    } else {
                        str3 = null;
                    }
                    c1909230zfq.LJ("poi_enter_id", str3);
                    PoiBundle poiBundle7 = this.y;
                    if (poiBundle7 != null) {
                        str4 = poiBundle7.poiId;
                    } else {
                        str4 = null;
                    }
                    c1909230zfq.LJ("poi_id", str4);
                    C1908660zev.LIZIZ(poiBundle3, "poi_more_option_show", c1909230zfq);
                }
            }
            PoiBundle poiBundle8 = this.y;
            C1909230zfq c1909230zfq2 = new C1909230zfq();
            c1909230zfq2.LJ("enter_from", "poi_page");
            PoiBundle poiBundle9 = this.y;
            if (poiBundle9 != null) {
                str5 = poiBundle9.previousPageExtra;
            } else {
                str5 = null;
            }
            c1909230zfq2.LJ("previous_page", str5);
            PoiBundle poiBundle10 = this.y;
            if (poiBundle10 == null || (str6 = poiBundle10.enterId) == null) {
                str6 = "";
            }
            c1909230zfq2.LJ("poi_enter_id", str6);
            PoiBundle poiBundle11 = this.y;
            if (poiBundle11 != null) {
                str7 = poiBundle11.searchParams;
            } else {
                str7 = null;
            }
            c1909230zfq2.LJ("search_params", str7);
            PoiBundle poiBundle12 = this.y;
            if (poiBundle12 != null) {
                str8 = poiBundle12.poiId;
            } else {
                str8 = null;
            }
            c1909230zfq2.LJ("poi_id", str8);
            PoiBundle poiBundle13 = this.y;
            if (poiBundle13 != null) {
                str9 = poiBundle13.from;
            } else {
                str9 = null;
            }
            c1909230zfq2.LJ("poi_enter_page", str9);
            C1909010zfU model4 = getModel();
            if (model4 != null && (anonymousClass1641LIZJ4 = model4.LIZJ()) != null) {
                strLJII3 = anonymousClass1641LIZJ4.LJII();
            } else {
                strLJII3 = null;
            }
            c1909230zfq2.LJ("user_type", strLJII3);
            C1015820cQr.LIZIZ(c1909230zfq2, this, "c20487.d8351");
            C1015280cPz.LIZ(c1909230zfq2, EventType.CLICK);
            C1908660zev.LIZIZ(poiBundle8, "click_poi_more_button", c1909230zfq2);
        }
    }

    public final void LJJJLIIL(boolean z, boolean z2) {
        if (this.K == z) {
            return;
        }
        if (!z2 && this.H && !z) {
            return;
        }
        this.K = z;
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiQuickPageNavigationBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.w = UIUtils.getStatusBarHeight(context);
        this.N = "";
        this.S = true;
        this.V = "0";
    }
}
