package com.ss.android.ugc.aweme.comment.presenter;

import X.C1044320dAp;
import X.C1046280dDz;
import X.C1046390dEA;
import X.C1046570dES;
import X.C1046610dEW;
import X.C1059010dYW;
import X.C1059030dYY;
import X.C1064340dh7;
import X.InterfaceC1046370dE8;
import X.InterfaceC1046380dE9;
import X.InterfaceC1046440dEF;
import Y.ACallableS411S0100000_24;
import android.text.TextUtils;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.CommentListDataFetchHelper;
import com.ss.android.ugc.aweme.comment.model.BaseCommentResponse;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentConfigStruct;
import com.ss.android.ugc.aweme.comment.model.CommentItemList;
import com.ss.android.ugc.aweme.comment.model.QuickComments;
import com.ss.android.ugc.aweme.comment.model.SurveyInfo;
import com.ss.android.ugc.aweme.comment.util.CommentHelper;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.feed.api.GlobalApiKt;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.log.ReportType;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS961S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentFetchPresenter extends BaseListPresenter<CommentFetchModel> {
    public C1046570dES a;
    public C1046280dDz b;
    public InterfaceC1046440dEF c;
    public InterfaceC1046380dE9 d;
    public InterfaceC1046370dE8 e;

    @Override // X.C2244551CmQ
    public final void unBindModel() {
        CommentFetchModel commentFetchModel = (CommentFetchModel) this.mModel;
        if (commentFetchModel != null) {
            commentFetchModel.B = false;
        }
        super.unBindModel();
    }

    @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onSuccess() {
        String str;
        String imprId;
        boolean z;
        long jLJJ;
        CommentItemList commentItemList;
        CommentItemList commentItemList2;
        List<String> constantCommentWords;
        List<String> timedCommentWords;
        boolean z2;
        String strLJFF;
        String awemeId;
        String str2;
        CommentItemList data;
        List<? extends Comment> list;
        Comment comment;
        BaseCommentResponse baseCommentResponse;
        LogPbBean logPbBeanLJJLIIIJLJLI;
        CommentFetchModel commentFetchModel = (CommentFetchModel) this.mModel;
        if (commentFetchModel != null) {
            str = commentFetchModel.b;
        } else {
            str = null;
        }
        C1046610dEW c1046610dEW = new C1046610dEW("CommentFetchPresenter onSuccess ", str);
        Map<String, String> map = c1046610dEW.LIZ;
        T t2 = this.mModel;
        if (t2 == 0 || (baseCommentResponse = (BaseCommentResponse) t2.getData()) == null || (logPbBeanLJJLIIIJLJLI = baseCommentResponse.LJJLIIIJLJLI()) == null || (imprId = logPbBeanLJJLIIIJLJLI.getImprId()) == null) {
            imprId = "";
        }
        map.put("LogPb", imprId);
        try {
            CommentFetchModel commentFetchModel2 = (CommentFetchModel) this.mModel;
            if (commentFetchModel2 != null && (data = commentFetchModel2.getData()) != null && (list = data.items) != null && (comment = list.get(0)) != null) {
                awemeId = comment.getAwemeId();
            } else {
                awemeId = null;
            }
            CommentFetchModel commentFetchModel3 = (CommentFetchModel) this.mModel;
            if (commentFetchModel3 != null) {
                str2 = commentFetchModel3.b;
            } else {
                str2 = null;
            }
            if (!TextUtils.equals(awemeId, str2)) {
                c1046610dEW.LIZ.put("isNotSameAweme", "true");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.pre.com191", "osu", "java/lang/Exception", ProfileManager.VERSION);
        }
        T t3 = this.mModel;
        if (t3 != 0 && (commentItemList2 = (CommentItemList) t3.getData()) != null) {
            InterfaceC1046440dEF interfaceC1046440dEF = this.c;
            if (interfaceC1046440dEF != null) {
                interfaceC1046440dEF.o0(commentItemList2.LJLJJI(), commentItemList2.LJLJJL(), commentItemList2.hasMore);
            }
            InterfaceC1046380dE9 interfaceC1046380dE9 = this.d;
            if (interfaceC1046380dE9 != null) {
                SurveyInfo surveyInfo = ((CommentFetchModel) this.mModel).l;
                if (surveyInfo != null && surveyInfo.getSurveyType() == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                CommentConfigStruct commentConfigStructLJJZ = commentItemList2.LJJZ();
                if (commentConfigStructLJJZ != null && (strLJFF = commentConfigStructLJJZ.LJFF()) != null && strLJFF.length() != 0) {
                    CommentConfigStruct commentConfigStructLJJZ2 = commentItemList2.LJJZ();
                    if (commentConfigStructLJJZ2 != null && commentConfigStructLJJZ2.LIZ() == 0 && z2) {
                        interfaceC1046380dE9.LIZ();
                    } else {
                        interfaceC1046380dE9.LIZIZ(commentItemList2.LJJZ());
                    }
                } else if (z2) {
                    interfaceC1046380dE9.LIZ();
                }
                interfaceC1046380dE9.LIZJ(commentItemList2.LJLI());
                commentItemList2.LJZI();
            }
            if ((this.mView instanceof CommentListDataFetchHelper) && commentItemList2.LJLJLLL() != null) {
                QuickComments quickCommentsLJLJLLL = commentItemList2.LJLJLLL();
                if (quickCommentsLJLJLLL != null) {
                    constantCommentWords = quickCommentsLJLJLLL.getConstantCommentWords();
                } else {
                    constantCommentWords = null;
                }
                C1046390dEA.LIZ = constantCommentWords;
                if (quickCommentsLJLJLLL != null) {
                    timedCommentWords = quickCommentsLJLJLLL.getTimedCommentWords();
                } else {
                    timedCommentWords = null;
                }
                C1046390dEA.LIZIZ = timedCommentWords;
                commentItemList2.LLFF();
            }
        }
        C1064340dh7.LIZIZ.LIZIZ("commentlog_panel_show_list", c1046610dEW, ReportType.NORMAL);
        C1046570dES c1046570dES = this.a;
        if (c1046570dES != null) {
            T t4 = this.mModel;
            if (t4 != 0 && (commentItemList = (CommentItemList) t4.getData()) != null && commentItemList.items != null) {
                z = true;
            } else {
                z = false;
            }
            c1046570dES.LIZLLL = Boolean.valueOf(z);
            CommentFetchModel commentFetchModel4 = (CommentFetchModel) this.mModel;
            long j = 0;
            if (commentFetchModel4 != null) {
                jLJJ = commentFetchModel4.LJJ();
            } else {
                jLJJ = 0;
            }
            c1046570dES.LJ = jLJJ;
            CommentFetchModel commentFetchModel5 = (CommentFetchModel) this.mModel;
            if (commentFetchModel5 != null) {
                j = commentFetchModel5.j;
            }
            c1046570dES.LJFF = j;
            Task.callInBackground(new ACallableS411S0100000_24(c1046570dES, 24));
            TransmitHandler transmitHandler = c1046570dES.LJIIJ;
            if (transmitHandler != null) {
                QmiHandler.removeCallbacksAndMessages2(transmitHandler, null);
            }
            c1046570dES.LJIIJ = null;
            c1046570dES.LJIIIZ = false;
            this.a = null;
        }
        CommentFetchModel commentFetchModel6 = (CommentFetchModel) this.mModel;
        if (commentFetchModel6 != null) {
            C1059010dYW.LJIIIZ((int) commentFetchModel6.j, commentFetchModel6.LJJ(), false);
            if (commentFetchModel6.getListQueryType() == 4) {
                C1059010dYW.LJIIJJI(true, null, false, 6);
            }
        }
        super.onSuccess();
        GlobalApiKt.ifNotNull(this.mModel, this.b, new ALambdaS961S0100000_24(this, 22));
    }

    @Override // X.C2244551CmQ
    /* renamed from: LJJJJZI, reason: merged with bridge method [inline-methods] */
    public final void bindModel(CommentFetchModel commentFetchModel) {
        if (commentFetchModel != null) {
            commentFetchModel.B = true;
        }
        super.bindModel(commentFetchModel);
    }

    @Override // X.C2244551CmQ
    public final boolean sendRequest(Object... params) {
        String str;
        Intrinsics.checkNotNullParameter(params, "params");
        C1059010dYW.LIZ(false);
        if (params.length == 2 && (params[1] instanceof C1046280dDz)) {
            Object obj = params[0];
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) obj).intValue();
            Object obj2 = params[1];
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.comment.param.api.CommentFetchApiParam");
            C1046280dDz c1046280dDz = (C1046280dDz) obj2;
            this.b = c1046280dDz;
            if (CommentHelper.LJII(Integer.valueOf(iIntValue), c1046280dDz)) {
                C1044320dAp.LIZIZ = true;
                C1059030dYY c1059030dYYLJ = C1059010dYW.LJ(false);
                if (c1059030dYYLJ != null) {
                    c1059030dYYLJ.LJIILLIIL = true;
                    c1059030dYYLJ.LJIIZILJ = null;
                }
                str = "use_preload";
            } else if (iIntValue == 1) {
                str = "refresh";
            } else {
                str = "load_more";
            }
            this.a = new C1046570dES(c1046280dDz.LIZ, c1046280dDz.LJIILJJIL, str, System.currentTimeMillis());
        }
        return super.sendRequest(Arrays.copyOf(params, params.length));
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0100  */
    @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onFailed(java.lang.Exception r15) {
        /*
            Method dump skipped, instructions count: 262
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.presenter.CommentFetchPresenter.onFailed(java.lang.Exception):void");
    }
}
