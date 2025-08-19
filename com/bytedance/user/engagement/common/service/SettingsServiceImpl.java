package com.bytedance.user.engagement.common.service;

import X.C0HTL;
import X.C463110Hz8;
import com.bytedance.user.engagement.common.settings.LocalSettings;
import com.bytedance.user.engagement.common.settings.OnlineSettings;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;

/* loaded from: classes3.dex */
public final class SettingsServiceImpl {
    public static final SettingsServiceImpl LIZ = new SettingsServiceImpl();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(114));

    public final LocalSettings LIZ() {
        return (LocalSettings) C0HTL.LIZ(C463110Hz8.LIZIZ(), LocalSettings.class);
    }

    public final OnlineSettings LIZIZ() {
        return (OnlineSettings) C0HTL.LIZ(C463110Hz8.LIZIZ(), OnlineSettings.class);
    }
}
