package com.bytedance.ies.bullet.lynx;

import X.AbstractC1523490pdg;
import X.AbstractC1526600pih;
import X.AbstractC1526910pjC;
import X.C0UW2;
import X.C1509930pHo;
import X.C1525570ph2;
import X.C1526580pif;
import X.C1527310pjq;
import X.C1528520pln;
import X.C595810NIi;
import X.C617210O2q;
import X.C617220O2r;
import X.C789580UrR;
import X.InterfaceC1526590pig;
import X.InterfaceC895170YxM;
import Y.ACallableS29S1200000_31;
import Y.ACallableS3S1400000_31;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Looper;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.scene.core.UrlUsageTracker;
import com.bytedance.android.monitorV2.lynx.LynxViewMonitor;
import com.bytedance.android.monitorV2.lynx.jsb.LynxViewProvider;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Npth;
import com.bytedance.forest.chain.fetchers.GeckoFetcher;
import com.bytedance.forest.model.Scene;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.BulletEnv;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.forest.ForestLoader;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoader;
import com.bytedance.ies.bullet.kit.resourceloader.config.TaskContext;
import com.bytedance.ies.bullet.secure.SccConfig;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.ies.bullet.service.base.IEventHandler;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.ILoadUriListener;
import com.bytedance.ies.bullet.service.base.ITestService;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.bullet.service.base.api.IServiceToken;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.bullet.service.base.lynx.ILynxKitViewService;
import com.bytedance.ies.bullet.service.base.resourceloader.config.CustomLoaderConfig;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import com.bytedance.ies.bullet.service.base.utils.ExtKt;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.LynxGetDataCallback;
import com.lynx.tasm.LynxLoadMeta;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.TemplateData;
import com.lynx.tasm.navigator.LynxHolder;
import com.lynx.tasm.navigator.LynxNavigator;
import com.lynx.tasm.navigator.LynxRoute;
import com.lynx.tasm.navigator.LynxViewCreationListener;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS109S0400000_31;
import kotlin.jvm.internal.ALambdaS14S1210000_31;
import kotlin.jvm.internal.ALambdaS504S0200000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class LynxKitView implements ILynxKitViewService, LynxHolder {
    public IServiceToken a;
    public final LynxKitService b;
    public final String c;
    public KitType d;
    public InterfaceC895170YxM e;
    public final LynxViewProvider f;
    public AbstractC1526910pjC g;
    public final IEventHandler h;
    public LynxView i;
    public String j;
    public C1526580pif k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public byte[] f7575m;
    public boolean n;
    public ResourceInfo o;

    @Override // com.lynx.tasm.navigator.LynxHolder
    public final void dismissLynxView(LynxView lynxView) {
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitViewService
    public final AbstractC1523490pdg getKitViewCallback() {
        return null;
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitViewService
    public final void reloadCurrentUrl() {
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitViewService
    public final void setKitViewCallback(AbstractC1523490pdg abstractC1523490pdg) {
    }

    @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxKitViewService
    public final void setPreCreate(boolean z) {
    }

    @Override // com.lynx.tasm.navigator.LynxHolder
    public final void showLynxView(LynxView lynxView, String str) {
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitViewService
    public final void triggerBlankDetect() {
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitViewService
    public final IServiceToken getContext() {
        return this.a;
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitViewService
    public final InterfaceC895170YxM getContextProviderFactory() {
        return this.e;
    }

    public final AbstractC1526910pjC getDelegate() {
        return this.g;
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitViewService
    public final KitType getKitType() {
        return this.d;
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitViewService
    public final SccConfig.SccLevel getSccLevel() {
        return SccConfig.SccLevel.SAFE;
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitViewService
    public final String getSessionId() {
        return this.j;
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitViewService
    public LynxView realView() {
        return this.i;
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitViewService
    public final boolean ensureViewCreated() {
        LIZ(this.g.provideLynxInitParams());
        return true;
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitViewService
    public final String getSdkVersion() {
        String lynxVersion = LynxEnv.inst().getLynxVersion();
        Intrinsics.checkNotNullExpressionValue(lynxVersion, "inst().lynxVersion");
        return lynxVersion;
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitViewService
    public final String getViewTag() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Lynx View(");
        sb.append(LynxEnv.inst().getLynxVersion());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitViewService
    public final void onHide() {
        LynxView lynxView = this.i;
        if (lynxView != null) {
            lynxView.sendGlobalEvent("viewDisappeared", new JavaOnlyArray());
            lynxView.onEnterBackground();
        }
        BulletLogger.INSTANCE.printCoreLog(this.j, "kitView status:on hide", "XLynxKit", LogLevel.I);
    }

    @Override // com.lynx.tasm.navigator.LynxHolder
    public final void quit() {
        Context context = this.a.getServiceContext().getContext();
        if (context != null && (context instanceof Activity) && !((Activity) context).isFinishing()) {
            ((Activity) context).finish();
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxKitViewService
    public final void reloadTemplate() {
        LynxView lynxView = this.i;
        if (lynxView != null) {
            TemplateData templateDataProvideTemplateData = this.g.provideTemplateData();
            if (templateDataProvideTemplateData != null) {
                templateDataProvideTemplateData.put("bullet_update_type", 0);
            } else {
                templateDataProvideTemplateData = null;
            }
            lynxView.reloadTemplate(templateDataProvideTemplateData);
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxKitViewService
    public final void resetData() {
        LynxView lynxView = this.i;
        if (lynxView != null) {
            TemplateData templateDataProvideTemplateData = this.g.provideTemplateData();
            if (templateDataProvideTemplateData != null) {
                templateDataProvideTemplateData.put("bullet_update_type", 0);
            } else {
                templateDataProvideTemplateData = null;
            }
            lynxView.resetData(templateDataProvideTemplateData);
        }
    }

    public final String LIZIZ() {
        C1525570ph2 c1525570ph2;
        String str;
        String str2 = this.j;
        if (IConditionCallKt.enablePreloadBeforeLoad() && Intrinsics.areEqual(this.b.getBid(), "webcast") && (c1525570ph2 = (C1525570ph2) C1509930pHo.LIZ(str2).provideInstance(C1525570ph2.class)) != null && (str = c1525570ph2.LIZ) != null) {
            return str;
        }
        return str2;
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitViewService
    public final boolean onBackPressed() {
        try {
            if (this.g.onBackPressed()) {
                return true;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.ly.lyn2", "obacpre6", "java/lang/Exception", ProfileManager.VERSION);
            BulletLogger.INSTANCE.printReject(e, "onBackPressed", "XLynxKit");
        }
        return LynxNavigator.inst().onBackPressed(this);
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitViewService
    public final void onShow() throws JSONException {
        LynxView lynxView = this.i;
        if (lynxView != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("isViewFirstAppeared", this.n);
            sendEvent("viewAppeared", jSONObject);
            lynxView.onEnterForeground();
            this.n = false;
        }
        BulletLogger.INSTANCE.printCoreLog(this.j, "kitView status:on show", "XLynxKit", LogLevel.I);
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitViewService
    public final void reload() {
        if (BulletEnv.Companion.getInstance().LIZ) {
            BulletLogger.INSTANCE.printCoreLog(this.j, "reset data", "XLynxKit", LogLevel.I);
        } else {
            BulletLogger.INSTANCE.printCoreReject(this.j, "reset data", "XLynxKit", new Throwable(), LogLevel.W);
        }
        TemplateData templateDataProvideTemplateData = this.g.provideTemplateData();
        if (templateDataProvideTemplateData != null) {
            LynxView lynxView = this.i;
            if (lynxView != null) {
                lynxView.updateData(templateDataProvideTemplateData);
                return;
            }
            return;
        }
        updateData(this.g.getGlobalProps());
        byte[] bArr = this.f7575m;
        if (bArr != null) {
            Intrinsics.checkNotNull(bArr);
            load(bArr, this.l);
        } else {
            if (this.l.length() <= 0) {
                return;
            }
            IKitViewService.DefaultImpls.load$default(this, this.l, null, 2, null);
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxKitViewService
    public final void reloadTemplateWithGlobalProps() {
        LynxView lynxView = this.i;
        if (lynxView != null) {
            TemplateData templateDataProvideTemplateData = this.g.provideTemplateData();
            if (templateDataProvideTemplateData != null) {
                templateDataProvideTemplateData.put("bullet_update_type", 0);
            } else {
                templateDataProvideTemplateData = null;
            }
            lynxView.reloadTemplate(templateDataProvideTemplateData, TemplateData.fromMap(this.g.getGlobalProps()));
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitViewService
    public final void setContextProviderFactory(InterfaceC895170YxM interfaceC895170YxM) {
        this.e = interfaceC895170YxM;
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitViewService
    public final void setContext(IServiceToken iServiceToken) {
        Intrinsics.checkNotNullParameter(iServiceToken, "<set-?>");
        this.a = iServiceToken;
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitViewService
    public final void setKitType(KitType kitType) {
        Intrinsics.checkNotNullParameter(kitType, "<set-?>");
        this.d = kitType;
    }

    @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxKitViewService
    public final void registerSecureService(AbstractC1526600pih service) {
        Intrinsics.checkNotNullParameter(service, "service");
        this.g.registerSecureService(service);
    }

    @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxKitViewService, com.bytedance.ies.bullet.service.base.IKitViewService
    public final boolean ensureViewCreated(String schemaUrl) {
        Intrinsics.checkNotNullParameter(schemaUrl, "schemaUrl");
        String str = this.c;
        if (str != null) {
            this.g.parseSchema(schemaUrl, str);
            LIZ(this.g.provideLynxInitParams());
            return true;
        }
        return false;
    }

    @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxKitViewService
    public final void reloadTemplateWithGlobalProps(Map<String, ? extends Object> globalProps) {
        Intrinsics.checkNotNullParameter(globalProps, "globalProps");
        Map<String, Object> globalProps2 = this.g.getGlobalProps();
        globalProps2.putAll(globalProps);
        LynxView lynxView = this.i;
        if (lynxView != null) {
            TemplateData templateDataProvideTemplateData = this.g.provideTemplateData();
            if (templateDataProvideTemplateData != null) {
                templateDataProvideTemplateData.put("bullet_update_type", 0);
            } else {
                templateDataProvideTemplateData = null;
            }
            lynxView.reloadTemplate(templateDataProvideTemplateData, TemplateData.fromMap(globalProps2));
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitViewService
    public final void updateData(Map<String, ? extends Object> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        LynxView lynxView = this.i;
        if (lynxView != null) {
            TemplateData templateDataFromMap = TemplateData.fromMap(data);
            templateDataFromMap.put("bullet_update_type", 1);
            lynxView.updateData(templateDataFromMap);
        }
        BulletLogger.INSTANCE.printCoreLog(this.j, "update data", "XLynxKit", LogLevel.I);
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitViewService
    public final void updateGlobalProps(Map<String, ? extends Object> globalprops) {
        Intrinsics.checkNotNullParameter(globalprops, "globalprops");
        Map<String, Object> globalProps = this.g.getGlobalProps();
        globalProps.put("bullet_update_type", 1);
        globalProps.putAll(globalprops);
        LynxView lynxView = this.i;
        if (lynxView != null) {
            TemplateData templateDataFromMap = TemplateData.fromMap(globalProps);
            templateDataFromMap.put("bullet_update_type", 1);
            lynxView.updateGlobalProps(templateDataFromMap);
        }
        BulletLogger.INSTANCE.printCoreLog(this.j, "update updateGlobalProps", "XLynxKit", LogLevel.I);
    }

    public final void LJIIIZ(final Function0<Unit> function0) {
        SchemaModelUnion schemaModelUnion;
        ISchemaData iSchemaData;
        Boolean value;
        BulletContext context = this.g.getContext();
        if (context != null && (schemaModelUnion = context.getSchemaModelUnion()) != null && (iSchemaData = schemaModelUnion.LIZ) != null && (value = new BooleanParam(iSchemaData, "force_lifecycle_on_ui", Boolean.FALSE).getValue()) != null && value.booleanValue() && !Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            Task.call(new Callable() { // from class: X.01lY
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    function0.invoke();
                    return Unit.INSTANCE;
                }
            }, Task.UI_THREAD_EXECUTOR);
        } else {
            function0.invoke();
        }
    }

    public final void LJIIJ(String str) {
        String str2;
        List listSplit$default;
        try {
            HashMap map = new HashMap();
            if (str == null || (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"?"}, false, 0, 6, (Object) null)) == null || (str2 = (String) listSplit$default.get(0)) == null) {
                str2 = "";
            }
            map.put("last_lynx_url", str2);
            String lynxVersion = LynxEnv.inst().getLynxVersion();
            Intrinsics.checkNotNullExpressionValue(lynxVersion, "inst().lynxVersion");
            map.put("lynx_sdk_version", lynxVersion);
            Npth.addTags(map);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.bul.ly.lyn2", "senplasur", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitViewService
    public final void destroy(boolean z) {
        C1526580pif c1526580pif;
        String str;
        C1526580pif c1526580pif2;
        String str2;
        this.g.release(this);
        if (this.k != null && Intrinsics.areEqual((Object) null, Boolean.TRUE) && (c1526580pif2 = this.k) != null && (str2 = c1526580pif2.LIZLLL) != null) {
            C595810NIi.LJFF(str2);
        }
        if (!IConditionCallKt.enableFixedLynxGroup() && (c1526580pif = this.k) != null && (str = c1526580pif.LJ) != null) {
            C595810NIi.LJFF(str);
        }
        ForestLoader.INSTANCE.release(LIZIZ());
        LynxView lynxView = this.i;
        if (lynxView != null) {
            lynxView.setAsyncImageInterceptor(null);
        }
        LynxView lynxView2 = this.i;
        if (lynxView2 != null) {
            lynxView2.destroy();
        }
        BulletLogger.INSTANCE.printCoreLog(this.j, "kitView status:destroy", "XLynxKit", LogLevel.I);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0157 A[PHI: r5
      0x0157: PHI (r5v13 com.lynx.tasm.ThreadStrategyForRendering) = 
      (r5v12 com.lynx.tasm.ThreadStrategyForRendering)
      (r5v11 com.lynx.tasm.ThreadStrategyForRendering)
      (r5v10 com.lynx.tasm.ThreadStrategyForRendering)
     binds: [B:94:0x0174, B:89:0x0165, B:84:0x0155] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x017d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(X.C1526580pif r14) {
        /*
            Method dump skipped, instructions count: 1178
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.bullet.lynx.LynxKitView.LIZ(X.0pif):void");
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitViewService
    public void sendEvent(String eventName, Object obj) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        sendEvent(eventName, obj, true);
    }

    @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxKitViewService
    public final void listenPreserveDataChanged(final Function1<Object, Unit> callback, boolean z) {
        Map<String, Object> pageDataByKey;
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (z) {
            LynxView lynxView = this.i;
            if (lynxView != null && (pageDataByKey = lynxView.getPageDataByKey(new String[]{"preserve_data"})) != null) {
                callback.invoke(pageDataByKey);
                return;
            } else {
                BulletLogger.INSTANCE.printLog("getPageDataByKey Failed", LogLevel.E, "PreserveData");
                return;
            }
        }
        LynxView lynxView2 = this.i;
        if (lynxView2 == null) {
            return;
        }
        lynxView2.getCurrentData(new LynxGetDataCallback() { // from class: X.08Hb
            @Override // com.lynx.tasm.LynxGetDataCallback
            public final void onSuccess(JavaOnlyMap javaOnlyMap) {
                if ((javaOnlyMap instanceof HashMap) && javaOnlyMap != null) {
                    callback.invoke(javaOnlyMap);
                }
            }

            @Override // com.lynx.tasm.LynxGetDataCallback
            public final void onFail(String str) {
                BulletLogger bulletLogger = BulletLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getCurrentData Failed ");
                sb.append(str);
                bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.E, "PreserveData");
            }
        });
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitViewService
    public final void load(final String url, final ILoadUriListener iLoadUriListener) throws Throwable {
        Intrinsics.checkNotNullParameter(url, "url");
        loadUri(url, new IBulletLifeCycle.Base() { // from class: X.0phL
            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadFail(Uri uri, Throwable e) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(e, "e");
                ILoadUriListener iLoadUriListener2 = iLoadUriListener;
                if (iLoadUriListener2 != null) {
                    iLoadUriListener2.onLoadFailed(url, this, e);
                }
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                ILoadUriListener iLoadUriListener2 = iLoadUriListener;
                if (iLoadUriListener2 != null) {
                    iLoadUriListener2.onLoadSuccess(url, this);
                }
            }
        }, "");
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        String str = this.j;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load with url: ");
        sb.append(url);
        bulletLogger.printCoreLog(str, StringBuilderCache.release(sb), "XLynxKit", LogLevel.I);
    }

    public LynxKitView(IServiceToken context, LynxKitService kitService) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(kitService, "kitService");
        this.a = context;
        this.b = kitService;
        this.d = KitType.LYNX;
        this.f = new LynxViewProvider(0);
        AbstractC1526910pjC abstractC1526910pjCProvideDelegate = kitService.provideDelegate(kitService, context);
        abstractC1526910pjCProvideDelegate.bindKitView(this);
        this.g = abstractC1526910pjCProvideDelegate;
        this.h = abstractC1526910pjCProvideDelegate.createEventHandler();
        this.j = "";
        this.l = "";
        this.n = true;
    }

    public final void LJFF(String str, byte[] bArr) {
        C1526580pif c1526580pif = this.k;
        if (c1526580pif != null && !c1526580pif.LJIIZILJ) {
            if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
                Task.callInBackground(new ACallableS29S1200000_31(this, str, bArr, 7));
                return;
            } else {
                load(bArr, str);
                return;
            }
        }
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            load(bArr, str);
        } else {
            Task.call(new ACallableS29S1200000_31(this, str, bArr, 8), Task.UI_THREAD_EXECUTOR);
        }
    }

    public final void LJI(String str, TemplateBundle templateBundle) {
        C1526580pif c1526580pif = this.k;
        if (c1526580pif != null && !c1526580pif.LJIILLIIL) {
            if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
                Task.callInBackground(new ACallableS29S1200000_31(this, str, templateBundle, 4));
                return;
            } else {
                LIZLLL(str, templateBundle);
                return;
            }
        }
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            LIZLLL(str, templateBundle);
        } else {
            Task.call(new ACallableS29S1200000_31(this, str, templateBundle, 5), Task.UI_THREAD_EXECUTOR);
        }
    }

    @Override // com.lynx.tasm.navigator.LynxHolder
    public final void createLynxView(LynxRoute lynxRoute, final LynxViewCreationListener lynxViewCreationListener) throws Throwable {
        InterfaceC1526590pig interfaceC1526590pig;
        try {
            C1526580pif c1526580pif = this.k;
            if (c1526580pif != null && (interfaceC1526590pig = c1526580pif.LJIJI) != null) {
                Intrinsics.checkNotNull(lynxRoute);
                String templateUrl = lynxRoute.getTemplateUrl();
                Intrinsics.checkNotNullExpressionValue(templateUrl, "route!!.templateUrl");
                C1526580pif c1526580pifLIZ = interfaceC1526590pig.LIZ(templateUrl);
                if (c1526580pifLIZ != null) {
                    Intrinsics.checkNotNull(lynxRoute);
                    c1526580pifLIZ.LJIL = C617210O2q.LIZ(lynxRoute.getParam());
                    LIZ(c1526580pifLIZ);
                    String templateUrl2 = lynxRoute.getTemplateUrl();
                    Intrinsics.checkNotNullExpressionValue(templateUrl2, "route!!.templateUrl");
                    LJ(templateUrl2, false, c1526580pifLIZ.LJJIIJZLJL, null, new IBulletLifeCycle.Base() { // from class: X.0pjr
                        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                        public final void onLoadFail(Uri uri, Throwable e) {
                            Intrinsics.checkNotNullParameter(uri, "uri");
                            Intrinsics.checkNotNullParameter(e, "e");
                            LynxViewCreationListener lynxViewCreationListener2 = lynxViewCreationListener;
                            if (lynxViewCreationListener2 != null) {
                                lynxViewCreationListener2.onFailed();
                            }
                        }

                        @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                        public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
                            Intrinsics.checkNotNullParameter(uri, "uri");
                            LynxViewCreationListener lynxViewCreationListener2 = lynxViewCreationListener;
                            if (lynxViewCreationListener2 != null) {
                                LynxView lynxView = this.i;
                                Intrinsics.checkNotNull(lynxView);
                                lynxViewCreationListener2.onReady(lynxView);
                            }
                        }
                    });
                    return;
                }
            }
            if (lynxViewCreationListener != null) {
                lynxViewCreationListener.onFailed();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.ly.lyn2", "clyv", "java/lang/Exception", ProfileManager.VERSION);
            if (lynxViewCreationListener != null) {
                lynxViewCreationListener.onFailed();
            }
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxKitViewService
    public final void updateScreenMetrics(int i, int i2) {
        if (i > 0 && i2 > 0) {
            C1526580pif c1526580pif = this.k;
            if (c1526580pif != null) {
                float f = c1526580pif.LJJIFFI;
                i = (int) (i * f);
                i2 = (int) (i2 * f);
            }
            LynxView lynxView = this.i;
            if (lynxView != null) {
                lynxView.updateScreenMetrics(i, i2);
            }
            LynxView lynxView2 = this.i;
            if (lynxView2 != null) {
                lynxView2.requestLayout();
            }
            BulletLogger bulletLogger = BulletLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateScreenMetrics w:");
            sb.append(i);
            sb.append(" h:");
            sb.append(i2);
            sb.append(" view:");
            sb.append(this.i);
            bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "XLynxKit");
        }
    }

    public final TaskConfig LIZJ(String str, boolean z) {
        TaskConfig taskConfig;
        C1527310pjq c1527310pjqProvideRenderCallback = this.g.provideRenderCallback();
        Uri resourceUri = Uri.parse(str);
        if (!z) {
            taskConfig = new TaskConfig("");
            taskConfig.setBid(this.b.getBid());
            taskConfig.setResTag("template");
            taskConfig.setTaskContext(TaskContext.Companion.from(this.a.getAllDependency()));
            try {
                Intrinsics.checkNotNullExpressionValue(resourceUri, "resourceUri");
                String cdn = ExtKt.getCDN(resourceUri, this.b.getBid());
                if (cdn != null) {
                    taskConfig.setCdnUrl(cdn);
                }
                String queryParameter = resourceUri.getQueryParameter("channel");
                if (queryParameter != null) {
                    taskConfig.setChannel(queryParameter);
                }
                String queryParameter2 = resourceUri.getQueryParameter("bundle");
                if (queryParameter2 != null) {
                    taskConfig.setBundle(queryParameter2);
                }
                taskConfig.setDynamic(1);
                String queryParameter3 = resourceUri.getQueryParameter("dynamic");
                if (queryParameter3 != null) {
                    taskConfig.setDynamic(Integer.valueOf(Integer.parseInt(queryParameter3)));
                    return taskConfig;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.bul.ly.lyn2", "gtacon", "java/lang/Throwable", ProfileManager.VERSION);
                BulletLogger.INSTANCE.printReject(th, "lynxkit.load parse url error", "XLynxKit");
                return taskConfig;
            }
        } else if (c1527310pjqProvideRenderCallback == null || (taskConfig = c1527310pjqProvideRenderCallback.provideTaskConfig()) == null) {
            taskConfig = new TaskConfig("");
            taskConfig.setBid(this.b.getBid());
            taskConfig.setResTag("template");
            taskConfig.setTaskContext(TaskContext.Companion.from(this.a.getAllDependency()));
            try {
                Uri uri = Uri.parse(str);
                Intrinsics.checkNotNullExpressionValue(uri, "uri");
                String cdn2 = ExtKt.getCDN(uri, this.b.getBid());
                if (cdn2 != null) {
                    taskConfig.setCdnUrl(cdn2);
                }
                String queryParameter4 = uri.getQueryParameter("channel");
                if (queryParameter4 != null) {
                    taskConfig.setChannel(queryParameter4);
                }
                String queryParameter5 = uri.getQueryParameter("bundle");
                if (queryParameter5 != null) {
                    taskConfig.setBundle(queryParameter5);
                }
                taskConfig.setDynamic(1);
                String queryParameter6 = uri.getQueryParameter("dynamic");
                if (queryParameter6 != null) {
                    taskConfig.setDynamic(Integer.valueOf(Integer.parseInt(queryParameter6)));
                    return taskConfig;
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.ie.bul.ly.lyn2", "gtacon", "java/lang/Throwable", ProfileManager.VERSION);
                BulletLogger.INSTANCE.printReject(th2, "lynxkit.load parse url error", "XLynxKit");
            }
        }
        return taskConfig;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(java.lang.String r6, com.lynx.tasm.TemplateBundle r7) {
        /*
            r5 = this;
            boolean r0 = com.bytedance.ies.bullet.service.base.IConditionCallKt.fixLynxUrlOfHdt()     // Catch: java.lang.Throwable -> L91
            if (r0 == 0) goto L1b
            android.net.Uri r1 = android.net.Uri.parse(r6)     // Catch: java.lang.Throwable -> L91
            java.lang.String r0 = "parse(url)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Throwable -> L91
            com.bytedance.ies.bullet.lynx.LynxKitService r0 = r5.b     // Catch: java.lang.Throwable -> L91
            java.lang.String r0 = r0.getBid()     // Catch: java.lang.Throwable -> L91
            java.lang.String r3 = com.bytedance.ies.bullet.service.base.utils.ExtKt.getCDN(r1, r0)     // Catch: java.lang.Throwable -> L91
            if (r3 != 0) goto L1c
        L1b:
            r3 = r6
        L1c:
            r5.l = r3     // Catch: java.lang.Throwable -> L91
            r5.LJIIJ(r6)     // Catch: java.lang.Throwable -> L91
            X.0pif r1 = r5.k     // Catch: java.lang.Throwable -> L91
            r2 = 0
            if (r1 == 0) goto L3d
            X.0O2r r0 = r1.LJIL     // Catch: java.lang.Throwable -> L91
            if (r0 == 0) goto L2e
            com.lynx.tasm.TemplateData r2 = r0.LIZ     // Catch: java.lang.Throwable -> L91
            if (r2 != 0) goto L30
        L2e:
            com.lynx.tasm.TemplateData r2 = r1.LJIILIIL     // Catch: java.lang.Throwable -> L91
        L30:
            com.lynx.tasm.LynxLoadMeta$Builder r0 = r1.LJJIII     // Catch: java.lang.Throwable -> L91
            if (r0 == 0) goto L3d
            r0.setInitialData(r2)     // Catch: java.lang.Throwable -> L91
            r0.setUrl(r3)     // Catch: java.lang.Throwable -> L91
            r0.setTemplateBundle(r7)     // Catch: java.lang.Throwable -> L91
        L3d:
            X.0pjC r0 = r5.g     // Catch: java.lang.Throwable -> L91
            X.0pjq r0 = r0.provideRenderCallback()     // Catch: java.lang.Throwable -> L91
            if (r0 == 0) goto L48
            r0.beforeRender()     // Catch: java.lang.Throwable -> L91
        L48:
            X.0pjC r0 = r5.g     // Catch: java.lang.Throwable -> L91
            java.util.Map r1 = r0.getGlobalProps()     // Catch: java.lang.Throwable -> L91
            com.lynx.tasm.LynxView r0 = r5.i     // Catch: java.lang.Throwable -> L91
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)     // Catch: java.lang.Throwable -> L91
            r0.updateGlobalProps(r1)     // Catch: java.lang.Throwable -> L91
            X.0pif r1 = r5.k     // Catch: java.lang.Throwable -> L91
            if (r1 == 0) goto L70
            com.lynx.tasm.LynxLoadMeta$Builder r0 = r1.LJJIII     // Catch: java.lang.Throwable -> L91
            if (r0 == 0) goto L70
            if (r1 == 0) goto L78
            com.lynx.tasm.LynxLoadMeta$Builder r0 = r1.LJJIII     // Catch: java.lang.Throwable -> L91
            if (r0 == 0) goto L78
            com.lynx.tasm.LynxView r1 = r5.i     // Catch: java.lang.Throwable -> L91
            if (r1 == 0) goto L78
            com.lynx.tasm.LynxLoadMeta r0 = r0.build()     // Catch: java.lang.Throwable -> L91
            r1.loadTemplate(r0)     // Catch: java.lang.Throwable -> L91
            goto L78
        L70:
            com.lynx.tasm.LynxView r0 = r5.i     // Catch: java.lang.Throwable -> L91
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)     // Catch: java.lang.Throwable -> L91
            r0.renderTemplateBundle(r7, r2, r3)     // Catch: java.lang.Throwable -> L91
        L78:
            X.0pjC r0 = r5.g     // Catch: java.lang.Throwable -> L91
            X.0pjq r0 = r0.provideRenderCallback()     // Catch: java.lang.Throwable -> L91
            if (r0 == 0) goto L83
            r0.afterRender()     // Catch: java.lang.Throwable -> L91
        L83:
            com.bytedance.ies.bullet.service.base.BulletLogger r4 = com.bytedance.ies.bullet.service.base.BulletLogger.INSTANCE     // Catch: java.lang.Throwable -> L91
            java.lang.String r3 = r5.j     // Catch: java.lang.Throwable -> L91
            java.lang.String r2 = "load with templateBundle"
            java.lang.String r1 = "XLynxKit"
            com.bytedance.ies.bullet.service.base.api.LogLevel r0 = com.bytedance.ies.bullet.service.base.api.LogLevel.I     // Catch: java.lang.Throwable -> L91
            r4.printCoreLog(r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L91
            return
        L91:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.ie.bul.ly.lyn2"
            java.lang.String r0 = "lo"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.bytedance.ies.bullet.service.base.BulletLogger r2 = com.bytedance.ies.bullet.service.base.BulletLogger.INSTANCE
            java.lang.String r1 = "load with templateBundle"
            java.lang.String r0 = "XLynxKit"
            r2.printReject(r4, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.bullet.lynx.LynxKitView.LIZLLL(java.lang.String, com.lynx.tasm.TemplateBundle):void");
    }

    @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxKitViewService
    public final void load(byte[] templateArray, String str) {
        LynxLoadMeta.Builder builder;
        LynxView lynxView;
        Intrinsics.checkNotNullParameter(templateArray, "templateArray");
        if (str != null) {
            this.l = str;
        }
        this.f7575m = templateArray;
        Map<String, Object> globalProps = this.g.getGlobalProps();
        LynxView lynxView2 = this.i;
        if (lynxView2 != null) {
            lynxView2.updateGlobalProps(globalProps);
        }
        if (str != null && this.i != null) {
            UrlUsageTracker.LJ(C789580UrR.LIZ(), str, Integer.valueOf(templateArray.length));
        }
        C1526580pif c1526580pif = this.k;
        TemplateData templateData = null;
        if (c1526580pif != null) {
            C617220O2r c617220O2r = c1526580pif.LJIL;
            if (c617220O2r == null || (templateData = c617220O2r.LIZ) == null) {
                templateData = c1526580pif.LJIILIIL;
            }
            LynxLoadMeta.Builder builder2 = c1526580pif.LJJIII;
            if (builder2 != null) {
                builder2.setBinaryData(templateArray);
                builder2.setInitialData(templateData);
                builder2.setUrl(str);
            }
        }
        C1527310pjq c1527310pjqProvideRenderCallback = this.g.provideRenderCallback();
        if (c1527310pjqProvideRenderCallback != null) {
            c1527310pjqProvideRenderCallback.beforeRender();
        }
        C1526580pif c1526580pif2 = this.k;
        if (c1526580pif2 != null && c1526580pif2.LJJIII != null) {
            if (c1526580pif2 != null && (builder = c1526580pif2.LJJIII) != null && (lynxView = this.i) != null) {
                lynxView.loadTemplate(builder.build());
            }
        } else {
            LynxView lynxView3 = this.i;
            if (lynxView3 != null) {
                lynxView3.renderTemplateWithBaseUrl(templateArray, templateData, str);
            }
        }
        C1527310pjq c1527310pjqProvideRenderCallback2 = this.g.provideRenderCallback();
        if (c1527310pjqProvideRenderCallback2 != null) {
            c1527310pjqProvideRenderCallback2.afterRender();
        }
        BulletLogger.INSTANCE.printCoreLog(this.j, "load with template array", "XLynxKit", LogLevel.I);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LynxKitView(IServiceToken context, LynxKitService kitService, String sessionId) {
        this(context, kitService);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(kitService, "kitService");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.c = sessionId;
        AbstractC1526910pjC abstractC1526910pjCProvideDelegate = kitService.provideDelegate(kitService, context, sessionId);
        abstractC1526910pjCProvideDelegate.bindKitView(this);
        this.g = abstractC1526910pjCProvideDelegate;
        this.h = abstractC1526910pjCProvideDelegate.createEventHandler();
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitViewService
    public final void renderSSR(byte[] template, String baseUrl, Map<String, ? extends Object> data) {
        Intrinsics.checkNotNullParameter(template, "template");
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        Intrinsics.checkNotNullParameter(data, "data");
        this.l = baseUrl;
        C1527310pjq c1527310pjqProvideRenderCallback = this.g.provideRenderCallback();
        if (c1527310pjqProvideRenderCallback != null) {
            c1527310pjqProvideRenderCallback.beforeRender();
        }
        LynxView lynxView = this.i;
        if (lynxView != null) {
            lynxView.renderSSR(template, baseUrl, data);
        }
        C1527310pjq c1527310pjqProvideRenderCallback2 = this.g.provideRenderCallback();
        if (c1527310pjqProvideRenderCallback2 != null) {
            c1527310pjqProvideRenderCallback2.afterRender();
        }
        BulletLogger.INSTANCE.printCoreLog(this.j, "load with template array", "XLynxKit", LogLevel.I);
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitViewService
    public final void renderSSRHydrate(byte[] templateArray, String baseUrl, Map<String, ? extends Object> data) {
        Intrinsics.checkNotNullParameter(templateArray, "templateArray");
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        Intrinsics.checkNotNullParameter(data, "data");
        this.l = baseUrl;
        Map<String, Object> globalProps = this.g.getGlobalProps();
        LynxView lynxView = this.i;
        if (lynxView != null) {
            lynxView.updateGlobalProps(globalProps);
        }
        LynxView lynxView2 = this.i;
        if (lynxView2 != null) {
            lynxView2.ssrHydrate(templateArray, baseUrl, data);
        }
        BulletLogger.INSTANCE.printCoreLog(this.j, "load with template array", "XLynxKit", LogLevel.I);
    }

    @Override // com.bytedance.ies.bullet.service.base.IKitViewService
    public final void sendEvent(String eventName, Object obj, boolean z) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (BulletEnv.Companion.getInstance().LIZ) {
            try {
                BulletLogger bulletLogger = BulletLogger.INSTANCE;
                String str = this.j;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("send event: ");
                sb.append(eventName);
                sb.append(" with params: ");
                sb.append(new Gson().toJson(obj));
                bulletLogger.printCoreLog(str, StringBuilderCache.release(sb), "XLynxKit", LogLevel.I);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.bul.ly.lyn2", "sene", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        } else {
            BulletLogger.INSTANCE.printCoreLog(this.j, "send even", "XLynxKit", LogLevel.I);
        }
        IEventHandler iEventHandler = this.h;
        if (iEventHandler != null && z) {
            Intrinsics.checkNotNull(iEventHandler);
            iEventHandler.sendEvent(eventName, obj, this.i);
            return;
        }
        if (obj == null) {
            LynxView lynxView = this.i;
            if (lynxView == null) {
                return;
            }
            lynxView.sendGlobalEvent(eventName, JavaOnlyArray.from(new ArrayList()));
            return;
        }
        if (obj instanceof List) {
            LynxView lynxView2 = this.i;
            if (lynxView2 == null) {
                return;
            }
            List arrayList = (List) obj;
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            lynxView2.sendGlobalEvent(eventName, JavaOnlyArray.from(arrayList));
            return;
        }
        LynxView lynxView3 = this.i;
        if (lynxView3 == null) {
            return;
        }
        lynxView3.sendGlobalEvent(eventName, JavaOnlyArray.of(obj));
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x01ce A[PHI: r2
      0x01ce: PHI (r2v5 com.lynx.tasm.TemplateBundle) = (r2v7 com.lynx.tasm.TemplateBundle), (r2v10 com.lynx.tasm.TemplateBundle) binds: [B:54:0x015b, B:52:0x0152] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(final android.net.Uri r17, final java.lang.String r18, final com.bytedance.ies.bullet.core.IBulletLifeCycle r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 473
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.bullet.lynx.LynxKitView.LJII(android.net.Uri, java.lang.String, com.bytedance.ies.bullet.core.IBulletLifeCycle):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxKitViewService, X.InterfaceC1526460piT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void loadUri(java.lang.String r25, com.bytedance.ies.bullet.core.IBulletLifeCycle r26, java.lang.String r27) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.bullet.lynx.LynxKitView.loadUri(java.lang.String, com.bytedance.ies.bullet.core.IBulletLifeCycle, java.lang.String):void");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(24:0|2|(1:4)(1:67)|5|(1:7)(2:64|(1:66))|8|(1:10)|11|(1:63)(1:15)|16|(8:18|(0)|20|(5:45|(0)|30|(1:34)|(4:36|(1:40)|41|(2:43|44)(2:68|69))(2:70|(2:72|73)(2:74|75)))(1:28)|29|30|(2:32|34)|(0)(0))(1:48)|76|49|52|(1:54)|55|(1:57)|58|(2:61|62)|20|(4:22|24|45|(1:29))(0)|30|(0)|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00ad, code lost:
    
        r9 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00ae, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r9, "c.b.ie.bul.ly.lyn2", "reatemd", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        r2 = kotlin.ResultKt.createFailure(r9);
        kotlin.Result.m1866constructorimpl(r2);
        r2 = r2;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x010f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(java.lang.String r11, com.bytedance.ies.bullet.service.base.ResourceInfo r12, com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig r13, com.bytedance.ies.bullet.core.IBulletLifeCycle r14) {
        /*
            Method dump skipped, instructions count: 291
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.bullet.lynx.LynxKitView.LJIIIIZZ(java.lang.String, com.bytedance.ies.bullet.service.base.ResourceInfo, com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig, com.bytedance.ies.bullet.core.IBulletLifeCycle):void");
    }

    public final void LJ(final String str, boolean z, final boolean z2, TaskConfig taskConfig, final IBulletLifeCycle iBulletLifeCycle) throws Throwable {
        String str2;
        TaskConfig taskConfigLIZJ = taskConfig;
        C1527310pjq c1527310pjqProvideRenderCallback = this.g.provideRenderCallback();
        if (c1527310pjqProvideRenderCallback != null) {
            c1527310pjqProvideRenderCallback.beforeLoadTemplate();
        }
        Uri uri = Uri.parse(str);
        if (c1527310pjqProvideRenderCallback != null) {
            c1527310pjqProvideRenderCallback.beforeLoadTemplateWithUrl(str);
        }
        if (taskConfigLIZJ == null) {
            taskConfigLIZJ = LIZJ(str, z);
        }
        final TaskConfig taskConfig2 = taskConfigLIZJ;
        Function2<ResourceInfo, Boolean, Unit> function2 = new Function2<ResourceInfo, Boolean, Unit>() { // from class: com.bytedance.ies.bullet.lynx.LynxKitView$loadResource$onSuccess$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(ResourceInfo resourceInfo, Boolean bool) {
                String str3;
                ResourceInfo it = resourceInfo;
                boolean zBooleanValue = bool.booleanValue();
                Intrinsics.checkNotNullParameter(it, "it");
                LynxKitView lynxKitView = this.this$0;
                lynxKitView.o = it;
                ITestService iTestService = (ITestService) lynxKitView.b.getService(ITestService.class);
                if (iTestService != null) {
                    C0UW2 c0uw2 = new C0UW2("TemplateResourceLoadResult");
                    ((ConcurrentHashMap) c0uw2.LIZ).put("result", "success");
                    ((ConcurrentHashMap) c0uw2.LIZ).put("resInfo", it);
                    iTestService.onEvent(c0uw2);
                }
                if (this.this$0.j.length() > 0) {
                    LynxView lynxView = this.this$0.i;
                    if (lynxView != null) {
                        LynxViewMonitor.Companion companion = LynxViewMonitor.Companion;
                        companion.getINSTANCE().LIZ(lynxView, "geckoId", String.valueOf(it.getVersion()));
                        companion.getINSTANCE().LIZ(lynxView, "channel", it.getChannel());
                    }
                    BulletLogger bulletLogger = BulletLogger.INSTANCE;
                    String str4 = this.this$0.j;
                    StringBuilder sb = StringBuilderCache.get();
                    if (z2) {
                        str3 = GeckoFetcher.GECKO_SDK_INVOKE_ASYNC_TAG;
                    } else {
                        str3 = "RL";
                    }
                    sb.append(str3);
                    sb.append(" finish loading template url: ");
                    sb.append(str);
                    bulletLogger.printCoreLog(str4, StringBuilderCache.release(sb), "XLynxKit", LogLevel.I);
                }
                C1527310pjq c1527310pjqProvideRenderCallback2 = this.this$0.getDelegate().provideRenderCallback();
                if (c1527310pjqProvideRenderCallback2 != null) {
                    c1527310pjqProvideRenderCallback2.loadTemplateReady(it);
                }
                boolean zAreEqual = Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()));
                if (!zBooleanValue) {
                    if (zAreEqual) {
                        Task.callInBackground(new ACallableS3S1400000_31(this.this$0, it, taskConfig2, str, iBulletLifeCycle, 0));
                    } else {
                        this.this$0.LJIIIIZZ(str, it, taskConfig2, iBulletLifeCycle);
                    }
                } else if (zAreEqual) {
                    this.this$0.LJIIIIZZ(str, it, taskConfig2, iBulletLifeCycle);
                } else {
                    Task.call(new ACallableS3S1400000_31(this.this$0, it, taskConfig2, str, iBulletLifeCycle, 1), Task.UI_THREAD_EXECUTOR);
                }
                return Unit.INSTANCE;
            }
        };
        final ALambdaS14S1210000_31 aLambdaS14S1210000_31 = new ALambdaS14S1210000_31(iBulletLifeCycle, str, this, z2, 0);
        this.a.getServiceContext().putDependency(CustomLoaderConfig.class, taskConfigLIZJ.getLoaderConfig());
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        String str3 = this.j;
        StringBuilder sb = StringBuilderCache.get();
        if (z2) {
            str2 = GeckoFetcher.GECKO_SDK_INVOKE_ASYNC_TAG;
        } else {
            str2 = "RL";
        }
        sb.append(str2);
        sb.append(" load template url: ");
        sb.append(str);
        bulletLogger.printCoreLog(str3, StringBuilderCache.release(sb), "XLynxKit", LogLevel.I);
        String str4 = null;
        if (z2) {
            C1526580pif c1526580pif = this.k;
            if (c1526580pif != null && c1526580pif.LJJIIZI) {
                ForestLoader forestLoader = ForestLoader.INSTANCE;
                Scene scene = Scene.LYNX_TEMPLATE;
                String strLIZIZ = LIZIZ();
                if (taskConfigLIZJ.getBid().length() == 0) {
                    taskConfigLIZJ.setBid(this.b.getBid());
                }
                ForestLoader.LIZJ(forestLoader, str, null, scene, strLIZIZ, taskConfigLIZJ, new C1528520pln(null, 3), null, new ALambdaS109S0400000_31(this, (LynxKitView) function2, (Function2<? super ResourceInfo, ? super Boolean, Unit>) uri, (Uri) aLambdaS14S1210000_31, (Function1<? super Throwable, Unit>) 7), 325);
                return;
            }
            ForestLoader forestLoader2 = ForestLoader.INSTANCE;
            if (c1526580pif != null) {
                str4 = c1526580pif.LJJIIZ;
            }
            Scene scene2 = Scene.LYNX_TEMPLATE;
            String strLIZIZ2 = LIZIZ();
            if (taskConfigLIZJ.getBid().length() == 0) {
                taskConfigLIZJ.setBid(this.b.getBid());
            }
            ForestLoader.loadAsync$default(forestLoader2, null, str, str4, scene2, strLIZIZ2, taskConfigLIZJ, false, null, new ALambdaS109S0400000_31(this, (LynxKitView) function2, (Function2<? super ResourceInfo, ? super Boolean, Unit>) uri, (Uri) aLambdaS14S1210000_31, (Function1<? super Throwable, Unit>) 8), 193, null);
            return;
        }
        ResourceLoader.INSTANCE.with(this.b.getBid(), "default_bid").loadAsync(str, taskConfigLIZJ, new ALambdaS504S0200000_31(this, (LynxKitView) function2, (Function2<? super ResourceInfo, ? super Boolean, Unit>) 35), new Function1<Throwable, Unit>() { // from class: com.bytedance.ies.bullet.lynx.LynxKitView$loadResource$6
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                Throwable it = th;
                Intrinsics.checkNotNullParameter(it, "it");
                aLambdaS14S1210000_31.invoke(it);
                return Unit.INSTANCE;
            }
        });
    }
}
