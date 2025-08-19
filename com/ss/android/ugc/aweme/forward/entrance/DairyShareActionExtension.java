package com.ss.android.ugc.aweme.forward.entrance;

import X.C1083870eCc;
import X.C1093470eS6;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.OptionActionExtension;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction;

/* loaded from: classes18.dex */
public final class DairyShareActionExtension implements OptionActionExtension {
    public static volatile DairyShareActionExtension LIZ;

    public static DairyShareActionExtension LIZIZ() {
        if (LIZ == null) {
            synchronized (DairyShareActionExtension.class) {
                if (LIZ == null) {
                    LIZ = new DairyShareActionExtension();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.masklayer2.OptionActionExtension
    public final int actionType() {
        return 100;
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.masklayer2.OptionActionExtension
    public final OptionAction LIZ(C1083870eCc c1083870eCc) {
        ActionsManager actionsManager = c1083870eCc.LIZ;
        if (actionsManager == null) {
            return null;
        }
        return new C1093470eS6(actionsManager, c1083870eCc.LIZIZ);
    }
}
