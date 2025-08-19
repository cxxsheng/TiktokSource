package com.ss.android.ugc.aweme.payment.feedrefresh.preload;

import X.C1691500u0f;
import X.C1693080u3D;
import X.C1693090u3E;
import X.C1693260u3V;
import X.C1694890u68;
import X.C1695770u7Y;
import X.C1695780u7Z;
import X.C1695870u7i;
import X.C1697760uAl;
import X.C400160Ffn;
import android.content.Context;
import android.util.LruCache;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import com.ss.android.ugc.aweme.payment.experiment.IAPBillPagePreCacheConfig;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.TicketEntrance;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes28.dex */
public final class EntBillPreloadViewModel extends QViewModel {
    public long a = -1;
    public long b = -1;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new Function0<String>() { // from class: com.ss.android.ugc.aweme.payment.feedrefresh.preload.EntBillPreloadViewModel$TAG$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("EntBillPreloadViewModel[");
            sb.append(this.this$0.hashCode());
            sb.append(']');
            return StringBuilderCache.release(sb);
        }
    });
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 766));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(793));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(792));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(338));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(661));

    public final String LLIZ() {
        return (String) this.c.getValue();
    }

    public final LruCache<String, C1695770u7Y> gl1() {
        return (LruCache) this.d.getValue();
    }

    public final long fl1() {
        int iLIZ;
        C1695780u7Z c1695780u7Z = (C1695780u7Z) this.h.getValue();
        if (c1695780u7Z != null) {
            iLIZ = c1695780u7Z.LIZ();
        } else {
            iLIZ = 300;
        }
        return iLIZ * 1000;
    }

    public final boolean al1(Aweme aweme) {
        C1695770u7Y c1695770u7Y;
        if (aweme == null || (c1695770u7Y = gl1().get(C400160Ffn.LIZ(aweme))) == null || System.currentTimeMillis() - c1695770u7Y.LIZJ > fl1()) {
            return false;
        }
        return true;
    }

    public final void bl1(boolean z) {
        int iLIZIZ;
        Map<String, C1695770u7Y> mapSnapshot = gl1().snapshot();
        Intrinsics.checkNotNullExpressionValue(mapSnapshot, "snapshot(...)");
        Iterator<Map.Entry<String, C1695770u7Y>> it = mapSnapshot.entrySet().iterator();
        while (it.hasNext()) {
            String key = it.next().getKey();
            Set set = (Set) this.g.getValue();
            Intrinsics.checkNotNull(key);
            set.add(key);
        }
        gl1().evictAll();
        if (z) {
            LruCache<String, C1695770u7Y> lruCacheGl1 = gl1();
            C1695780u7Z c1695780u7Z = (C1695780u7Z) this.h.getValue();
            if (c1695780u7Z != null) {
                iLIZIZ = c1695780u7Z.LIZIZ();
            } else {
                iLIZIZ = 5;
            }
            lruCacheGl1.resize(iLIZIZ);
        }
    }

    public static String cl1(Aweme aweme) {
        boolean z;
        String str;
        EpisodeInfoStructNew episodeInfoStructNew;
        EpisodeInfoStructNew episodeInfoStructNew2;
        String str2;
        String str3 = "";
        if (aweme == null) {
            return "";
        }
        if (C1693080u3D.LJIIZILJ(aweme)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C1695870u7i.LIZLLL(aweme));
            sb.append('-');
            sb.append(aweme.getSeriesCurrentEpisode());
            return StringBuilderCache.release(sb);
        }
        if (C1693080u3D.LJIILLIIL(aweme)) {
            StringBuilder sb2 = StringBuilderCache.get();
            MixStruct mixInfo = aweme.getMixInfo();
            if (mixInfo != null && (str2 = mixInfo.mixName) != null) {
                str3 = str2;
            }
            sb2.append(str3);
            sb2.append('-');
            sb2.append(C1694890u68.LJFF(aweme));
            return StringBuilderCache.release(sb2);
        }
        if (C1693080u3D.LJIIJJI(aweme)) {
            StringBuilder sb3 = StringBuilderCache.get();
            LVideoBriefStruct lVideoBriefStruct = aweme.lvideoBrief;
            Integer numValueOf = null;
            if (lVideoBriefStruct != null && (episodeInfoStructNew2 = lVideoBriefStruct.episodeInfo) != null) {
                str = episodeInfoStructNew2.title;
            } else {
                str = null;
            }
            sb3.append(str);
            sb3.append('-');
            LVideoBriefStruct lVideoBriefStruct2 = aweme.lvideoBrief;
            if (lVideoBriefStruct2 != null && (episodeInfoStructNew = lVideoBriefStruct2.episodeInfo) != null) {
                numValueOf = Integer.valueOf(episodeInfoStructNew.rank);
            }
            sb3.append(numValueOf);
            return StringBuilderCache.release(sb3);
        }
        String title = aweme.getTitle();
        if (title == null) {
            return "";
        }
        return title;
    }

    public final Map<String, Object> Zk1(String str) {
        if (str != null && str.length() != 0) {
            if (!((Boolean) IAPBillPagePreCacheConfig.LIZIZ.getValue()).booleanValue()) {
                String strLLIZ = LLIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("buildEntBillInitialDataWithEntPreloadKey not enable by setting; ");
                sb.append(str);
                ALog.i(strLLIZ, StringBuilderCache.release(sb));
                return new LinkedHashMap();
            }
            C1695770u7Y c1695770u7Y = gl1().get(str);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (c1695770u7Y == null) {
                String strLLIZ2 = LLIZ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("buildEntBillInitialDataWithEntPreloadKey fail, not found for ");
                sb2.append(str);
                ALog.i(strLLIZ2, StringBuilderCache.release(sb2));
                return el1("not_find_jsb", "");
            }
            long j = jCurrentTimeMillis - c1695770u7Y.LIZJ;
            if (j > fl1()) {
                String strLLIZ3 = LLIZ();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("buildEntBillInitialDataWithEntPreloadKey put fail, entPreloadKey=");
                sb3.append(str);
                sb3.append(", time out for data[");
                sb3.append(c1695770u7Y.LIZ);
                sb3.append(", current=");
                sb3.append(j);
                sb3.append(", limit=");
                sb3.append(fl1());
                sb3.append(']');
                ALog.i(strLLIZ3, StringBuilderCache.release(sb3));
                return el1("data_expired_jsb", c1695770u7Y.LIZ);
            }
            String strLLIZ4 = LLIZ();
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("buildEntBillInitialDataWithEntPreloadKey success for ");
            sb4.append(str);
            sb4.append(", cost =");
            sb4.append(System.currentTimeMillis() - jCurrentTimeMillis);
            ALog.i(strLLIZ4, StringBuilderCache.release(sb4));
            Map<String, Object> map = c1695770u7Y.LIZIZ;
            if (Intrinsics.areEqual(c1695770u7Y.LIZ, "lv_vip_buy_panel")) {
                map.put("inj_status_msg", "success_jsb");
                return map;
            }
            map.put("client_data_status_msg", "success_jsb");
            return map;
        }
        return new LinkedHashMap();
    }

    public static Map el1(String str, String str2) {
        if (Intrinsics.areEqual(str2, "lv_vip_buy_panel")) {
            return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("inj_code", "0"), TuplesKt.to("inj_status_msg", str));
        }
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("client_data_status", "0"), TuplesKt.to("client_data_status_msg", str));
    }

    public final Map Yk1(Aweme aweme, TicketEntrance ticketEntrance, VideoItemParams videoItemParams) {
        String str;
        Intrinsics.checkNotNullParameter(ticketEntrance, "ticketEntrance");
        if (aweme == null) {
            return new LinkedHashMap();
        }
        if (!((Boolean) IAPBillPagePreCacheConfig.LIZIZ.getValue()).booleanValue()) {
            String strLLIZ = LLIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("buildEntBillInitialData not enable by setting; ");
            sb.append(aweme.getAid());
            sb.append(", entrance=");
            sb.append(ticketEntrance.getType());
            ALog.i(strLLIZ, StringBuilderCache.release(sb));
            return el1("setting_not_enable", "");
        }
        C1695770u7Y c1695770u7Y = gl1().get(C400160Ffn.LIZ(aweme));
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (c1695770u7Y == null) {
            if (((Map) this.e.getValue()).containsKey(aweme.getAid())) {
                if (((Set) this.g.getValue()).contains(C400160Ffn.LIZ(aweme))) {
                    str = "not_find_requesting_cuz_cleaned";
                } else {
                    str = "not_find_requesting";
                }
            } else if (((Map) this.f.getValue()).containsKey(aweme.getAid())) {
                str = "not_find_request_failed";
            } else {
                str = "not_found_other";
            }
            String strLLIZ2 = LLIZ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("buildEntBillInitialData fail, not found for ");
            sb2.append(aweme.getAid());
            sb2.append(", entrance=");
            sb2.append(ticketEntrance.getType());
            sb2.append(", reason=");
            sb2.append(str);
            ALog.i(strLLIZ2, StringBuilderCache.release(sb2));
            return el1(str, "");
        }
        long j = jCurrentTimeMillis - c1695770u7Y.LIZJ;
        if (j > fl1()) {
            String strLLIZ3 = LLIZ();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("buildEntBillInitialData put fail, entrance=");
            sb3.append(ticketEntrance.getType());
            sb3.append(", time out for data[");
            sb3.append(c1695770u7Y.LIZ);
            sb3.append(", current=");
            sb3.append(j);
            sb3.append(",limit=");
            sb3.append(fl1());
            sb3.append(']');
            ALog.i(strLLIZ3, StringBuilderCache.release(sb3));
            return el1("data_expired", c1695770u7Y.LIZ);
        }
        C1693260u3V.LIZIZ.LJIIJJI(aweme, ticketEntrance, videoItemParams);
        String strLLIZ4 = LLIZ();
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("buildEntBillInitialData success for ");
        sb4.append(aweme.getAid());
        sb4.append(", cost =");
        sb4.append(System.currentTimeMillis() - jCurrentTimeMillis);
        sb4.append(", entrance=");
        sb4.append(ticketEntrance.getType());
        ALog.i(strLLIZ4, StringBuilderCache.release(sb4));
        Map<String, Object> map = c1695770u7Y.LIZIZ;
        if (Intrinsics.areEqual(c1695770u7Y.LIZ, "lv_vip_buy_panel")) {
            map.put("inj_status_msg", "success");
            return map;
        }
        map.put("client_data_status_msg", "success");
        return map;
    }

    public final void dl1(int i, Context context, Aweme aweme, VideoItemParams videoItemParams, String eventType, String apiType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(apiType, "apiType");
        if (aweme == null) {
            return;
        }
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        if (Intrinsics.areEqual(apiType, "buy_panel") && !C1697760uAl.LIZIZ.LIZIZ(aweme)) {
            return;
        }
        if (Intrinsics.areEqual(apiType, "vip_buy_panel") && !C1691500u0f.LIZIZ.LIZ(aweme)) {
            return;
        }
        if (Intrinsics.areEqual(apiType, "lv_vip_buy_panel") && (!C1693080u3D.LJIILIIL(aweme) || C1693090u3E.LJIJI(aweme))) {
            return;
        }
        if (al1(aweme)) {
            String strLLIZ = LLIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getBuyPanelInfo(");
            sb.append(apiType);
            sb.append(") for ");
            sb.append(aid);
            sb.append("[name=");
            sb.append(cl1(aweme));
            sb.append("] already has ValidData, skip");
            ALog.i(strLLIZ, StringBuilderCache.release(sb));
            return;
        }
        if (((Map) this.e.getValue()).containsKey(aid)) {
            String strLLIZ2 = LLIZ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getBuyPanelInfo(");
            sb2.append(apiType);
            sb2.append(") for ");
            sb2.append(aid);
            sb2.append("[name=");
            sb2.append(cl1(aweme));
            sb2.append("] is loading, skip");
            ALog.i(strLLIZ2, StringBuilderCache.release(sb2));
            return;
        }
        ((Map) this.e.getValue()).put(aid, "requesting");
        String strLLIZ3 = LLIZ();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("start getBuyPanelInfo(");
        sb3.append(apiType);
        sb3.append(") for ");
        sb3.append(aid);
        sb3.append(", name = ");
        sb3.append(cl1(aweme));
        sb3.append(' ');
        ALog.i(strLLIZ3, StringBuilderCache.release(sb3));
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new EntBillPreloadViewModel$getBuyPanelInfo$1(apiType, aweme, videoItemParams, this, aid, i, context, eventType, null), 3, null);
    }
}
