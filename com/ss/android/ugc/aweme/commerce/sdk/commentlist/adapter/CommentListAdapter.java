package com.ss.android.ugc.aweme.commerce.sdk.commentlist.adapter;

import X.AbstractC1051800dMt;
import X.C1039520d35;
import X.C1042350d7e;
import X.C1042750d8I;
import X.C1044620dBJ;
import X.C1046450dEG;
import X.C1050560dKt;
import X.C1050820dLJ;
import X.C1050850dLM;
import X.C1051560dMV;
import X.C1051640dMd;
import X.C1051770dMq;
import X.C1051780dMr;
import X.C1051870dN0;
import X.C1052170dNU;
import X.C10W6;
import X.C1680806bL;
import X.C644350P9a;
import X.C858960Xg3;
import X.InterfaceC1039280d2h;
import X.InterfaceC1041550d6M;
import X.InterfaceC1051880dN1;
import X.InterfaceC2072107xM;
import Y.ACListenerS30S0200000_17;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.uikit.recyclerview.RecyclerViewWithFooterAdapter;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.api.CmtVhUiUpdateEvent;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.param.CommentListPanelConfig;
import com.ss.android.ugc.aweme.comment.param.CommentListScene;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.commerce.sdk.commentlist.manager.DisplayCommentManager;
import com.ss.android.ugc.aweme.commerce.sdk.commentlist.manager.PostCommentManager;
import com.ss.android.ugc.aweme.commerce.sdk.commentlist.viewholder.CommentViewHolder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.CommentEvaluatePageBuildExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentListAdapter extends RecyclerViewWithFooterAdapter {
    public final C1050560dKt a;
    public final DisplayCommentManager b;
    public final RecyclerView c;
    public final List<AbstractC1051800dMt> d;
    public C1051560dMV e;
    public final Lazy f;
    public final Lazy g;
    public PostCommentManager h;

    @Override // com.bytedance.ies.uikit.recyclerview.RecyclerViewWithFooterAdapter
    public final int getBasicItemCount() {
        return ((ArrayList) this.d).size();
    }

    @Override // com.bytedance.ies.uikit.recyclerview.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        return ((AbstractC1051800dMt) ((ArrayList) this.d).get(i)).LIZJ();
    }

    @Override // com.bytedance.ies.uikit.recyclerview.RecyclerViewWithFooterAdapter
    public final void onBindFooterViewHolder(RecyclerView.ViewHolder viewHolder) {
        C1051560dMV c1051560dMV;
        if ((viewHolder instanceof C1051560dMV) && (c1051560dMV = (C1051560dMV) viewHolder) != null) {
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(c1051560dMV.a.getContext());
            builderCreateDefaultBuilder.setColorMode(0);
            c1051560dMV.b.setBuilder(builderCreateDefaultBuilder);
        }
    }

    @Override // com.bytedance.ies.uikit.recyclerview.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateFooterViewHolder(ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d072d, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        C1051560dMV c1051560dMV = new C1051560dMV(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        this.e = c1051560dMV;
        Intrinsics.checkNotNull(c1051560dMV, "null cannot be cast to non-null type com.ss.android.ugc.aweme.commerce.sdk.commentlist.viewholder.LoadMoreViewHolder");
        return c1051560dMV;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        InterfaceC1041550d6M interfaceC1041550d6M;
        Comment comment;
        String cid;
        C1046450dEG c1046450dEG;
        C1051640dMd c1051640dMd;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if ((holder instanceof InterfaceC1041550d6M) && (interfaceC1041550d6M = (InterfaceC1041550d6M) holder) != null && (comment = interfaceC1041550d6M.getComment()) != null && comment.isNeedHint()) {
            Comment comment2 = interfaceC1041550d6M.getComment();
            String str = null;
            if (comment2 != null) {
                cid = comment2.getCid();
            } else {
                cid = null;
            }
            PostCommentManager postCommentManager = this.h;
            if (postCommentManager != null && (c1046450dEG = postCommentManager.b) != null && (c1051640dMd = c1046450dEG.a) != null) {
                str = c1051640dMd.LIZLLL;
            }
            if (Intrinsics.areEqual(cid, str)) {
                ((InterfaceC2072107xM) this.g.getValue()).LIZ(interfaceC1041550d6M.getItemView());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        Comment comment;
        String replyToReplyId;
        String cid;
        String replyId;
        String aid;
        String authorUid;
        String authorUid2;
        String enterFrom;
        String uid;
        Long l;
        Aweme aweme;
        Aweme aweme2;
        Aweme aweme3;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        Long l2 = null;
        if (holder instanceof InterfaceC1041550d6M) {
            comment = ((InterfaceC1041550d6M) holder).getComment();
        } else {
            comment = null;
        }
        DisplayCommentManager displayCommentManager = this.b;
        if (displayCommentManager != null && comment != null) {
            if (Intrinsics.areEqual(comment.getReplyId(), "0")) {
                replyId = comment.getCid();
                cid = null;
                replyToReplyId = null;
            } else if (!Intrinsics.areEqual(comment.getReplyId(), "0") && Intrinsics.areEqual(comment.getReplyToReplyId(), "0")) {
                replyToReplyId = comment.getReplyId();
                cid = comment.getCid();
                replyId = comment.getReplyId();
            } else {
                replyToReplyId = comment.getReplyToReplyId();
                cid = comment.getCid();
                replyId = comment.getReplyId();
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("comment_board_tab_name", "review_tab");
            eventMapBuilderNewBuilder.appendParam("review_id", comment.getGroupId());
            eventMapBuilderNewBuilder.appendParam("comment_category", C1044620dBJ.LJIIIZ(comment));
            C1046450dEG c1046450dEG = displayCommentManager.LIZIZ;
            if (c1046450dEG != null && (aweme3 = c1046450dEG.c) != null) {
                aid = aweme3.getAid();
            } else {
                aid = null;
            }
            eventMapBuilderNewBuilder.appendParam("group_id", aid);
            C1046450dEG c1046450dEG2 = displayCommentManager.LIZIZ;
            if (c1046450dEG2 != null && (aweme2 = c1046450dEG2.c) != null) {
                authorUid = aweme2.getAuthorUid();
            } else {
                authorUid = null;
            }
            eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
            C1046450dEG c1046450dEG3 = displayCommentManager.LIZIZ;
            if (c1046450dEG3 != null && (aweme = c1046450dEG3.c) != null) {
                authorUid2 = aweme.getAuthorUid();
            } else {
                authorUid2 = null;
            }
            eventMapBuilderNewBuilder.appendParam("is_author", C10W6.LJJ(authorUid2) ? 1 : 0);
            C1046450dEG c1046450dEG4 = displayCommentManager.LIZIZ;
            if (c1046450dEG4 != null) {
                enterFrom = c1046450dEG4.getEnterFrom();
            } else {
                enterFrom = null;
            }
            eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
            User user = comment.getUser();
            if (user != null) {
                uid = user.getUid();
            } else {
                uid = null;
            }
            eventMapBuilderNewBuilder.appendParam("comment_user_id", uid);
            eventMapBuilderNewBuilder.appendParam("parent_comment_id", replyToReplyId);
            eventMapBuilderNewBuilder.appendParamIfNotNull("secondary_comment_id", cid);
            eventMapBuilderNewBuilder.appendParam("one_level_comment_id", replyId);
            eventMapBuilderNewBuilder.appendParam("comment_id", comment.getCid());
            eventMapBuilderNewBuilder.appendParam("product_scene", "comment_product_tab");
            PostCommentManager postCommentManager = displayCommentManager.LIZJ;
            if (postCommentManager != null) {
                l = postCommentManager.e;
            } else {
                l = null;
            }
            eventMapBuilderNewBuilder.appendParam("product_id", l);
            PostCommentManager postCommentManager2 = displayCommentManager.LIZJ;
            if (postCommentManager2 != null) {
                l2 = postCommentManager2.d;
            }
            eventMapBuilderNewBuilder.appendParam("product_comment_id", l2);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("comment_duration", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commerce.sdk.commentlist.manager.DisplayCommentManager", "com.ss.android.ugc.aweme.commerce.sdk.commentlist.manager.DisplayCommentManager", "mobCommentDuration", "(Lcom/ss/android/ugc/aweme/comment/model/Comment;)V", "0");
        }
    }

    public final int LLLLJI(int i, String str) {
        if (getBasicItemCount() == 0) {
            return -1;
        }
        int size = this.d.size();
        for (int i2 = 0; i2 < size; i2++) {
            AbstractC1051800dMt abstractC1051800dMt = (AbstractC1051800dMt) ((ArrayList) this.d).get(i2);
            if (abstractC1051800dMt.LIZJ() == i && StringUtils.equal(abstractC1051800dMt.LIZ(), str)) {
                return i2;
            }
        }
        return -1;
    }

    public final void LLLLIL(int i, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        int size = ((ArrayList) this.d).size();
        for (int i2 = 0; i2 < size; i2++) {
            AbstractC1051800dMt abstractC1051800dMt = (AbstractC1051800dMt) ((ArrayList) this.d).get(i2);
            if (abstractC1051800dMt.LIZJ() == i && Intrinsics.areEqual(abstractC1051800dMt.LIZ(), str)) {
                ArrayList arrayList = new ArrayList(this.d);
                ((ArrayList) this.d).remove(i2);
                C1680806bL.LIZ(this, arrayList, this.d);
                return;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.ies.uikit.recyclerview.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        InterfaceC1051880dN1 interfaceC1051880dN1;
        C858960Xg3 c858960Xg3;
        GenericDraweeHierarchy hierarchy;
        RoundingParams roundingParams;
        InterfaceC1041550d6M interfaceC1041550d6M;
        CommentViewHolder commentViewHolder;
        int basicItemViewType = getBasicItemViewType(i);
        if (basicItemViewType != 2) {
            if (basicItemViewType != 3) {
                if (basicItemViewType != 307) {
                    if ((viewHolder instanceof CommentViewHolder) && (commentViewHolder = (CommentViewHolder) viewHolder) != null) {
                        Object obj = ((ArrayList) this.d).get(i);
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.commerce.sdk.commentlist.model.ProCmtData");
                        commentViewHolder.h2(((C1051770dMq) obj).LIZ, this.a, this.h, i);
                        return;
                    }
                    return;
                }
                if (!(viewHolder instanceof InterfaceC1041550d6M) || (interfaceC1041550d6M = (InterfaceC1041550d6M) viewHolder) == null) {
                    return;
                }
                Object obj2 = ((ArrayList) this.d).get(i);
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.commerce.sdk.commentlist.model.CommentData");
                interfaceC1041550d6M.D0(new CommentItemViewState(((C1050850dLM) obj2).LIZ));
                return;
            }
            if (!(viewHolder instanceof C858960Xg3) || (c858960Xg3 = (C858960Xg3) viewHolder) == null) {
                return;
            }
            Object obj3 = ((ArrayList) this.d).get(i);
            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.commerce.sdk.commentlist.model.CmtGuide");
            C1051870dN0 c1051870dN0 = (C1051870dN0) obj3;
            PostCommentManager postCommentManager = this.h;
            UrlModel avatarThumb = C10W6.LIZJ().getAvatarThumb();
            SmartAvatarImageView smartAvatarImageView = c858960Xg3.a;
            if (smartAvatarImageView != null && (hierarchy = smartAvatarImageView.getHierarchy()) != null && (roundingParams = hierarchy.getRoundingParams()) != null) {
                roundingParams.setBorderWidth(UnitUtils.dp2px(0.5d));
                roundingParams.setBorderColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c858960Xg3.itemView.getContext(), R.color.const_lSecondary));
            }
            FrescoHelper.LIZJ(c858960Xg3.a, avatarThumb);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c858960Xg3.itemView, new ACListenerS30S0200000_17(postCommentManager, c1051870dN0, 0));
            return;
        }
        if (!(viewHolder instanceof InterfaceC1051880dN1) || (interfaceC1051880dN1 = (InterfaceC1051880dN1) viewHolder) == null) {
            return;
        }
        Object obj4 = ((ArrayList) this.d).get(i);
        Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type com.ss.android.ugc.aweme.commerce.sdk.commentlist.model.LoadMoreButton");
        interfaceC1051880dN1.LLLLZI(((C1051780dMr) obj4).LIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [X.0d3A] */
    @Override // com.bytedance.ies.uikit.recyclerview.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
        Aweme aweme;
        String aid;
        C1046450dEG c1046450dEG;
        Aweme aweme2;
        C1046450dEG c1046450dEG2;
        Intrinsics.checkNotNullParameter(parent, "parent");
        C644350P9a c644350P9a = null;
        if (i != 2) {
            if (i != 3) {
                if (i != 307) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d072c, parent, false);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                    return new CommentViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                }
                CommentService.LIZ.getClass();
                CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
                DisplayCommentManager displayCommentManager = this.b;
                if (displayCommentManager != null && (c1046450dEG2 = displayCommentManager.LIZIZ) != null) {
                    aweme = c1046450dEG2.c;
                } else {
                    aweme = null;
                }
                CommentRoot<?> commentRootLIZ = C1050820dLJ.LIZ(aweme);
                DisplayCommentManager displayCommentManager2 = this.b;
                if (displayCommentManager2 != null && (c1046450dEG = displayCommentManager2.LIZIZ) != null && (aweme2 = c1046450dEG.c) != null) {
                    aid = aweme2.getAid();
                } else {
                    aid = null;
                }
                VideoCommentPageParam videoCommentPageParam = new VideoCommentPageParam(aid, "ProductPage", 0, CommentListScene.PRODUCT_EVALUATION);
                CommentListPanelConfig.Companion.getClass();
                C1052170dNU c1052170dNU = new C1052170dNU();
                c1052170dNU.LIZJ = !CommentEvaluatePageBuildExp.LIZ();
                videoCommentPageParam.setCommentListPanelConfig(c1052170dNU.LIZ());
                videoCommentPageParam.setLongPressSupportShareIm(false);
                videoCommentPageParam.setLongPanelStrategy("product");
                ?? r1 = new InterfaceC1039280d2h(commentRootLIZ, videoCommentPageParam) { // from class: X.0d3A
                    public final CommentRoot<?> LIZ;
                    public final VideoCommentPageParam LIZIZ;
                    public final Context LIZJ = null;
                    public final Fragment LIZLLL = null;
                    public final InterfaceC1038370d1E LJ = null;

                    @Override // X.InterfaceC1039280d2h
                    public final boolean LIZJ() {
                        return false;
                    }

                    @Override // X.InterfaceC1039280d2h
                    public final boolean LIZLLL() {
                        return false;
                    }

                    @Override // X.InterfaceC1039280d2h
                    public final boolean LJ() {
                        return false;
                    }

                    @Override // X.InterfaceC1039280d2h
                    public final boolean LJI() {
                        return false;
                    }

                    @Override // X.InterfaceC1039280d2h
                    public final VideoCommentPageParam LIZ() {
                        return this.LIZIZ;
                    }

                    @Override // X.InterfaceC1039280d2h
                    public final InterfaceC1038370d1E LJFF() {
                        return this.LJ;
                    }

                    @Override // X.InterfaceC1039280d2h
                    public final CommentRoot<?> LJIIJJI() {
                        return this.LIZ;
                    }

                    @Override // X.InterfaceC1039280d2h
                    public final Context getContext() {
                        return this.LIZJ;
                    }

                    @Override // X.InterfaceC1039280d2h
                    public final Fragment getFragment() {
                        return this.LIZLLL;
                    }

                    @Override // X.InterfaceC1039280d2h
                    public final boolean LIZIZ(Comment comment) {
                        if (comment != null && comment.getReplyToUserName() != null) {
                            if (comment.getReplyId() == null || Intrinsics.areEqual(comment.getReplyId(), "0")) {
                                if (comment.getReplyToReplyId() != null && !Intrinsics.areEqual(comment.getReplyToReplyId(), "0")) {
                                    return true;
                                }
                                return false;
                            }
                            return true;
                        }
                        return false;
                    }

                    {
                        this.LIZ = commentRootLIZ;
                        this.LIZIZ = videoCommentPageParam;
                    }
                };
                DisplayCommentManager displayCommentManager3 = this.b;
                if (displayCommentManager3 != null) {
                    c644350P9a = displayCommentManager3.LIZLLL;
                }
                C1039520d35 c1039520d35LJJLIIJ = commentServiceLLLL.LJJLIIJ(parent, r1, c644350P9a);
                Intrinsics.checkNotNull(c1039520d35LJJLIIJ, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.ViewHolder");
                return c1039520d35LJJLIIJ;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0729, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
            return new C858960Xg3(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        }
        CommentService.LIZ.getClass();
        CommentService commentServiceLLLL2 = CommentServiceImpl.LLLL();
        DisplayCommentManager displayCommentManager4 = this.b;
        if (displayCommentManager4 != null) {
            c644350P9a = displayCommentManager4.LIZLLL;
        }
        C1042350d7e c1042350d7eLJJLIIIJLJLI = commentServiceLLLL2.LJJLIIIJLJLI(parent, c644350P9a);
        Intrinsics.checkNotNull(c1042350d7eLJJLIIIJLJLI, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.ViewHolder");
        return c1042350d7eLJJLIIIJLJLI;
    }

    public CommentListAdapter(C1050560dKt c1050560dKt, DisplayCommentManager displayCommentManager, RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.a = c1050560dKt;
        this.b = displayCommentManager;
        this.c = recyclerView;
        this.d = new ArrayList();
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 419));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 420));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List<Object> payloads) {
        CmtVhUiUpdateEvent cmtVhUiUpdateEvent;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            onBindViewHolder(holder, i);
            return;
        }
        Object obj = payloads.get(0);
        if (!(obj instanceof CmtVhUiUpdateEvent) || (cmtVhUiUpdateEvent = (CmtVhUiUpdateEvent) obj) == null) {
            return;
        }
        int i2 = C1042750d8I.LIZ[cmtVhUiUpdateEvent.ordinal()];
        if (i2 != 1) {
            if (i2 != 2 || !(holder instanceof InterfaceC1041550d6M)) {
                return;
            }
            ((InterfaceC1041550d6M) holder).V();
            return;
        }
        if (!(holder instanceof InterfaceC1041550d6M)) {
            return;
        }
        ((InterfaceC1041550d6M) holder).LLLI();
    }
}
