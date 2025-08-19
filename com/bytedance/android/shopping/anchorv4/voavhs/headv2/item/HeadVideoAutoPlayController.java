package com.bytedance.android.shopping.anchorv4.voavhs.headv2.item;

import X.C331160Crn;
import X.InterfaceC330420Cqb;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.utils.ThreadUtilKt;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.shopping.anchorv4.dto.base.VideoModel;
import com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class HeadVideoAutoPlayController {
    public static Long LIZJ;
    public static volatile boolean LJ;
    public static volatile boolean LJFF;
    public static final boolean LJI;
    public static final HeadVideoAutoPlayController LIZ = new HeadVideoAutoPlayController();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(332));
    public static final LinkedList<Long> LIZLLL = new LinkedList<>();

    public static void LJ() {
        ThreadUtilKt.LIZ(AFLambdaS303S0000000_7.get$arr$(333));
    }

    static {
        boolean z = true;
        if (ECSettingKeys.getPDP_HEAD_VIDEO_AUTO_PLAY() != 1) {
            boolean z2 = C331160Crn.LIZ;
            if (!C331160Crn.LIZ) {
                z = false;
            }
        }
        LJI = z;
    }

    public final synchronized void LIZJ() {
        if (LJI && !LJ && !LJFF) {
            LIZLLL("start load records");
            LJFF = true;
            ThreadUtilKt.LIZ(AFLambdaS303S0000000_7.get$arr$(331));
        }
    }

    public static void LIZLLL(String str) {
        if (ECAppInfoService.INSTANCE.isLocalTest()) {
            ECLogService.INSTANCE.tag("PdpHeadAutoPlay").i(str);
        }
    }

    public static boolean LIZIZ(InterfaceC330420Cqb headAbility) {
        Intrinsics.checkNotNullParameter(headAbility, "headAbility");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call canAutoPlay: isEnableAutoPlay=");
        boolean z = LJI;
        sb.append(z);
        sb.append(" hasLoadedRecordsFromDisk=");
        sb.append(LJ);
        LIZLLL(StringBuilderCache.release(sb));
        if (!z || !headAbility.LQ() || headAbility.It()) {
            return false;
        }
        if ((!C331160Crn.LIZ && headAbility.iR()) || !NetworkUtils.isWifi(headAbility.getContext()) || !LJ) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long l = LIZJ;
        if (l != null) {
            if (jCurrentTimeMillis - l.longValue() <= 259200000) {
                return false;
            }
            LIZJ = null;
            LIZLLL.clear();
            LJ();
            return true;
        }
        Long l2 = (Long) CollectionsKt___CollectionsKt.getOrNull(LIZLLL, 5);
        if (l2 != null && jCurrentTimeMillis - l2.longValue() <= 86400000) {
            return false;
        }
        return true;
    }

    public static String LIZ(VideoModel videoModel, InterfaceC330420Cqb interfaceC330420Cqb) {
        String promotionId;
        StringBuilder sb = StringBuilderCache.get();
        CommonMeta commonMetaBl1 = interfaceC330420Cqb.getAnchorV4VM().bl1();
        if (commonMetaBl1 != null) {
            promotionId = commonMetaBl1.getPromotionId();
        } else {
            promotionId = null;
        }
        sb.append(promotionId);
        sb.append('_');
        sb.append(videoModel.getVid());
        return StringBuilderCache.release(sb);
    }
}
