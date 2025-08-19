package com.ss.android.ugc.aweme.familiar.notice.beat;

import X.C00DO;
import X.C1D5L;
import X.C1D5N;
import X.C1D69;
import X.C1D6T;
import com.bytedance.ies.beat.api.BeatId;
import com.bytedance.ies.beat.core.AbsBeat;
import com.bytedance.ies.beat.core.RuleFactoryKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.familiar.notice.utils.FamiliarUnreadAvatarRequestHelper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;

@BeatId("slide_enter_familiar_request_dot_beat")
/* loaded from: classes44.dex */
public final class SlideEnterFamiliarRequestDotBeat extends AbsBeat {
    public static final SlideEnterFamiliarRequestDotBeat LJ;
    public static final Map<String, Integer> LJFF;
    public static final Lazy LJI;

    public SlideEnterFamiliarRequestDotBeat() {
        super(C1D6T.LIZ(true));
    }

    @Override // com.bytedance.ies.beat.core.AbsBeat
    public final C1D69 LIZ() {
        return (C1D69) LJI.getValue();
    }

    static {
        SlideEnterFamiliarRequestDotBeat slideEnterFamiliarRequestDotBeat = new SlideEnterFamiliarRequestDotBeat();
        LJ = slideEnterFamiliarRequestDotBeat;
        LJFF = new LinkedHashMap();
        LJI = RuleFactoryKt.LIZ(slideEnterFamiliarRequestDotBeat, "request_limit", new C1D5N(1), AFLambdaS407S0000000_48.get$arr$(27));
    }

    public final boolean LJ() {
        int iIntValue;
        boolean z;
        Integer num = (Integer) ((LinkedHashMap) LJFF).get(AccountProxyService.userService().getCurUserId());
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        if (iIntValue >= C00DO.LIZ) {
            z = true;
        } else {
            z = false;
        }
        boolean zLIZIZ = LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestedLimitFromBoot=");
        sb.append(z);
        sb.append(", isAvailable=");
        sb.append(zLIZIZ);
        String strRelease = StringBuilderCache.release(sb);
        FamiliarUnreadAvatarRequestHelper familiarUnreadAvatarRequestHelper = FamiliarUnreadAvatarRequestHelper.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("SlideEnterFamiliarRequestDotBeat: ");
        sb2.append(strRelease);
        String strRelease2 = StringBuilderCache.release(sb2);
        familiarUnreadAvatarRequestHelper.getClass();
        FamiliarUnreadAvatarRequestHelper.LJFF(strRelease2);
        if (!zLIZIZ || z) {
            return false;
        }
        return true;
    }

    public final void LJFF() {
        int iIntValue;
        ((C1D5L) LJI.getValue()).trigger();
        String curUserId = AccountProxyService.userService().getCurUserId();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("trigger, uid=");
        sb.append(curUserId);
        String strRelease = StringBuilderCache.release(sb);
        FamiliarUnreadAvatarRequestHelper familiarUnreadAvatarRequestHelper = FamiliarUnreadAvatarRequestHelper.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("SlideEnterFamiliarRequestDotBeat: ");
        sb2.append(strRelease);
        String strRelease2 = StringBuilderCache.release(sb2);
        familiarUnreadAvatarRequestHelper.getClass();
        FamiliarUnreadAvatarRequestHelper.LJFF(strRelease2);
        if (StringExtKt.isNotNullOrEmpty(curUserId)) {
            Map<String, Integer> map = LJFF;
            Integer num = (Integer) ((LinkedHashMap) map).get(curUserId);
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            map.put(curUserId, Integer.valueOf(iIntValue + 1));
        }
    }
}
