package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

@ABKey("video_comment_publish")
/* loaded from: classes22.dex */
public final class CommentVideoCommentExperiment {
    public static final CommentVideoCommentExperiment LIZ = new CommentVideoCommentExperiment();

    @Group("实验组：开启")
    public static final int LIZIZ = 1;
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((CommentVideoCommentExperiment$isEnable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.experiment.CommentVideoCommentExperiment$isEnable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z = true;
            int intValue = ABManager.getInstance().getIntValue(true, "video_comment_publish", 31744, 0);
            CommentVideoCommentExperiment.LIZ.getClass();
            if (intValue != CommentVideoCommentExperiment.LIZIZ) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    });

    @JvmStatic
    public static final boolean LIZ() {
        LIZ.getClass();
        return ((Boolean) LIZJ.getValue()).booleanValue();
    }
}
