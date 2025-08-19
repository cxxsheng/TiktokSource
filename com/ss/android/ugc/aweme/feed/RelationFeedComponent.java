package com.ss.android.ugc.aweme.feed;

import X.C19357610hX;
import X.InterfaceC1659530tB6;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.friends.model.FriendStatusChangeEvent;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.aweme.GeneralLabelStruct;
import com.ss.ugc.aweme.LabelCandidate;
import com.ss.ugc.aweme.LabelData;
import com.ss.ugc.aweme.LabelDataMap;
import com.ss.ugc.aweme.StaticLabelInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes33.dex */
public final class RelationFeedComponent extends AbsFeedComponent {
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "RelationFeedComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        super.onDestroyView();
        EventBusWrapper.unregister(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RelationFeedComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onRefreshResult(List<? extends Aweme> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        LJJZ(list);
    }

    public final void LJJZ(List<? extends Aweme> list) {
        List<LabelCandidate> list2;
        LabelCandidate labelCandidate;
        StaticLabelInfo staticLabelInfo;
        List<LabelDataMap> list3;
        LabelDataMap labelDataMap;
        LabelData labelData;
        String recommendReason;
        for (Aweme aweme : list) {
            if (aweme.recommendMate || aweme.showAddMateBtn) {
                User author = aweme.getAuthor();
                String str = null;
                if (author == null || (recommendReason = author.getRecommendReason()) == null || recommendReason.length() == 0) {
                    User author2 = aweme.getAuthor();
                    if (author2 != null) {
                        GeneralLabelStruct generalLabelStruct = aweme.generalLabel;
                        if (generalLabelStruct != null && (list2 = generalLabelStruct.candidates) != null && (labelCandidate = (LabelCandidate) CollectionsKt___CollectionsKt.firstOrNull((List) list2)) != null && (staticLabelInfo = labelCandidate.staticLabel) != null && (list3 = staticLabelInfo.dataMap) != null && (labelDataMap = (LabelDataMap) CollectionsKt___CollectionsKt.firstOrNull((List) list3)) != null && Boolean.valueOf(Intrinsics.areEqual(labelDataMap.key, "default_data")).booleanValue() && (labelData = labelDataMap.data) != null) {
                            str = labelData.recommendReason;
                        }
                        author2.setRecommendReason(str);
                    }
                }
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onDislikeFollowMateUserEvent(C19357610hX event) {
        String uid;
        Intrinsics.checkNotNullParameter(event, "event");
        List<Aweme> listV3 = this.a.feedDataContext().v3();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listV3) {
            String authorUid = ((Aweme) obj).getAuthorUid();
            User user = event.LIZ;
            if (user != null) {
                uid = user.getUid();
            } else {
                uid = null;
            }
            if (Intrinsics.areEqual(authorUid, uid)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((Aweme) it.next()).showAddMateBtn = false;
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onFriendStatusChangeEvent(FriendStatusChangeEvent event) {
        String uid;
        User author;
        Intrinsics.checkNotNullParameter(event, "event");
        for (Aweme aweme : this.a.feedDataContext().v3()) {
            if (aweme != null && aweme.getAuthor() != null) {
                User author2 = aweme.getAuthor();
                if (author2 != null) {
                    uid = author2.getUid();
                } else {
                    uid = null;
                }
                if (TextUtils.equals(uid, event.LIZIZ()) && (author = aweme.getAuthor()) != null) {
                    author.newFriendType = event.LIZ();
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJJLIIIJJI(List<? extends Aweme> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        LJJZ(list);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        EventBusWrapper.register(this);
        return null;
    }
}
