package com.tt.miniapp.jsbridge;

import android.content.Context;
import android.util.Log;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sonic.base.service.io.ISonicResolver;
import com.bytedance.unisus.bridge.UniBridge;
import com.bytedance.unisus.unicorn.Unicorn;
import com.bytedance.unisus.uniservice.base_bundle.BaseBundleModel;
import com.tt.frontendapiinterface.ApiCallResultHelper;
import com.tt.miniapp.jsbridge.JsLoaderBase;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS142S1000000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.ALambdaS94S0100100_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* loaded from: classes4.dex */
public abstract class JscLoader extends JsLoaderBase implements UniBridge {
    public static final Companion Companion = new Companion();
    public static final boolean enableThrow = SettingsDAO.getBoolean(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), false, Settings.BDP_STABILITY_CONFIG, Settings.BdpStabilityConfig.LOAD_SCRIPT_ERROR_ENABLE);

    public static final class Companion {
    }

    public void keyJsLoaded(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
    }

    @Override // com.bytedance.unisus.bridge.UniBridge
    public boolean access(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return ((Boolean) loadPkgReader(path).map(new ALambdaS142S1000000_11(path, 52)).getOrThrow()).booleanValue();
    }

    public final byte[] loadFileNoThrow(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        JsLoaderBase.JsData orThrow = loadPkgFileData(path, true, true).getOrThrow();
        if (orThrow.data != null) {
            String str = orThrow.keyJsPath;
            if (str != null) {
                keyJsLoaded(str);
            }
            return orThrow.data;
        }
        return null;
    }

    @Override // com.bytedance.unisus.bridge.UniBridge
    public byte[] readFile(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return loadPkgFileData(path, true, true).getOrThrow().data;
    }

    @Override // com.bytedance.unisus.bridge.UniBridge
    public byte[] loadFile(String path) {
        int code;
        Intrinsics.checkNotNullParameter(path, "path");
        JsLoaderBase.JsData orThrow = loadPkgFileData(path, true, true).getOrThrow();
        if (orThrow.data != null) {
            String str = orThrow.keyJsPath;
            if (str != null) {
                keyJsLoaded(str);
            }
            return orThrow.data;
        }
        if (enableThrow) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("var err = new Error('");
            sb.append(orThrow.msg);
            sb.append("'); err.code=");
            JsLoaderBase.LoadScriptErrorCode loadScriptErrorCode = orThrow.errorCode;
            if (loadScriptErrorCode != null) {
                code = loadScriptErrorCode.getCode();
            } else {
                code = -1;
            }
            sb.append(code);
            sb.append("; throw err;");
            byte[] bytes = StringBuilderCache.release(sb).getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            return bytes;
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JscLoader(Context context, BaseBundleModel baseBundle) {
        super(context, baseBundle);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(baseBundle, "baseBundle");
    }

    public final void load(String path, ISonicResolver resolver) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(resolver, "resolver");
        BdpLogger.i("JsLoader", "loader_load: ", path);
        asyncLoadPkgFile(path).map(new ALambdaS948S0100000_11(resolver, 564)).start();
    }

    public final void loadUrl(String path, ISonicResolver resolver) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(resolver, "resolver");
        BdpLogger.i("JsLoader", "loader_loadUrl: ", path);
        asyncLoadUrl(path).map(new ALambdaS948S0100000_11(resolver, 565)).start();
    }

    @Override // com.bytedance.unisus.bridge.UniBridge
    public void loadFileAsync(String path, final long j) {
        Intrinsics.checkNotNullParameter(path, "path");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LoadScriptAsync ：");
        sb.append(path);
        BdpLogger.i("JsLoaderBase", StringBuilderCache.release(sb));
        Chain<N> map = loadPkgFileData(path, false, false).map(new ALambdaS94S0100100_11(j, this, 7));
        final Function2<Flow, Throwable, Unit> function2 = new Function2<Flow, Throwable, Unit>() { // from class: com.tt.miniapp.jsbridge.JscLoader.loadFileAsync.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Flow flow, Throwable th) {
                Throwable it = th;
                Intrinsics.checkNotNullParameter(flow, "$this$catch");
                Intrinsics.checkNotNullParameter(it, "it");
                BdpLogger.e("JsLoaderBase", Log.getStackTraceString(it));
                Unicorn.OnLoad(j, JsLoaderBase.LoadScriptErrorCode.INTERNAL_ERROR.getCode(), null, ApiCallResultHelper.generateThrowableExtraInfo(it));
                return Unit.INSTANCE;
            }
        };
        map.catchJava(Throwable.class, new ICnCall() { // from class: com.tt.miniapp.jsbridge.JscLoader$loadFileAsync$$inlined$catch$1
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final R call(Throwable param, Flow flow) {
                Function2 function22 = function2;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return (R) function22.invoke(flow, param);
            }
        }).start();
    }
}
