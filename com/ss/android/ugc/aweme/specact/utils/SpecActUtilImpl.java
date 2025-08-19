package com.ss.android.ugc.aweme.specact.utils;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.specact.util.ISpecActUtil;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class SpecActUtilImpl implements ISpecActUtil {
    public static volatile SpecActUtilImpl LIZ;

    public static SpecActUtilImpl LIZJ() {
        if (LIZ == null) {
            synchronized (SpecActUtilImpl.class) {
                if (LIZ == null) {
                    LIZ = new SpecActUtilImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.specact.util.ISpecActUtil
    public final long getServerTime() {
        ServerTimeUtil.LIZ.getClass();
        return ServerTimeUtil.LIZ();
    }

    public static ISpecActUtil LIZIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISpecActUtil.class, false);
        if (serviceFromMap != null) {
            return (ISpecActUtil) serviceFromMap;
        }
        return LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.specact.util.ISpecActUtil
    public final boolean LIZ(Long l, Long l2, String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (l != null && l.longValue() != 0 && l2 != null && l2.longValue() != 0) {
            long serverTime = getServerTime();
            if (serverTime >= l.longValue() && serverTime < l2.longValue()) {
                return true;
            }
            return false;
        }
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SpecActUtilImpl inServerTime:");
        sb.append(tag);
        sb.append(" 服务器没有配置时间，允许展示");
        campaignLogger.w("newpendant", StringBuilderCache.release(sb));
        return true;
    }
}
