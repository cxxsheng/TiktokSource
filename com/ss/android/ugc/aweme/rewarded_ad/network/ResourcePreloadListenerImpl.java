package com.ss.android.ugc.aweme.rewarded_ad.network;

import X.C1033090csi;
import X.InterfaceC1545710qDW;
import com.ss.android.excitingvideo.IResourcePreloadListener;
import com.ss.android.ugc.aweme.ad.preload.AdLandPagePreloadServiceImpl;
import com.ss.android.ugc.aweme.ad.preload.IAdLandPagePreloadService;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class ResourcePreloadListenerImpl implements IResourcePreloadListener {
    @Override // com.ss.android.excitingvideo.IResourcePreloadListener
    public void preload(String str, List<String> list) {
        InterfaceC1545710qDW interfaceC1545710qDWLIZIZ;
        String strLJIILJJIL;
        if (list != null && !list.isEmpty()) {
            if (Intrinsics.areEqual(str, "type_micro")) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    MiniAppServiceProxy.inst().getService().preloadMiniApp((String) it.next());
                }
            } else if (Intrinsics.areEqual(str, "type_native_site") && (interfaceC1545710qDWLIZIZ = C1033090csi.LIZ.LIZIZ()) != null) {
                IAdLandPagePreloadService iAdLandPagePreloadServiceLJIILL = AdLandPagePreloadServiceImpl.LJIILL();
                if (iAdLandPagePreloadServiceLJIILL != null) {
                    strLJIILJJIL = iAdLandPagePreloadServiceLJIILL.LJIILJJIL("lynx_feed");
                } else {
                    strLJIILJJIL = null;
                }
                interfaceC1545710qDWLIZIZ.LIZLLL(strLJIILJJIL, "lynx_feed", list);
            }
        }
    }
}
