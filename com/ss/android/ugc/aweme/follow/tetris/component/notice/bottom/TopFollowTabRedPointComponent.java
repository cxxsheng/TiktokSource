package com.ss.android.ugc.aweme.follow.tetris.component.notice.bottom;

import X.C039G;
import X.C0O4K;
import X.C1BTA;
import android.os.Bundle;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.notice.api.bean.FollowTabNoticeEvent;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;

/* loaded from: classes36.dex */
public final class TopFollowTabRedPointComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection a;

    static {
        ArrayList arrayList = new ArrayList(2);
        a = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_VIEW_CREATED, false, "onViewCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_RESUME, false, "onResume"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return a;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "TopFollowTabRedPointComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            if (C1BTA.LIZIZ.LJIJJLI("homepage_follow") == "homepage_home") {
                FollowRedPointHelper followRedPointHelper = FollowRedPointHelper.LIZ;
                FollowRedPointHelper.LIZIZ = false;
                FollowTabNoticeEvent followTabNoticeEvent = FollowRedPointHelper.LIZJ;
                if (followTabNoticeEvent != null) {
                    followRedPointHelper.onFollowTabNoticeEvent(followTabNoticeEvent);
                    FollowRedPointHelper.LIZJ = null;
                    return;
                }
                return;
            }
            return;
        }
        if (i == 102 && C1BTA.LIZIZ.LJIJJLI("homepage_follow") == "homepage_home") {
            FollowRedPointHelper followRedPointHelper2 = FollowRedPointHelper.LIZ;
            FollowRedPointHelper.LIZ();
        }
    }
}
