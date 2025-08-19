package com.ss.android.ugc.aweme.playlet.tab.skywindow;

import X.C0XNL;
import X.C1009230cGE;
import X.C1539540q3Z;
import X.C510700Jth;
import X.C892530Yt6;
import android.content.Context;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.api.AnnieXApi;
import com.bytedance.android.anniex.api.AnnieXLynxModelBuilder;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.model.LynxViewBuilderParams;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.TemplateData;
import com.lynx.tasm.ThreadStrategyForRendering;
import com.lynx.tasm.behavior.ImageInterceptor;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.exp.EntertainmentLargeFontAdaptationExp;
import com.ss.android.ugc.aweme.exp.EntertainmentLargeFontAdaptationPlayletTabExp;
import com.ss.android.ugc.aweme.playlet.PlayletInjectService;
import com.ss.android.ugc.aweme.playlet.inject.FontMode;
import com.ss.android.ugc.aweme.playlet.tab.skywindow.PlayletXTabSkyLightView;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.xml.transform.Transformer;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.ALambdaS982S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public final class PlayletXTabSkyLightView extends LinearLayout {
    public final Fragment a;
    public final MutableLiveData<String> b;
    public AnnieXLynxView c;
    public final Map<String, String> d;
    public final String e;
    public final String f;
    public String g;
    public Uri h;
    public int i;
    public final boolean j;
    public final MutableLiveData<Boolean> k;
    public Boolean l;

    /* renamed from: m, reason: collision with root package name */
    public Boolean f11652m;
    public Boolean n;
    public final Function1<? super Integer, Unit> o;
    public final Function1<? super Boolean, Unit> p;
    public long q;
    public long r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public String f11653t;
    public String u;
    public Boolean v;
    public boolean w;
    public final C892530Yt6 x;

    public final void LIZ() {
        LynxViewBuilderParams lynxViewBuilderParams;
        String value;
        MutableLiveData<Boolean> mutableLiveData;
        String string;
        AnnieX annieX = AnnieX.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        annieX.ensureLynxInitialized(context);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FontMode fontModeLIZ = EntertainmentLargeFontAdaptationExp.LIZ();
        Lazy lazy = EntertainmentLargeFontAdaptationPlayletTabExp.LIZ;
        boolean z = true;
        if (!PlayletInjectService.LIZJ().LIZ() || !((Boolean) EntertainmentLargeFontAdaptationExp.LIZ.getValue()).booleanValue() || !((Boolean) EntertainmentLargeFontAdaptationPlayletTabExp.LIZ.getValue()).booleanValue()) {
            z = false;
        }
        String string2 = null;
        if (z && fontModeLIZ != null) {
            lynxViewBuilderParams = new LynxViewBuilderParams(false, ThreadStrategyForRendering.ALL_ON_UI, null, null, 0, 0, fontModeLIZ.getValue(), false, false, null, true, -1, -1, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), MapsKt__MapsKt.emptyMap(), null, false, true, false, false, null, false, 1.0f);
        } else {
            lynxViewBuilderParams = new LynxViewBuilderParams(false, ThreadStrategyForRendering.ALL_ON_UI, null, null, 0, 0, 1.0f, false, false, null, true, -1, -1, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), MapsKt__MapsKt.emptyMap(), null, false, true, false, false, null, false, 1.0f);
        }
        AnnieXLynxModelBuilder annieXLynxModelBuilder = new AnnieXLynxModelBuilder("default_bid", linkedHashMap, lynxViewBuilderParams, false);
        long jCurrentTimeMillis = System.currentTimeMillis();
        Uri uri = this.h;
        String str = "";
        if (uri == null) {
            uri = Uri.parse("");
        }
        Intrinsics.checkNotNull(uri);
        MutableLiveData<String> mutableLiveData2 = this.b;
        if (mutableLiveData2 == null || (value = mutableLiveData2.getValue()) == null) {
            value = "";
        }
        TemplateData templateDataFromString = TemplateData.fromString(value);
        String str2 = this.e;
        if (str2 != null) {
            str = str2;
        }
        AnnieXLynxModel annieXLynxModelBuild = annieXLynxModelBuilder.build(uri, true, templateDataFromString, null, str);
        AnnieXApi annieXApi = AnnieXApi.INSTANCE;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        this.c = annieXApi.createLynxView(context2, annieXLynxModelBuild);
        AnnieXLynxView annieXLynxView = this.c;
        if (annieXLynxView != null) {
            annieXLynxView.markOpenTime(annieXLynxModelBuild, Long.valueOf(jCurrentTimeMillis));
        }
        EventCenter.registerJsEventSubscriber("updatePlayletSkyView", new JsEventSubscriber() { // from class: X.1B2d
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(final Js2NativeEvent jsEvent) {
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                this.a.LIZIZ("receiveJsEvent1");
                PlayletXTabSkyLightView playletXTabSkyLightView = this.a;
                if (playletXTabSkyLightView.q > 0) {
                    String str3 = playletXTabSkyLightView.e;
                    String str4 = "";
                    if (str3 == null) {
                        str3 = "";
                    }
                    String str5 = playletXTabSkyLightView.f;
                    if (str5 != null) {
                        str4 = str5;
                    }
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - this.a.q;
                    HashMap map = new HashMap();
                    map.put("enter_from", str3);
                    map.put("previous_page", str4);
                    map.put("duration", String.valueOf(jCurrentTimeMillis2));
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("playlet_center_sky_light_ready", map, "com.ss.android.ugc.aweme.playlet.center.mob.PlayletCenterMonitor", "com.ss.android.ugc.aweme.playlet.center.mob.PlayletCenterMonitor", "monitorSkyLightReady", "(Ljava/lang/String;Ljava/lang/String;J)V", "0");
                    this.a.q = 0L;
                }
                final PlayletXTabSkyLightView playletXTabSkyLightView2 = this.a;
                AnnieXLynxView annieXLynxView2 = playletXTabSkyLightView2.c;
                if (annieXLynxView2 != null) {
                    TimonTransmit.android_view_View_post(annieXLynxView2, new Runnable() { // from class: X.1B2e
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            int i;
                            PlayletXTabSkyLightView playletXTabSkyLightView3 = playletXTabSkyLightView2;
                            XReadableMap params = jsEvent.getParams();
                            if (params != null) {
                                i = params.getInt("skyViewHeight");
                            } else {
                                i = 0;
                            }
                            playletXTabSkyLightView3.i = i;
                            playletXTabSkyLightView2.LIZIZ("receiveJsEvent2");
                            PlayletXTabSkyLightView playletXTabSkyLightView4 = playletXTabSkyLightView2;
                            if (!playletXTabSkyLightView4.j) {
                                playletXTabSkyLightView4.LJI(playletXTabSkyLightView4.i, true);
                                return;
                            }
                            MutableLiveData<Boolean> mutableLiveData3 = playletXTabSkyLightView4.k;
                            if (mutableLiveData3 == null || !Intrinsics.areEqual(mutableLiveData3.getValue(), Boolean.TRUE)) {
                                return;
                            }
                            PlayletXTabSkyLightView playletXTabSkyLightView5 = playletXTabSkyLightView2;
                            playletXTabSkyLightView5.LJI(playletXTabSkyLightView5.i, true);
                        }
                    });
                }
            }
        });
        try {
            AnnieXLynxView annieXLynxView2 = this.c;
            if (annieXLynxView2 != null) {
                annieXLynxView2.load(annieXLynxModelBuild, null, this.x);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loadUrl ");
            Uri uri2 = this.h;
            if (uri2 != null) {
                string = uri2.toString();
            } else {
                string = null;
            }
            sb.append(string);
            StringBuilderCache.release(sb);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.tab.sky4.pla40", "inannx", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("loadUrl fail ");
            Uri uri3 = this.h;
            if (uri3 != null) {
                string2 = uri3.toString();
            }
            sb2.append(string2);
            StringBuilderCache.release(sb2);
        }
        addView(this.c);
        if (this.j) {
            MutableLiveData<Boolean> mutableLiveData3 = this.k;
            if (mutableLiveData3 != null && Intrinsics.areEqual(mutableLiveData3.getValue(), Boolean.TRUE) && this.i > 0) {
                LIZIZ("showSkylightAfterFeedLoaded1");
                AnnieXLynxView annieXLynxView3 = this.c;
                if (annieXLynxView3 != null) {
                    TimonTransmit.android_view_View_post(annieXLynxView3, new Runnable() { // from class: X.1B2f
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            PlayletXTabSkyLightView playletXTabSkyLightView = this.a;
                            playletXTabSkyLightView.LJI(playletXTabSkyLightView.i, false);
                        }
                    });
                    return;
                }
                return;
            }
            Fragment fragment = this.a;
            if (fragment == null || (mutableLiveData = this.k) == null) {
                return;
            }
            mutableLiveData.observe(fragment, new C510700Jth(new ALambdaS930S0100000_46(this, 735)));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ() {
        /*
            Method dump skipped, instructions count: 283
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.tab.skywindow.PlayletXTabSkyLightView.LIZJ():void");
    }

    public final void LIZIZ(String str) {
        Boolean value;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(": currentSkyLightHeight:");
        sb.append(this.i);
        sb.append("  showSkylightAfterFeedLoaded:");
        sb.append(this.j);
        sb.append("  feedDataloaded:");
        MutableLiveData<Boolean> mutableLiveData = this.k;
        if (mutableLiveData != null) {
            value = mutableLiveData.getValue();
        } else {
            value = null;
        }
        sb.append(value);
        StringBuilderCache.release(sb);
    }

    public final void LIZLLL(String str) {
        Integer numValueOf;
        if (!this.s) {
            this.f11653t = str;
        } else {
            AnnieXLynxView annieXLynxView = this.c;
            if (annieXLynxView != null) {
                annieXLynxView.updateData(str);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("annieView:");
        AnnieXLynxView annieXLynxView2 = this.c;
        if (annieXLynxView2 != null) {
            numValueOf = Integer.valueOf(annieXLynxView2.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append("  insertDataLiveData ");
        sb.append(str);
        StringBuilderCache.release(sb);
        this.q = System.currentTimeMillis();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.tab.sky4.pla40", "com_ss_android_ugc_aweme_playlet_tab_skywindow_PlayletXTabSkyLightView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJI(int i, boolean z) {
        ViewGroup.LayoutParams layoutParams;
        if (i <= 0 && !z) {
            return;
        }
        AnnieXLynxView annieXLynxView = this.c;
        if (annieXLynxView != null) {
            layoutParams = annieXLynxView.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = -1;
                layoutParams.height = C1539540q3Z.LIZ(i);
            }
        } else {
            layoutParams = null;
        }
        AnnieXLynxView annieXLynxView2 = this.c;
        if (annieXLynxView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(annieXLynxView2, layoutParams);
        }
        AnnieXLynxView annieXLynxView3 = this.c;
        if (annieXLynxView3 != null) {
            annieXLynxView3.requestLayout();
        }
        Function1<? super Integer, Unit> function1 = this.o;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(i));
        }
    }

    public final void LJ(Map<String, String> map, Boolean bool, Boolean bool2, Boolean bool3) {
        JsonObject jsonObject = new JsonObject();
        if (!Intrinsics.areEqual(bool, this.l) || !Intrinsics.areEqual(bool2, this.n) || !Intrinsics.areEqual(this.f11652m, bool3)) {
            if (bool == null && bool2 == null && bool3 == null) {
                return;
            }
            if (map != null) {
                jsonObject.addProperty("log_extra", FormatExtensionKtKt.toJSONString(map));
            }
            if (bool != null) {
                this.l = bool;
                jsonObject.addProperty("isPlayletTab", bool);
            }
            if (bool2 != null) {
                this.n = bool2;
                jsonObject.addProperty("panelOpen", bool2);
            }
            if (bool3 != null) {
                this.f11652m = bool3;
                jsonObject.addProperty("pageResume", bool3);
            }
            if (!this.s) {
                this.u = FormatExtensionKtKt.toJSONString(jsonObject);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateExtraLogCache ");
                sb.append(FormatExtensionKtKt.toJSONString(jsonObject));
                StringBuilderCache.release(sb);
            } else {
                AnnieXLynxView annieXLynxView = this.c;
                if (annieXLynxView != null) {
                    annieXLynxView.updateData(FormatExtensionKtKt.toJSONString(jsonObject));
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("updateExtraLog ");
                sb2.append(FormatExtensionKtKt.toJSONString(jsonObject));
                StringBuilderCache.release(sb2);
            }
            Boolean bool4 = this.l;
            Boolean bool5 = Boolean.TRUE;
            if (Intrinsics.areEqual(bool4, bool5) && Intrinsics.areEqual(this.n, bool5) && Intrinsics.areEqual(this.f11652m, bool5)) {
                if (Intrinsics.areEqual(this.v, bool5)) {
                    return;
                }
                Function1<? super Boolean, Unit> function1 = this.p;
                if (function1 != null) {
                    function1.invoke(Boolean.valueOf(this.w));
                }
                AnnieXLynxView annieXLynxView2 = this.c;
                if (annieXLynxView2 != null) {
                    annieXLynxView2.onShow();
                }
                this.v = bool5;
                this.w = false;
                return;
            }
            Boolean bool6 = this.v;
            Boolean bool7 = Boolean.FALSE;
            if (Intrinsics.areEqual(bool6, bool7)) {
                return;
            }
            AnnieXLynxView annieXLynxView3 = this.c;
            if (annieXLynxView3 != null) {
                annieXLynxView3.onHide();
            }
            this.v = bool7;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.0Yt6] */
    public PlayletXTabSkyLightView(Context context, String enterFrom, String previousPage, Fragment fragment, MutableLiveData<String> insertData, Map<String, String> map, boolean z, MutableLiveData<Boolean> mutableLiveData, Function1<? super Integer, Unit> function1, Function1<? super Boolean, Unit> function12) {
        String value;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        Intrinsics.checkNotNullParameter(insertData, "insertData");
        this.e = "";
        this.f = "";
        this.g = "";
        this.w = true;
        final ALambdaS930S0100000_46 aLambdaS930S0100000_46 = new ALambdaS930S0100000_46(this, 736);
        final ALambdaS982S0100000_46 aLambdaS982S0100000_46 = new ALambdaS982S0100000_46(this, 100);
        this.x = new IAnnieXLifeCycle(aLambdaS930S0100000_46, aLambdaS982S0100000_46) { // from class: X.0Yt6
            public final Function1<AnnieXLynxView, Unit> a;
            public final Function2<Uri, Throwable, Unit> b;

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onDataUpdated(AnnieXLynxView annieXLynxView) {
                IAnnieXLifeCycle.DefaultImpls.onDataUpdated(this, annieXLynxView);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onPageUpdate(AnnieXLynxView annieXLynxView) {
                IAnnieXLifeCycle.DefaultImpls.onPageUpdate(this, annieXLynxView);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onRuntimeReady(AnnieXLynxView annieXLynxView) {
                IAnnieXLifeCycle.DefaultImpls.onRuntimeReady(this, annieXLynxView);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onScrollStart(LynxViewClient.ScrollInfo scrollInfo) {
                IAnnieXLifeCycle.DefaultImpls.onScrollStart(this, scrollInfo);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onScrollStop(LynxViewClient.ScrollInfo scrollInfo) {
                IAnnieXLifeCycle.DefaultImpls.onScrollStop(this, scrollInfo);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onTemplateBundleReady(TemplateBundle templateBundle) {
                IAnnieXLifeCycle.DefaultImpls.onTemplateBundleReady(this, templateBundle);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onTimingSetup(Map<String, Object> map2) {
                IAnnieXLifeCycle.DefaultImpls.onTimingSetup(this, map2);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onFirstScreen(AnnieXLynxView annieXLynxView) {
                Function1<AnnieXLynxView, Unit> function13 = this.a;
                if (function13 != null) {
                    function13.invoke(annieXLynxView);
                }
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final String shouldRedirectImageUrl(String str) {
                return IAnnieXLifeCycle.DefaultImpls.shouldRedirectImageUrl(this, str);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onFirstLoadPerfReady(AnnieXLynxView annieXLynxView, JSONObject jSONObject) {
                IAnnieXLifeCycle.DefaultImpls.onFirstLoadPerfReady(this, annieXLynxView, jSONObject);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onLoadFailed(AnnieXLynxView annieXLynxView, String str) {
                IAnnieXLifeCycle.DefaultImpls.onLoadFailed(this, annieXLynxView, str);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onLoadStart(Uri uri, AnnieXLynxView annieXLynxView) {
                IAnnieXLifeCycle.DefaultImpls.onLoadStart(this, uri, annieXLynxView);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onLoadUriSuccess(Uri uri, AnnieXLynxView annieXLynxView) {
                IAnnieXLifeCycle.DefaultImpls.onLoadUriSuccess(this, uri, annieXLynxView);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onPageStart(AnnieXLynxView annieXLynxView, String str) {
                IAnnieXLifeCycle.DefaultImpls.onPageStart(this, annieXLynxView, str);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onReceivedError(AnnieXLynxView annieXLynxView, String str) {
                IAnnieXLifeCycle.DefaultImpls.onReceivedError(this, annieXLynxView, str);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onTemplateReady(String str, boolean z2) {
                IAnnieXLifeCycle.DefaultImpls.onTemplateReady(this, str, z2);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onUpdatePerfReady(AnnieXLynxView annieXLynxView, JSONObject jSONObject) {
                IAnnieXLifeCycle.DefaultImpls.onUpdatePerfReady(this, annieXLynxView, jSONObject);
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.a = aLambdaS930S0100000_46;
                this.b = aLambdaS982S0100000_46;
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onReceivedError(AnnieXLynxView annieXLynxView, LynxError lynxError) {
                IAnnieXLifeCycle.DefaultImpls.onReceivedError(this, annieXLynxView, lynxError);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onLoadFail(Uri uri, Throwable e) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(e, "e");
                Function2<Uri, Throwable, Unit> function2 = this.b;
                if (function2 != null) {
                    function2.invoke(uri, e);
                }
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onModuleMethodInvoked(String str, String str2, int i) {
                IAnnieXLifeCycle.DefaultImpls.onModuleMethodInvoked(this, str, str2, i);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onTimingUpdate(Map<String, Object> map2, Map<String, Long> map3, String str) {
                IAnnieXLifeCycle.DefaultImpls.onTimingUpdate(this, map2, map3, str);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void loadImage(Context context2, String str, String str2, float f, float f2, Transformer transformer, ImageInterceptor.CompletionHandler completionHandler) {
                IAnnieXLifeCycle.DefaultImpls.loadImage(this, context2, str, str2, f, f2, transformer, completionHandler);
            }
        };
        this.b = insertData;
        this.d = map;
        this.e = enterFrom;
        this.f = previousPage;
        this.j = z;
        this.k = mutableLiveData;
        this.o = function1;
        this.a = fragment;
        this.p = function12;
        setOrientation(1);
        if (fragment != null && fragment.isAdded()) {
            ViewModelProviders.of(fragment).get(C1009230cGE.class);
        }
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.1B2h
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJI(0, true);
            }
        });
        try {
            LIZJ();
            LIZ();
            this.r = System.currentTimeMillis();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.tab.sky4.pla40", "lour", "java/lang/Exception", ProfileManager.VERSION);
            e.getMessage();
        }
        if (fragment != null && fragment.isAdded()) {
            MutableLiveData<String> mutableLiveData2 = this.b;
            if (mutableLiveData2 != null && (value = mutableLiveData2.getValue()) != null && value.length() > 0) {
                MutableLiveData<String> mutableLiveData3 = this.b;
                LIZLLL(mutableLiveData3 != null ? mutableLiveData3.getValue() : null);
            }
            MutableLiveData<String> mutableLiveData4 = this.b;
            if (mutableLiveData4 != null) {
                mutableLiveData4.observe(fragment, new C510700Jth(new ALambdaS930S0100000_46(this, 734)));
            }
        }
    }

    public /* synthetic */ PlayletXTabSkyLightView(Context context, String str, String str2, Fragment fragment, MutableLiveData mutableLiveData, Map map, boolean z, MutableLiveData mutableLiveData2, Function1 function1, Function1 function12, int i) {
        this(context, str, str2, fragment, mutableLiveData, (i & 32) != 0 ? new LinkedHashMap() : map, (i & 64) != 0 ? false : z, (i & 128) != 0 ? null : mutableLiveData2, (i & 256) != 0 ? null : function1, (i & 512) == 0 ? function12 : null);
    }
}
