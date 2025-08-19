package com.ss.android.ugc.aweme.ml.video.channel.newarch.component.jingxuan;

import X.C1B63;
import X.C1B7R;
import X.C1B8J;
import X.C2202951B3q;
import android.os.Bundle;
import android.view.View;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes42.dex */
public final class NewUserSkeletonOptComponent extends C1B8J {
    public final LinkedList<Aweme> b = new LinkedList<>();

    @Subscribe
    public final void addMoreSkeleton(C2202951B3q event) {
        Intrinsics.checkNotNullParameter(event, "event");
        String[] strArr = {"11", "22", "33", "44", "55", "66", "77", "88"};
        int i = 0;
        C1B7R[] c1b7rArr = {new C1B7R(1.3333334f), new C1B7R(0.75f), new C1B7R(0.75f), new C1B7R(1.3333334f), new C1B7R(0.75f), new C1B7R(0.75f), new C1B7R(0.75f), new C1B7R(0.75f)};
        do {
            LinkedList<Aweme> linkedList = this.b;
            Aweme aweme = new Aweme();
            aweme.setAid(strArr[i]);
            aweme.putOtherParams("C2_MODEL", c1b7rArr[i]);
            aweme.putOtherParams("NEED_FILTER", Boolean.FALSE);
            linkedList.add(aweme);
            i++;
        } while (i < 8);
        LJIILIIL().getDataContext().addAll(this.b);
        C1B63 c1b63 = LJIILIIL().getViewContext().LIZ;
        if (c1b63 != null) {
            c1b63.LJ();
        }
    }

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        EventBusWrapper.register(this);
    }
}
