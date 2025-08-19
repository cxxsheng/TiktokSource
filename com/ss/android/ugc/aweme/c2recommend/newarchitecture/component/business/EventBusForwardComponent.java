package com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.business;

import X.C1B8J;
import X.C1BHV;
import X.C855710Xao;
import android.os.Bundle;
import android.view.View;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes42.dex */
public final class EventBusForwardComponent extends C1B8J {
    @Override // X.C1B8J
    public final void onDestroy() {
        EventBusWrapper.unregister(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onHandleEvent(Object obj) {
        if (obj instanceof C855710Xao) {
            LJIILIIL().M70(new C1BHV(((C855710Xao) obj).LIZ), IDispatcher.EventType.NONE);
        }
    }

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        EventBusWrapper.register(this);
    }
}
