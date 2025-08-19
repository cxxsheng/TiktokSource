package com.ss.android.ugc.aweme.feed.component;

import X.C1020970cZA;
import X.C704302iE;
import X.InterfaceC1659530tB6;
import Y.ACallableS118S0200000_23;
import android.os.Bundle;
import android.os.Looper;
import android.os.MessageQueue;
import android.view.View;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes17.dex */
public final class FeedBehaviorEventComponent extends AbsFeedComponent {
    public static final /* synthetic */ KProperty<Object>[] n;
    public int j;
    public final C704302iE k;
    public final C704302iE l;

    /* renamed from: m, reason: collision with root package name */
    public final C1020970cZA f9815m;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FeedBehaviorEventComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        Looper.myQueue().removeIdleHandler(this.f9815m);
    }

    public final int LJJZ() {
        return ((Number) this.l.LIZ(n[1])).intValue();
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(FeedBehaviorEventComponent.class, "maxDistanceToLastAwemeHistoryKeva", "getMaxDistanceToLastAwemeHistoryKeva()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(FeedBehaviorEventComponent.class, "maxAwemeListSizeHistoryKeva", "getMaxAwemeListSizeHistoryKeva()I", 0);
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
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0cZA] */
    public FeedBehaviorEventComponent(final InterfaceC1659530tB6 feedContext) {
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
        this.f9815m = new MessageQueue.IdleHandler() { // from class: X.0cZA
            @Override // android.os.MessageQueue.IdleHandler
            public final boolean queueIdle() {
                Task.call(new ACallableS118S0200000_23(this.LIZ, feedContext, 4), MobClickHelper.getExecutorService());
                return false;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        Looper.myQueue().addIdleHandler(this.f9815m);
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
}
