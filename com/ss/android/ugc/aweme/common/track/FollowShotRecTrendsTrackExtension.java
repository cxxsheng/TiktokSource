package com.ss.android.ugc.aweme.common.track;

import X.C03AH;
import X.C03B7;
import X.C03VT;
import X.C21621719cq;
import X.C928210a9Y;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FollowShotRecTrendsTrackExtension implements IExtendTrackExtension {
    public static volatile FollowShotRecTrendsTrackExtension LIZ;

    public static FollowShotRecTrendsTrackExtension LIZJ() {
        if (LIZ == null) {
            synchronized (FollowShotRecTrendsTrackExtension.class) {
                if (LIZ == null) {
                    LIZ = new FollowShotRecTrendsTrackExtension();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension
    public final boolean LIZIZ(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Set<String> set = C03VT.LIZIZ;
        return C03VT.LIZIZ.contains(eventName);
    }

    @Override // com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension
    public final void LIZ(String eventName, C03B7 params, C03AH contextGetter) {
        String strLJIIIIZZ;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(contextGetter, "contextGetter");
        C928210a9Y c928210a9Y = (C928210a9Y) contextGetter.get(C928210a9Y.class);
        if (c928210a9Y != null) {
            strLJIIIIZZ = C21621719cq.LJIIIIZZ(c928210a9Y.LIZ.getVideoItemParams());
        } else {
            C03VT c03vt = (C03VT) contextGetter.get(C03VT.class);
            if (c03vt != null) {
                strLJIIIIZZ = c03vt.LIZ;
            } else {
                strLJIIIIZZ = null;
            }
        }
        CommonUtilsKt.LIZ(params, strLJIIIIZZ);
    }
}
