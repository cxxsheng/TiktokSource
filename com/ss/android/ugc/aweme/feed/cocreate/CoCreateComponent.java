package com.ss.android.ugc.aweme.feed.cocreate;

import X.InterfaceC1659530tB6;
import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.aweme.CoCreatorStruct;
import com.ss.ugc.aweme.CooperationInfoStruct;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes45.dex */
public final class CoCreateComponent extends AbsFeedComponent {
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "CoCreateComponent";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoCreateComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    public final void LJJZ(FollowStatus followStatus) {
        FragmentActivity fragmentActivity;
        Activity activityP = this.a.getActivityP();
        if ((activityP instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityP) != null) {
            ((CoCreateVM) ViewModelProviders.of(fragmentActivity).get(CoCreateVM.class)).Yk1(followStatus);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onFollowStateEvent(FollowStatus followState) {
        String uid;
        List<CoCreatorStruct> list;
        Intrinsics.checkNotNullParameter(followState, "followState");
        for (Aweme aweme : this.a.feedDataContext().v3()) {
            User author = aweme.getAuthor();
            if (author != null) {
                uid = author.getUid();
            } else {
                uid = null;
            }
            if (Intrinsics.areEqual(uid, followState.getUserId())) {
                User author2 = aweme.getAuthor();
                if (author2 != null) {
                    author2.setFollowStatus(followState.getFollowStatus());
                }
                LJJZ(followState);
            }
            CooperationInfoStruct cooperationInfoStruct = aweme.cooperationInfo;
            if (cooperationInfoStruct != null && (list = cooperationInfoStruct.coCreators) != null) {
                for (CoCreatorStruct coCreatorStruct : list) {
                    if (Intrinsics.areEqual(coCreatorStruct.uid, followState.getUserId())) {
                        coCreatorStruct.followStatus = followState.getFollowStatus();
                        LJJZ(followState);
                    }
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        EventBusWrapper.register(this);
    }
}
