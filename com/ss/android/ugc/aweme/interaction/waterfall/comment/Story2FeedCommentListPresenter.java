package com.ss.android.ugc.aweme.interaction.waterfall.comment;

import X.AbstractC1078480e3v;
import X.C1051100dLl;
import X.C1059750dZi;
import X.C1062630deM;
import X.C1078470e3u;
import X.C1BFL;
import X.C20224513y4;
import X.C933603e7;
import X.InterfaceC2206251BGi;
import X.InterfaceC2206261BGj;
import X.InterfaceC2206281BGl;
import X.InterfaceC986203mb;
import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.sight.SightBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.NullableExtensionsKt;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.familiar.service.FamiliarStoryFlowService;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.bean.InteractiveInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.interaction.waterfall.comment.Story2CommentListAdapter;
import com.ss.android.ugc.aweme.interaction.waterfall.comment.Story2FeedCommentListPresenter;
import com.ss.android.ugc.aweme.interaction.waterfall.vm.Story2CommentPostViewModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes18.dex */
public final class Story2FeedCommentListPresenter extends AbstractC1078480e3v {
    public List<Comment> n = new ArrayList();
    public Story2CommentPostViewModel o;
    public C1062630deM p;
    public RecyclerView q;
    public Story2CommentListAdapter r;
    public final Story2FeedCommentListPresenter$disableScrollLayoutManager$1 s;

    @Override // X.AbstractC1078480e3v
    public final boolean W() {
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.ss.android.ugc.aweme.interaction.waterfall.comment.Story2FeedCommentListPresenter$disableScrollLayoutManager$1] */
    public Story2FeedCommentListPresenter() {
        final Context context = this.d;
        this.s = new LinearLayoutManager(context) { // from class: com.ss.android.ugc.aweme.interaction.waterfall.comment.Story2FeedCommentListPresenter$disableScrollLayoutManager$1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final boolean canScrollVertically() {
                return false;
            }
        };
    }

    @Override // X.AbstractC1078480e3v
    public final void T(C1078470e3u c1078470e3u) {
        List<Comment> arrayList;
        FamiliarFeed familiarFeed;
        InteractiveInfo interactiveInfoLJJLIIIJLJLI;
        super.T(c1078470e3u);
        if (c1078470e3u == null || (familiarFeed = c1078470e3u.b) == null || (interactiveInfoLJJLIIIJLJLI = familiarFeed.LJJLIIIJLJLI()) == null || (arrayList = interactiveInfoLJJLIIIJLJLI.getCommentList()) == null) {
            arrayList = new ArrayList<>();
        }
        this.n = arrayList;
        Story2CommentListAdapter story2CommentListAdapter = this.r;
        if (story2CommentListAdapter != null) {
            story2CommentListAdapter.LLLLL(arrayList, false);
        }
    }

    public final void X(Comment comment) {
        List<Comment> list = this.n;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((Comment) it.next()).getFakeId(), comment.getFakeId())) {
                    return;
                }
            }
        }
        this.n.add(comment);
        Story2CommentListAdapter story2CommentListAdapter = this.r;
        if (story2CommentListAdapter != null) {
            story2CommentListAdapter.LLLLL(this.n, false);
        }
    }

    public final void Y(Comment comment) {
        Iterator<Comment> it = this.n.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next().getFakeId(), comment.getFakeId())) {
                if (i >= 0) {
                    this.n.set(i, comment);
                    Story2CommentListAdapter story2CommentListAdapter = this.r;
                    if (story2CommentListAdapter != null) {
                        story2CommentListAdapter.LLLLL(this.n, false);
                        return;
                    }
                    return;
                }
                return;
            }
            i++;
        }
    }

    @Override // X.AbstractC1078480e3v
    public final void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.wmx);
        this.q = recyclerView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(this.s);
        }
        RecyclerView recyclerView2 = this.q;
        if (recyclerView2 != null) {
            recyclerView2.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.0deP
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                    Integer numValueOf;
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    int childAdapterPosition = parent.getChildAdapterPosition(view);
                    Story2CommentListAdapter story2CommentListAdapter = this.a.r;
                    if (story2CommentListAdapter != null) {
                        numValueOf = Integer.valueOf(story2CommentListAdapter.getItemCount());
                    } else {
                        numValueOf = null;
                    }
                    if (childAdapterPosition == NullableExtensionsKt.atLeastZeroInt(numValueOf) - 1) {
                        outRect.bottom = 0;
                    } else {
                        outRect.bottom = C689430QuI.LIZ(4);
                    }
                }
            });
        }
        final ALambdaS885S0100000_1 aLambdaS885S0100000_1 = new ALambdaS885S0100000_1(this, 194);
        SightBuilder sightBuilder = new SightBuilder();
        sightBuilder.repeatId(new InterfaceC2206281BGl() { // from class: X.0deK
            @Override // X.InterfaceC2206281BGl
            public final Object provide() {
                Aweme aweme = this.LIZ.g.c;
                if (aweme != null) {
                    return aweme.getAid();
                }
                return null;
            }
        });
        sightBuilder.minVisiblePercent(0.999f);
        sightBuilder.canDetect(new C1BFL() { // from class: X.1BDm
            @Override // X.C1BFL
            public final C1BE4 LIZ(View ancestor) {
                Intrinsics.checkNotNullParameter(ancestor, "ancestor");
                if (ancestor instanceof RecyclerView) {
                    return new C1BE4(true, false, 6);
                }
                return new C1BE4(false, false, 6);
            }
        });
        sightBuilder.sightLog(new InterfaceC2206251BGi() { // from class: X.03e6
            @Override // X.InterfaceC2206251BGi
            public final void log(String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                Function1<String, Unit> function1 = aLambdaS885S0100000_1;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.g.LIZ());
                sb.append(", ");
                sb.append(it);
                function1.invoke(StringBuilderCache.release(sb));
            }
        });
        sightBuilder.build(rootView).LIZIZ(new InterfaceC2206261BGj() { // from class: X.0deI
            @Override // X.InterfaceC2206261BGj
            public final void LIZ(boolean z) {
                String aid;
                Story2FeedCommentListPresenter story2FeedCommentListPresenter;
                Aweme aweme;
                StringBuilder sb = StringBuilderCache.get();
                sb.append('[');
                Aweme aweme2 = this.LIZ.j;
                if (aweme2 != null) {
                    aid = aweme2.getAid();
                } else {
                    aid = null;
                }
                sb.append(aid);
                sb.append("] sight change visible = ");
                sb.append(z);
                StringBuilderCache.release(sb);
                if (z && (aweme = (story2FeedCommentListPresenter = this.LIZ).j) != null && aweme.friendInteraction == 2) {
                    C03CV.LIZIZ.LIZ(aweme, Integer.valueOf(story2FeedCommentListPresenter.n.size()), story2FeedCommentListPresenter.g.f, "comment_list", "show");
                }
            }
        });
    }

    @Override // X.AbstractC1078480e3v
    public final void observeVM(Fragment fragment) {
        LiveData<Integer> liveDataZb;
        MutableLiveData<C1059750dZi> mutableLiveData;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.o = (Story2CommentPostViewModel) ViewModelProviders.of(fragment).get(Story2CommentPostViewModel.class);
        this.p = (C1062630deM) ViewModelProviders.of(fragment).get(C1062630deM.class);
        Story2CommentListAdapter story2CommentListAdapter = new Story2CommentListAdapter(this.g, this.p);
        RecyclerView recyclerView = this.q;
        if (recyclerView != null) {
            recyclerView.setAdapter(story2CommentListAdapter);
        }
        this.r = story2CommentListAdapter;
        story2CommentListAdapter.LLLLL(this.n, true);
        Story2CommentPostViewModel story2CommentPostViewModel = this.o;
        if (story2CommentPostViewModel != null) {
            story2CommentPostViewModel.e = new ALambdaS855S0100000_24(this, 654);
        }
        Story2CommentPostViewModel story2CommentPostViewModel2 = this.o;
        if (story2CommentPostViewModel2 != null && (mutableLiveData = story2CommentPostViewModel2.a) != null) {
            mutableLiveData.observe(fragment, new C933603e7(new ALambdaS908S0100000_24(this, 546)));
        }
        InterfaceC986203mb interfaceC986203mb = this.l;
        if (interfaceC986203mb != null && (liveDataZb = interfaceC986203mb.zb()) != null) {
            liveDataZb.observe(fragment, new C933603e7(new ALambdaS908S0100000_24(this, 545)));
        }
    }

    @Subscribe
    public final void onCommentEvent(C1051100dLl event) {
        String aid;
        Comment comment;
        Object obj;
        Comment comment2;
        Intrinsics.checkNotNullParameter(event, "event");
        Object obj2 = event.LIZIZ;
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Array<*>");
        Object[] objArr = (Object[]) obj2;
        if (objArr.length != 2) {
            return;
        }
        Object obj3 = objArr[0];
        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.String");
        String str = (String) obj3;
        Aweme aweme = this.j;
        Object obj4 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (!TextUtils.equals(str, aid)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCommentEvent ");
        sb.append(event.LIZ);
        sb.append(' ');
        sb.append(str);
        ALog.d("Story2FeedCommentListPresenter", StringBuilderCache.release(sb));
        int i = event.LIZ;
        if (i != 3) {
            if (i == 4) {
                Object obj5 = objArr[1];
                if (obj5 instanceof String) {
                    obj = obj5;
                } else {
                    obj = null;
                }
                if (obj5 instanceof Comment) {
                    comment2 = (Comment) obj5;
                } else {
                    comment2 = null;
                }
                Iterator<T> it = this.n.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (Intrinsics.areEqual(((Comment) next).getCid(), obj)) {
                        obj4 = next;
                        break;
                    }
                }
                Comment comment3 = (Comment) obj4;
                if (comment3 == null) {
                    if (comment2 == null) {
                        return;
                    }
                } else {
                    comment2 = comment3;
                }
                if (this.n.indexOf(comment2) >= 0) {
                    this.n.remove(comment2);
                    Story2CommentListAdapter story2CommentListAdapter = this.r;
                    if (story2CommentListAdapter != null) {
                        story2CommentListAdapter.LLLLL(this.n, false);
                    }
                }
                Z(comment2, false);
                return;
            }
            return;
        }
        Object obj6 = objArr[1];
        if ((obj6 instanceof Comment) && (comment = (Comment) obj6) != null) {
            Story2CommentPostViewModel story2CommentPostViewModel = this.o;
            if (story2CommentPostViewModel != null) {
                Map<String, C1059750dZi> map = story2CommentPostViewModel.b;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
                    if (Intrinsics.areEqual(((C1059750dZi) entry.getValue()).LIZ.getCid(), comment.getCid())) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                if (!linkedHashMap.isEmpty()) {
                    return;
                }
            }
            X(comment);
            Z(comment, true);
        }
    }

    public final void Z(Comment comment, boolean z) {
        InteractiveInfo interactiveInfoLJJLIIIJLJLI;
        Aweme aweme;
        String aid;
        FamiliarFeed familiarFeed = this.g.b;
        if (familiarFeed != null && (interactiveInfoLJJLIIIJLJLI = familiarFeed.LJJLIIIJLJLI()) != null) {
            List<Comment> commentList = interactiveInfoLJJLIIIJLJLI.getCommentList();
            if (commentList == null) {
                commentList = new ArrayList<>();
            }
            String aid2 = null;
            if (z) {
                C20224513y4.LIZ(comment, commentList);
            } else {
                Iterator<T> it = commentList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (Intrinsics.areEqual(((Comment) next).getCid(), comment.getCid())) {
                        if (next != null) {
                            commentList.remove(next);
                        }
                    }
                }
            }
            InteractiveInfo interactiveInfo = new InteractiveInfo(interactiveInfoLJJLIIIJLJLI.getDiggList(), commentList, interactiveInfoLJJLIIIJLJLI.getCommentHasMore(), interactiveInfoLJJLIIIJLJLI.getCommentCursor());
            FamiliarFeed familiarFeed2 = this.g.b;
            if (familiarFeed2 != null) {
                familiarFeed2.LJJLL(interactiveInfo);
            }
            FamiliarStoryFlowService familiarStoryFlowService = FamiliarStoryFlowService.INSTANCE;
            Aweme aweme2 = this.j;
            if (aweme2 != null) {
                aid2 = aweme2.getAid();
            }
            familiarStoryFlowService.putInteractiveInfoInDisk(aid2, interactiveInfo);
            Story2CommentPostViewModel story2CommentPostViewModel = this.o;
            if (story2CommentPostViewModel != null && (aweme = this.j) != null && (aid = aweme.getAid()) != null) {
                story2CommentPostViewModel.c.postValue(aid);
            }
        }
    }
}
