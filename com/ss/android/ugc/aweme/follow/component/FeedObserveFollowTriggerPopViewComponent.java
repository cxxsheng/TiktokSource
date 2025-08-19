package com.ss.android.ugc.aweme.follow.component;

import X.C0LNW;
import X.C112J;
import X.C112K;
import X.C1141720fhv;
import X.InterfaceC1659530tB6;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.trigger.FeedFollowTrigger;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes19.dex */
public final class FeedObserveFollowTriggerPopViewComponent extends AbsFeedComponent {
    public final Lazy j;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FeedObserveFollowTriggerPopViewComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        EventBusWrapper.unregister(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedObserveFollowTriggerPopViewComponent(InterfaceC1659530tB6 context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 183));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onFollowStatusChanged(FollowStatus status) {
        String authorUid;
        boolean zLJIIJJI;
        Fragment fragment;
        Context context;
        Intrinsics.checkNotNullParameter(status, "status");
        if (!Intrinsics.areEqual(((C1141720fhv) this.j.getValue()).a.getValue(), Boolean.TRUE) && status.isFollowSuccess()) {
            String userId = status.getUserId();
            Aweme currentAweme = getCurrentAweme();
            if (currentAweme != null) {
                authorUid = currentAweme.getAuthorUid();
            } else {
                authorUid = null;
            }
            if (Intrinsics.areEqual(userId, authorUid) && status.getFollowStatus() != 0) {
                String eventType = getEventType();
                if (Intrinsics.areEqual(eventType, "homepage_hot")) {
                    zLJIIJJI = RelationService.INSTANCE.getRelationUtils().LJII(getCurrentAweme(), getEventType());
                } else if (!Intrinsics.areEqual(eventType, "homepage_familiar")) {
                    return;
                } else {
                    zLJIIJJI = RelationService.INSTANCE.getRelationUtils().LJIIJJI(getEventType());
                }
                if (zLJIIJJI && (fragment = getFragment()) != null && (context = getContext()) != null) {
                    FeedFollowTrigger feedFollowTrigger = FeedFollowTrigger.LIZ;
                    feedFollowTrigger.getClass();
                    PopViewManager.LJIIIIZZ(fragment, new String[]{C0LNW.LIZ(feedFollowTrigger)}, new ALambdaS835S0100000_4(this, 300));
                    PopViewManager.LJIIJJI(C112K.LIZ(C112J.LIZJ, context, fragment), feedFollowTrigger);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        EventBusWrapper.register(this);
    }
}
