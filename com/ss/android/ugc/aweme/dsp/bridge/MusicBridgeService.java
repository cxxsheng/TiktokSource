package com.ss.android.ugc.aweme.dsp.bridge;

import X.C535620Ksn;
import X.C535660Ksr;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.ss.android.sdk.webview.DMTJsBridge;
import com.ss.android.ugc.aweme.bridge.IMusicBridgeService;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class MusicBridgeService implements IMusicBridgeService {
    public static MusicBridgeService LIZJ() {
        return new MusicBridgeService();
    }

    @Override // com.ss.android.ugc.aweme.bridge.IMusicBridgeService
    public final List<IBridgeMethod> LIZIZ(ContextProviderFactory contextProviderFactory) {
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        return CollectionsKt__CollectionsKt.mutableListOf(new C535620Ksn(contextProviderFactory));
    }

    @Override // com.ss.android.ugc.aweme.bridge.IMusicBridgeService
    public final List LIZ(DMTJsBridge dMTJsBridge, WeakReference weakReference) {
        IESJsBridge iesJsBridge;
        Pair[] pairArr = new Pair[1];
        if (dMTJsBridge != null) {
            iesJsBridge = dMTJsBridge.getIesJsBridge();
        } else {
            iesJsBridge = null;
        }
        pairArr[0] = TuplesKt.to("audioSelection", new C535660Ksr(weakReference, iesJsBridge));
        return CollectionsKt__CollectionsKt.mutableListOf(pairArr);
    }
}
