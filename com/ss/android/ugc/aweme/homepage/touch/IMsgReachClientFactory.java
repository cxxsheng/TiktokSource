package com.ss.android.ugc.aweme.homepage.touch;

import X.C1BTA;
import X.InterfaceC1021410cZs;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachBottomBarCompatibleAB;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes12.dex */
public interface IMsgReachClientFactory {
    public static final Companion LIZ = Companion.LIZ;

    InterfaceC1021410cZs LIZ();

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<List<InterfaceC1021410cZs>> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(568));
        public static final Lazy<Map<String, List<InterfaceC1021410cZs>>> LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(569));

        public static Map LIZIZ() {
            if (MsgReachBottomBarCompatibleAB.LIZ()) {
                Sequence sequenceFilter = SequencesKt___SequencesKt.filter(CollectionsKt___CollectionsKt.asSequence(LIZIZ.getValue()), AFLambdaS353S0000000_1.get$arr$(304));
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj : sequenceFilter) {
                    String tabId = ((InterfaceC1021410cZs) obj).getTabId();
                    Object arrayList = linkedHashMap.get(tabId);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        linkedHashMap.put(tabId, arrayList);
                    }
                    ((List) arrayList).add(obj);
                }
                return linkedHashMap;
            }
            return LIZJ.getValue();
        }

        public static boolean LIZJ(InterfaceC1021410cZs interfaceC1021410cZs) {
            ClientEnableTabType clientEnableTabType;
            if (interfaceC1021410cZs.LJIIZILJ() != ClientEnableTabType.TOP_AND_BOTTOM_BAR) {
                String tabId = interfaceC1021410cZs.getTabId();
                String strLJIJJLI = C1BTA.LIZIZ.LJIJJLI(tabId);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getTabType tabId:");
                sb.append(tabId);
                sb.append(" tabType:");
                sb.append(strLJIJJLI);
                ALog.i("IMsgReachClientFactory", StringBuilderCache.release(sb));
                if (Intrinsics.areEqual(strLJIJJLI, "homepage_bottom")) {
                    clientEnableTabType = ClientEnableTabType.BOTTOM_BAR;
                } else if (Intrinsics.areEqual(strLJIJJLI, "homepage_home")) {
                    clientEnableTabType = ClientEnableTabType.TOP_BAR;
                } else {
                    clientEnableTabType = null;
                }
                if (clientEnableTabType != interfaceC1021410cZs.LJIIZILJ()) {
                    return false;
                }
                return true;
            }
            return true;
        }

        public static List LIZ(String tabId, ClientEnableTabType enableTabType) {
            Intrinsics.checkNotNullParameter(tabId, "tabId");
            Intrinsics.checkNotNullParameter(enableTabType, "enableTabType");
            if (MsgReachBottomBarCompatibleAB.LIZ()) {
                List<InterfaceC1021410cZs> list = LIZJ.getValue().get(tabId);
                if (list != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list) {
                        InterfaceC1021410cZs interfaceC1021410cZs = (InterfaceC1021410cZs) obj;
                        if (enableTabType == ClientEnableTabType.TOP_AND_BOTTOM_BAR || LIZJ(interfaceC1021410cZs)) {
                            arrayList.add(obj);
                        }
                    }
                    return arrayList;
                }
                return null;
            }
            return LIZJ.getValue().get(tabId);
        }
    }
}
