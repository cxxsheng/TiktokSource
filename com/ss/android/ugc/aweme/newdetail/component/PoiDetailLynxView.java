package com.ss.android.ugc.aweme.newdetail.component;

import X.C028L;
import X.C041T;
import X.C0H2R;
import X.C0XNL;
import X.C160M;
import X.C167H;
import X.C1905980zab;
import X.C1906170zau;
import X.C1909420zg9;
import X.C1909810zgm;
import X.C1910320zhb;
import X.C1912630zlK;
import X.C1913900znN;
import X.C1914950zp4;
import X.C1GFB;
import X.C2226408h9;
import X.C439640H5r;
import X.C510360Jt9;
import X.C840850Wrw;
import Y.AObjectS174S0100000_37;
import Y.AUListenerS21S0201000_12;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.core.view.NestedScrollingParent2;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.ugc.aweme.cube.Cube;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeConfig;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeContext;
import com.bytedance.ies.ugc.aweme.cube.api.i.ICubeGlobalListener;
import com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.ies.ugc.aweme.cube.api.model.CubeInternalSchemaModel;
import com.bytedance.ies.ugc.aweme.cube.api.model.CubeLynxError;
import com.bytedance.ies.ugc.aweme.cube.api.model.DelegateStatus;
import com.bytedance.ies.ugc.aweme.cube.api.model.GeckoInfo;
import com.bytedance.ies.ugc.aweme.dito.data.DitoNode;
import com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView;
import com.bytedance.ies.ugc.aweme.dito.lynx.DitoCubeListener;
import com.bytedance.ies.ugc.aweme.dito.model.LynxDitoModel;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableArray;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.GsonBuilder;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.dito.util.DitoCubeUtilsKt;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.monitor.PoiMetricNames;
import com.ss.android.ugc.aweme.monitor.PoiMonitorScenes;
import com.ss.android.ugc.aweme.newdetail.component.PoiDetailLynxView;
import com.ss.android.ugc.aweme.newdetail.task.TaskStatus;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiDetail;
import com.ss.android.ugc.aweme.poi.model.feed.TagRateSurveyFreqLimitInfo;
import com.ss.android.ugc.aweme.poi.ugc.vh.NpsLogParams;
import com.ss.android.ugc.aweme.poi.utils.FloatWindowHelper;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import defpackage.v2;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS33S1110000_37;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes32.dex */
public final class PoiDetailLynxView extends AbsDitoBaseLynxView<C1906170zau> implements NestedScrollingParent2 {
    public boolean C1;
    public final Lazy C2;
    public final AObjectS174S0100000_37 C3;
    public boolean G2;
    public final AObjectS174S0100000_37 G3;
    public PoiDetail H0;
    public List<TagRateSurveyFreqLimitInfo> H1;
    public final String H2;
    public final AObjectS174S0100000_37 H3;
    public PoiBundle L0;
    public C1914950zp4 L1;
    public C1909420zg9 P0;
    public String P1;
    public final AObjectS174S0100000_37 P2;
    public final Map<String, JSONObject> P3;
    public boolean T1;
    public final AObjectS174S0100000_37 T2;
    public C2226408h9 V0;
    public int V1;
    public final AObjectS174S0100000_37 V2;
    public boolean V3;
    public IPoiLynxKitDelegate W;
    public String b1;
    public int b2;
    public final C1912630zlK b4;
    public boolean g1;
    public boolean g2;
    public final AObjectS174S0100000_37 o3;
    public boolean p1;
    public int p2;
    public boolean u1;
    public final Map<String, Integer> u2;
    public long v1;
    public final Map<String, Long> v2;
    public long x1;
    public final int x2;
    public boolean y1;
    public boolean y2;

    @Override // com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView
    public final boolean LJJLIIIJJI(View view) {
        return false;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView
    public final boolean LJJLIIIJJIZ(View view) {
        return false;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView
    public final boolean LJJLIIIJLJLI(C1909810zgm message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return false;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedPreScroll(View target, int i, int i2, int[] consumed, int i3) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedScroll(View target, int i, int i2, int i3, int i4, int i5) {
        Intrinsics.checkNotNullParameter(target, "target");
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedScrollAccepted(View child, View target, int i, int i2) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final boolean onStartNestedScroll(View child, View target, int i, int i2) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        return true;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onStopNestedScroll(View target, int i) {
        Intrinsics.checkNotNullParameter(target, "target");
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView
    public final IPoiLynxKitDelegate LJJLIIIJ() {
        return this.W;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.V3 = true;
    }

    private final int getStatusBarHeight() {
        return ((Number) this.C2.getValue()).intValue();
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView
    public String getContainerID() {
        IPoiLynxKitDelegate iPoiLynxKitDelegate = this.W;
        if (iPoiLynxKitDelegate != null) {
            return iPoiLynxKitDelegate.getContainerID();
        }
        return null;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView
    public View getRealView() {
        IPoiLynxKitDelegate iPoiLynxKitDelegate = this.W;
        if (iPoiLynxKitDelegate != null) {
            return iPoiLynxKitDelegate.realView();
        }
        return null;
    }

    public final void LJLL() {
        if (!this.C1) {
            IPoiLynxKitDelegate iPoiLynxKitDelegate = this.W;
            if (iPoiLynxKitDelegate != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("isPage", false);
                jSONObject.put("enableVideoAutoPlay", !FloatWindowHelper.LIZJ());
                iPoiLynxKitDelegate.sendEvent("onCompleteHide", jSONObject);
            }
            this.C1 = true;
            this.y1 = false;
        }
    }

    public final void LJLLI() {
        View viewRealView;
        IPoiLynxKitDelegate iPoiLynxKitDelegate = this.W;
        if (iPoiLynxKitDelegate != null && (viewRealView = iPoiLynxKitDelegate.realView()) != null) {
            Rect rect = new Rect();
            if (!viewRealView.getGlobalVisibleRect(rect) || rect.bottom < getContext().getResources().getDimensionPixelSize(R.dimen.uikit_default_title_bar_height) + getStatusBarHeight() || rect.top > UIUtils.getScreenHeight(getContext())) {
                LJLL();
            }
        }
    }

    public final void LJLLILLLL() {
        View viewRealView;
        IPoiLynxKitDelegate iPoiLynxKitDelegate = this.W;
        if (iPoiLynxKitDelegate != null) {
            viewRealView = iPoiLynxKitDelegate.realView();
        } else {
            viewRealView = null;
        }
        if (LJLJLLL(viewRealView) && !this.y1) {
            IPoiLynxKitDelegate iPoiLynxKitDelegate2 = this.W;
            if (iPoiLynxKitDelegate2 != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("isPage", false);
                jSONObject.put("enableVideoAutoPlay", !FloatWindowHelper.LIZJ());
                iPoiLynxKitDelegate2.sendEvent("onCompleteShow", jSONObject);
            }
            this.y1 = true;
            this.C1 = false;
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() throws JSONException {
        super.onDetachedFromWindow();
        this.V3 = false;
        if (!this.C1) {
            IPoiLynxKitDelegate iPoiLynxKitDelegate = this.W;
            if (iPoiLynxKitDelegate != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("isPage", false);
                jSONObject.put("enableVideoAutoPlay", !FloatWindowHelper.LIZJ());
                iPoiLynxKitDelegate.sendEvent("onCompleteHide", jSONObject);
            }
            this.C1 = true;
            this.y1 = false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final int getUgcNpsCardType() {
        /*
            r6 = this;
            r5 = 0
            com.bytedance.ies.ugc.aweme.cube.api.model.CubeInternalSchemaModel r0 = com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView.LJJL(r6)     // Catch: java.lang.Throwable -> L3a
            java.lang.String r2 = r0.getLynxChannel()     // Catch: java.lang.Throwable -> L3a
            java.lang.String r1 = r0.getLynxBundle()     // Catch: java.lang.Throwable -> L3a
            java.lang.String r0 = "aweme_poi_lynx_poi_ugc"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)     // Catch: java.lang.Throwable -> L3a
            if (r0 == 0) goto L19
            r0 = r6
            if (r0 == 0) goto L19
            goto L1b
        L19:
            r1 = r5
            goto L28
        L1b:
            java.lang.String r0 = "nps_survey_card/template.js"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)     // Catch: java.lang.Throwable -> L3a
            if (r0 == 0) goto L2c
            r0 = 1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L3a
        L28:
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L3a
            goto L4d
        L2c:
            java.lang.String r0 = "nps_survey_card_v2/template.js"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)     // Catch: java.lang.Throwable -> L3a
            if (r0 == 0) goto L19
            r0 = 2
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L3a
            goto L28
        L3a:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.new1.com3.poi114"
            java.lang.String r2 = "gugnpscarty"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
        L4d:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 != 0) goto L54
            r5 = r1
        L54:
            java.lang.Integer r5 = (java.lang.Integer) r5
            if (r5 == 0) goto L5d
            int r0 = r5.intValue()
            return r0
        L5d:
            r0 = -1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.newdetail.component.PoiDetailLynxView.getUgcNpsCardType():int");
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView, com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void LJJJJJL() {
        super.LJJJJJL();
        getDataCenter().LJJJJLI().removeObserver(this.P2);
        getDataCenter().LJJJJ().removeObserver(this.V2);
        getDataCenter().LJIJJLI().removeObserver(this.T2);
        getDataCenter().LJJJJZ(1, "ogc_feed_finish").removeObserver(this.o3);
        getDataCenter().LJJJJZ(1, "poiHeadShowPics").removeObserver(this.G3);
    }

    public final boolean LJLJL() {
        Object objCreateFailure;
        Object obj = null;
        try {
            CubeInternalSchemaModel cubeInternalSchemaModelLJJL = AbsDitoBaseLynxView.LJJL(this);
            String lynxChannel = cubeInternalSchemaModelLJJL.getLynxChannel();
            String lynxBundle = cubeInternalSchemaModelLJJL.getLynxBundle();
            if (!Intrinsics.areEqual(lynxChannel, "aweme_poi_lynx_poi_ugc") || this == null) {
                objCreateFailure = null;
            } else {
                objCreateFailure = Boolean.valueOf(Intrinsics.areEqual(lynxBundle, "rate_entry_card/template.js"));
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.new1.com3.poi114", "isratent1car", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final void LJLLL() {
        View viewRealView;
        long jLongValue;
        IPoiLynxKitDelegate iPoiLynxKitDelegate;
        IPoiLynxKitDelegate iPoiLynxKitDelegate2 = this.W;
        if (iPoiLynxKitDelegate2 != null && (viewRealView = iPoiLynxKitDelegate2.realView()) != null) {
            int iLJLJJLL = LJLJJLL("poi_lynx_card_scroll_rect");
            Long l = (Long) ((LinkedHashMap) this.v2).get("poi_lynx_card_scroll_rect");
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            if (this.V3 && iLJLJJLL > 0 && System.currentTimeMillis() - jLongValue > iLJLJJLL) {
                if (viewRealView.getGlobalVisibleRect(new Rect()) && (iPoiLynxKitDelegate = this.W) != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("left", UnitUtils.px2dp(r5.left));
                    jSONObject.put("top", UnitUtils.px2dp(r5.top));
                    jSONObject.put("right", UnitUtils.px2dp(r5.right));
                    jSONObject.put("bottom", UnitUtils.px2dp(r5.bottom));
                    iPoiLynxKitDelegate.sendEvent("poi_lynx_card_scroll_rect", jSONObject);
                }
                this.v2.put("poi_lynx_card_scroll_rect", Long.valueOf(System.currentTimeMillis()));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView, com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onDestroy() throws JSONException {
        String schema;
        String str;
        String str2;
        String str3;
        String str4;
        String strLJIIJ;
        CubeContext cubeContext;
        CubeInternalSchemaModel cubeInternalSchemaModelLIZJ;
        super.onDestroy();
        if (!this.g1 || !this.u1) {
            long j = this.x1 - this.v1;
            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.v1;
            String strLIZ = C439640H5r.LIZ(PoiMonitorScenes.POI_DETAIL_LYNX_UNLOAD);
            IPoiLynxKitDelegate iPoiLynxKitDelegate = this.W;
            if (iPoiLynxKitDelegate == null || (cubeContext = iPoiLynxKitDelegate.getCubeContext()) == null || (cubeInternalSchemaModelLIZJ = cubeContext.LIZJ()) == null || (schema = cubeInternalSchemaModelLIZJ.getSchema()) == null) {
                schema = "";
            }
            C439640H5r.LIZJ(strLIZ, "lynx_url", schema);
            C439640H5r.LIZJ(strLIZ, "lynx_update_time", String.valueOf(j));
            boolean z = this.u1;
            String str5 = ProfileManager.VERSION;
            if (!z) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            C439640H5r.LIZJ(strLIZ, "loaded", str);
            LynxDitoModel lynxDitoModel = (LynxDitoModel) getModel();
            if (lynxDitoModel != null && (strLJIIJ = lynxDitoModel.LJIIJ()) != null && strLJIIJ.length() != 0) {
                str2 = "0";
            } else {
                str2 = ProfileManager.VERSION;
            }
            C439640H5r.LIZJ(strLIZ, "raw_data_empty", str2);
            PoiBundle poiBundle = this.L0;
            if (poiBundle == null || (str3 = poiBundle.backendType) == null) {
                str3 = "";
            }
            C439640H5r.LIZJ(strLIZ, "poi_backend_type", str3);
            if (!this.g1) {
                str5 = "0";
            }
            C439640H5r.LIZJ(strLIZ, "initied", str5);
            PoiBundle poiBundle2 = this.L0;
            if (poiBundle2 == null || (str4 = poiBundle2.poiId) == null) {
                str4 = "";
            }
            C439640H5r.LIZJ(strLIZ, "poi_id", str4);
            C439640H5r.LIZJ(strLIZ, "current_time", String.valueOf(jElapsedRealtime));
            C439640H5r.LIZIZ(strLIZ);
        }
        ConcurrentHashSet<ICubeGlobalListener> concurrentHashSet = Cube.LIZ;
        Cube.LJIIL(this.W);
        getDataCenter().LJJJJZ(1, "ugc_comment_intent_action").removeObserver(this.C3);
        getDataCenter().LJJJJZ(1, "ugc_nps_open").removeObserver(this.H3);
        EventCenter.unregisterJsEventSubscriber("poi_lynx_card_remove", this.b4);
        EventCenter.unregisterJsEventSubscriber("poi_lynx_dispatch_action", this.b4);
        EventCenter.unregisterJsEventSubscriber("set_scroll_event_frequency", this.b4);
        if (StringsKt__StringsKt.contains$default((CharSequence) LJLJJI(""), (CharSequence) "bottom_key_action_bar", false, 2, (Object) null)) {
            EventCenter.unregisterJsEventSubscriber("bottom_key_action_bar_status_event", this.b4);
        }
        EventBusWrapper.unregister(this);
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView, com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onCreate() {
        PoiDetail poiDetail;
        PoiBundle poiBundle;
        C1909420zg9 c1909420zg9;
        C2226408h9 c2226408h9;
        C1914950zp4 c1914950zp4;
        C1913900znN c1913900znN;
        boolean z;
        long jLongValue;
        String str;
        String str2;
        String str3;
        Long l;
        super.onCreate();
        EventBusWrapper.register(this);
        Object obj = getDitoViewModel().z.get("poi_detail");
        if (obj instanceof PoiDetail) {
            poiDetail = (PoiDetail) obj;
        } else {
            poiDetail = null;
        }
        this.H0 = poiDetail;
        Object obj2 = getDitoViewModel().z.get("poi_bundle");
        if (obj2 instanceof PoiBundle) {
            poiBundle = (PoiBundle) obj2;
        } else {
            poiBundle = null;
        }
        this.L0 = poiBundle;
        Object obj3 = getDitoViewModel().z.get("card_style");
        if (obj3 instanceof C1909420zg9) {
            c1909420zg9 = (C1909420zg9) obj3;
        } else {
            c1909420zg9 = null;
        }
        this.P0 = c1909420zg9;
        Object obj4 = getDitoViewModel().z.get("skin_style");
        if (obj4 instanceof C2226408h9) {
            c2226408h9 = (C2226408h9) obj4;
        } else {
            c2226408h9 = null;
        }
        this.V0 = c2226408h9;
        Object obj5 = getDitoViewModel().z.get("render_task_manager");
        if (obj5 instanceof C1914950zp4) {
            c1914950zp4 = (C1914950zp4) obj5;
        } else {
            c1914950zp4 = null;
        }
        this.L1 = c1914950zp4;
        Object obj6 = getDitoViewModel().z.get("PoiDetailNewPageParams");
        if (obj6 instanceof C1913900znN) {
            c1913900znN = (C1913900znN) obj6;
        } else {
            c1913900znN = null;
        }
        if (c1913900znN != null && !c1913900znN.LIZ()) {
            z = true;
        } else {
            z = false;
        }
        this.T1 = z;
        CubeInternalSchemaModel cubeInternalSchemaModelLJJL = AbsDitoBaseLynxView.LJJL(this);
        String lynxChannel = cubeInternalSchemaModelLJJL.getLynxChannel();
        String lynxBundle = cubeInternalSchemaModelLJJL.getLynxBundle();
        if (C041T.LIZ(lynxChannel) && C041T.LIZ(lynxBundle)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(lynxChannel);
            sb.append('/');
            sb.append(lynxBundle);
            String strRelease = StringBuilderCache.release(sb);
            C1914950zp4 c1914950zp42 = this.L1;
            if (c1914950zp42 != null) {
                c1914950zp42.LIZIZ(strRelease);
            }
            this.P1 = strRelease;
        }
        Object obj7 = getDitoViewModel().z.get("request_finish_time");
        if ((obj7 instanceof Long) && (l = (Long) obj7) != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        this.v1 = jLongValue;
        getDataCenter().LJJJJZ(1, "ugc_comment_intent_action").observe(this, this.C3);
        getDataCenter().LJJJJZ(1, "ugc_nps_open").observe(this, this.H3);
        getDataCenter().LJJLIIIJL().observe(this, new C510360Jt9(new ALambdaS921S0100000_37(this, 380)));
        getDataCenter().LJJLIIIJJIZ().observe(this, new C510360Jt9(new ALambdaS921S0100000_37(this, 381)));
        String str4 = this.H2;
        PoiBundle poiBundle2 = this.L0;
        if (poiBundle2 == null || (str = poiBundle2.poiId) == null) {
            str = "";
        }
        C439640H5r.LIZJ(str4, "poi_id", str);
        String str5 = this.H2;
        PoiBundle poiBundle3 = this.L0;
        if (poiBundle3 == null || (str2 = poiBundle3.backendType) == null) {
            str2 = "";
        }
        C439640H5r.LIZJ(str5, "poi_backend_type", str2);
        String str6 = this.H2;
        PoiBundle poiBundle4 = this.L0;
        if (poiBundle4 == null || (str3 = poiBundle4.from) == null) {
            str3 = "";
        }
        C439640H5r.LIZJ(str6, "enter_from", str3);
        EventCenter.registerJsEventSubscriber("poi_lynx_card_remove", this.b4);
        EventCenter.registerJsEventSubscriber("poi_lynx_dispatch_action", this.b4);
        EventCenter.registerJsEventSubscriber("set_scroll_event_frequency", this.b4);
        getDataCenter().LIZJ().observe(this, new C510360Jt9(new ALambdaS921S0100000_37(this, 382)));
        if (StringsKt__StringsKt.contains$default((CharSequence) LJLJJI(""), (CharSequence) "bottom_key_action_bar", false, 2, (Object) null)) {
            EventCenter.registerJsEventSubscriber("bottom_key_action_bar_status_event", this.b4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v12, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v56, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    @Override // com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView, com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void LJJJJI() throws JSONException {
        Object obj;
        Boolean bool;
        final boolean zBooleanValue;
        DitoNode ditoNode;
        Map<String, String> template;
        String str;
        final String bundle;
        String channel;
        String strLJIIJ;
        String strLJIIJ2;
        DelegateStatus delegateStatusLIZ;
        long version;
        ResourceInfo resourceInfo;
        C1910320zhb c1910320zhb;
        String str2;
        View viewRealView;
        CubeConfig cubeConfig;
        View viewRealView2;
        CubeContext cubeContext;
        C0H2R c0h2r;
        String str3;
        IPoiLynxKitDelegate iPoiLynxKitDelegateLIZ;
        Map<String, Object> map;
        super.LJJJJI();
        getDataCenter().LJJJJLI().observe(this, this.P2);
        getDataCenter().LJJJJ().observe(this, this.V2);
        getDataCenter().LJIJJLI().observe(this, this.T2);
        getDataCenter().LJJJJZ(1, "ogc_feed_finish").observe(this, this.o3);
        getDataCenter().LJJJJZ(1, "poiHeadShowPics").observe(this, this.G3);
        ?? model = getModel();
        View viewRealView3 = null;
        if (model != 0 && (map = model.LIZLLL) != null) {
            obj = ((LinkedHashMap) map).get("fmp_invalid_tag");
        } else {
            obj = null;
        }
        if (obj instanceof Boolean) {
            bool = (Boolean) obj;
        } else {
            bool = null;
        }
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        ?? model2 = getModel();
        if (model2 != 0 && (ditoNode = model2.LIZIZ.LIZ) != null && (template = ditoNode.getTemplate()) != null && (str = template.get("url")) != null) {
            C1GFB c1gfb = C1GFB.LIZ;
            c1gfb.getClass();
            GeckoInfo geckoInfo = GeckoInfo.Companion.parse(str);
            if (geckoInfo != null) {
                bundle = geckoInfo.getBundle();
                channel = geckoInfo.getChannel();
            } else {
                bundle = null;
                channel = null;
            }
            int ugcNpsCardType = getUgcNpsCardType();
            boolean zLJLJL = LJLJL();
            List<String> list = C028L.LIZ;
            Pair[] pairArr = new Pair[2];
            String str4 = getDitoViewModel().y.get("dito_trace_session_id");
            String str5 = "";
            if (str4 == null) {
                str4 = "";
            }
            pairArr[0] = TuplesKt.to("trace_session_id", str4);
            pairArr[1] = TuplesKt.to("font_scale", String.valueOf(LargeFontModeService.LIZ().getCurrentFontScale()));
            String strLIZ = C028L.LIZ(str, MapsKt__MapsKt.mutableMapOf(pairArr), null, 12);
            if (strLIZ == null) {
                strLIZ = str;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            c1gfb.getClass();
            CubeInternalSchemaModel cubeInternalSchemaModelLIZLLL = C1GFB.LIZLLL(jCurrentTimeMillis, strLIZ);
            cubeInternalSchemaModelLIZLLL.getSchema();
            if (this.W == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("lynxview://");
                sb.append(channel);
                sb.append('/');
                sb.append(bundle);
                String strRelease = StringBuilderCache.release(sb);
                if (ABManager.getInstance().getIntValue(true, "poi_lynx_code_cache", 31744, 0) == 1 && Intrinsics.areEqual(strRelease, "lynxview://poi_lynx_poi_detail_shelf/list_card_v3/template.js")) {
                    iPoiLynxKitDelegateLIZ = DitoCubeUtilsKt.LIZ(this, "goods_shelf_cube_cache_key", "cube_new_poi_detail_goods_shelf", cubeInternalSchemaModelLIZLLL);
                } else {
                    if (ugcNpsCardType != 2 && !zLJLJL) {
                        str3 = "cube_new_poi_detail";
                    } else {
                        str3 = "cube_poi_ugc";
                    }
                    iPoiLynxKitDelegateLIZ = DitoCubeUtilsKt.LIZ(this, "new_poi_detail_lynx_cube_cache_key", str3, cubeInternalSchemaModelLIZLLL);
                }
                this.W = iPoiLynxKitDelegateLIZ;
            }
            if (this.W != null) {
                String str6 = this.b1;
                LynxDitoModel lynxDitoModel = (LynxDitoModel) getModel();
                if (lynxDitoModel != null) {
                    strLJIIJ = lynxDitoModel.LJIIJ();
                } else {
                    strLJIIJ = null;
                }
                if (!Intrinsics.areEqual(str6, strLJIIJ) && !getHasSubStick()) {
                    C1906170zau c1906170zau = (C1906170zau) getModel();
                    if (c1906170zau != null) {
                        c1906170zau.LJIIL = this.W;
                    }
                    this.g1 = true;
                    this.x1 = SystemClock.elapsedRealtime();
                    LynxDitoModel lynxDitoModel2 = (LynxDitoModel) getModel();
                    if (lynxDitoModel2 != null) {
                        strLJIIJ2 = lynxDitoModel2.LJIIJ();
                    } else {
                        strLJIIJ2 = null;
                    }
                    this.b1 = strLJIIJ2;
                    C439640H5r.LIZJ(this.H2, "lynx_url", str);
                    String str7 = this.H2;
                    PoiMetricNames metricName = PoiMetricNames.LAUNCH_DURATION;
                    Intrinsics.checkNotNullParameter(metricName, "metricName");
                    if (str7 != null && (c0h2r = (C0H2R) ((HashMap) C439640H5r.LIZ).get(str7)) != null) {
                        String metricName2 = metricName.getMetricNames();
                        Intrinsics.checkNotNullParameter(metricName2, "metricName");
                        ((HashMap) c0h2r.LIZIZ).put(metricName2, Long.valueOf(SystemClock.elapsedRealtime()));
                    }
                    if (!this.p1) {
                        IPoiLynxKitDelegate iPoiLynxKitDelegate = this.W;
                        if (iPoiLynxKitDelegate != null) {
                            iPoiLynxKitDelegate.setOnSizeChangedListener(new ALambdaS33S1110000_37(this, bundle, zBooleanValue, 2));
                        }
                        IPoiLynxKitDelegate iPoiLynxKitDelegate2 = this.W;
                        if (iPoiLynxKitDelegate2 != null) {
                            iPoiLynxKitDelegate2.addCubeListener(new DitoCubeListener() { // from class: X.0zom
                                @Override // com.bytedance.ies.ugc.aweme.dito.lynx.DitoCubeListener, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener.Base, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
                                public final void onFirstScreen(CubeContext context) {
                                    Intrinsics.checkNotNullParameter(context, "context");
                                    final PoiDetailLynxView poiDetailLynxView = this.e;
                                    TimonTransmit.android_view_View_post(poiDetailLynxView, new Runnable() { // from class: X.0zou
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            poiDetailLynxView.LJLLILLLL();
                                        }
                                    });
                                }

                                @Override // com.bytedance.ies.ugc.aweme.dito.lynx.DitoCubeListener, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener.Base, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
                                public final void onLoadSuccess(CubeContext context) throws JSONException {
                                    Intrinsics.checkNotNullParameter(context, "context");
                                    this.e.setLoadStatus(TaskStatus.SUCCESS);
                                    this.e.u1 = true;
                                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                                    PoiDetailLynxView poiDetailLynxView = this.e;
                                    long j = jElapsedRealtime - poiDetailLynxView.v1;
                                    if (j > 0) {
                                        C439640H5r.LIZJ(poiDetailLynxView.H2, "create_until_first_screen_time", String.valueOf(j));
                                    }
                                    C439640H5r.LIZLLL(this.e.H2, PoiMetricNames.LAUNCH_DURATION);
                                    C439640H5r.LIZIZ(this.e.H2);
                                }

                                @Override // com.bytedance.ies.ugc.aweme.dito.lynx.DitoCubeListener, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener.Base, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
                                public final void onPageUpdate(CubeContext context) {
                                    IPoiLynxKitDelegate iPoiLynxKitDelegate3;
                                    View viewRealView4;
                                    View viewRealView5;
                                    Intrinsics.checkNotNullParameter(context, "context");
                                    IPoiLynxKitDelegate iPoiLynxKitDelegate4 = this.e.W;
                                    if ((iPoiLynxKitDelegate4 != null && (viewRealView5 = iPoiLynxKitDelegate4.realView()) != null && viewRealView5.getVisibility() == 0) || (iPoiLynxKitDelegate3 = this.e.W) == null || (viewRealView4 = iPoiLynxKitDelegate3.realView()) == null) {
                                        return;
                                    }
                                    viewRealView4.setVisibility(0);
                                }

                                @Override // com.bytedance.ies.ugc.aweme.dito.lynx.DitoCubeListener, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener.Base, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
                                public final void onTimingSetup(CubeContext context, Map<String, Object> map2) throws JSONException {
                                    long version2;
                                    ResourceInfo resourceInfo2;
                                    Intrinsics.checkNotNullParameter(context, "context");
                                    super.onTimingSetup(context, map2);
                                    try {
                                        JSONObject jSONObject = new JSONObject();
                                        if (map2 != null) {
                                            C02A4.LIZ(map2, jSONObject);
                                        }
                                        MutableLiveData mutableLiveDataLJJJJZ = this.e.getDataCenter().LJJJJZ(1, "lynx_timeline_live_data");
                                        String str8 = bundle;
                                        if (str8 == null) {
                                            str8 = "";
                                        }
                                        JSONObject jSONObjectPut = jSONObject.put("bundle", str8);
                                        IPoiLynxKitDelegate iPoiLynxKitDelegate3 = this.e.W;
                                        if (iPoiLynxKitDelegate3 != null && (resourceInfo2 = iPoiLynxKitDelegate3.getResourceInfo()) != null) {
                                            version2 = resourceInfo2.getVersion();
                                        } else {
                                            version2 = -1;
                                        }
                                        mutableLiveDataLJJJJZ.setValue(jSONObjectPut.put("gecko_id", String.valueOf(version2)));
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.com3.PoiDetailLynxView$onBindData$2", "otimset3", "java/lang/Exception", ProfileManager.VERSION);
                                        CrashlyticsWrapper.logException(e);
                                    }
                                }

                                /* JADX WARN: Type inference failed for: r0v6, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
                                @Override // com.bytedance.ies.ugc.aweme.dito.lynx.DitoCubeListener, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener.Base, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
                                public final void onReceivedError(CubeContext context, CubeLynxError cubeLynxError) throws JSONException {
                                    boolean z;
                                    String str8;
                                    long version2;
                                    ResourceInfo resourceInfo2;
                                    C1910320zhb c1910320zhb2;
                                    String errorMsg;
                                    Intrinsics.checkNotNullParameter(context, "context");
                                    super.onReceivedError(context, cubeLynxError);
                                    if (cubeLynxError != null && cubeLynxError.getErrorCode() == 100) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    String str9 = "";
                                    if (z || (cubeLynxError != null && (cubeLynxError.getErrorCode() == 103 || cubeLynxError.getErrorCode() == 102))) {
                                        MutableLiveData mutableLiveDataLJJJJZ = this.e.getDataCenter().LJJJJZ(1, "lynx_fmp_live_data");
                                        JSONObject jSONObject = new JSONObject();
                                        ?? model3 = this.e.getModel();
                                        if (model3 == 0 || (c1910320zhb2 = model3.LIZIZ) == null || (str8 = c1910320zhb2.LIZIZ) == null) {
                                            str8 = "";
                                        }
                                        JSONObject jSONObjectPut = jSONObject.put("viewTag", str8).put("isSuccess", "0").put("bundleName", bundle).put("height", this.e.getHeight());
                                        IPoiLynxKitDelegate iPoiLynxKitDelegate3 = this.e.W;
                                        if (iPoiLynxKitDelegate3 != null && (resourceInfo2 = iPoiLynxKitDelegate3.getResourceInfo()) != null) {
                                            version2 = resourceInfo2.getVersion();
                                        } else {
                                            version2 = -1;
                                        }
                                        mutableLiveDataLJJJJZ.setValue(jSONObjectPut.put("geckoId", version2).put("fmpInvalid", zBooleanValue));
                                        this.e.setLoadStatus(TaskStatus.FAIL);
                                    }
                                    PoiDetailLynxView poiDetailLynxView = this.e;
                                    poiDetailLynxView.u1 = true;
                                    String str10 = poiDetailLynxView.H2;
                                    if (cubeLynxError != null && (errorMsg = cubeLynxError.getErrorMsg()) != null) {
                                        str9 = errorMsg;
                                    }
                                    C439640H5r.LIZJ(str10, "lynx_error", str9);
                                    C439640H5r.LIZLLL(this.e.H2, PoiMetricNames.LAUNCH_DURATION);
                                    C439640H5r.LIZIZ(this.e.H2);
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(this.e, false, 6);
                                }

                                @Override // com.bytedance.ies.ugc.aweme.dito.lynx.DitoCubeListener, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener.Base, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
                                public final void onLoadUriFailed(String uri, CubeContext context, Throwable cause) {
                                    Intrinsics.checkNotNullParameter(uri, "uri");
                                    Intrinsics.checkNotNullParameter(context, "context");
                                    Intrinsics.checkNotNullParameter(cause, "cause");
                                    super.onLoadUriFailed(uri, context, cause);
                                    this.e.setLoadStatus(TaskStatus.FAIL);
                                }
                            });
                        }
                        this.p1 = true;
                    }
                    IPoiLynxKitDelegate iPoiLynxKitDelegate3 = this.W;
                    if (iPoiLynxKitDelegate3 != null) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("appTheme", "light");
                        iPoiLynxKitDelegate3.updateGlobalProps(linkedHashMap, cubeInternalSchemaModelLIZLLL);
                    }
                    IPoiLynxKitDelegate iPoiLynxKitDelegate4 = this.W;
                    if (iPoiLynxKitDelegate4 != null && (cubeContext = iPoiLynxKitDelegate4.getCubeContext()) != null) {
                        delegateStatusLIZ = cubeContext.LIZ();
                    } else {
                        delegateStatusLIZ = null;
                    }
                    if (delegateStatusLIZ == DelegateStatus.SUCCESS) {
                        Map<String, Object> lynxParams = getLynxParams();
                        IPoiLynxKitDelegate iPoiLynxKitDelegate5 = this.W;
                        if (iPoiLynxKitDelegate5 != null) {
                            cubeConfig = iPoiLynxKitDelegate5.getCubeConfig();
                        } else {
                            cubeConfig = null;
                        }
                        lynxParams.put("queryItems", C1GFB.LJIIIZ(cubeInternalSchemaModelLIZLLL, cubeConfig));
                        IPoiLynxKitDelegate iPoiLynxKitDelegate6 = this.W;
                        if (iPoiLynxKitDelegate6 != null) {
                            IPoiLynxKitDelegate.DefaultImpls.updateData$default(iPoiLynxKitDelegate6, cubeInternalSchemaModelLIZLLL, lynxParams, null, 4, null);
                        }
                        IPoiLynxKitDelegate iPoiLynxKitDelegate7 = this.W;
                        if (iPoiLynxKitDelegate7 != null && (viewRealView2 = iPoiLynxKitDelegate7.realView()) != null) {
                            viewRealView2.setVisibility(4);
                        }
                        setLoadStatus(TaskStatus.SUCCESS);
                    } else {
                        IPoiLynxKitDelegate iPoiLynxKitDelegate8 = this.W;
                        if (iPoiLynxKitDelegate8 != null) {
                            iPoiLynxKitDelegate8.load(cubeInternalSchemaModelLIZLLL, new ALambdaS921S0100000_37(this, 379));
                        }
                    }
                    IPoiLynxKitDelegate iPoiLynxKitDelegate9 = this.W;
                    if (iPoiLynxKitDelegate9 == null || (viewRealView = iPoiLynxKitDelegate9.realView()) == null || viewRealView.getParent() == null) {
                        if (StringsKt__StringsKt.contains$default((CharSequence) cubeInternalSchemaModelLIZLLL.getLynxBundle(), (CharSequence) "head_info_new", false, 2, (Object) null)) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0zaz
                                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                                public final void onGlobalLayout() throws JSONException {
                                    MutableLiveData mutableLiveDataLJJJJZ = this.a.getDataCenter().LJJJJZ(1, "head_lynx_card_height");
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.put("height", this.a.getHeight());
                                    mutableLiveDataLJJJJZ.setValue(jSONObject);
                                }
                            });
                        }
                        if (TextUtils.equals(Uri.parse(str).getQueryParameter("head_card"), "true")) {
                            this.y2 = true;
                        }
                        IPoiLynxKitDelegate iPoiLynxKitDelegate10 = this.W;
                        if (iPoiLynxKitDelegate10 != null) {
                            viewRealView3 = iPoiLynxKitDelegate10.realView();
                        }
                        addView(viewRealView3);
                    }
                    MutableLiveData mutableLiveDataLJJJJZ = getDataCenter().LJJJJZ(1, "lynx_fmp_live_data");
                    JSONObject jSONObject = new JSONObject();
                    ?? model3 = getModel();
                    if (model3 != 0 && (c1910320zhb = model3.LIZIZ) != null && (str2 = c1910320zhb.LIZIZ) != null) {
                        str5 = str2;
                    }
                    JSONObject jSONObjectPut = jSONObject.put("viewTag", str5).put("isSuccess", ProfileManager.VERSION).put("bundleName", bundle).put("height", getHeight());
                    IPoiLynxKitDelegate iPoiLynxKitDelegate11 = this.W;
                    if (iPoiLynxKitDelegate11 != null && (resourceInfo = iPoiLynxKitDelegate11.getResourceInfo()) != null) {
                        version = resourceInfo.getVersion();
                    } else {
                        version = -1;
                    }
                    mutableLiveDataLJJJJZ.setValue(jSONObjectPut.put("geckoId", version).put("fmpInvalid", zBooleanValue));
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v102, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v63, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    public final Map<String, Object> getLynxParams() {
        String str;
        String str2;
        String strLJIIJ;
        String str3;
        String str4;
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
        JSONObject jSONObject;
        Map<String, Object> mapLIZ;
        String str18;
        String str19;
        String str20;
        String str21;
        String str22;
        String str23;
        int iIntValue;
        String str24;
        int iIntValue2;
        HashMap<String, String> map;
        String str25;
        Integer intOrNull;
        HashMap<String, String> map2;
        HashMap<String, String> map3;
        String str26;
        Integer intOrNull2;
        HashMap<String, String> map4;
        HashMap<String, String> map5;
        HashMap<String, String> map6;
        String str27;
        PoiBundle poiBundle = this.L0;
        String str28 = null;
        if (poiBundle != null) {
            str = poiBundle.cityCode;
        } else {
            str = null;
        }
        if (C160M.LIZJ(str)) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LynxDitoModel lynxDitoModel = (LynxDitoModel) getModel();
        String str29 = "";
        if (lynxDitoModel == null || (strLJIIJ = lynxDitoModel.LJIIJ()) == null) {
            strLJIIJ = "";
        }
        linkedHashMap.put("raw_data", strLJIIJ);
        PoiBundle poiBundle2 = this.L0;
        if (poiBundle2 == null || (str3 = poiBundle2.awemeid) == null) {
            str3 = "";
        }
        linkedHashMap.put("item_id", str3);
        linkedHashMap.put("enter_from", "poi_page");
        PoiBundle poiBundle3 = this.L0;
        if (poiBundle3 == null || (str4 = poiBundle3.enterId) == null) {
            str4 = "";
        }
        linkedHashMap.put("poi_enter_id", str4);
        PoiBundle poiBundle4 = this.L0;
        if (poiBundle4 == null || (str5 = poiBundle4.enterMethod) == null) {
            str5 = "";
        }
        linkedHashMap.put("poi_enter_method", str5);
        PoiBundle poiBundle5 = this.L0;
        if (poiBundle5 == null || (str6 = poiBundle5.from) == null) {
            str6 = "";
        }
        linkedHashMap.put("poi_enter_page", str6);
        PoiBundle poiBundle6 = this.L0;
        if (poiBundle6 == null || (str7 = poiBundle6.authorId) == null) {
            str7 = "";
        }
        linkedHashMap.put("author_id", str7);
        PoiBundle poiBundle7 = this.L0;
        if (poiBundle7 == null || (str8 = poiBundle7.poiId) == null) {
            str8 = "";
        }
        linkedHashMap.put("poi_id", str8);
        PoiBundle poiBundle8 = this.L0;
        if (poiBundle8 == null || (str9 = poiBundle8.backendType) == null) {
            str9 = "";
        }
        linkedHashMap.put("poi_backend_type", str9);
        linkedHashMap.put("poi_device_samecity", str2);
        linkedHashMap.put("force_theme", "");
        PoiBundle poiBundle9 = this.L0;
        if (poiBundle9 == null || (str10 = poiBundle9.previousPageExtra) == null) {
            str10 = "";
        }
        linkedHashMap.put("previous_page", str10);
        PoiBundle poiBundle10 = this.L0;
        if (poiBundle10 == null || (str11 = poiBundle10.cityCode) == null) {
            str11 = "";
        }
        linkedHashMap.put("city_info", str11);
        PoiBundle poiBundle11 = this.L0;
        if (poiBundle11 == null || (str12 = poiBundle11.enterSource) == null) {
            str12 = "";
        }
        linkedHashMap.put("enter_source", str12);
        PoiBundle poiBundle12 = this.L0;
        if (poiBundle12 == null || (str13 = poiBundle12.adCreativeId) == null) {
            str13 = "";
        }
        linkedHashMap.put("ad_creativeid", str13);
        PoiBundle poiBundle13 = this.L0;
        if (poiBundle13 == null || (str14 = poiBundle13.adGroupId) == null) {
            str14 = "";
        }
        linkedHashMap.put("ad_groupid", str14);
        PoiBundle poiBundle14 = this.L0;
        if (poiBundle14 == null || (str15 = poiBundle14.adLogExtra) == null) {
            str15 = "";
        }
        linkedHashMap.put("ad_logextra", str15);
        PoiBundle poiBundle15 = this.L0;
        if (poiBundle15 == null || (str16 = poiBundle15.serviceType) == null) {
            str16 = "";
        }
        linkedHashMap.put("service_type_bury", str16);
        linkedHashMap.put("preload", Boolean.FALSE);
        linkedHashMap.put("use_native_module", Integer.valueOf(ABManager.getInstance().getIntValue(true, "poi_lynx_method_type_android", 31744, 1)));
        PoiBundle poiBundle16 = this.L0;
        if (poiBundle16 == null || (str17 = poiBundle16.fToken) == null) {
            str17 = "";
        }
        linkedHashMap.put("f_task_token", str17);
        linkedHashMap.put("font_scale", String.valueOf(LargeFontModeService.LIZ().getCurrentFontScale()));
        String str30 = getDitoViewModel().y.get("dito_trace_session_id");
        if (str30 == null) {
            str30 = "";
        }
        linkedHashMap.put("trace_session_id", str30);
        Boolean bool = Boolean.TRUE;
        linkedHashMap.put("is_dito_container", bool);
        C1909420zg9 c1909420zg9 = this.P0;
        if (c1909420zg9 != null) {
            jSONObject = c1909420zg9.LIZ();
        } else {
            jSONObject = new JSONObject();
        }
        linkedHashMap.put("poi_detail_style", jSONObject);
        C2226408h9 c2226408h9 = this.V0;
        if (c2226408h9 != null) {
            ?? model = getModel();
            if (model != 0) {
                str27 = model.LIZIZ.LIZIZ;
            } else {
                str27 = null;
            }
            mapLIZ = c2226408h9.LIZ(str27);
        } else {
            mapLIZ = null;
        }
        boolean zIsCollected = false;
        if (mapLIZ != null && (!mapLIZ.isEmpty())) {
            linkedHashMap.put("poi_skin_style", mapLIZ);
        }
        if (getUgcNpsCardType() > 0) {
            PoiBundle poiBundle17 = this.L0;
            if (poiBundle17 != null && (map6 = poiBundle17.ugcMobParams) != null) {
                str22 = map6.get("comment_mode");
            } else {
                str22 = null;
            }
            PoiBundle poiBundle18 = this.L0;
            if (poiBundle18 != null && (map5 = poiBundle18.ugcMobParams) != null) {
                str23 = map5.get("module_after_comment");
            } else {
                str23 = null;
            }
            PoiBundle poiBundle19 = this.L0;
            if (poiBundle19 != null && (map4 = poiBundle19.ugcMobParams) != null) {
                str28 = map4.get("page_name");
            }
            PoiBundle poiBundle20 = this.L0;
            if (poiBundle20 != null && (map3 = poiBundle20.ugcMobParams) != null && (str26 = map3.get("comment_cnt")) != null && (intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(str26)) != null) {
                iIntValue = intOrNull2.intValue();
            } else {
                iIntValue = 0;
            }
            PoiBundle poiBundle21 = this.L0;
            if (poiBundle21 == null || (map2 = poiBundle21.ugcMobParams) == null || (str24 = map2.get("poi_evaluate_score")) == null) {
                str24 = "";
            }
            PoiBundle poiBundle22 = this.L0;
            if (poiBundle22 != null && (map = poiBundle22.ugcMobParams) != null && (str25 = map.get("valid_comment_cnt")) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str25)) != null) {
                iIntValue2 = intOrNull.intValue();
            } else {
                iIntValue2 = 0;
            }
            NpsLogParams npsLogParams = new NpsLogParams(str22, str28, Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2), str24, str23);
            GsonBuilder gsonBuilder = new GsonBuilder();
            gsonBuilder.disableHtmlEscaping();
            String json = GsonProtectorUtils.toJson(gsonBuilder.create(), npsLogParams);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            linkedHashMap.put("nps_log_params", json);
        }
        if (LJLJL()) {
            linkedHashMap.put("creation_id", C167H.LIZJ());
        }
        linkedHashMap.put("use_lepus_bridge", Integer.valueOf(ABManager.getInstance().getIntValue(true, "poi_use_lepus_bridge", 31744, 1)));
        linkedHashMap.put("ui_efficient_opt", bool);
        PoiBundle poiBundle23 = this.L0;
        if (poiBundle23 == null || (str18 = poiBundle23.lifeExtraInfo) == null) {
            str18 = "{}";
        }
        linkedHashMap.put("life_extra_info", str18);
        linkedHashMap.put("is_poi_detail_ng", Boolean.valueOf(this.T1));
        ?? model2 = getModel();
        if (model2 != 0 && (str21 = model2.LIZIZ.LIZIZ) != null) {
            linkedHashMap.put("node_tag", str21);
        }
        PoiBundle poiBundle24 = this.L0;
        if (poiBundle24 != null && (str20 = poiBundle24.poiName) != null) {
            str29 = str20;
        }
        linkedHashMap.put("poi_name", str29);
        PoiDetail poiDetail = this.H0;
        if (poiDetail != null) {
            zIsCollected = poiDetail.isCollected();
        }
        linkedHashMap.put("original_collected", Boolean.valueOf(zIsCollected));
        PoiDetail poiDetail2 = this.H0;
        if (poiDetail2 != null && (str19 = poiDetail2.lynxCommonData) != null) {
            linkedHashMap.put("lynx_common_data", str19);
        }
        return linkedHashMap;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView
    public final LynxBaseUI LJJJLIIL(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        IPoiLynxKitDelegate iPoiLynxKitDelegate = this.W;
        if (iPoiLynxKitDelegate != null) {
            return iPoiLynxKitDelegate.findLynxUIById(id);
        }
        return null;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView
    public final View LJJJLZIJ(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        IPoiLynxKitDelegate iPoiLynxKitDelegate = this.W;
        if (iPoiLynxKitDelegate != null) {
            return iPoiLynxKitDelegate.findViewByIdSelector(id);
        }
        return null;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView
    public final void LJJLIIIIJ(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        IPoiLynxKitDelegate iPoiLynxKitDelegate = this.W;
        if (iPoiLynxKitDelegate != null) {
            iPoiLynxKitDelegate.layoutLynxUI(id);
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView
    public final void LJJLIIIJILLIZJL(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        IPoiLynxKitDelegate iPoiLynxKitDelegate = this.W;
        if (iPoiLynxKitDelegate != null) {
            iPoiLynxKitDelegate.measureLynxUI(id);
        }
    }

    public final int LJLJJLL(String str) {
        Integer num = (Integer) ((LinkedHashMap) this.u2).get(str);
        if (num != null && num.intValue() > 0) {
            return num.intValue();
        }
        return 0;
    }

    public final void LJLLJ(boolean z) {
        this.g2 = z;
        IPoiLynxKitDelegate iPoiLynxKitDelegate = this.W;
        if (iPoiLynxKitDelegate != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("direction", !z ? 1 : 0);
            iPoiLynxKitDelegate.sendEvent("poi_page_direction", jSONObject);
        }
    }

    public final boolean LJLJLLL(View view) {
        boolean z;
        if (view == null) {
            return false;
        }
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.uikit_default_title_bar_height) + getStatusBarHeight();
        int screenHeight = UIUtils.getScreenHeight(getContext());
        Rect rect = new Rect();
        boolean globalVisibleRect = view.getGlobalVisibleRect(rect);
        if (globalVisibleRect && rect.top > dimensionPixelSize && rect.bottom < screenHeight) {
            z = !globalVisibleRect;
        } else {
            z = true;
        }
        return !z;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView, com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView, com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.com3.poi114", "com_ss_android_ugc_aweme_newdetail_component_PoiDetailLynxView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setLoadStatus(TaskStatus taskStatus) {
        C1914950zp4 c1914950zp4;
        String str = this.P1;
        if (str != null && (c1914950zp4 = this.L1) != null) {
            c1914950zp4.LIZ(str, taskStatus);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setLoadStatus: taskName:");
        sb.append(this.P1);
        sb.append(", status:");
        sb.append(taskStatus.name());
        CrashlyticsWrapper.log(4, "PoiDetailLynxView", StringBuilderCache.release(sb));
    }

    @Subscribe
    public final void onGoodsDialogEvent(C1905980zab event) throws JSONException {
        String str;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZIZ) {
            LJLL();
            return;
        }
        LJLLILLLL();
        if (!this.y2 || this.G2) {
            return;
        }
        String str2 = event.LIZ;
        PoiBundle poiBundle = this.L0;
        if (poiBundle != null) {
            str = poiBundle.poiId;
        } else {
            str = null;
        }
        if (!TextUtils.equals(str2, str)) {
            return;
        }
        this.G2 = true;
        IPoiLynxKitDelegate iPoiLynxKitDelegate = this.W;
        if (iPoiLynxKitDelegate == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "project");
        String str3 = getDitoViewModel().y.get("dito_trace_session_id");
        if (str3 == null) {
            str3 = "";
        }
        jSONObject.put("trace_session_id", str3);
        iPoiLynxKitDelegate.sendEvent("doIntentAction", jSONObject);
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView
    public final void LJJLI(String id, MotionEvent ev) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(ev, "ev");
        IPoiLynxKitDelegate iPoiLynxKitDelegate = this.W;
        if (iPoiLynxKitDelegate != null) {
            iPoiLynxKitDelegate.hitTest(id, ev);
        }
    }

    @Override // X.InterfaceC1912950zlq
    public final void ah(String eventName, Map<String, ? extends Object> map) {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        IPoiLynxKitDelegate iPoiLynxKitDelegate = this.W;
        if (iPoiLynxKitDelegate != null) {
            if (map != null) {
                jSONObject = FormatExtensionKtKt.toJSONObject(map);
            } else {
                jSONObject = null;
            }
            iPoiLynxKitDelegate.sendEvent(eventName, jSONObject);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v21, types: [X.0zlK] */
    public PoiDetailLynxView(final Context context, AttributeSet attributeSet, int i) {
        Activity activity;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.C1 = true;
        this.T1 = true;
        this.V1 = 5;
        this.b2 = 5;
        this.p2 = 3000;
        this.u2 = new LinkedHashMap();
        this.v2 = new LinkedHashMap();
        this.C2 = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(context, 473));
        this.H2 = C439640H5r.LIZ(PoiMonitorScenes.POI_DETAIL_CONTENT_LYNX_MONITOR);
        this.P2 = new AObjectS174S0100000_37(this, 64);
        this.T2 = new AObjectS174S0100000_37(this, 62);
        this.V2 = new AObjectS174S0100000_37(this, 63);
        this.o3 = new AObjectS174S0100000_37(this, 61);
        this.C3 = new AObjectS174S0100000_37(this, 66);
        this.G3 = new AObjectS174S0100000_37(this, 65);
        this.H3 = new AObjectS174S0100000_37(this, 67);
        this.P3 = new LinkedHashMap();
        setMinimumHeight(1);
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        this.x2 = C840850Wrw.LIZ(activity);
        this.b4 = new JsEventSubscriber() { // from class: X.0zlK
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) throws JSONException {
                int iOptInt;
                String str;
                int iOptInt2;
                XReadableArray xReadableArrayOptArray;
                CubeContext cubeContext;
                String strOptString;
                String strOptString2;
                Map<String, Object> mapEmptyMap;
                XReadableMap xReadableMapOptMap;
                String strOptString3;
                Double dValueOf;
                String strOptString4;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                String str2 = "";
                int iOptInt3 = 0;
                String containerID = null;
                if (Intrinsics.areEqual(jsEvent.getEventName(), "poi_lynx_card_remove")) {
                    XReadableMap params = jsEvent.getParams();
                    if (params == null || (strOptString3 = XCollectionsKt.optString(params, "poi_remove_caller", "")) == null) {
                        strOptString3 = "";
                    }
                    if (Intrinsics.areEqual(strOptString3, "poi_ugc_nps")) {
                        this.a.getDataCenter().LJJJJZ(1, "ugc_nps_close").setValue(new JSONObject());
                    }
                    XReadableMap params2 = jsEvent.getParams();
                    if (params2 != null && (strOptString4 = XCollectionsKt.optString(params2, "containerID", "")) != null) {
                        str2 = strOptString4;
                    }
                    IPoiLynxKitDelegate iPoiLynxKitDelegate = this.a.W;
                    if (iPoiLynxKitDelegate != null) {
                        containerID = iPoiLynxKitDelegate.getContainerID();
                    }
                    if (!Intrinsics.areEqual(str2, containerID)) {
                        return;
                    }
                    XReadableMap params3 = jsEvent.getParams();
                    if (params3 != null && (dValueOf = Double.valueOf(XCollectionsKt.optDouble(params3, "duration", 0.0d))) != null) {
                        int height = this.a.getHeight();
                        ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        PoiDetailLynxView poiDetailLynxView = this.a;
                        valueAnimatorOfFloat.setDuration((long) (dValueOf.doubleValue() * 1000));
                        valueAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
                        valueAnimatorOfFloat.addUpdateListener(new AUListenerS21S0201000_12(height, layoutParams, poiDetailLynxView, 0));
                        valueAnimatorOfFloat.start();
                    }
                    XReadableMap params4 = jsEvent.getParams();
                    if (params4 != null && XCollectionsKt.optBoolean(params4, "userClose", false)) {
                        Keva keva = C1912640zlL.LIZ;
                        C1912640zlL.LIZJ(this.a.H1);
                        return;
                    } else {
                        Keva keva2 = C1912640zlL.LIZ;
                        C1912640zlL.LIZIZ(this.a.H1);
                        return;
                    }
                }
                if (Intrinsics.areEqual(jsEvent.getEventName(), "poi_lynx_dispatch_action")) {
                    XReadableMap params5 = jsEvent.getParams();
                    if (params5 != null && (strOptString2 = XCollectionsKt.optString(params5, "action_name", "")) != null && C041T.LIZ(strOptString2) && strOptString2 != null) {
                        PoiDetailLynxView poiDetailLynxView2 = this.a;
                        XReadableMap params6 = jsEvent.getParams();
                        if (params6 == null || (xReadableMapOptMap = XCollectionsKt.optMap(params6, "action_value", null)) == null || (mapEmptyMap = xReadableMapOptMap.toMap()) == null) {
                            mapEmptyMap = MapsKt__MapsKt.emptyMap();
                        }
                        poiDetailLynxView2.getDataCenter().LJJJJZ(1, strOptString2).setValue(new JSONObject(mapEmptyMap));
                        return;
                    }
                    return;
                }
                if (Intrinsics.areEqual(jsEvent.getEventName(), "set_scroll_event_frequency")) {
                    XReadableMap params7 = jsEvent.getParams();
                    if (params7 != null && (strOptString = XCollectionsKt.optString(params7, "containerID", "")) != null) {
                        str2 = strOptString;
                    }
                    IPoiLynxKitDelegate iPoiLynxKitDelegate2 = this.a.W;
                    if (iPoiLynxKitDelegate2 != null && (cubeContext = iPoiLynxKitDelegate2.getCubeContext()) != null) {
                        str = cubeContext.LJIILL;
                    } else {
                        str = null;
                    }
                    if (TextUtils.isEmpty(str) || !StringsKt__StringsJVMKt.equals$default(str, str2, false, 2, null)) {
                        return;
                    }
                    XReadableMap params8 = jsEvent.getParams();
                    if (params8 != null) {
                        iOptInt2 = XCollectionsKt.optInt(params8, "timeInternal", 0);
                    } else {
                        iOptInt2 = 0;
                    }
                    XReadableMap params9 = jsEvent.getParams();
                    if (params9 != null && (xReadableArrayOptArray = XCollectionsKt.optArray(params9, "eventNames", null)) != null && xReadableArrayOptArray.size() > 0) {
                        int size = xReadableArrayOptArray.size();
                        while (iOptInt3 < size) {
                            String string = xReadableArrayOptArray.getString(iOptInt3);
                            if (!TextUtils.isEmpty(string)) {
                                this.a.u2.put(string, Integer.valueOf(iOptInt2));
                            }
                            iOptInt3++;
                        }
                        return;
                    }
                    this.a.u2.put("poi_d_event_scroll", Integer.valueOf(iOptInt2));
                    return;
                }
                if (!Intrinsics.areEqual(jsEvent.getEventName(), "bottom_key_action_bar_status_event")) {
                    return;
                }
                XReadableMap params10 = jsEvent.getParams();
                if (params10 != null) {
                    iOptInt = XCollectionsKt.optInt(params10, "height", 0);
                } else {
                    iOptInt = 0;
                }
                XReadableMap params11 = jsEvent.getParams();
                if (params11 != null) {
                    iOptInt3 = XCollectionsKt.optInt(params11, "status", 0);
                }
                MutableLiveData mutableLiveDataLJJJJZ = this.a.getDataCenter().LJJJJZ(1, "bottom_dito_view_status_changed");
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("key_height_bottom_view", Float.valueOf(UIUtils.dip2Px(context, iOptInt)));
                jSONObject.put("key_status_bottom_view", iOptInt3);
                mutableLiveDataLJJJJZ.setValue(jSONObject);
            }
        };
    }
}
