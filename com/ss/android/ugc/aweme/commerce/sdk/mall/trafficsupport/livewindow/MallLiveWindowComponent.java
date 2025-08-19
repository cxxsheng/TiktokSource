package com.ss.android.ugc.aweme.commerce.sdk.mall.trafficsupport.livewindow;

import X.C01ZB;
import X.C028B;
import X.C07F3;
import X.C0NA0;
import X.C0NE9;
import X.C0NF0;
import X.C0NFD;
import X.C0NH2;
import X.C0NH3;
import X.C1027390cjW;
import X.C1752906my;
import X.C589700Mxp;
import X.C591750N2s;
import X.C594930NEy;
import X.InterfaceC594940NEz;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.adapter.api.FloatExtra;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.IVideoFloatWindowAdapter;
import com.bytedance.android.ec.adapter.api.UserCustomJump;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.commerce.sdk.mall.trafficsupport.livewindow.MallLiveWindowComponent;
import java.net.URLDecoder;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class MallLiveWindowComponent implements C0NE9 {
    public static final /* synthetic */ int LJIILL = 0;
    public final InterfaceC594940NEz LIZ;
    public final String LIZIZ;
    public final Fragment LIZJ;
    public boolean LIZLLL;
    public final Map<String, String> LJ;
    public final Lazy LJFF;
    public boolean LJI;
    public String LJII;
    public String LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public int LJIIJJI;
    public final C0NA0 LJIIL;
    public final C594930NEy LJIILIIL;
    public final C0NF0 LJIILJJIL;

    @Override // X.C0NE9
    public final void LIZ() {
    }

    static {
        new Object() { // from class: X.0NCV
        };
    }

    @Override // X.C0NE9
    public final void onCreate() {
        EventCenter.registerJsEventSubscriber("ec.paySuccessActionMall", this.LJIILIIL);
        EventCenter.registerJsEventSubscriber("closeInnerHalfPanel", this.LJIILJJIL);
    }

    public final void LJIIJ() {
        if (this.LJI) {
            String str = this.LJII;
            if (str == null) {
                str = "";
            }
            LJIILL(str);
        }
        if (!this.LJIIIZ && !this.LJIIJ) {
            LJIILIIL(false);
        }
        this.LJIIJ = false;
    }

    public final void LJIIL() {
        if (LIZJ() && !LIZIZ()) {
            LJIILJJIL(null, LJFF());
        }
    }

    @Override // X.C0NE9
    public final void onDestroy() {
        LJI(false);
        EventCenter.unregisterJsEventSubscriber("ec.paySuccessActionMall", this.LJIILIIL);
        EventCenter.unregisterJsEventSubscriber("closeInnerHalfPanel", this.LJIILJJIL);
    }

    public final boolean LIZIZ() {
        String string;
        Intent intent;
        Bundle extras;
        FragmentActivity activity = this.LIZJ.getActivity();
        String str = "";
        if (activity == null || (intent = activity.getIntent()) == null || (extras = intent.getExtras()) == null || (string = extras.getString("schema")) == null) {
            string = "";
        }
        if (!TextUtils.isEmpty(string)) {
            Uri uri = Uri.parse(string);
            Intrinsics.checkNotNull(uri);
            String strLJFF = C028B.LJFF(uri, "small_window_above_pay_success");
            if (strLJFF != null) {
                str = strLJFF;
            }
            return Intrinsics.areEqual(str, ProfileManager.VERSION);
        }
        return false;
    }

    public final String LIZLLL() {
        Intent intent;
        Bundle extras;
        FragmentActivity activity = this.LIZJ.getActivity();
        if (activity != null && (intent = activity.getIntent()) != null && (extras = intent.getExtras()) != null) {
            String string = extras.getString("schema");
            if (string == null) {
                string = "";
            }
            try {
                Uri uri = Uri.parse(string);
                Intrinsics.checkNotNull(uri);
                String strLJFF = C028B.LJFF(uri, "enter_from");
                if (strLJFF == null) {
                    return "";
                }
                return strLJFF;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.tra1.liv29.mal1", "genf", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return "";
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZJ() {
        /*
            Method dump skipped, instructions count: 254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.mall.trafficsupport.livewindow.MallLiveWindowComponent.LIZJ():boolean");
    }

    public final Map<String, String> LJFF() {
        Intent intent;
        Bundle extras;
        JSONObject jSONObject;
        FragmentActivity activity = this.LIZJ.getActivity();
        if (activity != null && (intent = activity.getIntent()) != null && (extras = intent.getExtras()) != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String string = extras.getString("schema");
            if (string == null) {
                string = "";
            }
            try {
                Uri uri = Uri.parse(string);
                Intrinsics.checkNotNull(uri);
                String strLJFF = C028B.LJFF(uri, "room_id");
                if (strLJFF == null) {
                    strLJFF = "";
                }
                String strLJFF2 = C028B.LJFF(uri, "small_window_room_path");
                if (strLJFF2 == null) {
                    strLJFF2 = "";
                }
                String strLJFF3 = C028B.LJFF(uri, "recovery_target");
                if (strLJFF3 == null) {
                    strLJFF3 = "";
                }
                if (TextUtils.equals("iesec_payment_success_page", strLJFF3)) {
                    try {
                        String strLJFF4 = C028B.LJFF(uri, "recovery_target_params");
                        if (strLJFF4 == null) {
                            strLJFF4 = "";
                        }
                        jSONObject = new JSONObject(strLJFF4);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.tra1.liv29.mal1", "glivwip", "java/lang/Exception", ProfileManager.VERSION);
                        jSONObject = new JSONObject();
                    }
                    C0NH2.u.getClass();
                    if (StringsKt__StringsKt.contains$default((CharSequence) "1001|1005", (CharSequence) C0NH3.LIZ(jSONObject), false, 2, (Object) null)) {
                        strLJFF = jSONObject.optString("room_id", "");
                        Intrinsics.checkNotNullExpressionValue(strLJFF, "optString(...)");
                    }
                }
                linkedHashMap.put("room_id", strLJFF);
                linkedHashMap.put("room_url", strLJFF2);
                return linkedHashMap;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.ma.tra1.liv29.mal1", "glivwip", "java/lang/Exception", ProfileManager.VERSION);
                return linkedHashMap;
            }
        }
        return new LinkedHashMap();
    }

    public final void LJII(boolean z) {
        if (z) {
            if (!this.LJIIIZ) {
                LJIILIIL(false);
            }
        } else {
            if (this.LJIIIZ) {
                return;
            }
            LJIILIIL(true);
        }
    }

    public final void LJIIIIZZ(boolean z) {
        if (!z) {
            return;
        }
        LJI(false);
        if (LIZJ() && !LIZIZ()) {
            LJIILJJIL(null, LJFF());
        }
    }

    public final void LJIIJJI(boolean z) {
        if (z) {
            if (!this.LJIIIZ) {
                LJIILIIL(false);
            }
        } else {
            if (this.LJIIIZ) {
                return;
            }
            LJIILIIL(true);
        }
    }

    public final void LJIILL(String str) {
        this.LJII = str;
        if (LIZJ() && LIZIZ()) {
            Map<String, String> mapLJFF = LJFF();
            Dialog dialogLIZJ = C07F3.LIZLLL().LIZJ(str);
            if (dialogLIZJ != null) {
                LJIILJJIL(dialogLIZJ, mapLJFF);
            }
        }
    }

    public static FrameLayout LJ(View view) {
        ViewGroup viewGroup;
        if (view instanceof FrameLayout) {
            return (FrameLayout) view;
        }
        if (!(view instanceof ViewGroup) || (viewGroup = (ViewGroup) view) == null || viewGroup.getChildCount() <= 0) {
            return null;
        }
        return LJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 0));
    }

    public final void LJIILIIL(boolean z) {
        IAdapterService iAdapterService;
        IVideoFloatWindowAdapter liveWindowService;
        if (!TextUtils.isEmpty(this.LJIIIIZZ) && this.LIZLLL && (iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class)) != null && (liveWindowService = iAdapterService.getLiveWindowService()) != null) {
            liveWindowService.toggleLiveAudio(z);
        }
    }

    public final void LJI(boolean z) {
        View viewRequireView;
        IVideoFloatWindowAdapter liveWindowService;
        IVideoFloatWindowAdapter liveWindowService2;
        if (!this.LIZLLL) {
            this.LJI = false;
            return;
        }
        try {
            viewRequireView = this.LIZJ.requireView();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.tra1.liv29.mal1", "hilivwi", "java/lang/Exception", ProfileManager.VERSION);
            viewRequireView = null;
        }
        if (viewRequireView instanceof FrameLayout) {
            IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
            if (iAdapterService != null && (liveWindowService2 = iAdapterService.getLiveWindowService()) != null) {
                liveWindowService2.specialHideFloatWindow(this.LIZJ, (FrameLayout) viewRequireView);
            }
        } else {
            IAdapterService iAdapterService2 = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
            if (iAdapterService2 != null && (liveWindowService = iAdapterService2.getLiveWindowService()) != null) {
                liveWindowService.stopShowFloat();
            }
        }
        this.LIZLLL = false;
        if (z) {
            this.LJI = true;
        }
    }

    public final void LJIIIZ(Map<String, Object> params) {
        String string;
        FragmentActivity activity;
        Intent intent;
        Bundle extras;
        Object obj;
        Intrinsics.checkNotNullParameter(params, "params");
        String str = "";
        this.LJII = "";
        try {
            obj = params.get("close_type");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.tra1.liv29.mal1", "ohalpagclo", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (obj != null) {
            string = obj.toString();
            if (string == null) {
                string = ProfileManager.VERSION;
            }
        } else {
            string = ProfileManager.VERSION;
        }
        if (!TextUtils.equals(string, ProfileManager.VERSION) && (activity = this.LIZJ.getActivity()) != null && (intent = activity.getIntent()) != null && (extras = intent.getExtras()) != null) {
            String string2 = extras.getString("schema");
            if (string2 != null) {
                str = string2;
            }
            if (str.length() == 0) {
                return;
            }
            try {
                Uri uri = Uri.parse(str);
                Intrinsics.checkNotNull(uri);
                String strLJFF = C028B.LJFF(uri, "close_page_show_live_window");
                if (strLJFF == null) {
                    strLJFF = "0";
                }
                if (TextUtils.equals(strLJFF, ProfileManager.VERSION)) {
                    LJIILJJIL(null, LJFF());
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.ma.tra1.liv29.mal1", "ohalpagclo", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [X.0NA0] */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.0NEy] */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.0NF0] */
    public MallLiveWindowComponent(InterfaceC594940NEz holder, String mallLocation) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(mallLocation, "mallLocation");
        this.LIZ = holder;
        this.LIZIZ = mallLocation;
        this.LIZJ = holder.H4();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("btm", "c0697.d53208");
        this.LJ = linkedHashMap;
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(582));
        this.LJII = "";
        this.LJIIIIZZ = "";
        this.LJIIJ = true;
        this.LJIIJJI = 10;
        this.LJIIL = new C0NFD() { // from class: X.0NA0
            @Override // X.C0NFD
            public final void onReturnClick() {
            }

            @Override // X.C0NFD
            public final void onShow() throws JSONException {
                Object value = this.LIZ.LJFF.getValue();
                MallLiveWindowComponent mallLiveWindowComponent = this.LIZ;
                String str = mallLiveWindowComponent.LJIIIIZZ;
                Fragment fragment = mallLiveWindowComponent.LIZJ;
                String strLIZLLL = mallLiveWindowComponent.LIZLLL();
                value.getClass();
                C591740N2r.LIZ(fragment, str, strLIZLLL, null, false);
            }

            @Override // X.C0NFD
            public final void onClick() throws JSONException {
                Object value = this.LIZ.LJFF.getValue();
                MallLiveWindowComponent mallLiveWindowComponent = this.LIZ;
                String str = mallLiveWindowComponent.LJIIIIZZ;
                Fragment fragment = mallLiveWindowComponent.LIZJ;
                String strLIZLLL = mallLiveWindowComponent.LIZLLL();
                value.getClass();
                C591740N2r.LIZ(fragment, str, strLIZLLL, "enter", true);
                C591750N2s.LIZ.getClass();
                C591750N2s.LIZ(null);
            }

            @Override // X.C0NFD
            public final void onMuteButtonClick(boolean z) {
                this.LIZ.LJIIIZ = z;
            }

            @Override // X.C0NFD
            public final void onClose(boolean z) throws JSONException {
                if (z) {
                    Object value = this.LIZ.LJFF.getValue();
                    MallLiveWindowComponent mallLiveWindowComponent = this.LIZ;
                    String str = mallLiveWindowComponent.LJIIIIZZ;
                    Fragment fragment = mallLiveWindowComponent.LIZJ;
                    String strLIZLLL = mallLiveWindowComponent.LIZLLL();
                    value.getClass();
                    C591740N2r.LIZ(fragment, str, strLIZLLL, "close", true);
                }
                C591750N2s.LIZ.getClass();
                C591750N2s.LIZ(null);
            }
        };
        this.LJIILIIL = new JsEventSubscriber() { // from class: X.0NEy
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                XReadableMap params = jsEvent.getParams();
                if (params != null && params.getInt("type") == 5) {
                    this.a.LJI(false);
                    if (this.a.LIZJ() && this.a.LIZIZ()) {
                        this.a.LJIILJJIL(null, this.a.LJFF());
                    }
                }
            }
        };
        this.LJIILJJIL = new JsEventSubscriber() { // from class: X.0NF0
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                XReadableMap params = jsEvent.getParams();
                if (params != null && params.getBoolean("feedTabPause")) {
                    this.a.LJI(true);
                }
            }
        };
    }

    /* JADX WARN: Type inference failed for: r10v4, types: [X.0NEw] */
    public final void LJIILJJIL(Dialog dialog, Map map) {
        final FrameLayout frameLayout;
        IVideoFloatWindowAdapter liveWindowService;
        Context context;
        IVideoFloatWindowAdapter liveWindowService2;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        FrameLayout frameLayoutLJ;
        IAdapterService iAdapterService;
        IVideoFloatWindowAdapter liveWindowService3;
        FragmentActivity activity;
        Intent intent;
        Bundle extras;
        String strDecode;
        JSONObject jSONObjectLJ;
        int iLIZLLL;
        StringBuilder sb;
        String str;
        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
        String str2 = (String) linkedHashMap.get("room_id");
        final String str3 = (String) linkedHashMap.get("room_url");
        boolean z = false;
        if (str2 != null && str2.length() != 0 && str3 != null) {
            try {
                View viewLLLLIIL = this.LIZ.LLLLIIL();
                HashMap<String, String> map2 = null;
                if ((viewLLLLIIL instanceof FrameLayout) && (frameLayout = (FrameLayout) viewLLLLIIL) != null) {
                    FloatExtra floatExtra = new FloatExtra();
                    floatExtra.setEnterRoomId(Long.valueOf(Long.parseLong(str2)));
                    if (C1027390cjW.LIZ(str3)) {
                        floatExtra.setUserCustomJump(new UserCustomJump(true, new Function0<Unit>() { // from class: X.0NEw
                            @Override // kotlin.jvm.functions.Function0
                            public final Unit invoke() {
                                String strLIZ = str3;
                                PageFinder pageFinderVia = PageFinder.via(this.LIZ.ft());
                                if (pageFinderVia != null) {
                                    String str4 = str3;
                                    MallLiveWindowComponent mallLiveWindowComponent = this;
                                    FrameLayout frameLayout2 = frameLayout;
                                    C0N2Y c0n2y = C0N2Y.LIZ;
                                    Map<String, String> map3 = mallLiveWindowComponent.LJ;
                                    Context context2 = frameLayout2.getContext();
                                    c0n2y.getClass();
                                    strLIZ = C0N2Y.LIZ(str4, map3, pageFinderVia, context2, false);
                                }
                                ECRouterService.INSTANCE.openSchema(this.LIZJ.getContext(), strLIZ);
                                return Unit.INSTANCE;
                            }
                        }, 60));
                    }
                    if (str3.length() == 0) {
                        map2 = new HashMap<>();
                        map2.put("enter_from_merge", "tomall_return");
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                        if (Intrinsics.areEqual("top", this.LIZIZ)) {
                            sb = StringBuilderCache.get();
                            str = "homepage_top_tab.";
                        } else {
                            sb = StringBuilderCache.get();
                            str = "homepage_bottom_tab.";
                        }
                        sb.append(str);
                        sb.append(LIZLLL());
                        linkedHashMap3.put("previous_page", StringBuilderCache.release(sb));
                        linkedHashMap2.put("pass_through_log_data", linkedHashMap3);
                        map2.put("ecom_live_params", linkedHashMap2.toString());
                    }
                    floatExtra.setMobParams(map2);
                    if (dialog != null) {
                        z = true;
                    }
                    if (C01ZB.LJ && (activity = this.LIZJ.getActivity()) != null && (intent = activity.getIntent()) != null && (extras = intent.getExtras()) != null) {
                        String string = extras.getString("schema");
                        String str4 = "";
                        if (string == null) {
                            string = "";
                        }
                        try {
                            Uri uri = Uri.parse(string);
                            Intrinsics.checkNotNull(uri);
                            String strLJFF = C028B.LJFF(uri, "small_window_above_pay_success");
                            if (strLJFF != null) {
                                str4 = strLJFF;
                            }
                            if (TextUtils.equals(str4, ProfileManager.VERSION) && (strDecode = URLDecoder.decode(C028B.LJFF(uri, "delivery_extra_params"), "UTF-8")) != null && (jSONObjectLJ = C1027390cjW.LJ(strDecode)) != null) {
                                String strOptString = jSONObjectLJ.optString("height_percent");
                                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                                Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(strOptString);
                                if (intOrNull != null && intOrNull.intValue() > 0) {
                                    RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(C589700Mxp.LIZLLL(110), C589700Mxp.LIZLLL(196));
                                    layoutParams.addRule(12);
                                    layoutParams.addRule(11);
                                    if (this.LIZJ.getContext() != null) {
                                        if (!z) {
                                            iLIZLLL = C589700Mxp.LIZLLL(77);
                                        } else {
                                            iLIZLLL = ((int) (((intOrNull.intValue() / 100.0f) * (ScreenUtils.getScreenHeight(this.LIZJ.getActivity()) - ScreenUtils.getNavigationBarHeight())) + C589700Mxp.LIZIZ(r11, 10.0f))) + ScreenUtils.getNavigationBarHeight();
                                        }
                                        layoutParams.bottomMargin = iLIZLLL;
                                    }
                                    floatExtra.setParams(layoutParams);
                                    floatExtra.setEnableChangePosition(true);
                                }
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.tra1.liv29.mal1", "cpaysulivwip", "java/lang/Exception", ProfileManager.VERSION);
                            EnsureManager.ensureNotReachHere(e);
                        }
                    }
                    if (dialog != null) {
                        Window window = dialog.getWindow();
                        if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null && (frameLayoutLJ = LJ(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView)) != null && (iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class)) != null && (liveWindowService3 = iAdapterService.getLiveWindowService()) != null) {
                            liveWindowService3.showFloatWindow(this.LIZJ, frameLayoutLJ, floatExtra);
                        }
                    } else {
                        IAdapterService iAdapterService2 = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
                        if (iAdapterService2 != null && (liveWindowService = iAdapterService2.getLiveWindowService()) != null) {
                            liveWindowService.showFloatWindow(this.LIZJ, frameLayout, floatExtra);
                        }
                    }
                    try {
                        if (this.LJIIJJI > 0 && (context = this.LIZJ.getContext()) != null) {
                            int iLIZLLL2 = C1752906my.LIZLLL(context, (int) ((this.LJIIJJI / 100.0f) * (ScreenUtils.getScreenHeight(this.LIZJ.getActivity()) - ScreenUtils.getNavigationBarHeight(this.LIZJ.getActivity()))));
                            IAdapterService iAdapterService3 = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
                            if (iAdapterService3 != null && (liveWindowService2 = iAdapterService3.getLiveWindowService()) != null) {
                                liveWindowService2.setFloatWindowBottomMargin(iLIZLLL2);
                            }
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.ma.tra1.liv29.mal1", "slivwi", "java/lang/Exception", ProfileManager.VERSION);
                        EnsureManager.ensureNotReachHere(e2);
                    }
                    this.LIZLLL = true;
                    C591750N2s c591750N2s = C591750N2s.LIZ;
                    C0NA0 c0na0 = this.LJIIL;
                    c591750N2s.getClass();
                    C591750N2s.LIZ(c0na0);
                }
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.com2.sd.ma.tra1.liv29.mal1", "slivwi", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
