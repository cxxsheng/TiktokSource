package com.ss.android.ugc.aweme.im.document.proxy;

import X.C2376081Ht5;
import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import com.bd.im.model.IReaderViewProxy;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.im.document.api.DocumentServiceEmptyImpl;
import com.ss.android.ugc.aweme.im.document.api.IDocumentProxyService;
import com.ss.android.ugc.aweme.im.document.api.IDocumentService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.io.File;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS10S0101100_12;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class DocumentProxyServiceImpl implements IDocumentProxyService {
    public static volatile DocumentProxyServiceImpl LIZ;

    public static DocumentProxyServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (DocumentProxyServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new DocumentProxyServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.document.api.IDocumentProxyService
    public final List<String> LIZ() {
        AhaUtil.Companion.getClass();
        File fileLIZJ = C2376081Ht5.LIZJ();
        Intrinsics.checkNotNull(fileLIZJ);
        return CollectionsKt__CollectionsJVMKt.listOf(new File(fileLIZJ, "/im/document/").getAbsolutePath());
    }

    @Override // com.ss.android.ugc.aweme.im.document.api.IDocumentProxyService
    public final IReaderViewProxy createReaderView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        IDocumentService iDocumentService = (IDocumentService) ServiceManagerExt.getOrDowngrade(serviceManager, Reflection.getOrCreateKotlinClass(IDocumentService.class));
        if (iDocumentService != null) {
            return iDocumentService.createReaderView(context);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.document.api.IDocumentProxyService
    public final void ensureDocumentPlugin(Function0<Unit> function0, Function0<Unit> function02, boolean z) {
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        if (ServiceManagerExt.getOrDowngrade(serviceManager, Reflection.getOrCreateKotlinClass(IDocumentService.class)) != null && (!(r0 instanceof DocumentServiceEmptyImpl))) {
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        ALambdaS843S0100000_12 aLambdaS843S0100000_12 = new ALambdaS843S0100000_12(function0, (Function0<Unit>) 126);
        ALambdaS843S0100000_12 aLambdaS843S0100000_122 = new ALambdaS843S0100000_12(function02, (Function0<Unit>) NitaOptAB.OPEN_ALL);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mode=");
        sb.append(3);
        IMLog.i(StringBuilderCache.release(sb));
        if (com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt.getOrNull((Class<Object>) IDocumentService.class) != null && (!(r1 instanceof DocumentServiceEmptyImpl))) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("mode=");
            sb2.append(3);
            sb2.append(" service already exist");
            IMLog.i(StringBuilderCache.release(sb2));
            aLambdaS843S0100000_12.invoke();
            return;
        }
        AsyncService asyncServiceFrom = AsyncService.Companion.from(IDocumentService.class);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("document_plugin_load_start", new JSONObject(), "com.ss.android.ugc.aweme.im.document.proxy.DocumentPluginProxy", "com.ss.android.ugc.aweme.im.document.proxy.DocumentPluginProxy", "ensurePluginService", "(ILkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Z)V", "0");
        if (z) {
            asyncServiceFrom.setSilentInstall(false);
        } else {
            Activity topActivity = ActivityStack.getTopActivity();
            if (topActivity != null) {
                asyncServiceFrom.withDialog(topActivity);
                IMLog.i("withDialog");
            }
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        asyncServiceFrom.execute(new ALambdaS10S0101100_12(3, (int) aLambdaS843S0100000_12, (Function0<Unit>) jElapsedRealtime, 1L)).onFailure(new ALambdaS10S0101100_12(3, (int) aLambdaS843S0100000_122, (Function0<Unit>) jElapsedRealtime, 2L));
    }
}
