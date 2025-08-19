package com.bytedance.sdk.adinnovation.element.view;

import X.AbstractC21384018fb;
import X.C0ZPE;
import X.C1059803yT;
import X.C1565720qjn;
import X.C21358918bY;
import X.C21384218fd;
import X.C21418518lA;
import X.C21418918lE;
import X.InterfaceC1147070fqY;
import X.InterfaceC1564270qhS;
import X.InterfaceC1565740qjp;
import X.InterfaceC21384318fe;
import X.InterfaceC21418618lB;
import X.InterfaceC21418818lD;
import X.InterfaceC279890ArI;
import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.loki_api.component.IComponentView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.adinnovation.element.view.AdInnovationLynxView;
import com.bytedance.sdk.adinnovation.loki.download.InvDownloadInnerManager;
import com.bytedance.sdk.adinnovation.loki.manager.AdInnovationContainerManager;
import com.google.gson.Gson;
import com.lynx.canvas.KryptonVideoPlayer;
import com.lynx.canvas.KryptonVideoPlayerService;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.ui.krypton.LynxKryptonHelper;
import com.lynx.tasm.behavior.ui.view.UISimpleView;
import com.lynx.tasm.event.EventsListener;
import com.lynx.tasm.event.LynxCustomEvent;
import defpackage.v2;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class AdInnovationLynxView extends UISimpleView<C1059803yT> {
    public InterfaceC21418818lD adInnovationManager;
    public boolean bind_customNotify;
    public boolean bind_didClick;
    public boolean bind_didClose;
    public boolean bind_getViewPosition;
    public boolean bind_innovationAdTrack;
    public boolean bind_renderSuccess;
    public boolean bind_setLeftContainerHidden;
    public final C21418518lA canvasPlayerEvent;
    public final LynxContext context;
    public boolean isDebug;
    public InterfaceC279890ArI mAdLogDelegate;
    public InterfaceC1564270qhS mAppInfo;
    public int mContainerHeight;
    public int mContainerWidth;
    public boolean mParentAppear;
    public Map<String, C21384218fd> mStashLynxSize;
    public AbstractC21384018fb mUserActionContainerDelegate;
    public InterfaceC21384318fe mViewChangeDelegate;
    public String newAdDataReuse;
    public InterfaceC1147070fqY preloadConfig;
    public static final C21418918lE Companion = new Object() { // from class: X.18lE
    };
    public static final String sendDidClick = "didClick";
    public static final String sendDidClose = "didClose";
    public static final String sendCoustomNotify = "customNotify";
    public static final String sendLeftContainerHidden = "setLeftContainerHidden";
    public static final String sendGetViewPosition = "getViewPosition";
    public static final String sendAdTrack = "innovationAdTrack";
    public static final String sendRenderSuccess = "renderSuccess";

    public final LynxContext getContext() {
        return this.context;
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onAttach() {
        super.onAttach();
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onDetach() {
        super.onDetach();
    }

    @LynxUIMethod
    public final void appear() {
        this.mParentAppear = true;
        InterfaceC21418818lD interfaceC21418818lD = this.adInnovationManager;
        if (interfaceC21418818lD != null) {
            interfaceC21418818lD.LIZIZ(true);
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.view.View] */
    @LynxUIMethod
    public final void destory() {
        getView().setVisibility(4);
        InterfaceC21418818lD interfaceC21418818lD = this.adInnovationManager;
        if (interfaceC21418818lD != null) {
            interfaceC21418818lD.onReset();
        }
    }

    @LynxUIMethod
    public final void disAppear() {
        this.mParentAppear = false;
        InterfaceC21418818lD interfaceC21418818lD = this.adInnovationManager;
        if (interfaceC21418818lD != null) {
            interfaceC21418818lD.LIZIZ(false);
        }
    }

    @LynxUIMethod
    public final void loadInnovationAd() {
        if (!TextUtils.isEmpty(this.newAdDataReuse)) {
            InterfaceC21418818lD interfaceC21418818lD = this.adInnovationManager;
            if (interfaceC21418818lD != null) {
                interfaceC21418818lD.LIZLLL(this.newAdDataReuse);
            }
            this.newAdDataReuse = null;
            return;
        }
        InterfaceC21418818lD interfaceC21418818lD2 = this.adInnovationManager;
        if (interfaceC21418818lD2 == null) {
            return;
        }
        interfaceC21418818lD2.load();
    }

    public final void sendDidClose() {
        if (this.bind_didClose) {
            getLynxContext().getEventEmitter().sendCustomEvent(new LynxCustomEvent(getSign(), sendDidClose, new HashMap()));
        }
    }

    public final void sendRenderSuccess() {
        if (this.bind_renderSuccess) {
            getLynxContext().getEventEmitter().sendCustomEvent(new LynxCustomEvent(getSign(), sendRenderSuccess, new HashMap()));
        }
    }

    private final void initDelegate() {
        if (this.mUserActionContainerDelegate == null) {
            this.mUserActionContainerDelegate = new AbstractC21384018fb() { // from class: X.18lC
                @Override // X.InterfaceC21383918fa
                public final boolean LIZLLL() {
                    return this.LIZ.mParentAppear;
                }

                @Override // X.InterfaceC21383918fa
                public final void LIZIZ() {
                    this.LIZ.sendDidClose();
                    this.LIZ.destory();
                }

                @Override // X.AbstractC21384018fb
                public final void LJIIIIZZ() {
                    for (C21384218fd c21384218fd : this.LIZ.mStashLynxSize.values()) {
                        InterfaceC21418818lD interfaceC21418818lD = this.LIZ.adInnovationManager;
                        if (interfaceC21418818lD != null) {
                            interfaceC21418818lD.onAnchorChangeEvent(c21384218fd.LIZ, c21384218fd.LIZIZ, c21384218fd.LIZJ, c21384218fd.LIZLLL, c21384218fd.LJ);
                        }
                    }
                    this.LIZ.mStashLynxSize.clear();
                }

                @Override // X.InterfaceC21383918fa
                public final void LIZ(boolean z) {
                    if (z) {
                        this.LIZ.mView.setVisibility(0);
                        this.LIZ.sendRenderSuccess();
                    } else {
                        this.LIZ.mView.setVisibility(4);
                    }
                }

                @Override // X.AbstractC21384018fb
                public final void LJII(boolean z) {
                    if (z) {
                        this.LIZ.mView.setVisibility(0);
                        this.LIZ.sendRenderSuccess();
                    } else {
                        this.LIZ.mView.setVisibility(4);
                    }
                }

                @Override // X.InterfaceC21383918fa
                public final void LJ(JSONObject jSONObject) {
                    int iOptInt;
                    int iOptInt2;
                    if (jSONObject != null) {
                        iOptInt = jSONObject.optInt("x", 0);
                    } else {
                        iOptInt = 0;
                    }
                    if (jSONObject != null) {
                        iOptInt2 = jSONObject.optInt("y", 0);
                    } else {
                        iOptInt2 = 0;
                    }
                    this.LIZ.sendDidClick(MapsKt__MapsKt.hashMapOf(TuplesKt.to("x", Integer.valueOf(iOptInt)), TuplesKt.to("y", Integer.valueOf(iOptInt2))));
                }

                @Override // X.AbstractC21384018fb
                public final void LJI(InterfaceC21510018zv lokiComponent) {
                    LynxView lynxView;
                    Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
                    IComponentView iComponentViewLJIIJ = lokiComponent.LJIIJ();
                    View viewRenderView = null;
                    if (iComponentViewLJIIJ != null) {
                        viewRenderView = iComponentViewLJIIJ.renderView();
                    }
                    if ((viewRenderView instanceof LynxView) && (lynxView = (LynxView) viewRenderView) != null) {
                        AdInnovationLynxView adInnovationLynxView = this.LIZ;
                        LynxKryptonHelper lynxKryptonHelperLIZ = C1804620wx7.LIZ(lynxView);
                        if (lynxKryptonHelperLIZ != null) {
                            final Context context = adInnovationLynxView.getContext().getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "context.context");
                            final C21418518lA c21418518lA = adInnovationLynxView.canvasPlayerEvent;
                            lynxKryptonHelperLIZ.registerService(KryptonVideoPlayerService.class, new KryptonVideoPlayerService(context, c21418518lA) { // from class: X.18lF
                                public final Context LIZ;
                                public final Map<String, String> LIZIZ;
                                public final InterfaceC21418618lB LIZJ;

                                @Override // com.lynx.canvas.KryptonVideoPlayerService
                                public final KryptonVideoPlayer createVideoPlayer(Map<String, String> map) {
                                    return new C2351021Gtl(this.LIZ, map, this.LIZIZ, this.LIZJ);
                                }

                                {
                                    Intrinsics.checkNotNullParameter(context, "context");
                                    this.LIZ = context;
                                    this.LIZIZ = null;
                                    this.LIZJ = c21418518lA;
                                }
                            });
                        }
                    }
                }

                @Override // X.InterfaceC21383918fa
                public final void LJFF(String str, JSONObject jSONObject) {
                    this.LIZ.sendCustomNotify(MapsKt__MapsKt.hashMapOf(TuplesKt.to("name", str), TuplesKt.to("params", jSONObject)));
                }
            };
        }
        if (this.mViewChangeDelegate == null) {
            this.mViewChangeDelegate = new InterfaceC21384318fe() { // from class: X.18l9
                @Override // X.InterfaceC21384318fe
                public final void LJ() {
                    this.LIZ.sendLeftContainerHidden(MapsKt__MapsKt.hashMapOf(TuplesKt.to("hidden", Boolean.FALSE)));
                }

                @Override // X.InterfaceC21384318fe
                public final void LJFF() {
                    this.LIZ.sendLeftContainerHidden(MapsKt__MapsKt.hashMapOf(TuplesKt.to("hidden", Boolean.TRUE)));
                }

                @Override // X.InterfaceC21384318fe
                public final JSONObject LIZJ(String str) {
                    this.LIZ.sendGetViewPosition(MapsKt__MapsKt.hashMapOf(TuplesKt.to("viewTagName", str)));
                    return new JSONObject();
                }
            };
        }
        if (this.mAdLogDelegate == null) {
            this.mAdLogDelegate = new InterfaceC279890ArI() { // from class: X.0ArH
                @Override // X.InterfaceC279890ArI
                public final void LIZ(String str, String str2, String str3, Map<String, Object> map) {
                    try {
                        this.LIZ.sendAdTrack(MapsKt__MapsKt.hashMapOf(TuplesKt.to("label", str), TuplesKt.to("tag", str2), TuplesKt.to("refer", str3), TuplesKt.to("ad_extra_data", new JSONObject(new Gson().toJson(map)))));
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.sd.adinnovation.el.v.AdInnovationLynxView$initDelegate$3", "senadl", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
            };
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onLayoutUpdated() {
        super.onLayoutUpdated();
        int iLIZ = C0ZPE.LIZ(this.mContext, getWidth());
        int iLIZ2 = C0ZPE.LIZ(this.mContext, getHeight());
        if (this.mContainerWidth == iLIZ && this.mContainerHeight == iLIZ2) {
            return;
        }
        this.mContainerWidth = iLIZ;
        this.mContainerHeight = iLIZ2;
        InterfaceC21418818lD interfaceC21418818lD = this.adInnovationManager;
        if (interfaceC21418818lD == null) {
            this.mStashLynxSize.put("lynx_container", new C21384218fd("lynx_container", 0, 0, iLIZ, iLIZ2));
        } else {
            interfaceC21418818lD.onAnchorChangeEvent("lynx_container", 0, 0, iLIZ, iLIZ2);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onLayoutFinish(long j) {
        super.onLayoutFinish(j);
    }

    public final void setDebug(boolean z) {
        this.isDebug = z;
    }

    public final void setPreloadJsConfig(InterfaceC1147070fqY interfaceC1147070fqY) {
        this.preloadConfig = interfaceC1147070fqY;
    }

    public final void setAppInfo(InterfaceC1564270qhS appInfo) {
        Intrinsics.checkNotNullParameter(appInfo, "appInfo");
        this.mAppInfo = appInfo;
    }

    private final void setSafeAreaList(JSONArray jSONArray) {
        InterfaceC21418818lD interfaceC21418818lD;
        if (jSONArray != null && (interfaceC21418818lD = this.adInnovationManager) != null) {
            interfaceC21418818lD.LIZJ(jSONArray);
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.03yT, android.view.View] */
    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public C1059803yT createView(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ?? r1 = new RelativeLayout(context) { // from class: X.03yT
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, null);
                Intrinsics.checkNotNullParameter(context, "context");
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
                        CatcherTrace.reportThrowable(e, "c.b.sd.adinnovation.el.v.AdInnovationWrapperView", "com_bytedance_sdk_adinnovation_element_view_AdInnovationWrapperView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        };
        r1.setVisibility(4);
        return r1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.18lA] */
    public AdInnovationLynxView(LynxContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.mStashLynxSize = new LinkedHashMap();
        this.canvasPlayerEvent = new InterfaceC21418618lB() { // from class: X.18lA
            @Override // X.InterfaceC21418618lB
            public final void sendEvent(String eventName, Map map) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                InterfaceC279890ArI interfaceC279890ArI = this.LIZ.mAdLogDelegate;
                if (interfaceC279890ArI != null) {
                    interfaceC279890ArI.LIZ(eventName, "draw_ad", "lynx_resource", map);
                }
            }
        };
    }

    public final void sendAdTrack(Map<String, ? extends Object> details) {
        Intrinsics.checkNotNullParameter(details, "details");
        if (this.bind_innovationAdTrack) {
            getLynxContext().getEventEmitter().sendCustomEvent(new LynxCustomEvent(getSign(), sendAdTrack, details));
        }
    }

    public final void sendCustomNotify(Map<String, ? extends Object> details) {
        Intrinsics.checkNotNullParameter(details, "details");
        if (this.bind_customNotify) {
            getLynxContext().getEventEmitter().sendCustomEvent(new LynxCustomEvent(getSign(), sendCoustomNotify, details));
        }
    }

    public final void sendDidClick(Map<String, ? extends Object> details) {
        Intrinsics.checkNotNullParameter(details, "details");
        if (this.bind_didClick) {
            getLynxContext().getEventEmitter().sendCustomEvent(new LynxCustomEvent(getSign(), sendDidClick, details));
        }
    }

    public final void sendGetViewPosition(Map<String, ? extends Object> details) {
        Intrinsics.checkNotNullParameter(details, "details");
        if (this.bind_getViewPosition) {
            getLynxContext().getEventEmitter().sendCustomEvent(new LynxCustomEvent(getSign(), sendGetViewPosition, details));
        }
    }

    public final void sendLeftContainerHidden(Map<String, ? extends Object> details) {
        Intrinsics.checkNotNullParameter(details, "details");
        if (this.bind_setLeftContainerHidden) {
            getLynxContext().getEventEmitter().sendCustomEvent(new LynxCustomEvent(getSign(), sendLeftContainerHidden, details));
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setEvents(Map<String, EventsListener> map) {
        super.setEvents(map);
        if (map != null) {
            this.bind_didClick = map.containsKey(sendDidClick);
            this.bind_didClose = map.containsKey(sendDidClose);
            this.bind_customNotify = map.containsKey(sendCoustomNotify);
            this.bind_setLeftContainerHidden = map.containsKey(sendLeftContainerHidden);
            this.bind_getViewPosition = map.containsKey(sendGetViewPosition);
            this.bind_innovationAdTrack = map.containsKey(sendAdTrack);
            this.bind_renderSuccess = map.containsKey(sendRenderSuccess);
        }
    }

    @LynxUIMethod
    public final void hidden(ReadableMap readableMap, Callback callback) {
        if (readableMap == null) {
            if (callback != null) {
                callback.invoke(4, new JavaOnlyMap());
            }
        } else if (readableMap.getBoolean("hidden", true)) {
            this.mView.setVisibility(4);
        } else {
            this.mView.setVisibility(0);
        }
    }

    @LynxUIMethod
    public final void registerSafeAreaList(ReadableMap readableMap, Callback callback) {
        JavaOnlyArray javaOnlyArray;
        if (readableMap == null) {
            if (callback != null) {
                callback.invoke(4, new JavaOnlyMap());
            }
        } else {
            ReadableArray array = readableMap.getArray("safeAreaList");
            JSONArray jSONArray = null;
            if ((array instanceof JavaOnlyArray) && (javaOnlyArray = (JavaOnlyArray) array) != null) {
                jSONArray = javaOnlyArray.toJSONArray();
            }
            setSafeAreaList(jSONArray);
        }
    }

    @LynxUIMethod
    public final void downloadResource(ReadableMap readableMap, Callback callback) {
        if (readableMap == null) {
            if (callback != null) {
                callback.invoke(4, new JavaOnlyMap());
                return;
            }
            return;
        }
        initDelegate();
        String adData = readableMap.getString("innovationData", "");
        if (this.mAdLogDelegate != null) {
            InvDownloadInnerManager invDownloadInnerManager = new InvDownloadInnerManager();
            Context context = this.context.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context.context");
            Intrinsics.checkNotNullExpressionValue(adData, "adData");
            boolean z = this.isDebug;
            InterfaceC279890ArI adLogDelegate = this.mAdLogDelegate;
            Intrinsics.checkNotNull(adLogDelegate);
            Intrinsics.checkNotNullParameter(adLogDelegate, "adLogDelegate");
            if (C1565720qjn.LJII == null) {
                C1565720qjn.LJII = new C1565720qjn();
            }
            C1565720qjn c1565720qjnLJI = C1565720qjn.LJII.LJI(context, adData, z, (InterfaceC1565740qjp) invDownloadInnerManager.LIZJ.getValue(), adLogDelegate);
            invDownloadInnerManager.LIZ = c1565720qjnLJI;
            if (c1565720qjnLJI != null) {
                c1565720qjnLJI.load();
            }
        }
    }

    @LynxUIMethod
    public final void viewPositionChanged(ReadableMap readableMap, Callback callback) {
        int i;
        int i2;
        int i3;
        int i4 = 0;
        if (readableMap == null) {
            if (callback != null) {
                callback.invoke(4, new JavaOnlyMap());
                return;
            }
            return;
        }
        String str = "";
        String string = readableMap.getString("viewTagName", "");
        if (string != null) {
            str = string;
        }
        ReadableMap map = readableMap.getMap("position");
        if (map != null) {
            i = map.getInt("left", 0);
            i2 = map.getInt("top", 0);
            i3 = map.getInt("right", 0);
            i4 = map.getInt("bottom", 0);
        } else {
            i = 0;
            i2 = 0;
            i3 = 0;
        }
        InterfaceC21418818lD interfaceC21418818lD = this.adInnovationManager;
        if (interfaceC21418818lD != null) {
            interfaceC21418818lD.onAnchorChangeEvent(str, i, i2, i3, i4);
        }
    }

    @LynxUIMethod
    public final void setupInnovationAd(ReadableMap readableMap, Callback callback) {
        if (readableMap == null) {
            if (callback != null) {
                callback.invoke(4, new JavaOnlyMap());
                return;
            }
            return;
        }
        String string = readableMap.getString("innovationData", "");
        InterfaceC21418818lD interfaceC21418818lD = this.adInnovationManager;
        if (interfaceC21418818lD != null) {
            this.newAdDataReuse = string;
            interfaceC21418818lD.LIZ();
            return;
        }
        initDelegate();
        if (this.mAppInfo != null && this.mUserActionContainerDelegate != null && this.mViewChangeDelegate != null && this.mAdLogDelegate != null) {
            C21358918bY c21358918bY = new C21358918bY();
            c21358918bY.LIZ = this.context.getContext();
            c21358918bY.LIZJ = string;
            c21358918bY.LIZIZ = this.isDebug;
            T t2 = this.mView;
            Intrinsics.checkNotNullExpressionValue(t2, "this.mView");
            RelativeLayout containerView = (RelativeLayout) t2;
            Intrinsics.checkNotNullParameter(containerView, "containerView");
            c21358918bY.LJ = containerView;
            InterfaceC1564270qhS appInfo = this.mAppInfo;
            Intrinsics.checkNotNull(appInfo);
            Intrinsics.checkNotNullParameter(appInfo, "appInfo");
            c21358918bY.LJFF = appInfo;
            AbstractC21384018fb actionDelegate = this.mUserActionContainerDelegate;
            Intrinsics.checkNotNull(actionDelegate);
            Intrinsics.checkNotNullParameter(actionDelegate, "actionDelegate");
            c21358918bY.LJII = actionDelegate;
            InterfaceC21384318fe viewChangeDelegate = this.mViewChangeDelegate;
            Intrinsics.checkNotNull(viewChangeDelegate);
            Intrinsics.checkNotNullParameter(viewChangeDelegate, "viewChangeDelegate");
            c21358918bY.LJI = viewChangeDelegate;
            InterfaceC279890ArI adlog = this.mAdLogDelegate;
            Intrinsics.checkNotNull(adlog);
            Intrinsics.checkNotNullParameter(adlog, "adlog");
            c21358918bY.LJIIIIZZ = adlog;
            c21358918bY.LJIIIZ = this.preloadConfig;
            AdInnovationContainerManager adInnovationContainerManager = new AdInnovationContainerManager(c21358918bY);
            this.adInnovationManager = adInnovationContainerManager;
            adInnovationContainerManager.LJFF();
        }
    }
}
