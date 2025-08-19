package com.ss.android.ugc.aweme.hamlet.impl.view;

import X.C0XNL;
import X.C1223300hpV;
import X.C12SO;
import X.C12ST;
import X.C12TL;
import X.C12UR;
import X.C19800512Si;
import X.InterfaceC2323431FqM;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.api.AnnieXApiKt;
import com.bytedance.android.anniex.api.AnnieXLynxModelBuilder;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.model.LynxViewBuilderParams;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.env.api.EnvType;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.behavior.ImageInterceptor;
import com.ss.android.ugc.aweme.hamlet.impl.test.DebugHelper;
import com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil;
import com.ss.android.ugc.aweme.hamlet.impl.view.HamletMenuLynxView;
import com.ss.android.ugc.aweme.hamlet.impl.world.WorldTechMonitor;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import javax.xml.transform.Transformer;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes35.dex */
public class HamletMenuLynxView extends C12UR {
    public static final /* synthetic */ int l = 0;
    public final String j;
    public String k;

    private final Map<String, Object> getWorldLaunchParams() {
        String str = this.k;
        if (str != null && str.length() != 0) {
            Uri uri = Uri.parse(this.k);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
            for (String str2 : queryParameterNames) {
                String queryParameter = uri.getQueryParameter(str2);
                if (queryParameter == null) {
                    queryParameter = "";
                }
                linkedHashMap.put(str2, queryParameter);
            }
            return linkedHashMap;
        }
        return null;
    }

    public final void LIZIZ() {
        String str;
        String str2;
        final String schema;
        boolean z;
        Long l2;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        String launchPage = this.j;
        Intrinsics.checkNotNullParameter(launchPage, "launchPage");
        if (!C12TL.LIZJ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Open lynx schema-");
            SettingsManager settingsManager = SettingsManager.getInstance();
            C12ST c12st = C12SO.LIZ;
            C12ST c12st2 = (C12ST) settingsManager.getValueSafely("hamlet_world_lynx_scheme", C12ST.class, c12st);
            if (c12st2 == null) {
                c12st2 = c12st;
            }
            sb.append(c12st2.LIZ());
            LogUtil.LJ(4, "HamletMenuLynxView", StringBuilderCache.release(sb));
            C12ST c12st3 = (C12ST) SettingsManager.getInstance().getValueSafely("hamlet_world_lynx_scheme", C12ST.class, c12st);
            if (c12st3 != null) {
                c12st = c12st3;
            }
            schema = c12st.LIZ();
        } else {
            if (DebugHelper.LIZ()) {
                str = DebugHelper.LIZLLL;
            } else {
                str = null;
            }
            Uri.Builder builderAppendQueryParameter = new Uri.Builder().scheme("aweme").authority("lynxview").appendQueryParameter("forbid_right_back", ProfileManager.VERSION).appendQueryParameter("disable_swipe", ProfileManager.VERSION).appendQueryParameter("trans_status_bar", ProfileManager.VERSION).appendQueryParameter("hide_nav_bar", "true").appendQueryParameter("pageName", launchPage).appendQueryParameter("bdhm_bid", "hamlet_world_menu").appendQueryParameter("bdx_tag", launchPage).appendQueryParameter("bdhm_pid", launchPage).appendQueryParameter("loader_name", "forest").appendQueryParameter("mix_container_type", "annie").appendQueryParameter("dynamic", "3").appendQueryParameter("enable_preload", "all");
            if (StringExtKt.isNotNullOrEmpty(str)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("http://");
                sb2.append(str);
                sb2.append(":8787/menu/template.js");
                builderAppendQueryParameter.appendQueryParameter("surl", StringBuilderCache.release(sb2)).appendQueryParameter("use_xbridge3", ProfileManager.VERSION).appendQueryParameter("use_bullet_container", ProfileManager.VERSION).appendQueryParameter("enable_dynamic_v8", ProfileManager.VERSION).appendQueryParameter("ip", str).appendQueryParameter("_dev", ProfileManager.VERSION);
            } else {
                if (C1223300hpV.LIZIZ().getEnv() == EnvType.PRODUCT && (!DebugHelper.LIZ() || !DebugHelper.LJIILL)) {
                    str2 = "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/hamlet/ugc/world/hamlet_ugc_world/menu/template.js";
                } else {
                    str2 = "https://lf0-geckocdn.bytedance.net/obj/gecko-internal/hamlet/ugc/world/hamlet_ugc_world/menu/template.js";
                }
                builderAppendQueryParameter.appendQueryParameter("surl", str2).appendQueryParameter("channel", "hamlet_ugc_world").appendQueryParameter("bundle", "menu/template.js");
            }
            schema = builderAppendQueryParameter.build().toString();
            Intrinsics.checkNotNullExpressionValue(schema, "toString(...)");
            Lazy lazy = LogUtil.LIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("getSchema: ");
            sb3.append(schema);
            LogUtil.LIZ("HamletMenuLynxView", StringBuilderCache.release(sb3));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("androidApiLevel", Integer.valueOf(Build.VERSION.SDK_INT));
        Map<String, Object> worldLaunchParams = getWorldLaunchParams();
        if (worldLaunchParams != null) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("start, worldLaunchParams: ");
            sb4.append(C19800512Si.LIZLLL(worldLaunchParams));
            LogUtil.LIZ("HamletMenuLynxView", StringBuilderCache.release(sb4));
            linkedHashMap.put("worldLaunchParams", worldLaunchParams);
        }
        if (DebugHelper.LIZ() && DebugHelper.LJIILJJIL) {
            linkedHashMap.put("directLaunch", Boolean.TRUE);
        }
        if (C12TL.LIZJ()) {
            if (DebugHelper.LIZ()) {
                z = DebugHelper.LIZIZ;
            } else {
                z = false;
            }
            linkedHashMap.put("hamletCreateRoom", Boolean.valueOf(z));
            if (DebugHelper.LIZ() && DebugHelper.LIZJ != null) {
                if (DebugHelper.LIZ()) {
                    l2 = DebugHelper.LIZJ;
                } else {
                    l2 = null;
                }
                linkedHashMap.put("hamletRoomId", String.valueOf(l2));
            }
        }
        Intrinsics.checkNotNullParameter(schema, "schema");
        String str3 = this.a;
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("loadSchema:");
        sb5.append(schema);
        LogUtil.LIZ(str3, StringBuilderCache.release(sb5));
        String lowerCase = C1223300hpV.LIZIZ().getEnv().toString().toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("hamletViewId", this.e), TuplesKt.to("localTest", Boolean.valueOf(C12TL.LIZJ())), TuplesKt.to("env", lowerCase));
        mapMutableMapOf.putAll(linkedHashMap);
        LynxViewBuilderParams.Companion companion = LynxViewBuilderParams.Companion;
        Uri uri = Uri.parse(schema);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        AnnieXLynxModelBuilder annieXLynxModelBuilder = new AnnieXLynxModelBuilder("default_bid", mapMutableMapOf, companion.parseUri(uri), false);
        Uri uri2 = Uri.parse(schema);
        Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
        AnnieXLynxModel annieXLynxModelBuild = annieXLynxModelBuilder.build(uri2, true, null, null, "");
        AnnieX annieX = AnnieX.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        AnnieXLynxView annieXLynxViewCreateLynxView = AnnieXApiKt.createLynxView(annieX, context, annieXLynxModelBuild);
        this.d = annieXLynxViewCreateLynxView;
        if (annieXLynxViewCreateLynxView != null) {
            annieXLynxViewCreateLynxView.addLynxViewClient(new LynxViewClient() { // from class: X.12SN
                @Override // com.lynx.tasm.LynxViewClient
                public final void onFirstScreen() {
                    Lazy lazy2 = LogUtil.LIZ;
                    LogUtil.LIZ(this.a, "LynxViewClient onFirstScreen");
                }

                @Override // com.lynx.tasm.LynxViewClient
                public final void onLoadSuccess() {
                    Lazy lazy2 = LogUtil.LIZ;
                    LogUtil.LIZ(this.a, "LynxViewClient onLoadSuccess");
                }

                @Override // com.lynx.tasm.LynxViewClient
                public final void onRuntimeReady() {
                    Lazy lazy2 = LogUtil.LIZ;
                    LogUtil.LIZ(this.a, "LynxViewClient onRuntimeReady");
                }

                @Override // com.lynx.tasm.LynxViewClient
                public final void onPageStart(String str4) {
                    Lazy lazy2 = LogUtil.LIZ;
                    String str5 = this.a;
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("LynxViewClient onPageStart: ");
                    sb6.append(str4);
                    LogUtil.LIZ(str5, StringBuilderCache.release(sb6));
                }

                @Override // com.lynx.tasm.LynxViewClient, com.lynx.tasm.LynxBackgroundRuntimeClient
                public final void onReceivedError(LynxError lynxError) {
                    super.onReceivedError(lynxError);
                    Lazy lazy2 = LogUtil.LIZ;
                    String str4 = this.a;
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("LynxViewClient onReceivedError: ");
                    sb6.append(lynxError);
                    LogUtil.LIZIZ(str4, StringBuilderCache.release(sb6));
                }
            });
        }
        AnnieXLynxView annieXLynxView = this.d;
        if (annieXLynxView != null) {
            annieXLynxView.load(annieXLynxModelBuild, null, new IAnnieXLifeCycle() { // from class: X.1FqL
                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                public final void onDataUpdated(AnnieXLynxView annieXLynxView2) {
                    IAnnieXLifeCycle.DefaultImpls.onDataUpdated(this, annieXLynxView2);
                }

                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                public final void onPageUpdate(AnnieXLynxView annieXLynxView2) {
                    IAnnieXLifeCycle.DefaultImpls.onPageUpdate(this, annieXLynxView2);
                }

                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                public final void onRuntimeReady(AnnieXLynxView annieXLynxView2) {
                    IAnnieXLifeCycle.DefaultImpls.onRuntimeReady(this, annieXLynxView2);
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
                public final void onTimingSetup(Map<String, Object> map) {
                    IAnnieXLifeCycle.DefaultImpls.onTimingSetup(this, map);
                }

                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                public final String shouldRedirectImageUrl(String str4) {
                    return IAnnieXLifeCycle.DefaultImpls.shouldRedirectImageUrl(this, str4);
                }

                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                public final void onFirstScreen(AnnieXLynxView annieXLynxView2) {
                    Lazy lazy2 = LogUtil.LIZ;
                    LogUtil.LIZ(this.a, "onFirstScreen");
                    for (InterfaceC2323431FqM interfaceC2323431FqM : this.f) {
                        interfaceC2323431FqM.onFirstScreen();
                    }
                }

                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                public final void onFirstLoadPerfReady(AnnieXLynxView annieXLynxView2, JSONObject jSONObject) {
                    IAnnieXLifeCycle.DefaultImpls.onFirstLoadPerfReady(this, annieXLynxView2, jSONObject);
                }

                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                public final void onLoadFail(Uri uri3, Throwable th) {
                    IAnnieXLifeCycle.DefaultImpls.onLoadFail(this, uri3, th);
                }

                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                public final void onLoadStart(Uri uri3, AnnieXLynxView annieXLynxView2) {
                    IAnnieXLifeCycle.DefaultImpls.onLoadStart(this, uri3, annieXLynxView2);
                }

                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                public final void onPageStart(AnnieXLynxView annieXLynxView2, String str4) {
                    IAnnieXLifeCycle.DefaultImpls.onPageStart(this, annieXLynxView2, str4);
                }

                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                public final void onReceivedError(AnnieXLynxView annieXLynxView2, String str4) {
                    IAnnieXLifeCycle.DefaultImpls.onReceivedError(this, annieXLynxView2, str4);
                }

                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                public final void onTemplateReady(String str4, boolean z2) {
                    IAnnieXLifeCycle.DefaultImpls.onTemplateReady(this, str4, z2);
                }

                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                public final void onUpdatePerfReady(AnnieXLynxView annieXLynxView2, JSONObject jSONObject) {
                    IAnnieXLifeCycle.DefaultImpls.onUpdatePerfReady(this, annieXLynxView2, jSONObject);
                }

                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                public final void onLoadFailed(AnnieXLynxView annieXLynxView2, String str4) {
                    Lazy lazy2 = LogUtil.LIZ;
                    String str5 = this.a;
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("onLoadFailed:");
                    sb6.append(str4);
                    LogUtil.LIZ(str5, StringBuilderCache.release(sb6));
                    String str6 = this.a;
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("onLoadFailed:");
                    sb7.append(str4);
                    WorldTechMonitor.monitorException(str6, StringBuilderCache.release(sb7));
                    for (InterfaceC2323431FqM interfaceC2323431FqM : this.f) {
                        interfaceC2323431FqM.onLoadFailed(str4);
                    }
                }

                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                public final void onLoadUriSuccess(Uri uri3, AnnieXLynxView annieXLynxView2) {
                    Lazy lazy2 = LogUtil.LIZ;
                    String str4 = this.a;
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("onLoadUriSuccess, ");
                    sb6.append(uri3);
                    LogUtil.LIZ(str4, StringBuilderCache.release(sb6));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.getRootView());
                    this.getRootView().addView(this.d, -1, -1);
                    for (InterfaceC2323431FqM interfaceC2323431FqM : this.f) {
                        interfaceC2323431FqM.onLoadSuccess();
                    }
                }

                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                public final void onReceivedError(AnnieXLynxView annieXLynxView2, LynxError lynxError) {
                    Lazy lazy2 = LogUtil.LIZ;
                    String str4 = this.a;
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("onReceivedError error:");
                    sb6.append(lynxError);
                    LogUtil.LIZIZ(str4, StringBuilderCache.release(sb6));
                    String str5 = this.a;
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("onReceivedError:");
                    sb7.append(lynxError);
                    WorldTechMonitor.monitorException(str5, StringBuilderCache.release(sb7));
                    for (InterfaceC2323431FqM interfaceC2323431FqM : this.f) {
                        interfaceC2323431FqM.onReceivedError(lynxError);
                    }
                }

                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                public final void onModuleMethodInvoked(String str4, String str5, int i) {
                    IAnnieXLifeCycle.DefaultImpls.onModuleMethodInvoked(this, str4, str5, i);
                }

                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                public final void onTimingUpdate(Map<String, Object> map, Map<String, Long> map2, String str4) {
                    IAnnieXLifeCycle.DefaultImpls.onTimingUpdate(this, map, map2, str4);
                }

                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                public final void loadImage(Context context2, String str4, String str5, float f, float f2, Transformer transformer, ImageInterceptor.CompletionHandler completionHandler) {
                    IAnnieXLifeCycle.DefaultImpls.loadImage(this, context2, str4, str5, f, f2, transformer, completionHandler);
                }
            });
        }
        this.f = (InterfaceC2323431FqM[]) ArraysKt___ArraysJvmKt.plus(this.f, new InterfaceC2323431FqM() { // from class: X.12SL
            @Override // X.InterfaceC2323431FqM
            public final void onLoadSuccess() throws JSONException {
                WorldTechMonitor.LIZ.menuLoadStatus(1, System.currentTimeMillis() - jCurrentTimeMillis, schema, null, null);
            }

            @Override // X.InterfaceC2323431FqM
            public final void onFirstScreen() throws JSONException {
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                WorldTechMonitor.LIZ.menuFirstScreen(jCurrentTimeMillis2, null);
                Lazy lazy2 = LogUtil.LIZ;
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("onFirstScreen, duration:");
                sb6.append(jCurrentTimeMillis2);
                LogUtil.LIZ("HamletMenuLynxView", StringBuilderCache.release(sb6));
                final HamletMenuLynxView hamletMenuLynxView = this;
                TimonTransmit.android_view_View_post(hamletMenuLynxView, new Runnable() { // from class: X.12SP
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        hamletMenuLynxView.setBackground(null);
                    }
                });
            }

            @Override // X.InterfaceC2323431FqM
            public final void onLoadFailed(String str4) throws JSONException {
                this.LIZ("Load failed!");
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("LynxView load schema failed: ");
                sb6.append(str4);
                C12QO.LIZIZ(null, StringBuilderCache.release(sb6));
                WorldTechMonitor.LIZ.menuLoadStatus(0, System.currentTimeMillis() - jCurrentTimeMillis, schema, str4, null);
            }

            @Override // X.InterfaceC2323431FqM
            public final void onReceivedError(LynxError lynxError) throws JSONException {
                if (lynxError != null && lynxError.isFatal()) {
                    this.LIZ(String.valueOf(lynxError.getErrorCode()));
                    WorldTechMonitor.LIZ.menuRuntimeError(String.valueOf(lynxError.getErrorCode()), lynxError.getMsg(), null);
                }
            }
        });
    }

    public final void setWorldLaunchSchema(String str) {
        this.k = str;
    }

    @Override // X.C12UR, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.v.HamletMenuLynxView", "com_ss_android_ugc_aweme_hamlet_impl_view_HamletMenuLynxView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(final String str) {
        String strRelease;
        View view = new View(getContext());
        view.setBackgroundColor(-1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(getRootView());
        getRootView().addView(view, -1, -1);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("进程加载失败，请稍后再试");
        if (C12TL.LIZJ()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("LynxError:");
            sb2.append(str);
            strRelease = StringBuilderCache.release(sb2);
        } else {
            strRelease = "";
        }
        sb.append(strRelease);
        final String strRelease2 = StringBuilderCache.release(sb);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
        duxAlertDialogBuilder.title("加载失败");
        duxAlertDialogBuilder.message(strRelease2);
        duxAlertDialogBuilder.horizontalButton();
        DuxAlertDialogBuilder.positiveButton$default(duxAlertDialogBuilder, "退出", new DialogInterface.OnClickListener() { // from class: X.12IF
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                WorldTechMonitor.containerFlow(0L, "ClickBtn", "退出", null);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(strRelease2);
                sb3.append(",LynxError:");
                sb3.append(str);
                C12R8.LIZ(true, StringBuilderCache.release(sb3));
            }
        }, (ButtonStyleController.TextColorType) null, 4, (Object) null);
        duxAlertDialogBuilder.cancelable(false);
        DuxAlertDialog duxAlertDialogBuild = duxAlertDialogBuilder.build();
        duxAlertDialogBuild.setCanceledOnTouchOutside(false);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(duxAlertDialogBuild, new DialogInterface.OnDismissListener() { // from class: X.12SQ
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                LogUtil.LIZ("WorldActivity", "showGuardDialog, onDismiss");
            }
        });
        duxAlertDialogBuild.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.12SR
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                LogUtil.LIZ("WorldActivity", "showGuardDialog, onShow");
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogBuild);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HamletMenuLynxView(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.j = "world_loading";
    }
}
