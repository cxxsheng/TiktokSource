package com.ss.android.ugc.aweme.newdetail.component;

import X.C0W7D;
import X.C0WZ2;
import X.C0WZ3;
import X.C0WZ4;
import X.C0XNL;
import X.C1019590cWw;
import X.C1909180zfl;
import X.C1909390zg6;
import X.C1909810zgm;
import X.C1911910zkA;
import X.C207539163a;
import X.C207545163g;
import X.C207548163j;
import X.C207549163k;
import X.C207564163z;
import X.C2320308wI;
import X.InterfaceC1915360zpj;
import X.InterfaceC207541163c;
import Y.ACallableS25S1100000_42;
import Y.ACallableS429S0100000_42;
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
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.drawable.DrawableDslKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.popover.PopoverHelper;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.model.poi.resp.PoiServerAbmap;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.newdetail.widget.lynx.PoiSimpleLynxView;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiDetail;
import com.ss.android.ugc.aweme.poi.model.PoiExtension;
import com.ss.android.ugc.aweme.poi.model.PoiPhoto;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import defpackage.v2;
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
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class PoiQuickPageNavigationBar extends BaseDitoView<C1909180zfl> {
    public static final /* synthetic */ int W = 0;
    public boolean A;
    public View B;
    public View C;
    public AppCompatImageView D;
    public PoiSimpleLynxView E;
    public FrameLayout F;
    public boolean G;
    public boolean H;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f11427J;
    public Boolean K;
    public DuxPopover L;
    public String M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public int f11428O;
    public int P;
    public Function1<? super Integer, Unit> Q;
    public boolean R;
    public boolean S;
    public int T;
    public String U;
    public boolean V;
    public InterfaceC207541163c v;
    public final int w;
    public PoiDetail x;
    public PoiBundle y;
    public View z;

    public final String getPageLayoutStyle() {
        return this.U;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onDestroy() {
        super.onDestroy();
        PoiSimpleLynxView poiSimpleLynxView = this.E;
        if (poiSimpleLynxView != null) {
            poiSimpleLynxView.LJ();
        }
        EventBusWrapper.unregister(this);
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void LJJJJI() {
        String str;
        DitoViewModel ditoViewModel = getDitoViewModel();
        C1909180zfl model = getModel();
        if (model != null) {
            str = model.LIZIZ.LIZIZ;
        } else {
            str = null;
        }
        C1019590cWw.LIZ(ditoViewModel, str, new ALambdaS926S0100000_42(this, 334));
    }

    public final void LJJJLZIJ() {
        int iDip2Px = (int) UIUtils.dip2Px(getContext(), 6.0f);
        AppCompatImageView appCompatImageView = this.D;
        if (appCompatImageView != null) {
            appCompatImageView.setPadding(iDip2Px, iDip2Px, iDip2Px, iDip2Px);
        }
        AppCompatImageView appCompatImageView2 = this.D;
        if (appCompatImageView2 != null) {
            appCompatImageView2.setBackground(LJJJJZI(this));
        }
    }

    public final void LJJJLL() {
        ViewGroup.LayoutParams layoutParams;
        View view = this.B;
        if (view != null) {
            view.setVisibility(8);
        }
        FrameLayout frameLayout = this.F;
        if (frameLayout != null && (layoutParams = frameLayout.getLayoutParams()) != null) {
            if (this.T == 0) {
                this.T = layoutParams.height + this.w;
            }
            layoutParams.height = this.T;
            FrameLayout frameLayout2 = this.F;
            if (frameLayout2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, layoutParams);
            }
        }
        this.S = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01bc  */
    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate() {
        /*
            Method dump skipped, instructions count: 457
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.newdetail.component.PoiQuickPageNavigationBar.onCreate():void");
    }

    public final void LJJLI() {
        int poiDetailHeadOptV2;
        InterfaceC207541163c c207545163g;
        String asString;
        PoiDetail poiDetail;
        PoiExtension poiExtension;
        String str;
        List<PoiPhoto> list;
        JsonObject jsonObjectLIZIZ;
        JsonElement jsonElement;
        JsonElement jsonElement2;
        Object objCreateFailure;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        AppCompatImageView appCompatImageView;
        C207564163z c207564163zLIZJ;
        String string;
        String str2;
        InterfaceC1915360zpj interfaceC1915360zpjLIZ;
        C207564163z c207564163zLIZJ2;
        JsonObject jsonObjectLIZIZ2;
        C207564163z c207564163zLIZJ3;
        JsonObject jsonObjectLIZIZ3;
        JsonElement jsonElement3;
        InterfaceC207541163c interfaceC207541163c;
        C207564163z c207564163zLIZJ4;
        PoiServerAbmap poiServerAbmap;
        super.LJJJJI();
        if (this.V) {
            return;
        }
        PoiDetail poiDetail2 = this.x;
        if (poiDetail2 != null && (poiServerAbmap = poiDetail2.abMap) != null) {
            poiDetailHeadOptV2 = poiServerAbmap.getPoiDetailHeadOptV2();
        } else {
            poiDetailHeadOptV2 = 0;
        }
        this.I = poiDetailHeadOptV2;
        C1909180zfl model = getModel();
        String asString2 = null;
        if ((model == null || (c207564163zLIZJ4 = model.LIZJ()) == null || c207564163zLIZJ4.LJI() == null) && this.I == 4) {
            c207545163g = new C207539163a(this);
        } else {
            c207545163g = new C207545163g(this);
        }
        this.v = c207545163g;
        c207545163g.LIZJ(getModel());
        C1909810zgm value = getDataCenter().LJIJJLI().getValue();
        if (value != null && (interfaceC207541163c = this.v) != null) {
            interfaceC207541163c.LIZIZ(value);
        }
        try {
            C1909180zfl model2 = getModel();
            if (model2 != null && (c207564163zLIZJ3 = model2.LIZJ()) != null && (jsonObjectLIZIZ3 = c207564163zLIZJ3.LIZIZ()) != null && (jsonElement3 = jsonObjectLIZIZ3.get("lynx_url")) != null) {
                asString = jsonElement3.getAsString();
            } else {
                asString = null;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.com3.poi38", "rea1bid", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
            asString = null;
        }
        int i = this.I;
        if ((i == 0 || i == 1) && (poiDetail = this.x) != null && (poiExtension = poiDetail.poiExtension) != null && (((str = poiExtension.favoriteRestaurantUrl) == null || str.length() == 0) && ((list = poiExtension.photos) == null || list.isEmpty()))) {
            int i2 = this.I;
            if (i2 == 0) {
                this.G = true;
                this.H = true;
                setHeaderIconColor(true);
                LJJLIIIJ(true, false);
            } else if (i2 == 1) {
                this.G = true;
                LJJLIIIJ(true, false);
            }
        }
        PoiSimpleLynxView poiSimpleLynxView = this.E;
        if (poiSimpleLynxView != null) {
            poiSimpleLynxView.LJIIIIZZ(true, this);
        }
        PoiSimpleLynxView poiSimpleLynxView2 = this.E;
        String asString3 = "";
        if (poiSimpleLynxView2 != null) {
            C1909180zfl model3 = getModel();
            if (model3 != null && (c207564163zLIZJ2 = model3.LIZJ()) != null && (jsonObjectLIZIZ2 = c207564163zLIZJ2.LIZIZ()) != null) {
                string = jsonObjectLIZIZ2.toString();
            } else {
                string = null;
            }
            PoiBundle poiBundle = this.y;
            if (poiBundle != null) {
                str2 = poiBundle.sessionId;
            } else {
                str2 = null;
            }
            Pair[] pairArr = new Pair[2];
            String str3 = getDitoViewModel().y.get("dito_trace_session_id");
            if (str3 == null) {
                str3 = "";
            }
            pairArr[0] = TuplesKt.to("trace_session_id", str3);
            pairArr[1] = TuplesKt.to("font_scale", String.valueOf(LargeFontModeService.LIZ().getCurrentFontScale()));
            Map<String, String> mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
            InterfaceC207541163c interfaceC207541163c2 = this.v;
            if (interfaceC207541163c2 != null) {
                interfaceC1915360zpjLIZ = interfaceC207541163c2.LIZ();
            } else {
                interfaceC1915360zpjLIZ = null;
            }
            poiSimpleLynxView2.LIZ(asString, string, str2, mapMapOf, interfaceC1915360zpjLIZ);
        }
        C1909180zfl model4 = getModel();
        if (model4 != null && (c207564163zLIZJ = model4.LIZJ()) != null) {
            jsonObjectLIZIZ = c207564163zLIZJ.LIZIZ();
        } else {
            jsonObjectLIZIZ = null;
        }
        if (jsonObjectLIZIZ != null) {
            jsonElement = jsonObjectLIZIZ.get("should_hide_native_back_btn");
        } else {
            jsonElement = null;
        }
        if (LJJLIIIIJ(jsonElement) && (appCompatImageView = this.D) != null) {
            appCompatImageView.setVisibility(8);
        }
        if (jsonObjectLIZIZ != null) {
            jsonElement2 = jsonObjectLIZIZ.get("should_hide_status_bar");
        } else {
            jsonElement2 = null;
        }
        if (LJJLIIIIJ(jsonElement2)) {
            LJJJLL();
        }
        if (jsonObjectLIZIZ != null && jsonObjectLIZIZ.has("enable_alpha_change")) {
            boolean zLJJLIIIIJ = LJJLIIIIJ(jsonObjectLIZIZ.get("enable_alpha_change"));
            this.R = zLJJLIIIIJ;
            if (!zLJJLIIIIJ) {
                if (!this.S) {
                    View view = this.B;
                    if (view != null) {
                        view.setVisibility(0);
                    }
                    View view2 = this.B;
                    if (view2 != null) {
                        view2.setAlpha(1.0f);
                    }
                }
                View view3 = this.C;
                if (view3 != null) {
                    view3.setVisibility(0);
                }
                View view4 = this.C;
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
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.new1.com3.poi38", "deawnav3actgr", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1873isSuccessimpl(objCreateFailure)) {
                int iIntValue = ((Number) objCreateFailure).intValue();
                View view5 = this.B;
                if (view5 != null) {
                    view5.setBackgroundColor(iIntValue);
                }
                View view6 = this.C;
                if (view6 != null) {
                    view6.setBackgroundColor(iIntValue);
                }
            }
        }
        if (jsonObjectLIZIZ != null && jsonObjectLIZIZ.has("poi_page_layout_style")) {
            JsonElement jsonElement5 = jsonObjectLIZIZ.get("poi_page_layout_style");
            if (jsonElement5 != null && jsonElement5.isJsonPrimitive()) {
                asString3 = jsonElement5.getAsString();
                Intrinsics.checkNotNull(asString3);
            }
            if (Intrinsics.areEqual(asString3, ProfileManager.VERSION)) {
                this.U = ProfileManager.VERSION;
                LJJJLL();
                setTranslationY(-this.w);
            }
        }
        this.V = true;
    }

    public final void setPageLayoutStyle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.U = str;
    }

    public static Drawable LJJJJZI(PoiQuickPageNavigationBar poiQuickPageNavigationBar) {
        C1909390zg6 c1909390zg6 = C1909390zg6.LIZ;
        poiQuickPageNavigationBar.getClass();
        return DrawableDslKt.shapeDrawable(new ALambdaS0S0201001_37(c1909390zg6, 0.0f, poiQuickPageNavigationBar, R.color.__res_0x7f060183, 2));
    }

    public final void LJJL(float f) {
        if (!this.R) {
            return;
        }
        if (f == 0.0f) {
            setVisibility(4);
        } else {
            setVisibility(0);
            setAlpha(f);
        }
    }

    public final boolean LJJLIIIIJ(JsonElement jsonElement) {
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.com3.poi38", "safgboo", "java/lang/Exception", ProfileManager.VERSION);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.com3.poi38", "com_ss_android_ugc_aweme_newdetail_component_PoiQuickPageNavigationBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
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
        int iLIZ = C0W7D.LIZ(str);
        if (Intrinsics.areEqual(this.K, Boolean.valueOf(z))) {
            return;
        }
        if ((!this.H || z) && (appCompatImageView = this.D) != null && (drawable = appCompatImageView.getDrawable()) != null) {
            this.K = Boolean.valueOf(z);
            DrawableCompat.setTint(drawable, iLIZ);
        }
    }

    public final void LJJJLIIL(float f) {
        View view;
        if (!this.R) {
            return;
        }
        if (f == 0.0f) {
            if (!this.S && (view = this.B) != null) {
                view.setVisibility(4);
            }
            View view2 = this.C;
            if (view2 != null) {
                view2.setVisibility(4);
            }
        } else {
            if (!this.S) {
                View view3 = this.B;
                if (view3 != null) {
                    view3.setVisibility(0);
                }
                View view4 = this.B;
                if (view4 != null) {
                    view4.setAlpha(f);
                }
            }
            View view5 = this.C;
            if (view5 != null) {
                view5.setVisibility(0);
            }
            View view6 = this.C;
            if (view6 != null) {
                view6.setAlpha(f);
            }
        }
        if (this.I != 3) {
            C1911910zkA.LIZ(this, f);
        }
    }

    public final void LJJJZ(boolean z) {
        if (z) {
            if (!this.A) {
                int iDip2Px = (int) UIUtils.dip2Px(getContext(), 4.0f);
                AppCompatImageView appCompatImageView = this.D;
                if (appCompatImageView != null) {
                    appCompatImageView.setPadding(iDip2Px, iDip2Px, iDip2Px, iDip2Px);
                }
                AppCompatImageView appCompatImageView2 = this.D;
                if (appCompatImageView2 != null) {
                    appCompatImageView2.setBackground(null);
                }
                this.A = !this.A;
                return;
            }
            return;
        }
        if (!this.A) {
            return;
        }
        int iDip2Px2 = (int) UIUtils.dip2Px(getContext(), 6.0f);
        AppCompatImageView appCompatImageView3 = this.D;
        if (appCompatImageView3 != null) {
            appCompatImageView3.setPadding(iDip2Px2, iDip2Px2, iDip2Px2, iDip2Px2);
        }
        AppCompatImageView appCompatImageView4 = this.D;
        if (appCompatImageView4 != null) {
            appCompatImageView4.setBackground(LJJJJZI(this));
        }
        this.A = !this.A;
    }

    /* JADX WARN: Type inference failed for: r12v0, types: [X.0WdE] */
    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C207549163k event) {
        String str;
        C1909180zfl model;
        C207564163z c207564163zLIZJ;
        List<C0WZ3> listLIZ;
        C207564163z c207564163zLIZJ2;
        Intrinsics.checkNotNullParameter(event, "event");
        String str2 = event.LIZ;
        PoiBundle poiBundle = this.y;
        String strLJII = null;
        if (poiBundle != null) {
            str = poiBundle.sessionId;
        } else {
            str = null;
        }
        if (TextUtils.equals(str2, str)) {
            DuxPopover duxPopover = this.L;
            if ((duxPopover == null || !duxPopover.isShowing()) && (model = getModel()) != null && (c207564163zLIZJ = model.LIZJ()) != null) {
                Activity activityLIZ = C2320308wI.LIZ(this);
                if (activityLIZ != null && (listLIZ = c207564163zLIZJ.LIZ()) != null && this.L == null) {
                    PoiBundle poiBundle2 = this.y;
                    C1909180zfl model2 = getModel();
                    if (model2 != null && (c207564163zLIZJ2 = model2.LIZJ()) != null) {
                        strLJII = c207564163zLIZJ2.LJII();
                    }
                    C0WZ2 c0wz2 = new C0WZ2(activityLIZ, listLIZ, poiBundle2, strLJII, new C0WZ4() { // from class: X.0WdE
                        @Override // X.C0WZ4
                        public final void LIZ() {
                            DuxPopover duxPopover2 = this.LIZ.L;
                            if (duxPopover2 != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover2);
                            }
                        }
                    });
                    DuxPopover.Builder builder = new DuxPopover.Builder(activityLIZ);
                    builder.setUseDefaultView(false);
                    builder.setView(c0wz2);
                    int iDip2Px = (int) UIUtils.dip2Px(activityLIZ, 106.0f);
                    int iDip2Px2 = (int) UIUtils.dip2Px(activityLIZ, c0wz2.getPopHeight());
                    int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f06023d);
                    builder.setBgColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                    builder.LJJIIZI = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
                    builder.LIZJ(iDip2Px);
                    builder.LIZIZ(iDip2Px2);
                    DuxPopover duxPopoverBuild = builder.build();
                    this.L = duxPopoverBuild;
                    if (duxPopoverBuild != null) {
                        duxPopoverBuild.setFocusable(true);
                    }
                    DuxPopover duxPopover2 = this.L;
                    if (duxPopover2 != null) {
                        duxPopover2.setEnableAutoDismiss(false);
                    }
                    this.M = c0wz2.getMobValueOptionList();
                }
                DuxPopover duxPopover3 = this.L;
                View view = this.z;
                if (duxPopover3 != null && view != null) {
                    PopoverHelper.LIZ.autoOffsetShow(duxPopover3, view, 80, true, 0, 0);
                    Task.call(new ACallableS25S1100000_42(this, this.M, 2), MobClickHelper.getExecutorService());
                }
            }
            Task.call(new ACallableS429S0100000_42(this, 12), MobClickHelper.getExecutorService());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0171  */
    @org.greenrobot.eventbus.Subscribe(threadMode = org.greenrobot.eventbus.ThreadMode.MAIN)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onEvent(X.C207542163d r21) {
        /*
            Method dump skipped, instructions count: 611
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.newdetail.component.PoiQuickPageNavigationBar.onEvent(X.163d):void");
    }

    public final void LJJLIIIJ(boolean z, boolean z2) {
        if (this.f11427J == z) {
            return;
        }
        if (!z2 && this.G && !z) {
            return;
        }
        this.f11427J = z;
        Activity activityLIZ = C2320308wI.LIZ(this);
        if (activityLIZ != null) {
            ImmersionBar immersionBarWith = ImmersionBar.with(activityLIZ);
            immersionBarWith.statusBarDarkFont(z);
            immersionBarWith.init();
            MutableLiveData mutableLiveDataLJJJJZ = getDataCenter().LJJJJZ(1, "status_bar_font_dark");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("status_bar_font_dark", z);
            mutableLiveDataLJJJJZ.setValue(jSONObject);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiQuickPageNavigationBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.w = UIUtils.getStatusBarHeight(context);
        this.M = "";
        this.R = true;
        this.U = "0";
    }
}
