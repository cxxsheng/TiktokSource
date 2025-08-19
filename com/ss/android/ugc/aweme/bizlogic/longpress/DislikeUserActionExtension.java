package com.ss.android.ugc.aweme.bizlogic.longpress;

import X.C1083870eCc;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.OptionActionExtension;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction;

/* loaded from: classes18.dex */
public final class DislikeUserActionExtension implements OptionActionExtension {
    public static volatile DislikeUserActionExtension LIZ;

    public static DislikeUserActionExtension LIZIZ() {
        if (LIZ == null) {
            synchronized (DislikeUserActionExtension.class) {
                if (LIZ == null) {
                    LIZ = new DislikeUserActionExtension();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.masklayer2.OptionActionExtension
    public final int actionType() {
        return 101;
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.masklayer2.OptionActionExtension
    public final OptionAction LIZ(C1083870eCc c1083870eCc) {
        ActionsManager actionsManager = c1083870eCc.LIZ;
        if (actionsManager == null) {
            return null;
        }
        return new DislikeUserAction(actionsManager);
    }
}
