package com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble;

import X.C09E0;
import X.C1004600c8l;
import X.C1004640c8p;
import X.C983070ba2;
import X.InterfaceC1004410c8S;
import X.InterfaceC1005820cAj;
import Y.ACallableS410S0100000_23;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.basicmodule.bytesync.NearbyByteSyncManager;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbySyncData;
import com.ss.android.ugc.aweme.feed.struct.LifeNoticeStruct;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleFrequencyBean;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyByteSyncGeneralBubbleManager implements InterfaceC1005820cAj {
    public static final ConcurrentHashMap<String, Long> LIZ;
    public static final CopyOnWriteArrayList<InterfaceC1004410c8S> LIZIZ;

    @Override // X.InterfaceC1005820cAj
    public final String getTag() {
        return null;
    }

    static {
        NearbyByteSyncManager.LIZ.LIZ(5, new NearbyByteSyncGeneralBubbleManager());
        LIZ = new ConcurrentHashMap<>();
        new ConcurrentHashMap();
        LIZIZ = new CopyOnWriteArrayList<>();
    }

    public static void LIZIZ(NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct) {
        int iIntValue;
        String bubbleId;
        if (nearbyGeneralBubbleStruct != null) {
            Integer throttleTime = nearbyGeneralBubbleStruct.getThrottleTime();
            if (throttleTime != null) {
                iIntValue = throttleTime.intValue();
            } else {
                iIntValue = 0;
                if (nearbyGeneralBubbleStruct == null) {
                    bubbleId = null;
                }
                if (iIntValue <= 0 && bubbleId != null) {
                    LIZ.put(bubbleId, Long.valueOf(System.currentTimeMillis()));
                    return;
                }
            }
            bubbleId = nearbyGeneralBubbleStruct.getBubbleId();
            if (iIntValue <= 0) {
            }
        }
    }

    public static void LIZJ(NearbyGeneralBubbleStruct bubbleStruct) {
        Intrinsics.checkNotNullParameter(bubbleStruct, "bubbleStruct");
        Object obj = C983070ba2.LIZ;
        List<NearbyGeneralBubbleFrequencyBean> freqKeyArray = bubbleStruct.getFreqKeyArray();
        if (freqKeyArray != null && !freqKeyArray.isEmpty()) {
            Task.call(new ACallableS410S0100000_23(freqKeyArray, 5), Task.BACKGROUND_EXECUTOR);
        }
        if (bubbleStruct.getType() != null) {
            NearbyGeneralBubbleManager nearbyGeneralBubbleManager = NearbyGeneralBubbleManager.LIZ;
            synchronized (NearbyGeneralBubbleManager.LIZIZ) {
                if (bubbleStruct.getType() != null) {
                    NearbyGeneralBubbleManager.LIZJ.add(0, bubbleStruct);
                }
            }
            Iterator<InterfaceC1004410c8S> it = LIZIZ.iterator();
            while (it.hasNext()) {
                it.next().LJJZ();
            }
        }
    }

    @Override // X.InterfaceC1005820cAj
    public final void LIZ(String str, NearbySyncData syncData, LifeNoticeStruct noticeStruct) {
        NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct;
        Intrinsics.checkNotNullParameter(syncData, "syncData");
        Intrinsics.checkNotNullParameter(noticeStruct, "noticeStruct");
        try {
            CrashlyticsWrapper.log(4, "NearbyGeneralBubbleTag", "onSyncMessage receive data");
            nearbyGeneralBubbleStruct = (NearbyGeneralBubbleStruct) C09E0.LIZ().fromJson(str, NearbyGeneralBubbleStruct.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.gu.bub.gen1.nea137", "osyme", "java/lang/Throwable", ProfileManager.VERSION);
            CrashlyticsWrapper.log(4, "NearbyGeneralBubbleTag", "onSyncMessage error. " + th.getMessage());
            nearbyGeneralBubbleStruct = null;
        }
        if (nearbyGeneralBubbleStruct == null) {
            C1004640c8p.LIZ(nearbyGeneralBubbleStruct, false);
            return;
        }
        String nearbyGeneralBubbleSource = noticeStruct.getNearbyGeneralBubbleSource();
        if (nearbyGeneralBubbleSource == null) {
            nearbyGeneralBubbleSource = "normal_sync";
        }
        nearbyGeneralBubbleStruct.setSource(nearbyGeneralBubbleSource);
        nearbyGeneralBubbleStruct.setBlockStage(0);
        if (!C1004600c8l.LIZIZ(nearbyGeneralBubbleStruct)) {
            C1004640c8p.LIZ(nearbyGeneralBubbleStruct, false);
            return;
        }
        CrashlyticsWrapper.log(4, "NearbyGeneralBubbleTag", "onSyncMessage: action = " + nearbyGeneralBubbleStruct.getBubbleAction());
        C1004640c8p.LIZ(nearbyGeneralBubbleStruct, true);
        C1004600c8l.LJ(nearbyGeneralBubbleStruct, "NearbyGeneralBubbleTag", AFLambdaS381S0000000_23.get$arr$(175));
    }
}
