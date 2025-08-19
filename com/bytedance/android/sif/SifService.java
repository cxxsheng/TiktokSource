package com.bytedance.android.sif;

import X.C1512580pM5;
import X.C1541110q66;
import X.C1542110q7i;
import X.C1542120q7j;
import X.C1542140q7l;
import X.C1542220q7t;
import X.C1542280q7z;
import X.C1542440q8F;
import X.C19567211aF;
import X.InterfaceC1541550q6o;
import X.InterfaceC1541850q7I;
import X.InterfaceC1542160q7n;
import X.InterfaceC1542170q7o;
import X.InterfaceC1542230q7u;
import X.InterfaceC1542340q85;
import X.InterfaceC1542420q8D;
import X.InterfaceC1553110qPS;
import Y.ARunnableS163S0200000_31;
import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.webkit.SslErrorHandler;
import android.webkit.ValueCallback;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.bridges.log.SifLog;
import com.bytedance.android.ad.sdk.api.IAppContextDepend;
import com.bytedance.android.ad.sdk.api.settings.DeviceModelScoreSettingsHolder;
import com.bytedance.android.ad.sdk.api.ui.IAdHostUIDepend;
import com.bytedance.android.ad.sdk.api.user.IAdUserDepend;
import com.bytedance.android.ad.sdk.model.UserInfo;
import com.bytedance.android.ad.sdk.spi.BDASdkServiceManager;
import com.bytedance.android.ad.sdk.utils.ExtensionsKt;
import com.bytedance.android.sif.SifService;
import com.bytedance.android.sif.config.InterceptQucikAppReason;
import com.bytedance.android.sif.container.ContainerType;
import com.bytedance.android.sif.container.loader.SifContainerLoaderDispatcher;
import com.bytedance.android.sif.geckox.GeckoXResourceLoadStrategy;
import com.bytedance.android.sif.handler.SifPassBackWebInfoHandler;
import com.bytedance.android.sif.initializer.SifBuilder;
import com.bytedance.android.sif.initializer.global.SifBridgeService;
import com.bytedance.android.sif.loader.SifLoaderBuilder;
import com.bytedance.android.sif.sec.SccConfigProvider;
import com.bytedance.android.sif.sec.SifUrlMatchHandler;
import com.bytedance.android.sif.utils.SifLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.android.base.runtime.depend.IHostContextDepend;
import com.bytedance.ies.android.base.runtime.depend.IMonitorDepend;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.ies.bullet.base.InitializeConfig;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.kit.service.IBridgeService;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.lynx.service.BaseLynxGlobalConfigService;
import com.bytedance.ies.bullet.kit.lynx.service.ILynxGlobalConfigService;
import com.bytedance.ies.bullet.kit.resourceloader.GeckoXDepender;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoader;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoaderService;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.bullet.kit.web.export.BulletWebViewClient;
import com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService;
import com.bytedance.ies.bullet.lynx.init.LynxConfig;
import com.bytedance.ies.bullet.service.base.IViewService;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.base.impl.ServiceMap;
import com.bytedance.ies.bullet.service.base.lynx.ILynxConfig;
import com.bytedance.ies.bullet.service.base.resourceloader.config.GeckoConfig;
import com.bytedance.ies.bullet.service.base.resourceloader.config.OnUpdateListener;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.bytedance.ies.bullet.service.base.web.IWebKitService;
import com.bytedance.ies.bullet.service.base.web.IWebKitViewService;
import com.bytedance.ies.bullet.service.base.web.IWebResourceRequest;
import com.bytedance.ies.bullet.service.router.RouterServiceKt;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import com.bytedance.ies.bullet.service.webkit.WebKitService;
import com.bytedance.ies.security.SecurityServiceImpl;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.bpea.hybrid.WebViewPageContextProvider;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class SifService implements InterfaceC1542420q8D {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C1542280q7z Companion;
    public static final String TAG;
    public C1542110q7i bulletHostDepend;
    public boolean bulletInitialized;
    public volatile boolean initAsyncEnable;
    public volatile boolean inited;
    public final C1542140q7l sifBuilder$delegate = new C1542140q7l();

    private final SifBuilder getSifBuilder() {
        return this.sifBuilder$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final ILynxConfig getLynxConfig() {
        Application application;
        getSifBuilder().getClass();
        C1542110q7i bulletHostDepend = getBulletHostDepend();
        if (bulletHostDepend != null && (application = bulletHostDepend.LIZ) != null) {
            return new LynxConfig.Builder(application).build();
        }
        return null;
    }

    public static final boolean init$lambda$0() {
        String skinType;
        IAdHostUIDepend iAdHostUIDepend = (IAdHostUIDepend) ExtensionsKt.LIZ(IAdHostUIDepend.class);
        if (iAdHostUIDepend != null) {
            skinType = iAdHostUIDepend.getSkinType();
        } else {
            skinType = null;
        }
        return Intrinsics.areEqual(skinType, "black");
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0q7z] */
    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(SifService.class, "sifBuilder", "getSifBuilder()Lcom/bytedance/android/sif/initializer/SifBuilder;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        $$delegatedProperties = new KProperty[]{mutablePropertyReference1Impl};
        Companion = new Object() { // from class: X.0q7z
        };
        TAG = "SifService";
    }

    private final C1542110q7i getBulletHostDepend() {
        Application application;
        C1542110q7i c1542110q7i = this.bulletHostDepend;
        if (c1542110q7i != null) {
            return c1542110q7i;
        }
        synchronized (SifService.class) {
            C1542110q7i c1542110q7i2 = this.bulletHostDepend;
            if (c1542110q7i2 != null) {
                return c1542110q7i2;
            }
            Context applicationContext = null;
            IAppContextDepend iAppContextDepend = (IAppContextDepend) BDASdkServiceManager.Companion.getService(IAppContextDepend.class, null);
            if (iAppContextDepend != null) {
                applicationContext = iAppContextDepend.getApplicationContext();
            }
            if ((applicationContext instanceof Application) && (application = (Application) applicationContext) != null) {
                this.bulletHostDepend = new C1542110q7i(application, getSifBuilder());
            }
            return this.bulletHostDepend;
        }
    }

    private final void initializeBullet() {
        if (this.bulletInitialized) {
            return;
        }
        synchronized (SifService.class) {
            if (this.bulletInitialized) {
                return;
            }
            C1542110q7i bulletHostDepend = getBulletHostDepend();
            if (bulletHostDepend == null) {
                return;
            }
            initializeBulletInternal(bulletHostDepend);
            this.bulletInitialized = true;
        }
    }

    private final void checkInit() {
        String TAG2 = TAG;
        Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkInit inited: ");
        sb.append(this.inited);
        SifLogger.d(TAG2, StringBuilderCache.release(sb));
        if (this.inited) {
            return;
        }
        synchronized (SifService.class) {
            if (this.inited) {
                return;
            }
            SifLogger.d(TAG2, "start init");
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                initializeBullet();
                this.inited = true;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("init success, duration: ");
                sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
                SifLogger.d(TAG2, StringBuilderCache.release(sb2));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sif.SifService", "chin", "java/lang/Throwable", ProfileManager.VERSION);
                String TAG3 = TAG;
                Intrinsics.checkNotNullExpressionValue(TAG3, "TAG");
                SifLogger.e(TAG3, "init failed", th);
            }
        }
    }

    private final void setSifBuilder(SifBuilder value) {
        C1542140q7l c1542140q7l = this.sifBuilder$delegate;
        KProperty<Object> property = $$delegatedProperties[0];
        c1542140q7l.getClass();
        Intrinsics.checkNotNullParameter(property, "property");
        Intrinsics.checkNotNullParameter(value, "value");
        synchronized (c1542140q7l) {
            c1542140q7l.a = value;
            c1542140q7l.b = true;
        }
    }

    @Override // X.InterfaceC1542420q8D
    public void init(SifBuilder sifBuilder) {
        Intrinsics.checkNotNullParameter(sifBuilder, "sifBuilder");
        setSifBuilder(sifBuilder);
        if (!sifBuilder.LJIIJJI) {
            checkInit();
        } else {
            this.initAsyncEnable = true;
        }
        C19567211aF.LIZ.get();
        AlertDialog.setNightMode(new AlertDialog.NightMode() { // from class: X.0q7r
            @Override // com.bytedance.ies.uikit.dialog.AlertDialog.NightMode
            public final boolean isToggled() {
                return SifService.init$lambda$0();
            }
        });
    }

    @Override // X.InterfaceC1542420q8D
    public InterfaceC1553110qPS load(SifLoaderBuilder sifLoaderBuilder) {
        Intrinsics.checkNotNullParameter(sifLoaderBuilder, "sifLoaderBuilder");
        checkInit();
        Lazy lazy = SifContainerLoaderDispatcher.LIZ;
        ContainerType type = sifLoaderBuilder.LIZIZ.getType();
        InterfaceC1542230q7u interfaceC1542230q7u = (InterfaceC1542230q7u) ((Map) SifContainerLoaderDispatcher.LIZ.getValue()).get(type);
        if (interfaceC1542230q7u == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("load dispatch failed for containerType:");
            sb.append(type);
            sb.append(" uri is ");
            sb.append(sifLoaderBuilder.LIZ);
            SifLogger.e("ContainerLoaderDispatcher", StringBuilderCache.release(sb), null);
            return null;
        }
        InterfaceC1542160q7n interfaceC1542160q7n = (InterfaceC1542160q7n) ServiceCenter.Companion.instance().get("sif", InterfaceC1542160q7n.class);
        if (interfaceC1542160q7n != null) {
            interfaceC1542160q7n.LJIIL(sifLoaderBuilder);
            interfaceC1542160q7n.LJJJJZ();
        }
        return interfaceC1542230q7u.load(sifLoaderBuilder);
    }

    private final void initializeBulletInternal(C1542110q7i c1542110q7i) {
        ILynxGlobalConfigService lynxGlobalConfigService;
        InitializeConfig initializeConfig = new InitializeConfig(c1542110q7i.LIZ, c1542110q7i.LIZLLL);
        initializeConfig.setDebuggable(c1542110q7i.LIZJ);
        initializeConfig.setDebugInfo(c1542110q7i.LIZIZ);
        initializeConfig.setLynxConfig(c1542110q7i.LJ);
        initializeConfig.setPageConfig(c1542110q7i.LJI);
        initializeConfig.setSchemaConfig(c1542110q7i.LJIIIIZZ);
        initializeConfig.setResourceLoaderConfig(c1542110q7i.LJII);
        initializeConfig.setMonitorReportConfig(c1542110q7i.LJFF);
        initializeConfig.addService(IViewService.class, c1542110q7i.LJIIIZ);
        initializeConfig.addService(InterfaceC1542160q7n.class, new InterfaceC1542160q7n() { // from class: X.0qCf
            public final Map<String, Object> a = new LinkedHashMap();
            public final C1545190qCg b = new C1545190qCg();

            @Override // com.bytedance.ies.bullet.service.base.api.IBulletService
            public final String getBid() {
                return "sif";
            }

            @Override // com.bytedance.ies.bullet.service.base.api.IBulletService
            public final void onRegister(String bid) {
                Intrinsics.checkNotNullParameter(bid, "bid");
            }

            @Override // com.bytedance.ies.bullet.service.base.api.IBulletService
            public final void onUnRegister() {
            }

            @Override // X.InterfaceC1542160q7n
            public final void LJJIJLIJ() throws JSONException {
                LJIIZILJ(Long.valueOf(System.currentTimeMillis()), "start_load_timestamp");
                long jLIZIZ = LIZIZ("enter_timestamp", "start_load_timestamp", "bdasif_start_load");
                this.a.put("enter_timestamp", 0L);
                Lazy lazy = SifLog.LIZ;
                C1541980q7V c1541980q7V = new C1541980q7V();
                c1541980q7V.LJFF = "bdasif_start_load";
                JSONObject jSONObjectLIZJ = LIZJ();
                jSONObjectLIZJ.put("duration", Float.valueOf(jLIZIZ));
                c1541980q7V.LIZJ(jSONObjectLIZJ);
                c1541980q7V.LJFF(false);
            }

            @Override // X.InterfaceC1542160q7n
            public final void LJJJJZ() {
                LJIIZILJ(Long.valueOf(System.currentTimeMillis()), "enter_timestamp");
                Lazy lazy = SifLog.LIZ;
                C1541980q7V c1541980q7V = new C1541980q7V();
                c1541980q7V.LJFF = "bdasif_enter";
                c1541980q7V.LIZJ(LIZJ());
                c1541980q7V.LJFF(false);
            }

            @Override // X.InterfaceC1542160q7n
            public final void LJJLIIIJLJLI() throws JSONException {
                Long l;
                long jCurrentTimeMillis = System.currentTimeMillis();
                Object obj = ((LinkedHashMap) this.a).get("start_load_timestamp");
                if (obj instanceof Long) {
                    l = (Long) obj;
                } else {
                    l = null;
                }
                long jLIZIZ = jCurrentTimeMillis - C1355210lGG.LIZIZ(l);
                Lazy lazy = SifLog.LIZ;
                C1541980q7V c1541980q7V = new C1541980q7V();
                c1541980q7V.LJFF = "bdasif_first_screen";
                JSONObject jSONObjectLIZJ = LIZJ();
                jSONObjectLIZJ.put("duration", Float.valueOf(jLIZIZ));
                c1541980q7V.LIZJ(jSONObjectLIZJ);
                c1541980q7V.LJFF(false);
            }

            public final JSONObject LIZJ() throws JSONException {
                String string;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(Constants.APP_ID, this.b.LIZ);
                jSONObject.put("app_name", this.b.LIZIZ);
                jSONObject.put("sdk_version", this.b.LIZJ);
                jSONObject.put("uid", this.b.LIZLLL);
                jSONObject.put("device_id", this.b.LJ);
                jSONObject.put("device_score", this.b.LJFF);
                jSONObject.put("ad_id", this.b.LJI);
                jSONObject.put("creative_id", this.b.LJII);
                jSONObject.put("original_url", this.b.LJIIIIZZ);
                jSONObject.put("web_url", this.b.LJIIIZ);
                jSONObject.put("scheme", this.b.LJIIJ);
                jSONObject.put("host", this.b.LJIIJJI);
                jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, this.b.LJIIL);
                jSONObject.put("query", this.b.LJIILIIL);
                jSONObject.put("original_kit_type", this.b.LJIILJJIL);
                jSONObject.put("view_type", this.b.LJIILL);
                jSONObject.put("container_type", this.b.LJIILLIIL);
                if (C1355210lGG.LIZ(this.b.LJIIZILJ)) {
                    jSONObject.put("web_core_version", this.b.LJIIZILJ);
                    return jSONObject;
                }
                Object obj = ((LinkedHashMap) this.a).get("web_core_version");
                if (obj == null || (string = obj.toString()) == null) {
                    string = "";
                }
                jSONObject.put("web_core_version", string);
                this.b.LJIIZILJ = string;
                return jSONObject;
            }

            @Override // X.InterfaceC1542160q7n
            public final void LJIILJJIL(List<String> hookJsbNames) throws JSONException {
                Intrinsics.checkNotNullParameter(hookJsbNames, "hookJsbNames");
                Lazy lazy = SifLog.LIZ;
                C1541980q7V c1541980q7V = new C1541980q7V();
                c1541980q7V.LJFF = "bdasif_bridge_hook";
                JSONObject jSONObjectLIZJ = LIZJ();
                jSONObjectLIZJ.put("hook_jsb_names", CollectionsKt___CollectionsKt.joinToString$default(hookJsbNames, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                c1541980q7V.LIZJ(jSONObjectLIZJ);
                c1541980q7V.LJFF(false);
            }

            @Override // X.InterfaceC1542160q7n
            public final void LJIJ(String reason) throws JSONException {
                Intrinsics.checkNotNullParameter(reason, "reason");
                Lazy lazy = SifLog.LIZ;
                C1541980q7V c1541980q7V = new C1541980q7V();
                c1541980q7V.LJFF = "bdasif_lynx_fallback";
                JSONObject jSONObjectLIZJ = LIZJ();
                jSONObjectLIZJ.put("fallback_reason", reason);
                c1541980q7V.LIZJ(jSONObjectLIZJ);
                c1541980q7V.LJFF(false);
            }

            /* JADX WARN: Removed duplicated region for block: B:25:0x0085  */
            @Override // X.InterfaceC1542160q7n
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJJJJIZL(boolean r12) throws org.json.JSONException {
                /*
                    r11 = this;
                    java.util.Map<java.lang.String, java.lang.Object> r0 = r11.a
                    java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
                    java.lang.String r9 = "is_blank"
                    java.lang.Object r1 = r0.get(r9)
                    boolean r0 = r1 instanceof java.lang.Integer
                    r2 = 0
                    if (r0 == 0) goto L89
                    java.lang.Integer r1 = (java.lang.Integer) r1
                L11:
                    r6 = 0
                    if (r1 == 0) goto L87
                    int r8 = r1.intValue()
                L18:
                    java.lang.String r7 = "is_cancel"
                    if (r12 == 0) goto L70
                    java.util.Map<java.lang.String, java.lang.Object> r1 = r11.a
                    java.lang.String r0 = "load_finish_timestamp"
                    java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1
                    java.lang.Object r0 = r1.get(r0)
                    if (r0 != 0) goto L85
                    java.util.Map<java.lang.String, java.lang.Object> r1 = r11.a
                    java.lang.String r0 = "start_load_timestamp"
                    java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1
                    java.lang.Object r0 = r1.get(r0)
                    if (r0 == 0) goto L85
                    r10 = 1
                L35:
                    java.util.Map<java.lang.String, java.lang.Object> r1 = r11.a
                    java.lang.String r0 = "stay_duration"
                    java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1
                    java.lang.Object r1 = r1.get(r0)
                    boolean r0 = r1 instanceof java.lang.Long
                    if (r0 == 0) goto L46
                    r2 = r1
                    java.lang.Long r2 = (java.lang.Long) r2
                L46:
                    long r4 = X.C1355210lGG.LIZIZ(r2)
                    kotlin.Lazy r0 = com.bytedance.android.ad.bridges.log.SifLog.LIZ
                    X.0q7V r3 = new X.0q7V
                    r3.<init>()
                    java.lang.String r0 = "bdasif_exit"
                    r3.LJFF = r0
                    org.json.JSONObject r2 = r11.LIZJ()
                    r2.put(r9, r8)
                    r2.put(r7, r10)
                    float r0 = (float) r4
                    java.lang.Float r1 = java.lang.Float.valueOf(r0)
                    java.lang.String r0 = "stay_time"
                    r2.put(r0, r1)
                    r3.LIZJ(r2)
                    r3.LJFF(r6)
                    return
                L70:
                    java.util.Map<java.lang.String, java.lang.Object> r0 = r11.a
                    java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
                    java.lang.Object r1 = r0.get(r7)
                    boolean r0 = r1 instanceof java.lang.Integer
                    if (r0 == 0) goto L85
                    java.lang.Integer r1 = (java.lang.Integer) r1
                    if (r1 == 0) goto L85
                    int r10 = r1.intValue()
                    goto L35
                L85:
                    r10 = 0
                    goto L35
                L87:
                    r8 = 0
                    goto L18
                L89:
                    r1 = r2
                    goto L11
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1545180qCf.LJJJJIZL(boolean):void");
            }

            @Override // X.InterfaceC1542160q7n
            public final void LJIIL(SifLoaderBuilder sifLoaderBuilder) {
                String str;
                String type;
                Bundle bundle;
                Bundle bundle2;
                float asFloat;
                JsonElement jsonElement;
                Intrinsics.checkNotNullParameter(sifLoaderBuilder, "sifLoaderBuilder");
                ((LinkedHashMap) this.a).clear();
                IAppContextDepend iAppContextDepend = (IAppContextDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(IAppContextDepend.class));
                if (iAppContextDepend != null) {
                    this.b.LIZ = iAppContextDepend.getAppId();
                    this.b.LIZIZ = iAppContextDepend.getAppName();
                    this.b.LJ = iAppContextDepend.getDeviceId();
                    this.b.LIZLLL = iAppContextDepend.getUserId();
                    C1545190qCg c1545190qCg = this.b;
                    JsonObject jsonObject = DeviceModelScoreSettingsHolder.INSTANCE.get();
                    if (jsonObject != null && (jsonElement = jsonObject.get("overall_score")) != null) {
                        asFloat = jsonElement.getAsFloat();
                    } else {
                        asFloat = -1.0f;
                    }
                    c1545190qCg.LJFF = Float.valueOf(asFloat);
                }
                C1545190qCg c1545190qCg2 = this.b;
                c1545190qCg2.LIZJ = "0.0.91";
                String str2 = sifLoaderBuilder.LIZ;
                c1545190qCg2.LJIIIIZZ = str2;
                Uri uri = Uri.parse(str2);
                Intrinsics.checkNotNullExpressionValue(uri, "uri");
                String queryParameterSafely = RouterServiceKt.getQueryParameterSafely(uri, "ad_id");
                String str3 = "";
                if (queryParameterSafely == null && ((bundle2 = sifLoaderBuilder.LIZJ) == null || (queryParameterSafely = Long.valueOf(bundle2.getLong("ad_id")).toString()) == null)) {
                    queryParameterSafely = "";
                }
                String queryParameterSafely2 = RouterServiceKt.getQueryParameterSafely(uri, "creative_id");
                if (queryParameterSafely2 == null && ((bundle = sifLoaderBuilder.LIZJ) == null || (queryParameterSafely2 = Long.valueOf(bundle.getLong("creative_id")).toString()) == null)) {
                    queryParameterSafely2 = "";
                }
                C1545190qCg c1545190qCg3 = this.b;
                c1545190qCg3.LJI = queryParameterSafely;
                c1545190qCg3.LJII = queryParameterSafely2;
                c1545190qCg3.LJIIJ = uri.getScheme();
                this.b.LJIIJJI = uri.getHost();
                this.b.LJIIL = uri.getPath();
                this.b.LJIILIIL = uri.getQuery();
                C1545190qCg c1545190qCg4 = this.b;
                if (Intrinsics.areEqual(uri.getScheme(), "http") || Intrinsics.areEqual(uri.getScheme(), "https")) {
                    str = "web";
                } else {
                    str = "lynx";
                }
                c1545190qCg4.LJIILJJIL = str;
                C1545190qCg c1545190qCg5 = this.b;
                if (Intrinsics.areEqual(c1545190qCg5.LJIILJJIL, "web")) {
                    str3 = sifLoaderBuilder.LIZ;
                } else {
                    String queryParameterSafely3 = RouterServiceKt.getQueryParameterSafely(uri, "fallback_url");
                    if (queryParameterSafely3 != null) {
                        str3 = queryParameterSafely3;
                    }
                }
                c1545190qCg5.LJIIIZ = str3;
                this.b.LJIILL = sifLoaderBuilder.LIZIZ.getType().getType();
                C1545190qCg c1545190qCg6 = this.b;
                int i = C1545220qCj.LIZ[sifLoaderBuilder.LIZIZ.getType().ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        type = sifLoaderBuilder.LIZIZ.getType().getType();
                    } else {
                        type = "activity";
                    }
                } else {
                    type = "fragment";
                }
                c1545190qCg6.LJIILLIIL = type;
            }

            @Override // X.InterfaceC1542160q7n
            public final void LJIIZILJ(Object value, String key) {
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(value, "value");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("addStatus: key = ");
                sb.append(key);
                sb.append(", value = ");
                sb.append(value);
                SifLogger.d("SifMonitorTracker", StringBuilderCache.release(sb));
                this.a.put(key, value);
            }

            @Override // X.InterfaceC1542160q7n
            public final void LJJJJ(String errMsg, boolean z) throws JSONException {
                Long l;
                Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                long jCurrentTimeMillis = System.currentTimeMillis();
                Object obj = ((LinkedHashMap) this.a).get("start_load_timestamp");
                if (obj instanceof Long) {
                    l = (Long) obj;
                } else {
                    l = null;
                }
                long jLIZIZ = jCurrentTimeMillis - C1355210lGG.LIZIZ(l);
                JSONObject jSONObjectLIZJ = LIZJ();
                jSONObjectLIZJ.put("is_success", z ? 1 : 0);
                jSONObjectLIZJ.put("error_msg", errMsg);
                jSONObjectLIZJ.put("duration", Float.valueOf(jLIZIZ));
                Lazy lazy = SifLog.LIZ;
                C1541980q7V c1541980q7V = new C1541980q7V();
                c1541980q7V.LJFF = "bdasif_resource_load";
                c1541980q7V.LIZJ(jSONObjectLIZJ);
                c1541980q7V.LJFF(false);
            }

            public final long LIZIZ(String str, String str2, String str3) throws JSONException {
                boolean z;
                Long l;
                if (str.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z && str2.length() != 0) {
                    Object obj = ((LinkedHashMap) this.a).get(str);
                    Long l2 = null;
                    if (obj instanceof Long) {
                        l = (Long) obj;
                    } else {
                        l = null;
                    }
                    long jLIZIZ = C1355210lGG.LIZIZ(l);
                    Object obj2 = ((LinkedHashMap) this.a).get(str2);
                    if (obj2 instanceof Long) {
                        l2 = (Long) obj2;
                    }
                    long jLIZIZ2 = C1355210lGG.LIZIZ(l2);
                    if (jLIZIZ != 0 && jLIZIZ2 != 0) {
                        long jCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(jLIZIZ2 - jLIZIZ, 0L);
                        if (jCoerceAtLeast > 15000) {
                            Lazy lazy = SifLog.LIZ;
                            C1541980q7V c1541980q7V = new C1541980q7V();
                            c1541980q7V.LJFF = "bdasif_monitor_abnormal";
                            JSONObject jSONObjectLIZJ = LIZJ();
                            jSONObjectLIZJ.put("current_label", str3);
                            jSONObjectLIZJ.put("start_time", jLIZIZ);
                            jSONObjectLIZJ.put("end_time", jLIZIZ2);
                            c1541980q7V.LIZJ(jSONObjectLIZJ);
                            c1541980q7V.LJFF(false);
                            return 0L;
                        }
                        return jCoerceAtLeast;
                    }
                }
                return 0L;
            }

            @Override // X.InterfaceC1542160q7n
            public final void LJIILLIIL(boolean z, KitType kitType, String errMsg) throws JSONException {
                String tag;
                Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                LJIIZILJ(Long.valueOf(System.currentTimeMillis()), "load_finish_timestamp");
                long jLIZIZ = LIZIZ("start_load_timestamp", "load_finish_timestamp", "bdasif_load_finish");
                this.a.put("start_load_timestamp", 0L);
                Lazy lazy = SifLog.LIZ;
                C1541980q7V c1541980q7V = new C1541980q7V();
                c1541980q7V.LJFF = "bdasif_load_finish";
                JSONObject jSONObjectLIZJ = LIZJ();
                jSONObjectLIZJ.put("duration", jLIZIZ);
                jSONObjectLIZJ.put("is_success", z ? 1 : 0);
                if (kitType == null || (tag = kitType.getTag()) == null) {
                    tag = "";
                }
                jSONObjectLIZJ.put("real_kit_type", tag);
                jSONObjectLIZJ.put("error_msg", errMsg);
                c1541980q7V.LIZJ(jSONObjectLIZJ);
                c1541980q7V.LJFF(false);
            }

            @Override // X.InterfaceC1542160q7n
            public final void LJJLI(Uri uri, boolean z, boolean z2) throws JSONException {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Lazy lazy = SifLog.LIZ;
                C1541980q7V c1541980q7V = new C1541980q7V();
                c1541980q7V.LJFF = "bdasif_intercept_url";
                JSONObject jSONObjectLIZJ = LIZJ();
                jSONObjectLIZJ.put("is_click_jump", z ? 1 : 0);
                jSONObjectLIZJ.put("jump_url_scheme", uri.getScheme());
                jSONObjectLIZJ.put("jump_url_host", uri.getHost());
                jSONObjectLIZJ.put("jump_url_path", uri.getPath());
                jSONObjectLIZJ.put("jump_url", uri.toString());
                jSONObjectLIZJ.put("pass", z2 ? 1 : 0);
                c1541980q7V.LIZJ(jSONObjectLIZJ);
                c1541980q7V.LJFF(false);
            }
        });
        initializeConfig.addService(IWebGlobalConfigService.class, new C1541110q66() { // from class: X.0pdm
            public final Pattern a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("Chrome/(\\d+\\.\\d+\\.\\d+\\.\\d+)");

            @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.service.base.ICommonConfigService
            public final Class<? extends ISchemaModel> getModelType() {
                return C1545420qD3.class;
            }

            @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.service.base.ICommonConfigService
            public final List<Class<? extends ISchemaModel>> getExtraModelType() {
                return CollectionsKt__CollectionsJVMKt.listOf(C1548490qI0.class);
            }

            @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService
            public final BulletWebViewClient createWebViewClientDelegate(final ContextProviderFactory providerFactory) {
                Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
                return new BulletWebViewClient(providerFactory) { // from class: X.0qBh
                    public static final String e = C1544580qBh.class.getSimpleName();
                    public final ContextProviderFactory b;
                    public final Context c;
                    public final InterfaceC1544640qBn d;

                    public static C1548490qI0 LJ(IBulletContainer iBulletContainer) {
                        if (iBulletContainer != null) {
                            return (C1548490qI0) iBulletContainer.extraSchemaModelOfType(C1548490qI0.class);
                        }
                        return null;
                    }

                    @Override // com.bytedance.ies.bullet.kit.web.export.BulletWebViewClient
                    public final void LIZIZ(IWebKitViewService iWebKitViewService) {
                        this.a = iWebKitViewService;
                        InterfaceC1544640qBn interfaceC1544640qBn = this.d;
                        if (interfaceC1544640qBn != null) {
                            interfaceC1544640qBn.LIZ(iWebKitViewService);
                        }
                    }

                    public final SSWebView LJFF(IWebKitViewService iWebKitViewService) {
                        View viewRealView;
                        if (iWebKitViewService == null) {
                            viewRealView = null;
                        } else {
                            try {
                                viewRealView = iWebKitViewService.realView();
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.a.sif.con1.SifAdWebViewClientDelegate", "gwev", "java/lang/Exception", ProfileManager.VERSION);
                                return null;
                            }
                        }
                        Intrinsics.checkNotNull(viewRealView, "null cannot be cast to non-null type com.bytedance.ies.bullet.kit.web.SSWebView");
                        return (SSWebView) viewRealView;
                    }

                    {
                        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
                        this.b = providerFactory;
                        Context applicationContext = (Context) providerFactory.provideInstance(Context.class);
                        if (applicationContext == null) {
                            IHostContextDepend iHostContextDepend = C1544500qBZ.LIZLLL;
                            if (iHostContextDepend != null) {
                                applicationContext = iHostContextDepend.getApplicationContext();
                            } else {
                                applicationContext = null;
                            }
                        }
                        this.c = applicationContext;
                        InterfaceC1543700qAH interfaceC1543700qAH = (InterfaceC1543700qAH) providerFactory.provideInstance(InterfaceC1543700qAH.class);
                        this.d = interfaceC1543700qAH != null ? interfaceC1543700qAH.LIZIZ() : null;
                    }

                    public final void LJIIIIZZ(String str, boolean z) {
                        IMonitorDepend iMonitorDepend = C1544500qBZ.LIZJ;
                        if (iMonitorDepend != null) {
                            iMonitorDepend.monitorStatusRate("h5_block_app_url", 0, new JSONObject().put("jump_url", str).put("jump_has_click", z).put("jump_block_by", "blocked").put("container_type", "bullet"));
                        }
                    }

                    @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate, android.webkit.WebViewClient
                    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
                        if (C0WN4.LIZIZ(webView, HostLancetType.WebViewLancet)) {
                            return LIZLLL(this, webView, str);
                        }
                        if (LIZLLL(this, webView, str)) {
                            return true;
                        }
                        try {
                            return SecurityServiceImpl.LJIIIIZZ().businessLegacyMonitorProcessor().shouldOverrideUrlLoading(webView, str);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.sif.con1.SifAdWebViewClientDelegate", "com_bytedance_android_sif_config_SifAdWebViewClientDelegate_com_ss_android_ugc_aweme_security_web_WebviewLancet_shouldOverrideUrlLoading", "java/lang/Throwable", ProfileManager.VERSION);
                            return false;
                        }
                    }

                    @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate
                    public final WebResourceResponse shouldInterceptRequest(WebView webView, IWebResourceRequest iWebResourceRequest) throws JSONException {
                        String originalUrl;
                        CharSequence method;
                        Uri url;
                        List<String> listLJJ;
                        Uri url2;
                        Uri url3;
                        Long value;
                        C1512440pLr c1512440pLrLIZLLL;
                        String TAG2 = e;
                        Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("on invoke shouldInterceptRequest, originUrl = ");
                        if (webView != null) {
                            originalUrl = webView.getOriginalUrl();
                        } else {
                            originalUrl = null;
                        }
                        sb.append(originalUrl);
                        sb.append(", request = ");
                        if (iWebResourceRequest != null) {
                            method = iWebResourceRequest.getMethod();
                        } else {
                            method = null;
                        }
                        sb.append((Object) method);
                        sb.append(", request url = ");
                        if (iWebResourceRequest != null) {
                            url = iWebResourceRequest.getUrl();
                        } else {
                            url = null;
                        }
                        sb.append(url);
                        SifLogger.d(TAG2, StringBuilderCache.release(sb));
                        C1542440q8F c1542440q8F = C19567211aF.LIZ.get();
                        if (c1542440q8F != null && (listLJJ = c1542440q8F.LJJ()) != null) {
                            for (String str : listLJJ) {
                                if (iWebResourceRequest != null) {
                                    url2 = iWebResourceRequest.getUrl();
                                } else {
                                    url2 = null;
                                }
                                if (StringsKt__StringsKt.contains$default((CharSequence) String.valueOf(url2), (CharSequence) str, false, 2, (Object) null)) {
                                    IBulletContainer iBulletContainer = (IBulletContainer) this.b.provideInstance(IBulletContainer.class);
                                    if (iBulletContainer != null) {
                                        if (iWebResourceRequest != null) {
                                            url3 = iWebResourceRequest.getUrl();
                                        } else {
                                            url3 = null;
                                        }
                                        String strValueOf = String.valueOf(url3);
                                        InterceptQucikAppReason interceptQucikAppReason = InterceptQucikAppReason.REQUEST_MATCH;
                                        C1548490qI0 c1548490qI0LJ = LJ(iBulletContainer);
                                        if (c1548490qI0LJ != null && (c1512440pLrLIZLLL = c1548490qI0LJ.LIZLLL()) != null) {
                                            value = c1512440pLrLIZLLL.getValue();
                                        } else {
                                            value = null;
                                        }
                                        LJIIIZ(strValueOf, interceptQucikAppReason, value);
                                    }
                                    return new WebResourceResponse(null, null, null);
                                }
                            }
                        }
                        return super.shouldInterceptRequest(webView, iWebResourceRequest);
                    }

                    @Override // android.webkit.WebViewClient
                    public final void onPageFinished(WebView webView, String str) {
                        ISchemaModel kitModel;
                        C1545420qD3 c1545420qD3;
                        boolean z;
                        String value;
                        Long value2;
                        String value3;
                        SchemaModelUnion schemaModelUnion;
                        if (C0WN4.LIZIZ(webView, HostLancetType.WebViewClientLancet)) {
                            super.onPageFinished(webView, str);
                        } else {
                            WebViewPageContextProvider.INSTANCE.getAndAddPageContainer(webView).loadNewUrl(str);
                            super.onPageFinished(webView, str);
                        }
                        InterfaceC1544640qBn interfaceC1544640qBn = this.d;
                        if (interfaceC1544640qBn != null) {
                            interfaceC1544640qBn.onPageFinished(webView, str);
                        }
                        InterfaceC1544490qBY interfaceC1544490qBY = (InterfaceC1544490qBY) this.b.provideInstance(InterfaceC1544490qBY.class);
                        if (interfaceC1544490qBY != null) {
                            interfaceC1544490qBY.LIZ();
                        }
                        SSWebView sSWebViewLJFF = LJFF(this.a);
                        C1548490qI0 c1548490qI0LJ = LJ((IBulletContainer) this.b.provideInstance(IBulletContainer.class));
                        IBulletContainer iBulletContainer = (IBulletContainer) this.b.provideInstance(IBulletContainer.class);
                        BooleanParam booleanParam = null;
                        if (iBulletContainer != null && (schemaModelUnion = iBulletContainer.getSchemaModelUnion()) != null) {
                            kitModel = schemaModelUnion.getKitModel();
                        } else {
                            kitModel = null;
                        }
                        if (kitModel instanceof C1545420qD3) {
                            c1545420qD3 = (C1545420qD3) kitModel;
                        } else {
                            c1545420qD3 = null;
                        }
                        if (sSWebViewLJFF != null && c1548490qI0LJ != null && c1545420qD3 != null) {
                            StringParam stringParam = c1545420qD3.LJJIJL;
                            if (stringParam == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("adJsUrl");
                                stringParam = null;
                            }
                            if (stringParam != null && (value3 = stringParam.getValue()) != null && value3.length() > 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                StringParam stringParam2 = c1545420qD3.LJJIJL;
                                if (stringParam2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("adJsUrl");
                                    stringParam2 = null;
                                }
                                value = stringParam2.getValue();
                                if (value == null) {
                                    value = "";
                                }
                            } else {
                                value = "//lf3-analytics.bytescm.com/obj/adjssdk/analytics/resource/analytics_js/event_sdk_for_external.js?ad_id={{ad_id}}";
                            }
                            try {
                                C1512440pLr c1512440pLrLIZLLL = c1548490qI0LJ.LIZLLL();
                                if (c1512440pLrLIZLLL != null && (value2 = c1512440pLrLIZLLL.getValue()) != null) {
                                    long jLongValue = value2.longValue();
                                    if (!StringUtils.isEmpty(value) && jLongValue > 0 && StringsKt__StringsKt.contains$default((CharSequence) value, (CharSequence) "{{ad_id}}", false, 2, (Object) null)) {
                                        String strReplace$default = StringsKt__StringsJVMKt.replace$default(value, "{{ad_id}}", String.valueOf(jLongValue), false, 4, (Object) null);
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("javascript:(function () {    var JS_ACTLOG_URL = '");
                                        sb.append(strReplace$default);
                                        sb.append("';    var head = document.getElementsByTagName('head')[0];    var script = document.createElement('script');    script.type = 'text/javascript';    script.src = JS_ACTLOG_URL;    head.appendChild(script);})();");
                                        String strRelease = StringBuilderCache.release(sb);
                                        if (strRelease != null && !TextUtils.isEmpty(strRelease)) {
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(sSWebViewLJFF, strRelease);
                                        }
                                    }
                                }
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.a.sif.ut.adl16", "injectAdJsCommand", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                            Intrinsics.checkNotNullExpressionValue(sSWebViewLJFF.getContext(), "webView.context");
                            BooleanParam booleanParam2 = c1545420qD3.LJJIJLIJ;
                            if (booleanParam2 != null) {
                                booleanParam = booleanParam2;
                            } else {
                                Intrinsics.throwUninitializedPropertyAccessException("forbidJsCalculate");
                            }
                            if (!Intrinsics.areEqual(booleanParam.getValue(), Boolean.TRUE) && !TextUtils.isEmpty("")) {
                                sSWebViewLJFF.evaluateJavascript("", new ValueCallback() { // from class: X.0qBr
                                    @Override // android.webkit.ValueCallback
                                    public final void onReceiveValue(Object obj) {
                                    }
                                });
                            }
                            SifPassBackWebInfoHandler.LIZ.getClass();
                            String url = sSWebViewLJFF.getUrl();
                            if (url != null && !StringsKt__StringsKt.isBlank(url) && !Intrinsics.areEqual("about:blank", sSWebViewLJFF.getUrl()) && ((Map) SifPassBackWebInfoHandler.LIZLLL.getValue()).size() < 3 && SifPassBackWebInfoHandler.LIZ(c1548490qI0LJ, c1545420qD3)) {
                                ((Handler) SifPassBackWebInfoHandler.LIZJ.getValue()).postDelayed(new ARunnableS163S0200000_31(new WeakReference(sSWebViewLJFF), c1548490qI0LJ, 8), 200L);
                            }
                        }
                    }

                    /* JADX WARN: Removed duplicated region for block: B:29:0x006d  */
                    @kotlin.Deprecated(message = "Deprecated in Java")
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final boolean LIZJ(android.webkit.WebView r23, java.lang.String r24) {
                        /*
                            Method dump skipped, instructions count: 730
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1544580qBh.LIZJ(android.webkit.WebView, java.lang.String):boolean");
                    }

                    /* JADX WARN: Removed duplicated region for block: B:16:0x004a  */
                    /* JADX WARN: Removed duplicated region for block: B:47:0x00f9  */
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final X.C1544630qBm LJII(android.net.Uri r14, X.C1548490qI0 r15) throws org.json.JSONException {
                        /*
                            Method dump skipped, instructions count: 551
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1544580qBh.LJII(android.net.Uri, X.0qI0):X.0qBm");
                    }

                    @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate
                    public final void onReceivedHttpError(WebView webView, IWebResourceRequest iWebResourceRequest, WebResourceResponse webResourceResponse) {
                        super.onReceivedHttpError(webView, iWebResourceRequest, webResourceResponse);
                        InterfaceC1544640qBn interfaceC1544640qBn = this.d;
                        if (interfaceC1544640qBn != null) {
                            interfaceC1544640qBn.LIZIZ(webView, iWebResourceRequest, webResourceResponse);
                        }
                    }

                    @Override // android.webkit.WebViewClient
                    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                        if (C0WN4.LIZIZ(webView, HostLancetType.WebViewClientLancet)) {
                            super.onPageStarted(webView, str, bitmap);
                        } else {
                            WebViewPageContextProvider.INSTANCE.getAndAddPageContainer(webView).loadNewUrl(str);
                            super.onPageStarted(webView, str, bitmap);
                        }
                        InterfaceC1544640qBn interfaceC1544640qBn = this.d;
                        if (interfaceC1544640qBn != null) {
                            interfaceC1544640qBn.onPageStarted(webView, str, bitmap);
                        }
                    }

                    @Override // android.webkit.WebViewClient
                    public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                        String originalUrl;
                        String url;
                        super.onReceivedSslError(webView, sslErrorHandler, sslError);
                        if (webView != null && (originalUrl = webView.getOriginalUrl()) != null) {
                            if (sslError != null) {
                                url = sslError.getUrl();
                            } else {
                                url = null;
                            }
                            if (Intrinsics.areEqual(url, originalUrl)) {
                                Lazy lazy = SifUrlMatchHandler.LIZ;
                                SifUrlMatchHandler.LIZIZ(originalUrl, SifUrlMatchHandler.MatchType.SSL_ERROR);
                            } else if (sslErrorHandler != null) {
                                sslErrorHandler.cancel();
                            }
                        }
                    }

                    public static boolean LIZLLL(C1544580qBh c1544580qBh, WebView webView, String str) {
                        if (C0WN4.LIZIZ(webView, HostLancetType.MultiPlatformLancet)) {
                            return c1544580qBh.LIZJ(webView, str);
                        }
                        boolean zShouldOverrideUrlLoading = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().shouldOverrideUrlLoading(webView, str);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(c1544580qBh.getClass().getCanonicalName());
                        sb.append("@");
                        sb.append(c1544580qBh.hashCode());
                        StringBuilderCache.release(sb);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("MultiPlatformSecurityLancet.shouldOverrideUrlLoading: permit=");
                        sb2.append(!zShouldOverrideUrlLoading);
                        sb2.append(" url: ");
                        sb2.append(str);
                        StringBuilderCache.release(sb2);
                        if (zShouldOverrideUrlLoading || TeenInnerServiceProxy.INSTANCE.shouldOverrideUrlLoading(webView, str)) {
                            return true;
                        }
                        return c1544580qBh.LIZJ(webView, str);
                    }

                    public static void LJIIIZ(String str, InterceptQucikAppReason interceptQucikAppReason, Long l) throws JSONException {
                        UserInfo currentUserInfo;
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("reason_code", interceptQucikAppReason.getCode());
                        jSONObject.put("url", str);
                        jSONObject.put("cid", l);
                        IAdUserDepend iAdUserDepend = (IAdUserDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(IAdUserDepend.class));
                        String str2 = "";
                        if (iAdUserDepend != null && (currentUserInfo = iAdUserDepend.getCurrentUserInfo()) != null) {
                            String str3 = currentUserInfo.LIZ;
                            if (str3 == null) {
                                str3 = "";
                            }
                            jSONObject.put("user_id", str3);
                        }
                        IAppContextDepend iAppContextDepend = (IAppContextDepend) ExtensionsKt.LIZIZ(Reflection.getOrCreateKotlinClass(IAppContextDepend.class));
                        if (iAppContextDepend != null) {
                            String deviceId = iAppContextDepend.getDeviceId();
                            if (deviceId == null) {
                                deviceId = "";
                            }
                            jSONObject.put("device_id", deviceId);
                            String appId = iAppContextDepend.getAppId();
                            if (appId != null) {
                                str2 = appId;
                            }
                            jSONObject.put(Constants.APP_ID, str2);
                        }
                        Lazy lazy = SifLog.LIZ;
                        C1541980q7V c1541980q7V = new C1541980q7V();
                        c1541980q7V.LJFF = "bdasif_intercept_quick_app";
                        c1541980q7V.LIZJ(jSONObject);
                        c1541980q7V.LJFF(false);
                    }

                    @Override // android.webkit.WebViewClient
                    @Deprecated(message = "Deprecated in Java")
                    public final void onReceivedError(WebView webView, int i, String str, String str2) {
                        super.onReceivedError(webView, i, str, str2);
                        InterfaceC1544640qBn interfaceC1544640qBn = this.d;
                        if (interfaceC1544640qBn != null) {
                            interfaceC1544640qBn.onReceivedError(webView, i, str, str2);
                        }
                    }

                    /* JADX WARN: Removed duplicated region for block: B:112:0x01f8  */
                    /* JADX WARN: Removed duplicated region for block: B:118:0x020a  */
                    /* JADX WARN: Removed duplicated region for block: B:125:? A[RETURN, SYNTHETIC] */
                    /* JADX WARN: Removed duplicated region for block: B:34:0x0068  */
                    /* JADX WARN: Removed duplicated region for block: B:71:0x0122 A[PHI: r17
                      0x0122: PHI (r17v1 long) = (r17v0 long), (r17v8 long), (r17v8 long) binds: [B:69:0x011e, B:28:0x004f, B:30:0x0057] A[DONT_GENERATE, DONT_INLINE]] */
                    /* JADX WARN: Removed duplicated region for block: B:72:0x0126  */
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final boolean LJI(java.lang.String r25, android.net.Uri r26, java.lang.String r27, boolean r28, java.lang.String r29, com.bytedance.ies.bullet.core.container.IBulletContainer r30) throws org.json.JSONException, java.net.URISyntaxException {
                        /*
                            Method dump skipped, instructions count: 528
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1544580qBh.LJI(java.lang.String, android.net.Uri, java.lang.String, boolean, java.lang.String, com.bytedance.ies.bullet.core.container.IBulletContainer):boolean");
                    }
                };
            }

            @Override // X.C1541110q66, com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService
            public final void applySettings(WebSettings settings, WebView webView, ContextProviderFactory providerFactory) {
                String strRelease;
                Intrinsics.checkNotNullParameter(settings, "settings");
                Intrinsics.checkNotNullParameter(webView, "webView");
                Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
                super.applySettings(settings, webView, providerFactory);
                String userAgent = settings.getUserAgentString();
                Matcher matcher = this.a.matcher(userAgent);
                if (matcher.find()) {
                    String version = matcher.group(1);
                    InterfaceC1542160q7n interfaceC1542160q7n = (InterfaceC1542160q7n) ServiceCenter.Companion.instance().get("sif", InterfaceC1542160q7n.class);
                    if (interfaceC1542160q7n != null) {
                        Intrinsics.checkNotNullExpressionValue(version, "version");
                        interfaceC1542160q7n.LJIIZILJ(version, "web_core_version");
                    }
                }
                Intrinsics.checkNotNullExpressionValue(userAgent, "userAgent");
                if (!StringsKt__StringsKt.contains$default((CharSequence) userAgent, (CharSequence) "sif", false, 2, (Object) null)) {
                    if (StringsKt__StringsKt.endsWith$default((CharSequence) userAgent, ' ', false, 2, (Object) null)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(userAgent);
                        sb.append("sif/");
                        sb.append("0.0.91");
                        strRelease = StringBuilderCache.release(sb);
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(userAgent);
                        sb2.append(" sif/");
                        sb2.append("0.0.91");
                        strRelease = StringBuilderCache.release(sb2);
                    }
                    GlobalProxyLancet.com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setUserAgentString(settings, strRelease);
                }
            }
        });
        getSifBuilder().getClass();
        InterfaceC1541850q7I interfaceC1541850q7ILIZ = C1512580pM5.LIZ();
        if (interfaceC1541850q7ILIZ == null || (lynxGlobalConfigService = interfaceC1541850q7ILIZ.getLynxGlobalConfigService(null)) == null) {
            lynxGlobalConfigService = new BaseLynxGlobalConfigService() { // from class: X.0q7v
            };
        }
        initializeConfig.addService(ILynxGlobalConfigService.class, lynxGlobalConfigService);
        initializeConfig.addService(InterfaceC1541550q6o.class, new C1542220q7t() { // from class: X.0q7s
            @Override // X.InterfaceC1541550q6o
            public final InterfaceC1541530q6m LIZ(ContextProviderFactory context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new C1543290q9c(context);
            }
        });
        initializeConfig.addService(IBridgeService.class, new SifBridgeService());
        initializeConfig.addService(IWebKitService.class, new WebKitService(null, null));
        for (Map.Entry entry : ((Map) getSifBuilder().LJIIL.getValue()).entrySet()) {
            ServiceCenter.Companion.instance().bind((String) entry.getKey(), (ServiceMap) entry.getValue());
        }
        C19567211aF c19567211aF = C19567211aF.LIZ;
        C1542440q8F c1542440q8F = c19567211aF.get();
        if (c1542440q8F != null && c1542440q8F.LJI()) {
            InterfaceC1541850q7I interfaceC1541850q7ILIZ2 = C1512580pM5.LIZ();
            if (interfaceC1541850q7ILIZ2 != null) {
                interfaceC1541850q7ILIZ2.initLynx(getLynxConfig(), getSifBuilder());
            }
        } else {
            InterfaceC1541850q7I interfaceC1541850q7ILIZ3 = C1512580pM5.LIZ();
            if (interfaceC1541850q7ILIZ3 != null) {
                interfaceC1541850q7ILIZ3.initLynx(getLynxConfig(), null);
            }
        }
        C1542440q8F c1542440q8F2 = c19567211aF.get();
        if (c1542440q8F2 != null && c1542440q8F2.LJIILL()) {
            initializeConfig.setSecureConfig(SccConfigProvider.LIZ());
        }
        BulletSdk.INSTANCE.init(initializeConfig);
    }

    public void preloadLynxChannel(List<String> channels, InterfaceC1542170q7o resourceLoaderDepend, InterfaceC1542340q85 interfaceC1542340q85) {
        Context applicationContext;
        Intrinsics.checkNotNullParameter(channels, "channels");
        Intrinsics.checkNotNullParameter(resourceLoaderDepend, "resourceLoaderDepend");
        IAppContextDepend iAppContextDepend = (IAppContextDepend) ExtensionsKt.LIZ(IAppContextDepend.class);
        if (iAppContextDepend != null && (applicationContext = iAppContextDepend.getApplicationContext()) != null) {
            ConcurrentHashMap<String, InterfaceC1542170q7o> concurrentHashMap = C1542120q7j.LIZ;
            if (concurrentHashMap.get(resourceLoaderDepend.getGeckoAccessKey()) == null) {
                concurrentHashMap.put(resourceLoaderDepend.getGeckoAccessKey(), resourceLoaderDepend);
                ResourceLoaderService resourceLoaderServiceWith = ResourceLoader.INSTANCE.with("sif", "default_bid");
                String geckoAccessKey = resourceLoaderDepend.getGeckoAccessKey();
                GeckoConfig geckoConfigLIZ = C1542120q7j.LIZ(applicationContext, resourceLoaderDepend, false);
                if (geckoConfigLIZ != null) {
                    resourceLoaderServiceWith.registerGeckoConfig(geckoAccessKey, geckoConfigLIZ);
                }
            }
        }
        GeckoXResourceLoadStrategy geckoXResourceLoadStrategy = new GeckoXResourceLoadStrategy();
        String geckoAccessKey2 = resourceLoaderDepend.getGeckoAccessKey();
        Intrinsics.checkNotNullParameter(geckoAccessKey2, "geckoAccessKey");
        if (!channels.isEmpty()) {
            GeckoXDepender geckoXDepender = geckoXResourceLoadStrategy.LIZ;
            TaskConfig taskConfig = new TaskConfig(geckoAccessKey2);
            taskConfig.setUseInteraction(1);
            taskConfig.setDynamic(2);
            geckoXDepender.checkUpdate(taskConfig, channels, new OnUpdateListener() { // from class: X.0q7p
                @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.OnUpdateListener
                public final void onUpdateFailed(List<String> channelList, Throwable th) {
                    Intrinsics.checkNotNullParameter(channelList, "channelList");
                }

                @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.OnUpdateListener
                public final void onUpdateSuccess(List<String> channelList, String str) {
                    Intrinsics.checkNotNullParameter(channelList, "channelList");
                }
            });
        }
    }
}
