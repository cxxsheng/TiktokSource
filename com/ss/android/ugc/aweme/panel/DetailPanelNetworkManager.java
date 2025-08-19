package com.ss.android.ugc.aweme.panel;

import X.C1335610kke;
import X.C1335890kl6;
import X.C2125108Ec;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS110S1200000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class DetailPanelNetworkManager {
    public final Map<String, Disposable> LIZ = new LinkedHashMap();
    public final Map<String, C2125108Ec> LIZIZ = new LinkedHashMap();

    public final void LIZ() {
        Iterator it = ((LinkedHashMap) this.LIZ).entrySet().iterator();
        while (it.hasNext()) {
            Disposable disposable = (Disposable) ((Map.Entry) it.next()).getValue();
            if (disposable != null) {
                disposable.dispose();
            }
        }
        ((LinkedHashMap) this.LIZ).clear();
    }

    public final C2125108Ec LIZIZ(String awemeId) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        if (this.LIZIZ.containsKey(awemeId) && ((LinkedHashMap) this.LIZIZ).get(awemeId) != null) {
            return (C2125108Ec) ((LinkedHashMap) this.LIZIZ).get(awemeId);
        }
        return null;
    }

    public static void LIZJ(String sceneName, C1335890kl6 request, C2125108Ec response) {
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(request, "request");
        C1335610kke.LIZIZ.LIZ(new ALambdaS110S1200000_28(sceneName, request, response, 5));
    }

    /* JADX WARN: Removed duplicated region for block: B:181:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(final com.ss.android.ugc.aweme.feed.model.Aweme r29, com.ss.android.ugc.aweme.feed.param.FeedParam r30, final com.ss.android.ugc.aweme.panel.api.InflowType r31, java.util.Map<java.lang.String, java.lang.String> r32, final kotlin.jvm.functions.Function2<? super X.C2125108Ec, ? super X.C1335890kl6, kotlin.Unit> r33) {
        /*
            Method dump skipped, instructions count: 1107
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.panel.DetailPanelNetworkManager.LIZLLL(com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.feed.param.FeedParam, com.ss.android.ugc.aweme.panel.api.InflowType, java.util.Map, kotlin.jvm.functions.Function2):void");
    }
}
