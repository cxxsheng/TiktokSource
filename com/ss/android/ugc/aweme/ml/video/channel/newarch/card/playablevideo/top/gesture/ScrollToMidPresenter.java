package com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.gesture;

import X.AbstractC2204171B8i;
import X.C1686180ts5;
import X.C1B63;
import X.RunnableC1688710twA;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS256S0300000_33;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public final class ScrollToMidPresenter extends AbstractC2204171B8i {
    public RunnableC1688710twA a;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 665));
    public QUIManager c;

    @Override // X.AbstractC2204171B8i
    public final void onCardViewCreated(View itemView) {
        final RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        super.onCardViewCreated(itemView);
        this.c = (QUIManager) getCardContext().LJII(QUIManager.class);
        C1B63 c1b63 = getPageContext().getViewContext().LIZ;
        if (c1b63 != null && (recyclerView = c1b63.getRecyclerView()) != null) {
            getPageContext().getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0twB
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_PAUSE) {
                        onPause();
                    } else if (event == Lifecycle.Event.ON_RESUME) {
                        onResume();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
                public final void onResume() {
                    this.a = null;
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
                public final void onPause() {
                    TimonTransmit.android_view_View_post(recyclerView, this.a);
                }
            });
            getCardContext().LJIIIZ(Reflection.getOrCreateKotlinClass(C1686180ts5.class), new ALambdaS256S0300000_33(this, recyclerView, itemView, 19));
        }
    }
}
