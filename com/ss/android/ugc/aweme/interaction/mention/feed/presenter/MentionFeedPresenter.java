package com.ss.android.ugc.aweme.interaction.mention.feed.presenter;

import X.C1072910duw;
import X.C1072920dux;
import X.C413050G1k;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.interaction.mention.feed.bean.MentionFeedResponse;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class MentionFeedPresenter extends BaseListPresenter<C413050G1k> {
    public final IDetailFeedContext<FeedParam> a;
    public final boolean b;
    public boolean c;

    @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onSuccess() {
        List<C1072920dux> arrayList;
        List<C1072920dux> data;
        String aid;
        String aid2;
        String uid;
        String aid3;
        String uid2;
        String aid4;
        C1072910duw c1072910duw = (C1072910duw) LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this.a, 639)).getValue();
        MentionFeedResponse mentionFeedResponse = (MentionFeedResponse) this.mModel.getData();
        if (mentionFeedResponse != null && (data = mentionFeedResponse.getData()) != null) {
            for (C1072920dux c1072920dux : data) {
                if (c1072910duw != null) {
                    Map<String, Aweme> map = c1072910duw.e;
                    Aweme awemeLIZ = c1072920dux.LIZ();
                    String str = "";
                    if (awemeLIZ == null || (aid = awemeLIZ.getAid()) == null) {
                        aid = "";
                    }
                    if (!map.containsKey(aid) && c1072920dux.LIZ() != null) {
                        Map<String, Aweme> map2 = c1072910duw.e;
                        Aweme awemeLIZ2 = c1072920dux.LIZ();
                        if (awemeLIZ2 == null || (aid4 = awemeLIZ2.getAid()) == null) {
                            aid4 = "";
                        }
                        map2.put(aid4, c1072920dux.LIZ());
                    }
                    Map<Pair<String, String>, C1072920dux> map3 = c1072910duw.d;
                    Aweme awemeLIZ3 = c1072920dux.LIZ();
                    if (awemeLIZ3 == null || (aid2 = awemeLIZ3.getAid()) == null) {
                        aid2 = "";
                    }
                    User userLJFF = c1072920dux.LJFF();
                    if (userLJFF == null || (uid = userLJFF.getUid()) == null) {
                        uid = "";
                    }
                    if (!map3.containsKey(new Pair(aid2, uid))) {
                        Map<Pair<String, String>, C1072920dux> map4 = c1072910duw.d;
                        Aweme awemeLIZ4 = c1072920dux.LIZ();
                        if (awemeLIZ4 == null || (aid3 = awemeLIZ4.getAid()) == null) {
                            aid3 = "";
                        }
                        User userLJFF2 = c1072920dux.LJFF();
                        if (userLJFF2 != null && (uid2 = userLJFF2.getUid()) != null) {
                            str = uid2;
                        }
                        map4.put(new Pair<>(aid3, str), c1072920dux);
                    }
                }
            }
        }
        if (c1072910duw != null) {
            List<C1072920dux> data2 = ((MentionFeedResponse) this.mModel.getData()).getData();
            if (data2 == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) data2)) == null) {
                arrayList = new ArrayList<>();
            }
            c1072910duw.c = arrayList;
        }
        super.onSuccess();
        if (!this.c && this.b) {
            this.c = true;
            VerticalViewPager verticalViewPagerLJFF = this.a.getFeedContext().feedViewPagerContext().LJFF();
            if ((verticalViewPagerLJFF instanceof VerticalViewPager) && verticalViewPagerLJFF != null) {
                verticalViewPagerLJFF.LJJIL(((C413050G1k) this.mModel).n, false);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onFailed(Exception exc) {
        super.onFailed(exc);
    }

    public MentionFeedPresenter(IDetailFeedContext<FeedParam> detailFeedContext, boolean z) {
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
        this.a = detailFeedContext;
        this.b = z;
    }
}
