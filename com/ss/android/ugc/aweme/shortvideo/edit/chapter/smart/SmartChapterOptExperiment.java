package com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart;

import X.C547340LRx;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;

@ABKey("publish_video_intelligent_chapter_config")
/* loaded from: classes6.dex */
public final class SmartChapterOptExperiment {

    @Group(isDefault = true, value = "线上对照")
    public static final C547340LRx LIZ = new C547340LRx(false, false, 120, 0.3f, 0.1f, 0.2f, 0.05f, 0.05f, 0.4f, 1000);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(403));

    public static boolean LIZ() {
        C547340LRx c547340LRx = (C547340LRx) LIZIZ.getValue();
        if (c547340LRx != null && c547340LRx.LJ()) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ() {
        C547340LRx c547340LRx = (C547340LRx) LIZIZ.getValue();
        if (c547340LRx != null && c547340LRx.LIZLLL()) {
            return true;
        }
        return false;
    }
}
