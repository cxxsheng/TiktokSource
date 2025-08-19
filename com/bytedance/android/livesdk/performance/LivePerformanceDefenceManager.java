package com.bytedance.android.livesdk.performance;

import X.C1423770n2q;
import android.text.TextUtils;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.livesdk.config.LIVE_PERFORMANCE_ENABLE_AUTO_DEFENCE;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.disposables.CompositeDisposable;

/* loaded from: classes25.dex */
public class LivePerformanceDefenceManager {
    public static final LivePerformanceDefenceManager LIZIZ = new LivePerformanceDefenceManager();
    public static boolean LIZJ = false;
    public final CompositeDisposable LIZ = new CompositeDisposable();

    public static double getPreviewFPS() {
        return -1.0d;
    }

    public static void startAutoAssetDefence() {
    }

    public static boolean checkAssetsAdded(String str, boolean z, String str2) {
        return false;
    }

    public static void addGiftOrEffectToWindow(String str, boolean z, String str2) {
        try {
            if (TextUtils.isEmpty(str) && LIVE_PERFORMANCE_ENABLE_AUTO_DEFENCE.INSTANCE.getValue().booleanValue() && !z && !LIZJ) {
                LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type = LiveEffectContextFactoryDelegate$Type.DEFAULT;
                LiveEffectContext.LJIIIZ(liveEffectContextFactoryDelegate$Type).LIZIZ().getLiveComposerPresenter().B4(str, new C1423770n2q(liveEffectContextFactoryDelegate$Type, str2, str));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.pe.liv141", "agioreftwi", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("addGiftOrEffectToWindow: ");
            sb.append(e);
            ALogger.e("LivePerformanceDefence", StringBuilderCache.release(sb));
        }
    }
}
