package com.ss.android.ugc.aweme.searcharticle.detail.utils;

import X.AbstractC1055390dSg;
import X.C03B7;
import X.C1054510dRG;
import X.C1060860dbV;
import X.C1060870dbW;
import X.C1226630hus;
import X.InterfaceC1051350dMA;
import X.InterfaceC1056080dTn;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.input.ICommentInputManager;
import com.ss.android.ugc.aweme.comment.param.CommentInputParam;
import com.ss.android.ugc.aweme.comment.param.CommentPublishScene;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.services.ICmtInputManagerParam;
import com.ss.android.ugc.aweme.comment.statistics.SupportedCmtTrackChainEvents;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import kotlin.jvm.internal.ALambdaS549S0200000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CmtInputManagerUtil {
    public static final /* synthetic */ int LIZ = 0;

    public static ICommentInputManager LIZ(QContext qContext, InterfaceC1056080dTn interfaceC1056080dTn) {
        ICommentInputManager iCommentInputManagerLLJLLIL;
        boolean z;
        Intrinsics.checkNotNullParameter(qContext, "qContext");
        final C1226630hus c1226630hus = (C1226630hus) ViewModelProviders.of(qContext.activity()).get(C1226630hus.class);
        if (c1226630hus == null) {
            return null;
        }
        if (interfaceC1056080dTn != null && (iCommentInputManagerLLJLLIL = interfaceC1056080dTn.V9()) != null) {
            z = false;
        } else {
            CommentService.LIZ.getClass();
            CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
            Fragment fragment = qContext.getFragment();
            Fragment fragment2 = qContext.getFragment();
            if (fragment2 != null) {
                fragment2.hashCode();
            }
            iCommentInputManagerLLJLLIL = commentServiceLLLL.LLJLLIL(fragment, new AbstractC1055390dSg() { // from class: X.0dn2
                @Override // X.AbstractC1055390dSg
                public final /* bridge */ /* synthetic */ InterfaceC1052840dOZ LIZ() {
                    return null;
                }

                @Override // X.AbstractC1055390dSg
                public final String LJ() {
                    return "long_graphic";
                }

                @Override // X.AbstractC1055390dSg
                public final Aweme LIZIZ() {
                    return c1226630hus.b;
                }

                @Override // X.AbstractC1055390dSg
                public final Integer LIZJ() {
                    return 25;
                }
            }, CommentPublishScene.LONG_ARTICLE, null);
            iCommentInputManagerLLJLLIL.LJIILJJIL();
            z = true;
        }
        iCommentInputManagerLLJLLIL.LJIILL(new ICmtInputManagerParam() { // from class: com.ss.android.ugc.aweme.searcharticle.detail.utils.CmtInputManagerUtil$getCmtInputManager$1$1
            @Override // com.ss.android.ugc.aweme.comment.services.ICmtInputManagerParam
            public final void updateParam(CommentInputParam commentInputParam) {
                if (commentInputParam == null) {
                    return;
                }
                commentInputParam.LJI.LIZ = false;
                C1054510dRG c1054510dRG = commentInputParam.LJFF;
                final C1226630hus c1226630hus2 = c1226630hus;
                c1054510dRG.LIZ(new InterfaceC1051350dMA() { // from class: com.ss.android.ugc.aweme.searcharticle.detail.utils.CmtInputManagerUtil$getCmtInputManager$1$1$updateParam$1
                    @Override // X.InterfaceC1051350dMA
                    public final InterfaceC1051350dMA SE() {
                        return null;
                    }

                    @Override // X.InterfaceC1051350dMA
                    public final ITrackContext mh() {
                        return null;
                    }

                    @Override // X.InterfaceC1051350dMA
                    public final InterfaceC1051350dMA referrerTrackNode() {
                        return null;
                    }

                    @Override // X.InterfaceC1051350dMA
                    public final void nh(C03B7 params, String eventName) {
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(eventName, "eventName");
                        C1060860dbV c1060860dbVLIZ = C1060870dbW.LIZ(new ALambdaS549S0200000_24(c1226630hus2, params, 92));
                        c1060860dbVLIZ.LIZIZ = eventName;
                        c1060860dbVLIZ.LIZ(SupportedCmtTrackChainEvents.POST_COMMENT, SupportedCmtTrackChainEvents.POST_COMMENT_FINISH, SupportedCmtTrackChainEvents.CLICK_COMMENT_BUTTON);
                    }
                });
            }
        });
        if (z) {
            iCommentInputManagerLLJLLIL.build();
        }
        return iCommentInputManagerLLJLLIL;
    }
}
