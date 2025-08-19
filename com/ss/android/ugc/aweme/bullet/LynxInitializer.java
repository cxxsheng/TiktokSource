package com.ss.android.ugc.aweme.bullet;

import X.C1148290fsW;
import X.C1527340pjt;
import X.C1527510pkA;
import X.C1532600psN;
import X.C1532620psP;
import X.C1532640psR;
import X.C1532770pse;
import X.C1792760wdz;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.net.Uri;
import bolts.Task;
import com.bytedance.android.annie.business.lynx.AnnieXLiveLynxGlobalConfigService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.InitializeConfig;
import com.bytedance.ies.bullet.kit.lynx.service.ILynxGlobalConfigService;
import com.bytedance.ies.bullet.lynx.LynxKitService;
import com.bytedance.ies.bullet.lynx.init.LynxConfig;
import com.bytedance.ies.bullet.lynx.init.LynxDevtoolProcessor;
import com.bytedance.ies.bullet.lynx.init.LynxKitBase;
import com.bytedance.ies.bullet.service.base.lynx.ILynxConfig;
import com.bytedance.ies.bullet.service.base.lynx.ILynxKitService;
import com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.kit.nglynx.image.LynxFrescoImageConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.lynx.PitayaLynxModule;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.behavior.ui.canvas.LynxHeliumCanvas;
import com.ss.android.ugc.aweme.bullet.initialize.DefaultLynxGlobalConfigService;
import com.ss.android.ugc.aweme.qrcode.presenter.IScanView;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import m.l.lynx.svs.svsimpl.initialize.LynxBehaviorProvider;

/* loaded from: classes26.dex */
public final class LynxInitializer {
    public static final LynxInitializer INSTANCE = new LynxInitializer();

    public final ILynxConfig getDefaultLynxConfig() {
        FontMode fontMode;
        Float fValueOf;
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        Context applicationContext = appContextManager.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
        Application application = (Application) applicationContext;
        C1532600psN.LIZIZ(application);
        C1532620psP.LIZ = new C1532640psR();
        LynxEnv.inst().addBehavior(new C1532770pse());
        ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
        Float fValueOf2 = null;
        if (iLargeFontModeServiceLIZ != null) {
            fontMode = iLargeFontModeServiceLIZ.getFontMode();
        } else {
            fontMode = null;
        }
        LynxConfig.Builder builder = new LynxConfig.Builder(application);
        builder.LIZ(new C1148290fsW());
        builder.LIZ(new LynxDevtoolProcessor() { // from class: X.02gk
            @Override // com.bytedance.ies.bullet.lynx.init.LynxDevtoolProcessor
            public final boolean redirect(final String str) {
                if (str == null) {
                    return false;
                }
                List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"webcast_lynxview", "webcast_webview"});
                if (!StringsKt__StringsJVMKt.startsWith$default(str, "http", false, 2, null) && !CollectionsKt___CollectionsKt.contains(listListOf, Uri.parse(str).getAuthority())) {
                    return false;
                }
                Task.call(new Callable() { // from class: X.02gj
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        String string;
                        String str2;
                        Activity topActivity = ActivityStack.getTopActivity();
                        boolean z = !topActivity.isFinishing();
                        Object applicationContext2 = topActivity;
                        if (!z) {
                            applicationContext2 = AppContextManager.INSTANCE.getApplicationContext();
                        }
                        String str3 = str;
                        if (str3 != null && StringsKt__StringsJVMKt.startsWith$default(str3, "http", false, 2, null)) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("sslocal://webcast_");
                            if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "template.js", false, 2, (Object) null)) {
                                str2 = "lynxview";
                            } else {
                                str2 = "webview";
                            }
                            sb.append(str2);
                            sb.append("/?url=");
                            sb.append(str);
                            string = StringBuilderCache.release(sb);
                        } else {
                            string = str;
                        }
                        if ((applicationContext2 instanceof IScanView) || !(applicationContext2 instanceof Activity)) {
                            Uri uriBuild = Uri.parse(string);
                            Intrinsics.checkNotNull(uriBuild);
                            if (!Intrinsics.areEqual(SchemaUtilsKt.getQueryParameterSafely(uriBuild, "scan_open"), ProfileManager.VERSION)) {
                                uriBuild = uriBuild.buildUpon().appendQueryParameter("scan_open", ProfileManager.VERSION).build();
                            }
                            string = uriBuild.toString();
                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        }
                        C2249061Cth.LIZLLL();
                        C2249061Cth c2249061Cth = C2249061Cth.LJFF;
                        Intrinsics.checkNotNull(applicationContext2, "null cannot be cast to non-null type android.app.Activity");
                        c2249061Cth.LJI((Activity) applicationContext2, string);
                        return Unit.INSTANCE;
                    }
                }, Task.UI_THREAD_EXECUTOR);
                return true;
            }
        });
        builder.LIZ(new LynxDevtoolProcessor() { // from class: X.02gm
            @Override // com.bytedance.ies.bullet.lynx.init.LynxDevtoolProcessor
            public final boolean redirect(final String str) {
                if (str != null && CollectionsKt___CollectionsKt.contains(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"hunter_lynxview", "hunter_popup"}), Uri.parse(str).getAuthority())) {
                    Task.call(new Callable() { // from class: X.02gl
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            Activity topActivity = ActivityStack.getTopActivity();
                            boolean z = !topActivity.isFinishing();
                            Object applicationContext2 = topActivity;
                            if (!z) {
                                applicationContext2 = AppContextManager.INSTANCE.getApplicationContext();
                            }
                            String string = str;
                            if ((applicationContext2 instanceof IScanView) || !(applicationContext2 instanceof Activity)) {
                                Uri uriBuild = Uri.parse(string);
                                Intrinsics.checkNotNull(uriBuild);
                                if (!Intrinsics.areEqual(SchemaUtilsKt.getQueryParameterSafely(uriBuild, "scan_open"), ProfileManager.VERSION)) {
                                    uriBuild = uriBuild.buildUpon().appendQueryParameter("scan_open", ProfileManager.VERSION).build();
                                }
                                string = uriBuild.toString();
                            }
                            C2249061Cth.LIZLLL();
                            C2249061Cth c2249061Cth = C2249061Cth.LJFF;
                            Intrinsics.checkNotNull(applicationContext2, "null cannot be cast to non-null type android.app.Activity");
                            c2249061Cth.LJI((Activity) applicationContext2, string);
                            return Unit.INSTANCE;
                        }
                    }, Task.UI_THREAD_EXECUTOR);
                    return true;
                }
                return false;
            }
        });
        builder.lynxCanvasConfig(new C1792760wdz(application));
        builder.lynxImageConfig(new LynxFrescoImageConfig(application));
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new Behavior() { // from class: X.0aXt
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext lynxContext) {
                return new LynxHeliumCanvas(lynxContext);
            }
        });
        listMutableListOf.addAll(LynxBehaviorProvider.LIZ(null));
        builder.getClass();
        ((ArrayList) builder.LIZLLL).addAll(listMutableListOf);
        builder.setOuterDevtoolControl(false);
        builder.setDebug(false);
        builder.setCheckPropsSetter(false);
        Map<? extends String, ? extends C1527340pjt> modules = MapsKt__MapsKt.mutableMapOf(new Pair("PTYLynxBridgeModule", new C1527340pjt(PitayaLynxModule.class, String.valueOf(appContextManager.getAppId()))));
        builder.getClass();
        Intrinsics.checkNotNullParameter(modules, "modules");
        builder.LJ.putAll(modules);
        if (fontMode != null) {
            fValueOf = Float.valueOf(fontMode.getFontScale());
        } else {
            fValueOf = null;
        }
        builder.setFontScale(fValueOf);
        if (fontMode != null) {
            fValueOf2 = Float.valueOf(fontMode.getViewZoom());
        }
        builder.getClass();
        LynxKitBase.INSTANCE.getClass();
        LynxKitBase.LJ = fValueOf2;
        return builder.build();
    }

    public final void init(InitializeConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        ILynxConfig lynxConfig = config.getLynxConfig();
        if (lynxConfig == null) {
            lynxConfig = getDefaultLynxConfig();
        }
        config.addService(ILynxKitService.class, new LynxKitService(lynxConfig, null));
        config.addService(ILynxGlobalConfigService.class, new DefaultLynxGlobalConfigService());
    }

    public final void initAnnieX(InitializeConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        config.addService(ILynxKitService.class, new LynxKitService(getDefaultLynxConfig(), new C1527510pkA()));
        config.addService(ILynxGlobalConfigService.class, new AnnieXLiveLynxGlobalConfigService());
    }
}
