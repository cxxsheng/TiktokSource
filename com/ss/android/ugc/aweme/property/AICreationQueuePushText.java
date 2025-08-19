package com.ss.android.ugc.aweme.property;

import X.C431840Gpn;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;

@ABKey("tools_ai_creation_asyncqueue_inapp_push_text")
/* loaded from: classes2.dex */
public final class AICreationQueuePushText {

    @Group(isDefault = true, value = "default")
    public static final C431840Gpn LIZ = new C431840Gpn("AI 制作中...", "已帮你存入草稿箱", "已制作完成", "已帮你存入草稿箱");
    public static final Lazy LIZIZ;
    public static final String LIZJ;
    public static final String LIZLLL;
    public static final String LJ;
    public static final String LJFF;

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(402));
        LIZIZ = lazy;
        LIZJ = ((C431840Gpn) lazy.getValue()).LJ();
        LIZLLL = ((C431840Gpn) lazy.getValue()).LIZLLL();
        LJ = ((C431840Gpn) lazy.getValue()).LIZIZ();
        LJFF = ((C431840Gpn) lazy.getValue()).LIZ();
    }
}
