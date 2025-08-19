package com.ss.android.ugc.aweme.bizlogic.longpress;

import X.C1083870eCc;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.OptionActionExtension;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction;

/* loaded from: classes18.dex */
public final class NotInterestingFriendActionExtension implements OptionActionExtension {
    public static volatile NotInterestingFriendActionExtension LIZ;

    public static NotInterestingFriendActionExtension LIZIZ() {
        if (LIZ == null) {
            synchronized (NotInterestingFriendActionExtension.class) {
                if (LIZ == null) {
                    LIZ = new NotInterestingFriendActionExtension();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.masklayer2.OptionActionExtension
    public final int actionType() {
        return 102;
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.masklayer2.OptionActionExtension
    public final OptionAction LIZ(C1083870eCc c1083870eCc) {
        ActionsManager actionsManager = c1083870eCc.LIZ;
        if (actionsManager == null) {
            return null;
        }
        return new NotInterestingFriendAction(actionsManager);
    }
}
