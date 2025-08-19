package com.ss.android.ugc.aweme.cmtmanager.qpresenter;

import X.AbstractC1038750d1q;
import X.AbstractC1049180dIf;
import X.AbstractC1054300dQv;
import X.AbstractC1055390dSg;
import X.C1037380czd;
import X.C1039230d2c;
import X.C1041100d5d;
import X.C1041120d5f;
import X.C1043270d98;
import X.C1043750d9u;
import X.C1044760dBX;
import X.C1044770dBY;
import X.C1045350dCU;
import X.C1046170dDo;
import X.C1047160dFP;
import X.C1047180dFR;
import X.C1047600dG7;
import X.C1047610dG8;
import X.C1054540dRJ;
import X.C1055130dSG;
import X.C1056400dUJ;
import X.C1062810dee;
import X.C508320Jpr;
import X.InterfaceC1043190d90;
import X.InterfaceC1044810dBc;
import X.InterfaceC1046730dEi;
import X.InterfaceC1047570dG4;
import X.InterfaceC1048000dGl;
import X.InterfaceC1054340dQz;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.logic.StateViewModel;
import com.ss.android.ugc.aweme.arch.ui2.UIModule;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.cmtmanager.ab.CmtManagerSelectConfig;
import com.ss.android.ugc.aweme.cmtmanager.qmodel.CmtModel;
import com.ss.android.ugc.aweme.cmtmanager.qpresenter.CmtListPresenter;
import com.ss.android.ugc.aweme.comment.adapter.BaseCommentAdapter;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.commentinputmanager.CommentInputManager;
import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentListRecyclerViewModel;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentResponse;
import com.ss.android.ugc.aweme.comment.model.MultiReplyComment;
import com.ss.android.ugc.aweme.comment.param.CommentPublishScene;
import com.ss.android.ugc.aweme.comment.param.PublishMobParam;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.OnKeyBoardService;
import com.ss.android.ugc.aweme.comment.statistics.CommentMobParameters;
import com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsPart2;
import com.ss.android.ugc.aweme.comment.ui.CommentViewDelegate;
import com.ss.android.ugc.aweme.comment.ui.viewmodels.refactor.CommentFloatFoldViewHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class CmtListPresenter extends AbstractC1049180dIf implements InterfaceC1046730dEi, InterfaceC1054340dQz {
    public C1047180dFR i;
    public CommentInputManager j;
    public boolean k;
    public Integer l;

    /* renamed from: m, reason: collision with root package name */
    public RecyclerView f8938m;
    public final C1047600dG7 n = new InterfaceC1043190d90() { // from class: X.0dG7
        @Override // X.InterfaceC1043190d90
        public final int getContainerHeight() {
            RecyclerView recyclerView = this.a.f8938m;
            if (recyclerView != null) {
                return recyclerView.getHeight();
            }
            return 0;
        }
    };

    @Override // X.InterfaceC1046730dEi
    public final boolean KJ() {
        return false;
    }

    @Override // X.InterfaceC1046730dEi
    public final void onRefreshResult(List<? extends Comment> list, boolean z) {
    }

    @Override // X.InterfaceC1046730dEi
    public final InterfaceC1048000dGl zt() {
        return null;
    }

    @Override // X.InterfaceC1054340dQz
    public final Set<Comment> LIZJ() {
        Set<Comment> set;
        CmtModel cmtModel = this.h;
        if (cmtModel == null || (set = cmtModel.n) == null) {
            return new LinkedHashSet();
        }
        return set;
    }

    @Override // X.InterfaceC1054340dQz
    public final boolean LJIIL() {
        if (this.k && (!LIZJ().isEmpty()) && LJJIJLIJ() == null) {
            return true;
        }
        return false;
    }

    public final InterfaceC1047570dG4 LJJIJIL() {
        C1047610dG8 c1047610dG8 = InterfaceC1047570dG4.E2;
        FragmentActivity fragmentActivityActivity = getQContext().activity();
        c1047610dG8.getClass();
        InterfaceC1047570dG4 interfaceC1047570dG4 = (InterfaceC1047570dG4) C1056400dUJ.LIZ(InterfaceC1047570dG4.class, fragmentActivityActivity);
        C1041100d5d.LIZ(fragmentActivityActivity, interfaceC1047570dG4, "CommentListPanelUiAbility");
        return interfaceC1047570dG4;
    }

    public final InterfaceC1044810dBc LJJIJL() {
        C1041120d5f c1041120d5f = InterfaceC1044810dBc.J2;
        FragmentActivity fragmentActivityActivity = getQContext().activity();
        c1041120d5f.getClass();
        return C1041120d5f.LIZ(fragmentActivityActivity);
    }

    public final Comment LJJIJLIJ() {
        C1046170dDo c1046170dDo;
        C1043750d9u c1043750d9u;
        CmtModel cmtModel = this.h;
        if (cmtModel != null && (c1046170dDo = cmtModel.a) != null && (c1043750d9u = c1046170dDo.LIZ) != null) {
            return c1043750d9u.K;
        }
        return null;
    }

    public final void LJJIZ(Comment comment) {
        C1046170dDo c1046170dDo;
        C1043750d9u c1043750d9u;
        CmtModel cmtModel = this.h;
        if (cmtModel != null && (c1046170dDo = cmtModel.a) != null && (c1043750d9u = c1046170dDo.LIZ) != null) {
            c1043750d9u.K = comment;
        }
    }

    @Override // X.InterfaceC1054340dQz
    public final void o8(long j) {
        C1046170dDo c1046170dDo;
        MutableLiveData<Long> mutableLiveData;
        CmtModel cmtModel = this.h;
        if (cmtModel != null && (c1046170dDo = cmtModel.a) != null && (mutableLiveData = c1046170dDo.LJIIJ) != null) {
            mutableLiveData.setValue(Long.valueOf(j));
        }
    }

    @Override // X.InterfaceC1054340dQz
    public final void LJIILLIIL(Map map) {
        if (map != null) {
            Iterator it = ((HashMap) map).entrySet().iterator();
            while (it.hasNext()) {
                LJJIL(new Exception(), 2, (Comment) ((Map.Entry) it.next()).getValue(), true);
            }
        }
    }

    @Override // X.InterfaceC1054340dQz
    public final void Af(Map<String, ? extends Comment> map) {
        if (C1044770dBY.LIZ) {
            InterfaceC1047570dG4 interfaceC1047570dG4LJJIJIL = LJJIJIL();
            if (interfaceC1047570dG4LJJIJIL != null) {
                interfaceC1047570dG4LJJIJIL.Af(map);
            }
        } else {
            C1047180dFR c1047180dFR = this.i;
            if (c1047180dFR != null && map != null) {
                Iterator it = ((HashMap) map).entrySet().iterator();
                while (it.hasNext()) {
                    c1047180dFR.LIZLLL((Comment) ((Map.Entry) it.next()).getValue());
                }
            }
        }
        DuxToast.showToast(getQContext().context(), R.string.__res_0x7f110a0a, (Drawable) null);
    }

    @Override // X.InterfaceC1054340dQz
    public final void LJIILL(List<MultiReplyComment> list) {
        CommentViewDelegate commentViewDelegate;
        C1044760dBX c1044760dBX;
        BaseCommentAdapter<ICommentItem> baseCommentAdapterLJJIIJ;
        Set<Comment> set;
        String strLIZIZ;
        Comment commentLIZ;
        ArrayList arrayList = null;
        if (list != null) {
            for (MultiReplyComment multiReplyComment : list) {
                if (multiReplyComment != null && (commentLIZ = multiReplyComment.LIZ()) != null) {
                    CommentResponse commentResponse = new CommentResponse();
                    commentResponse.comment = commentLIZ;
                    if (C1044770dBY.LIZ) {
                        InterfaceC1044810dBc interfaceC1044810dBcLJJIJL = LJJIJL();
                        if (interfaceC1044810dBcLJJIJL != null) {
                            interfaceC1044810dBcLJJIJL.xf(commentResponse);
                        }
                    } else {
                        C1047180dFR c1047180dFR = this.i;
                        if (c1047180dFR != null) {
                            c1047180dFR.LJFF(commentResponse);
                        }
                    }
                } else {
                    Exception exc = new Exception();
                    C1047160dFP c1047160dFP = C1047160dFP.LIZ;
                    if (multiReplyComment != null) {
                        strLIZIZ = multiReplyComment.LIZIZ();
                    } else {
                        strLIZIZ = null;
                    }
                    LJJIL(exc, 2, c1047160dFP.getFakeComment(strLIZIZ), false);
                }
            }
        }
        CmtModel cmtModel = this.h;
        if (cmtModel != null && (set = cmtModel.n) != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set, 10));
            Iterator<Comment> it = set.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getCid());
            }
        }
        CmtModel cmtModel2 = this.h;
        if (cmtModel2 != null) {
            cmtModel2.Yk1();
        }
        if (C1044770dBY.LIZ) {
            InterfaceC1044810dBc interfaceC1044810dBcLJJIJL2 = LJJIJL();
            if (interfaceC1044810dBcLJJIJL2 != null) {
                interfaceC1044810dBcLJJIJL2.Dt(arrayList);
                return;
            }
            return;
        }
        C1047180dFR c1047180dFR2 = this.i;
        if (c1047180dFR2 == null || (commentViewDelegate = c1047180dFR2.LJIIIZ) == null || (c1044760dBX = commentViewDelegate.k) == null || arrayList == null || (baseCommentAdapterLJJIIJ = c1044760dBX.LJJIIJ()) == null) {
            return;
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            baseCommentAdapterLJJIIJ.notifyItemChanged(((CommentListRecyclerViewModel) c1044760dBX.a).Cr0((String) it2.next()));
        }
    }

    @Override // X.InterfaceC1046730dEi
    public final void rj(Comment comment, CommentMobParameters commentMobParameters) {
        User user;
        this.k = false;
        CmtModel cmtModel = this.h;
        if (cmtModel != null) {
            cmtModel.d = RangesKt___RangesKt.coerceAtLeast(0, cmtModel.d);
        }
        CommentInputManager commentInputManager = this.j;
        if (commentInputManager != null) {
            commentInputManager.LIZLLL(0);
        }
        LJJIZ(comment);
        CommentInputManager commentInputManager2 = this.j;
        if (commentInputManager2 != null) {
            if (comment != null) {
                user = comment.getUser();
            } else {
                user = null;
            }
            commentInputManager2.LJIIIZ(user, commentMobParameters);
        }
    }

    @Override // X.AbstractC1049180dIf
    public final void LJJIJ(LifecycleOwner lifecycleOwner, CmtModel modelSnapshot) {
        C1043750d9u c1043750d9u;
        MutableLiveData<C1043270d98> mutableLiveData;
        C1043750d9u c1043750d9u2;
        MutableLiveData<Boolean> mutableLiveData2;
        MutableLiveData<Long> mutableLiveData3;
        MutableLiveData<Integer> mutableLiveData4;
        MutableLiveData<CommentMobParameters> mutableLiveData5;
        MutableLiveData<Integer> mutableLiveData6;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(modelSnapshot, "modelSnapshot");
        C1046170dDo c1046170dDo = modelSnapshot.a;
        if (c1046170dDo != null && (mutableLiveData6 = c1046170dDo.LIZIZ) != null) {
            mutableLiveData6.observe(lifecycleOwner, new C508320Jpr(new ALambdaS497S0200000_24(this, modelSnapshot, 19)));
        }
        C1046170dDo c1046170dDo2 = modelSnapshot.a;
        if (c1046170dDo2 != null && (mutableLiveData5 = c1046170dDo2.LIZLLL) != null) {
            mutableLiveData5.observe(lifecycleOwner, new C508320Jpr(new ALambdaS908S0100000_24(this, 128)));
        }
        C1046170dDo c1046170dDo3 = modelSnapshot.a;
        if (c1046170dDo3 != null && (mutableLiveData4 = c1046170dDo3.LJIIIZ) != null) {
            mutableLiveData4.observe(lifecycleOwner, new C508320Jpr(new ALambdaS908S0100000_24(this, 129)));
        }
        C1046170dDo c1046170dDo4 = modelSnapshot.a;
        if (c1046170dDo4 != null && (mutableLiveData3 = c1046170dDo4.LJIIJ) != null) {
            mutableLiveData3.observe(lifecycleOwner, new C508320Jpr(new ALambdaS497S0200000_24(modelSnapshot, this, 20)));
        }
        C1046170dDo c1046170dDo5 = modelSnapshot.a;
        if (c1046170dDo5 != null && (c1043750d9u2 = c1046170dDo5.LIZ) != null && (mutableLiveData2 = c1043750d9u2.x) != null) {
            mutableLiveData2.observe(lifecycleOwner, new C508320Jpr(new ALambdaS908S0100000_24(this, 130)));
        }
        C1046170dDo c1046170dDo6 = modelSnapshot.a;
        if (c1046170dDo6 != null && (c1043750d9u = c1046170dDo6.LIZ) != null && (mutableLiveData = c1043750d9u.d) != null) {
            mutableLiveData.observe(lifecycleOwner, new C508320Jpr(new ALambdaS497S0200000_24(this, modelSnapshot, 21)));
        }
        C1056400dUJ.LIZLLL(InterfaceC1043190d90.class, this.n, lifecycleOwner);
    }

    @Override // X.AbstractC1049180dIf
    public final void LJJIJIIJIL(final CmtModel model, final View view) {
        CommentListRecyclerViewModel commentListRecyclerViewModel;
        C1045350dCU c1045350dCUZk1;
        C1043750d9u c1043750d9u;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(view, "view");
        TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0cwE
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1043750d9u c1043750d9u2;
                MutableLiveData<Integer> mutableLiveData;
                C1046170dDo c1046170dDo = model.a;
                if (c1046170dDo != null && (c1043750d9u2 = c1046170dDo.LIZ) != null && (mutableLiveData = c1043750d9u2.A) != null) {
                    mutableLiveData.setValue(Integer.valueOf(view.getHeight()));
                }
            }
        }, 20L);
        CommentInputManager commentInputManagerLIZ = C1054540dRJ.LIZ(getQContext().activity(), null, new AbstractC1055390dSg() { // from class: X.0dG5
            @Override // X.AbstractC1055390dSg
            public final InterfaceC1052840dOZ LIZ() {
                return null;
            }

            @Override // X.AbstractC1055390dSg
            public final Integer LIZJ() {
                return 19;
            }

            @Override // X.AbstractC1055390dSg
            public final Aweme LIZIZ() {
                CmtModel cmtModel = this.LIZ.h;
                if (cmtModel != null) {
                    return cmtModel.c;
                }
                return null;
            }

            @Override // X.AbstractC1055390dSg
            public final String LJ() {
                VideoCommentPageParam videoCommentPageParam;
                String eventType;
                CmtModel cmtModel = this.LIZ.h;
                if (cmtModel == null || (videoCommentPageParam = cmtModel.h) == null || (eventType = videoCommentPageParam.getEventType()) == null) {
                    return "";
                }
                return eventType;
            }
        }, CommentPublishScene.COMMENT_MANAGER_PAGE, model.h);
        C1055130dSG c1055130dSG = commentInputManagerLIZ.LIZIZ;
        if (c1055130dSG != null) {
            c1055130dSG.i = this;
        }
        commentInputManagerLIZ.Fd(model.h);
        this.j = commentInputManagerLIZ;
        commentInputManagerLIZ.LJIILJJIL();
        commentInputManagerLIZ.build();
        CommentInputManager commentInputManager = this.j;
        if (commentInputManager != null) {
            commentInputManager.LIZJ(new AbstractC1054300dQv() { // from class: X.0dG1
                @Override // X.AbstractC1054300dQv
                public final Comment LIZ() {
                    return this.LIZ.LJJIJLIJ();
                }

                @Override // X.AbstractC1054300dQv
                public final void LIZIZ(PublishMobParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    CmtListPresenter cmtListPresenter = this.LIZ;
                    cmtListPresenter.getClass();
                    cmtListPresenter.da(cmtListPresenter.LJJIJLIJ(), param, false);
                }

                @Override // X.AbstractC1054300dQv
                public final void LJ(Comment comment) {
                    CmtListPresenter cmtListPresenter = this.LIZ;
                    cmtListPresenter.getClass();
                    if (C1044770dBY.LIZ) {
                        InterfaceC1047570dG4 interfaceC1047570dG4LJJIJIL = cmtListPresenter.LJJIJIL();
                        if (interfaceC1047570dG4LJJIJIL != null) {
                            interfaceC1047570dG4LJJIJIL.dH(comment);
                            return;
                        }
                        return;
                    }
                    C1047180dFR c1047180dFR = cmtListPresenter.i;
                    if (c1047180dFR == null) {
                        return;
                    }
                    c1047180dFR.LIZLLL(comment);
                }

                @Override // X.AbstractC1054300dQv
                public final void LJFF(CommentResponse commentResponse) {
                    CmtListPresenter cmtListPresenter = this.LIZ;
                    cmtListPresenter.getClass();
                    if (C1044770dBY.LIZ) {
                        InterfaceC1044810dBc interfaceC1044810dBcLJJIJL = cmtListPresenter.LJJIJL();
                        if (interfaceC1044810dBcLJJIJL != null) {
                            interfaceC1044810dBcLJJIJL.xf(commentResponse);
                            return;
                        }
                        return;
                    }
                    C1047180dFR c1047180dFR = cmtListPresenter.i;
                    if (c1047180dFR == null) {
                        return;
                    }
                    c1047180dFR.LJFF(commentResponse);
                }

                @Override // X.AbstractC1054300dQv
                public final void LJIIIIZZ(int i, String str) {
                    CmtListPresenter cmtListPresenter = this.LIZ;
                    cmtListPresenter.getClass();
                    if (C1044770dBY.LIZ) {
                        InterfaceC1047570dG4 interfaceC1047570dG4LJJIJIL = cmtListPresenter.LJJIJIL();
                        if (interfaceC1047570dG4LJJIJIL != null) {
                            interfaceC1047570dG4LJJIJIL.LLJJLIIIJLLLLLLLZ(i, str);
                            return;
                        }
                        return;
                    }
                    C1047180dFR c1047180dFR = cmtListPresenter.i;
                    if (c1047180dFR == null) {
                        return;
                    }
                    c1047180dFR.LJ(i, str);
                }

                @Override // X.AbstractC1054300dQv
                public final void LJIIIZ(Comment comment, boolean z) {
                    C1046170dDo c1046170dDo;
                    C1043750d9u c1043750d9u2;
                    if (z) {
                        CmtModel cmtModel = this.LIZ.h;
                        if (cmtModel != null && (c1046170dDo = cmtModel.a) != null && (c1043750d9u2 = c1046170dDo.LIZ) != null) {
                            c1043750d9u2.M = comment;
                            return;
                        }
                        return;
                    }
                    this.LIZ.LJJIZ(comment);
                }

                @Override // X.AbstractC1054300dQv
                public final void LIZLLL(Exception exc, int i, Comment comment) {
                    this.LIZ.LJJIL(exc, i, comment, false);
                }
            });
        }
        CommentInputManager commentInputManager2 = this.j;
        if (commentInputManager2 != null) {
            commentInputManager2.LIZJ(new OnKeyBoardService() { // from class: X.0dG2
                @Override // com.ss.android.ugc.aweme.comment.services.OnKeyBoardService
                public final void LIZJ(String str) {
                    String enterFrom;
                    String aid;
                    String authorUid;
                    String str2;
                    String enterFrom2;
                    String strLIZIZ;
                    VideoCommentPageParam videoCommentPageParam;
                    VideoCommentPageParam videoCommentPageParam2;
                    Aweme aweme;
                    VideoCommentPageParam videoCommentPageParam3;
                    CmtListPresenter cmtListPresenter = this.LIZ;
                    CmtModel cmtModel = cmtListPresenter.h;
                    Aweme aweme2 = null;
                    if (cmtModel != null && (videoCommentPageParam3 = cmtModel.h) != null) {
                        enterFrom = videoCommentPageParam3.getEnterFrom();
                    } else {
                        enterFrom = null;
                    }
                    CmtModel cmtModel2 = cmtListPresenter.h;
                    if (cmtModel2 != null && (aweme = cmtModel2.c) != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    CmtModel cmtModel3 = cmtListPresenter.h;
                    if (cmtModel3 != null && (videoCommentPageParam2 = cmtModel3.h) != null) {
                        authorUid = videoCommentPageParam2.getAuthorUid();
                    } else {
                        authorUid = null;
                    }
                    CommentStatisticsPart2.LJFF(str, enterFrom, aid, authorUid);
                    C1053310dPK c1053310dPK = new C1053310dPK();
                    if (Intrinsics.areEqual(str, "box")) {
                        str2 = "click_text_bar_above_emoji_board";
                    } else if (Intrinsics.areEqual(str, "icon")) {
                        str2 = "click_keyboard_icon";
                    } else {
                        str2 = "";
                    }
                    c1053310dPK.LIZ = str2;
                    CmtModel cmtModel4 = cmtListPresenter.h;
                    if (cmtModel4 != null && (videoCommentPageParam = cmtModel4.h) != null) {
                        enterFrom2 = videoCommentPageParam.getEnterFrom();
                    } else {
                        enterFrom2 = null;
                    }
                    CmtModel cmtModel5 = cmtListPresenter.h;
                    if (cmtModel5 != null) {
                        aweme2 = cmtModel5.c;
                    }
                    CommentRoot<?> commentRootLIZ = C1050820dLJ.LIZ(aweme2);
                    Comment commentLJJIJLIJ = cmtListPresenter.LJJIJLIJ();
                    if (cmtListPresenter.k) {
                        strLIZIZ = "reply";
                    } else {
                        strLIZIZ = C1062810dee.LIZIZ(commentLJJIJLIJ);
                    }
                    C1048920dIF.LJIIL(enterFrom2, commentRootLIZ, strLIZIZ, "list", null, new CommentMobParameters(c1053310dPK));
                }

                @Override // com.ss.android.ugc.aweme.comment.services.OnKeyBoardService
                public final void LIZLLL(Boolean bool, CommentMobParameters commentMobParameters) {
                    if (bool != null) {
                        CmtListPresenter cmtListPresenter = this.LIZ;
                        boolean zBooleanValue = bool.booleanValue();
                        Comment commentLJJIJLIJ = cmtListPresenter.LJJIJLIJ();
                        if (zBooleanValue) {
                            cmtListPresenter.LJJIZ(null);
                        }
                        boolean z = C1044770dBY.LIZ;
                        C1041130d5g c1041130d5g = InterfaceC1044830dBe.K2;
                        FragmentActivity fragmentActivityActivity = cmtListPresenter.getQContext().activity();
                        c1041130d5g.getClass();
                        C1044770dBY.LJIIJJI(C1041130d5g.LIZ(fragmentActivityActivity), cmtListPresenter.i, false, commentLJJIJLIJ, 0);
                    }
                }

                @Override // com.ss.android.ugc.aweme.comment.services.OnKeyBoardService
                public final void LJ(boolean z, CommentMobParameters commentMobParameters) {
                    C1046170dDo c1046170dDo;
                    C1043750d9u c1043750d9u2;
                    String enterFrom;
                    Aweme aweme;
                    String strLIZIZ;
                    VideoCommentPageParam videoCommentPageParam;
                    CmtListPresenter cmtListPresenter = this.LIZ;
                    Comment comment = null;
                    if (commentMobParameters != null) {
                        cmtListPresenter.getClass();
                        if (!TextUtils.equals(commentMobParameters.getClickType(), "click_emoji_icon")) {
                            CmtModel cmtModel = cmtListPresenter.h;
                            if (cmtModel != null && (videoCommentPageParam = cmtModel.h) != null) {
                                enterFrom = videoCommentPageParam.getEnterFrom();
                            } else {
                                enterFrom = null;
                            }
                            CmtModel cmtModel2 = cmtListPresenter.h;
                            if (cmtModel2 != null) {
                                aweme = cmtModel2.c;
                            } else {
                                aweme = null;
                            }
                            CommentRoot<?> commentRootLIZ = C1050820dLJ.LIZ(aweme);
                            Comment commentLJJIJLIJ = cmtListPresenter.LJJIJLIJ();
                            if (cmtListPresenter.k) {
                                strLIZIZ = "reply";
                            } else {
                                strLIZIZ = C1062810dee.LIZIZ(commentLJJIJLIJ);
                            }
                            C1048920dIF.LJIIL(enterFrom, commentRootLIZ, strLIZIZ, "list", null, commentMobParameters);
                        }
                    }
                    CmtModel cmtModel3 = cmtListPresenter.h;
                    if (cmtModel3 != null && (c1046170dDo = cmtModel3.a) != null && (c1043750d9u2 = c1046170dDo.LIZ) != null) {
                        comment = c1043750d9u2.K;
                    }
                    boolean z2 = C1044770dBY.LIZ;
                    C1041130d5g c1041130d5g = InterfaceC1044830dBe.K2;
                    FragmentActivity fragmentActivityActivity = cmtListPresenter.getQContext().activity();
                    c1041130d5g.getClass();
                    C1044770dBY.LJIIJJI(C1041130d5g.LIZ(fragmentActivityActivity), cmtListPresenter.i, true, comment, -UnitUtils.dp2px(42.0d));
                }
            });
        }
        CmtManagerSelectConfig.LIZ();
        C1046170dDo c1046170dDo = model.a;
        if (c1046170dDo != null && (c1043750d9u = c1046170dDo.LIZ) != null) {
            c1043750d9u.G = this.j;
        }
        this.f8938m = (RecyclerView) getQuery().LJIIJ(R.id.d0f).LJJIJIL();
        if (C1044770dBY.LIZ) {
            final FragmentActivity fragmentActivityActivity = getQContext().activity();
            AbstractC1038750d1q<C1037380czd, C1039230d2c> abstractC1038750d1q = new AbstractC1038750d1q<C1037380czd, C1039230d2c>(fragmentActivityActivity, this) { // from class: X.0d2b
                public final FragmentActivity LJ;
                public final InterfaceC1046730dEi LJFF;

                @Override // X.AbstractC1038750d1q
                public final StateViewModel LJ() {
                    CmtModel cmtModelLIZ = C0BMF.LIZ(this.LJ);
                    return new C1039230d2c(new C1037380czd(C1050820dLJ.LIZ(cmtModelLIZ.c), cmtModelLIZ.h));
                }

                @Override // X.AbstractC1038750d1q
                public final List<AbstractC1038750d1q<? extends InterfaceC374110Ees, ? extends StateViewModel<? extends InterfaceC374110Ees>>> LIZJ() {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new C1044940dBp(null, this.LJ, "COMMENT_MANAGER", null));
                    arrayList.add(new C1039250d2e(1, null, this.LJ));
                    arrayList.add(new C1039200d2Z(this.LJ, null));
                    return arrayList;
                }

                @Override // X.AbstractC1038750d1q
                public final UIModule LIZLLL(StateViewModel stateViewModel) {
                    C1039230d2c viewModel = (C1039230d2c) stateViewModel;
                    Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                    C1047220dFV c1047220dFV = new C1047220dFV(this.LJ, this.LJFF, viewModel);
                    viewModel.getClass();
                    viewModel.g = c1047220dFV;
                    return c1047220dFV;
                }

                {
                    Intrinsics.checkNotNullParameter(fragmentActivityActivity, "activity");
                    Intrinsics.checkNotNullParameter(this, "cmtListListener");
                    this.LJ = fragmentActivityActivity;
                    this.LJFF = this;
                }
            };
            RecyclerView recyclerView = this.f8938m;
            if (recyclerView != null) {
                abstractC1038750d1q.LJIIIIZZ(recyclerView);
            }
        } else {
            C1047180dFR c1047180dFR = new C1047180dFR(1, getQContext().getFragment(), getQContext().activity());
            c1047180dFR.LJIIIIZZ(this);
            RecyclerView recyclerView2 = this.f8938m;
            CmtModel cmtModel = this.h;
            if (cmtModel != null && (c1045350dCUZk1 = cmtModel.Zk1()) != null) {
                commentListRecyclerViewModel = c1045350dCUZk1.LIZ;
            } else {
                commentListRecyclerViewModel = null;
            }
            c1047180dFR.LIZ(recyclerView2, commentListRecyclerViewModel);
            this.i = c1047180dFR;
        }
        RecyclerView recyclerView3 = this.f8938m;
        if (recyclerView3 != null) {
            recyclerView3.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0dG3
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    Integer numValueOf;
                    C1043750d9u c1043750d9u2;
                    MutableLiveData<Integer> mutableLiveData;
                    RecyclerView recyclerView4 = this.a.f8938m;
                    if (recyclerView4 != null) {
                        numValueOf = Integer.valueOf(recyclerView4.getHeight());
                    } else {
                        numValueOf = null;
                    }
                    if (!Intrinsics.areEqual(numValueOf, this.a.l)) {
                        C1046170dDo c1046170dDo2 = model.a;
                        if (c1046170dDo2 != null && (c1043750d9u2 = c1046170dDo2.LIZ) != null && (mutableLiveData = c1043750d9u2.A) != null) {
                            mutableLiveData.setValue(numValueOf);
                        }
                        this.a.l = numValueOf;
                    }
                }
            });
        }
        CommentFloatFoldViewHelper.LIZ((RecyclerView) getQuery().LJIIJ(R.id.d0f).LJJIJIL(), getQContext().activity(), null);
    }

    @Override // X.InterfaceC1046730dEi
    public final void da(Comment comment, PublishMobParam param, boolean z) {
        Aweme aweme;
        VideoCommentPageParam videoCommentPageParam;
        String enterFrom;
        String strLIZIZ;
        C1046170dDo c1046170dDo;
        C1043750d9u c1043750d9u;
        VideoCommentPageParam videoCommentPageParam2;
        int size;
        String strAl1;
        Set<Comment> set;
        Intrinsics.checkNotNullParameter(param, "param");
        if (this.k) {
            param.LJIIIIZZ = false;
            Map<String, String> map = param.LJJZ;
            map.put("is_multi_reply", ProfileManager.VERSION);
            CmtModel cmtModel = this.h;
            if (cmtModel != null && (set = cmtModel.n) != null) {
                size = set.size();
            } else {
                size = 0;
            }
            map.put("multi_reply_cnt", String.valueOf(size));
            CmtModel cmtModel2 = this.h;
            if (cmtModel2 == null || (strAl1 = cmtModel2.al1()) == null) {
                strAl1 = "";
            }
            map.put("multi_comment_id", strAl1);
        }
        param.LJI = comment;
        CmtModel cmtModel3 = this.h;
        String str = null;
        if (cmtModel3 != null) {
            aweme = cmtModel3.c;
        } else {
            aweme = null;
        }
        param.LJ = aweme;
        if (cmtModel3 != null) {
            videoCommentPageParam = cmtModel3.h;
        } else {
            videoCommentPageParam = null;
        }
        param.LJII = videoCommentPageParam;
        if (cmtModel3 != null && (videoCommentPageParam2 = cmtModel3.h) != null) {
            enterFrom = videoCommentPageParam2.getEnterFrom();
        } else {
            enterFrom = null;
        }
        param.LJIIJJI = enterFrom;
        param.LJJLIIIIJ = z;
        CmtModel cmtModel4 = this.h;
        if (cmtModel4 != null && (c1046170dDo = cmtModel4.a) != null && (c1043750d9u = c1046170dDo.LIZ) != null) {
            str = c1043750d9u.L;
        }
        param.LJJLIIIJILLIZJL = str;
        param.LJJLIIIJL = 0;
        if (this.k) {
            strLIZIZ = "reply";
        } else {
            strLIZIZ = C1062810dee.LIZIZ(comment);
        }
        param.LJJLI = strLIZIZ;
    }

    public final void LJJIL(Exception exc, int i, Comment comment, boolean z) {
        boolean z2 = C1044770dBY.LIZ;
        if (C1044770dBY.LIZ) {
            InterfaceC1047570dG4 interfaceC1047570dG4LJJIJIL = LJJIJIL();
            if (interfaceC1047570dG4LJJIJIL != null) {
                interfaceC1047570dG4LJJIJIL.eu0(exc, i, comment, z);
                return;
            }
            return;
        }
        C1047180dFR c1047180dFR = this.i;
        if (c1047180dFR == null) {
            return;
        }
        c1047180dFR.LIZJ(exc, i, comment, z);
    }
}
