package com.bytedance.minigame.webglgame.loader;

import X.AbstractC481060Imz;
import X.C472290IXg;
import X.C481050Imy;
import X.C481240InH;
import X.C482810Ipo;
import android.content.Context;
import android.content.pm.PackageInfo;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.language.LocaleManager;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.engine.GameEngineType;
import com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility;
import com.bytedance.minigame.webglgame.model.UnityJsModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.he.jsbinding.JsEngine;
import com.he.jsbinding.JsObject;
import com.he.jsbinding.JsScopedContext;
import com.minigame.merge.miniapp.jsbridge.TMGRuntime;
import com.minigame.merge.miniapphost.ubasicbase.stark.common.engine.GameEngineVersion;
import com.tt.miniapp.jsbridge.JsRuntime;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes4.dex */
public final class StarkLoader {
    public static final StarkLoader INSTANCE = new StarkLoader();

    private final String getGameVersion(String str) {
        boolean z;
        PackageInfo packageInfoLIZ;
        if (str.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z && (packageInfoLIZ = C481240InH.LIZ(str)) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getGameVersion ");
            sb.append(packageInfoLIZ.versionName);
            BdpLogger.d("StarkLoader", StringBuilderCache.release(sb));
            return packageInfoLIZ.versionName;
        }
        BdpLogger.e("StarkLoader", "getGameVersion failed");
        return "";
    }

    public final Chain<Throwable> registerSCPreloadSwitch(TMGRuntime jsRuntime, final boolean z) {
        Intrinsics.checkNotNullParameter(jsRuntime, "jsRuntime");
        return jsRuntime.exeInJsc("registerSCPreloadSwitch", new JsEngine.ScopeCallback() { // from class: com.bytedance.minigame.webglgame.loader.StarkLoader.registerSCPreloadSwitch.1
            @Override // com.he.jsbinding.JsEngine.ScopeCallback
            public final void run(JsScopedContext jsScopedContext) {
                JsObject jsObjectGlobal = jsScopedContext.global();
                JsObject jsObjectCreateObject = jsScopedContext.createObject();
                if (z) {
                    jsObjectCreateObject.set("enablePreload", ProfileManager.VERSION);
                } else {
                    jsObjectCreateObject.set("enablePreload", "0");
                }
                jsObjectGlobal.set("preSCConfig", jsObjectCreateObject);
            }
        });
    }

    public final void registerNativeSCConfigForMixEngine(JsScopedContext ctx, MetaInfo miniAppMetaInfo) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(miniAppMetaInfo, "miniAppMetaInfo");
        JsObject jsObjectGlobal = ctx.global();
        JsObject jsObjectCreateObject = ctx.createObject();
        jsObjectCreateObject.set("scVersion", "4.0.0");
        String strOptString = miniAppMetaInfo.getOriginData().optString("version_state_json");
        if (strOptString == null) {
            strOptString = "";
        }
        jsObjectCreateObject.set("versionStateJson", strOptString);
        String mixSettings = miniAppMetaInfo.getOriginData().optString("mix_settings", "");
        Intrinsics.checkNotNullExpressionValue(mixSettings, "mixSettings");
        if (mixSettings.length() > 0) {
            jsObjectCreateObject.set("mixSettingsJson", mixSettings);
        }
        if (jsObjectGlobal != null) {
            jsObjectGlobal.set("nativeSCConfig", jsObjectCreateObject);
        }
    }

    @JvmStatic
    public static final void registerSCGlobalConfig(Context context, MiniAppFileDao fileDao, IMglGameEngineAbility gameEngine, TMGRuntime target, JsScopedContext ctx) throws SecurityException {
        boolean z;
        String str;
        String string;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        Intrinsics.checkNotNullParameter(gameEngine, "gameEngine");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        JsObject jsObjectGlobal = ctx.global();
        JsObject ttJSCore = ctx.createObject();
        JsRuntime.Companion companion = JsRuntime.Companion;
        Intrinsics.checkNotNullExpressionValue(ttJSCore, "ttJSCore");
        companion.registerFuntions2Js(ctx, ttJSCore, target.jsBridge);
        jsObjectGlobal.set("ttJSCore", ttJSCore);
        ctx.createFunction(target, TMGRuntime.class.getDeclaredMethod("starkPrint", String.class));
        jsObjectGlobal.set("starkPrint");
        try {
            string = jsObjectGlobal.getObject("loadScript").toString();
            Intrinsics.checkNotNullExpressionValue(string, "obj.toString()");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.web4.loa.sta29", "regscglcon", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (StringsKt__StringsJVMKt.startsWith$default(string, "function", false, 2, null)) {
            z = true;
        } else {
            z = false;
        }
        if (C472290IXg.LIZIZ.LIZJ == GameEngineVersion.UnityWebGL_Unity2019_4_4_LTS) {
            str = "UnityWebgl";
        } else if (C472290IXg.LIZIZ.LIZJ == GameEngineVersion.GodotWebGL_3_x) {
            str = "GodotWebgl";
        } else {
            str = "UnityNative";
        }
        jsObjectGlobal.set("unityGameType", str);
        jsObjectGlobal.set("gameEngineType", str);
        if (!z) {
            BdpLogger.i("StarkLoader", "set global loadScript function");
            ctx.createFunction(target, TMGRuntime.class.getDeclaredMethod("loadScript", String.class));
            jsObjectGlobal.set("loadScript");
        }
        if (gameEngine.getEngineType() == GameEngineType.HELIUM) {
            try {
                jsObjectGlobal.set("__sc_define__", jsObjectGlobal.getObject("define"));
                jsObjectGlobal.set("__sc_require__", jsObjectGlobal.getObject("require"));
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.mi.web4.loa.sta29", "regscglcon", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        if (!C482810Ipo.LJ()) {
            INSTANCE.registerNativeSCConfig(ctx, gameEngine, fileDao, jsObjectGlobal, null);
        }
    }

    public final void registerNativeSCConfig(JsScopedContext ctx, IMglGameEngineAbility gameEngine, MiniAppFileDao fileDao, JsObject jsObject, UnityJsModel unityJsModel) {
        String strName;
        String nativeApkPath;
        SchemaInfo.VersionType versionType;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(gameEngine, "gameEngine");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        if (jsObject == null) {
            jsObject = ctx.global();
        }
        JsObject jsObjectCreateObject = ctx.createObject();
        jsObjectCreateObject.set("platform", "android");
        jsObjectCreateObject.set("engineType", gameEngine.getEngineType().toString());
        jsObjectCreateObject.set("scVersion", "4.0.0");
        jsObjectCreateObject.set("appId", fileDao.metaInfo.appId);
        jsObjectCreateObject.set("appName", fileDao.metaInfo.appName);
        jsObjectCreateObject.set("iconUrl", fileDao.metaInfo.icon);
        SchemaInfo schemaInfo = fileDao.schema;
        if (schemaInfo == null || (versionType = schemaInfo.getVersionType()) == null || (strName = versionType.name()) == null) {
            SchemaInfo.VersionType versionType2 = SchemaInfo.VersionType.current;
            if (versionType2 != null) {
                strName = versionType2.name();
            } else {
                strName = null;
            }
        }
        jsObjectCreateObject.set("versionType", strName);
        jsObjectCreateObject.set("appExtJson", fileDao.metaInfo.appExtraJson);
        String strOptString = fileDao.metaInfo.getOriginData().optString("version_state_json");
        String str = "";
        if (strOptString == null) {
            strOptString = "";
        }
        jsObjectCreateObject.set("versionStateJson", strOptString);
        jsObjectCreateObject.set("orientation", fileDao.metaInfo.isLandScape ? 1 : 0);
        jsObjectCreateObject.set("androidSDKVersion", "6.12.0");
        if (C472290IXg.LIZIZ.LIZJ != GameEngineVersion.UnityWebGL_Unity2019_4_4_LTS || !C482810Ipo.LJ()) {
            if (unityJsModel != null && (nativeApkPath = unityJsModel.getNativeApkPath()) != null) {
                str = nativeApkPath;
            }
            jsObjectCreateObject.set("gameVersion", getGameVersion(str));
        }
        Map<String, AbstractC481060Imz> map = C481050Imy.LIZ;
        GameEngineVersion gameEngineVersion = C472290IXg.LIZIZ(fileDao).LIZJ;
        MiniAppMetaInfo miniAppMetaInfo = fileDao.metaInfo;
        jsObjectCreateObject.set("userDataDir", C481050Imy.LJIILJJIL(gameEngineVersion, miniAppMetaInfo.appId, miniAppMetaInfo.version, miniAppMetaInfo.getVersionType().name()));
        Locale currentLocale = LocaleManager.getInst().getCurrentLocale(BdpBaseApp.getApplication().getApplicationContext());
        if (currentLocale != null) {
            jsObjectCreateObject.set("lang", currentLocale.getLanguage());
        }
        if (jsObject != null) {
            jsObject.set("nativeSCConfig", jsObjectCreateObject);
        }
        BdpLogger.i("StarkLoader", "set nativeSCConfig over");
    }
}
