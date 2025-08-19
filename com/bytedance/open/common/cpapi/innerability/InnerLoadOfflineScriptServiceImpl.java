package com.bytedance.open.common.cpapi.innerability;

import android.app.Application;
import android.util.Log;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.cpapi.impl.handler.innerability.LoadOfflineScriptResultCallback;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.jsbridge.JsRuntime;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.offlinezip.OfflineZipFileHelper;
import com.tt.miniapp.offlinezip.OfflineZipManager;
import com.tt.miniapp.offlinezip.OnOfflineResourceCheckAvailableListener;
import java.io.File;
import java.io.FileNotFoundException;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONArray;

/* loaded from: classes30.dex */
public final class InnerLoadOfflineScriptServiceImpl extends InnerLoadOfflineScriptService {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InnerLoadOfflineScriptServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.open.common.cpapi.innerability.InnerLoadOfflineScriptService
    public void loadOfflineScript(final String moduleName, final JSONArray packageNames, final LoadOfflineScriptResultCallback loadOfflineScriptResultCallback) {
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(packageNames, "packageNames");
        Intrinsics.checkNotNullParameter(loadOfflineScriptResultCallback, "loadOfflineScriptResultCallback");
        final Application applicationContext = getAppContext().getApplicationContext();
        OfflineZipManager.INSTANCE.loadOfflineResource(applicationContext, moduleName, "micro_game", new OnOfflineResourceCheckAvailableListener() { // from class: com.bytedance.open.common.cpapi.innerability.InnerLoadOfflineScriptServiceImpl.loadOfflineScript.1
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v11, types: [T, java.io.File] */
            /* JADX WARN: Type inference failed for: r0v23, types: [T, java.io.File] */
            @Override // com.tt.miniapp.offlinezip.OnOfflineResourceCheckAvailableListener
            public final void onComplete(boolean z) {
                if (!z) {
                    LoadOfflineScriptResultCallback loadOfflineScriptResultCallback2 = loadOfflineScriptResultCallback;
                    LoadOfflineScriptResultCallback.LoadOfflineScriptError loadOfflineScriptError = LoadOfflineScriptResultCallback.LoadOfflineScriptError.MODULE_DOWNLOAD_FAILED;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("module ");
                    sb.append(moduleName);
                    sb.append(" download failed");
                    loadOfflineScriptResultCallback2.LIZIZ(loadOfflineScriptError, StringBuilderCache.release(sb));
                    return;
                }
                File offlineDir = OfflineZipFileHelper.INSTANCE.getOfflineDir(applicationContext);
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                JsRuntime orNull = ((JsRuntimeService) this.getAppContext().getService(JsRuntimeService.class)).loadJsRuntime().getOrNull();
                if (orNull == null) {
                    loadOfflineScriptResultCallback.LIZ("jsRuntime == null");
                    return;
                }
                int length = packageNames.length();
                for (int i = 0; i < length; i++) {
                    String string = packageNames.get(i).toString();
                    ?? file = new File(offlineDir, string);
                    objectRef.element = file;
                    if (!file.exists()) {
                        String absolutePath = ((File) objectRef.element).getAbsolutePath();
                        Intrinsics.checkNotNullExpressionValue(absolutePath, "file.absolutePath");
                        if (!orNull.isJsFileExeSuc(absolutePath)) {
                            LoadOfflineScriptResultCallback loadOfflineScriptResultCallback3 = loadOfflineScriptResultCallback;
                            LoadOfflineScriptResultCallback.LoadOfflineScriptError loadOfflineScriptError2 = LoadOfflineScriptResultCallback.LoadOfflineScriptError.MODULE_FILE_NOT_EXISTS;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("module file ");
                            sb2.append(string);
                            sb2.append(" not exists");
                            loadOfflineScriptResultCallback3.LIZIZ(loadOfflineScriptError2, StringBuilderCache.release(sb2));
                            return;
                        }
                    }
                }
                final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                int length2 = packageNames.length();
                for (int i2 = 0; i2 < length2; i2++) {
                    String string2 = packageNames.get(i2).toString();
                    objectRef.element = new File(offlineDir, string2);
                    objectRef2.element = null;
                    Chain<Object> chainCreate = Chain.Companion.create();
                    chainCreate.runOnAsync();
                    chainCreate.join(new ALambdaS587S0200000_11(orNull, (JsRuntime) objectRef, (Ref.ObjectRef<File>) 151)).certain(new Function3<Flow, Throwable, Throwable, Unit>() { // from class: com.bytedance.open.common.cpapi.innerability.InnerLoadOfflineScriptServiceImpl$loadOfflineScript$1$onComplete$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(Flow flow, Throwable th, Throwable th2) {
                            Flow certain = flow;
                            Throwable th3 = th;
                            Throwable th4 = th2;
                            Intrinsics.checkNotNullParameter(certain, "$this$certain");
                            Ref.ObjectRef<Throwable> objectRef3 = objectRef2;
                            T t2 = th3;
                            if (th3 == null) {
                                t2 = th4;
                            }
                            objectRef3.element = t2;
                            return Unit.INSTANCE;
                        }
                    }).getOrNull();
                    T t2 = objectRef2.element;
                    if (t2 != 0) {
                        if (t2 instanceof FileNotFoundException) {
                            LoadOfflineScriptResultCallback loadOfflineScriptResultCallback4 = loadOfflineScriptResultCallback;
                            LoadOfflineScriptResultCallback.LoadOfflineScriptError loadOfflineScriptError3 = LoadOfflineScriptResultCallback.LoadOfflineScriptError.MODULE_FILE_NOT_EXISTS;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("module file ");
                            sb3.append(string2);
                            sb3.append(" not exists");
                            loadOfflineScriptResultCallback4.LIZIZ(loadOfflineScriptError3, StringBuilderCache.release(sb3));
                            return;
                        }
                        loadOfflineScriptResultCallback.LIZ(Log.getStackTraceString((Throwable) t2));
                        return;
                    }
                }
                loadOfflineScriptResultCallback.onSuccess();
            }
        });
    }
}
