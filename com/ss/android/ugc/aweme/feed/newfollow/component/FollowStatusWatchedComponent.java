package com.ss.android.ugc.aweme.feed.newfollow.component;

import X.C039G;
import X.C0O4K;
import X.C140P;
import X.C20234613zh;
import X.C2127808Fd;
import X.InterfaceC20137713k4;
import android.os.Bundle;
import com.ss.android.ugc.aweme.feed.listener.DeleteParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.pioneer.FollowPageState;
import com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent;
import com.ss.android.ugc.aweme.feed.pioneer.impl.FollowFeedDataContextImpl;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes36.dex */
public final class FollowStatusWatchedComponent extends AbsFollowPageComponent {
    public static final /* synthetic */ Collection d;

    static {
        ArrayList arrayList = new ArrayList(2);
        d = arrayList;
        arrayList.add(new C0O4K(101, 0, FollowPageState.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(102, 0, FollowPageState.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent, X.C0O4J
    public final Collection<C0O4K<FollowPageState>> getComponentMessages() {
        return d;
    }

    @Override // com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent, X.C0O4J
    public final String key() {
        return "FollowStatusWatchedComponent";
    }

    public final InterfaceC20137713k4 gZ0() {
        C140P c140p = (C140P) LJIIJ(C140P.class);
        if (c140p != null) {
            return c140p.gZ0();
        }
        return null;
    }

    @Subscribe
    public final void onFollowStatus(FollowStatus followStatus) {
        int currentPosition;
        String aid;
        FollowFeedDataContextImpl dataContext;
        C20234613zh feedContext;
        IFeedDataContext iFeedDataContextFeedDataContext;
        Aweme currentItem;
        C20234613zh feedContext2;
        IFeedDataContext iFeedDataContextFeedDataContext2;
        Intrinsics.checkNotNullParameter(followStatus, "followStatus");
        if (followStatus.getFollowStatus() == 0 && followStatus.isFollowSuccess()) {
            C2127808Fd c2127808Fd = new C2127808Fd();
            c2127808Fd.LIZ.LIZ = 2;
            c2127808Fd.LIZJ(followStatus.getUserId());
            InterfaceC20137713k4 interfaceC20137713k4GZ0 = gZ0();
            if (interfaceC20137713k4GZ0 != null && (feedContext2 = interfaceC20137713k4GZ0.getFeedContext()) != null && (iFeedDataContextFeedDataContext2 = feedContext2.feedDataContext()) != null) {
                currentPosition = iFeedDataContextFeedDataContext2.getCurrentPosition();
            } else {
                currentPosition = 0;
            }
            c2127808Fd.LIZ.LIZJ = currentPosition;
            InterfaceC20137713k4 interfaceC20137713k4GZ02 = gZ0();
            if (interfaceC20137713k4GZ02 != null && (feedContext = interfaceC20137713k4GZ02.getFeedContext()) != null && (iFeedDataContextFeedDataContext = feedContext.feedDataContext()) != null && (currentItem = iFeedDataContextFeedDataContext.getCurrentItem()) != null) {
                aid = currentItem.getAid();
            } else {
                aid = null;
            }
            DeleteParams deleteParams = c2127808Fd.LIZ;
            deleteParams.LIZLLL = aid;
            deleteParams.LIZIZ = 4;
            DeleteParams deleteParamsLIZ = c2127808Fd.LIZ();
            InterfaceC20137713k4 interfaceC20137713k4GZ03 = gZ0();
            if (interfaceC20137713k4GZ03 != null && (dataContext = interfaceC20137713k4GZ03.getDataContext()) != null) {
                Intrinsics.checkNotNull(deleteParamsLIZ);
                dataContext.LIZ(deleteParamsLIZ);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent
    public final void LJIILL(int i, Bundle bundle, C039G c039g) {
        if (i == 101) {
            EventBusWrapper.register(this);
        } else if (i == 102) {
            EventBusWrapper.unregister(this);
        }
    }
}
