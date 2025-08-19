package com.ss.android.ugc.aweme.privacy.longpress;

import X.C1083870eCc;
import X.C19302310Ws;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.OptionActionExtension;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction;

/* loaded from: classes18.dex */
public final class NotSeeHimActionExtension implements OptionActionExtension {
    public static volatile NotSeeHimActionExtension LIZ;

    public static NotSeeHimActionExtension LIZIZ() {
        if (LIZ == null) {
            synchronized (NotSeeHimActionExtension.class) {
                if (LIZ == null) {
                    LIZ = new NotSeeHimActionExtension();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.masklayer2.OptionActionExtension
    public final int actionType() {
        return 103;
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.masklayer2.OptionActionExtension
    public final OptionAction LIZ(C1083870eCc c1083870eCc) {
        ActionsManager actionsManager = c1083870eCc.LIZ;
        if (actionsManager == null) {
            return null;
        }
        return new C19302310Ws(actionsManager);
    }
}
