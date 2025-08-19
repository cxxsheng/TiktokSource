package com.ss.android.ugc.aweme.feed.pioneer.component;

import X.C039G;
import X.C0O4K;
import X.C0UOT;
import X.C20206313v8;
import X.InterfaceC927910a94;
import android.os.Bundle;
import com.ss.android.ugc.aweme.feed.pioneer.FollowPageState;
import com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class FollowFeedPendantComponent extends AbsFollowPageComponent {
    public static final /* synthetic */ Collection d;

    static {
        ArrayList arrayList = new ArrayList(1);
        d = arrayList;
        arrayList.add(new C0O4K(101, 0, FollowPageState.USER_VISIBLE_HINT, false, "onUserVisibleHintChanged"));
    }

    @Override // com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent, X.C0O4J
    public final Collection<C0O4K<FollowPageState>> getComponentMessages() {
        return d;
    }

    @Override // com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent, X.C0O4J
    public final String key() {
        return "FollowFeedPendantComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent
    public final void LJIILL(int i, Bundle bundle, C039G c039g) {
        InterfaceC927910a94 interfaceC927910a94;
        if (i == 101 && (c039g instanceof C20206313v8)) {
            if (Intrinsics.areEqual(((C20206313v8) c039g).LIZ, Boolean.TRUE) && (interfaceC927910a94 = (InterfaceC927910a94) LJIIJ(InterfaceC927910a94.class)) != null && interfaceC927910a94.isSkylightShowing()) {
                EventBusWrapper.post(new C0UOT(true));
            } else {
                EventBusWrapper.post(new C0UOT(false));
            }
        }
    }
}
