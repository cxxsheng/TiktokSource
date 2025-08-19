package com.ss.android.ugc.aweme.discover.preload;

import X.C1181130gjU;
import X.C1212940hYn;
import X.C1213260hZJ;
import X.C20029113Ig;
import X.InterfaceC1213290hZM;
import X.InterfaceC1213300hZN;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.model.PreloadPage;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class LifePagePreloadManager {
    public static final Lazy<LifePagePreloadManager> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(208));
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(209));

    public final void LIZ(FragmentActivity activity, ArrayList preloadInfoList) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(preloadInfoList, "preloadInfoList");
        Iterator it = preloadInfoList.iterator();
        while (it.hasNext()) {
            C1212940hYn c1212940hYn = (C1212940hYn) it.next();
            InterfaceC1213300hZN interfaceC1213300hZNLIZ = ((InterfaceC1213290hZM) this.LIZ.getValue()).LIZ(c1212940hYn.LIZ);
            Map<PreloadPage, Class<? extends C20029113Ig>> map = C1213260hZJ.LIZ;
            PreloadPage page = c1212940hYn.LIZ;
            Intrinsics.checkNotNullParameter(page, "page");
            Class cls = (Class) ((LinkedHashMap) C1213260hZJ.LIZ).get(page);
            if (cls == null) {
                C1181130gjU.LIZIZ("LifePagePreloadManager", "preloadParams is null，预加载参数类型未注册", null);
                return;
            }
            try {
                C20029113Ig c20029113Ig = (C20029113Ig) GsonUtil.fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(c1212940hYn.LIZIZ), cls);
                Intrinsics.checkNotNull(c20029113Ig);
                interfaceC1213300hZNLIZ.LIZ(activity, c20029113Ig);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.pre1.LifePagePreloadManager", "preloadPage", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("parse ");
                sb.append(cls.getSimpleName());
                sb.append(" error");
                C1181130gjU.LIZIZ("LifePagePreloadManager", StringBuilderCache.release(sb), null);
                return;
            }
        }
    }
}
