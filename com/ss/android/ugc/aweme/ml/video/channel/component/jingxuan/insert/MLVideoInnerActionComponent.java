package com.ss.android.ugc.aweme.ml.video.channel.component.jingxuan.insert;

import X.C03RD;
import X.C03RK;
import X.C1688640tw3;
import X.C1690890tzg;
import X.C19315810an;
import X.C1B3N;
import X.C1B52;
import X.C1B5V;
import X.C1B6Z;
import X.C20092213cj;
import X.C21331418Td;
import X.C891903Tu;
import X.InterfaceC2203341B5d;
import X.InterfaceC2203521B5v;
import android.app.Activity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.DetailFeedManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.plato.business.experience.statistics.utils.AppLogEventObserver;
import com.ss.android.ugc.aweme.longervideo.service.LongerVideoProxyService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public final class MLVideoInnerActionComponent extends C1B6Z implements C03RD {
    public final Lazy b;
    public final C891903Tu[] c;
    public final Lazy d;
    public long e;
    public long f;
    public boolean g;
    public final Lazy h;
    public final Lazy i;

    @Override // X.C03RD
    public final boolean LJIL() {
        return true;
    }

    public final Map<String, String[]> LJJ() {
        return (Map) this.b.getValue();
    }

    @Override // X.C1B6Z
    public final void onResume() {
        this.e = 0L;
        this.f = 0L;
        this.g = false;
    }

    public static boolean LJJII() {
        if (C1B5V.LIZJ == null || C1B5V.LIZLLL != null) {
            return false;
        }
        DetailFeedManager detailFeedManager = DetailFeedManager.LIZ;
        Activity validTopActivity = ActivityStack.getValidTopActivity();
        Intrinsics.checkNotNullExpressionValue(validTopActivity, "getValidTopActivity(...)");
        detailFeedManager.getClass();
        if (!DetailFeedManager.LIZIZ(validTopActivity) && !LongerVideoProxyService.landscapeService().LJIILJJIL()) {
            return false;
        }
        return true;
    }

    @Override // X.C1B6Z
    public final void onCreate() {
        CopyOnWriteArrayList<C03RD> copyOnWriteArrayList = AppLogEventObserver.LIZ;
        Intrinsics.checkNotNullParameter(this, "observer");
        AppLogEventObserver.LIZ.add(this);
        C20092213cj.b.LJFF(this.i.getValue());
        Object listener = this.h.getValue();
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (C1B5V.LJIIIIZZ == null) {
            C1B5V.LJIIIIZZ = new ArrayList();
        }
        List<InterfaceC2203341B5d> list = C1B5V.LJIIIIZZ;
        if (list != null) {
            ArrayList arrayList = (ArrayList) list;
            if (!arrayList.contains(listener)) {
                arrayList.add(listener);
            }
        }
    }

    @Override // X.C1B6Z
    public final void onDestroy() {
        AppLogEventObserver.LIZ.remove(this);
        C20092213cj.b.LJI(this.i.getValue());
        Object listener = this.h.getValue();
        Intrinsics.checkNotNullParameter(listener, "listener");
        List<InterfaceC2203341B5d> list = C1B5V.LJIIIIZZ;
        if (list != null) {
            ((ArrayList) list).remove(listener);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MLVideoInnerActionComponent(InterfaceC2203521B5v context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(553));
        this.c = new C891903Tu[]{new C891903Tu("follow", LJJ()), new C891903Tu("like", LJJ()), new C891903Tu("favourite_video", LJJ()), new C891903Tu("share_video", LJJ()), new C891903Tu("click_comment_button", LJJ()), new C891903Tu("post_comment", LJJ())};
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 644));
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(517));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 645));
    }

    @Override // X.C03RD
    public void onMiscEvent(String str, JSONObject jSONObject) {
        C03RK.onMiscEvent(this, str, jSONObject);
    }

    @Override // X.C03RD
    public final boolean LJJLIIIIJ(String event, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (LJJII() && ((Map) this.d.getValue()).containsKey(event)) {
            return true;
        }
        return false;
    }

    @Override // X.C03RD
    public final void onEventV3(String event, JSONObject jSONObject) {
        C1688640tw3 c1688640tw3;
        String strOptString;
        String strOptString2;
        String strOptString3;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!LJJII() || !((Map) this.d.getValue()).containsKey(event) || (c1688640tw3 = C1B5V.LIZJ) == null) {
            return;
        }
        String aid = c1688640tw3.LIZ.getAid();
        if (aid != null) {
            if (jSONObject != null) {
                strOptString3 = jSONObject.optString("group_id");
            } else {
                strOptString3 = null;
            }
            if (!Intrinsics.areEqual(aid, strOptString3)) {
                return;
            }
        }
        C891903Tu c891903Tu = (C891903Tu) ((Map) this.d.getValue()).get(event);
        if (c891903Tu == null) {
            return;
        }
        boolean z = true;
        for (Map.Entry<String, String[]> entry : c891903Tu.LIZIZ.entrySet()) {
            if (jSONObject != null) {
                strOptString2 = jSONObject.optString(entry.getKey());
            } else {
                strOptString2 = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onEventV3:key=");
            sb.append(entry.getKey());
            sb.append(" value=");
            sb.append(entry.getValue());
            sb.append(" itemVal=");
            sb.append(strOptString2);
            C21331418Td.LIZIZ(StringBuilderCache.release(sb));
            if (strOptString2 == null || !ArraysKt___ArraysKt.contains(entry.getValue(), strOptString2)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onEventV3:not match key=");
                sb2.append(entry.getKey());
                sb2.append(" value=");
                sb2.append(entry.getValue());
                sb2.append(" itemVal=");
                sb2.append(strOptString2);
                C21331418Td.LIZIZ(StringBuilderCache.release(sb2));
                z = false;
            }
        }
        if (!z) {
            return;
        }
        if (jSONObject == null || (strOptString = jSONObject.optString("enter_from")) == null) {
            strOptString = "";
        }
        LJJIFFI(event, c1688640tw3.LIZ, strOptString, this.e);
    }

    public static void LJJIFFI(String reason, Aweme aweme, String enterFrom, long j) {
        String aid;
        String authorUid;
        String str;
        User author;
        Video video;
        String string;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(MiPushCommandMessage.KEY_REASON, reason);
        linkedHashMap.put("enter_from", enterFrom);
        String str2 = "";
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        linkedHashMap.put("group_id", aid);
        if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
            authorUid = "";
        }
        linkedHashMap.put("author_id", authorUid);
        if (aweme != null && (video = aweme.getVideo()) != null && (string = Integer.valueOf(video.getDuration()).toString()) != null) {
            str2 = string;
        }
        linkedHashMap.put("g_duration", str2);
        if (aweme != null && (author = aweme.getAuthor()) != null && C19315810an.LIZIZ(author)) {
            str = "follow";
        } else {
            str = "unfollow";
        }
        linkedHashMap.put("relation_type", str);
        linkedHashMap.put("action_type", "click");
        linkedHashMap.put("duration", String.valueOf(j));
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        C1690890tzg c1690890tzg = C1B5V.LIZLLL;
        if (c1690890tzg != null && c1690890tzg.LIZJ != null) {
            C21331418Td.LIZIZ("insert request is running, return");
            return;
        }
        C1688640tw3 c1688640tw3 = C1B5V.LIZJ;
        if (c1688640tw3 == null) {
            return;
        }
        C1690890tzg c1690890tzg2 = new C1690890tzg();
        c1690890tzg2.LIZ = reason;
        c1690890tzg2.LIZIZ = enterFrom;
        C1B5V.LIZLLL = c1690890tzg2;
        C1B52 c1b52 = C1B5V.LJII;
        if (c1b52 != null) {
            c1b52.wM(new C1B3N(c1688640tw3.LIZIZ, reason));
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), (String) entry.getValue());
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_mediumvideo_preload", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.channel.component.jingxuan.insert.MLVideoDynamicInsertHelper", "com.ss.android.ugc.aweme.ml.video.channel.component.jingxuan.insert.MLVideoDynamicInsertHelper", "mobInsertRequest", "(Ljava/util/Map;)V", "0");
    }

    @Override // X.C03RD
    public void onEvent(String str, String str2, String str3, long j, long j2, String str4) {
        C03RK.onEvent(this, str, str2, str3, j, j2, str4);
    }
}
