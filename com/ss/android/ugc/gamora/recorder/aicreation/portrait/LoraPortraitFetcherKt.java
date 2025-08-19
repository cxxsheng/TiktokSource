package com.ss.android.ugc.gamora.recorder.aicreation.portrait;

import X.C0GE0;
import X.C0GFA;
import X.C1G59;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aigc.LoraPortraitCallback;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;

/* loaded from: classes2.dex */
public final class LoraPortraitFetcherKt {
    public static final void LIZIZ(FetchPortraitScene scene, C0GFA callback) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(callback, "callback");
        LIZ(scene.getScene(), callback);
    }

    public static final Job LIZ(String scene, C0GFA callback) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadLoraMultiPortraitList from ");
        sb.append(scene);
        log.d("lora_portrait", StringBuilderCache.release(sb));
        return BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new LoraPortraitFetcherKt$loadLoraMultiPortraitList$1(scene, callback, null), 3, null);
    }

    public static final Job LIZJ(String scene, LoraPortraitCallback callback) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C0GE0 c0ge0 = C0GE0.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadLoraPortrait from ");
        sb.append(scene);
        C1G59.LJIILJJIL(c0ge0, "lora_portrait", StringBuilderCache.release(sb));
        return BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new LoraPortraitFetcherKt$loadLoraPortrait$1(callback, null), 3, null);
    }
}
