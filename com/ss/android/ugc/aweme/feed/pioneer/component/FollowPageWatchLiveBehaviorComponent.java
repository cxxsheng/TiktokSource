package com.ss.android.ugc.aweme.feed.pioneer.component;

import X.C039G;
import X.C0O4K;
import android.os.Bundle;
import com.ss.android.ugc.aweme.feed.behavior.FollowFeedBehaviorRecorderImpl;
import com.ss.android.ugc.aweme.feed.pioneer.FollowPageState;
import com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent;
import java.util.ArrayList;
import java.util.Collection;

/* loaded from: classes36.dex */
public final class FollowPageWatchLiveBehaviorComponent extends AbsFollowPageComponent {
    public static final /* synthetic */ Collection d;

    static {
        ArrayList arrayList = new ArrayList(1);
        d = arrayList;
        arrayList.add(new C0O4K(101, 0, FollowPageState.ON_HANDLE_PAGE_RESUME, false, "onHandlePageResume"));
    }

    @Override // com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent, X.C0O4J
    public final Collection<C0O4K<FollowPageState>> getComponentMessages() {
        return d;
    }

    @Override // com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent, X.C0O4J
    public final String key() {
        return "FollowPageWatchLiveBehaviorComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent
    public final void LJIILL(int i, Bundle bundle, C039G c039g) {
        if (i == 101) {
            FollowFeedBehaviorRecorderImpl.a.LJI("enter_homepage_follow");
        }
    }
}
