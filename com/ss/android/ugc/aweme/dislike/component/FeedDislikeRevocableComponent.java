package com.ss.android.ugc.aweme.dislike.component;

import X.C2322608wf;
import X.InterfaceC1659530tB6;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.feed.event.DeleteAwemeEvent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.ALambdaS526S0200000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedDislikeRevocableComponent extends AbsFeedComponent {
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FeedDislikeRevocableComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJIIIZ() {
        HashMap<Aweme, Aweme> map;
        Iterator<Map.Entry<Aweme, Aweme>> it;
        C2322608wf c2322608wf = (C2322608wf) this.j.getValue();
        if (c2322608wf != null && (map = c2322608wf.b) != null && (!map.isEmpty()) && (it = map.entrySet().iterator()) != null) {
            Aweme awemeLIZIZ = this.a.feedDataContext().LIZIZ(this.a.feedDataContext().getCurrentPosition());
            while (it.hasNext()) {
                final Map.Entry<Aweme, Aweme> next = it.next();
                if (!Intrinsics.areEqual(next.getKey(), awemeLIZIZ) && !Intrinsics.areEqual(next.getValue(), awemeLIZIZ)) {
                    ((Handler) this.k.getValue()).post(new Runnable() { // from class: X.039a
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            String eventType;
                            Aweme key = next.getKey();
                            FeedParam feedParamP = this.a.getFeedParamP();
                            if (feedParamP == null || (eventType = feedParamP.getEventType()) == null) {
                                eventType = "";
                            }
                            EventBusWrapper.post(new DeleteAwemeEvent(key, eventType, "revocable_dislike"));
                        }
                    });
                    it.remove();
                } else {
                    Intrinsics.areEqual(next.getValue(), awemeLIZIZ);
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedDislikeRevocableComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.j = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS526S0200000_1(feedContext, this, 23));
        this.k = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.dislike.component.FeedDislikeRevocableComponent$handler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "FeedDislikeRevocableComponent$handler$2_invoke");
                return transmitHandler;
            }
        });
        this.l = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS297S0000000_1.get$arr$(BuildConfig.VERSION_CODE));
    }
}
