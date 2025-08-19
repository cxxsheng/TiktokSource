package com.ss.android.ugc.aweme.sticker.common.lynx;

import android.content.Context;
import com.GlobalProxyLancet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes45.dex */
public final class LynxFontLoader {
    public static final LynxFontLoader LIZ = new LynxFontLoader();
    public static final AtomicBoolean LIZIZ = new AtomicBoolean(false);

    public final synchronized void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AtomicBoolean atomicBoolean = LIZIZ;
        if (atomicBoolean.get()) {
            return;
        }
        atomicBoolean.set(true);
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new LynxFontLoader$init$1(context, null), 2, null);
    }
}
