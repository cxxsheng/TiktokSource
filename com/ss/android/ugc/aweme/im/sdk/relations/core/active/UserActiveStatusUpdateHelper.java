package com.ss.android.ugc.aweme.im.sdk.relations.core.active;

import X.C1724860usT;
import X.C482901nc;
import X.InterfaceC1854380yFN;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.abtest.UpdateActiveOnInteractionExperiment;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusUpdateHelper;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.ALambdaS161S1200000_34;
import kotlin.jvm.internal.ALambdaS99S1300000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class UserActiveStatusUpdateHelper {
    public final ConcurrentHashMap<String, Boolean> LIZ = new ConcurrentHashMap<>();
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(678));

    public final void LIZLLL(List messages) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        if (!((Boolean) UpdateActiveOnInteractionExperiment.LIZ.getValue()).booleanValue() || !UserActiveStatusManager.LJIJJ() || messages.isEmpty()) {
            return;
        }
        C482901nc.LIZIZ(new ALambdaS161S1200000_34(this, (UserActiveStatusUpdateHelper) messages, (List<Message>) "onGetMessage", (String) 10));
    }

    public final void LIZIZ(String str, final Map map) {
        if (map.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(map.size());
        Iterator it = ((LinkedHashMap) map).entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(C1724860usT.LIZIZ((String) ((Map.Entry) it.next()).getKey()));
        }
        UserActiveStatusManager.LJII(UserActiveFetchScene.RECEIVE_MSG, CollectionsKt___CollectionsKt.toMutableSet(arrayList), new InterfaceC1854380yFN() { // from class: X.0vEv
            @Override // X.InterfaceC1854380yFN
            public final void ML(Throwable th) {
                IMLog.e("UpdateHelper", th);
            }

            @Override // X.InterfaceC1854380yFN
            public final void bF(C1733480v6N fetchedResult) {
                long jLongValue;
                Intrinsics.checkNotNullParameter(fetchedResult, "fetchedResult");
                if (!fetchedResult.LIZ.isEmpty()) {
                    Set<String> setKeySet = map.keySet();
                    Map<String, Long> map2 = map;
                    UserActiveStatusUpdateHelper userActiveStatusUpdateHelper = this;
                    boolean z = false;
                    for (String str2 : setKeySet) {
                        Long l = map2.get(str2);
                        if (l != null) {
                            jLongValue = l.longValue();
                        } else {
                            jLongValue = 0;
                        }
                        Long l2 = fetchedResult.LIZ.get(str2);
                        if (l2 != null && jLongValue == l2.longValue()) {
                            userActiveStatusUpdateHelper.LIZ.put(str2, Boolean.TRUE);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("disableUpdate: secUid=");
                            sb.append(str2);
                            sb.append(", lastActiveTime=");
                            sb.append(jLongValue);
                            IMLog.i("UpdateHelper", StringBuilderCache.release(sb));
                        } else {
                            z = true;
                        }
                    }
                    if (z) {
                        this.getClass();
                        C1754270vdu.LJI().LIZIZ();
                    }
                }
            }
        }, false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchAndMark:");
        sb.append(map);
        sb.append(',');
        sb.append(str);
        IMLog.i("UpdateHelper", StringBuilderCache.release(sb));
    }

    public final void LIZJ(Message m2, String str, Long l) {
        Intrinsics.checkNotNullParameter(m2, "m");
        if (l != null) {
            l.longValue();
            if (str == null || !((Boolean) UpdateActiveOnInteractionExperiment.LIZ.getValue()).booleanValue()) {
                return;
            }
            C482901nc.LIZIZ(new ALambdaS99S1300000_34(str, this, m2, l, 7));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0059 A[FALL_THROUGH] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ(com.bytedance.im.core.model.Message r17, java.lang.String r18, long r19, long r21, java.util.Map<java.lang.String, java.lang.Long> r23, java.lang.String r24) {
        /*
            Method dump skipped, instructions count: 434
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusUpdateHelper.LIZ(com.bytedance.im.core.model.Message, java.lang.String, long, long, java.util.Map, java.lang.String):boolean");
    }
}
