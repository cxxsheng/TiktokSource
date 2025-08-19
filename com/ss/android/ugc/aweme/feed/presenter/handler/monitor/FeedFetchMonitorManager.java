package com.ss.android.ugc.aweme.feed.presenter.handler.monitor;

import X.AbstractC1020580cYX;
import X.C1020510cYQ;
import X.C1020630cYc;
import X.C1020750cYo;
import X.InterfaceC1020310cY6;
import X.InterfaceC1020340cY9;
import Y.ACallableS389S0100000_1;
import android.os.Bundle;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.FeedFetchSupportMonitorExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.presenter.handler.RecommendFeedFetchHandler;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineDispatcher;

/* loaded from: classes17.dex */
public final class FeedFetchMonitorManager {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 386));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 387));
    public AbstractC1020580cYX LIZJ;

    public final class RequestHandler extends RecommendFeedFetchHandler {
        public RequestHandler() {
        }

        @Override // com.ss.android.ugc.aweme.feed.presenter.handler.RecommendFeedFetchHandler, X.InterfaceC1020310cY6
        public boolean canHandle(InterfaceC1020340cY9<AbstractC1020580cYX, C1020630cYc> chain) {
            Intrinsics.checkNotNullParameter(chain, "chain");
            return ((Boolean) FeedFetchSupportMonitorExp.LIZ.getValue()).booleanValue();
        }

        @Override // X.InterfaceC1020310cY6
        public Object handle(InterfaceC1020340cY9<AbstractC1020580cYX, C1020630cYc> interfaceC1020340cY9, Continuation<? super Unit> continuation) {
            Integer numBoxInt;
            FeedFetchMonitorManager.this.LIZJ = interfaceC1020340cY9.request();
            AbstractC1020580cYX abstractC1020580cYX = FeedFetchMonitorManager.this.LIZJ;
            if (abstractC1020580cYX != null) {
                numBoxInt = Boxing.boxInt(abstractC1020580cYX.LIZ);
            } else {
                numBoxInt = null;
            }
            Task.callInBackground(new ACallableS389S0100000_1(numBoxInt, 10));
            Object objLIZ = interfaceC1020340cY9.LIZ(interfaceC1020340cY9.request(), continuation);
            if (objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return objLIZ;
            }
            return Unit.INSTANCE;
        }
    }

    public final class ResponseHandler implements InterfaceC1020310cY6<C1020750cYo<FeedItemList>, C1020630cYc> {
        @Override // X.InterfaceC1020310cY6
        public CoroutineDispatcher dispatcher() {
            return null;
        }

        public ResponseHandler() {
        }

        @Override // X.InterfaceC1020310cY6
        public boolean canHandle(InterfaceC1020340cY9<C1020750cYo<FeedItemList>, C1020630cYc> chain) {
            Intrinsics.checkNotNullParameter(chain, "chain");
            return ((Boolean) FeedFetchSupportMonitorExp.LIZ.getValue()).booleanValue();
        }

        @Override // X.InterfaceC1020310cY6
        public Object handle(InterfaceC1020340cY9<C1020750cYo<FeedItemList>, C1020630cYc> interfaceC1020340cY9, Continuation<? super Unit> continuation) {
            final Integer numBoxInt;
            final boolean z;
            final int size;
            Bundle bundle;
            List<Aweme> items;
            C1020750cYo<FeedItemList> c1020750cYoRequest = interfaceC1020340cY9.request();
            FeedItemList feedItemList = interfaceC1020340cY9.request().LIZ;
            AbstractC1020580cYX abstractC1020580cYX = FeedFetchMonitorManager.this.LIZJ;
            final Integer numBoxInt2 = null;
            if (abstractC1020580cYX != null) {
                numBoxInt = Boxing.boxInt(abstractC1020580cYX.LIZ);
            } else {
                numBoxInt = null;
            }
            if (c1020750cYoRequest.LIZIZ == null) {
                z = true;
            } else {
                z = false;
            }
            FeedItemList feedItemList2 = c1020750cYoRequest.LIZ;
            if (feedItemList2 != null) {
                numBoxInt2 = Boxing.boxInt(feedItemList2.error_code);
            }
            if (feedItemList != null && (items = feedItemList.getItems()) != null) {
                size = items.size();
            } else {
                size = 0;
            }
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            if ((FeedFetchMonitorManager.this.LIZJ instanceof C1020510cYQ) && (bundle = c1020750cYoRequest.LIZJ) != null && bundle.getBoolean("is_from_feed_cache", false)) {
                booleanRef.element = true;
            }
            Task.callInBackground(new Callable() { // from class: X.03kC
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    String str;
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("request_method", numBoxInt);
                    boolean z2 = booleanRef.element;
                    String str2 = ProfileManager.VERSION;
                    if (!z2) {
                        str = "0";
                    } else {
                        str = ProfileManager.VERSION;
                    }
                    eventMapBuilderNewBuilder.appendParam("is_from_cache", str);
                    if (!z) {
                        str2 = "0";
                    }
                    eventMapBuilderNewBuilder.appendParam("is_success", str2);
                    eventMapBuilderNewBuilder.appendParam("aweme_count", size);
                    eventMapBuilderNewBuilder.appendParam("error_code", numBoxInt2);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_fetch_response", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.presenter.handler.monitor.FeedFetchMonitorManager", "com.ss.android.ugc.aweme.feed.presenter.handler.monitor.FeedFetchMonitorManager$ResponseHandler$handle$2", "call", "()V", "0");
                    return Unit.INSTANCE;
                }
            });
            Object objLIZ = interfaceC1020340cY9.LIZ(interfaceC1020340cY9.request(), continuation);
            if (objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return objLIZ;
            }
            return Unit.INSTANCE;
        }
    }
}
