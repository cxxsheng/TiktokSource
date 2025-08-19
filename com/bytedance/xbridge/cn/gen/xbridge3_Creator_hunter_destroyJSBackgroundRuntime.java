package com.bytedance.xbridge.cn.gen;

import X.AbstractC517870KCo;
import androidx.collection.RenamedLruCache;
import com.bytedance.ies.ugc.aweme.hunter.background_js.BackgroundRuntimeState;
import com.bytedance.ies.ugc.aweme.hunter.background_js.cache_pool.HunterBackgroundRuntimeCachePool;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.lynx.tasm.LynxBackgroundRuntime;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.Reference;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes5.dex */
public class xbridge3_Creator_hunter_destroyJSBackgroundRuntime {
    public static IDLXBridgeMethod create() {
        return new AbstractC517870KCo() { // from class: X.0KF6
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                String str;
                InterfaceC517880KCp params = (InterfaceC517880KCp) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                String containerId = params.getContainerID();
                HunterBackgroundRuntimeCachePool hunterBackgroundRuntimeCachePool = C1GSL.LIZ;
                Intrinsics.checkNotNullParameter(containerId, "containerId");
                HunterBackgroundRuntimeCachePool hunterBackgroundRuntimeCachePool2 = C1GSL.LIZ;
                hunterBackgroundRuntimeCachePool2.getClass();
                Iterator it = ((RenamedLruCache) hunterBackgroundRuntimeCachePool2.LIZ.getValue()).snapshot().values().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    final C1GSN c1gsn = (C1GSN) ((Reference) it.next()).get();
                    if (c1gsn != null) {
                        str = c1gsn.b;
                    } else {
                        str = null;
                    }
                    if (Intrinsics.areEqual(str, containerId)) {
                        if (c1gsn != null) {
                            c1gsn.LIZIZ("__runtimeDestroy", null);
                            c1gsn.k = BackgroundRuntimeState.DESTROY;
                            ThreadUtils.LIZJ(PageSessionHandleDelay.DEFAULT, new Runnable() { // from class: X.0KF7
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    LynxBackgroundRuntime lynxBackgroundRuntime = c1gsn.a;
                                    if (lynxBackgroundRuntime != null) {
                                        lynxBackgroundRuntime.destroy();
                                    }
                                }
                            });
                        }
                    }
                }
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC517890KCq.class)), null, 2, null);
            }
        };
    }
}
