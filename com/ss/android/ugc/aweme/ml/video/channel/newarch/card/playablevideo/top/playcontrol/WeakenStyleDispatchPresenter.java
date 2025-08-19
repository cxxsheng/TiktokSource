package com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.playcontrol;

import X.AbstractC2204171B8i;
import X.C0ME3;
import X.C1685110tqM;
import X.C1686000trn;
import X.C1B63;
import X.RunnableC1685580tr7;
import Y.ASListenerS22S0100000_33;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.event.StyleType;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes28.dex */
public final class WeakenStyleDispatchPresenter extends AbstractC2204171B8i {
    public final TransmitHandler a;
    public final RunnableC1685580tr7 b;
    public final ASListenerS22S0100000_33 c;
    public boolean d;

    public final void LIZ() {
        if (!this.d) {
            return;
        }
        QmiHandler.removeCallbacks2(this.a, this.b);
        this.d = false;
        getCardContext().M70(new C1685110tqM(StyleType.NORMAL), IDispatcher.EventType.NONE);
    }

    @Override // X.AbstractC2204171B8i
    public final void onViewRecycled() {
        RecyclerView recyclerView;
        super.onViewRecycled();
        C1B63 c1b63 = getPageContext().getViewContext().LIZ;
        if (c1b63 != null && (recyclerView = c1b63.getRecyclerView()) != null) {
            recyclerView.removeOnScrollListener(this.c);
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0tr7] */
    public WeakenStyleDispatchPresenter() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "WeakenStyleDispatchPresenter_<init>_handler");
        this.a = transmitHandler;
        this.b = new Runnable() { // from class: X.0tr7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.getCardContext().M70(new C1685110tqM(StyleType.WEAKEN), IDispatcher.EventType.NONE);
            }
        };
        this.c = new ASListenerS22S0100000_33(this, 7);
    }

    @Override // X.AbstractC2204171B8i
    public final void onBindData(Aweme aweme) {
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        super.onBindData(aweme);
        C1B63 c1b63 = getPageContext().getViewContext().LIZ;
        if (c1b63 != null && (recyclerView = c1b63.getRecyclerView()) != null) {
            recyclerView.addOnScrollListener(this.c);
        }
    }

    @Override // X.AbstractC2204171B8i
    public final void onCardViewCreated(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        super.onCardViewCreated(itemView);
        C0ME3 pageContext = getPageContext();
        pageContext.WE0(Reflection.getOrCreateKotlinClass(C1686000trn.class), pageContext.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS917S0100000_33(this, 457));
    }
}
