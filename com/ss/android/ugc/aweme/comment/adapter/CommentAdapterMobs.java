package com.ss.android.ugc.aweme.comment.adapter;

import X.C1037980d0b;
import X.C1042830d8Q;
import X.C1043910dAA;
import X.C1044620dBJ;
import X.C1044780dBZ;
import X.C1045850dDI;
import X.C1046710dEg;
import X.C1052020dNF;
import X.C1054440dR9;
import X.C1054450dRA;
import X.C1661410tE8;
import X.C508360Jpv;
import X.InterfaceC1040120d43;
import X.InterfaceC1043310d9C;
import X.InterfaceC1069600dpb;
import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.CommentFeatureSettingsForDiggBuryChain;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentAdapterMobs {
    public final BaseCommentAdapter<ICommentItem> LIZ;
    public final Context LIZIZ;
    public final C1045850dDI LIZJ;
    public final HashMap<Long, Long> LIZLLL;
    public final HashMap<String, Boolean> LJ;
    public long LJFF;
    public Integer LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;

    public final CommentRoot<?> LIZIZ() {
        return this.LIZ.LLLZ();
    }

    public final VideoCommentPageParam LIZLLL() {
        return this.LIZ.LLLZIL();
    }

    public final String LIZJ() {
        VideoCommentPageParam videoCommentPageParamLLLZIL = this.LIZ.LLLZIL();
        if (videoCommentPageParamLLLZIL != null) {
            return videoCommentPageParamLLLZIL.getCommentTag();
        }
        return null;
    }

    public final List<ICommentItem> LIZ() {
        List<ICommentItem> listIm;
        InterfaceC1043310d9C interfaceC1043310d9C = this.LIZ.E;
        if (interfaceC1043310d9C == null || (listIm = interfaceC1043310d9C.im()) == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return listIm;
    }

    public final void LJ() {
        Aweme awemeLIZIZ;
        Integer numValueOf;
        int length;
        Integer numValueOf2;
        String desc;
        CommentRoot<?> commentRootLIZIZ = LIZIZ();
        Integer numValueOf3 = null;
        if (commentRootLIZIZ != null && (awemeLIZIZ = C1052020dNF.LIZIZ(commentRootLIZIZ)) != null && !CollectionUtils.isEmpty(awemeLIZIZ.images) && LIZLLL() != null) {
            VideoCommentPageParam videoCommentPageParamLIZLLL = LIZLLL();
            if ((videoCommentPageParamLIZLLL != null && videoCommentPageParamLIZLLL.isSlidesDetail()) || !this.LJIIIIZZ) {
                return;
            }
            InterfaceC1069600dpb familiarFeedStaticsService = FamiliarFeedService.INSTANCE.getFamiliarFeedStaticsService();
            C1661410tE8 c1661410tE8 = new C1661410tE8();
            c1661410tE8.LIZ = this.LIZIZ;
            String strLIZJ = LIZJ();
            if (strLIZJ != null) {
                c1661410tE8.LIZIZ = strLIZJ;
            }
            String aid = awemeLIZIZ.getAid();
            if (aid != null) {
                c1661410tE8.LIZJ = aid;
            }
            List<ImageUrlStruct> list = awemeLIZIZ.images;
            if (list != null) {
                numValueOf = Integer.valueOf(list.size());
            } else {
                numValueOf = null;
            }
            c1661410tE8.LIZIZ(numValueOf);
            VideoCommentPageParam videoCommentPageParamLIZLLL2 = LIZLLL();
            if (videoCommentPageParamLIZLLL2 != null) {
                numValueOf3 = Integer.valueOf(videoCommentPageParamLIZLLL2.getSlidesPhotoPosition());
            }
            c1661410tE8.LIZJ(numValueOf3);
            if (!TextUtils.isEmpty(awemeLIZIZ.getDesc()) && (desc = awemeLIZIZ.getDesc()) != null) {
                length = desc.length();
            } else {
                length = 0;
            }
            c1661410tE8.LJIIIZ = length;
            VideoCommentPageParam videoCommentPageParamLIZLLL3 = LIZLLL();
            if (videoCommentPageParamLIZLLL3 != null && (numValueOf2 = Integer.valueOf(videoCommentPageParamLIZLLL3.getPageType())) != null) {
                c1661410tE8.LJI = numValueOf2.intValue();
            }
            familiarFeedStaticsService.LJIIIIZZ(c1661410tE8.LIZ());
            this.LJIIIIZZ = false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:158:0x0294  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(boolean r23) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 803
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.adapter.CommentAdapterMobs.LJI(boolean):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01eb A[PHI: r4
      0x01eb: PHI (r4v17 int) = (r4v7 int), (r4v18 int) binds: [B:178:0x036f, B:101:0x01e9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0479  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(com.ss.android.ugc.aweme.comment.api.ICommentItem r20) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 1324
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.adapter.CommentAdapterMobs.LJII(com.ss.android.ugc.aweme.comment.api.ICommentItem):void");
    }

    public final void LJFF(int i, String type) {
        ICommentItem iCommentItem;
        String strLIZ;
        String uid;
        String authorUid;
        String groupId;
        String requestId;
        User user;
        Intrinsics.checkNotNullParameter(type, "type");
        Boolean bool = this.LJ.get(type);
        if (bool == null || !bool.booleanValue()) {
            String authorUid2 = null;
            if (i >= 0 && i < LIZ().size()) {
                iCommentItem = LIZ().get(i);
                if (iCommentItem != null) {
                    strLIZ = C1043910dAA.LIZ(iCommentItem);
                } else {
                    strLIZ = null;
                }
            } else {
                iCommentItem = null;
                strLIZ = null;
            }
            if (iCommentItem instanceof InterfaceC1040120d43) {
                Comment comment = ((InterfaceC1040120d43) iCommentItem).getComment();
                if (comment != null && (user = comment.getUser()) != null) {
                    uid = user.getUid();
                } else {
                    uid = null;
                }
            } else {
                uid = "";
            }
            String strLIZJ = LIZJ();
            VideoCommentPageParam videoCommentPageParamLIZLLL = LIZLLL();
            if (videoCommentPageParamLIZLLL != null) {
                authorUid = videoCommentPageParamLIZLLL.getAuthorUid();
            } else {
                authorUid = null;
            }
            VideoCommentPageParam videoCommentPageParamLIZLLL2 = LIZLLL();
            if (videoCommentPageParamLIZLLL2 != null) {
                groupId = videoCommentPageParamLIZLLL2.getGroupId();
            } else {
                groupId = null;
            }
            VideoCommentPageParam videoCommentPageParamLIZLLL3 = LIZLLL();
            if (videoCommentPageParamLIZLLL3 != null) {
                requestId = videoCommentPageParamLIZLLL3.getRequestId();
            } else {
                requestId = null;
            }
            VideoCommentPageParam videoCommentPageParamLIZLLL4 = LIZLLL();
            if (videoCommentPageParamLIZLLL4 != null) {
                authorUid2 = videoCommentPageParamLIZLLL4.getAuthorUid();
            }
            C1046710dEg c1046710dEg = new C1046710dEg(type, strLIZJ, authorUid, groupId, requestId, strLIZ, i, TextUtils.equals(authorUid2, AccountProxyService.userService().getCurUserId()), uid);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("type", c1046710dEg.LIZ);
            eventMapBuilderNewBuilder.appendParam("order", c1046710dEg.LIZIZ + 1);
            eventMapBuilderNewBuilder.appendParam("enter_from", c1046710dEg.LIZJ);
            eventMapBuilderNewBuilder.appendParam("author_id", c1046710dEg.LIZLLL);
            eventMapBuilderNewBuilder.appendParam("group_id", c1046710dEg.LJ);
            eventMapBuilderNewBuilder.appendParam("impr_id", c1046710dEg.LJFF);
            eventMapBuilderNewBuilder.appendParam("comment_id", c1046710dEg.LJI);
            eventMapBuilderNewBuilder.appendParam("comment_user_id", c1046710dEg.LJII);
            eventMapBuilderNewBuilder.appendParam("is_author", c1046710dEg.LJIIIIZZ ? 1 : 0);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("top_content_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentViewStatistics", "com.ss.android.ugc.aweme.comment.statistics.CommentViewStatistics", "mobTopCommentTypeShow", "(Lcom/ss/android/ugc/aweme/comment/statistics/TopCommentTypeShowMobParams;)V", ProfileManager.VERSION);
            this.LJ.put(type, Boolean.TRUE);
        }
    }

    public CommentAdapterMobs(BaseCommentAdapter<ICommentItem> commentAdapter, RecyclerView recyclerView, Fragment fragment) {
        Intrinsics.checkNotNullParameter(commentAdapter, "commentAdapter");
        this.LIZ = commentAdapter;
        Context context = recyclerView != null ? recyclerView.getContext() : null;
        this.LIZIZ = context;
        this.LIZLLL = new HashMap<>();
        this.LJ = new HashMap<>();
        this.LJFF = -1L;
        this.LJIIIIZZ = true;
        if (!CommentFeatureSettingsForDiggBuryChain.LIZ() && (context instanceof FragmentActivity)) {
            this.LIZJ = C1042830d8Q.LIZIZ((FragmentActivity) context);
        }
        if (fragment != null) {
            C1037980d0b.LIZ(fragment).f.observe(fragment, new C508360Jpv(new ALambdaS908S0100000_24(this, 137)));
        }
    }

    public final void LJIIIIZZ(Comment comment, String str, boolean z) {
        String cid;
        int i;
        String strLIZJ;
        String enterMethod;
        String enterMethod2;
        String groupId;
        String aid;
        Aweme aliasAweme;
        String scene;
        String enterFrom;
        String groupId2;
        String insertCids;
        String scene2;
        int iLIZLLL;
        List<Comment> listQH;
        String str2 = "";
        int i2 = -1;
        if (comment == null) {
            cid = "";
            i = -1;
        } else {
            if (comment.getCommentType() == 2) {
                cid = comment.getReplyId();
                if (cid == null) {
                    cid = "";
                }
                InterfaceC1043310d9C interfaceC1043310d9C = this.LIZ.E;
                if (interfaceC1043310d9C != null) {
                    iLIZLLL = interfaceC1043310d9C.wU0(cid);
                } else {
                    iLIZLLL = -1;
                }
                InterfaceC1043310d9C interfaceC1043310d9C2 = this.LIZ.E;
                if (interfaceC1043310d9C2 != null && (listQH = interfaceC1043310d9C2.QH(cid)) != null && comment.getReplyToReplyId() != null) {
                    int size = listQH.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        if (Intrinsics.areEqual(comment.getReplyToReplyId(), listQH.get(i3).getCid())) {
                            i2 = i3;
                        }
                    }
                }
            } else if (comment.getCommentType() == 1) {
                cid = comment.getCid();
                if (cid == null) {
                    cid = "";
                }
                InterfaceC1043310d9C interfaceC1043310d9C3 = this.LIZ.E;
                if (interfaceC1043310d9C3 != null) {
                    iLIZLLL = interfaceC1043310d9C3.wU0(cid);
                } else {
                    iLIZLLL = -1;
                }
            } else {
                cid = comment.getCid();
                if (cid == null) {
                    cid = "";
                }
                iLIZLLL = C1044780dBZ.LIZLLL(comment.getCid(), LIZ());
            }
            i = i2;
            i2 = iLIZLLL;
        }
        if (z) {
            VideoCommentPageParam videoCommentPageParamLIZLLL = LIZLLL();
            if (videoCommentPageParamLIZLLL != null) {
                enterFrom = videoCommentPageParamLIZLLL.getEnterFrom();
            } else {
                enterFrom = null;
            }
            VideoCommentPageParam videoCommentPageParamLIZLLL2 = LIZLLL();
            if (videoCommentPageParamLIZLLL2 != null) {
                groupId2 = videoCommentPageParamLIZLLL2.getGroupId();
            } else {
                groupId2 = null;
            }
            int i4 = i2 + 1;
            int i5 = i + 1;
            String strLJIIIZ = C1044620dBJ.LJIIIZ(comment);
            VideoCommentPageParam videoCommentPageParamLIZLLL3 = LIZLLL();
            if (videoCommentPageParamLIZLLL3 != null) {
                insertCids = videoCommentPageParamLIZLLL3.getInsertCids();
            } else {
                insertCids = null;
            }
            CommentRoot<?> commentRootLIZIZ = LIZIZ();
            VideoCommentPageParam videoCommentPageParamLIZLLL4 = LIZLLL();
            if (videoCommentPageParamLIZLLL4 != null) {
                scene2 = videoCommentPageParamLIZLLL4.getScene();
            } else {
                scene2 = null;
            }
            C1054440dR9.LJIIJJI(new C1054450dRA(enterFrom, str, groupId2, cid, i4, i5, strLJIIIZ, insertCids, commentRootLIZIZ, scene2, comment, 2048));
            return;
        }
        if (!TextUtils.equals("click_comment_chain", LIZJ()) && !TextUtils.equals("comment_reply", LIZJ()) && !TextUtils.equals("video_reply", LIZJ()) && !TextUtils.equals("click_comment_bubble", LIZJ())) {
            if (!TextUtils.equals("message", LIZJ()) && !TextUtils.equals("push", LIZJ())) {
                enterMethod2 = LIZJ();
                strLIZJ = "click_comment_button";
            } else {
                if (TextUtils.equals("message", LIZJ())) {
                    strLIZJ = "notification";
                } else {
                    strLIZJ = LIZJ();
                }
                enterMethod2 = LIZJ();
            }
        } else {
            strLIZJ = LIZJ();
            VideoCommentPageParam videoCommentPageParamLIZLLL5 = LIZLLL();
            if (videoCommentPageParamLIZLLL5 != null) {
                enterMethod = videoCommentPageParamLIZLLL5.getEnterMethod();
            } else {
                enterMethod = null;
            }
            if (TextUtils.isEmpty(enterMethod)) {
                enterMethod2 = LIZJ();
            } else {
                VideoCommentPageParam videoCommentPageParamLIZLLL6 = LIZLLL();
                if (videoCommentPageParamLIZLLL6 != null) {
                    enterMethod2 = videoCommentPageParamLIZLLL6.getEnterMethod();
                } else {
                    enterMethod2 = null;
                }
            }
        }
        VideoCommentPageParam videoCommentPageParamLIZLLL7 = LIZLLL();
        if (videoCommentPageParamLIZLLL7 != null) {
            groupId = videoCommentPageParamLIZLLL7.getGroupId();
        } else {
            groupId = null;
        }
        int i6 = i2 + 1;
        int i7 = i + 1;
        String strLJIIIZ2 = C1044620dBJ.LJIIIZ(comment);
        VideoCommentPageParam videoCommentPageParamLIZLLL8 = LIZLLL();
        if (videoCommentPageParamLIZLLL8 != null && (scene = videoCommentPageParamLIZLLL8.getScene()) != null) {
            str2 = scene;
        }
        EventMapBuilder eventMapBuilderLIZ = C1054440dR9.LIZ(new C1054450dRA(enterMethod2, strLIZJ, groupId, cid, i6, i7, strLJIIIZ2, null, null, str2, comment, 2432));
        eventMapBuilderLIZ.appendParamIfNotNull(Scene.SCENE_SERVICE, str2);
        if (comment != null && (aliasAweme = comment.getAliasAweme()) != null) {
            aid = aliasAweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderLIZ.appendParam("comment_group_id", aid);
        C1044620dBJ.LIZIZ("video_comment_show", eventMapBuilderLIZ);
    }
}
