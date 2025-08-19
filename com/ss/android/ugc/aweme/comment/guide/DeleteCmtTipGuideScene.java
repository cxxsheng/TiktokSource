package com.ss.android.ugc.aweme.comment.guide;

import X.C1031240cpj;
import X.C1043750d9u;
import X.C1044770dBY;
import X.C1044780dBZ;
import X.C1045830dDG;
import X.C1046620dEX;
import X.C1047690dGG;
import X.C1052020dNF;
import X.C1061010dbk;
import X.C1061020dbl;
import X.C10W6;
import X.InterfaceC1045840dDH;
import X.InterfaceC1046640dEZ;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.model.CommentGuideInfo;
import com.ss.android.ugc.aweme.comment.model.CommentPermissionParam;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.ui.CommentViewDelegate;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class DeleteCmtTipGuideScene implements InterfaceC1046640dEZ<InterfaceC1045840dDH> {
    public C1045830dDG LIZ;
    public C1046620dEX LIZIZ;

    @Override // X.InterfaceC1046640dEZ
    public final void LIZLLL(String action) {
        Intrinsics.checkNotNullParameter(action, "action");
    }

    @Override // X.InterfaceC1046640dEZ
    public final void onCloseClick() {
        LifecycleOwner lifecycleOwner;
        boolean z = C1044770dBY.LIZ;
        C1046620dEX c1046620dEX = this.LIZIZ;
        CommentViewDelegate commentViewDelegate = null;
        if (c1046620dEX != null) {
            lifecycleOwner = c1046620dEX.LJ;
            C1043750d9u c1043750d9u = c1046620dEX.LIZLLL;
            if (c1043750d9u != null) {
                commentViewDelegate = c1043750d9u.F;
            }
        } else {
            lifecycleOwner = null;
        }
        C1044770dBY.LJIIJ(lifecycleOwner, commentViewDelegate, 506);
    }

    @Override // X.InterfaceC1046640dEZ
    public final void LIZIZ() {
        String aid;
        C1047690dGG c1047690dGG;
        FragmentActivity fragmentActivity;
        CommentRoot<?> commentRoot;
        Aweme awemeLIZIZ;
        CommentService.LIZ.getClass();
        CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
        C1046620dEX c1046620dEX = this.LIZIZ;
        String enterFrom = null;
        if (c1046620dEX != null && (commentRoot = c1046620dEX.LIZ) != null && (awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot)) != null) {
            aid = awemeLIZIZ.getAid();
        } else {
            aid = null;
        }
        C1046620dEX c1046620dEX2 = this.LIZIZ;
        if (c1046620dEX2 != null && (c1047690dGG = c1046620dEX2.LIZIZ) != null && (fragmentActivity = c1047690dGG.b) != null) {
            VideoCommentPageParam videoCommentPageParam = c1046620dEX2.LIZJ;
            if (videoCommentPageParam != null) {
                enterFrom = videoCommentPageParam.getEnterFrom();
            }
            commentServiceLLLL.LLF(new CommentPermissionParam(aid, fragmentActivity, new Pair(enterFrom, "comment_user_guide"), null, 0, null, AFLambdaS365S0000000_12.get$arr$(201), 56));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00e9 A[SYNTHETIC] */
    @Override // X.InterfaceC1046640dEZ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ() {
        /*
            Method dump skipped, instructions count: 246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.guide.DeleteCmtTipGuideScene.LJ():void");
    }

    public DeleteCmtTipGuideScene(C1045830dDG c1045830dDG) {
        this.LIZ = c1045830dDG;
    }

    @Override // X.InterfaceC1046640dEZ
    public final void LIZJ(String action) {
        VideoCommentPageParam videoCommentPageParam;
        String biz;
        String enterFrom;
        String groupId;
        String authorUid;
        CommentGuideInfo commentGuideInfo;
        Intrinsics.checkNotNullParameter(action, "action");
        C1046620dEX c1046620dEX = this.LIZIZ;
        String authorUid2 = null;
        if (c1046620dEX != null) {
            videoCommentPageParam = c1046620dEX.LIZJ;
        } else {
            videoCommentPageParam = null;
        }
        C1045830dDG c1045830dDG = this.LIZ;
        if (c1045830dDG != null && (commentGuideInfo = c1045830dDG.LIZ) != null) {
            biz = commentGuideInfo.getBiz();
        } else {
            biz = null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - 0 >= 50) {
            C1031240cpj.LIZ = jCurrentTimeMillis;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            if (videoCommentPageParam != null) {
                enterFrom = videoCommentPageParam.getEnterFrom();
            } else {
                enterFrom = null;
            }
            eventMapBuilderNewBuilder.appendParamIfNotNull("enter_from", enterFrom);
            if (videoCommentPageParam != null) {
                groupId = videoCommentPageParam.getGroupId();
            } else {
                groupId = null;
            }
            eventMapBuilderNewBuilder.appendParamIfNotNull("group_id", groupId);
            if (videoCommentPageParam != null) {
                authorUid = videoCommentPageParam.getAuthorUid();
            } else {
                authorUid = null;
            }
            eventMapBuilderNewBuilder.appendParamIfNotNull("author_id", authorUid);
            if (videoCommentPageParam != null) {
                authorUid2 = videoCommentPageParam.getAuthorUid();
            }
            eventMapBuilderNewBuilder.appendParam("is_author", C10W6.LJJ(authorUid2) ? 1 : 0);
            eventMapBuilderNewBuilder.appendParam("action_type", action);
            eventMapBuilderNewBuilder.appendParam("msg_type", biz);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("cmt_board_warning_msg", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentGuideStatistics", "com.ss.android.ugc.aweme.comment.statistics.CommentGuideStatistics", "sendCmtGuideTipsShowEvent", "(Lcom/ss/android/ugc/aweme/comment/param/VideoCommentPageParam;Ljava/lang/String;Ljava/lang/String;J)V", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC1046640dEZ
    public final boolean LIZ(InterfaceC1045840dDH interfaceC1045840dDH, C1046620dEX commonParams) {
        C1045830dDG c1045830dDG;
        Integer freqNum;
        Integer freqDay;
        C1046620dEX c1046620dEX;
        VideoCommentPageParam videoCommentPageParam;
        VideoCommentPageParam videoCommentPageParam2;
        CommentGuideInfo commentGuideInfo;
        CommentGuideInfo commentGuideInfo2;
        InterfaceC1045840dDH interfaceC1045840dDH2 = interfaceC1045840dDH;
        Intrinsics.checkNotNullParameter(commonParams, "commonParams");
        List<? extends ICommentItem> list = null;
        if (interfaceC1045840dDH2 instanceof C1045830dDG) {
            c1045830dDG = (C1045830dDG) interfaceC1045840dDH2;
        } else {
            c1045830dDG = null;
        }
        if (c1045830dDG == null) {
            return false;
        }
        this.LIZ = c1045830dDG;
        this.LIZIZ = commonParams;
        CommentGuideInfo commentGuideInfo3 = c1045830dDG.LIZ;
        if (commentGuideInfo3 == null || commentGuideInfo3.getTipGuide() == null) {
            return false;
        }
        C1045830dDG c1045830dDG2 = this.LIZ;
        if (c1045830dDG2 != null && (commentGuideInfo2 = c1045830dDG2.LIZ) != null) {
            freqNum = commentGuideInfo2.getFreqNum();
        } else {
            freqNum = null;
        }
        C1045830dDG c1045830dDG3 = this.LIZ;
        if (c1045830dDG3 != null && (commentGuideInfo = c1045830dDG3.LIZ) != null) {
            freqDay = commentGuideInfo.getFreqDay();
        } else {
            freqDay = null;
        }
        if (freqNum == null || freqDay == null) {
            return false;
        }
        C1061010dbk c1061010dbk = new C1061010dbk();
        c1061010dbk.LIZ = "comment_delete_tips";
        c1061010dbk.LIZ(freqNum.intValue(), freqDay.intValue());
        C1061020dbl.LIZ(c1061010dbk.LIZIZ());
        if (!C1061020dbl.LJII("comment_delete_tips")) {
            return false;
        }
        C1046620dEX c1046620dEX2 = this.LIZIZ;
        if ((c1046620dEX2 != null && (videoCommentPageParam2 = c1046620dEX2.LIZJ) != null && videoCommentPageParam2.isSlidesDetail()) || (c1046620dEX = this.LIZIZ) == null || (videoCommentPageParam = c1046620dEX.LIZJ) == null || videoCommentPageParam.isLandscape()) {
            return false;
        }
        C1045830dDG c1045830dDG4 = this.LIZ;
        if (c1045830dDG4 != null) {
            list = c1045830dDG4.LIZJ;
        }
        if (C1044780dBZ.LJIILL(list)) {
            return false;
        }
        return true;
    }
}
