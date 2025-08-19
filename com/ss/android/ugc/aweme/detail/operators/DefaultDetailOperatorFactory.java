package com.ss.android.ugc.aweme.detail.operators;

import X.C0G80;
import X.C1405020mYb;
import com.ss.android.ugc.aweme.detail.experiment.JxFeListenEntranceExp;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class DefaultDetailOperatorFactory implements DefaultDetailOperatorService {
    public static volatile DefaultDetailOperatorFactory LIZ;

    public static DefaultDetailOperatorFactory LIZIZ() {
        if (LIZ == null) {
            synchronized (DefaultDetailOperatorFactory.class) {
                if (LIZ == null) {
                    LIZ = new DefaultDetailOperatorFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.detail.operators.DefaultDetailOperatorService
    public final C1405020mYb LIZ(FeedParam param, C0G80 c0g80) {
        Intrinsics.checkNotNullParameter(param, "param");
        if (StringUtilsKt.isNonNullOrEmpty(param.getIds())) {
            if (JxFeListenEntranceExp.LIZ()) {
                return new C1405020mYb(param.getIds(), c0g80);
            }
            return new C1405020mYb(param.getIds());
        }
        if (StringUtilsKt.isNonNullOrEmpty(param.getAid())) {
            if (JxFeListenEntranceExp.LIZ()) {
                return new C1405020mYb(param.getAid(), c0g80);
            }
            return new C1405020mYb(param.getAid());
        }
        return null;
    }
}
