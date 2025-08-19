package com.bytedance.android.livesdk.utils;

import kotlin.jvm.functions.Function0;

/* loaded from: classes16.dex */
public final class InjectedService {
    public static final InjectedService INSTANCE = new InjectedService();
    public static Function0<Boolean> LIZ;

    public final void setLiveRoomEnterLogSetting(Function0<Boolean> function0) {
        LIZ = function0;
    }
}
