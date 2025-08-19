package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.Intrinsics;

@ABKey("publish_jy_sync_video_cover")
/* loaded from: classes11.dex */
public final class LvCoverPublishExpr {

    @Group(isDefault = true, value = "对照组 - 不使用剪映封面")
    public static final boolean v0 = false;
    public static final LvCoverPublishExpr INSTANCE = new LvCoverPublishExpr();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(355));

    public final void logMsg(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    public final boolean enable() {
        return getValue();
    }

    public final boolean getValue() {
        return ((Boolean) value$delegate.getValue()).booleanValue();
    }
}
