package com.ss.android.ugc.aweme.experiment;

import X.C1044640dBL;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;

@ABKey("comment_reply_animation_config")
/* loaded from: classes18.dex */
public final class CommentReplyAnimationConfig {

    @Group(isDefault = true, value = "默认治理")
    public static final C1044640dBL LIZ = new C1044640dBL();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(342));

    @JvmStatic
    public static final boolean LIZ() {
        Lazy lazy = LIZIZ;
        Long lLIZIZ = ((C1044640dBL) lazy.getValue()).LIZIZ();
        if (lLIZIZ == null || lLIZIZ.longValue() != 0) {
            Long lLIZJ = ((C1044640dBL) lazy.getValue()).LIZJ();
            if (lLIZJ == null || lLIZJ.longValue() != 0) {
                return true;
            }
            return false;
        }
        return false;
    }
}
