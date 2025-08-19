package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C19903512nO;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

@ABKey("im_ab_chat_room_scroll_fps_opt_v1")
/* loaded from: classes36.dex */
public final class ImAbChatRoomScrollOptimizeV1 {

    @Group(isDefault = true, value = "线上对照")
    public static final C19903512nO LIZ = new C19903512nO(false, false, false, false, false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(564));

    public static C19903512nO LIZLLL() {
        return (C19903512nO) LIZIZ.getValue();
    }

    public static boolean LIZ() {
        if (LIZLLL().LIZJ() && LIZLLL().LIZ()) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ() {
        if (LIZLLL().LIZLLL() && LIZLLL().LIZ()) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ() {
        if (LIZLLL().LJ() && LIZLLL().LIZ()) {
            return true;
        }
        return false;
    }
}
