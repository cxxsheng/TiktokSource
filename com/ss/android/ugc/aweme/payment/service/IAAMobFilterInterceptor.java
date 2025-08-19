package com.ss.android.ugc.aweme.payment.service;

import X.C1692800u2l;
import X.InterfaceC1697150u9m;
import com.ss.android.ugc.aweme.entertainment.mob.interceptor.IMobExecuteInterceptor;
import com.ss.android.ugc.aweme.exp.FeedPaymentIAASlideModeExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.playlet.mob.MobTrackerChain;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class IAAMobFilterInterceptor implements IMobExecuteInterceptor {
    public static volatile IAAMobFilterInterceptor LIZIZ;
    public final ConcurrentHashMap<String, ConcurrentHashMap<String, Object>> LIZ = new ConcurrentHashMap<>();

    public static IAAMobFilterInterceptor LIZLLL() {
        if (LIZIZ == null) {
            synchronized (IAAMobFilterInterceptor.class) {
                if (LIZIZ == null) {
                    LIZIZ = new IAAMobFilterInterceptor();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.entertainment.mob.interceptor.IMobExecuteInterceptor
    public final void LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        ConcurrentHashMap<String, Object> concurrentHashMap = this.LIZ.get(key);
        if (concurrentHashMap != null) {
            concurrentHashMap.clear();
        }
    }

    @Override // com.ss.android.ugc.aweme.entertainment.mob.interceptor.IMobExecuteInterceptor
    public final void LIZJ(String key, Map<String, String> extra) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(extra, "extra");
        if (this.LIZ.isEmpty()) {
            return;
        }
        Lego.Transaction transaction = Lego.INSTANCE.transaction();
        ConcurrentHashMap<String, Object> concurrentHashMap = this.LIZ.get(key);
        if (concurrentHashMap != null) {
            Iterator<Map.Entry<String, Object>> it = concurrentHashMap.entrySet().iterator();
            while (it.hasNext()) {
                transaction.add((LegoTask) it.next().getValue());
            }
        }
        transaction.commit();
        this.LIZ.clear();
    }

    @Override // com.ss.android.ugc.aweme.entertainment.mob.interceptor.IMobExecuteInterceptor
    public final boolean LIZIZ(InterfaceC1697150u9m interfaceC1697150u9m, String eventName, MobTrackerChain.MobLegoTask task, Aweme aweme) {
        String strKey;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(task, "task");
        String params = null;
        if (interfaceC1697150u9m != null) {
            strKey = interfaceC1697150u9m.key();
        } else {
            strKey = null;
        }
        if (Intrinsics.areEqual(strKey, "playlet")) {
            if (interfaceC1697150u9m != null) {
                params = interfaceC1697150u9m.getParams("play_video_method");
            }
            if (Intrinsics.areEqual(params, "up_slide") && (aweme instanceof Aweme) && !C1692800u2l.LIZLLL(aweme) && FeedPaymentIAASlideModeExp.LIZ() && FeedPaymentIAASlideModeExp.LIZIZ().LIZ().contains(eventName)) {
                ConcurrentHashMap<String, ConcurrentHashMap<String, Object>> concurrentHashMap = this.LIZ;
                String aid = aweme.getAid();
                String str = "";
                if (aid == null) {
                    aid = "";
                }
                ConcurrentHashMap<String, Object> concurrentHashMap2 = concurrentHashMap.get(aid);
                if (concurrentHashMap2 == null) {
                    concurrentHashMap2 = new ConcurrentHashMap<>();
                }
                concurrentHashMap2.put(eventName, task);
                ConcurrentHashMap<String, ConcurrentHashMap<String, Object>> concurrentHashMap3 = this.LIZ;
                String aid2 = aweme.getAid();
                if (aid2 != null) {
                    str = aid2;
                }
                concurrentHashMap3.put(str, concurrentHashMap2);
                return true;
            }
            return false;
        }
        return false;
    }
}
