package com.ss.android.ugc.aweme.im.sdk.hello;

import X.C1737690vDA;
import X.C559630LqQ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class RecHelloResponse extends BaseResponse {

    @SerializedName("next_rec_time")
    public long a = -1;

    @SerializedName("rec_hello_time")
    public long b = -1;

    @SerializedName("rec_conversation_list")
    public List<C1737690vDA> c;

    public final void LJJLIIIJLJLI() {
        ConcurrentHashMap<String, C1737690vDA> concurrentHashMap;
        Map<String, Boolean> map = ImSceneSayHelloHelper.LIZ;
        long j = this.b;
        if (j != 0) {
            Keva kevaLIZJ = ImSceneSayHelloHelper.LIZJ();
            if (kevaLIZJ != null) {
                kevaLIZJ.storeLong("im_last_say_hello_time_key", j);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("saveRecHelloTime ");
            sb.append(j);
            StringBuilderCache.release(sb);
        }
        long j2 = this.a;
        Keva kevaLIZJ2 = ImSceneSayHelloHelper.LIZJ();
        if (kevaLIZJ2 != null) {
            kevaLIZJ2.storeLong("im_say_hello_next_request_time_key", j2);
        }
        ConcurrentHashMap<String, C1737690vDA> concurrentHashMap2 = RecResponseData.LIZ;
        List<C1737690vDA> list = this.c;
        if (list != null && !list.isEmpty()) {
            ConcurrentHashMap<String, C1737690vDA> concurrentHashMap3 = RecResponseData.LIZ;
            if (concurrentHashMap3 == null) {
                RecResponseData.LIZ = new ConcurrentHashMap<>();
            } else {
                concurrentHashMap3.clear();
            }
            for (C1737690vDA c1737690vDA : list) {
                if (c1737690vDA.LIZ() != null && (concurrentHashMap = RecResponseData.LIZ) != null) {
                    String strLIZ = c1737690vDA.LIZ();
                    Intrinsics.checkNotNull(strLIZ);
                    concurrentHashMap.put(strLIZ, c1737690vDA);
                }
            }
            try {
                Keva kevaLIZ = RecResponseData.LIZ();
                if (kevaLIZ != null) {
                    kevaLIZ.storeString("im_scene_rec_hello_conversation_repo_key", GsonUtil.LJIIJJI(RecResponseData.LIZ));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.hel1.rec52", "sarec12con3i", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJI(e, false, false, 14);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("saveRecConversationInfo  error ");
                sb2.append(e);
                IMLog.i(StringBuilderCache.release(sb2));
            }
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                String strLIZ2 = ((C1737690vDA) it.next()).LIZ();
                if (strLIZ2 != null) {
                    arrayList.add(strLIZ2);
                }
            }
            RecResponseData.LIZIZ = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
            try {
                Keva kevaLIZ2 = RecResponseData.LIZ();
                if (kevaLIZ2 != null) {
                    kevaLIZ2.storeString("im_scene_rec_hello_conversation_list_key", GsonUtil.LJIIJJI(RecResponseData.LIZIZ));
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.sd.hel1.rec52", "sarec12con3i", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJI(e2, false, false, 14);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("saveRecConversationList  error ");
                sb3.append(e2);
                IMLog.i(StringBuilderCache.release(sb3));
            }
        }
    }
}
