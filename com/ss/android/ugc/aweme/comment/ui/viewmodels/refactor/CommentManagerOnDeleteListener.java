package com.ss.android.ugc.aweme.comment.ui.viewmodels.refactor;

import X.C1041290d5w;
import X.C1042140d7J;
import X.C1044620dBJ;
import X.C1046170dDo;
import X.C1047930dGe;
import X.C1048340dHJ;
import X.C1049940dJt;
import X.C1049950dJu;
import X.C1050920dLT;
import X.C1052020dNF;
import X.C1054680dRX;
import X.C1054700dRZ;
import X.C1169004az;
import X.C16EP;
import X.C556160Lkp;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.cmtmanager.qmodel.CmtModel;
import com.ss.android.ugc.aweme.comment.model.CmtManagerListResp;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentGuideInfo;
import com.ss.android.ugc.aweme.comment.param.CommentDeleteData;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.presenter.CommentDeletePresenter;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.experiment.CommentControlTipsExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes18.dex */
public final class CommentManagerOnDeleteListener extends CommentListOnDeleteListener {
    public final Lazy j;

    @Override // com.ss.android.ugc.aweme.comment.ui.viewmodels.refactor.CommentListOnDeleteListener, X.InterfaceC1049990dJy
    public final void FD() {
        DuxToast.showToast(this.a, R.string.__res_0x7f1109e2, 0);
    }

    @Override // com.ss.android.ugc.aweme.comment.ui.viewmodels.refactor.CommentListOnDeleteListener
    public final String LJJIIZI() {
        return C1047930dGe.LIZ(LJJIJIL());
    }

    @Override // com.ss.android.ugc.aweme.comment.ui.viewmodels.refactor.CommentListOnDeleteListener
    public final String LJJIJIIJI() {
        CmtModel cmtModelLJJIJIL = LJJIJIL();
        if (cmtModelLJJIJIL != null) {
            return cmtModelLJJIJIL.f8937m;
        }
        return null;
    }

    public final CmtModel LJJIJIL() {
        return (CmtModel) this.j.getValue();
    }

    @Override // com.ss.android.ugc.aweme.comment.ui.viewmodels.refactor.CommentListOnDeleteListener, X.InterfaceC1049990dJy
    public final void RN0() {
        DuxToast.showToast(this.a, R.string.__res_0x7f11232c, 0);
    }

    @Override // com.ss.android.ugc.aweme.comment.ui.viewmodels.refactor.CommentListOnDeleteListener
    public final void LJJIIZ(Comment comment) {
        CmtModel cmtModelLJJIJIL = LJJIJIL();
        if (cmtModelLJJIJIL != null) {
            cmtModelLJJIJIL.d = RangesKt___RangesKt.coerceAtLeast(1, cmtModelLJJIJIL.d);
        }
        LJJ(comment);
    }

    @Override // com.ss.android.ugc.aweme.comment.ui.viewmodels.refactor.CommentListOnDeleteListener, X.InterfaceC1049990dJy
    public final void J61(Map<Pair<String, String>, Boolean> map) {
        if (map != null) {
            for (Map.Entry<Pair<String, String>, Boolean> entry : map.entrySet()) {
                if (entry.getValue().booleanValue()) {
                    String first = entry.getKey().getFirst();
                    String second = entry.getKey().getSecond();
                    IUserService iUserService = C556160Lkp.LIZ;
                    if (first == null) {
                        first = "";
                    }
                    if (second == null) {
                        second = "";
                    }
                    iUserService.LJJJZ(new C1050920dLT(first, second, 1, ""));
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentManagerOnDeleteListener(FragmentActivity activity, Fragment fragment) {
        C1046170dDo c1046170dDo;
        MutableLiveData<Integer> mutableLiveData;
        C1046170dDo c1046170dDo2;
        MutableLiveData<Integer> mutableLiveData2;
        super(activity, fragment);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(activity, 394));
        CmtModel cmtModelLJJIJIL = LJJIJIL();
        if (cmtModelLJJIJIL != null && (c1046170dDo2 = cmtModelLJJIJIL.a) != null && (mutableLiveData2 = c1046170dDo2.LJ) != null) {
            mutableLiveData2.observe(this.f, new C1169004az(new ALambdaS908S0100000_24(this, 309)));
        }
        CmtModel cmtModelLJJIJIL2 = LJJIJIL();
        if (cmtModelLJJIJIL2 != null && (c1046170dDo = cmtModelLJJIJIL2.a) != null && (mutableLiveData = c1046170dDo.LJFF) != null) {
            mutableLiveData.observe(this.f, new C1169004az(new ALambdaS908S0100000_24(this, 310)));
        }
    }

    @Override // com.ss.android.ugc.aweme.comment.ui.viewmodels.refactor.CommentListOnDeleteListener, X.InterfaceC1049990dJy
    public final void GI(String str, CommentGuideInfo commentGuideInfo) {
        C1046170dDo c1046170dDo;
        CmtManagerListResp cmtManagerListResp;
        List<Comment> listLIZ;
        C1046170dDo c1046170dDo2;
        CmtManagerListResp cmtManagerListResp2;
        List<Comment> listLIZ2;
        Set<Comment> set;
        super.GI(str, commentGuideInfo);
        if (str != null) {
            CmtModel cmtModelLJJIJIL = LJJIJIL();
            if (cmtModelLJJIJIL != null && (set = cmtModelLJJIJIL.n) != null) {
                Iterator<Comment> it = set.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Comment next = it.next();
                    if (Intrinsics.areEqual(next.getCid(), str)) {
                        CmtModel cmtModelLJJIJIL2 = LJJIJIL();
                        if (cmtModelLJJIJIL2 != null) {
                            cmtModelLJJIJIL2.fl1(next);
                        }
                    }
                }
            }
            CmtModel cmtModelLJJIJIL3 = LJJIJIL();
            Object obj = null;
            if (cmtModelLJJIJIL3 != null && (c1046170dDo2 = cmtModelLJJIJIL3.a) != null && (cmtManagerListResp2 = c1046170dDo2.LJIIL) != null && (listLIZ2 = cmtManagerListResp2.LIZ()) != null) {
                Iterator<T> it2 = listLIZ2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next2 = it2.next();
                    if (Intrinsics.areEqual(((Comment) next2).getCid(), str)) {
                        obj = next2;
                        break;
                    }
                }
            }
            CmtModel cmtModelLJJIJIL4 = LJJIJIL();
            if (cmtModelLJJIJIL4 != null && (c1046170dDo = cmtModelLJJIJIL4.a) != null && (cmtManagerListResp = c1046170dDo.LJIIL) != null && (listLIZ = cmtManagerListResp.LIZ()) != null) {
                TypeIntrinsics.asMutableCollection(listLIZ).remove(obj);
            }
        }
    }

    public final void LJJIJL(String str, String str2, boolean z) {
        String strYk1;
        boolean z2;
        int size;
        Set<Comment> set;
        CommentDeletePresenter commentDeletePresenter;
        String enterFrom;
        String groupId;
        C1049940dJt model;
        Aweme awemeLIZIZ;
        VideoCommentPageParam videoCommentPageParamLJJIJ;
        String strLJIILJJIL;
        Set<Comment> set2;
        String groupId2;
        String enterFrom2;
        String uid;
        String uid2;
        String str3;
        int size2;
        int awemeType;
        String str4;
        Aweme awemeLIZIZ2;
        Set<Comment> set3;
        User userLIZIZ;
        CmtModel cmtModelLJJIJIL = LJJIJIL();
        if (cmtModelLJJIJIL != null) {
            cmtModelLJJIJIL.d = RangesKt___RangesKt.coerceAtLeast(1, cmtModelLJJIJIL.d);
        }
        if (!NetworkUtils.isNetworkAvailable(this.a)) {
            DmtToast.makeNeutralToast(this.a, R.string.network_unavailable).show();
            return;
        }
        LJJIJIIJIL();
        C1048340dHJ c1048340dHJLIZ = C1041290d5w.LIZ();
        String eventType = null;
        if (c1048340dHJLIZ != null) {
            strYk1 = c1048340dHJLIZ.Yk1();
        } else {
            strYk1 = null;
        }
        User curUser = AccountProxyService.userService().getCurUser();
        VideoCommentPageParam videoCommentPageParamLJJIJ2 = LJJIJ();
        if (videoCommentPageParamLJJIJ2 != null && videoCommentPageParamLJJIJ2.getSource() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        int awemeType2 = -2;
        if (z2) {
            CommentRoot<?> commentRoot = this.d;
            if (commentRoot != null && commentRoot.LIZIZ() != null) {
                strLJIILJJIL = C1044620dBJ.LJIILJJIL(this.d);
            } else {
                strLJIILJJIL = null;
            }
            CmtModel cmtModelLJJIJIL2 = LJJIJIL();
            if (cmtModelLJJIJIL2 != null && (set2 = cmtModelLJJIJIL2.n) != null) {
                for (Comment comment : set2) {
                    VideoCommentPageParam videoCommentPageParamLJJIJ3 = LJJIJ();
                    if (videoCommentPageParamLJJIJ3 != null) {
                        groupId2 = videoCommentPageParamLJJIJ3.getGroupId();
                    } else {
                        groupId2 = null;
                    }
                    VideoCommentPageParam videoCommentPageParamLJJIJ4 = LJJIJ();
                    if (videoCommentPageParamLJJIJ4 != null) {
                        enterFrom2 = videoCommentPageParamLJJIJ4.getEnterFrom();
                    } else {
                        enterFrom2 = null;
                    }
                    String cid = comment.getCid();
                    CommentRoot<?> commentRoot2 = this.d;
                    if (commentRoot2 != null && (userLIZIZ = commentRoot2.LIZIZ()) != null) {
                        uid = userLIZIZ.getUid();
                    } else {
                        uid = null;
                    }
                    User user = comment.getUser();
                    if (user != null) {
                        uid2 = user.getUid();
                    } else {
                        uid2 = null;
                    }
                    String strLJIILIIL = C1042140d7J.LJIILIIL(comment);
                    String strLJIIIZ = C1044620dBJ.LJIIIZ(comment);
                    VideoCommentPageParam videoCommentPageParamLJJIJ5 = LJJIJ();
                    if (videoCommentPageParamLJJIJ5 != null && videoCommentPageParamLJJIJ5.isCommentFromMe()) {
                        str3 = "comments_from_me";
                    } else {
                        str3 = null;
                    }
                    CmtModel cmtModelLJJIJIL3 = LJJIJIL();
                    if (cmtModelLJJIJIL3 != null && (set3 = cmtModelLJJIJIL3.n) != null) {
                        size2 = set3.size();
                    } else {
                        size2 = 0;
                    }
                    CommentRoot<?> commentRoot3 = this.d;
                    if (commentRoot3 != null && (awemeLIZIZ2 = C1052020dNF.LIZIZ(commentRoot3)) != null) {
                        awemeType = awemeLIZIZ2.getAwemeType();
                    } else {
                        awemeType = -2;
                    }
                    int followerCount = curUser.getFollowerCount();
                    CmtModel cmtModelLJJIJIL4 = LJJIJIL();
                    if (cmtModelLJJIJIL4 != null) {
                        str4 = cmtModelLJJIJIL4.f8937m;
                    } else {
                        str4 = null;
                    }
                    C1054680dRX.LJII(new C1054700dRZ("video_page", groupId2, enterFrom2, cid, uid, uid2, strLJIILIIL, strLJIIIZ, -1, -1, strLJIILJJIL, str3, "0", null, 1, size2, awemeType, strYk1, null, null, null, null, followerCount, 0, 0, 0, 0, str4, C1047930dGe.LIZ(LJJIJIL()), null, 0, null, null, -407109632, 3));
                }
            }
        }
        if (str != null && str.length() != 0) {
            CommentDeletePresenter commentDeletePresenter2 = this.g;
            if (commentDeletePresenter2 != null && commentDeletePresenter2.getModel() != null && (videoCommentPageParamLJJIJ = LJJIJ()) != null) {
                videoCommentPageParamLJJIJ.getGroupId();
            }
            CommentDeletePresenter commentDeletePresenter3 = this.g;
            if (commentDeletePresenter3 != null && (model = commentDeletePresenter3.getModel()) != null) {
                CommentRoot<?> commentRoot4 = this.d;
                if (commentRoot4 != null && (awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot4)) != null) {
                    awemeType2 = awemeLIZIZ.getAwemeType();
                }
                model.c = awemeType2;
            }
            if (CommentControlTipsExperiment.LIZ() && (commentDeletePresenter = this.g) != null) {
                VideoCommentPageParam videoCommentPageParamLJJIJ6 = LJJIJ();
                if (videoCommentPageParamLJJIJ6 != null) {
                    enterFrom = videoCommentPageParamLJJIJ6.getEnterFrom();
                } else {
                    enterFrom = null;
                }
                VideoCommentPageParam videoCommentPageParamLJJIJ7 = LJJIJ();
                if (videoCommentPageParamLJJIJ7 != null) {
                    groupId = videoCommentPageParamLJJIJ7.getGroupId();
                } else {
                    groupId = null;
                }
                commentDeletePresenter.c = new CommentDeleteData(str2, enterFrom, "cmt_mgt", groupId);
            }
            CommentDeletePresenter commentDeletePresenter4 = this.g;
            if (commentDeletePresenter4 != null) {
                Object[] objArr = new Object[1];
                CmtModel cmtModelLJJIJIL5 = LJJIJIL();
                if (cmtModelLJJIJIL5 != null && (set = cmtModelLJJIJIL5.n) != null) {
                    size = set.size();
                } else {
                    size = 0;
                }
                VideoCommentPageParam videoCommentPageParamLJJIJ8 = LJJIJ();
                if (videoCommentPageParamLJJIJ8 != null) {
                    eventType = videoCommentPageParamLJJIJ8.getEventType();
                }
                objArr[0] = new C1049950dJu(str, size, C16EP.LIZ(eventType), true, null, z, null, null, 208);
                commentDeletePresenter4.sendRequest(objArr);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0123  */
    @Override // com.ss.android.ugc.aweme.comment.ui.viewmodels.refactor.CommentListOnDeleteListener, X.InterfaceC1049990dJy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Sl0(java.util.Map r14, java.lang.String r15, com.ss.android.ugc.aweme.comment.param.CommentDeleteData r16, java.lang.Boolean r17) {
        /*
            Method dump skipped, instructions count: 293
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.ui.viewmodels.refactor.CommentManagerOnDeleteListener.Sl0(java.util.Map, java.lang.String, com.ss.android.ugc.aweme.comment.param.CommentDeleteData, java.lang.Boolean):void");
    }
}
