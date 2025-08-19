package com.ss.android.ugc.aweme.bullet;

import X.C1181120gjT;
import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.webkit.ValueCallback;
import bolts.Task;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.ies.bullet.base.InitializeConfig;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoader;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoaderService;
import com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService;
import com.bytedance.ies.bullet.secure.HybridSecureConfig;
import com.bytedance.ies.bullet.secure.SccConfig;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import com.bytedance.ies.bullet.service.page.PageConfig;
import com.bytedance.ies.bullet.service.schema.BulletSchemaMonitor;
import com.bytedance.ies.bullet.service.schema.ISchemaMutableData;
import com.bytedance.ies.bullet.service.sdk.GlobalSchemaConfig;
import com.bytedance.ies.bullet.service.sdk.SchemaInterceptor;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import com.bytedance.ies.bullet.service.sdk.param.UrlParam;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.lynx.webview.TTWebSdk;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.bullet.SearchBulletRegister;
import com.ss.android.ugc.aweme.bullet.transcode.ab.SearchBulletBidRegisterOptimizeExperiment;
import com.ss.android.ugc.aweme.settings.SearchSccEnableSetting;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.AFLambdaS389S0000000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes26.dex */
public final class SearchBulletRegister {
    public static boolean LIZ;
    public static boolean LIZIZ;
    public static boolean LIZJ;

    public static void LIZJ() {
        if (((Boolean) SearchBulletBidRegisterOptimizeExperiment.LIZ.getValue()).booleanValue()) {
            if (!LIZJ) {
                LIZJ = true;
                C1181120gjT.LIZLLL("SearchBulletRegister", "search bullet bid register optimize");
                BulletSdk.INSTANCE.init("search_synthesis", AFLambdaS329S0000000_31.get$arr$(259));
                return;
            }
            return;
        }
        LIZIZ();
        if (!LIZ) {
            Task.callInBackground(new Callable() { // from class: X.0pj0
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    SearchBulletRegister.LIZ();
                    return Unit.INSTANCE;
                }
            });
        }
    }

    public static void LIZ() {
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initAdBlock isAdBlockEnable == ");
        sb.append(LIZ);
        bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "");
        if (!TTWebSdk.isAdblockEnable() && !LIZ) {
            TTWebSdk.setAdblockEnable(true, new ValueCallback() { // from class: X.0W9K
                @Override // android.webkit.ValueCallback
                public final /* bridge */ /* synthetic */ void onReceiveValue(Object obj) {
                }
            });
            ResourceLoaderService resourceLoaderServiceWith = ResourceLoader.INSTANCE.with("default_bid", "default_bid");
            TaskConfig taskConfig = new TaskConfig("");
            taskConfig.setChannel("adblock");
            taskConfig.setBundle("ttwebview_block_rust_rules.txt");
            taskConfig.setUseAssetsLoader(false);
            taskConfig.setUseCdnLoader(false);
            taskConfig.setDynamic(1);
            resourceLoaderServiceWith.loadAsync("", taskConfig, AFLambdaS389S0000000_31.get$arr$(55), AFLambdaS389S0000000_31.get$arr$(56));
            C1181120gjT.LIZLLL("SearchBulletRegister", "adblock init finish");
        }
    }

    public static void LIZIZ() {
        if (!LIZIZ) {
            LIZIZ = true;
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
            InitializeConfig initializeConfig = new InitializeConfig((Application) applicationContext, "search_synthesis");
            GlobalSchemaConfig globalSchemaConfig = new GlobalSchemaConfig(new BulletSchemaMonitor("search_synthesis"));
            globalSchemaConfig.addInterceptor(new SchemaInterceptor() { // from class: X.0piy
                public final String LIZ = "SearchSynthesis";

                @Override // com.bytedance.ies.bullet.service.sdk.SchemaInterceptor, com.bytedance.ies.bullet.service.schema.ISchemaInterceptor
                public final String getName() {
                    return this.LIZ;
                }

                @Override // com.bytedance.ies.bullet.service.sdk.SchemaInterceptor, com.bytedance.ies.bullet.service.schema.ISchemaInterceptor
                public final boolean convert(ISchemaMutableData schemaData) {
                    String str;
                    String strLIZIZ;
                    Intrinsics.checkNotNullParameter(schemaData, "schemaData");
                    Boolean value = new BooleanParam(schemaData, "bounce_disable", null).getValue();
                    if (value != null) {
                        schemaData.addParam("disable_bounce", new BooleanParam(Boolean.valueOf(value.booleanValue())), true);
                    }
                    Boolean value2 = new BooleanParam(schemaData, "hide_back_close", null).getValue();
                    if (value2 != null) {
                        boolean zBooleanValue = value2.booleanValue();
                        schemaData.addParam("show_closeall", new BooleanParam(Boolean.valueOf(!zBooleanValue)), true);
                        schemaData.addParam("hide_back", new BooleanParam(Boolean.valueOf(zBooleanValue)), true);
                    }
                    String value3 = new StringParam(schemaData, "back_button_color", null).getValue();
                    if (value3 != null) {
                        if (Intrinsics.areEqual(value3, "white")) {
                            schemaData.addParam("title_color", new StringParam("#FFFFFFFF"), true);
                        } else if (Intrinsics.areEqual(value3, "black")) {
                            schemaData.addParam("title_color", new StringParam("#000000FF"), true);
                        }
                    }
                    if (Intrinsics.areEqual(new StringParam(schemaData, "back_button_icon", null).getValue(), "close")) {
                        Boolean bool = Boolean.TRUE;
                        schemaData.addParam("show_closeall", new BooleanParam(bool), false);
                        schemaData.addParam("hide_back", new BooleanParam(bool), false);
                    }
                    Boolean value4 = new BooleanParam(schemaData, "hide_nav_bar", null).getValue();
                    Boolean bool2 = Boolean.TRUE;
                    if (Intrinsics.areEqual(value4, bool2)) {
                        schemaData.addParam("hide_back", new BooleanParam(bool2), true);
                    }
                    Boolean value5 = new BooleanParam(schemaData, "hide_bar", null).getValue();
                    if (value5 != null) {
                        schemaData.addParam("hide_nav_bar", new BooleanParam(Boolean.valueOf(value5.booleanValue())), true);
                    }
                    if (new BooleanParam(schemaData, "hide_web_progress", null).getValue() != null) {
                        schemaData.addParam("webview_progress_bar", new BooleanParam(Boolean.valueOf(!r0.booleanValue())), true);
                    }
                    if (Intrinsics.areEqual(new BooleanParam(schemaData, "hide_status_bar", null).getValue(), bool2)) {
                        schemaData.addParam("trans_status_bar", new BooleanParam(bool2), false);
                        schemaData.removeParam("hide_status_bar");
                    }
                    Boolean value6 = new BooleanParam(schemaData, "input_adjust_pan", null).getValue();
                    if (value6 != null) {
                        schemaData.addParam("is_adjust_pan", new BooleanParam(Boolean.valueOf(value6.booleanValue())), true);
                    } else {
                        schemaData.addParam("is_adjust_pan", new BooleanParam(Boolean.FALSE), false);
                    }
                    Boolean value7 = new BooleanParam(schemaData, "show_load_anim", null).getValue();
                    if (value7 != null) {
                        schemaData.addParam("show_loading", new BooleanParam(Boolean.valueOf(value7.booleanValue())), true);
                    }
                    schemaData.addParam("ad_block", new BooleanParam(bool2), false);
                    schemaData.addParam("intercept_request", new BooleanParam(bool2), false);
                    if (Intrinsics.areEqual(schemaData.getScheme(), "bullet") && Intrinsics.areEqual(schemaData.getHost(), "bullet")) {
                        return true;
                    }
                    if (!Intrinsics.areEqual(schemaData.getScheme(), "http") && !Intrinsics.areEqual(schemaData.getScheme(), "https")) {
                        Boolean value8 = new BooleanParam(schemaData, "should_append_common_param", null).getValue();
                        if (value8 != null) {
                            boolean zBooleanValue2 = value8.booleanValue();
                            schemaData.addParam("append_common_params", new BooleanParam(Boolean.valueOf(zBooleanValue2)), true);
                            if (zBooleanValue2 && (str = schemaData.getQueryItems().get("url")) != null && str.length() != 0 && (strLIZIZ = C21593519Vy.LIZIZ(str)) != null) {
                                Set<String> queryParameterNames = Uri.parse(str).getQueryParameterNames();
                                if (queryParameterNames != null && !queryParameterNames.isEmpty()) {
                                    strLIZIZ = StringsKt__StringsJVMKt.replaceFirst$default(strLIZIZ, "?", "&", false, 4, (Object) null);
                                }
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(str);
                                sb.append(strLIZIZ);
                                schemaData.addParam("url", new UrlParam(Uri.parse(StringBuilderCache.release(sb))), true);
                            }
                        }
                    } else {
                        schemaData.addParam("url", new UrlParam(schemaData.getOriginUrl()), true);
                    }
                    String str2 = schemaData.getQueryItems().get("url");
                    if (str2 != null && AnnieX.INSTANCE.enablePia(str2)) {
                        schemaData.addParam("__x_param_pia", new BooleanParam(bool2), false);
                    }
                    schemaData.setScheme("bullet");
                    schemaData.setPath("bullet");
                    return true;
                }
            });
            initializeConfig.setSchemaConfig(globalSchemaConfig);
            initializeConfig.setPageConfig(new PageConfig(SearchSynthesisBulletActivity.class));
            initializeConfig.addService(IWebGlobalConfigService.class, new SearchWebGlobalConfigService());
            SccConfig.Builder builder = new SccConfig.Builder();
            builder.enableScc(((Boolean) SearchSccEnableSetting.LIZ.getValue()).booleanValue());
            SccConfig sccConfigBuild = builder.build();
            HybridSecureConfig.Builder builder2 = new HybridSecureConfig.Builder();
            builder2.sccConfig(sccConfigBuild);
            initializeConfig.setSecureConfig(builder2.build());
            BulletSdk.INSTANCE.init(initializeConfig);
            C1181120gjT.LIZLLL("SearchBulletRegister", "init with config bid=search_synthesis");
        }
    }
}
