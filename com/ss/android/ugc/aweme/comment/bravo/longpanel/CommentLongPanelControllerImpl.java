package com.ss.android.ugc.aweme.comment.bravo.longpanel;

import X.C1056200dTz;
import X.C1058970dYS;
import X.C1059000dYV;
import X.InterfaceC1058960dYR;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.comment.CommentActionParams;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoCommengLongPanelConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoConfig;
import com.ss.android.ugc.aweme.comment.param.CommentListScene;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentLongPanelControllerImpl implements InterfaceC1058960dYR {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 261));

    public final C1058970dYS LIZIZ() {
        return (C1058970dYS) this.LIZ.getValue();
    }

    @Override // X.InterfaceC1058960dYR
    public final CommentLongPanelControllerImpl LIZ(BravoConfig bravoConfig, BravoCommengLongPanelConfig longPanelConfig, Function1 function1) {
        String uid;
        User userLIZIZ;
        Intrinsics.checkNotNullParameter(bravoConfig, "bravoConfig");
        Intrinsics.checkNotNullParameter(longPanelConfig, "longPanelConfig");
        CommentRoot<?> commentRootLIZ = C1056200dTz.LIZ(bravoConfig, 0L);
        VideoCommentPageParam videoCommentPageParam = new VideoCommentPageParam(bravoConfig.LIZIZ, bravoConfig.LIZJ, longPanelConfig.getPageType(), longPanelConfig.getSceneId());
        String str = null;
        if (commentRootLIZ != null && (userLIZIZ = commentRootLIZ.LIZIZ()) != null) {
            uid = userLIZIZ.getUid();
        } else {
            uid = null;
        }
        videoCommentPageParam.setAuthorUid(uid);
        if (longPanelConfig.getCustomItem() == null) {
            if (longPanelConfig.getConfigItem() != null) {
                videoCommentPageParam.setLongPanelStrategy("custom");
                videoCommentPageParam.setCustomLongPanelConfig(longPanelConfig.getConfigItem());
            } else {
                if (commentRootLIZ != null) {
                    str = commentRootLIZ.LIZIZ;
                }
                if (!Intrinsics.areEqual(str, "0")) {
                    videoCommentPageParam.setLongPanelStrategy("noaweme");
                }
            }
        }
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        Intrinsics.checkNotNull(currentActivity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        CommentActionParams commentActionParams = new CommentActionParams((FragmentActivity) currentActivity);
        commentActionParams.LJI = C1056200dTz.LIZ(bravoConfig, 0L);
        commentActionParams.LJIIIIZZ = longPanelConfig.getParentComment();
        commentActionParams.LJIIL = videoCommentPageParam;
        commentActionParams.LJIJI = longPanelConfig.getCustomItem();
        commentActionParams.LJIIIZ = bravoConfig.LIZJ;
        boolean z = false;
        commentActionParams.LJIILIIL = false;
        commentActionParams.LJIILLIIL = longPanelConfig.getExtraMobParams();
        if (longPanelConfig.getSceneId() == CommentListScene.HYBRID) {
            z = true;
        }
        commentActionParams.LJIIZILJ = z;
        ((C1058970dYS) this.LIZ.getValue()).LIZJ = function1;
        CommentService.LIZ.getClass();
        CommentServiceImpl.LLLL().LLJZIJLIL(commentActionParams, new C1059000dYV((C1058970dYS) this.LIZ.getValue()));
        return this;
    }
}
