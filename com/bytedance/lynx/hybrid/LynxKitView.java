package com.bytedance.lynx.hybrid;

import O.O;
import X.C0WCI;
import X.C0XNL;
import X.C1521980pbF;
import X.C1562180qe5;
import X.C1562430qeU;
import X.C1562460qeX;
import X.C1562610qem;
import X.C1562640qep;
import X.C1562700qev;
import X.C1562740qez;
import X.C1562830qf8;
import X.C1562990qfO;
import X.C1563860qgn;
import X.C1894850zIe;
import X.C593440N9f;
import X.C595800NIh;
import X.C595820NIj;
import X.C617200O2p;
import X.InterfaceC1563560qgJ;
import X.InterfaceC1563750qgc;
import X.InterfaceC1563890qgq;
import X.InterfaceC595830NIk;
import X.InterfaceC831960Wdb;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.monitorV2.lynx.jsb.LynxViewProvider;
import com.bytedance.android.monitorV2.standard.ContainerError;
import com.bytedance.android.monitorV2.standard.ContainerStandardApi;
import com.bytedance.android.monitorV2.standard.ContainerType;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Npth;
import com.bytedance.forest.Forest;
import com.bytedance.forest.model.RequestParams;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.model.Scene;
import com.bytedance.lynx.hybrid.base.BaseInfoConfig;
import com.bytedance.lynx.hybrid.base.HybridKitError;
import com.bytedance.lynx.hybrid.base.IHybridKitLifeCycle;
import com.bytedance.lynx.hybrid.base.IKitView;
import com.bytedance.lynx.hybrid.param.HybridContext;
import com.bytedance.lynx.hybrid.param.HybridSchemaParam;
import com.bytedance.lynx.hybrid.param.LoadSession;
import com.bytedance.lynx.hybrid.resource.config.TaskConfig;
import com.bytedance.lynx.hybrid.service.IResourceService;
import com.bytedance.lynx.hybrid.service.impl.HybridService;
import com.bytedance.lynx.hybrid.utils.LogLevel;
import com.bytedance.lynx.hybrid.utils.ViewEventUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.LynxGetDataCallback;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.LynxViewBuilder;
import com.lynx.tasm.TemplateData;
import com.lynx.tasm.behavior.shadow.text.TypefaceCache;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class LynxKitView extends LynxView implements IKitView {
    public String a;
    public byte[] b;
    public final C1562610qem c;
    public final InterfaceC1563890qgq d;
    public final IHybridKitLifeCycle e;
    public final C1521980pbF f;
    public C1894850zIe g;
    public final LoadSession h;
    public boolean i;
    public HybridContext j;
    public static final C0WCI l = new C0WCI();
    public static final Lazy k = LazyKt__LazyJVMKt.lazy((LynxKitView$Companion$sessionId2Containers$2) new Function0<Map<String, List<String>>>() { // from class: com.bytedance.lynx.hybrid.LynxKitView$Companion$sessionId2Containers$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Map<String, List<String>> invoke() {
            return new LinkedHashMap();
        }
    });

    @Override // com.bytedance.lynx.hybrid.base.IKitView
    public final View realView() {
        return this;
    }

    @Override // com.bytedance.lynx.hybrid.base.IKitView
    public HybridContext getHybridContext() {
        return this.j;
    }

    @Override // com.bytedance.lynx.hybrid.base.IKitView
    public final void load() {
        String str = this.a;
        if (str == null) {
            Intrinsics.throwNpe();
        }
        load(str);
    }

    @Override // com.bytedance.lynx.hybrid.base.IKitView
    public final void onHide() {
        C1562610qem c1562610qem = this.c;
        if (c1562610qem != null && c1562610qem.LJIIL) {
            TransmitHandler transmitHandler = ViewEventUtils.LIZ;
            ViewEventUtils.LIZIZ(getHybridContext());
        } else {
            LJIIIZ("viewDisappeared", null);
        }
        onEnterBackground();
    }

    @Override // com.bytedance.lynx.hybrid.base.IKitView
    public final void onShow() {
        C1562610qem c1562610qem = this.c;
        if (c1562610qem != null && c1562610qem.LJIIL) {
            TransmitHandler transmitHandler = ViewEventUtils.LIZ;
            ViewEventUtils.LIZJ(getHybridContext());
        } else {
            LJIIIZ("viewAppeared", null);
        }
        onEnterForeground();
    }

    public void setHybridContext(HybridContext hybridContext) {
        this.j = hybridContext;
    }

    @Override // com.bytedance.lynx.hybrid.base.IKitView
    public final void updateDataByJson(String str) {
        updateData(str);
    }

    @Override // com.bytedance.lynx.hybrid.base.IKitView
    public final void LIZIZ(String str) {
        resetData(TemplateData.fromString(str));
    }

    @Override // com.bytedance.lynx.hybrid.base.IKitView
    public final void resetData(Map<String, ? extends Object> map) {
        resetData(TemplateData.fromMap(map));
    }

    @Override // com.bytedance.lynx.hybrid.base.IKitView
    public final void LIZ(final C593440N9f c593440N9f) {
        getCurrentData(new LynxGetDataCallback() { // from class: X.0N9i
            @Override // com.lynx.tasm.LynxGetDataCallback
            public final void onFail(String str) {
                InterfaceC593460N9h interfaceC593460N9h = c593440N9f;
                if (interfaceC593460N9h != null) {
                    interfaceC593460N9h.onFail(str);
                }
            }

            @Override // com.lynx.tasm.LynxGetDataCallback
            public final void onSuccess(JavaOnlyMap javaOnlyMap) {
                InterfaceC593460N9h interfaceC593460N9h = c593440N9f;
                if (interfaceC593460N9h != null) {
                    interfaceC593460N9h.LIZ(javaOnlyMap);
                }
            }
        });
    }

    @Override // com.lynx.tasm.LynxView
    public final void updateData(Map<String, ? extends Object> map) {
        TemplateData templateDataFromMap = TemplateData.fromMap(map);
        Intrinsics.checkExpressionValueIsNotNull(templateDataFromMap, "TemplateData.fromMap(data)");
        templateDataFromMap.markReadOnly();
        updateData(templateDataFromMap);
    }

    @Override // com.lynx.tasm.LynxView, com.lynx.tasm.behavior.ui.UIBody.UIBodyView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.ly.hy.lyn2", "com_bytedance_lynx_hybrid_LynxKitView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.lynx.hybrid.base.IKitView
    public final void updateGlobalPropsByIncrement(Map<String, ? extends Object> map) {
        Object objCreateFailure;
        try {
            updateGlobalProps(map);
            C1562610qem c1562610qem = this.c;
            if (c1562610qem != null) {
                c1562610qem.setGlobalProps(map);
            }
            sendEventByJSON("globalPropsUpdated", null);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ly.hy.lyn2", "updateGlobalPropsByIncrement", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            InterfaceC595830NIk interfaceC595830NIk = C595820NIj.LIZ;
            C595820NIj.LIZ(LogLevel.E, O.C("updateGlobalPropsByIncrement failed, error = ", thM1869exceptionOrNullimpl.getMessage()), "LynxKit");
        }
    }

    @Override // com.bytedance.lynx.hybrid.base.IKitView
    public final void destroy(boolean z) throws JSONException {
        HybridSchemaParam hybridSchemaParam;
        Forest forest;
        Forest forest2;
        String str;
        this.i = z;
        getHybridContext().LJIIIIZZ = getHybridContext().getContainerId();
        C1562610qem c1562610qem = this.c;
        if (c1562610qem != null && c1562610qem.LJIIL) {
            TransmitHandler transmitHandler = ViewEventUtils.LIZ;
            ViewEventUtils.LIZ(getHybridContext());
        }
        C1562610qem c1562610qem2 = this.c;
        if (c1562610qem2 != null && (str = c1562610qem2.LIZJ) != null && str.length() != 0) {
            Map<String, Integer> map = C595800NIh.LIZIZ;
            LinkedHashMap linkedHashMap = (LinkedHashMap) map;
            if (linkedHashMap.get(str) != null) {
                Object obj = linkedHashMap.get(str);
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                int iIntValue = ((Number) obj).intValue() - 1;
                if (iIntValue <= 0) {
                    ((ConcurrentHashMap) C595800NIh.LIZ).remove(str);
                    map.remove(str);
                } else {
                    map.put(str, Integer.valueOf(iIntValue));
                }
            }
        }
        C1562610qem c1562610qem3 = this.c;
        if (c1562610qem3 != null && (hybridSchemaParam = c1562610qem3.LJIIJ) != null && hybridSchemaParam.getLockResource()) {
            String containerId = getHybridContext().getContainerId();
            l.getClass();
            if (C0WCI.LIZ().remove(containerId) != null) {
                InterfaceC1563890qgq interfaceC1563890qgqLIZIZ = C1562430qeU.LIZIZ(getHybridContext(), null);
                if (!(interfaceC1563890qgqLIZIZ instanceof C1562180qe5)) {
                    interfaceC1563890qgqLIZIZ = null;
                }
                C1562180qe5 c1562180qe5 = (C1562180qe5) interfaceC1563890qgqLIZIZ;
                if (c1562180qe5 != null && (forest2 = c1562180qe5.LIZ) != null) {
                    forest2.closeSession(containerId);
                }
            } else if (hybridSchemaParam.getSessionId() != null) {
                Map mapLIZ = C0WCI.LIZ();
                String sessionId = hybridSchemaParam.getSessionId();
                if (sessionId == null) {
                    Intrinsics.throwNpe();
                }
                if (mapLIZ.containsKey(sessionId)) {
                    Map mapLIZ2 = C0WCI.LIZ();
                    String sessionId2 = hybridSchemaParam.getSessionId();
                    if (sessionId2 == null) {
                        Intrinsics.throwNpe();
                    }
                    List list = (List) mapLIZ2.get(sessionId2);
                    if (list != null) {
                        list.remove(containerId);
                    }
                    Map mapLIZ3 = C0WCI.LIZ();
                    String sessionId3 = hybridSchemaParam.getSessionId();
                    if (sessionId3 == null) {
                        Intrinsics.throwNpe();
                    }
                    List list2 = (List) mapLIZ3.get(sessionId3);
                    if (list2 != null && list2.isEmpty()) {
                        InterfaceC1563890qgq interfaceC1563890qgqLIZIZ2 = C1562430qeU.LIZIZ(getHybridContext(), null);
                        if (!(interfaceC1563890qgqLIZIZ2 instanceof C1562180qe5)) {
                            interfaceC1563890qgqLIZIZ2 = null;
                        }
                        C1562180qe5 c1562180qe52 = (C1562180qe5) interfaceC1563890qgqLIZIZ2;
                        if (c1562180qe52 != null && (forest = c1562180qe52.LIZ) != null) {
                            String sessionId4 = hybridSchemaParam.getSessionId();
                            if (sessionId4 == null) {
                                Intrinsics.throwNpe();
                            }
                            forest.closeSession(sessionId4);
                        }
                        Map mapLIZ4 = C0WCI.LIZ();
                        String sessionId5 = hybridSchemaParam.getSessionId();
                        if (sessionId5 == null) {
                            Intrinsics.throwNpe();
                        }
                        mapLIZ4.remove(sessionId5);
                    }
                }
            }
        }
        C1894850zIe c1894850zIe = this.g;
        if (c1894850zIe != null) {
            c1894850zIe.cancel();
        }
        super.destroy();
        if (z) {
            this.b = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v62, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v72, types: [T, java.lang.String] */
    @Override // com.bytedance.lynx.hybrid.base.IKitView
    public final void load(final String str) {
        TemplateData templateDataEmpty;
        C617200O2p c617200O2p;
        T tLIZLLL;
        HybridSchemaParam hybridSchemaParam;
        HybridSchemaParam hybridSchemaParam2;
        HybridSchemaParam hybridSchemaParam3;
        byte[] bArr;
        Uri uri;
        Uri uri2;
        LocalTest.get().showHybridKitOfflineMsg();
        HybridEnvironment.LJI.getClass();
        BaseInfoConfig baseInfoConfig = C1562830qf8.LIZ().LIZLLL;
        if (baseInfoConfig != null) {
            baseInfoConfig.applyGlobalLoadUrl(str);
        }
        C1562610qem c1562610qem = this.c;
        if (c1562610qem != null) {
            c1562610qem.LJJ = Uri.parse(str);
        }
        InterfaceC1563890qgq interfaceC1563890qgq = null;
        try {
            C1562610qem c1562610qem2 = this.c;
            if (c1562610qem2 != null) {
                uri = c1562610qem2.LJJ;
            } else {
                uri = null;
            }
            Npth.addTag("last_lynx_url", String.valueOf(uri));
            ArrayList arrayList = new ArrayList();
            Iterator it = ((LinkedHashMap) C1562700qev.LIZ).entrySet().iterator();
            while (it.hasNext()) {
                Object obj = ((WeakReference) ((Map.Entry) it.next()).getValue()).get();
                if (obj != null) {
                    C1562610qem c1562610qem3 = ((LynxKitView) obj).c;
                    if (c1562610qem3 != null) {
                        uri2 = c1562610qem3.LJJ;
                    } else {
                        uri2 = null;
                    }
                    arrayList.add(String.valueOf(uri2));
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type com.bytedance.lynx.hybrid.LynxKitView");
                }
            }
            Npth.addTag("recent_lynx_url_list", arrayList.toString());
            Npth.addTag("lynx_instance_num", String.valueOf(arrayList.size()));
            LynxEnv lynxEnvInst = LynxEnv.inst();
            Intrinsics.checkExpressionValueIsNotNull(lynxEnvInst, "LynxEnv.inst()");
            Npth.addTag("lynx_version", lynxEnvInst.getLynxVersion());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ly.hy.lyn2", "com_bytedance_lynx_hybrid_LynxKitView__load$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
            InterfaceC595830NIk interfaceC595830NIk = C595820NIj.LIZ;
            C595820NIj.LIZIZ(String.valueOf(th.getMessage()), LogLevel.E, null, 4);
        }
        IHybridKitLifeCycle iHybridKitLifeCycle = this.e;
        if (iHybridKitLifeCycle != null) {
            iHybridKitLifeCycle.onLoadStart(this, str);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (TextUtils.isEmpty(str)) {
            String containerId = getHybridContext().getContainerId();
            String str2 = getHybridContext().LIZJ;
            if (str2 == null) {
                str2 = "";
            }
            String str3 = getHybridContext().LIZIZ;
            if (str3 == null) {
                str3 = "";
            }
            C1562740qez.LIZJ(this, containerId, new ContainerError(201, "url cannot be empty", str2, str3));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(new AndroidRuntimeException("url cannot be empty"));
            IHybridKitLifeCycle iHybridKitLifeCycle2 = this.e;
            if (iHybridKitLifeCycle2 != null) {
                HybridKitError hybridKitError = new HybridKitError();
                hybridKitError.LIZ = 201;
                hybridKitError.LIZIZ = "url cannot be empty";
                iHybridKitLifeCycle2.onLoadFailed(this, str, hybridKitError);
            }
        }
        C1562740qez.LIZ(getHybridContext().getContainerId(), "prepare_template_start", System.currentTimeMillis());
        getHybridContext().LIZ(LoadSession.class);
        int i = 0;
        if (StringsKt__StringsJVMKt.startsWith$default(str, "/data/user", false, 2, null) && (bArr = this.b) != null) {
            LJII(bArr, str);
            C1562740qez.LIZ(getHybridContext().getContainerId(), "prepare_template_end", System.currentTimeMillis());
            getHybridContext().LIZ(LoadSession.class);
            return;
        }
        InterfaceC1563890qgq interfaceC1563890qgq2 = this.d;
        if (interfaceC1563890qgq2 instanceof IResourceService) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = str;
            TaskConfig taskConfig = new TaskConfig(i);
            taskConfig.LIZLLL = 1;
            taskConfig.LJIILIIL = "template";
            taskConfig.LJIIL = getHybridContext();
            C1562610qem c1562610qem4 = this.c;
            if (c1562610qem4 != null && (hybridSchemaParam3 = c1562610qem4.LJIIJ) != null) {
                if (StringsKt__StringsJVMKt.startsWith$default(hybridSchemaParam3.getUrl(), "http", false, 2, null)) {
                    objectRef.element = hybridSchemaParam3.getUrl();
                } else {
                    objectRef.element = hybridSchemaParam3.getSurl();
                    taskConfig.setCdnUrl(hybridSchemaParam3.getSurl());
                    taskConfig.LJFF = hybridSchemaParam3.getChannel();
                    taskConfig.LJI = hybridSchemaParam3.getBundle();
                    taskConfig.LIZLLL = Integer.valueOf(hybridSchemaParam3.getDynamic());
                }
                Boolean disableBuiltin = hybridSchemaParam3.getDisableBuiltin();
                if (disableBuiltin != null) {
                    taskConfig.setDisableAssetsLoader(disableBuiltin.booleanValue());
                }
                Boolean disableOffline = hybridSchemaParam3.getDisableOffline();
                if (disableOffline != null) {
                    taskConfig.setDisableOffline(disableOffline.booleanValue());
                }
            }
            InterfaceC1563890qgq interfaceC1563890qgq3 = this.d;
            if (interfaceC1563890qgq3 instanceof IResourceService) {
                interfaceC1563890qgq = interfaceC1563890qgq3;
            }
            IResourceService iResourceService = (IResourceService) interfaceC1563890qgq;
            if (iResourceService == null) {
                return;
            }
            iResourceService.loadAsync((String) objectRef.element, taskConfig, new LynxKitView$loadWithResourceLoader$2(this, objectRef, taskConfig, jCurrentTimeMillis, str), new Function1<Throwable, Unit>() { // from class: com.bytedance.lynx.hybrid.LynxKitView$loadWithResourceLoader$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th2) {
                    Throwable th3 = th2;
                    LynxKitView lynxKitView = this.this$0;
                    String containerId2 = lynxKitView.getHybridContext().getContainerId();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ResoureLoader template load error, ");
                    sb.append(th3.getMessage());
                    String strRelease = StringBuilderCache.release(sb);
                    String str4 = this.this$0.getHybridContext().LIZJ;
                    String str5 = "";
                    if (str4 == null) {
                        str4 = "";
                    }
                    String str6 = this.this$0.getHybridContext().LIZIZ;
                    if (str6 != null) {
                        str5 = str6;
                    }
                    C1562740qez.LIZJ(lynxKitView, containerId2, new ContainerError(204, strRelease, str4, str5));
                    InterfaceC595830NIk interfaceC595830NIk2 = C595820NIj.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("ResoureLoader template load error, ");
                    sb2.append(th3.getMessage());
                    C595820NIj.LIZ(LogLevel.E, StringBuilderCache.release(sb2), "LynxKit");
                    LynxKitView lynxKitView2 = this.this$0;
                    IHybridKitLifeCycle iHybridKitLifeCycle3 = lynxKitView2.e;
                    if (iHybridKitLifeCycle3 != null) {
                        String str7 = str;
                        HybridKitError hybridKitError2 = new HybridKitError();
                        hybridKitError2.LIZ = 204;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("ResoureLoader template load error, ");
                        sb3.append(th3.getMessage());
                        hybridKitError2.LIZIZ = StringBuilderCache.release(sb3);
                        th3.getMessage();
                        iHybridKitLifeCycle3.onLoadFailed(lynxKitView2, str7, hybridKitError2);
                    }
                    LynxKitView lynxKitView3 = this.this$0;
                    IHybridKitLifeCycle iHybridKitLifeCycle4 = lynxKitView3.e;
                    if (iHybridKitLifeCycle4 != null) {
                        iHybridKitLifeCycle4.onLoadFinish(lynxKitView3);
                    }
                    return Unit.INSTANCE;
                }
            });
            return;
        }
        if (interfaceC1563890qgq2 instanceof C1562180qe5) {
            RequestParams requestParams = new RequestParams(Scene.LYNX_TEMPLATE);
            requestParams.LIZLLL = true;
            requestParams.LIZIZ().put("rl_container_uuid", getHybridContext().getContainerId());
            requestParams.LJFF = true;
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            objectRef2.element = str;
            C1562610qem c1562610qem5 = this.c;
            if (c1562610qem5 != null && c1562610qem5.LJIIJ != null) {
                if (c1562610qem5 != null) {
                    hybridSchemaParam2 = c1562610qem5.LJIIJ;
                } else {
                    hybridSchemaParam2 = null;
                }
                C1562430qeU.LJII(requestParams, hybridSchemaParam2);
                C1562610qem c1562610qem6 = this.c;
                tLIZLLL = "";
                if (c1562610qem6 != null) {
                    HybridSchemaParam hybridSchemaParam4 = c1562610qem6.LJIIJ;
                    tLIZLLL = "";
                    if (hybridSchemaParam4 != null) {
                        String strLIZJ = C1562430qeU.LIZJ(hybridSchemaParam4, str, true);
                        tLIZLLL = "";
                        if (strLIZJ != null) {
                            tLIZLLL = strLIZJ;
                        }
                    }
                }
            } else {
                tLIZLLL = C1562430qeU.LIZLLL(str, requestParams);
            }
            objectRef2.element = tLIZLLL;
            C1562430qeU.LJ(requestParams, getHybridContext());
            String str4 = requestParams.LJIIJ;
            if (str4 != null) {
                l.getClass();
                if (!C0WCI.LIZ().containsKey(str4)) {
                    C0WCI.LIZ().put(str4, new ArrayList());
                }
                List list = (List) C0WCI.LIZ().get(str4);
                if (list != null) {
                    list.add(getHybridContext().getContainerId());
                }
            }
            if (!Intrinsics.areEqual(objectRef2.element, str)) {
                requestParams.LIZIZ().put("resource_url", str);
            }
            C1562610qem c1562610qem7 = this.c;
            if (c1562610qem7 != null && (hybridSchemaParam = c1562610qem7.LJIIJ) != null && hybridSchemaParam.getParallelFetchResource()) {
                requestParams.LJIILIIL = true;
            }
            InterfaceC1563890qgq interfaceC1563890qgq4 = this.d;
            if (interfaceC1563890qgq4 instanceof C1562180qe5) {
                interfaceC1563890qgq = interfaceC1563890qgq4;
            }
            C1562180qe5 c1562180qe5 = (C1562180qe5) interfaceC1563890qgq;
            if (c1562180qe5 == null) {
                return;
            }
            c1562180qe5.LIZIZ((String) objectRef2.element, requestParams, new LynxKitView$loadWithForest$1(this, jCurrentTimeMillis, objectRef2));
            return;
        }
        this.a = str;
        C1562610qem c1562610qem8 = this.c;
        if (c1562610qem8 == null || (c617200O2p = c1562610qem8.LJIJJ) == null || (templateDataEmpty = c617200O2p.LIZ) == null) {
            templateDataEmpty = TemplateData.empty();
        }
        LoadSession loadSession = this.h;
        if (loadSession != null && loadSession.getInit2StartRenderDuration() == null && loadSession.LIZIZ != null) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            Long l2 = loadSession.LIZIZ;
            if (l2 == null) {
                Intrinsics.throwNpe();
            }
            loadSession.LIZJ = Long.valueOf(jCurrentTimeMillis2 - l2.longValue());
        }
        renderTemplateUrl(str, templateDataEmpty);
        System.currentTimeMillis();
        C1562740qez.LIZ(getHybridContext().getContainerId(), "prepare_template_end", System.currentTimeMillis());
        getHybridContext().LIZ(LoadSession.class);
        IHybridKitLifeCycle iHybridKitLifeCycle3 = this.e;
        if (iHybridKitLifeCycle3 == null) {
            return;
        }
        iHybridKitLifeCycle3.onLoadFinish(this);
    }

    @Override // com.bytedance.lynx.hybrid.base.IKitView
    public final void LJFF(String str, List<? extends Object> list) {
        getHybridContext().getClass();
        LJIIIZ(str, list);
    }

    @Override // com.bytedance.lynx.hybrid.base.IKitView
    public final void sendEventByJSON(String str, JSONObject jSONObject) {
        InterfaceC831960Wdb interfaceC831960Wdb;
        getHybridContext().getClass();
        C1562610qem c1562610qem = this.c;
        if (c1562610qem != null && (interfaceC831960Wdb = c1562610qem.LJIIIZ) != null) {
            interfaceC831960Wdb.sendEvent(str, jSONObject);
        }
    }

    @Override // com.bytedance.lynx.hybrid.base.IKitView
    public final void sendEventByMap(String str, Map<String, ? extends Object> map) {
        InterfaceC831960Wdb interfaceC831960Wdb;
        getHybridContext().getClass();
        C1562610qem c1562610qem = this.c;
        if (c1562610qem != null && (interfaceC831960Wdb = c1562610qem.LJIIIZ) != null) {
            interfaceC831960Wdb.sendEvent(str, map);
        }
    }

    @Override // com.bytedance.lynx.hybrid.base.IKitView
    public final void LIZJ(String str, Map<String, ? extends Object> map) {
        TemplateData templateDataFromString = TemplateData.fromString(str);
        Intrinsics.checkExpressionValueIsNotNull(templateDataFromString, "TemplateData.fromString(data)");
        Set<Map.Entry<String, ? extends Object>> setEntrySet = map.entrySet();
        if (setEntrySet != null) {
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                templateDataFromString.put((String) entry.getKey(), entry.getValue());
            }
        }
        resetData(templateDataFromString);
    }

    @Override // com.bytedance.lynx.hybrid.base.IKitView
    public final void LJ(String str, List<? extends Object> list) {
        JavaOnlyArray javaOnlyArray;
        getHybridContext().getClass();
        C1562610qem c1562610qem = this.c;
        if (c1562610qem != null && c1562610qem.LJIIL) {
            if (list != null) {
                javaOnlyArray = JavaOnlyArray.from(list);
            } else {
                javaOnlyArray = new JavaOnlyArray();
            }
            sendGlobalEvent(str, javaOnlyArray);
            return;
        }
        LJIIIZ(str, list);
    }

    public final void LJIIIZ(String str, List<? extends Object> list) {
        Object objCreateFailure;
        try {
            triggerEventBus(str, list);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ly.hy.lyn2", "sendEventForAirInternal", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            InterfaceC595830NIk interfaceC595830NIk = C595820NIj.LIZ;
            C595820NIj.LIZ(LogLevel.E, "triggerEventBus failed, please make sure lynx version is NOT less than 2.4", "HybridKit");
        }
    }

    @Override // com.bytedance.lynx.hybrid.base.IKitView
    public final void updateDataWithExtra(String str, Map<String, ? extends Object> map) {
        TemplateData templateDataFromString = TemplateData.fromString(str);
        Intrinsics.checkExpressionValueIsNotNull(templateDataFromString, "TemplateData.fromString(data)");
        Set<Map.Entry<String, ? extends Object>> setEntrySet = map.entrySet();
        if (setEntrySet != null) {
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                templateDataFromString.put((String) entry.getKey(), entry.getValue());
            }
        }
        templateDataFromString.markReadOnly();
        updateData(templateDataFromString);
    }

    @Override // com.bytedance.lynx.hybrid.base.IKitView
    public final void LIZLLL(List<String> list, Map<String, ? extends Object> map) {
        Set<Map.Entry<String, ? extends Object>> setEntrySet;
        if (list.isEmpty()) {
            return;
        }
        TemplateData templateDataFromString = null;
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            String str = (String) obj;
            if (i == 0) {
                templateDataFromString = TemplateData.fromString(str);
            } else {
                TemplateData templateDataFromString2 = TemplateData.fromString(str);
                Intrinsics.checkExpressionValueIsNotNull(templateDataFromString2, "TemplateData.fromString(data)");
                if (templateDataFromString != null) {
                    templateDataFromString.updateWithTemplateData(templateDataFromString2);
                }
            }
            i = i2;
        }
        if (map != null && (setEntrySet = map.entrySet()) != null) {
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (templateDataFromString != null) {
                    templateDataFromString.put((String) entry.getKey(), entry.getValue());
                }
            }
        }
        resetData(templateDataFromString);
    }

    @Override // com.bytedance.lynx.hybrid.base.IKitView
    public final void LJI(List<String> list, Map<String, ? extends Object> map) {
        Set<Map.Entry<String, ? extends Object>> setEntrySet;
        if (list.isEmpty()) {
            return;
        }
        TemplateData templateDataFromString = null;
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            String str = (String) obj;
            if (i == 0) {
                templateDataFromString = TemplateData.fromString(str);
            } else {
                TemplateData templateDataFromString2 = TemplateData.fromString(str);
                Intrinsics.checkExpressionValueIsNotNull(templateDataFromString2, "TemplateData.fromString(data)");
                if (templateDataFromString != null) {
                    templateDataFromString.updateWithTemplateData(templateDataFromString2);
                }
            }
            i = i2;
        }
        if (templateDataFromString != null) {
            if (map != null && (setEntrySet = map.entrySet()) != null) {
                Iterator<T> it = setEntrySet.iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    templateDataFromString.put((String) entry.getKey(), entry.getValue());
                }
            }
            templateDataFromString.markReadOnly();
        }
        updateData(templateDataFromString);
    }

    public final void LJII(byte[] bArr, String str) {
        Map<String, Object> globalProps;
        C617200O2p c617200O2p;
        TemplateData templateData;
        C1562610qem c1562610qem = this.c;
        TemplateData templateData2 = null;
        if (c1562610qem != null) {
            globalProps = c1562610qem.LJIILLIIL;
            Intrinsics.checkExpressionValueIsNotNull(globalProps, "globalProps");
        } else {
            globalProps = null;
        }
        setGlobalProps(TemplateData.fromMap(globalProps));
        this.b = bArr;
        this.a = str;
        LoadSession loadSession = this.h;
        if (loadSession != null && loadSession.getInit2StartRenderDuration() == null && loadSession.LIZIZ != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Long l2 = loadSession.LIZIZ;
            if (l2 == null) {
                Intrinsics.throwNpe();
            }
            loadSession.LIZJ = Long.valueOf(jCurrentTimeMillis - l2.longValue());
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        C1562610qem c1562610qem2 = this.c;
        if (c1562610qem2 != null && (c617200O2p = c1562610qem2.LJIJJ) != null && (templateData = c617200O2p.LIZ) != null) {
            templateData2 = templateData;
        }
        renderTemplateWithBaseUrl(bArr, templateData2, str);
        LoadSession loadSession2 = this.h;
        if (loadSession2 != null) {
            loadSession2.LIZLLL = Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis2);
        }
        IHybridKitLifeCycle iHybridKitLifeCycle = this.e;
        if (iHybridKitLifeCycle != null) {
            iHybridKitLifeCycle.onLoadFinish(this);
        }
    }

    public final void LJIIIIZZ(Response response, int i, String str) {
        String string = response.getErrorInfo().toString();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(", ");
        sb.append(string);
        String strRelease = StringBuilderCache.release(sb);
        String containerId = getHybridContext().getContainerId();
        String str2 = getHybridContext().LIZJ;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        String str4 = getHybridContext().LIZIZ;
        if (str4 != null) {
            str3 = str4;
        }
        C1562740qez.LIZJ(this, containerId, new ContainerError(i, strRelease, str2, str3));
        InterfaceC595830NIk interfaceC595830NIk = C595820NIj.LIZ;
        C595820NIj.LIZ(LogLevel.E, strRelease, "LynxKit");
        IHybridKitLifeCycle iHybridKitLifeCycle = this.e;
        if (iHybridKitLifeCycle != null) {
            String url = response.LJIILLIIL.getUrl();
            HybridKitError hybridKitError = new HybridKitError();
            hybridKitError.LIZ = Integer.valueOf(i);
            hybridKitError.LIZIZ = strRelease;
            iHybridKitLifeCycle.onLoadFailed(this, url, hybridKitError);
        }
        IHybridKitLifeCycle iHybridKitLifeCycle2 = this.e;
        if (iHybridKitLifeCycle2 != null) {
            iHybridKitLifeCycle2.onLoadFinish(this);
        }
    }

    public LynxKitView(Context context, HybridContext hybridContext, LynxViewBuilder lynxViewBuilder, C1562610qem c1562610qem, C1562640qep c1562640qep) {
        InterfaceC831960Wdb interfaceC831960Wdb;
        List<String> listSplit$default;
        super(context, lynxViewBuilder);
        this.j = hybridContext;
        this.h = (LoadSession) getHybridContext().LIZ(LoadSession.class);
        this.i = true;
        this.f = (C1521980pbF) getHybridContext().LIZ(C1521980pbF.class);
        InterfaceC1563890qgq interfaceC1563890qgqLIZIZ = C1562430qeU.LIZIZ(getHybridContext(), null);
        this.d = interfaceC1563890qgqLIZIZ;
        this.c = c1562610qem;
        this.a = String.valueOf(c1562610qem.LJJ);
        this.e = c1562640qep;
        C1562460qeX c1562460qeX = new C1562460qeX(this, c1562610qem, interfaceC1563890qgqLIZIZ);
        c1562460qeX.d = c1562640qep;
        c1562460qeX.e = getHybridContext();
        addLynxViewClient(c1562460qeX);
        String str = c1562610qem.LJIL;
        if (str != null && str.length() != 0 && str != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null) {
            for (String str2 : listSplit$default) {
                if (!TypefaceCache.containsTypeface(str2)) {
                    TypefaceCache.cacheFullStyleTypefacesFromAssets(C1562990qfO.LIZ().getAssets(), str2, "font/");
                }
            }
        }
        LynxViewProvider lynxViewProvider = (LynxViewProvider) getHybridContext().LIZ(LynxViewProvider.class);
        if (lynxViewProvider != null) {
            lynxViewProvider.setView(this);
        }
        ContainerStandardApi.INSTANCE.attach(getHybridContext().getContainerId(), new ContainerType(this, "lynx"));
        HybridEnvironment.LJI.getClass();
        InterfaceC1563750qgc interfaceC1563750qgc = C1562830qf8.LIZ().LJ;
        C1562610qem c1562610qem2 = this.c;
        if (c1562610qem2 != null) {
            Boolean boolValueOf = Boolean.valueOf(c1562610qem2.LJIILIIL);
            if (boolValueOf.booleanValue()) {
                boolValueOf.booleanValue();
                if (this.a == null) {
                    Intrinsics.throwNpe();
                }
                HybridContext hybridContext2 = getHybridContext();
                HybridService.LIZJ.getClass();
                InterfaceC1563560qgJ interfaceC1563560qgJ = (InterfaceC1563560qgJ) C1563860qgn.LIZIZ().LIZIZ(InterfaceC1563560qgJ.class, hybridContext2.LJI);
                if (interfaceC1563560qgJ != null) {
                    interfaceC1563560qgJ.prefetch();
                } else {
                    InterfaceC595830NIk interfaceC595830NIk = C595820NIj.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("IPrefetchService is null, bidFrom = ");
                    sb.append(hybridContext2.LJI);
                    C595820NIj.LIZIZ(StringBuilderCache.release(sb), null, null, 6);
                }
            }
        }
        C1562700qev.LIZ(this);
        C1562610qem c1562610qem3 = this.c;
        if (c1562610qem3 != null && (interfaceC831960Wdb = c1562610qem3.LJIIIZ) != null) {
            interfaceC831960Wdb.LIZ(context, this, this.f);
            interfaceC831960Wdb.LIZJ();
        }
    }
}
