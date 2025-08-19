package com.ss.android.ugc.aweme.im.service.security;

import android.view.View;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class IMSendMessageLinkUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE));

    public static void LIZIZ(View view, String str) {
        Intrinsics.checkNotNullParameter(view, "view");
        ((IIMSendMessageLinkService) LIZ.getValue()).LIZLLL(view, str);
    }

    public static void LIZ(Object obj, Object obj2, LinkScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        ((IIMSendMessageLinkService) LIZ.getValue()).LIZIZ(obj, obj2, scene);
    }
}
