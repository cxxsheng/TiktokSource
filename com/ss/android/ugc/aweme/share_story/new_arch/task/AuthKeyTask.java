package com.ss.android.ugc.aweme.share_story.new_arch.task;

import X.AbstractC753930Tb2;
import X.C0LAA;
import X.C0R93;
import X.C0T42;
import X.C1382910lyw;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.services.share_story.new_arch.ShareDataInput;
import java.util.Iterator;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class AuthKeyTask extends AbstractC753930Tb2 {
    @Override // X.AbstractC753930Tb2
    public final void LIZJ(C0T42 args, C0R93 nodeCallback) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        Iterator<T> it = args.LIZ.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (next instanceof ShareDataInput) {
                if (next != null) {
                    Aweme aweme = ((ShareDataInput) next).getAweme();
                    C0LAA.LIZIZ(aweme.getAid(), null, "AuthKeyTask", "[start]", false);
                    C1382910lyw.LJI(new ALambdaS485S0200000_12(aweme, nodeCallback, 274), new ALambdaS485S0200000_12(aweme, nodeCallback, 275), false);
                    return;
                }
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.services.share_story.new_arch.ShareDataInput");
    }
}
