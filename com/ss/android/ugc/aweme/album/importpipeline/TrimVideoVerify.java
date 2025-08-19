package com.ss.android.ugc.aweme.album.importpipeline;

import X.C752940TYr;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;

@ABKey("trim_video_verify")
/* loaded from: classes11.dex */
public final class TrimVideoVerify {

    @Group(isDefault = true, value = "默认打开")
    public static final C752940TYr LIZ;
    public static final Lazy LIZIZ;

    public static C752940TYr LIZ() {
        return (C752940TYr) LIZIZ.getValue();
    }

    static {
        new C752940TYr(false, 600000, true);
        LIZ = new C752940TYr(true, 600000, true);
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(17));
    }
}
