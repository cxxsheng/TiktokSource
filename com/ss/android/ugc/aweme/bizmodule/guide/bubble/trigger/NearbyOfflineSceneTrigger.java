package com.ss.android.ugc.aweme.bizmodule.guide.bubble.trigger;

import X.C1004000c7n;
import X.C1004730c8y;
import X.C1004820c97;
import X.C786030Uli;
import X.C786050Ulk;
import X.C786060Ull;
import X.InterfaceC786040Ulj;
import X.InterfaceC786070Ulm;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.basicmodule.bytesync.NearbyByteSyncManager;
import com.ss.android.ugc.aweme.feed.struct.LifeMallMessageStruct;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.ugc.aweme.NearbyBubbleStruct;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyOfflineSceneTrigger implements InterfaceC786040Ulj {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 292));

    @Override // X.InterfaceC786040Ulj
    public final void LIZIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // X.InterfaceC786040Ulj
    public final List<InterfaceC786070Ulm> LIZJ() {
        return CollectionsKt__CollectionsJVMKt.listOf(new C786060Ull());
    }

    @Override // X.InterfaceC786040Ulj
    public final boolean LIZLLL(C786060Ull c786060Ull) {
        return C786050Ulk.LIZ(this, c786060Ull);
    }

    @Override // X.InterfaceC786040Ulj
    public final void LIZ(FragmentActivity activity) {
        LifeMallMessageStruct lifeMallMessageStruct;
        Intrinsics.checkNotNullParameter(activity, "activity");
        C1004000c7n c1004000c7n = C1004820c97.LIZ;
        if (c1004000c7n != null) {
            if (C1004820c97.LJI()) {
                c1004000c7n.LIZIZ.setBubbleCacheTrigger("back_to_feed");
                NearbyByteSyncManager nearbyByteSyncManager = NearbyByteSyncManager.LIZ;
                NearbyByteSyncManager.LIZJ(c1004000c7n.LIZIZ, c1004000c7n.LIZLLL);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("消费气泡缓存: ");
                C1004000c7n c1004000c7n2 = C1004820c97.LIZ;
                LifeMallMessageStruct lifeMallMessageStruct2 = null;
                if (c1004000c7n2 != null) {
                    lifeMallMessageStruct = c1004000c7n2.LIZJ;
                } else {
                    lifeMallMessageStruct = null;
                }
                sb.append(C1004820c97.LIZLLL(lifeMallMessageStruct));
                String strRelease = StringBuilderCache.release(sb);
                C1004000c7n c1004000c7n3 = C1004820c97.LIZ;
                if (c1004000c7n3 != null) {
                    lifeMallMessageStruct2 = c1004000c7n3.LIZJ;
                }
                C1004820c97.LIZJ(strRelease, "消费气泡缓存", C1004820c97.LIZLLL(lifeMallMessageStruct2));
                return;
            }
            C1004820c97.LIZIZ();
        }
    }

    @Override // X.InterfaceC786040Ulj
    public final C786030Uli LJ(FragmentActivity activity, C786060Ull scene) {
        C1004000c7n c1004000c7n;
        String str;
        String str2;
        int iIntValue;
        Integer priority;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(scene, "scene");
        C786030Uli c786030Uli = null;
        if (C1004820c97.LJI() && (c1004000c7n = C1004820c97.LIZ) != null) {
            NearbyBubbleStruct nearbyTabBubble = c1004000c7n.LIZJ.getNearbyTabBubble();
            if (nearbyTabBubble != null) {
                str = nearbyTabBubble.guideDsl;
            } else {
                str = null;
            }
            if (StringUtilsKt.isNonNullOrEmpty(str)) {
                NearbyBubbleStruct nearbyTabBubble2 = c1004000c7n.LIZJ.getNearbyTabBubble();
                if (nearbyTabBubble2 != null) {
                    str2 = nearbyTabBubble2.guideDsl;
                } else {
                    str2 = null;
                }
                NearbyGeneralBubbleStruct nearbyGeneralBubbleStructLJ = C1004730c8y.LJ(str2);
                if (!C1004730c8y.LIZIZ(nearbyGeneralBubbleStructLJ) || !C1004730c8y.LIZ(nearbyGeneralBubbleStructLJ)) {
                    return null;
                }
                if (nearbyGeneralBubbleStructLJ != null && (priority = nearbyGeneralBubbleStructLJ.getPriority()) != null) {
                    iIntValue = priority.intValue();
                } else {
                    iIntValue = 11000;
                }
                c786030Uli = new C786030Uli(iIntValue, this);
            }
        }
        return c786030Uli;
    }
}
