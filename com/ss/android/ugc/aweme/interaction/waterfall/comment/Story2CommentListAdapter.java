package com.ss.android.ugc.aweme.interaction.waterfall.comment;

import X.C03CW;
import X.C1062570deG;
import X.C1062630deM;
import X.C1078470e3u;
import X.C1BFL;
import X.C556160Lkp;
import X.InterfaceC1059790dZm;
import X.InterfaceC2206251BGi;
import X.InterfaceC2206261BGj;
import X.InterfaceC2206281BGl;
import X.InterfaceC972203kL;
import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.drawable.DoubleColorBallAnimationView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.sight.SightBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentRequstModel;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.bean.InteractiveInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.utils.ThreadUtilsKt;
import com.ss.android.ugc.aweme.interaction.waterfall.comment.Story2CommentListViewHolder;
import com.ss.android.ugc.aweme.interaction.waterfall.comment.span.Story2CommentTextView;
import com.ss.android.ugc.aweme.interaction.waterfall.vm.Story2CommentPostViewModel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class Story2CommentListAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> implements InterfaceC1059790dZm {
    public static final /* synthetic */ int e = 0;
    public final C1078470e3u a;
    public final C1062630deM b;
    public List<Comment> c = new ArrayList();
    public final HashMap<String, Long> d = new HashMap<>();

    @Override // X.InterfaceC1059790dZm
    public final C1078470e3u LJJJJLL() {
        return this.a;
    }

    @Override // X.InterfaceC1059790dZm
    public final List<Comment> LLJJIII() {
        return this.c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        if (LLLLIL()) {
            return this.c.size() + 1;
        }
        return this.c.size();
    }

    public final boolean LLLLIL() {
        Aweme aweme;
        C1062630deM c1062630deM;
        FamiliarFeed familiarFeed;
        InteractiveInfo interactiveInfoLJJLIIIJLJLI;
        C1078470e3u c1078470e3u = this.a;
        if (c1078470e3u != null && (aweme = c1078470e3u.c) != null && aweme.friendInteraction == 2 && (c1062630deM = this.b) != null && Intrinsics.areEqual(c1062630deM.a, Boolean.TRUE) && (familiarFeed = this.a.b) != null && (interactiveInfoLJJLIIIJLJLI = familiarFeed.LJJLIIIJLJLI()) != null && Intrinsics.areEqual(interactiveInfoLJJLIIIJLJLI.getCommentHasMore(), Boolean.TRUE)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1059790dZm
    public final void LJJJ() {
        String str;
        long jLongValue;
        FamiliarFeed familiarFeed;
        InteractiveInfo interactiveInfoLJJLIIIJLJLI;
        Long commentCursor;
        Long l;
        CommentService.LIZ.getClass();
        CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
        C1078470e3u c1078470e3u = this.a;
        Aweme aweme = null;
        if (c1078470e3u != null) {
            aweme = c1078470e3u.c;
            str = c1078470e3u.f;
        } else {
            str = null;
        }
        C1062630deM c1062630deM = this.b;
        if (c1062630deM != null && (l = c1062630deM.b) != null) {
            jLongValue = l.longValue();
        } else if (c1078470e3u != null && (familiarFeed = c1078470e3u.b) != null && (interactiveInfoLJJLIIIJLJLI = familiarFeed.LJJLIIIJLJLI()) != null && (commentCursor = interactiveInfoLJJLIIIJLJLI.getCommentCursor()) != null) {
            jLongValue = commentCursor.longValue();
        } else {
            jLongValue = 50;
        }
        commentServiceLLLL.LJJLIIIJL(new CommentRequstModel(aweme, str, jLongValue, 1, 8), new Function4<Boolean, List<? extends Comment>, Boolean, Long, Unit>() { // from class: com.ss.android.ugc.aweme.interaction.waterfall.comment.Story2CommentListAdapter$tryToGetAllComments$1
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, List<? extends Comment> list, Boolean bool2, Long l2) {
                final boolean zBooleanValue = bool.booleanValue();
                final List<? extends Comment> list2 = list;
                final boolean zBooleanValue2 = bool2.booleanValue();
                final Long l3 = l2;
                final Story2CommentListAdapter story2CommentListAdapter = this.this$0;
                ThreadUtilsKt.runOnMainThread(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.interaction.waterfall.comment.Story2CommentListAdapter$tryToGetAllComments$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        InterfaceC972203kL interfaceC972203kL;
                        Activity activity;
                        List<Comment> list3;
                        if (zBooleanValue && (list3 = list2) != null && !list3.isEmpty()) {
                            CollectionsKt__MutableCollectionsKt.removeAll((List) story2CommentListAdapter.c, (Function1) new ALambdaS885S0100000_1(list2, (List<Long>) 193));
                            story2CommentListAdapter.c.addAll(list2);
                            story2CommentListAdapter.notifyDataSetChanged();
                            C1062630deM c1062630deM2 = story2CommentListAdapter.b;
                            if (c1062630deM2 != null) {
                                c1062630deM2.a = Boolean.valueOf(zBooleanValue2);
                            }
                            Story2CommentListAdapter story2CommentListAdapter2 = story2CommentListAdapter;
                            C1062630deM c1062630deM3 = story2CommentListAdapter2.b;
                            if (c1062630deM3 != null) {
                                c1062630deM3.b = l3;
                            }
                            story2CommentListAdapter2.LLLLJI("loadmore", true);
                        } else {
                            C1078470e3u c1078470e3u2 = story2CommentListAdapter.a;
                            if (c1078470e3u2 != null && (interfaceC972203kL = c1078470e3u2.i) != null && (activity = interfaceC972203kL.getActivity()) != null) {
                                DuxToast.showText(activity, "加载失败");
                            }
                            Story2CommentListAdapter story2CommentListAdapter3 = story2CommentListAdapter;
                            story2CommentListAdapter3.notifyItemChanged(story2CommentListAdapter3.getItemCount() - 1);
                            story2CommentListAdapter.LLLLJI("loadmore", false);
                        }
                        return Unit.INSTANCE;
                    }
                });
                return Unit.INSTANCE;
            }
        });
    }

    @Override // X.InterfaceC1059790dZm
    public final long LLIZLLLIL(String cid) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        Long l = this.d.get(cid);
        if (l != null) {
            return System.currentTimeMillis() - l.longValue();
        }
        return 0L;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (LLLLIL() && i == getItemCount() - 1) {
            return 1;
        }
        return 0;
    }

    public Story2CommentListAdapter(C1078470e3u c1078470e3u, C1062630deM c1062630deM) {
        this.a = c1078470e3u;
        this.b = c1062630deM;
    }

    @Override // X.InterfaceC1059790dZm
    public final void LJZ(String str, boolean z) {
        if (str == null) {
            return;
        }
        if (z) {
            this.d.put(str, Long.valueOf(System.currentTimeMillis()));
        } else {
            this.d.remove(str);
        }
    }

    public final void LLLLL(List<Comment> list, boolean z) {
        String aid;
        Aweme aweme;
        if (list == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setCommentList aid = ");
        C1078470e3u c1078470e3u = this.a;
        if (c1078470e3u != null && (aweme = c1078470e3u.c) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(" list = ");
        sb.append(list.size());
        StringBuilderCache.release(sb);
        this.c = list;
        notifyDataSetChanged();
        if (z) {
            LLLLJI("refresh", true);
        }
    }

    public final void LLLLJI(String str, boolean z) {
        Aweme aweme;
        String str2;
        String authorUid;
        String str3;
        C1078470e3u c1078470e3u = this.a;
        String aid = null;
        if (c1078470e3u != null) {
            aweme = c1078470e3u.c;
            str2 = c1078470e3u.f;
        } else {
            aweme = null;
            str2 = null;
        }
        List listListOf = CollectionsKt__CollectionsJVMKt.listOf(new C03CW(aweme, str2));
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (str2 == null) {
            str2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        eventMapBuilderNewBuilder.appendParamIfNotNull("author_id", authorUid);
        if (aweme != null) {
            aid = aweme.getAid();
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        eventMapBuilderNewBuilder.appendParam("type", str);
        if (z) {
            str3 = "success";
        } else {
            str3 = "fail";
        }
        eventMapBuilderNewBuilder.appendParam("result", str3);
        eventMapBuilderNewBuilder.appendParam("duration_total", -1L);
        TrackerAttributionWrapper.LJFF("comment_list_sli", eventMapBuilderNewBuilder.builder(), listListOf, "com.ss.android.ugc.aweme.interaction.waterfall.comment.Story2CommentListAdapter", "com.ss.android.ugc.aweme.interaction.waterfall.comment.Story2CommentListAdapter", "sendShowCommentListSliMob", "(Ljava/lang/String;Z)V");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == 1) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1055, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return new C1062570deG(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this);
        }
        View itemView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1056, parent, false);
        Intrinsics.checkNotNull(itemView);
        final Story2CommentListViewHolder story2CommentListViewHolder = new Story2CommentListViewHolder(itemView, this);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        final ALambdaS908S0100000_24 aLambdaS908S0100000_24 = new ALambdaS908S0100000_24(story2CommentListViewHolder, 543);
        SightBuilder sightBuilder = new SightBuilder();
        sightBuilder.repeatId(new InterfaceC2206281BGl() { // from class: X.0deL
            @Override // X.InterfaceC2206281BGl
            public final Object provide() {
                Comment comment = story2CommentListViewHolder.d;
                if (comment != null) {
                    return comment.getCid();
                }
                return null;
            }
        });
        sightBuilder.minVisiblePercent(0.999f);
        sightBuilder.canDetect(new C1BFL() { // from class: X.1BDl
            @Override // X.C1BFL
            public final C1BE4 LIZ(View ancestor) {
                Intrinsics.checkNotNullParameter(ancestor, "ancestor");
                if (ancestor instanceof RecyclerView) {
                    return new C1BE4(true, false, 6);
                }
                return new C1BE4(false, false, 6);
            }
        });
        sightBuilder.sightLog(new InterfaceC2206251BGi() { // from class: X.0deJ
            @Override // X.InterfaceC2206251BGi
            public final void log(String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                Function1<String, Unit> function1 = aLambdaS908S0100000_24;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(story2CommentListViewHolder.getAdapterPosition());
                sb.append(", ");
                sb.append(it);
                function1.invoke(StringBuilderCache.release(sb));
            }
        });
        sightBuilder.build(itemView).LIZIZ(new InterfaceC2206261BGj() { // from class: X.0dZl
            @Override // X.InterfaceC2206261BGj
            public final void LIZ(boolean z) {
                Comment comment;
                String cid;
                String str;
                String authorUid;
                String aid;
                String sortTags;
                Aweme aweme;
                String str2;
                Aweme aweme2;
                Aweme aweme3;
                aLambdaS908S0100000_24.invoke("addSightChangeListener " + z);
                String cid2 = null;
                if (!z && (comment = story2CommentListViewHolder.d) != null && (cid = comment.getCid()) != null) {
                    Story2CommentListViewHolder story2CommentListViewHolder2 = story2CommentListViewHolder;
                    long jLLIZLLLIL = story2CommentListViewHolder2.a.LLIZLLLIL(cid);
                    if (jLLIZLLLIL > 0) {
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("duration", jLLIZLLLIL);
                        C1078470e3u c1078470e3uLJJJJLL = story2CommentListViewHolder2.a.LJJJJLL();
                        if (c1078470e3uLJJJJLL != null) {
                            str = c1078470e3uLJJJJLL.g;
                        } else {
                            str = null;
                        }
                        eventMapBuilderNewBuilder.appendParam("enter_from", str);
                        C1078470e3u c1078470e3uLJJJJLL2 = story2CommentListViewHolder2.a.LJJJJLL();
                        if (c1078470e3uLJJJJLL2 != null && (aweme3 = c1078470e3uLJJJJLL2.c) != null) {
                            authorUid = aweme3.getAuthorUid();
                        } else {
                            authorUid = null;
                        }
                        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
                        C1078470e3u c1078470e3uLJJJJLL3 = story2CommentListViewHolder2.a.LJJJJLL();
                        if (c1078470e3uLJJJJLL3 != null && (aweme2 = c1078470e3uLJJJJLL3.c) != null) {
                            aid = aweme2.getAid();
                        } else {
                            aid = null;
                        }
                        eventMapBuilderNewBuilder.appendParam("group_id", aid);
                        Comment comment2 = story2CommentListViewHolder2.d;
                        if (comment2 != null) {
                            sortTags = comment2.getSortTags();
                        } else {
                            sortTags = null;
                        }
                        eventMapBuilderNewBuilder.appendParam("sort_tags", sortTags);
                        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                        C1078470e3u c1078470e3uLJJJJLL4 = story2CommentListViewHolder2.a.LJJJJLL();
                        if (c1078470e3uLJJJJLL4 != null) {
                            aweme = c1078470e3uLJJJJLL4.c;
                        } else {
                            aweme = null;
                        }
                        C1078470e3u c1078470e3uLJJJJLL5 = story2CommentListViewHolder2.a.LJJJJLL();
                        if (c1078470e3uLJJJJLL5 != null) {
                            str2 = c1078470e3uLJJJJLL5.g;
                        } else {
                            str2 = null;
                        }
                        TrackerAttributionWrapper.LJFF("comment_duration", mapBuilder, CollectionsKt__CollectionsJVMKt.listOf(new C03CW(aweme, str2)), "com.ss.android.ugc.aweme.interaction.waterfall.comment.Story2CommentListViewHolder", "com.ss.android.ugc.aweme.interaction.waterfall.comment.Story2CommentListViewHolder$initSightManager$1", "onSightChanged", "(Z)V");
                    }
                }
                Story2CommentListViewHolder story2CommentListViewHolder3 = story2CommentListViewHolder;
                InterfaceC1059790dZm interfaceC1059790dZm = story2CommentListViewHolder3.a;
                Comment comment3 = story2CommentListViewHolder3.d;
                if (comment3 != null) {
                    cid2 = comment3.getCid();
                }
                interfaceC1059790dZm.LJZ(cid2, z);
            }
        });
        return story2CommentListViewHolder;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        String cid;
        boolean z;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof Story2CommentListViewHolder) {
            Story2CommentListViewHolder story2CommentListViewHolder = (Story2CommentListViewHolder) holder;
            Comment comment = this.c.get(i);
            story2CommentListViewHolder.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("bindComment ");
            String text = null;
            if (comment != null) {
                cid = comment.getCid();
            } else {
                cid = null;
            }
            sb.append(cid);
            sb.append(", ");
            if (comment != null) {
                text = comment.getText();
            }
            sb.append(text);
            ALog.d("Story2CommentListViewHolder", StringBuilderCache.release(sb));
            if (comment == null) {
                Story2CommentTextView story2CommentTextView = story2CommentListViewHolder.b;
                if (story2CommentTextView != null) {
                    story2CommentTextView.setVisibility(8);
                    return;
                }
                return;
            }
            story2CommentListViewHolder.d = comment;
            Story2CommentTextView story2CommentTextView2 = story2CommentListViewHolder.b;
            if (story2CommentTextView2 != null) {
                story2CommentTextView2.LJIL(comment, story2CommentListViewHolder.a);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("bindCommentStatus: isPostFailed? ");
            Story2CommentPostViewModel story2CommentPostViewModelH2 = story2CommentListViewHolder.h2();
            if (story2CommentPostViewModelH2 != null && story2CommentPostViewModelH2.Zk1(comment)) {
                z = true;
            } else {
                z = false;
            }
            sb2.append(z);
            ALog.d("Story2CommentListViewHolder", StringBuilderCache.release(sb2));
            Story2CommentPostViewModel story2CommentPostViewModelH22 = story2CommentListViewHolder.h2();
            if (story2CommentPostViewModelH22 != null && story2CommentPostViewModelH22.Zk1(comment)) {
                DuxTextView duxTextView = story2CommentListViewHolder.c;
                if (duxTextView != null) {
                    duxTextView.setVisibility(0);
                }
            } else {
                DuxTextView duxTextView2 = story2CommentListViewHolder.c;
                if (duxTextView2 != null) {
                    duxTextView2.setVisibility(8);
                }
            }
            C556160Lkp.LIZ.LJIIIZ(story2CommentListViewHolder.e);
            return;
        }
        if (!(holder instanceof C1062570deG)) {
            return;
        }
        C1062570deG c1062570deG = (C1062570deG) holder;
        c1062570deG.getClass();
        ALog.d("Story2CommentCountViewHolder", "bind init state");
        DuxTextView duxTextView3 = c1062570deG.b;
        if (duxTextView3 != null) {
            duxTextView3.setVisibility(0);
        }
        DoubleColorBallAnimationView doubleColorBallAnimationView = c1062570deG.c;
        if (doubleColorBallAnimationView == null) {
            return;
        }
        doubleColorBallAnimationView.setVisibility(8);
    }
}
