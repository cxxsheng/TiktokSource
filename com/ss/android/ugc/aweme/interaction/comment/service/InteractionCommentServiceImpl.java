package com.ss.android.ugc.aweme.interaction.comment.service;

import X.C038H;
import com.bytedance.ies.ugc.nunki.utils.NunkiKt;
import com.ss.android.ugc.aweme.interaction.api.comment.IInteractionCommentService;
import com.ss.android.ugc.aweme.interaction.comment.uimodule.CommentBottomAnimationRootModule;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.HashMap;

/* loaded from: classes12.dex */
public final class InteractionCommentServiceImpl implements IInteractionCommentService {
    public static volatile InteractionCommentServiceImpl LIZ;

    public static InteractionCommentServiceImpl LIZJ() {
        if (LIZ == null) {
            synchronized (InteractionCommentServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new InteractionCommentServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.comment.IInteractionCommentService
    public final long LIZIZ() {
        return 500L;
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.comment.IInteractionCommentService
    public final QUIModule LIZ() {
        return (QUIModule) NunkiKt.LJ(new CommentBottomAnimationRootModule(), "CommentBottomAnimationRootModule");
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.comment.IInteractionCommentService
    public final void LJFF(String str) {
        if (str != null) {
            HashMap<String, HashMap<String, Integer>> map = C038H.LIZ;
            if (map.containsKey(str)) {
                map.remove(str);
            }
        }
    }
}
