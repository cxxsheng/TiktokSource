package com.ss.android.ugc.aweme.feed.component;

import X.C1020960cZ9;
import X.C704302iE;
import X.InterfaceC1659530tB6;
import android.os.Bundle;
import android.os.Looper;
import android.os.MessageQueue;
import android.view.View;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.component.FeedBehaviorEventComponent2;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.main.IMainActivity;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes17.dex */
public final class FeedBehaviorEventComponent2 extends AbsFeedComponent {
    public static final /* synthetic */ KProperty<Object>[] n;
    public int j;
    public final C704302iE k;
    public final C704302iE l;

    /* renamed from: m, reason: collision with root package name */
    public final C1020960cZ9 f9816m;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FeedBehaviorEventComponent2";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        Looper.myQueue().removeIdleHandler(this.f9816m);
    }

    public final int LJJZ() {
        return ((Number) this.l.LIZ(n[1])).intValue();
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(FeedBehaviorEventComponent2.class, "maxDistanceToLastAwemeHistoryKeva", "getMaxDistanceToLastAwemeHistoryKeva()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(FeedBehaviorEventComponent2.class, "maxAwemeListSizeHistoryKeva", "getMaxAwemeListSizeHistoryKeva()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        n = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2};
    }

    public final void LJL(int i) {
        this.l.LIZIZ(this, n[1], Integer.valueOf(i));
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        super.onPageSelected(i);
        if (i <= this.j) {
            C704302iE c704302iE = this.k;
            KProperty<?>[] kPropertyArr = n;
            this.k.LIZIZ(this, kPropertyArr[0], Integer.valueOf(Math.max(((Number) c704302iE.LIZ(kPropertyArr[0])).intValue(), Math.abs(i - this.a.feedDataContext().getItemCount()))));
        }
        this.j = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0cZ9] */
    public FeedBehaviorEventComponent2(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("max_distance_to_last_aweme");
        sb.append(getEventType());
        String strRelease = StringBuilderCache.release(sb);
        Class cls = Integer.TYPE;
        this.k = new C704302iE("feed_behavior", strRelease, cls, 0, 24);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("max_aweme_list_size");
        sb2.append(getEventType());
        this.l = new C704302iE("feed_behavior", StringBuilderCache.release(sb2), cls, 0, 24);
        this.f9816m = new MessageQueue.IdleHandler() { // from class: X.0cZ9
            @Override // android.os.MessageQueue.IdleHandler
            public final boolean queueIdle() {
                final FeedBehaviorEventComponent2 feedBehaviorEventComponent2 = this.LIZ;
                C704302iE c704302iE = feedBehaviorEventComponent2.k;
                KProperty<?>[] kPropertyArr = FeedBehaviorEventComponent2.n;
                final int iIntValue = ((Number) c704302iE.LIZ(kPropertyArr[0])).intValue();
                final int iLJJZ = this.LIZ.LJJZ();
                if (iIntValue != 0 || iLJJZ != 0) {
                    Task.call(new Callable() { // from class: X.03DJ
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            FeedBehaviorEventComponent2 feedBehaviorEventComponent22 = feedBehaviorEventComponent2;
                            int i = iIntValue;
                            int i2 = iLJJZ;
                            eventMapBuilderNewBuilder.appendParam("event_type", feedBehaviorEventComponent22.getEventType());
                            eventMapBuilderNewBuilder.appendParam("distance_to_last_aweme", i);
                            eventMapBuilderNewBuilder.appendParam("is_main_activity", feedBehaviorEventComponent22.LJJLIIJ() instanceof IMainActivity ? 1 : 0);
                            eventMapBuilderNewBuilder.appendParam("max_aweme_list_size", i2);
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("aweme_recall", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.component.FeedBehaviorEventComponent2", "com.ss.android.ugc.aweme.feed.component.FeedBehaviorEventComponent2$mobAwemeRecallEvent$1", "call", "()V", "0");
                            return Unit.INSTANCE;
                        }
                    }, MobClickHelper.getExecutorService());
                }
                FeedBehaviorEventComponent2 feedBehaviorEventComponent22 = this.LIZ;
                feedBehaviorEventComponent22.k.LIZIZ(feedBehaviorEventComponent22, kPropertyArr[0], 0);
                this.LIZ.LJL(0);
                return false;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJJJLZIJ(List<? extends Aweme> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        LJL(Math.max(list.size(), LJJZ()));
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJJLIIIJJI(List<? extends Aweme> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        LJL(Math.max(list.size(), LJJZ()));
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        LJL(Math.max(this.a.feedDataContext().getItemCount(), LJJZ()));
        Looper.myQueue().addIdleHandler(this.f9816m);
    }
}
