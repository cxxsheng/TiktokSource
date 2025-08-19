package com.ss.android.ugc.aweme.bizmodule.guide.recommend.component;

import X.AnonymousClass1018;
import X.AnonymousClass1019;
import X.C1002310c54;
import X.C1073040dv9;
import X.C13IA;
import X.C13IC;
import X.C13ID;
import X.C20015813Dd;
import X.InterfaceC1659530tB6;
import android.os.Bundle;
import android.util.LruCache;
import android.view.View;
import com.bytedance.android.ug.Log;
import com.bytedance.locallife.aweme.groupon.ai.NearbyClientAiBusiness;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandGuideTriggerEventType;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandNotShowReason;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes36.dex */
public final class RecommendFeedButtonComponent extends AbsFeedComponent {
    public static C20015813Dd q;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f8763m;
    public final Map<String, String> n;
    public final Map<String, String> o;
    public long p;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "RecommendFeedButtonComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        super.onDestroyView();
        q = null;
    }

    public final LruCache<String, Long> LJJZ() {
        return (LruCache) this.l.getValue();
    }

    public final void LJL(List<? extends Aweme> list) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        BuildersKt__Builders_commonKt.launch$default((CoroutineScope) this.j.getValue(), null, null, new RecommendFeedButtonComponent$updateButtonReceive$1(new ArrayList(list), this, jCurrentTimeMillis, null), 3, null);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onRefreshResult(List<? extends Aweme> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        Log.d("RecommendFeedButtonComponent", "onRefreshResult");
        this.p = System.currentTimeMillis();
        LJL(list);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendFeedButtonComponent(InterfaceC1659530tB6 context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.j = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(130));
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(126));
        this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(NitaOptAB.OPEN_ALL));
        this.f8763m = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(387));
        this.n = new LinkedHashMap();
        this.o = new LinkedHashMap();
    }

    @Subscribe
    public final void onRecommendFeedButtonNotShow(C13IA event) {
        String value;
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRecommendFeedButtonNotShow(");
        sb.append(event.LIZ);
        sb.append(", ");
        sb.append(event.LIZIZ);
        sb.append(", ");
        sb.append(event.LIZJ);
        sb.append(')');
        Log.d("RecommendFeedButtonComponent", StringBuilderCache.release(sb));
        String str = event.LIZ;
        if (str != null) {
            Map<String, String> map = this.n;
            TabLandNotShowReason tabLandNotShowReason = event.LIZJ;
            if (tabLandNotShowReason == null || (value = tabLandNotShowReason.getValue()) == null) {
                value = "";
            }
            map.put(str, value);
        }
    }

    @Subscribe
    public final void onRecommendFeedButtonShow(C13IC event) {
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRecommendFeedButtonShow(");
        sb.append(event.LIZ);
        sb.append(", ");
        sb.append(event.LIZIZ);
        sb.append(')');
        Log.d("RecommendFeedButtonComponent", StringBuilderCache.release(sb));
        String str = event.LIZ;
        if (str != null) {
            Map<String, String> map = this.o;
            String str2 = event.LIZIZ;
            if (str2 == null) {
                str2 = "";
            }
            map.put(str, str2);
        }
        if (Intrinsics.areEqual(event.LIZIZ, "homepage_groupon")) {
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            eventMapBuilder.appendParam("notice_category", "schema");
            eventMapBuilder.appendParam("scene_category", "general");
            eventMapBuilder.appendParam("scene_category_detail", "homepage_hot_guide_button");
            eventMapBuilder.appendParam("bubble_type_category", "homepage_hot_guide_button");
            Map<String, String> mapBuilder = eventMapBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            C1002310c54.LIZJ("homepage_life_entrance_show", mapBuilder);
        }
    }

    @Subscribe
    public final void onReceiveNearbyClientAiEvent(C20015813Dd event) {
        String aid;
        boolean zAreEqual;
        Intrinsics.checkNotNullParameter(event, "event");
        Log.d("RecommendFeedButtonComponent", "onReceiveNearbyClientAiEvent...");
        if (NearbyClientAiBusiness.FEED_BUTTON != event.LIZ) {
            return;
        }
        String strLIZ = event.LIZIZ.LIZ();
        Aweme currentAweme = getCurrentAweme();
        String groupId = null;
        if (currentAweme != null) {
            aid = currentAweme.getAid();
        } else {
            aid = null;
        }
        if (!Intrinsics.areEqual(strLIZ, aid)) {
            String strLIZ2 = event.LIZIZ.LIZ();
            Aweme currentAweme2 = getCurrentAweme();
            if (currentAweme2 != null) {
                groupId = currentAweme2.getGroupId();
            }
            if (!Intrinsics.areEqual(strLIZ2, groupId)) {
                return;
            }
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Map<String, ?> mapLIZJ = event.LIZIZ.LIZJ();
        if (mapLIZJ != null) {
            zAreEqual = Intrinsics.areEqual(mapLIZJ.get("should_show_button"), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        eventMapBuilderNewBuilder.appendParam("should_show_button", Boolean.valueOf(zAreEqual));
        eventMapBuilderNewBuilder.appendParam("aweme_id", event.LIZIZ.LIZ());
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("life_received_feed_button_client_ai_event", mapBuilder);
        Map<String, ?> mapLIZJ2 = event.LIZIZ.LIZJ();
        if (mapLIZJ2 != null && Intrinsics.areEqual(mapLIZJ2.get("should_show_button"), Boolean.TRUE)) {
            Log.d("RecommendFeedButtonComponent", "onReceiveNearbyClientAiEvent...trigger tab land guide");
            EventBusWrapper.post(TabLandGuideTriggerEventType.Life);
            q = event;
        }
    }

    @Subscribe
    public final void onRecommendFeedVideoConsumeAction(C1073040dv9 event) {
        Long l;
        String strLIZ;
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRecommendFeedVideoConsumeAction(");
        sb.append(event.LIZ);
        sb.append(", ");
        sb.append(event.LIZIZ);
        sb.append(')');
        Log.d("RecommendFeedButtonComponent", StringBuilderCache.release(sb));
        String str = event.LIZ;
        if (str != null && (l = LJJZ().get(str)) != null) {
            long jLongValue = l.longValue();
            if (event.LIZIZ != TabLandGuideTriggerEventType.PlayProgress) {
                EventMapBuilder eventMapBuilder = new EventMapBuilder();
                eventMapBuilder.appendParam("aweme_id", str);
                TabLandGuideTriggerEventType tabLandGuideTriggerEventType = event.LIZIZ;
                String str2 = "";
                if (tabLandGuideTriggerEventType == null) {
                    strLIZ = "";
                } else {
                    strLIZ = C13ID.LIZ(tabLandGuideTriggerEventType);
                }
                eventMapBuilder.appendParam("action", strLIZ);
                eventMapBuilder.appendParam("expose_count", jLongValue);
                String str3 = (String) ((LruCache) this.f8763m.getValue()).get(str);
                if (str3 != null) {
                    str2 = str3;
                }
                eventMapBuilder.appendParam("tab_id", str2);
                Map<String, String> mapBuilder = eventMapBuilder.builder();
                Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                C1002310c54.LIZJ("guide_fresh_button_video_action", mapBuilder);
            }
        }
    }

    @Subscribe
    public final void onRecommendFeedVideoShow(AnonymousClass1019 event) {
        long jLongValue;
        long jLongValue2;
        Intrinsics.checkNotNullParameter(event, "event");
        String str = event.LIZ;
        if (str == null) {
            return;
        }
        LruCache<String, Long> lruCacheLJJZ = LJJZ();
        Long l = LJJZ().get(str);
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        lruCacheLJJZ.put(str, Long.valueOf(jLongValue + 1));
        LruCache lruCache = (LruCache) this.f8763m.getValue();
        String str2 = event.LIZIZ;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        lruCache.put(str, str2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRecommendFeedVideoShow(");
        sb.append(str);
        sb.append(", ");
        sb.append(event.LIZIZ);
        sb.append(", ");
        sb.append(LJJZ().get(str));
        sb.append(')');
        Log.d("RecommendFeedButtonComponent", StringBuilderCache.release(sb));
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("aweme_id", str);
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long l2 = (Long) ((LruCache) this.k.getValue()).get(str);
        if (l2 != null) {
            jLongValue2 = l2.longValue();
        } else {
            jLongValue2 = this.p;
        }
        eventMapBuilder.appendParam("gap_time", jCurrentTimeMillis - jLongValue2);
        Long l3 = LJJZ().get(str);
        Intrinsics.checkNotNullExpressionValue(l3, "get(...)");
        eventMapBuilder.appendParam("expose_count", l3.longValue());
        String str4 = event.LIZIZ;
        if (str4 != null) {
            str3 = str4;
        }
        eventMapBuilder.appendParam("tab_id", str3);
        Map<String, String> mapBuilder = eventMapBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("guide_fresh_btn_video_show", mapBuilder);
    }

    @Subscribe
    public final void onRecommendFeedVideoWithButtonLeave(AnonymousClass1018 event) {
        String str;
        float fFloatValue;
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRecommendFeedVideoWithButtonLeave(");
        sb.append(event.LIZ);
        sb.append(", ");
        sb.append(event.LIZIZ);
        sb.append(", ");
        sb.append(event.LIZJ);
        sb.append(')');
        Log.d("RecommendFeedButtonComponent", StringBuilderCache.release(sb));
        String str2 = event.LIZ;
        if (str2 == null) {
            return;
        }
        if (this.n.containsKey("*")) {
            str = (String) ((LinkedHashMap) this.n).get("*");
        } else {
            str = (String) ((LinkedHashMap) this.n).get(str2);
            if (str == null) {
                str = "unsatisfied trigge";
            }
        }
        String str3 = "";
        if (!this.o.containsKey(str2)) {
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            eventMapBuilder.appendParam("aweme_id", str2);
            eventMapBuilder.appendParam(MiPushCommandMessage.KEY_REASON, str);
            Long l = LJJZ().get(str2);
            Intrinsics.checkNotNullExpressionValue(l, "get(...)");
            eventMapBuilder.appendParam("expose_count", l.longValue());
            String str4 = event.LIZIZ;
            if (str4 == null) {
                str4 = "";
            }
            eventMapBuilder.appendParam("tab_id", str4);
            Map<String, String> mapBuilder = eventMapBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            C1002310c54.LIZJ("guide_fresh_button_notshow", mapBuilder);
        }
        EventMapBuilder eventMapBuilder2 = new EventMapBuilder();
        eventMapBuilder2.appendParam("aweme_id", str2);
        eventMapBuilder2.appendParam("action", "leave");
        Float f = event.LIZJ;
        if (f != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        eventMapBuilder2.appendParam("play_progress", Float.valueOf(fFloatValue));
        Long l2 = LJJZ().get(str2);
        Intrinsics.checkNotNullExpressionValue(l2, "get(...)");
        eventMapBuilder2.appendParam("expose_count", l2.longValue());
        String str5 = event.LIZIZ;
        if (str5 != null) {
            str3 = str5;
        }
        eventMapBuilder2.appendParam("tab_id", str3);
        Map<String, String> mapBuilder2 = eventMapBuilder2.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder2, "builder(...)");
        C1002310c54.LIZJ("guide_fresh_button_video_action", mapBuilder2);
        this.n.remove(str2);
        this.o.remove(str2);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJJLIIIJJI(List<? extends Aweme> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        Log.d("RecommendFeedButtonComponent", "handleLoadMore");
        this.p = System.currentTimeMillis();
        LJL(list);
    }
}
