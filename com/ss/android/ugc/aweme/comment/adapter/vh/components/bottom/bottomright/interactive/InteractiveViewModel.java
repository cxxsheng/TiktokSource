package com.ss.android.ugc.aweme.comment.adapter.vh.components.bottom.bottomright.interactive;

import X.AbstractC1040350d4Q;
import X.C1040280d4J;
import X.C1040300d4L;
import X.C1040310d4M;
import X.C1043610d9g;
import X.InterfaceC1040260d4H;
import X.InterfaceC1040320d4N;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.AwemeLoginGuideService;
import com.ss.android.ugc.aweme.arch.logic.StateViewModel;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.VHSharedDataComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.bottom.bottomright.DiggComponent;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.event.CommentEventDiggParam;
import com.ss.android.ugc.aweme.comment.experiment.CommentDualAlignmentLoginActionExp;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentDiggResponse;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsPart2;
import com.ss.android.ugc.aweme.comment.ui.diggbury.view.DiggNewView2;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feedliveshare.model.FeedLiveShareParams;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS549S0200000_24;
import kotlin.jvm.internal.ALambdaS65S0301000_24;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class InteractiveViewModel {
    public final Map<Integer, InterfaceC1040320d4N> LIZ;
    public final List<InterfaceC1040320d4N> LIZIZ;
    public AbstractC1040350d4Q<?> LIZJ;
    public CommentRoot<?> LIZLLL;
    public VideoCommentPageParam LJ;
    public ICommentItem LJFF;
    public final C1043610d9g LJI;
    public boolean LJII;
    public final List<InterfaceC1040260d4H> LJIIIIZZ;
    public boolean LJIIIZ;

    public InteractiveViewModel() {
        this(0);
    }

    public final void LIZLLL() {
        this.LJII = false;
        Iterator<InterfaceC1040320d4N> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().onUnBind();
        }
    }

    public final void LIZJ(C1040310d4M diggParams) {
        Intrinsics.checkNotNullParameter(diggParams, "diggParams");
        if (this.LJIIIZ) {
            return;
        }
        LIZIZ(new C1040280d4J(diggParams, this.LJ, this.LIZLLL), 0, new ALambdaS549S0200000_24(this, diggParams, 17));
    }

    public final void LIZ(C1040300d4L params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (this.LJII) {
            LIZLLL();
        }
        this.LIZJ = params.LIZJ;
        this.LIZLLL = params.LIZ;
        this.LJ = params.LIZIZ;
        this.LJFF = params.LIZLLL;
        this.LJII = true;
        Iterator it = ((ArrayList) this.LIZIZ).iterator();
        while (it.hasNext()) {
            ((InterfaceC1040320d4N) it.next()).LIZIZ(params);
        }
    }

    public InteractiveViewModel(int i) {
        BaseAction baseAction;
        BaseAction buryAction;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.LIZ = linkedHashMap;
        ArrayList arrayList = new ArrayList();
        this.LIZIZ = arrayList;
        this.LJI = new C1043610d9g();
        ArrayList arrayList2 = new ArrayList();
        this.LJIIIIZZ = arrayList2;
        if (i == 1) {
            baseAction = new BaseAction() { // from class: X.0d62
                @Override // X.InterfaceC1040320d4N
                public final void LIZJ(C1040310d4M params) {
                    InterfaceC1037540czt interfaceC1037540czt;
                    long diggCount;
                    Intrinsics.checkNotNullParameter(params, "params");
                    StateViewModel<?> stateViewModel = this.LIZIZ;
                    if (stateViewModel != null && (interfaceC1037540czt = (InterfaceC1037540czt) stateViewModel.al1(InterfaceC1037540czt.class)) != null) {
                        Comment comment = this.LJFF;
                        if (comment != null) {
                            diggCount = comment.getDiggCount();
                        } else {
                            diggCount = 0;
                        }
                        interfaceC1037540czt.MA(params.LIZLLL, diggCount);
                    }
                }

                @Override // com.ss.android.ugc.aweme.comment.adapter.vh.components.bottom.bottomright.interactive.BaseAction
                public final void LJFF(Comment target) {
                    InterfaceC1037510czq interfaceC1037510czq;
                    InterfaceC1037540czt interfaceC1037540czt;
                    Intrinsics.checkNotNullParameter(target, "target");
                    StateViewModel<?> stateViewModel = this.LIZIZ;
                    if (stateViewModel != null && (interfaceC1037540czt = (InterfaceC1037540czt) stateViewModel.al1(InterfaceC1037540czt.class)) != null) {
                        interfaceC1037540czt.updateState();
                    }
                    StateViewModel<?> stateViewModel2 = this.LIZIZ;
                    if (stateViewModel2 != null && (interfaceC1037510czq = (InterfaceC1037510czq) stateViewModel2.al1(InterfaceC1037510czq.class)) != null) {
                        interfaceC1037510czq.updateState();
                    }
                }

                @Override // X.InterfaceC1040320d4N
                public final void LJ(C1040310d4M params) throws JSONException {
                    boolean z;
                    String str;
                    String strYk1;
                    Fragment fragment;
                    String enterFrom;
                    String fromGroupId;
                    InterfaceC1037570czw interfaceC1037570czw;
                    String strLIZIZ;
                    String eventType;
                    String str2;
                    String uid;
                    User userLIZIZ;
                    String uid2;
                    User user;
                    String uid3;
                    Intrinsics.checkNotNullParameter(params, "params");
                    int i2 = params.LIZLLL;
                    Comment comment = params.LIZ;
                    CommentRoot<?> commentRoot = this.LIZJ;
                    boolean zIsHotPlayer = false;
                    if (commentRoot != null && (userLIZIZ = commentRoot.LIZIZ()) != null && (uid2 = userLIZIZ.getUid()) != null && comment != null && (user = comment.getUser()) != null && (uid3 = user.getUid()) != null && Intrinsics.areEqual(uid2, uid3) && i2 == 1) {
                        RelationService.INSTANCE.feedService().LJIIL(commentRoot.LIZ, "comment_digg_author");
                    }
                    CommentRoot<?> commentRoot2 = this.LIZJ;
                    if (commentRoot2 != null && commentRoot2.LJ()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    FeedLiveShareParams feedLiveShareParams = null;
                    String enterFrom2 = null;
                    if (z && !C1044620dBJ.LJJII(this.LJFF) && i2 == 1 && ((strLIZIZ = C1037100czB.LIZIZ(this.LJFF)) == null || strLIZIZ.length() == 0)) {
                        VideoCommentPageParam videoCommentPageParam = this.LIZLLL;
                        if (videoCommentPageParam != null) {
                            eventType = videoCommentPageParam.getEventType();
                        } else {
                            eventType = null;
                        }
                        CommentRoot<?> commentRoot3 = this.LIZJ;
                        if (commentRoot3 != null) {
                            str2 = commentRoot3.LIZ;
                            User userLIZIZ2 = commentRoot3.LIZIZ();
                            if (userLIZIZ2 != null) {
                                uid = userLIZIZ2.getUid();
                            }
                            C1062810dee.LIZLLL(this.LJFF, eventType, str2, uid);
                        } else {
                            str2 = null;
                        }
                        uid = null;
                        C1062810dee.LIZLLL(this.LJFF, eventType, str2, uid);
                    }
                    C1045850dDI c1045850dDILIZ = C1042830d8Q.LIZ();
                    if (c1045850dDILIZ != null && c1045850dDILIZ.f) {
                        str = "comment_tree";
                    } else {
                        str = null;
                    }
                    C1048340dHJ c1048340dHJLIZ = C1041290d5w.LIZ();
                    if (c1048340dHJLIZ != null) {
                        strYk1 = c1048340dHJLIZ.Yk1();
                    } else {
                        strYk1 = null;
                    }
                    if (i2 != 1) {
                        if (i2 == 2) {
                            VideoCommentPageParam videoCommentPageParam2 = this.LIZLLL;
                            if (videoCommentPageParam2 != null) {
                                enterFrom2 = videoCommentPageParam2.getEnterFrom();
                            }
                            C1054590dRO.LJII(new C1054640dRT(enterFrom2, this.LIZJ, this.LJFF, this.LIZLLL, params.LIZIZ, params.LIZJ, null, null, 192));
                            return;
                        }
                        return;
                    }
                    BtmSDK btmSDK = BtmSDK.INSTANCE;
                    StateViewModel<?> stateViewModel = this.LIZIZ;
                    if (stateViewModel != null && (interfaceC1037570czw = (InterfaceC1037570czw) stateViewModel.al1(InterfaceC1037570czw.class)) != null) {
                        fragment = interfaceC1037570czw.getFragment();
                    } else {
                        fragment = null;
                    }
                    String pageId = btmSDK.getPageId(PageFinder.via(fragment));
                    VideoCommentPageParam videoCommentPageParam3 = this.LIZLLL;
                    if (videoCommentPageParam3 != null) {
                        enterFrom = videoCommentPageParam3.getEnterFrom();
                    } else {
                        enterFrom = null;
                    }
                    CommentRoot<?> commentRoot4 = this.LIZJ;
                    String cid = params.LIZ.getCid();
                    User user2 = params.LIZ.getUser();
                    VideoCommentPageParam videoCommentPageParam4 = this.LIZLLL;
                    if (videoCommentPageParam4 != null) {
                        zIsHotPlayer = videoCommentPageParam4.isHotPlayer();
                    }
                    VideoCommentPageParam videoCommentPageParam5 = this.LIZLLL;
                    if (videoCommentPageParam5 != null) {
                        fromGroupId = videoCommentPageParam5.getFromGroupId();
                    } else {
                        fromGroupId = null;
                    }
                    VideoCommentPageParam videoCommentPageParam6 = this.LIZLLL;
                    if (videoCommentPageParam6 != null) {
                        feedLiveShareParams = videoCommentPageParam6.getFeedLiveShareParams();
                    }
                    CommentStatisticsPart2.LJI(new C1054620dRR(videoCommentPageParam3, enterFrom, commentRoot4, cid, true, user2, zIsHotPlayer, fromGroupId, feedLiveShareParams, params.LIZ, str, strYk1, params.LIZIZ, params.LIZJ, pageId));
                }

                @Override // X.InterfaceC1040320d4N
                public final void LIZ(C1040310d4M params, Exception exc) {
                    int i2;
                    InterfaceC1037510czq interfaceC1037510czq;
                    InterfaceC1037540czt interfaceC1037540czt;
                    Intrinsics.checkNotNullParameter(params, "params");
                    StateViewModel<?> stateViewModel = this.LIZIZ;
                    if (stateViewModel != null && (interfaceC1037540czt = (InterfaceC1037540czt) stateViewModel.al1(InterfaceC1037540czt.class)) != null) {
                        interfaceC1037540czt.updateState();
                    }
                    StateViewModel<?> stateViewModel2 = this.LIZIZ;
                    if (stateViewModel2 != null && (interfaceC1037510czq = (InterfaceC1037510czq) stateViewModel2.al1(InterfaceC1037510czq.class)) != null) {
                        interfaceC1037510czq.updateState();
                    }
                    int i3 = params.LIZLLL;
                    if (i3 != 1) {
                        if (i3 == 2) {
                            i2 = R.string.__res_0x7f11b4dc;
                        } else {
                            return;
                        }
                    } else {
                        i2 = R.string.__res_0x7f112497;
                    }
                    C819590Vyk.LJFF(AppContextManager.INSTANCE.getApplicationContext(), exc, i2);
                }

                @Override // X.InterfaceC1040320d4N
                public final void LIZLLL(C1040310d4M params, CommentDiggResponse commentDiggResponse) throws JSONException {
                    String groupId;
                    String str;
                    String groupId2;
                    CommentRoot<?> commentRoot;
                    Aweme awemeLIZIZ;
                    String city;
                    String eventType;
                    Intrinsics.checkNotNullParameter(params, "params");
                    Comment comment = this.LJFF;
                    if (comment == null) {
                        return;
                    }
                    String enterFrom = null;
                    if (params.LIZLLL == 1 && (commentRoot = this.LIZJ) != null && (awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot)) != null && (city = awemeLIZIZ.getCity()) != null && TextUtils.equals(city, C1006140cBF.LIZJ())) {
                        VideoCommentPageParam videoCommentPageParam = this.LIZLLL;
                        if (videoCommentPageParam != null) {
                            eventType = videoCommentPageParam.getEventType();
                        } else {
                            eventType = null;
                        }
                        if (TextUtils.equals(eventType, "homepage_hot") && C0W1N.LIZIZ.LIZIZ().booleanValue() && C0HUT.LIZJ.LIZ(AccountProxyService.userService().getCurUser().getUid()).booleanValue()) {
                            DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f1183aa, 1).show();
                        }
                    }
                    CommentEventDiggParam commentEventDiggParam = new CommentEventDiggParam(comment.getCid(), comment.getDiggCount(), comment.getUserDigged());
                    Object[] objArr = new Object[2];
                    VideoCommentPageParam videoCommentPageParam2 = this.LIZLLL;
                    if (videoCommentPageParam2 != null) {
                        groupId = videoCommentPageParam2.getGroupId();
                    } else {
                        groupId = null;
                    }
                    objArr[0] = groupId;
                    objArr[1] = commentEventDiggParam;
                    EventBusWrapper.post(new C1051100dLl(2, objArr));
                    C1043800d9z.LIZ(params.LIZLLL, comment.getCid());
                    if (this.LIZLLL != null) {
                        if (comment.getUserDigged() == 1) {
                            str = "comment_digg";
                        } else {
                            str = "comment_digg_cancel";
                        }
                        HashMap map = new HashMap();
                        map.put("cid", comment.getCid());
                        map.put("is_digged", Integer.valueOf(comment.getUserDigged()));
                        VideoCommentPageParam videoCommentPageParam3 = this.LIZLLL;
                        if (videoCommentPageParam3 != null) {
                            groupId2 = videoCommentPageParam3.getGroupId();
                        } else {
                            groupId2 = null;
                        }
                        VideoCommentPageParam videoCommentPageParam4 = this.LIZLLL;
                        if (videoCommentPageParam4 != null) {
                            enterFrom = videoCommentPageParam4.getEnterFrom();
                        }
                        EventBusWrapper.post(new C889680YoV(groupId2, str, enterFrom, new JSONObject(map)));
                    }
                }
            };
            buryAction = new BaseAction() { // from class: X.0d4O
                @Override // X.InterfaceC1040320d4N
                public final void LIZJ(C1040310d4M params) {
                    InterfaceC1037510czq interfaceC1037510czq;
                    Intrinsics.checkNotNullParameter(params, "params");
                    StateViewModel<?> stateViewModel = this.LIZIZ;
                    if (stateViewModel != null && (interfaceC1037510czq = (InterfaceC1037510czq) stateViewModel.al1(InterfaceC1037510czq.class)) != null) {
                        interfaceC1037510czq.d31(params.LIZLLL);
                    }
                }

                @Override // X.InterfaceC1040320d4N
                public final void LJ(C1040310d4M params) {
                    String strYk1;
                    Intrinsics.checkNotNullParameter(params, "params");
                    int i2 = params.LIZLLL;
                    if (3 == i2 || 4 == i2) {
                        C1048340dHJ c1048340dHJLIZ = C1041290d5w.LIZ();
                        String eventType = null;
                        if (c1048340dHJLIZ != null) {
                            strYk1 = c1048340dHJLIZ.Yk1();
                        } else {
                            strYk1 = null;
                        }
                        boolean zLIZ = C1037560czv.LIZ(params.LIZLLL);
                        VideoCommentPageParam videoCommentPageParam = this.LIZLLL;
                        if (videoCommentPageParam != null) {
                            eventType = videoCommentPageParam.getEventType();
                        }
                        C1054590dRO.LJIIIIZZ(zLIZ, eventType, this.LIZJ, this.LJFF, this.LIZLLL, strYk1);
                    }
                }

                @Override // com.ss.android.ugc.aweme.comment.adapter.vh.components.bottom.bottomright.interactive.BaseAction
                public final void LJFF(Comment target) {
                    InterfaceC1037510czq interfaceC1037510czq;
                    InterfaceC1037540czt interfaceC1037540czt;
                    Intrinsics.checkNotNullParameter(target, "target");
                    StateViewModel<?> stateViewModel = this.LIZIZ;
                    if (stateViewModel != null && (interfaceC1037540czt = (InterfaceC1037540czt) stateViewModel.al1(InterfaceC1037540czt.class)) != null) {
                        interfaceC1037540czt.updateState();
                    }
                    StateViewModel<?> stateViewModel2 = this.LIZIZ;
                    if (stateViewModel2 != null && (interfaceC1037510czq = (InterfaceC1037510czq) stateViewModel2.al1(InterfaceC1037510czq.class)) != null) {
                        interfaceC1037510czq.updateState();
                    }
                }

                @Override // X.InterfaceC1040320d4N
                public final void LIZ(C1040310d4M params, Exception exc) {
                    int i2;
                    InterfaceC1037510czq interfaceC1037510czq;
                    InterfaceC1037540czt interfaceC1037540czt;
                    Intrinsics.checkNotNullParameter(params, "params");
                    StateViewModel<?> stateViewModel = this.LIZIZ;
                    if (stateViewModel != null && (interfaceC1037540czt = (InterfaceC1037540czt) stateViewModel.al1(InterfaceC1037540czt.class)) != null) {
                        interfaceC1037540czt.updateState();
                    }
                    StateViewModel<?> stateViewModel2 = this.LIZIZ;
                    if (stateViewModel2 != null && (interfaceC1037510czq = (InterfaceC1037510czq) stateViewModel2.al1(InterfaceC1037510czq.class)) != null) {
                        interfaceC1037510czq.updateState();
                    }
                    int i3 = params.LIZLLL;
                    if (3 == i3 || 4 == i3) {
                        if (C1037560czv.LIZ(i3)) {
                            i2 = R.string.__res_0x7f110ea9;
                        } else {
                            i2 = R.string.__res_0x7f11b4dc;
                        }
                        C819590Vyk.LJFF(AppContextManager.INSTANCE.getApplicationContext(), exc, i2);
                    }
                }

                @Override // X.InterfaceC1040320d4N
                public final void LIZLLL(C1040310d4M params, CommentDiggResponse commentDiggResponse) throws JSONException {
                    String cid;
                    String str;
                    Intrinsics.checkNotNullParameter(params, "params");
                    int i2 = params.LIZLLL;
                    if (3 == i2 || 4 == i2) {
                        Object[] objArr = new Object[3];
                        Comment comment = this.LJFF;
                        String cid2 = null;
                        if (comment != null) {
                            cid = comment.getCid();
                        } else {
                            cid = null;
                        }
                        objArr[0] = cid;
                        objArr[1] = Integer.valueOf(params.LIZLLL);
                        CommentRoot<?> commentRoot = this.LIZJ;
                        if (commentRoot != null) {
                            str = commentRoot.LIZ;
                        } else {
                            str = null;
                        }
                        objArr[2] = str;
                        EventBusWrapper.post(new C1051100dLl(9, objArr));
                        int i3 = params.LIZLLL;
                        Comment comment2 = this.LJFF;
                        if (comment2 != null) {
                            cid2 = comment2.getCid();
                        }
                        C1043800d9z.LIZ(i3, cid2);
                    }
                }
            };
        } else {
            baseAction = new BaseAction() { // from class: X.0d61
                @Override // com.ss.android.ugc.aweme.comment.adapter.vh.components.bottom.bottomright.interactive.BaseAction
                public final void LJFF(Comment target) {
                    AbstractC1040350d4Q abstractC1040350d4QLJIIIIZZ;
                    Intrinsics.checkNotNullParameter(target, "target");
                    AbstractC1040350d4Q<?> abstractC1040350d4Q = this.LIZ;
                    if (abstractC1040350d4Q != null && (abstractC1040350d4QLJIIIIZZ = abstractC1040350d4Q.LJIIIIZZ(C1038290d16.class)) != null) {
                        abstractC1040350d4QLJIIIIZZ.LJIIZILJ(this.LJ, null);
                    }
                }

                @Override // X.InterfaceC1040320d4N
                public final void LIZJ(C1040310d4M params) {
                    AbstractC1040350d4Q abstractC1040350d4QLJIIIIZZ;
                    DiggComponent diggComponent;
                    long diggCount;
                    boolean z;
                    Intrinsics.checkNotNullParameter(params, "params");
                    AbstractC1040350d4Q<?> abstractC1040350d4Q = this.LIZ;
                    if (abstractC1040350d4Q != null && (diggComponent = (DiggComponent) abstractC1040350d4Q.LJIIIIZZ(DiggComponent.class)) != null) {
                        Comment comment = this.LJFF;
                        if (comment != null) {
                            diggCount = comment.getDiggCount();
                        } else {
                            diggCount = 0;
                        }
                        int i2 = params.LIZLLL;
                        DiggNewView2 diggNewView2 = diggComponent.LJI;
                        if (diggNewView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("diggNewView");
                            diggNewView2 = null;
                        }
                        if (i2 == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        diggNewView2.LIZJ(diggCount, z, true);
                        C619730OCi.LIZ();
                    }
                    AbstractC1040350d4Q<?> abstractC1040350d4Q2 = this.LIZ;
                    if (abstractC1040350d4Q2 != null && (abstractC1040350d4QLJIIIIZZ = abstractC1040350d4Q2.LJIIIIZZ(C1038240d11.class)) != null) {
                        abstractC1040350d4QLJIIIIZZ.LJIILLIIL(new C1038180d0v(null));
                    }
                }

                @Override // X.InterfaceC1040320d4N
                public final void LJ(C1040310d4M params) throws JSONException {
                    boolean z;
                    String str;
                    String strYk1;
                    Fragment fragment;
                    String enterFrom;
                    String fromGroupId;
                    VHSharedDataComponent vHSharedDataComponentLIZIZ;
                    InterfaceC1039280d2h interfaceC1039280d2h;
                    String strLIZIZ;
                    String eventType;
                    String str2;
                    String uid;
                    User userLIZIZ;
                    String uid2;
                    User user;
                    String uid3;
                    Intrinsics.checkNotNullParameter(params, "params");
                    int i2 = params.LIZLLL;
                    Comment comment = params.LIZ;
                    CommentRoot<?> commentRoot = this.LIZJ;
                    boolean zIsHotPlayer = false;
                    if (commentRoot != null && (userLIZIZ = commentRoot.LIZIZ()) != null && (uid2 = userLIZIZ.getUid()) != null && comment != null && (user = comment.getUser()) != null && (uid3 = user.getUid()) != null && Intrinsics.areEqual(uid2, uid3) && i2 == 1) {
                        RelationService.INSTANCE.feedService().LJIIL(commentRoot.LIZ, "comment_digg_author");
                    }
                    CommentRoot<?> commentRoot2 = this.LIZJ;
                    if (commentRoot2 != null && commentRoot2.LJ()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    FeedLiveShareParams feedLiveShareParams = null;
                    String enterFrom2 = null;
                    if (z && !C1044620dBJ.LJJII(this.LJFF) && i2 == 1 && ((strLIZIZ = C1037100czB.LIZIZ(this.LJFF)) == null || strLIZIZ.length() == 0)) {
                        VideoCommentPageParam videoCommentPageParam = this.LIZLLL;
                        if (videoCommentPageParam != null) {
                            eventType = videoCommentPageParam.getEventType();
                        } else {
                            eventType = null;
                        }
                        CommentRoot<?> commentRoot3 = this.LIZJ;
                        if (commentRoot3 != null) {
                            str2 = commentRoot3.LIZ;
                            User userLIZIZ2 = commentRoot3.LIZIZ();
                            if (userLIZIZ2 != null) {
                                uid = userLIZIZ2.getUid();
                            }
                            C1062810dee.LIZLLL(this.LJFF, eventType, str2, uid);
                        } else {
                            str2 = null;
                        }
                        uid = null;
                        C1062810dee.LIZLLL(this.LJFF, eventType, str2, uid);
                    }
                    C1045850dDI c1045850dDILIZ = C1042830d8Q.LIZ();
                    if (c1045850dDILIZ != null && c1045850dDILIZ.f) {
                        str = "comment_tree";
                    } else {
                        str = null;
                    }
                    C1048340dHJ c1048340dHJLIZ = C1041290d5w.LIZ();
                    if (c1048340dHJLIZ != null) {
                        strYk1 = c1048340dHJLIZ.Yk1();
                    } else {
                        strYk1 = null;
                    }
                    if (i2 != 1) {
                        if (i2 == 2) {
                            VideoCommentPageParam videoCommentPageParam2 = this.LIZLLL;
                            if (videoCommentPageParam2 != null) {
                                enterFrom2 = videoCommentPageParam2.getEnterFrom();
                            }
                            C1054590dRO.LJII(new C1054640dRT(enterFrom2, this.LIZJ, this.LJFF, this.LIZLLL, params.LIZIZ, params.LIZJ, null, null, 192));
                            return;
                        }
                        return;
                    }
                    BtmSDK btmSDK = BtmSDK.INSTANCE;
                    AbstractC1040350d4Q<?> abstractC1040350d4Q = this.LIZ;
                    if (abstractC1040350d4Q != null && (vHSharedDataComponentLIZIZ = C1038390d1G.LIZIZ(abstractC1040350d4Q)) != null && (interfaceC1039280d2h = vHSharedDataComponentLIZIZ.LJII) != null) {
                        fragment = interfaceC1039280d2h.getFragment();
                    } else {
                        fragment = null;
                    }
                    String pageId = btmSDK.getPageId(PageFinder.via(fragment));
                    VideoCommentPageParam videoCommentPageParam3 = this.LIZLLL;
                    if (videoCommentPageParam3 != null) {
                        enterFrom = videoCommentPageParam3.getEnterFrom();
                    } else {
                        enterFrom = null;
                    }
                    CommentRoot<?> commentRoot4 = this.LIZJ;
                    String cid = params.LIZ.getCid();
                    User user2 = params.LIZ.getUser();
                    VideoCommentPageParam videoCommentPageParam4 = this.LIZLLL;
                    if (videoCommentPageParam4 != null) {
                        zIsHotPlayer = videoCommentPageParam4.isHotPlayer();
                    }
                    VideoCommentPageParam videoCommentPageParam5 = this.LIZLLL;
                    if (videoCommentPageParam5 != null) {
                        fromGroupId = videoCommentPageParam5.getFromGroupId();
                    } else {
                        fromGroupId = null;
                    }
                    VideoCommentPageParam videoCommentPageParam6 = this.LIZLLL;
                    if (videoCommentPageParam6 != null) {
                        feedLiveShareParams = videoCommentPageParam6.getFeedLiveShareParams();
                    }
                    CommentStatisticsPart2.LJI(new C1054620dRR(videoCommentPageParam3, enterFrom, commentRoot4, cid, true, user2, zIsHotPlayer, fromGroupId, feedLiveShareParams, params.LIZ, str, strYk1, params.LIZIZ, params.LIZJ, pageId));
                }

                @Override // X.InterfaceC1040320d4N
                public final void LIZ(C1040310d4M params, Exception exc) {
                    int i2;
                    Context contextLJIIIZ;
                    C1038270d14 c1038270d14;
                    C1038060d0j c1038060d0j;
                    Intrinsics.checkNotNullParameter(params, "params");
                    AbstractC1040350d4Q<?> abstractC1040350d4Q = this.LIZ;
                    if (abstractC1040350d4Q != null && (c1038270d14 = (C1038270d14) abstractC1040350d4Q.LJIIIIZZ(C1038270d14.class)) != null && (c1038060d0j = (C1038060d0j) c1038270d14.LIZLLL) != null) {
                        c1038270d14.LJJII(c1038060d0j);
                        c1038270d14.LJJI(c1038060d0j);
                    }
                    int i3 = params.LIZLLL;
                    if (i3 != 1) {
                        if (i3 == 2) {
                            i2 = R.string.__res_0x7f11b4dc;
                        } else {
                            return;
                        }
                    } else {
                        i2 = R.string.__res_0x7f112497;
                    }
                    AbstractC1040350d4Q<?> abstractC1040350d4Q2 = this.LIZ;
                    if (abstractC1040350d4Q2 != null) {
                        contextLJIIIZ = abstractC1040350d4Q2.LJIIIZ();
                    } else {
                        contextLJIIIZ = null;
                    }
                    C819590Vyk.LJFF(contextLJIIIZ, exc, i2);
                }

                /* JADX WARN: Removed duplicated region for block: B:37:0x0092  */
                /* JADX WARN: Removed duplicated region for block: B:91:0x0182  */
                @Override // X.InterfaceC1040320d4N
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZLLL(X.C1040310d4M r12, com.ss.android.ugc.aweme.comment.model.CommentDiggResponse r13) throws org.json.JSONException {
                    /*
                        Method dump skipped, instructions count: 421
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1041340d61.LIZLLL(X.0d4M, com.ss.android.ugc.aweme.comment.model.CommentDiggResponse):void");
                }
            };
            buryAction = new BuryAction();
        }
        arrayList.add(baseAction);
        arrayList.add(buryAction);
        linkedHashMap.put(1, baseAction);
        linkedHashMap.put(2, baseAction);
        linkedHashMap.put(3, buryAction);
        linkedHashMap.put(4, buryAction);
        arrayList2.add(new InterfaceC1040260d4H() { // from class: X.0d4K
            @Override // X.InterfaceC1040260d4H
            public final boolean LIZ(C1040280d4J params, final Function0<Unit> resume) {
                String groupId;
                String enterFrom;
                String enterFrom2;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(resume, "resume");
                VideoCommentPageParam videoCommentPageParam = params.LIZIZ;
                C0VSS c0vss = new C0VSS();
                String groupId2 = null;
                if (videoCommentPageParam != null) {
                    groupId = videoCommentPageParam.getGroupId();
                } else {
                    groupId = null;
                }
                c0vss.LIZ.putString("group_id", groupId);
                if (videoCommentPageParam != null) {
                    groupId2 = videoCommentPageParam.getGroupId();
                }
                c0vss.LIZ.putString("log_pb", C16EO.LJIJ(groupId2));
                Bundle bundle = c0vss.LIZ;
                String str = "";
                if (!AccountProxyService.userService().isLogin() && C08EC.LIZIZ()) {
                    if (CommentDualAlignmentLoginActionExp.LIZ() && videoCommentPageParam != null && !videoCommentPageParam.isLandscape()) {
                        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                        String enterFrom3 = videoCommentPageParam.getEnterFrom();
                        if (enterFrom3 != null) {
                            str = enterFrom3;
                        }
                        AccountProxyService.showLogin(currentActivity, str, "like_comment", bundle, new AccountProxyService.OnLoginCallback() { // from class: X.07jH
                            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                            public final /* synthetic */ void onResultCancelled(Bundle bundle2) {
                                AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle2);
                            }

                            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                            public final void onResultOK() {
                                resume.invoke();
                            }
                        });
                        return false;
                    }
                    Activity currentActivity2 = AppMonitor.INSTANCE.getCurrentActivity();
                    if (videoCommentPageParam != null && (enterFrom2 = videoCommentPageParam.getEnterFrom()) != null) {
                        str = enterFrom2;
                    }
                    AccountProxyService.showLogin(currentActivity2, str, "like_comment", bundle);
                    return false;
                }
                Activity currentActivity3 = AppMonitor.INSTANCE.getCurrentActivity();
                if (currentActivity3 != null) {
                    AwemeLoginGuideService awemeLoginGuideService = C0VU2.LIZ;
                    if (videoCommentPageParam != null && (enterFrom = videoCommentPageParam.getEnterFrom()) != null) {
                        str = enterFrom;
                    }
                    if (C0VU2.LIZ(currentActivity3, bundle, str, "like_comment")) {
                        return false;
                    }
                }
                return true;
            }
        });
        arrayList2.add(new InterfaceC1040260d4H() { // from class: X.0d4I
            @Override // X.InterfaceC1040260d4H
            public final boolean LIZ(C1040280d4J params, Function0<Unit> resume) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(resume, "resume");
                C1040310d4M c1040310d4M = params.LIZ;
                Comment comment = c1040310d4M.LIZ;
                CommentRoot<?> commentRoot = params.LIZJ;
                VideoCommentPageParam videoCommentPageParam = params.LIZIZ;
                if (!c1040310d4M.LJ && (C1068710doA.LIZ(commentRoot, videoCommentPageParam, 5) || C1047160dFP.LIZ.isDuringPosting(comment) || comment.getCid() == null)) {
                    return false;
                }
                AppContextManager appContextManager = AppContextManager.INSTANCE;
                if (!NetworkUtils.isNetworkAvailable(appContextManager.getApplicationContext())) {
                    DmtToast.makeNeutralToast(appContextManager.getApplicationContext(), R.string.network_unavailable).show();
                    return false;
                }
                return true;
            }
        });
        arrayList2.add(new DiggInteractiveInterceptor());
    }

    public final void LIZIZ(C1040280d4J c1040280d4J, int i, Function0<Unit> function0) {
        if (i >= ((ArrayList) this.LJIIIIZZ).size()) {
            function0.invoke();
        } else if (((InterfaceC1040260d4H) ((ArrayList) this.LJIIIIZZ).get(i)).LIZ(c1040280d4J, new ALambdaS65S0301000_24(this, (InteractiveViewModel) c1040280d4J, (C1040280d4J) i, (int) function0, (Function0<Unit>) 1))) {
            LIZIZ(c1040280d4J, i + 1, function0);
        }
    }
}
