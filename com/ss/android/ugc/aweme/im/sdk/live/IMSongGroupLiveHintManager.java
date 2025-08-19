package com.ss.android.ugc.aweme.im.sdk.live;

import X.InterfaceC503460Ji1;
import X.RunnableC1862360ySF;
import android.os.Handler;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.live.model.LiveGroupData;
import com.ss.android.ugc.aweme.im.sdk.live.model.LiveGroupInfo;
import com.ss.android.ugc.aweme.im.sdk.live.model.SongGroupLiveResponse;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class IMSongGroupLiveHintManager {
    public static volatile boolean LIZJ;
    public static boolean LJ;
    public static Set<String> LJFF;
    public static Iterator<String> LJI;
    public static final IMSongGroupLiveHintManager LIZ = new IMSongGroupLiveHintManager();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(423));
    public static long LIZLLL = -1;
    public static final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(550));
    public static final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(549));
    public static final Lazy LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(424));
    public static final RunnableC1862360ySF LJIIJ = RunnableC1862360ySF.a;

    public static void LJ() {
        Iterator<String> it;
        Set<String> set = LJFF;
        if (set != null) {
            it = set.iterator();
        } else {
            it = null;
        }
        LJI = it;
        ((Map) LJII.getValue()).clear();
        LJ = false;
    }

    public static void LIZLLL() {
        LIZLLL = System.currentTimeMillis();
        Map map = (Map) LJII.getValue();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(map);
        Iterator it = ((Set) LIZIZ.getValue()).iterator();
        while (it.hasNext()) {
            ((InterfaceC503460Ji1) it.next()).mB(linkedHashMap);
        }
        Lazy lazy = LJIIIIZZ;
        ((Map) lazy.getValue()).clear();
        ((Map) lazy.getValue()).putAll((Map) LJII.getValue());
        LJ();
        LIZ(600000L);
    }

    public static void LIZ(long j) {
        ((Handler) LJIIIZ.getValue()).postDelayed(LJIIJ, j);
    }

    @JvmStatic
    public static final boolean LIZJ(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        if (!conversation.isDissolved() && !conversation.isDeleted() && conversation.isMember() && ConversationExtKt.LLJJJJJIL(conversation)) {
            return true;
        }
        return false;
    }

    public final void LIZIZ(SongGroupLiveResponse songGroupLiveResponse) {
        Iterator<String> it;
        Map<String, LiveGroupData> groupInfo;
        LiveGroupInfo data = songGroupLiveResponse.getData();
        Iterator<Map.Entry<String, LiveGroupData>> it2 = null;
        if (data != null && (groupInfo = data.getGroupInfo()) != null) {
            it2 = groupInfo.entrySet().iterator();
        }
        while (it2 != null && it2.hasNext()) {
            Map.Entry<String, LiveGroupData> next = it2.next();
            ((Map) LJII.getValue()).put(next.getKey(), next.getValue());
        }
        Iterator<String> it3 = LJI;
        if (it3 == null || Boolean.valueOf(it3.hasNext()) == null || ((it = LJI) != null && !it.hasNext())) {
            LIZLLL();
        } else {
            LIZ(0L);
        }
    }
}
