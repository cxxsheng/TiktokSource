package com.ss.android.ugc.aweme.live.hostbusiness;

import X.InterfaceC1259680imB;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoader;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import kotlin.jvm.internal.ALambdaS911S0100000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class HostTemplateProviderHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String url, InterfaceC1259680imB interfaceC1259680imB) {
        Intrinsics.checkNotNullParameter(url, "url");
        ResourceLoader.INSTANCE.with("default_bid", "default_bid").loadAsync(url, new TaskConfig(""), new ALambdaS911S0100000_27(interfaceC1259680imB, 62), new ALambdaS911S0100000_27(interfaceC1259680imB, 63));
    }
}
