package com.ss.android.ugc.aweme.feed.pioneer.component;

import X.C039G;
import X.C0O4K;
import android.os.Bundle;
import com.ss.android.ugc.aweme.feed.pioneer.FollowPageState;
import com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent;
import com.ss.android.ugc.awemepushlib.interaction.PushService;
import java.util.ArrayList;
import java.util.Collection;

/* loaded from: classes19.dex */
public final class FollowPageEnterOutComponent extends AbsFollowPageComponent {
    public static final /* synthetic */ Collection e;
    public boolean d;

    static {
        ArrayList arrayList = new ArrayList(4);
        e = arrayList;
        arrayList.add(new C0O4K(101, 0, FollowPageState.ON_HANDLE_PAGE_STOP, false, "handlePageStop"));
        arrayList.add(new C0O4K(102, 0, FollowPageState.ON_PAUSE, false, "handlePause"));
        arrayList.add(new C0O4K(103, 0, FollowPageState.ON_HANDLE_PAGE_RESUME, false, "handlePageResume"));
        arrayList.add(new C0O4K(104, 0, FollowPageState.ON_RESUME, false, "handleResume"));
    }

    @Override // com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent, X.C0O4J
    public final Collection<C0O4K<FollowPageState>> getComponentMessages() {
        return e;
    }

    @Override // com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent, X.C0O4J
    public final String key() {
        return "FollowPageEnterOutComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent
    public final void LJIILL(int i, Bundle bundle, C039G c039g) {
        if (i == 101) {
            this.d = false;
            PushService.createIPushApibyMonsterPlugin(false).enterHomePageTab(false);
            return;
        }
        if (i == 102) {
            PushService.createIPushApibyMonsterPlugin(false).enterHomePageTab(false);
            return;
        }
        if (i == 103) {
            this.d = true;
            PushService.createIPushApibyMonsterPlugin(false).enterHomePageTab(true);
        } else if (i == 104 && this.d) {
            PushService.createIPushApibyMonsterPlugin(false).enterHomePageTab(true);
        }
    }
}
