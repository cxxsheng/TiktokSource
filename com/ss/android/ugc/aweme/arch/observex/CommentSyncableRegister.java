package com.ss.android.ugc.aweme.arch.observex;

import X.C1041480d6F;
import com.ss.android.ugc.aweme.comment.model.Comment;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentSyncableRegister implements SyncableRegister {
    public static volatile CommentSyncableRegister LIZ;

    public static CommentSyncableRegister LIZJ() {
        if (LIZ == null) {
            synchronized (CommentSyncableRegister.class) {
                if (LIZ == null) {
                    LIZ = new CommentSyncableRegister();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.arch.observex.SyncableRegister
    public final Class<?> LIZ() {
        return Comment.class;
    }

    @Override // com.ss.android.ugc.aweme.arch.observex.SyncableRegister
    public final C1041480d6F LIZIZ(Comment t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
        return new C1041480d6F(t2);
    }
}
