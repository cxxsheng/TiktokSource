package com.ss.android.ugc.aweme.feed.danmaku;

import X.C848010X8i;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class DanGlobalInit {
    public static volatile boolean LIZIZ;
    public static final DanGlobalInit LIZ = new DanGlobalInit();
    public static final String LIZJ = (String) PadCommonServiceImpl.LIZJ().LJJIFFI(AFLambdaS318S0000000_20.get$arr$(238), AFLambdaS318S0000000_20.get$arr$(239));

    public final void LIZ() {
        if (LIZIZ) {
            return;
        }
        synchronized (this) {
            if (LIZIZ) {
                return;
            }
            Lazy<Float> lazy = DanmakuConfig.LJIILJJIL;
            DanmakuConfig danmakuConfigLIZIZ = C848010X8i.LIZIZ(LIZJ);
            ServiceManager.get();
            Set<IDanmakuConfigInit> setCom_ss_android_ugc_aweme_feed_danmaku_IDanmakuConfigInit = MonsterSingleTon.com_ss_android_ugc_aweme_feed_danmaku_IDanmakuConfigInit(false);
            if (setCom_ss_android_ugc_aweme_feed_danmaku_IDanmakuConfigInit != null) {
                for (IDanmakuConfigInit iDanmakuConfigInit : setCom_ss_android_ugc_aweme_feed_danmaku_IDanmakuConfigInit) {
                    if (Intrinsics.areEqual(iDanmakuConfigInit.LIZ(), danmakuConfigLIZIZ.LIZ)) {
                        iDanmakuConfigInit.LIZLLL(danmakuConfigLIZIZ);
                    }
                }
            }
            LIZIZ = true;
        }
    }
}
