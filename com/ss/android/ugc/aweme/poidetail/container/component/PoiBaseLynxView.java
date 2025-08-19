package com.ss.android.ugc.aweme.poidetail.container.component;

import X.C02A4;
import X.C041T;
import X.C0XNL;
import X.C160M;
import X.C1909420zg9;
import X.C1909810zgm;
import X.C1909870zgs;
import X.C1910320zhb;
import X.C1912640zlL;
import X.C1913900znN;
import X.C1914810zoq;
import X.C1914950zp4;
import X.C2226408h9;
import X.C510950Ju6;
import X.C840850Wrw;
import X.C929403dR;
import Y.AUListenerS21S0201000_12;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.core.view.NestedScrollingParent2;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.util.ScreenUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.ugc.aweme.cube.CubeContainerView;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeConfig;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeContext;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeInitConfig;
import com.bytedance.ies.ugc.aweme.cube.api.config.LynxInitConfig;
import com.bytedance.ies.ugc.aweme.cube.api.config.LynxLoadConfig;
import com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener;
import com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.ies.ugc.aweme.cube.api.model.CubeInternalSchemaModel;
import com.bytedance.ies.ugc.aweme.cube.api.model.CubeLynxError;
import com.bytedance.ies.ugc.aweme.cube.api.model.DelegateStatus;
import com.bytedance.ies.ugc.aweme.dito.config.AwemeDitoSettings;
import com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.newdetail.task.TaskStatus;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiDetail;
import com.ss.android.ugc.aweme.poi.model.feed.TagRateSurveyFreqLimitInfo;
import com.ss.android.ugc.aweme.poi.utils.FloatWindowHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public class PoiBaseLynxView extends AbsDitoBaseLynxView<C929403dR> implements NestedScrollingParent2, ICubeListener {
    public final int C1;
    public PoiDetail H0;
    public final int H1;
    public PoiBundle L0;
    public final Map<String, Long> L1;
    public C1909420zg9 P0;
    public boolean P1;
    public List<TagRateSurveyFreqLimitInfo> T1;
    public C2226408h9 V0;
    public String V1;
    public CubeContainerView W;
    public String b1;
    public Boolean b2;
    public String g1;
    public final List<Pair<String, String>> g2;
    public final Map<String, Integer> p1;
    public String u1;
    public boolean v1;
    public C1914950zp4 x1;
    public String y1;

    public void LJLJJLL() {
    }

    public void LJLLILLLL() {
    }

    public Map<String, Object> LJLLL() {
        return null;
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
    public final void afterReadTemplate(String url, byte[] lynxFile, IBulletLifeCycle listener) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(lynxFile, "lynxFile");
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
    public final void afterRender() {
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
    public final void beforeCreateLynxView(CubeContext cubeContext, IPoiLynxKitDelegate delegate) {
        Intrinsics.checkNotNullParameter(cubeContext, "cubeContext");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
    public final void beforeDestroy() {
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
    public final void beforeLoadTemplate() {
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
    public final void beforeReadTemplate() {
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
    public final void beforeRender() {
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
    public final void beforeUpdateProps(Map<String, Object> globalProps) {
        Intrinsics.checkNotNullParameter(globalProps, "globalProps");
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
    public final void loadTemplateError(Throwable th) {
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
    public final void loadTemplateReady(ResourceInfo resourceInfo) {
        Intrinsics.checkNotNullParameter(resourceInfo, "resourceInfo");
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
    public final void onBeforeLoadTransformLynxKitParams(LynxLoadConfig lynxLoadConfig) {
        Intrinsics.checkNotNullParameter(lynxLoadConfig, "lynxLoadConfig");
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
    public final void onBeforeUpdateData(Map<String, Object> data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
    public final void onFirstLoadPerfReady(CubeContext context, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
    public final void onFirstScreen(CubeContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
    public final void onInitDataEnd() {
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
    public final void onLoadStart(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
    public final void onLoadUriSucceed(String uri, CubeContext context) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
    public final void onLynxKitDelegateCreated(CubeContext cubeContext, IPoiLynxKitDelegate delegate) {
        Intrinsics.checkNotNullParameter(cubeContext, "cubeContext");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
    public final void onLynxViewAndJSRuntimeDestroy() {
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
    public final void onLynxViewClientDestroy() {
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

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
    public final void onPageStart(String str, CubeContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
    public final void onRuntimeReady(CubeContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onStopNestedScroll(View target, int i) {
        Intrinsics.checkNotNullParameter(target, "target");
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
    public final void onTimingUpdate(CubeContext context, Map<String, Object> map, Map<String, Long> map2, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final String getBundleName() {
        return this.b1;
    }

    public final C1909420zg9 getCardStyle() {
        return this.P0;
    }

    public final String getChannelName() {
        return this.g1;
    }

    public final CubeContainerView getCubeContainerView() {
        return this.W;
    }

    public final PoiBundle getPoiBundle() {
        return this.L0;
    }

    public final PoiDetail getPoiDetail() {
        return this.H0;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView
    public View getRealView() {
        return this.W;
    }

    public final Map<String, Integer> getScrollEventTimeIntervalMap() {
        return this.p1;
    }

    public final C2226408h9 getSkinStyle() {
        return this.V0;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.P1 = true;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.P1 = false;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView
    public String getContainerID() {
        CubeContainerView cubeContainerView = this.W;
        if (cubeContainerView != null) {
            return cubeContainerView.getSessionId();
        }
        return null;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView
    public final IPoiLynxKitDelegate LJJLIIIJ() {
        CubeContainerView cubeContainerView = this.W;
        if (cubeContainerView != null) {
            cubeContainerView.LIZIZ();
        }
        CubeContainerView cubeContainerView2 = this.W;
        if (cubeContainerView2 != null) {
            return cubeContainerView2.getCubeInst();
        }
        return null;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView
    public final void LJJLIL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCardCompleteHide session id = ");
        sb.append(getContainerID());
        LJLJLLL(this, StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView
    public final void LJJLJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCardCompleteShow session id = ");
        sb.append(getContainerID());
        LJLJLLL(this, StringBuilderCache.release(sb));
    }

    public final Map<String, Object> LJLLI() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(getCommonLynxParams());
        Map<String, Object> mapLJLLL = LJLLL();
        if (mapLJLLL != null) {
            linkedHashMap.putAll(mapLJLLL);
        }
        return linkedHashMap;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView
    public Map<String, Object> getCompleteHideExtraParams() {
        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("enableVideoAutoPlay", Boolean.valueOf(!FloatWindowHelper.LIZJ())));
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView
    public Map<String, Object> getCompleteShowExtraParams() {
        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("enableVideoAutoPlay", Boolean.valueOf(!FloatWindowHelper.LIZJ())));
    }

    public final C1913900znN getPageParams() {
        Object obj = getDitoViewModel().z.get("PoiDetailNewPageParams");
        if (obj instanceof C1913900znN) {
            return (C1913900znN) obj;
        }
        return null;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView, com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
        CubeContainerView cubeContainerView = this.W;
        if (cubeContainerView != null) {
            cubeContainerView.LJIIJ();
        }
        EventCenter.unregisterJsEventSubscriber("poi_lynx_card_remove", this);
        EventCenter.unregisterJsEventSubscriber("poi_lynx_dispatch_action", this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    private final boolean getFmpInvalidTag() {
        Map<String, Object> map;
        Object objCreateFailure;
        ?? model = getModel();
        if (model != 0 && (map = model.LIZLLL) != null) {
            Object obj = null;
            try {
                Object obj2 = ((LinkedHashMap) map).get("fmp_invalid_tag");
                if (obj2 instanceof Boolean) {
                    objCreateFailure = (Boolean) obj2;
                } else {
                    objCreateFailure = null;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.poi.con.com3.poi45", "gfminv4tag", "java/lang/Throwable", ProfileManager.VERSION);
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
        return false;
    }

    public CubeConfig LJLLJ() {
        Activity activityLJL = LJL();
        if (activityLJL != null) {
            return new CubeConfig(activityLJL, "cube_PoiBaseLynxView", new CubeInitConfig(null, null), new LynxInitConfig(null, null, false, false, null, false, false, null, false, false, ScreenUtil.INSTANCE.getScreenWidth(), 1073741824, 0, 0, null, true, LynxInitConfig.DEFAULT_THREAD_STRATEGY.id(), false, new LinkedHashMap(), false, true), new LynxLoadConfig(false, false, null, null, null, false, false));
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJLLLLLL() {
        /*
            r3 = this;
            com.bytedance.ies.ugc.aweme.cube.CubeContainerView r0 = r3.W
            r2 = 1
            if (r0 == 0) goto L41
            r0.LIZIZ()
            com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate r0 = r0.d
            if (r0 == 0) goto L3f
            com.bytedance.ies.ugc.aweme.cube.api.config.CubeContext r0 = r0.getCubeContext()
            if (r0 == 0) goto L3f
            com.bytedance.ies.ugc.aweme.cube.api.model.DelegateStatus r1 = r0.LIZ()
        L16:
            com.bytedance.ies.ugc.aweme.cube.api.model.DelegateStatus r0 = com.bytedance.ies.ugc.aweme.cube.api.model.DelegateStatus.SUCCESS
            if (r1 != r0) goto L41
        L1a:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = r3.getContainerID()
            r1.append(r0)
            java.lang.String r0 = " is preload, set invisible"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            LJLJLLL(r3, r0)
            com.bytedance.ies.ugc.aweme.cube.CubeContainerView r1 = r3.W
            if (r1 == 0) goto L39
            r0 = 4
            r1.setVisibility(r0)
        L39:
            com.ss.android.ugc.aweme.newdetail.task.TaskStatus r0 = com.ss.android.ugc.aweme.newdetail.task.TaskStatus.SUCCESS
            r3.setLoadStatus(r0)
        L3e:
            return
        L3f:
            r1 = 0
            goto L16
        L41:
            com.bytedance.ies.ugc.aweme.cube.CubeContainerView r0 = r3.W
            if (r0 == 0) goto L3e
            r0.LIZIZ()
            com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate r0 = r0.d
            if (r0 == 0) goto L3e
            boolean r0 = r0.isPreloadSuccess()
            if (r0 != r2) goto L3e
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poidetail.container.component.PoiBaseLynxView.LJLLLLLL():void");
    }

    /* JADX WARN: Type inference failed for: r0v59, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v64, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    private final Map<String, Object> getCommonLynxParams() {
        String str;
        String str2;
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
        boolean zIsCollected;
        String str17;
        String str18;
        String str19;
        String str20;
        String str21;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        PoiBundle poiBundle = this.L0;
        Map<String, Object> mapLIZ = null;
        String str22 = null;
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
        String str23 = this.u1;
        String str24 = "";
        if (str23 == null) {
            str23 = "";
        }
        linkedHashMap.put("raw_data", str23);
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
        if (poiBundle15 == null || (str16 = poiBundle15.poiName) == null) {
            str16 = "";
        }
        linkedHashMap.put("poi_name", str16);
        PoiDetail poiDetail = this.H0;
        if (poiDetail != null) {
            zIsCollected = poiDetail.isCollected();
        } else {
            zIsCollected = false;
        }
        linkedHashMap.put("original_collected", Boolean.valueOf(zIsCollected));
        PoiBundle poiBundle16 = this.L0;
        if (poiBundle16 == null || (str17 = poiBundle16.serviceType) == null) {
            str17 = "";
        }
        linkedHashMap.put("service_type_bury", str17);
        linkedHashMap.put("preload", Boolean.FALSE);
        PoiBundle poiBundle17 = this.L0;
        if (poiBundle17 == null || (str18 = poiBundle17.lifeExtraInfo) == null) {
            str18 = "{}";
        }
        linkedHashMap.put("life_extra_info", str18);
        PoiBundle poiBundle18 = this.L0;
        if (poiBundle18 == null || (str19 = poiBundle18.fToken) == null) {
            str19 = "";
        }
        linkedHashMap.put("f_task_token", str19);
        PoiDetail poiDetail2 = this.H0;
        if (poiDetail2 == null || (str20 = poiDetail2.lynxCommonData) == null) {
            str20 = "";
        }
        linkedHashMap.put("lynx_common_data", str20);
        linkedHashMap.put("font_scale", String.valueOf(LargeFontModeService.LIZ().getCurrentFontScale()));
        C2226408h9 c2226408h9 = this.V0;
        if (c2226408h9 != null) {
            ?? model = getModel();
            if (model != 0) {
                str22 = model.LIZIZ.LIZIZ;
            }
            mapLIZ = c2226408h9.LIZ(str22);
        }
        if (mapLIZ != null && !mapLIZ.isEmpty() && mapLIZ != null) {
            linkedHashMap.put("poi_skin_style", mapLIZ);
        }
        String str25 = getDitoViewModel().y.get("dito_trace_session_id");
        if (str25 != null) {
            str24 = str25;
        }
        linkedHashMap.put("trace_session_id", str24);
        linkedHashMap.put("is_dito_container", Boolean.TRUE);
        linkedHashMap.put("use_lepus_bridge", 1);
        linkedHashMap.put("use_native_module", 1);
        ?? model2 = getModel();
        if (model2 != 0 && (str21 = model2.LIZIZ.LIZIZ) != null) {
            linkedHashMap.put("node_tag", str21);
        }
        return linkedHashMap;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView, com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onCreate() {
        PoiDetail poiDetail;
        PoiBundle poiBundle;
        C1909420zg9 c1909420zg9;
        C2226408h9 c2226408h9;
        String str;
        super.onCreate();
        EventBusWrapper.register(this);
        Object obj = getDitoViewModel().z.get("poi_detail");
        C1914950zp4 c1914950zp4 = null;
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
        EventCenter.registerJsEventSubscriber("poi_lynx_card_remove", this);
        EventCenter.registerJsEventSubscriber("poi_lynx_dispatch_action", this);
        Object obj5 = getDitoViewModel().z.get("render_task_manager");
        if (obj5 instanceof C1914950zp4) {
            c1914950zp4 = (C1914950zp4) obj5;
        }
        this.x1 = c1914950zp4;
        CubeInternalSchemaModel cubeInternalSchemaModelLJJL = AbsDitoBaseLynxView.LJJL(this);
        String lynxChannel = cubeInternalSchemaModelLJJL.getLynxChannel();
        String lynxBundle = cubeInternalSchemaModelLJJL.getLynxBundle();
        if (lynxChannel.length() > 0 && lynxBundle.length() > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(lynxChannel);
            sb.append('/');
            sb.append(lynxBundle);
            String strRelease = StringBuilderCache.release(sb);
            C1914950zp4 c1914950zp42 = this.x1;
            if (c1914950zp42 != null) {
                c1914950zp42.LIZIZ(strRelease);
            }
            this.y1 = strRelease;
        }
        getDataCenter().LIZJ().observe(this, new C510950Ju6(new ALambdaS921S0100000_37(this, 444)));
        C1909870zgs value = getDataCenter().LJJIII().getValue();
        if (value != null && (str = value.LIZ) != null && str.length() != 0) {
            this.V1 = str;
        }
        getDataCenter().LJJJJZ(1, "poi_detail_fmp_complete").observe(this, new C510950Ju6(new ALambdaS921S0100000_37(this, 445)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00f0 A[Catch: all -> 0x0100, TryCatch #0 {all -> 0x0100, blocks: (B:9:0x0060, B:11:0x0064, B:12:0x006f, B:13:0x0075, B:15:0x007b, B:18:0x0090, B:20:0x009c, B:22:0x00a6, B:24:0x00ae, B:26:0x00b6, B:27:0x00bc, B:29:0x00c2, B:31:0x00d7, B:36:0x00ea, B:39:0x00f2, B:38:0x00f0, B:40:0x00fb), top: B:157:0x0060 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x021b  */
    /* JADX WARN: Type inference failed for: r0v54, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    @Override // com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView, com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJI() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 953
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poidetail.container.component.PoiBaseLynxView.LJJJJI():void");
    }

    public final void setBundleName(String str) {
        this.b1 = str;
    }

    public final void setCardStyle(C1909420zg9 c1909420zg9) {
        this.P0 = c1909420zg9;
    }

    public final void setChannelName(String str) {
        this.g1 = str;
    }

    public final void setCubeContainerView(CubeContainerView cubeContainerView) {
        this.W = cubeContainerView;
    }

    public final void setPoiBundle(PoiBundle poiBundle) {
        this.L0 = poiBundle;
    }

    public final void setPoiDetail(PoiDetail poiDetail) {
        this.H0 = poiDetail;
    }

    public final void setSkinStyle(C2226408h9 c2226408h9) {
        this.V0 = c2226408h9;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView
    public final void LJJLIIIJILLIZJL(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        CubeContainerView cubeContainerView = this.W;
        if (cubeContainerView != null) {
            cubeContainerView.LJII(id);
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
    public final void onLoadSuccess(CubeContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        setLoadStatus(TaskStatus.SUCCESS);
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView
    public final LynxBaseUI LJJJLIIL(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        CubeContainerView cubeContainerView = this.W;
        if (cubeContainerView == null) {
            return null;
        }
        cubeContainerView.LIZIZ();
        IPoiLynxKitDelegate iPoiLynxKitDelegate = cubeContainerView.d;
        if (iPoiLynxKitDelegate == null) {
            return null;
        }
        return iPoiLynxKitDelegate.findLynxUIById(id);
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView
    public final View LJJJLZIJ(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        CubeContainerView cubeContainerView = this.W;
        if (cubeContainerView == null) {
            return null;
        }
        cubeContainerView.LIZIZ();
        IPoiLynxKitDelegate iPoiLynxKitDelegate = cubeContainerView.d;
        if (iPoiLynxKitDelegate == null) {
            return null;
        }
        return iPoiLynxKitDelegate.findViewByIdSelector(id);
    }

    public final int LJLJL(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Integer num = (Integer) ((LinkedHashMap) this.p1).get(eventName);
        if (num != null && num.intValue() > 0) {
            return num.intValue();
        }
        return 0;
    }

    public final void LJLL(Map<String, Object> map) {
        map.putAll(C1914810zoq.LIZJ(this));
        map.putAll(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("appTheme", "light")));
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
    public final void onDataUpdated(CubeContext context) {
        CubeContainerView cubeContainerView;
        Intrinsics.checkNotNullParameter(context, "context");
        CubeContainerView cubeContainerView2 = this.W;
        if ((cubeContainerView2 != null && cubeContainerView2.getVisibility() == 0) || (cubeContainerView = this.W) == null) {
            return;
        }
        cubeContainerView.setVisibility(0);
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
    public final void onPageUpdate(CubeContext context) {
        CubeContainerView cubeContainerView;
        Intrinsics.checkNotNullParameter(context, "context");
        CubeContainerView cubeContainerView2 = this.W;
        if ((cubeContainerView2 != null && cubeContainerView2.getVisibility() == 0) || (cubeContainerView = this.W) == null) {
            return;
        }
        cubeContainerView.setVisibility(0);
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
    public final void onUpdateDataWithoutChange(CubeContext context) {
        CubeContainerView cubeContainerView;
        Intrinsics.checkNotNullParameter(context, "context");
        CubeContainerView cubeContainerView2 = this.W;
        if ((cubeContainerView2 != null && cubeContainerView2.getVisibility() == 0) || (cubeContainerView = this.W) == null) {
            return;
        }
        cubeContainerView.setVisibility(0);
    }

    private final void setLoadStatus(TaskStatus taskStatus) {
        C1914950zp4 c1914950zp4;
        String str = this.y1;
        if (str != null && (c1914950zp4 = this.x1) != null) {
            c1914950zp4.LIZ(str, taskStatus);
        }
        String logTag = getLogTag();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setLoadStatus: taskName:");
        sb.append(this.y1);
        sb.append(", status:");
        sb.append(taskStatus.name());
        CrashlyticsWrapper.log(4, logTag, StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView
    public final void LJJLIIIIJ(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        if (AwemeDitoSettings.LIZ().getFixLynxLayoutCallApiError()) {
            CubeContainerView cubeContainerView = this.W;
            if (cubeContainerView != null) {
                cubeContainerView.LIZIZ();
                IPoiLynxKitDelegate iPoiLynxKitDelegate = cubeContainerView.d;
                if (iPoiLynxKitDelegate != null) {
                    iPoiLynxKitDelegate.layoutLynxUI(id);
                    return;
                }
                return;
            }
            return;
        }
        CubeContainerView cubeContainerView2 = this.W;
        if (cubeContainerView2 == null) {
            return;
        }
        cubeContainerView2.LJII(id);
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView
    public final void LJLJI(C1909810zgm listScrollMessage) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(listScrollMessage, "listScrollMessage");
        int iLJLJL = LJLJL("poi_d_event_scroll");
        Long l = (Long) ((LinkedHashMap) this.L1).get("poi_d_event_scroll");
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        if (iLJLJL > 0 && System.currentTimeMillis() - jLongValue > iLJLJL) {
            super.LJLJI(listScrollMessage);
            this.L1.put("poi_d_event_scroll", Long.valueOf(System.currentTimeMillis()));
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView, com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView, com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.poi.con.com3.poi45", "com_ss_android_ugc_aweme_poidetail_container_component_PoiBaseLynxView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView, com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public void LJJJJL(int i) {
        long jLongValue;
        super.LJJJJL(i);
        CubeContainerView cubeContainerView = this.W;
        if (cubeContainerView != null) {
            int iLJLJL = LJLJL("poi_lynx_card_scroll_rect");
            Long l = (Long) ((LinkedHashMap) this.L1).get("poi_lynx_card_scroll_rect");
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            if (this.P1 && iLJLJL > 0 && System.currentTimeMillis() - jLongValue > iLJLJL) {
                if (cubeContainerView.getGlobalVisibleRect(new Rect())) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("left", UnitUtils.px2dp(r4.left));
                    jSONObject.put("top", UnitUtils.px2dp(r4.top));
                    jSONObject.put("right", UnitUtils.px2dp(r4.right));
                    jSONObject.put("bottom", UnitUtils.px2dp(r4.bottom));
                    LJLLLL("poi_lynx_card_scroll_rect", jSONObject);
                }
                this.L1.put("poi_lynx_card_scroll_rect", Long.valueOf(System.currentTimeMillis()));
            }
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView
    public final Map<String, Object> LJJJZ(C1909810zgm listScrollMessage) {
        Intrinsics.checkNotNullParameter(listScrollMessage, "listScrollMessage");
        int i = listScrollMessage.LJ;
        float f = 1.0f;
        if (i < 0) {
            f = ((r2 + i) * 1.0f) / this.C1;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("data = ");
        sb.append(i);
        sb.append(", screen height = ");
        sb.append(this.C1);
        sb.append(", virtual bar height = ");
        sb.append(this.H1);
        sb.append(", ratio = ");
        sb.append(f);
        LJLJLLL(this, StringBuilderCache.release(sb));
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("currentModalViewRatio", Float.valueOf(f)), TuplesKt.to("virtualBarHeight", Integer.valueOf(UIUtils.px2dip(getContext(), this.H1))), TuplesKt.to("contentOffset", Float.valueOf(UIUtils.px2dip(getContext(), i - this.H1) + 6.0f)));
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView, com.bytedance.ies.xbridge.event.JsEventSubscriber
    public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
        XReadableMap params;
        String strOptString;
        Map<String, Object> mapEmptyMap;
        XReadableMap xReadableMapOptMap;
        String strOptString2;
        Double dValueOf;
        String strOptString3;
        Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
        super.onReceiveJsEvent(jsEvent);
        String eventName = jsEvent.getEventName();
        String sessionId = null;
        if (Intrinsics.areEqual(eventName, "poi_lynx_card_remove")) {
            XReadableMap params2 = jsEvent.getParams();
            String str = "";
            if (params2 == null || (strOptString2 = XCollectionsKt.optString(params2, "poi_remove_caller", "")) == null) {
                strOptString2 = "";
            }
            if (Intrinsics.areEqual(strOptString2, "poi_ugc_nps")) {
                getDataCenter().LJJJJZ(1, "ugc_nps_close").setValue(new JSONObject());
            }
            XReadableMap params3 = jsEvent.getParams();
            if (params3 != null && (strOptString3 = XCollectionsKt.optString(params3, "containerID", "")) != null) {
                str = strOptString3;
            }
            CubeContainerView cubeContainerView = this.W;
            if (cubeContainerView != null) {
                sessionId = cubeContainerView.getSessionId();
            }
            if (!Intrinsics.areEqual(str, sessionId)) {
                return;
            }
            XReadableMap params4 = jsEvent.getParams();
            if (params4 != null && (dValueOf = Double.valueOf(XCollectionsKt.optDouble(params4, "duration", 0.0d))) != null) {
                int height = getHeight();
                ViewGroup.LayoutParams layoutParams = getLayoutParams();
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat.setDuration((long) (dValueOf.doubleValue() * 1000));
                valueAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
                valueAnimatorOfFloat.addUpdateListener(new AUListenerS21S0201000_12(height, layoutParams, this, 1));
                valueAnimatorOfFloat.start();
            }
            XReadableMap params5 = jsEvent.getParams();
            if (params5 != null && XCollectionsKt.optBoolean(params5, "userClose", false)) {
                Keva keva = C1912640zlL.LIZ;
                C1912640zlL.LIZJ(this.T1);
                return;
            } else {
                Keva keva2 = C1912640zlL.LIZ;
                C1912640zlL.LIZIZ(this.T1);
                return;
            }
        }
        if (Intrinsics.areEqual(eventName, "poi_lynx_dispatch_action") && (params = jsEvent.getParams()) != null && (strOptString = XCollectionsKt.optString(params, "action_name", "")) != null && C041T.LIZ(strOptString) && strOptString != null) {
            XReadableMap params6 = jsEvent.getParams();
            if (params6 == null || (xReadableMapOptMap = XCollectionsKt.optMap(params6, "action_value", null)) == null || (mapEmptyMap = xReadableMapOptMap.toMap()) == null) {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("eventName:");
            sb.append(strOptString);
            sb.append(",eventValue:");
            sb.append(mapEmptyMap);
            LJLJLLL(this, StringBuilderCache.release(sb));
            getDataCenter().LJJJJZ(1, strOptString).setValue(new JSONObject(mapEmptyMap));
        }
    }

    public static void LJLJLLL(PoiBaseLynxView poiBaseLynxView, String message) {
        poiBaseLynxView.getClass();
        Intrinsics.checkNotNullParameter(message, "message");
        poiBaseLynxView.getLogTag();
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView
    public final void LJJLI(String id, MotionEvent ev) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(ev, "ev");
        CubeContainerView cubeContainerView = this.W;
        if (cubeContainerView != null) {
            cubeContainerView.LIZIZ();
            IPoiLynxKitDelegate iPoiLynxKitDelegate = cubeContainerView.d;
            if (iPoiLynxKitDelegate != null) {
                iPoiLynxKitDelegate.hitTest(id, ev);
            }
        }
    }

    @Override // X.InterfaceC1912950zlq
    public final void ah(String eventName, Map<String, ? extends Object> map) {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (map != null) {
            jSONObject = FormatExtensionKtKt.toJSONObject(map);
        } else {
            jSONObject = null;
        }
        LJLLLL(eventName, jSONObject);
    }

    public final void LJLLLL(String name, JSONObject jSONObject) {
        boolean z;
        Intrinsics.checkNotNullParameter(name, "name");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendEvent2Js cube initialized = ");
        if (this.W != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(", name = ");
        sb.append(name);
        sb.append(", params = ");
        sb.append(jSONObject);
        LJLJLLL(this, StringBuilderCache.release(sb));
        CubeContainerView cubeContainerView = this.W;
        if (cubeContainerView != null) {
            CubeContainerView.LJIIL(cubeContainerView, name, jSONObject);
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
    public final void onTimingSetup(CubeContext context, Map<String, Object> map) throws JSONException {
        long version;
        ResourceInfo resourceInfo;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            JSONObject jSONObject = new JSONObject();
            if (map != null) {
                C02A4.LIZ(map, jSONObject);
            }
            MutableLiveData mutableLiveDataLJJJJZ = getDataCenter().LJJJJZ(1, "lynx_timeline_live_data");
            String str = this.b1;
            if (str == null) {
                str = "";
            }
            JSONObject jSONObjectPut = jSONObject.put("bundle", str);
            CubeContainerView cubeContainerView = this.W;
            if (cubeContainerView != null && (resourceInfo = cubeContainerView.getResourceInfo()) != null) {
                version = resourceInfo.getVersion();
            } else {
                version = -1;
            }
            mutableLiveDataLJJJJZ.setValue(jSONObjectPut.put("gecko_id", String.valueOf(version)));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.poi.con.com3.poi45", "otimset3", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
        }
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
    public final void onReceivedError(CubeContext context, CubeLynxError cubeLynxError) throws JSONException {
        Integer numValueOf;
        String str;
        long version;
        DelegateStatus loadState;
        ResourceInfo resourceInfo;
        C1910320zhb c1910320zhb;
        Intrinsics.checkNotNullParameter(context, "context");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onReceiveError error code = ");
        Boolean boolValueOf = null;
        if (cubeLynxError != null) {
            numValueOf = Integer.valueOf(cubeLynxError.getErrorCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        String message = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(message, "message");
        if (cubeLynxError != null) {
            getLogTag();
            boolean z = false;
            if (cubeLynxError != null) {
                if (cubeLynxError.getErrorCode() == 100 || cubeLynxError.getErrorCode() == 103 || cubeLynxError.getErrorCode() == 102) {
                    MutableLiveData mutableLiveDataLJJJJZ = getDataCenter().LJJJJZ(1, "lynx_fmp_live_data");
                    JSONObject jSONObject = new JSONObject();
                    ?? model = getModel();
                    if (model == 0 || (c1910320zhb = model.LIZIZ) == null || (str = c1910320zhb.LIZIZ) == null) {
                        str = "";
                    }
                    JSONObject jSONObjectPut = jSONObject.put("viewTag", str).put("isSuccess", "0").put("bundleName", this.b1).put("height", getHeight());
                    CubeContainerView cubeContainerView = this.W;
                    if (cubeContainerView != null && (resourceInfo = cubeContainerView.getResourceInfo()) != null) {
                        version = resourceInfo.getVersion();
                    } else {
                        version = -1;
                    }
                    JSONObject jSONObjectPut2 = jSONObjectPut.put("geckoId", version).put("fmpInvalid", getFmpInvalidTag());
                    CubeContainerView cubeContainerView2 = this.W;
                    if (cubeContainerView2 != null) {
                        loadState = cubeContainerView2.getLoadState();
                    } else {
                        loadState = null;
                    }
                    JSONObject jSONObjectPut3 = jSONObjectPut2.put("lynxLoadState", loadState);
                    CubeContainerView cubeContainerView3 = this.W;
                    if (cubeContainerView3 != null && cubeContainerView3.getVisibility() == 0) {
                        z = true;
                    }
                    JSONObject jSONObjectPut4 = jSONObjectPut3.put("lynxVisible", z);
                    CubeContainerView cubeContainerView4 = this.W;
                    if (cubeContainerView4 != null) {
                        boolValueOf = Boolean.valueOf(cubeContainerView4.LJ());
                    }
                    mutableLiveDataLJJJJZ.setValue(jSONObjectPut4.put("lynxPreload", boolValueOf));
                    setLoadStatus(TaskStatus.FAIL);
                    LJJIJL(true);
                    return;
                }
                return;
            }
            return;
        }
        getLogTag();
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
    public final void onLoadUriFailed(String uri, CubeContext context, Throwable cause) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cause, "cause");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadUriFailed uri = ");
        sb.append(uri);
        String message = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(message, "message");
        getLogTag();
        setLoadStatus(TaskStatus.FAIL);
        LJJIJL(true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiBaseLynxView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.p1 = new LinkedHashMap();
        this.L1 = new LinkedHashMap();
        this.V1 = "default";
        setMinimumHeight(1);
        this.C1 = C840850Wrw.LIZIZ();
        this.H1 = C840850Wrw.LIZ(LJL());
        this.g2 = CollectionsKt__CollectionsKt.listOf((Object[]) new Pair[]{new Pair("life_mc_lynx_rate_list_page", "poi_rate_card/template.js"), new Pair("life_mc_lynx_qa_center", "entry/template.js")});
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final boolean onStartNestedScroll(View child, View target, int i, int i2) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        return !AbsDitoBaseLynxView.LJJZZIII(AbsDitoBaseLynxView.LJJL(this), "useVerticalList");
    }
}
