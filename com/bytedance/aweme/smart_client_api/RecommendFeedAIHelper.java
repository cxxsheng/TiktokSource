package com.bytedance.aweme.smart_client_api;

import X.C1021120cZP;
import X.C1021150cZS;
import X.InterfaceC19897412mP;
import android.os.Handler;
import android.util.LruCache;
import com.GlobalProxyLancet;
import com.bytedance.aweme.smart_client_api.experiment.SmartClientExperiment;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes36.dex */
public final class RecommendFeedAIHelper {
    public static C1021120cZP LIZJ;
    public static C1021120cZP LIZLLL;
    public static int LJ;
    public static String LJFF;
    public static String LJIIIIZZ;
    public static InterfaceC19897412mP LJIIIZ;
    public static final RecommendFeedAIHelper LIZ = new RecommendFeedAIHelper();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((RecommendFeedAIHelper$mHandler$2) new Function0<Handler>() { // from class: com.bytedance.aweme.smart_client_api.RecommendFeedAIHelper$mHandler$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Handler invoke() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "RecommendFeedAIHelper$mHandler$2_invoke");
            return transmitHandler;
        }
    });
    public static final List<C1021150cZS> LJI = new ArrayList();
    public static final HashMap<String, C1021150cZS> LJII = new HashMap<>();
    public static final LruCache<String, String> LJIIJ = new LruCache<>(SmartClientExperiment.INSTANCE.getParamsDropGidsLimitCount());
    public static final HashSet<String> LJIIJJI = new HashSet<>();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:60:0x011b  */
    /* JADX WARN: Type inference failed for: r0v39, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v40, types: [T, java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(final int r18, final com.ss.android.ugc.aweme.feed.model.Aweme r19, java.util.List r20, final X.C13WN r21) {
        /*
            Method dump skipped, instructions count: 409
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.aweme.smart_client_api.RecommendFeedAIHelper.LIZ(int, com.ss.android.ugc.aweme.feed.model.Aweme, java.util.List, X.13WN):void");
    }
}
