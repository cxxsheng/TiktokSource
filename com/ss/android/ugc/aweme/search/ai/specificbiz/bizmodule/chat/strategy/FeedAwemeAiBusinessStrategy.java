package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.strategy;

import X.C0Z97;
import X.C1197070h9C;
import X.C1200420hEb;
import X.C1203300hJF;
import X.C1203390hJO;
import X.C1203720hJv;
import X.C1205260hMP;
import X.C535030Krq;
import X.InterfaceC1197080h9D;
import X.InterfaceC1200350hEU;
import X.InterfaceC1202450hHs;
import X.InterfaceC1203970hKK;
import X.InterfaceC1204170hKe;
import X.InterfaceC1204520hLD;
import Y.AObjectS164S0100000_26;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.search.ai.commonbiz.performance.prefetch.SearchAiFeedPrefetchCore;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.strategy.FeedAwemeAiBusinessStrategy;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public final class FeedAwemeAiBusinessStrategy extends C1203300hJF {
    public final Keva LJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ai_search_scene_info", 1);
    public final C1203390hJO LJFF = new JsEventSubscriber() { // from class: X.0hJO
        @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
        public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
            InterfaceC891850Ys0<C898510Z6o> interfaceC891850Ys0LJIILIIL;
            View viewLJJIJL;
            Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
            if (Intrinsics.areEqual(jsEvent.getEventName(), "search_ai_feed_rs_render_end") && (interfaceC891850Ys0LJIILIIL = this.a.LJ().LJIILIIL()) != null && (viewLJJIJL = interfaceC891850Ys0LJIILIIL.LJJIJL()) != null) {
                final FeedAwemeAiBusinessStrategy feedAwemeAiBusinessStrategy = this.a;
                TimonTransmit.android_view_View_postDelayed(viewLJJIJL, new Runnable() { // from class: X.0hJU
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1203810hK4 interfaceC1203810hK4LIZ = feedAwemeAiBusinessStrategy.LJ().LIZ();
                        if (interfaceC1203810hK4LIZ != null) {
                            interfaceC1203810hK4LIZ.LJJIJLIJ(true);
                        }
                    }
                }, 300L);
            }
        }
    };

    @Override // X.C1203300hJF, X.AbstractC1203350hJK
    public final boolean LJII() {
        int i = C0Z97.LIZ;
        return C0Z97.LIZJ;
    }

    @Override // X.C1203300hJF, X.AbstractC1203350hJK
    public final void LIZJ() {
        this.LIZLLL = true;
        String gid = LJFF().LIZ.getGroupId();
        Intrinsics.checkNotNullParameter(gid, "gid");
        C1200420hEb.LIZ.remove(gid);
        this.LJ.clear();
    }

    @Override // X.C1203300hJF, X.InterfaceC895730YyG
    public final Map LIZIZ() {
        HashMap map = new HashMap();
        Keva keva = this.LJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("rounds_rank_");
        sb.append(LJFF().LIZ.getGroupId());
        map.put("rounds_rank", Integer.valueOf(keva.getInt(StringBuilderCache.release(sb), 0)));
        return map;
    }

    @Override // X.C1203300hJF, X.AbstractC1203350hJK
    public final C1205260hMP LIZLLL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("rounds_rank_");
        sb.append(LJFF().LIZ.getGroupId());
        String strRelease = StringBuilderCache.release(sb);
        this.LJ.storeInt(strRelease, this.LJ.getInt(strRelease, 0) + 1);
        return super.LIZLLL();
    }

    @Override // X.C1203300hJF, X.AbstractC1203350hJK
    public final void LJIIIIZZ() {
        C1197070h9C.LIZIZ("/aweme/v1/search/gpt/aisearch/get_video_summary/", LJFF().LIZ.getGroupId());
        C1197070h9C.LIZIZ("/aweme/v1/search/gpt/aisearch/get_feed_rs", LJFF().LIZ.getGroupId());
        if (C0Z97.LIZIZ) {
            EventCenter.unregisterJsEventSubscriber("search_ai_feed_rs_render_end", this.LJFF);
        }
    }

    @Override // X.C1203300hJF, X.AbstractC1203350hJK
    public final void LJIIIZ() {
        InterfaceC1200350hEU interfaceC1200350hEULJIILJJIL;
        if (C0Z97.LIZJ && C1200420hEb.LIZ(LJFF().LIZ.getGroupId()).length() == 0) {
            InterfaceC1202450hHs interfaceC1202450hHsLJIIIZ = LJ().LJIIIZ(null);
            if (interfaceC1202450hHsLJIIIZ != null) {
                interfaceC1202450hHsLJIIIZ.LIZIZ(true);
            }
        } else if (C0Z97.LIZIZ) {
            EventCenter.registerJsEventSubscriber("search_ai_feed_rs_render_end", this.LJFF);
        }
        FragmentActivity fragmentActivityContext = LJ().context();
        if (fragmentActivityContext != null && (interfaceC1200350hEULJIILJJIL = LJ().LJIILJJIL()) != null) {
            interfaceC1200350hEULJIILJJIL.G(fragmentActivityContext, new AObjectS164S0100000_26(this, 104));
        }
    }

    @Override // X.C1203300hJF, X.InterfaceC895730YyG
    public final Map<String, Object> LIZ(DynamicCardData dynamicCardData) {
        String schema;
        String schema2;
        String str;
        InterfaceC1204520hLD aiTTS;
        SearchAiFeedPrefetchCore searchAiFeedPrefetchCore;
        C535030Krq<T> c535030Krq;
        Object obj = null;
        if (dynamicCardData != null) {
            schema = dynamicCardData.getSchema();
        } else {
            schema = null;
        }
        if (Intrinsics.areEqual(schema, C1203720hJv.LIZ)) {
            str = "/aweme/v1/search/gpt/aisearch/get_video_summary/";
        } else {
            if (C0Z97.LIZIZ) {
                if (dynamicCardData != null) {
                    schema2 = dynamicCardData.getSchema();
                } else {
                    schema2 = null;
                }
                if (Intrinsics.areEqual(schema2, C1203720hJv.LIZIZ)) {
                    str = "/aweme/v1/search/gpt/aisearch/get_feed_rs";
                }
            }
            return new HashMap();
        }
        InterfaceC1197080h9D interfaceC1197080h9DLIZ = C1197070h9C.LIZ(str, LJFF().LIZ.getGroupId());
        if ((interfaceC1197080h9DLIZ instanceof SearchAiFeedPrefetchCore) && (searchAiFeedPrefetchCore = (SearchAiFeedPrefetchCore) interfaceC1197080h9DLIZ) != null && (c535030Krq = searchAiFeedPrefetchCore.LIZIZ) != 0 && (obj = c535030Krq.LIZIZ) != null) {
            C1197070h9C.LIZIZ(str, LJFF().LIZ.getGroupId());
        }
        String strLIZ = C1200420hEb.LIZ(LJFF().LIZ.getGroupId());
        boolean z = true;
        Pair[] pairArr = new Pair[1];
        String str2 = "";
        if (obj == null) {
            obj = "";
        }
        boolean zLJI = false;
        pairArr[0] = TuplesKt.to("prefetch_data", obj);
        Map<String, Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        String str3 = LJFF().LJ.LJ;
        if (str3 == null) {
            str3 = "";
        }
        String str4 = LJFF().LJ.LJFF;
        if (str4 != null) {
            str2 = str4;
        }
        if (Intrinsics.areEqual(str, "/aweme/v1/search/gpt/aisearch/get_video_summary/")) {
            mapMutableMapOf.put("has_summary", Boolean.valueOf(LJFF().LJ.LIZLLL));
            InterfaceC1203970hKK interfaceC1203970hKKLIZLLL = LJ().LIZLLL();
            if (interfaceC1203970hKKLIZLLL == null || !interfaceC1203970hKKLIZLLL.z()) {
                z = false;
            }
            mapMutableMapOf.put("has_history", Boolean.valueOf(z));
            mapMutableMapOf.put("creator_name", str3);
            mapMutableMapOf.put("creator_avatar_url", str2);
            InterfaceC1204170hKe interfaceC1204170hKeLIZJ = LJ().LIZJ();
            if (interfaceC1204170hKeLIZJ != null && (aiTTS = interfaceC1204170hKeLIZJ.getAiTTS()) != null) {
                zLJI = aiTTS.LJI();
            }
            mapMutableMapOf.put("is_voice_playing", Boolean.valueOf(zLJI));
        }
        if (Intrinsics.areEqual(str, "/aweme/v1/search/gpt/aisearch/get_feed_rs")) {
            mapMutableMapOf.put("conversation_id", strLIZ);
            mapMutableMapOf.put("creator_name", str3);
            mapMutableMapOf.put("creator_avatar_url", str2);
        }
        return mapMutableMapOf;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00aa  */
    @Override // X.C1203300hJF, X.AbstractC1203350hJK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJI(boolean r16, boolean r17, boolean r18, kotlin.coroutines.Continuation<? super kotlin.Unit> r19) {
        /*
            Method dump skipped, instructions count: 368
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.strategy.FeedAwemeAiBusinessStrategy.LJI(boolean, boolean, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
