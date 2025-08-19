package com.ss.android.ugc.aweme.experiment;

import com.google.gson.annotations.SerializedName;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;

/* loaded from: classes18.dex */
public final class CommentPermissionCopywritingStruct {
    public static final CommentPermissionCopywritingStruct LIZLLL = new CommentPermissionCopywritingStruct();

    @SerializedName("who_can_comment_string")
    public String LIZ = "谁可以评论这个视频";

    @SerializedName("guide_comment_permission_string")
    public String LIZIZ = "你可以在「权限设置-高级设置-谁可以评论」中设置该视频的评论权限";
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 456));

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }
}
