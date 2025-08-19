package com.ss.android.ugc.aweme.feed.newfollow.component;

import X.C039G;
import X.C0O4K;
import X.C140P;
import X.C140Q;
import X.C140W;
import X.C19470910zo;
import X.C566360M3b;
import X.InterfaceC20137713k4;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.commercialize.utils.AwemeAdRankUtilsKt;
import com.ss.android.ugc.aweme.feed.pioneer.FollowPageState;
import com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent;
import com.ss.android.ugc.aweme.utils.IUnwatchStateMachine;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.ALambdaS314S0300000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class FollowFeedSkyLightWatchedComponent extends AbsFollowPageComponent {
    public static final /* synthetic */ Collection d;

    static {
        ArrayList arrayList = new ArrayList(1);
        d = arrayList;
        arrayList.add(new C0O4K(101, 0, FollowPageState.ON_VIEW_CREATED, false, "onViewCreated"));
    }

    @Override // com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent, X.C0O4J
    public final Collection<C0O4K<FollowPageState>> getComponentMessages() {
        return d;
    }

    @Override // com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent, X.C0O4J
    public final String key() {
        return "FollowFeedSkyLightWatchedComponent";
    }

    public final InterfaceC20137713k4 gZ0() {
        C140P c140p = (C140P) LJIIJ(C140P.class);
        if (c140p != null) {
            return c140p.gZ0();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent
    public final void LJIILL(int i, Bundle bundle, C039G c039g) {
        if (i == 101) {
            C140Q c140q = C140Q.b;
            Fragment fragment = this.b;
            Intrinsics.checkNotNull(fragment);
            c140q.LIZ(fragment, new C140W<String>() { // from class: com.ss.android.ugc.aweme.feed.newfollow.component.FollowFeedSkyLightWatchedComponent$onViewCreated$1
                @Override // X.C140W
                public final void LJJIII(String uid) {
                    Intrinsics.checkNotNullParameter(uid, "uid");
                }

                @Override // X.C140W
                public final void LJJIL(String str, Collection<C19470910zo<String>> collection) {
                    C566360M3b.LIZ(str, collection);
                }

                @Override // X.C140W
                public final void LJJJJL(IUnwatchStateMachine.WatchedScene watchedScene, String str) {
                    C566360M3b.LIZIZ(watchedScene, str);
                }

                @Override // X.C140W
                public final void LJJLIIIJLJLI(String str, Collection<C19470910zo<String>> collection) {
                    C566360M3b.LIZJ(str, collection);
                }

                @Override // X.C140W
                public final void LJJJJI(IUnwatchStateMachine.WatchedScene scene, C19470910zo<String> item) {
                    Intrinsics.checkNotNullParameter(scene, "scene");
                    Intrinsics.checkNotNullParameter(item, "item");
                    AwemeAdRankUtilsKt.runOnUIThread(new ALambdaS314S0300000_40(scene, (IUnwatchStateMachine.WatchedScene) this.a, (FollowFeedSkyLightWatchedComponent) item, (C19470910zo<String>) 2));
                }
            });
        }
    }
}
