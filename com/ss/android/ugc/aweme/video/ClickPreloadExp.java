package com.ss.android.ugc.aweme.video;

import X.C01KS;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.utils.ListUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.video.preload.model.PreloadTask;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("click_preload_config")
/* loaded from: classes.dex */
public final class ClickPreloadExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ClickPreloadExp$expVal$2) new Function0<List<? extends PreloadTask>>() { // from class: com.ss.android.ugc.aweme.video.ClickPreloadExp$expVal$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<? extends PreloadTask> invoke() {
            C01KS c01ks;
            List<PreloadTask> listLIZ;
            try {
                ABManager aBManager = ABManager.getInstance();
                Lazy lazy = ClickPreloadExp.LIZ;
                c01ks = (C01KS) aBManager.getValueSafely(true, "click_preload_config", 31744, C01KS.class, null);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.vi.ClickPreloadExp$expVal$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Lazy lazy2 = ClickPreloadExp.LIZ;
                c01ks = null;
            }
            if (c01ks != null && (listLIZ = c01ks.LIZ()) != null) {
                return listLIZ;
            }
            return new ArrayList();
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((ClickPreloadExp$isEnable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.video.ClickPreloadExp$isEnable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(!ListUtils.isEmpty((List) ClickPreloadExp.LIZ.getValue()));
        }
    });
}
