package com.ss.android.ugc.aweme.closefriends.colorring.common;

import X.C1853130yDM;
import X.C194921117s;
import X.InterfaceC1789650wYy;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.closefriends.colorring.BaseColorRingStatusManager;
import com.ss.android.ugc.aweme.closefriends.colorring.ColorRingScene;
import com.ss.android.ugc.aweme.closefriends.colorring.SkylightColorRingInfo;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class SkylightColorRingStrategy implements InterfaceC1789650wYy {
    public static final SkylightColorRingStrategy LIZ = new SkylightColorRingStrategy();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(102));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(103));

    @Override // X.InterfaceC1789650wYy
    public final List<ColorRingScene> LIZJ() {
        return CollectionsKt__CollectionsJVMKt.listOf(ColorRingScene.SKY_LINE);
    }

    @Override // X.InterfaceC1789650wYy
    public final int LIZIZ(C1853130yDM c1853130yDM) {
        if (!(c1853130yDM instanceof SkylightColorRingInfo)) {
            return 0;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getColorRingStyle info = ");
        sb.append(c1853130yDM);
        ALog.d("SkylightMomentColorRingStrategy", StringBuilderCache.release(sb));
        SkylightColorRingInfo skylightColorRingInfo = (SkylightColorRingInfo) c1853130yDM;
        if (skylightColorRingInfo.LJIIIIZZ || !MomentService.INSTANCE.LIZJ() || !C194921117s.LIZIZ.LJIIJ()) {
            return 0;
        }
        Integer num = skylightColorRingInfo.LJ;
        int type = SkylightColorRingInfo.TopWindowType.CloseFriend.getType();
        if (num != null && num.intValue() == type) {
            if (!Intrinsics.areEqual(skylightColorRingInfo.LJII, Boolean.TRUE)) {
                return ((BaseColorRingStatusManager) LIZIZ.getValue()).LJI();
            }
            return 2;
        }
        if (CollectionsKt___CollectionsKt.contains(CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(SkylightColorRingInfo.TopWindowType.PastMemory.getType()), Integer.valueOf(SkylightColorRingInfo.TopWindowType.UserVirtual.getType()), Integer.valueOf(SkylightColorRingInfo.TopWindowType.PromoteInfo.getType())}), skylightColorRingInfo.LJ)) {
            if (Intrinsics.areEqual(skylightColorRingInfo.LJFF, Boolean.FALSE) || Intrinsics.areEqual(skylightColorRingInfo.LJI, Boolean.TRUE)) {
                return 1;
            }
            return 2;
        }
        BaseColorRingStatusManager baseColorRingStatusManager = (BaseColorRingStatusManager) LIZIZ.getValue();
        String str = skylightColorRingInfo.LIZ;
        if (str == null) {
            str = "";
        }
        return baseColorRingStatusManager.LJFF(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00db  */
    @Override // X.InterfaceC1789650wYy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1877290yqK LIZ(X.C1853130yDM r17) {
        /*
            Method dump skipped, instructions count: 336
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.closefriends.colorring.common.SkylightColorRingStrategy.LIZ(X.0yDM):X.0yqK");
    }
}
