package com.ss.android.ugc.aweme.comment.commentlist.inputbarheader.commentad;

import X.C1037400czf;
import X.C1037730d0C;
import X.C1038650d1g;
import X.C1047690dGG;
import X.C1052020dNF;
import X.C1053000dOp;
import X.C1318760kJT;
import X.C197L;
import X.InterfaceC1044390dAw;
import X.InterfaceC1056560dUZ;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.comment.AdCommentViewServiceImpl;
import com.ss.android.ugc.aweme.ad.comment.service.IAdCommentViewService;
import com.ss.android.ugc.aweme.comment.commentlist.inputbarheader.commentad.CommentMannorAdContainerModule;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentMannorAdContainerModule extends C1038650d1g<C1037400czf, C1037730d0C> {
    public final C1047690dGG e;
    public C1318760kJT f;
    public InterfaceC1044390dAw g;
    public ViewGroup h;

    public final void LJJIIJ() {
        ViewGroup viewGroup;
        Aweme awemeLIZIZ;
        String eventType;
        Aweme awemeLIZIZ2;
        VideoCommentPageParam videoCommentPageParam = this.e.h;
        boolean z = true;
        if (videoCommentPageParam != null && videoCommentPageParam.isFromPreload()) {
            C1053000dOp.LJI("AdContainerPresenter#updateData: return");
            return;
        }
        CommentRoot<?> commentRoot = this.e.d;
        if (commentRoot == null || (awemeLIZIZ2 = C1052020dNF.LIZIZ(commentRoot)) == null || !AwemeRawAdExtensions.LJIILIIL(awemeLIZIZ2)) {
            z = false;
        }
        Aweme awemeLIZIZ3 = null;
        if (z) {
            Fragment fragment = this.e.e;
            if (fragment == null || (viewGroup = this.h) == null) {
                return;
            }
            ALambdaS855S0100000_24 aLambdaS855S0100000_24 = new ALambdaS855S0100000_24(fragment, 271);
            InterfaceC1044390dAw interfaceC1044390dAw = this.g;
            if (interfaceC1044390dAw != null) {
                interfaceC1044390dAw.LIZ(this.f);
            }
            IAdCommentViewService iAdCommentViewServiceLJI = AdCommentViewServiceImpl.LJI();
            CommentRoot<?> commentRoot2 = this.e.d;
            if (commentRoot2 != null) {
                awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot2);
            } else {
                awemeLIZIZ = null;
            }
            C197L c197lLIZ = iAdCommentViewServiceLJI.LIZ(viewGroup, fragment, awemeLIZIZ);
            C1318760kJT c1318760kJT = this.f;
            VideoCommentPageParam videoCommentPageParam2 = this.e.h;
            if (videoCommentPageParam2 != null) {
                eventType = videoCommentPageParam2.getEventType();
            } else {
                eventType = null;
            }
            c197lLIZ.LJFF(c1318760kJT, aLambdaS855S0100000_24, eventType);
            this.g = c197lLIZ;
        }
        C1318760kJT c1318760kJT2 = this.f;
        if (c1318760kJT2 != null) {
            CommentRoot<?> commentRoot3 = this.e.d;
            if (commentRoot3 != null) {
                awemeLIZIZ3 = C1052020dNF.LIZIZ(commentRoot3);
            }
            c1318760kJT2.bl1(new Pair(awemeLIZIZ3, this.e.h), "mannor_comment_aweme_and_params");
        }
    }

    @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
    public final void LJJII(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        super.LJJII(rootView);
        this.h = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.qg__res_0x7f0a6d7c);
        Fragment fragment = this.e.e;
        Intrinsics.checkNotNull(fragment);
        this.f = C1318760kJT.Yk1(ViewModelProviders.of(fragment), this.e.e);
        LJJIIJ();
        VM vm = this.a;
        InterfaceC1056560dUZ interfaceC1056560dUZ = new InterfaceC1056560dUZ() { // from class: X.0dAv
            @Override // X.InterfaceC1056560dUZ
            public void onEventReceive(C08TW event) {
                CommentMannorAdContainerModule commentMannorAdContainerModule;
                InterfaceC1044390dAw interfaceC1044390dAw;
                Intrinsics.checkNotNullParameter(event, "event");
                if (event instanceof C1047950dGg) {
                    this.LIZ.LJJIIJ();
                    return;
                }
                if (event instanceof C1057450dW0) {
                    C1318760kJT c1318760kJT = this.LIZ.f;
                    if (c1318760kJT == null) {
                        return;
                    }
                    c1318760kJT.bl1(7, "comment_dialog_state");
                    return;
                }
                if (event instanceof C1057440dVz) {
                    C1318760kJT c1318760kJT2 = this.LIZ.f;
                    if (c1318760kJT2 == null) {
                        return;
                    }
                    c1318760kJT2.bl1(8, "comment_dialog_state");
                    return;
                }
                if (!(event instanceof C1057430dVy) || (interfaceC1044390dAw = (commentMannorAdContainerModule = this.LIZ).g) == null) {
                    return;
                }
                interfaceC1044390dAw.LIZ(commentMannorAdContainerModule.f);
            }
        };
        vm.getClass();
        vm.e = interfaceC1056560dUZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentMannorAdContainerModule(C1047690dGG cmtContext, C1037730d0C viewModel) {
        super(viewModel);
        Intrinsics.checkNotNullParameter(cmtContext, "cmtContext");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.e = cmtContext;
    }
}
