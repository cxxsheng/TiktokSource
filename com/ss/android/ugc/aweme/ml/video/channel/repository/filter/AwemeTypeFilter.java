package com.ss.android.ugc.aweme.ml.video.channel.repository.filter;

import X.C1B47;
import X.C21331418Td;
import X.C3293019k;
import X.C942350aWM;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class AwemeTypeFilter implements IDataFilter {
    public static volatile AwemeTypeFilter LIZ;

    public static AwemeTypeFilter LIZJ() {
        if (LIZ == null) {
            synchronized (AwemeTypeFilter.class) {
                if (LIZ == null) {
                    LIZ = new AwemeTypeFilter();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.filter.IDataFilter
    public final boolean isMeetCondition(Aweme source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return true;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.filter.IDataFilter
    public final List<String> LIZIZ() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"0", ProfileManager.VERSION});
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.filter.IDataFilter
    public final boolean LIZ(Aweme source) {
        boolean z;
        Intrinsics.checkNotNullParameter(source, "source");
        if (source.chanFeedVideo != null) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AwemeTypeFilter, filter aweme id = ");
            sb.append(source.getAid());
            sb.append(", aweme type = ");
            sb.append(source.getAwemeType());
            sb.append(", chanfeed = null");
            String strRelease = StringBuilderCache.release(sb);
            EnsureManager.ensureNotReachHere(strRelease);
            C21331418Td.LIZIZ(strRelease);
        } else {
            if (C3293019k.LIZIZ.contains(Integer.valueOf(source.getAwemeType()))) {
                return false;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("AwemeTypeFilter, filter aweme id = ");
            sb2.append(source.getAid());
            sb2.append(", aweme type = ");
            sb2.append(source.getAwemeType());
            String strRelease2 = StringBuilderCache.release(sb2);
            EnsureManager.ensureNotReachHere(strRelease2);
            C21331418Td.LIZIZ(strRelease2);
        }
        if (C942350aWM.LJ(source) || source.getAwemeType() == 145) {
            return false;
        }
        C1B47.LIZ(5, null, source.getAid());
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("DataFilterManager: AwemeTypeFilter , ");
        sb3.append(source.getAid());
        C21331418Td.LIZIZ(StringBuilderCache.release(sb3));
        return true;
    }
}
