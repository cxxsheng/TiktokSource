package com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.action;

import X.AbstractC1040100d41;
import X.AbstractC1040350d4Q;
import X.AbstractC1040360d4R;
import X.AbstractC1041430d6A;
import X.C0HUT;
import X.C0O3W;
import X.C0W1N;
import X.C1006140cBF;
import X.C1037100czB;
import X.C1038180d0v;
import X.C1038190d0w;
import X.C1038240d11;
import X.C1040310d4M;
import X.C1041110d5e;
import X.C1041290d5w;
import X.C1041370d64;
import X.C1041380d65;
import X.C1041400d67;
import X.C1041440d6B;
import X.C1041470d6E;
import X.C1041840d6p;
import X.C1041850d6q;
import X.C1042830d8Q;
import X.C1043750d9u;
import X.C1043800d9z;
import X.C1044480dB5;
import X.C1044620dBJ;
import X.C1044770dBY;
import X.C1045080dC3;
import X.C1045850dDI;
import X.C1047100dFJ;
import X.C1048340dHJ;
import X.C1050820dLJ;
import X.C1051100dLl;
import X.C1052020dNF;
import X.C1054590dRO;
import X.C1054620dRR;
import X.C1054640dRT;
import X.C1062810dee;
import X.C1068710doA;
import X.C14R0;
import X.C2255111D8g;
import X.C619730OCi;
import X.C819590Vyk;
import X.C889680YoV;
import X.InterfaceC1044450dB2;
import X.InterfaceC1051350dMA;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.bottom.bottomright.DiggComponent;
import com.ss.android.ugc.aweme.comment.event.CommentEventDiggParam;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentDiggResponse;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.param.DiggStage;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.settings.CommentControlUtil;
import com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsPart2;
import com.ss.android.ugc.aweme.comment.ui.CommentViewDelegate;
import com.ss.android.ugc.aweme.comment.ui.diggbury.view.DiggNewView2;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feedliveshare.model.FeedLiveShareParams;
import com.ss.android.ugc.aweme.privacy.PartSeeScene;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS382S0000000_24;
import kotlin.jvm.internal.AFLambdaS484S0000000_24;
import kotlin.jvm.internal.ALambdaS549S0200000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class DiggAction extends AbstractC1041430d6A {
    public final Lazy LIZLLL;
    public final Lazy LJ;

    @Override // X.AbstractC1041430d6A
    public final List<Integer> LJIILIIL() {
        return (List) this.LIZLLL.getValue();
    }

    @Override // X.AbstractC1041430d6A
    public final C1041440d6B LIZ(C1040310d4M diggParam) {
        Intrinsics.checkNotNullParameter(diggParam, "diggParam");
        C1041440d6B c1041440d6BLIZ = super.LIZ(diggParam);
        c1041440d6BLIZ.LJIILL = diggParam.LIZ.isUserTendToReply();
        return c1041440d6BLIZ;
    }

    @Override // X.AbstractC1041430d6A
    public final boolean LIZIZ(C1041470d6E event) {
        Aweme awemeLIZIZ;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!super.LIZIZ(event)) {
            return false;
        }
        C1040310d4M c1040310d4M = event.LIZLLL;
        Comment comment = c1040310d4M.LIZ;
        C1038190d0w c1038190d0w = new C1038190d0w(PartSeeScene.DIGG);
        c1038190d0w.LIZIZ = CollectionsKt__CollectionsKt.mutableListOf(comment.getUser());
        CommentRoot<?> commentRootLJFF = LJFF();
        Object obj = null;
        if (commentRootLJFF != null) {
            awemeLIZIZ = C1052020dNF.LIZIZ(commentRootLJFF);
        } else {
            awemeLIZIZ = null;
        }
        C14R0 c14r0 = new C14R0(awemeLIZIZ, c1038190d0w, AFLambdaS382S0000000_24.get$arr$(31), new ALambdaS549S0200000_24(this, event, 26));
        if (c1040310d4M.LIZLLL == 1 && !C1044620dBJ.LJJII(comment)) {
            C2255111D8g.LIZIZ.LIZLLL(c14r0);
            return false;
        }
        List<Integer> list = event.LJ;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (LJIILIIL().contains(Integer.valueOf(((Number) next).intValue()))) {
                    obj = next;
                    break;
                }
            }
            Integer num = (Integer) obj;
            if (num != null && num.intValue() == 1 && c1040310d4M.LIZ.isUserDigged()) {
                return false;
            }
        }
        return true;
    }

    @Override // X.AbstractC1041430d6A
    public final void LJIIJJI(C1041380d65 event) throws JSONException {
        CommentViewDelegate commentViewDelegate;
        C1044480dB5 c1044480dB5;
        boolean zBooleanValue;
        String str;
        String groupId;
        String str2;
        String groupId2;
        String enterFrom;
        C1045850dDI c1045850dDI;
        CommentRoot<?> commentRootLJFF;
        Aweme awemeLIZIZ;
        CommentRoot<?> commentRootLIZ;
        CommentViewDelegate commentViewDelegate2;
        Aweme awemeLIZIZ2;
        Boolean boolLJJLIIJ;
        CommentRoot<?> commentRootLJFF2;
        Aweme awemeLIZIZ3;
        String city;
        String eventType;
        Intrinsics.checkNotNullParameter(event, "event");
        InterfaceC1051350dMA commentTrackNode = null;
        if (event.LIZLLL.LIZLLL == 1 && (commentRootLJFF2 = LJFF()) != null && (awemeLIZIZ3 = C1052020dNF.LIZIZ(commentRootLJFF2)) != null && (city = awemeLIZIZ3.getCity()) != null && TextUtils.equals(city, C1006140cBF.LIZJ())) {
            VideoCommentPageParam videoCommentPageParamLJI = LJI();
            if (videoCommentPageParamLJI != null) {
                eventType = videoCommentPageParamLJI.getEventType();
            } else {
                eventType = null;
            }
            if (TextUtils.equals(eventType, "homepage_hot") && C0W1N.LIZIZ.LIZIZ().booleanValue() && C0HUT.LIZJ.LIZ(AccountProxyService.userService().getCurUser().getUid()).booleanValue()) {
                DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f1183aa, 1).show();
            }
        }
        if (C1044770dBY.LIZ) {
            C1041110d5e c1041110d5e = InterfaceC1044450dB2.D2;
            LifecycleOwner lifecycleOwnerLJIILIIL = this.LIZJ.LJIILIIL();
            c1041110d5e.getClass();
            InterfaceC1044450dB2 interfaceC1044450dB2LIZ = C1041110d5e.LIZ(lifecycleOwnerLJIILIIL);
            if (interfaceC1044450dB2LIZ != null) {
                interfaceC1044450dB2LIZ.wJ0(event.LJI);
            }
        } else {
            C1043750d9u c1043750d9uLJ = LJ();
            if (c1043750d9uLJ != null && (commentViewDelegate = c1043750d9uLJ.F) != null && (c1044480dB5 = commentViewDelegate.f9016m) != null) {
                c1044480dB5.LJIIIIZZ(event.LJI);
            }
        }
        Comment comment = event.LIZIZ;
        CommentDiggResponse commentDiggResponse = event.LJI;
        if (commentDiggResponse != null && (boolLJJLIIJ = commentDiggResponse.LJJLIIJ()) != null) {
            zBooleanValue = boolLJJLIIJ.booleanValue();
        } else {
            zBooleanValue = false;
        }
        CommentItemViewState commentItemViewStateLIZLLL = LIZLLL(comment);
        if (commentItemViewStateLIZLLL != null) {
            commentItemViewStateLIZLLL.LJJIIZI(zBooleanValue);
        }
        VideoCommentPageParam videoCommentPageParamLJI2 = LJI();
        if (videoCommentPageParamLJI2 != null && !videoCommentPageParamLJI2.isLandscape() && !C1068710doA.LIZIZ() && !C1045080dC3.LIZ(this.LIZ) && (((c1045850dDI = (C1045850dDI) this.LJ.getValue()) == null || !c1045850dDI.f) && (commentRootLJFF = LJFF()) != null && C1052020dNF.LJIILJJIL(commentRootLJFF) && !C1047100dFJ.LJII(LJFF()) && comment.isUserDigged() && zBooleanValue)) {
            CommentRoot<?> commentRootLJFF3 = LJFF();
            if (commentRootLJFF3 != null) {
                awemeLIZIZ = C1052020dNF.LIZIZ(commentRootLJFF3);
            } else {
                awemeLIZIZ = null;
            }
            CommentRoot<?> commentRootLJFF4 = LJFF();
            if (commentRootLJFF4 != null && (awemeLIZIZ2 = C1052020dNF.LIZIZ(commentRootLJFF4)) != null) {
                commentRootLIZ = C1050820dLJ.LIZ(awemeLIZIZ2);
            } else {
                commentRootLIZ = null;
            }
            if (CommentControlUtil.LJ(commentRootLIZ)) {
                CommentControlUtil.LIZ.getClass();
                if (!CommentControlUtil.LIZLLL(awemeLIZIZ) && CommentControlUtil.LIZ(commentRootLIZ) && !CommentControlUtil.LJI(commentRootLIZ)) {
                    C1041110d5e c1041110d5e2 = InterfaceC1044450dB2.D2;
                    LifecycleOwner lifecycleOwnerLJIILIIL2 = this.LIZJ.LJIILIIL();
                    c1041110d5e2.getClass();
                    InterfaceC1044450dB2 interfaceC1044450dB2LIZ2 = C1041110d5e.LIZ(lifecycleOwnerLJIILIIL2);
                    C1043750d9u c1043750d9uLJ2 = LJ();
                    if (c1043750d9uLJ2 != null) {
                        commentViewDelegate2 = c1043750d9uLJ2.F;
                    } else {
                        commentViewDelegate2 = null;
                    }
                    if (!C1044770dBY.LIZ(interfaceC1044450dB2LIZ2, commentViewDelegate2, comment)) {
                        if (commentItemViewStateLIZLLL != null) {
                            commentItemViewStateLIZLLL.LJJIIZ(3);
                        }
                        C1043750d9u c1043750d9uLJ3 = LJ();
                        if (c1043750d9uLJ3 != null) {
                            c1043750d9uLJ3.Zk1(comment.getCid(), AFLambdaS484S0000000_24.get$arr$(0), this.LIZJ.LJIILIIL());
                        }
                    }
                }
            }
        }
        if (LJII(event.LIZLLL.LIZLLL) && event.LJFF != DiggStage.Sync) {
            new C1041370d64(event.LIZLLL, event.LIZ).LIZIZ();
        }
        if (event.LJFF != DiggStage.Sync) {
            CommentEventDiggParam commentEventDiggParam = new CommentEventDiggParam(comment.getCid(), comment.getDiggCount(), comment.getUserDigged());
            Object[] objArr = new Object[2];
            VideoCommentPageParam videoCommentPageParamLJI3 = LJI();
            if (videoCommentPageParamLJI3 != null) {
                groupId = videoCommentPageParamLJI3.getGroupId();
            } else {
                groupId = null;
            }
            objArr[0] = groupId;
            objArr[1] = commentEventDiggParam;
            EventBusWrapper.post(new C1051100dLl(2, objArr));
            C1043800d9z.LIZ(event.LIZLLL.LIZLLL, comment.getCid());
            if (LJI() != null) {
                if (comment.getUserDigged() == 1) {
                    str2 = "comment_digg";
                } else {
                    str2 = "comment_digg_cancel";
                }
                HashMap map = new HashMap();
                map.put("cid", comment.getCid());
                map.put("is_digged", Integer.valueOf(comment.getUserDigged()));
                VideoCommentPageParam videoCommentPageParamLJI4 = LJI();
                if (videoCommentPageParamLJI4 != null) {
                    groupId2 = videoCommentPageParamLJI4.getGroupId();
                } else {
                    groupId2 = null;
                }
                VideoCommentPageParam videoCommentPageParamLJI5 = LJI();
                if (videoCommentPageParamLJI5 != null) {
                    enterFrom = videoCommentPageParamLJI5.getEnterFrom();
                } else {
                    enterFrom = null;
                }
                EventBusWrapper.post(new C889680YoV(groupId2, str2, enterFrom, new JSONObject(map)));
            }
        }
        if (comment.isUserDigged()) {
            str = "cell_digg_tap";
        } else {
            str = "cell_digg_cancel_tap";
        }
        C1041850d6q c1041850d6q = new C1041850d6q(str, C0O3W.LIZIZ(this.LIZIZ), LJFF(), comment, true, 96);
        VideoCommentPageParam videoCommentPageParamLJI6 = LJI();
        if (videoCommentPageParamLJI6 != null) {
            commentTrackNode = videoCommentPageParamLJI6.getCommentTrackNode();
        }
        C1041840d6p.LIZ(c1041850d6q, commentTrackNode);
    }

    @Override // X.AbstractC1041430d6A
    public final void LJIIIIZZ(C1041380d65 event, RecyclerView.ViewHolder holder) {
        int i;
        AbstractC1040100d41 abstractC1040100d41;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(holder, "holder");
        if ((holder instanceof AbstractC1040100d41) && (abstractC1040100d41 = (AbstractC1040100d41) holder) != null) {
            abstractC1040100d41.LJJIIJ();
        }
        if (LJII(event.LIZLLL.LIZLLL)) {
            if (event.LIZLLL.LIZLLL == 1) {
                i = R.string.__res_0x7f112497;
            } else {
                i = R.string.__res_0x7f11b4dc;
            }
            C819590Vyk.LJFF(this.LIZ, event.LJII, i);
        }
    }

    @Override // X.AbstractC1041430d6A
    public final void LJIIJ(C1041470d6E event, int i) throws JSONException {
        boolean z;
        String str;
        String strYk1;
        String enterFrom;
        String fromGroupId;
        String strLIZIZ;
        String eventType;
        String str2;
        String uid;
        User userLIZIZ;
        User userLIZIZ2;
        String uid2;
        User user;
        String uid3;
        Intrinsics.checkNotNullParameter(event, "event");
        C1040310d4M c1040310d4M = event.LIZLLL;
        int i2 = c1040310d4M.LIZLLL;
        Comment comment = c1040310d4M.LIZ;
        CommentRoot<?> commentRootLJFF = LJFF();
        boolean zIsHotPlayer = false;
        if (commentRootLJFF != null && (userLIZIZ2 = commentRootLJFF.LIZIZ()) != null && (uid2 = userLIZIZ2.getUid()) != null && comment != null && (user = comment.getUser()) != null && (uid3 = user.getUid()) != null && Intrinsics.areEqual(uid2, uid3) && i2 == 1) {
            RelationService.INSTANCE.feedService().LJIIL(commentRootLJFF.LIZ, "comment_digg_author");
        }
        CommentRoot<?> commentRootLJFF2 = LJFF();
        if (commentRootLJFF2 != null && commentRootLJFF2.LJ()) {
            z = true;
        } else {
            z = false;
        }
        String enterFrom2 = null;
        FeedLiveShareParams feedLiveShareParams = null;
        if (z && !C1044620dBJ.LJJII(event.LIZIZ) && i2 == 1 && ((strLIZIZ = C1037100czB.LIZIZ(event.LIZIZ)) == null || strLIZIZ.length() == 0)) {
            VideoCommentPageParam videoCommentPageParamLJI = LJI();
            if (videoCommentPageParamLJI != null) {
                eventType = videoCommentPageParamLJI.getEventType();
            } else {
                eventType = null;
            }
            CommentRoot<?> commentRootLJFF3 = LJFF();
            if (commentRootLJFF3 != null) {
                str2 = commentRootLJFF3.LIZ;
            } else {
                str2 = null;
            }
            CommentRoot<?> commentRootLJFF4 = LJFF();
            if (commentRootLJFF4 != null && (userLIZIZ = commentRootLJFF4.LIZIZ()) != null) {
                uid = userLIZIZ.getUid();
            } else {
                uid = null;
            }
            C1062810dee.LIZLLL(event.LIZIZ, eventType, str2, uid);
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
        if (LJII(i2)) {
            if (i == 1) {
                String pageId = BtmSDK.INSTANCE.getPageId(PageFinder.via(this.LIZIZ));
                VideoCommentPageParam videoCommentPageParamLJI2 = LJI();
                VideoCommentPageParam videoCommentPageParamLJI3 = LJI();
                if (videoCommentPageParamLJI3 != null) {
                    enterFrom = videoCommentPageParamLJI3.getEnterFrom();
                } else {
                    enterFrom = null;
                }
                CommentRoot<?> commentRootLJFF5 = LJFF();
                String cid = event.LIZLLL.LIZ.getCid();
                User user2 = event.LIZLLL.LIZ.getUser();
                VideoCommentPageParam videoCommentPageParamLJI4 = LJI();
                if (videoCommentPageParamLJI4 != null) {
                    zIsHotPlayer = videoCommentPageParamLJI4.isHotPlayer();
                }
                VideoCommentPageParam videoCommentPageParamLJI5 = LJI();
                if (videoCommentPageParamLJI5 != null) {
                    fromGroupId = videoCommentPageParamLJI5.getFromGroupId();
                } else {
                    fromGroupId = null;
                }
                VideoCommentPageParam videoCommentPageParamLJI6 = LJI();
                if (videoCommentPageParamLJI6 != null) {
                    feedLiveShareParams = videoCommentPageParamLJI6.getFeedLiveShareParams();
                }
                C1040310d4M c1040310d4M2 = event.LIZLLL;
                CommentStatisticsPart2.LJI(new C1054620dRR(videoCommentPageParamLJI2, enterFrom, commentRootLJFF5, cid, true, user2, zIsHotPlayer, fromGroupId, feedLiveShareParams, c1040310d4M2.LIZ, str, strYk1, c1040310d4M2.LIZIZ, c1040310d4M2.LIZJ, pageId));
                return;
            }
            VideoCommentPageParam videoCommentPageParamLJI7 = LJI();
            if (videoCommentPageParamLJI7 != null) {
                enterFrom2 = videoCommentPageParamLJI7.getEnterFrom();
            }
            CommentRoot<?> commentRootLJFF6 = LJFF();
            Comment comment2 = event.LIZIZ;
            VideoCommentPageParam videoCommentPageParamLJI8 = LJI();
            C1040310d4M c1040310d4M3 = event.LIZLLL;
            C1054590dRO.LJII(new C1054640dRT(enterFrom2, commentRootLJFF6, comment2, videoCommentPageParamLJI8, c1040310d4M3.LIZIZ, c1040310d4M3.LIZJ, null, null, 192));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiggAction(Fragment fragment, FragmentActivity activity, C1041400d67 dependency) {
        super(fragment, activity, dependency);
        Intrinsics.checkNotNullParameter(dependency, "dependency");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZLLL = LazyKt__LazyJVMKt.lazy((DiggAction$diggTypes$2) new Function0<List<Integer>>() { // from class: com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.action.DiggAction$diggTypes$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ List<Integer> invoke() {
                ArrayList arrayList = new ArrayList();
                arrayList.add(1);
                arrayList.add(2);
                return arrayList;
            }
        });
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(activity, 292));
    }

    @Override // X.AbstractC1041430d6A
    public final void LJIIL(C1041380d65 event, RecyclerView.ViewHolder holder, int i) {
        AbstractC1040100d41 abstractC1040100d41;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(holder, "holder");
        Integer numLIZJ = LIZJ(event);
        if (numLIZJ != null) {
            numLIZJ.intValue();
            if ((holder instanceof AbstractC1040100d41) && (abstractC1040100d41 = (AbstractC1040100d41) holder) != null) {
                abstractC1040100d41.l2(event.LIZIZ);
            }
        }
        LJIIJJI(event);
    }

    @Override // X.AbstractC1041430d6A
    public final void LJIIIZ(C1041380d65 event, RecyclerView.ViewHolder holder, int i) {
        AbstractC1040360d4R abstractC1040360d4R;
        boolean z;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(holder, "holder");
        if ((holder instanceof AbstractC1040100d41) && (abstractC1040360d4R = (AbstractC1040360d4R) holder) != null) {
            long diggCount = event.LIZIZ.getDiggCount();
            DiggComponent diggComponent = (DiggComponent) abstractC1040360d4R.h2(DiggComponent.class);
            if (diggComponent != null) {
                DiggNewView2 diggNewView2 = diggComponent.LJI;
                if (diggNewView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("diggNewView");
                    diggNewView2 = null;
                }
                if (i == 1) {
                    z = true;
                } else {
                    z = false;
                }
                diggNewView2.LIZJ(diggCount, z, true);
                C619730OCi.LIZ();
            }
            AbstractC1040350d4Q abstractC1040350d4QH2 = abstractC1040360d4R.h2(C1038240d11.class);
            if (abstractC1040350d4QH2 != null) {
                abstractC1040350d4QH2.LJIILLIIL(new C1038180d0v(null));
            }
        }
    }
}
