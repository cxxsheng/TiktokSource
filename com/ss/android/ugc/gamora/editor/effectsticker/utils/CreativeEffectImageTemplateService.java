package com.ss.android.ugc.gamora.editor.effectsticker.utils;

import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.sticker.image.ResourceInfo;
import com.ss.android.ugc.gamora.editor.effectsticker.fetcher.DefaultImageTemplateResourceDownloader;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes2.dex */
public final class CreativeEffectImageTemplateService {
    public final void LIZIZ() {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new CreativeEffectImageTemplateService$preloadFixResource$1(null), 3, null);
    }

    public final void LIZ(String str, Function1<? super ResourceInfo, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        new DefaultImageTemplateResourceDownloader().LIZJ(str, listener);
    }
}
