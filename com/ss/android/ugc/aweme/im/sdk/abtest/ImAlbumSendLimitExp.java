package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;

@SettingsKey("im_album_send_limit_key")
/* loaded from: classes6.dex */
public final class ImAlbumSendLimitExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(299));

    public static final boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
