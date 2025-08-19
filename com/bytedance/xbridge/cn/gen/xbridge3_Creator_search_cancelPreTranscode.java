package com.bytedance.xbridge.cn.gen;

import X.C0K8F;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.ss.android.ugc.aweme.bullet.VideoPreTranscodeHelper;
import com.ss.android.ugc.aweme.discover.ui.search.jsbridge.xbridge.idl_bridges.ClearCacheType;
import com.ss.android.ugc.aweme.discover.ui.search.jsbridge.xbridge.idl_bridges.TranscodeType;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public class xbridge3_Creator_search_cancelPreTranscode {
    public static IDLXBridgeMethod create() {
        return new C0K8F() { // from class: X.0Vdk
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                ClearCacheType clearCacheType;
                IKitViewService iKitViewService;
                C0K8H params = (C0K8H) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                String url = params.getUrl();
                String type = params.getType();
                Number clearCacheType2 = params.getClearCacheType();
                if (Intrinsics.areEqual(type, TranscodeType.VIDEO.getValue())) {
                    VideoPreTranscodeHelper videoPreTranscodeHelper = VideoPreTranscodeHelper.LIZ;
                    C0UJY c0ujy = ClearCacheType.Companion;
                    int iIntValue = clearCacheType2.intValue();
                    c0ujy.getClass();
                    if (iIntValue != 1) {
                        if (iIntValue != 2) {
                            clearCacheType = ClearCacheType.UNKNOWN;
                        } else {
                            clearCacheType = ClearCacheType.ALL;
                        }
                    } else {
                        clearCacheType = ClearCacheType.CURRENT;
                    }
                    Intrinsics.checkNotNullParameter(url, "url");
                    Intrinsics.checkNotNullParameter(clearCacheType, "clearCacheType");
                    int i = C0UJX.LIZ[clearCacheType.ordinal()];
                    if (i != 1) {
                        if (i == 2) {
                            VideoPreTranscodeHelper.LIZ();
                            return;
                        }
                        return;
                    }
                    VideoPreTranscodeHelper.LIZJ.remove(url);
                    VideoPreTranscodeHelper.LIZLLL = false;
                    ConcurrentHashMap<String, WeakReference<IKitViewService>> concurrentHashMap = VideoPreTranscodeHelper.LJ;
                    WeakReference<IKitViewService> weakReference = concurrentHashMap.get(url);
                    if (weakReference != null && (iKitViewService = weakReference.get()) != null) {
                        IKitViewService.DefaultImpls.destroy$default(iKitViewService, false, 1, null);
                    }
                    concurrentHashMap.remove(url);
                }
            }
        };
    }
}
