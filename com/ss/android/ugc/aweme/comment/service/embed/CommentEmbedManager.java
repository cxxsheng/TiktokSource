package com.ss.android.ugc.aweme.comment.service.embed;

import X.AbstractC1040100d41;
import X.C03B7;
import X.C0QSZ;
import X.C1041280d5v;
import X.C1048960dIJ;
import X.C1049880dJn;
import X.C1050030dK2;
import X.C1050060dK5;
import X.C1050070dK6;
import X.C1050120dKB;
import X.C1050140dKD;
import X.C1050240dKN;
import X.C1050790dLG;
import X.C1050820dLJ;
import X.C1051840dMx;
import X.C1054560dRL;
import X.C1060860dbV;
import X.C1060870dbW;
import X.C2035907rW;
import X.C644350P9a;
import X.C788170UpA;
import X.InterfaceC1050040dK3;
import X.InterfaceC1050100dK9;
import X.InterfaceC1050160dKF;
import X.InterfaceC1050200dKJ;
import X.InterfaceC1051350dMA;
import android.animation.ValueAnimator;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.ContentComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.ImageCommentComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.ReplyComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.ReplyRelationComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.TimeComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.UserNameComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.VHSharedDataComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.holders.embed.LoadMoreViewStateKt;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentItemList;
import com.ss.android.ugc.aweme.comment.service.embed.CommentEmbedManager;
import com.ss.android.ugc.aweme.comment.statistics.CommentMobParameters;
import com.ss.android.ugc.aweme.comment.statistics.SupportedCmtTrackChainEvents;
import com.ss.android.ugc.aweme.comment.util.CommentAnimManager;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentColorViewModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS382S0000000_24;
import kotlin.jvm.internal.ALambdaS149S1100000_24;
import kotlin.jvm.internal.ALambdaS247S0300000_24;
import kotlin.jvm.internal.ALambdaS549S0200000_24;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.ALambdaS92S1300000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes18.dex */
public final class CommentEmbedManager implements C0QSZ {
    public final C1051840dMx LIZ;
    public final RecyclerView LIZIZ;
    public final HashMap<Integer, Integer> LIZJ;
    public final CommentEmbedDataCenter LIZLLL;
    public final CommentEmbedPostManager LJ;
    public final InterfaceC1050040dK3 LJFF;
    public final C1048960dIJ LJI;
    public final C1050030dK2 LJII;
    public String LJIIIIZZ;

    @Override // X.C0QSZ
    public final void LIZIZ() {
        String str;
        CommentEmbedDataFetcher<CommentItemList> commentEmbedDataFetcherLIZ;
        List listTake;
        List<Object> list = this.LJFF.getItems();
        CommentEmbedDataCenter commentEmbedDataCenter = this.LIZLLL;
        commentEmbedDataCenter.getClass();
        Intrinsics.checkNotNullParameter(list, "list");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            arrayList.add(obj);
            C2035907rW c2035907rWLJ = commentEmbedDataCenter.LJI.LJ(obj);
            if (c2035907rWLJ.LIZ > 0) {
                String groupId = commentEmbedDataCenter.LJI.LIZJ(obj);
                C1050070dK6 c1050070dK6 = commentEmbedDataCenter.LIZLLL.get(groupId);
                if (c1050070dK6 == null) {
                    C1050120dKB c1050120dKB = new C1050120dKB(groupId);
                    c1050070dK6 = new C1050070dK6();
                    String str2 = c1050120dKB.LIZ;
                    Intrinsics.checkNotNullParameter(str2, "<set-?>");
                    c1050070dK6.LJFF = str2;
                    c1050070dK6.LIZIZ = 0;
                    c1050070dK6.LIZJ = 0L;
                    c1050070dK6.LIZLLL = 0;
                    c1050070dK6.LJ = 0;
                }
                commentEmbedDataCenter.LIZLLL.put(groupId, c1050070dK6);
                c1050070dK6.LIZJ = c2035907rWLJ.LIZ;
                if (LoadMoreViewStateKt.LIZ.invoke(Integer.valueOf(c1050070dK6.LIZIZ)).booleanValue()) {
                    C1049880dJn c1049880dJn = commentEmbedDataCenter.LIZIZ;
                    c1049880dJn.getClass();
                    Intrinsics.checkNotNullParameter(groupId, "groupId");
                    List<Comment> list2 = c1049880dJn.LIZ.get(groupId);
                    if (list2 != null && (listTake = CollectionsKt___CollectionsKt.take(list2, c1050070dK6.LIZLLL)) != null) {
                        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listTake, 10));
                        Iterator it = listTake.iterator();
                        while (it.hasNext()) {
                            arrayList2.add(commentEmbedDataCenter.LJI.LIZ((Comment) it.next()));
                        }
                        arrayList.addAll(arrayList2);
                    }
                }
                arrayList.add(commentEmbedDataCenter.LJI.LIZLLL(c1050070dK6));
            }
        }
        this.LJFF.LLILIL(arrayList);
        C1050030dK2 c1050030dK2 = this.LJII;
        if (c1050030dK2.LJFF) {
            c1050030dK2.LJFF = false;
            C1050140dKD c1050140dKD = c1050030dK2.LIZ.LJIIIIZZ;
            if (c1050140dKD != null && (str = c1050140dKD.LIZIZ) != null) {
                CommentEmbedDataCenter commentEmbedDataCenter2 = c1050030dK2.LIZIZ;
                ALambdaS149S1100000_24 aLambdaS149S1100000_24 = new ALambdaS149S1100000_24(c1050030dK2, str, 2);
                commentEmbedDataCenter2.getClass();
                C1050140dKD c1050140dKD2 = commentEmbedDataCenter2.LIZ.LJIIIIZZ;
                if (c1050140dKD2 != null) {
                    C1050070dK6 c1050070dK62 = commentEmbedDataCenter2.LIZLLL.get(c1050140dKD2.LIZ);
                    if (c1050070dK62 == null) {
                        C1050120dKB c1050120dKB2 = new C1050120dKB(c1050140dKD2.LIZ);
                        c1050070dK62 = new C1050070dK6();
                        String str3 = c1050120dKB2.LIZ;
                        Intrinsics.checkNotNullParameter(str3, "<set-?>");
                        c1050070dK62.LJFF = str3;
                        c1050070dK62.LIZIZ = 0;
                        c1050070dK62.LIZJ = 0L;
                        c1050070dK62.LIZLLL = 0;
                        c1050070dK62.LJ = 0;
                    }
                    commentEmbedDataCenter2.LIZLLL.put(c1050140dKD2.LIZ, c1050070dK62);
                    if (c1050070dK62.LIZIZ == 0 && (commentEmbedDataFetcherLIZ = commentEmbedDataCenter2.LIZ(commentEmbedDataCenter2.LJFF.LIZ(3, c1050140dKD2.LIZ, c1050140dKD2.LIZIZ))) != null) {
                        commentEmbedDataFetcherLIZ.LIZJ(new ALambdaS247S0300000_24(commentEmbedDataCenter2, (CommentEmbedDataCenter) c1050140dKD2, (C1050140dKD) aLambdaS149S1100000_24, (Function1<? super List<? extends Object>, Unit>) 14));
                        C788170UpA.LIZ(commentEmbedDataFetcherLIZ, commentEmbedDataCenter2.LIZ.LIZ);
                        commentEmbedDataFetcherLIZ.LIZLLL();
                    }
                }
            }
        }
    }

    @Override // X.C0QSZ
    public final boolean LJFF(int i) {
        if (this.LIZJ.get(Integer.valueOf(i)) != null) {
            return true;
        }
        return false;
    }

    public CommentEmbedManager(C1051840dMx commentEmbedParam) {
        CommentColorMode commentColorMode;
        Intrinsics.checkNotNullParameter(commentEmbedParam, "commentEmbedParam");
        this.LIZ = commentEmbedParam;
        RecyclerView recyclerView = commentEmbedParam.LIZIZ;
        this.LIZIZ = recyclerView;
        InterfaceC1050100dK9 commentEmbedMapper = commentEmbedParam.LJFF;
        HashMap<Integer, Integer> map = new HashMap<>();
        this.LIZJ = map;
        CommentEmbedDataCenter commentEmbedDataCenter = new CommentEmbedDataCenter(commentEmbedParam);
        this.LIZLLL = commentEmbedDataCenter;
        CommentEmbedPostManager commentEmbedPostManager = new CommentEmbedPostManager(commentEmbedParam, commentEmbedDataCenter);
        this.LJ = commentEmbedPostManager;
        this.LJFF = commentEmbedParam.LJ;
        this.LJI = new C1048960dIJ(C1050820dLJ.LIZ(commentEmbedParam.LIZJ), C1050790dLG.LIZLLL(commentEmbedParam), new CommentEmbedLoadMoreListener(commentEmbedParam, commentEmbedDataCenter), new C1050240dKN(commentEmbedParam, commentEmbedPostManager, commentEmbedDataCenter).LIZLLL);
        this.LJII = new C1050030dK2(commentEmbedParam, commentEmbedDataCenter);
        Intrinsics.checkNotNullParameter(commentEmbedMapper, "commentEmbedMapper");
        map.put(Integer.valueOf(commentEmbedMapper.LIZIZ(0)), 0);
        map.put(Integer.valueOf(commentEmbedMapper.LIZIZ(1)), 1);
        recyclerView.addOnChildAttachStateChangeListener(new RecyclerView.OnChildAttachStateChangeListener() { // from class: X.0dFL
            @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
            public final void onChildViewAttachedToWindow(View view) {
                AbstractC1040100d41 abstractC1040100d41;
                Comment comment;
                Intrinsics.checkNotNullParameter(view, "view");
                RecyclerView.ViewHolder childViewHolder = this.a.LIZIZ.getChildViewHolder(view);
                C1050030dK2 c1050030dK2 = this.a.LJII;
                c1050030dK2.getClass();
                if ((childViewHolder instanceof C1039530d36) && (abstractC1040100d41 = (AbstractC1040100d41) childViewHolder) != null && (comment = abstractC1040100d41.c) != null && comment.getCid() != null && CollectionsKt___CollectionsKt.contains(c1050030dK2.LJII, comment.getCid())) {
                    c1050030dK2.LJI.LIZ(((AbstractC1040100d41) childViewHolder).getItemView());
                    CommentAnimManager commentAnimManager = c1050030dK2.LJI;
                    ((ValueAnimator) commentAnimManager.LJFF.getValue()).start();
                    commentAnimManager.LJ = 1;
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
            public final void onChildViewDetachedFromWindow(View view) {
                Comment comment;
                AbstractC1040100d41 abstractC1040100d41;
                Comment comment2;
                String replyToReplyId;
                String cid;
                String replyId;
                String authorUid;
                Intrinsics.checkNotNullParameter(view, "view");
                Object childViewHolder = this.a.LIZIZ.getChildViewHolder(view);
                CommentEmbedManager commentEmbedManager = this.a;
                commentEmbedManager.getClass();
                String uid = null;
                if (childViewHolder instanceof InterfaceC1041550d6M) {
                    comment = ((InterfaceC1041550d6M) childViewHolder).getComment();
                } else {
                    comment = null;
                }
                C1051840dMx commentEmbedParam2 = commentEmbedManager.LIZ;
                Intrinsics.checkNotNullParameter(commentEmbedParam2, "commentEmbedParam");
                if (comment != null) {
                    if (Intrinsics.areEqual(comment.getReplyId(), "0")) {
                        replyId = comment.getCid();
                        cid = null;
                        replyToReplyId = null;
                    } else if (Intrinsics.areEqual(comment.getReplyToReplyId(), "0")) {
                        replyToReplyId = comment.getReplyId();
                        cid = comment.getCid();
                        replyId = comment.getReplyId();
                    } else {
                        replyToReplyId = comment.getReplyToReplyId();
                        cid = comment.getCid();
                        replyId = comment.getReplyId();
                    }
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("review_id", comment.getGroupId());
                    eventMapBuilderNewBuilder.appendParam("comment_category", C1044620dBJ.LJIIIZ(comment));
                    eventMapBuilderNewBuilder.appendParam("group_id", comment.getGroupId());
                    Aweme aweme = commentEmbedParam2.LIZJ;
                    if (aweme != null) {
                        authorUid = aweme.getAuthorUid();
                    } else {
                        authorUid = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
                    eventMapBuilderNewBuilder.appendParam("enter_from", C1050790dLG.LIZIZ(commentEmbedParam2));
                    User user = comment.getUser();
                    if (user != null) {
                        uid = user.getUid();
                    }
                    eventMapBuilderNewBuilder.appendParam("comment_user_id", uid);
                    eventMapBuilderNewBuilder.appendParam("parent_comment_id", replyToReplyId);
                    eventMapBuilderNewBuilder.appendParamIfNotNull("secondary_comment_id", cid);
                    eventMapBuilderNewBuilder.appendParam("one_level_comment_id", replyId);
                    eventMapBuilderNewBuilder.appendParam("comment_id", comment.getCid());
                    Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                    C1053220dPB.LIZ(eventMapBuilderNewBuilder, C1050790dLG.LIZLLL(commentEmbedParam2).getCommentTrackNode(), SupportedCmtTrackChainEvents.COMMENT_DURATION);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("comment_duration", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.service.embed.CommentEmbedMobUtils", "com.ss.android.ugc.aweme.comment.service.embed.CommentEmbedMobUtils", "mobCommentDuration", "(Lcom/ss/android/ugc/aweme/comment/model/Comment;Lcom/ss/android/ugc/aweme/comment/param/embed/CommentEmbedParam;)V", "0");
                }
                C1050030dK2 c1050030dK2 = commentEmbedManager.LJII;
                c1050030dK2.getClass();
                if ((childViewHolder instanceof C1039530d36) && (comment2 = (abstractC1040100d41 = (AbstractC1040100d41) childViewHolder).c) != null && comment2.getCid() != null && CollectionsKt___CollectionsKt.contains(c1050030dK2.LJII, comment2.getCid())) {
                    CommentAnimManager commentAnimManager = c1050030dK2.LJI;
                    View view2 = abstractC1040100d41.getItemView();
                    commentAnimManager.getClass();
                    Intrinsics.checkNotNullParameter(view2, "view");
                    if (((ArrayList) commentAnimManager.LIZLLL).remove(view2)) {
                        view2.setBackgroundColor(commentAnimManager.LIZJ);
                    }
                    TypeIntrinsics.asMutableCollection(c1050030dK2.LJII).remove(comment2.getCid());
                }
            }
        });
        if (commentEmbedParam.LJIIIZ) {
            commentColorMode = CommentColorMode.MODE_DARK;
        } else {
            commentColorMode = CommentColorMode.MODE_LIGHT;
        }
        CommentColorViewModel commentColorViewModelLIZIZ = C1041280d5v.LIZIZ(commentEmbedParam.LIZ.getActivity());
        if (commentColorViewModelLIZIZ != null) {
            commentColorViewModelLIZIZ.cl1(commentColorMode);
        }
        C1054560dRL.LIZ(C1050790dLG.LIZLLL(commentEmbedParam), new InterfaceC1051350dMA() { // from class: com.ss.android.ugc.aweme.comment.service.embed.CommentEmbedManager.2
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
                CommentEmbedManager commentEmbedManager = CommentEmbedManager.this;
                if (commentEmbedManager.LJIIIIZZ == null) {
                    return;
                }
                C1060860dbV c1060860dbVLIZ = C1060870dbW.LIZ(new ALambdaS549S0200000_24(params, commentEmbedManager, 28));
                c1060860dbVLIZ.LIZIZ = eventName;
                c1060860dbVLIZ.LIZ(SupportedCmtTrackChainEvents.POST_COMMENT);
                CommentEmbedManager.this.LJIIIIZZ = null;
            }
        });
    }

    @Override // X.C0QSZ
    public final void LIZJ(int i, RecyclerView.ViewHolder viewHolder) {
        LJI(i, new ALambdaS905S0100000_21(viewHolder, 16), new ALambdaS908S0100000_24(viewHolder, ReportExperiment.MASK_REPORT));
    }

    @Override // X.C0QSZ
    public final void LIZLLL(long j, String enterMethod) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        this.LJIIIIZZ = enterMethod;
        CommentEmbedPostManager commentEmbedPostManager = this.LJ;
        String strValueOf = String.valueOf(j);
        commentEmbedPostManager.getClass();
        if (strValueOf != null) {
            ALambdaS92S1300000_24 aLambdaS92S1300000_24 = new ALambdaS92S1300000_24(commentEmbedPostManager, strValueOf, (User) null, (CommentMobParameters) null, 0);
            if (commentEmbedPostManager.LJI(aLambdaS92S1300000_24)) {
                aLambdaS92S1300000_24.invoke();
            }
        }
    }

    @Override // X.C0QSZ
    public final RecyclerView.ViewHolder LIZ(int i, ViewGroup parent) throws Throwable {
        int iIntValue;
        int i2;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Integer num = this.LIZJ.get(Integer.valueOf(i));
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        final C1048960dIJ context = this.LJI;
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
        if (iIntValue != 1) {
            i2 = R.layout.__res_0x7f0d0468;
        } else {
            i2 = R.layout.__res_0x7f0d0467;
        }
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, i2, parent, false);
        if (iIntValue == 0) {
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            final C644350P9a c644350P9a = context.LJI;
            return new AbstractC1040100d41(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, context, c644350P9a) { // from class: X.0d36
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC1040350d4Q[]{new VHSharedDataComponent(context, c644350P9a, 4), new C1039820d3Z(false), new UserNameComponent(), new C1039890d3g(), new C1038290d16(), new ReplyRelationComponent(), new C1039540d37(), new C1039330d2m(), new TimeComponent(), new C1038520d1T(), new ReplyComponent(), new C1033840ctv(), new ImageCommentComponent(), new C1039630d3G(), new ContentComponent(), new C1039360d2p(false, false)}));
                    Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
                }
            };
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1050060dK5(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, context.LJFF);
    }

    @Override // X.C0QSZ
    public final boolean LJ(RecyclerView.ViewHolder holder, int i, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            return false;
        }
        LJI(i, new ALambdaS247S0300000_24((List) payloads, (List<Object>) this, (CommentEmbedManager) holder, (RecyclerView.ViewHolder) 17), AFLambdaS382S0000000_24.get$arr$(48));
        return true;
    }

    public final void LJI(int i, Function1<? super Comment, Unit> function1, Function1<? super C1050070dK6, Unit> function12) {
        Object obj = this.LJFF.getItems().get(i);
        if (obj != null) {
            if (obj instanceof InterfaceC1050200dKJ) {
                function1.invoke(((InterfaceC1050200dKJ) obj).LIZIZ());
            } else {
                if (!(obj instanceof InterfaceC1050160dKF)) {
                    return;
                }
                function12.invoke(((InterfaceC1050160dKF) obj).LIZ());
            }
        }
    }
}
