package com.bytedance.android.livesdk.vscore_impl.component.tabs.popup;

import X.C1621630sBy;
import Y.AComparatorS57S0000000_3;
import android.os.Handler;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.vscore_impl.component.tabs.LivePagerTabsStrip;
import com.bytedance.android.livesdkapi.depend.model.live.vs.MultiTab;
import com.bytedance.ies.utility.SharedPrefHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes34.dex */
public final class MultiTabBubbleManager {
    public static LinkedList<MultiTab.Bubble> LIZ;
    public static MultiTabBubbleManager$showBubble$2$1 LIZJ;
    public static WeakReference<LivePagerTabsStrip> LIZLLL;
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(373));
    public static final Map<Long, Boolean> LJ = new LinkedHashMap();

    public static void LIZIZ(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        ALogger.d("MultiTabBubbleManager", message);
    }

    public static boolean LIZ(long j) {
        return Intrinsics.areEqual(((LinkedHashMap) LJ).get(Long.valueOf(j)), Boolean.TRUE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [com.bytedance.android.livesdk.vscore_impl.component.tabs.popup.MultiTabBubbleManager$showBubble$2$1, java.lang.Runnable] */
    public static void LIZJ(List list, LivePagerTabsStrip livePagerTabsStrip) {
        String string;
        final MultiTab.Bubble bubblePollFirst;
        boolean z;
        LinkedList<MultiTab.Bubble> linkedList;
        LIZIZ("try to show bubble");
        if (livePagerTabsStrip != null) {
            LIZLLL = new WeakReference<>(livePagerTabsStrip);
        }
        WeakReference<LivePagerTabsStrip> weakReference = LIZLLL;
        if (weakReference != null && weakReference.get() != null) {
            if (LIZ == null) {
                if (list != null && list.isEmpty()) {
                    linkedList = null;
                } else {
                    linkedList = new LinkedList<>();
                    if (list != null) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            MultiTab.TabItem tabItem = (MultiTab.TabItem) it.next();
                            MultiTab.Bubble bubble = tabItem.getBubble();
                            if (bubble != null && bubble.getSwitch() == 1) {
                                bubble.setShowTabId(tabItem.getTabId());
                                linkedList.add(bubble);
                            }
                        }
                    }
                    if (linkedList.size() > 1) {
                        CollectionsKt__MutableCollectionsJVMKt.sortWith(linkedList, new AComparatorS57S0000000_3(14));
                    }
                }
                LIZ = linkedList;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("try to show bubble bubbleQueue is");
            LinkedList<MultiTab.Bubble> linkedList2 = LIZ;
            if (linkedList2 != null) {
                string = linkedList2.toString();
            } else {
                string = null;
            }
            sb.append(string);
            LIZIZ(StringBuilderCache.release(sb));
            LinkedList<MultiTab.Bubble> linkedList3 = LIZ;
            if (linkedList3 != null && (bubblePollFirst = linkedList3.pollFirst()) != null) {
                SharedPrefHelper sharedPrefHelperLIZIZ = SharedPrefHelper.LIZIZ(C1621630sBy.LJI());
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("live.key.KEY_LIVE_VS_MULTITAB_BUBBLE");
                sb2.append(bubblePollFirst.getBubbleId());
                if (sharedPrefHelperLIZIZ.LJFF(StringBuilderCache.release(sb2), -1) == -1) {
                    z = true;
                } else {
                    z = false;
                }
                if (bubblePollFirst.getSwitch() != 0 && z) {
                    String bubbleText = bubblePollFirst.getBubbleText();
                    if (bubbleText != null && !StringsKt__StringsKt.isBlank(bubbleText)) {
                        ?? r5 = new Runnable() { // from class: com.bytedance.android.livesdk.vscore_impl.component.tabs.popup.MultiTabBubbleManager$showBubble$2$1
                            public CallbackRunnable _d_p;

                            /* JADX WARN: Removed duplicated region for block: B:34:0x0137  */
                            @Override // java.lang.Runnable
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final void run() {
                                /*
                                    Method dump skipped, instructions count: 365
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.vscore_impl.component.tabs.popup.MultiTabBubbleManager$showBubble$2$1.run():void");
                            }
                        };
                        LIZJ = r5;
                        ((Handler) LIZIZ.getValue()).postDelayed(r5, bubblePollFirst.getDelay() * 1000);
                        return;
                    } else {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("try to show bubble pollFirst ");
                        sb3.append(bubblePollFirst);
                        sb3.append(" abandon because bubbleText is empty");
                        LIZIZ(StringBuilderCache.release(sb3));
                        LIZJ(null, null);
                        return;
                    }
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("try to show bubble pollFirst ");
                sb4.append(bubblePollFirst);
                sb4.append(" abandon because switch:");
                sb4.append(bubblePollFirst.getSwitch());
                sb4.append(",canshow:");
                sb4.append(z);
                LIZIZ(StringBuilderCache.release(sb4));
                LIZJ(null, null);
                return;
            }
            LIZIZ("try to show bubble abandon because bubbleQueue is empty");
            return;
        }
        LIZIZ("try to show bubble fail because pagerTabRef is null");
    }
}
