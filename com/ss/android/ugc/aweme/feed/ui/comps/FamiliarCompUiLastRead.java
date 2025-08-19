package com.ss.android.ugc.aweme.feed.ui.comps;

import X.C1023480cdD;
import X.C1023760cdf;
import X.C1025110cfq;
import X.C1044620dBJ;
import X.InterfaceC1023790cdi;
import X.InterfaceC1659530tB6;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.familiar.param.FTFeedCRUDScene;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.exp.FTFeedOptExp;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes17.dex */
public final class FamiliarCompUiLastRead extends FamiliarAbsComp {
    @Override // com.ss.android.ugc.aweme.feed.ui.comps.FamiliarAbsComp
    public final boolean LJLJI() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FamiliarCompUiLastRead";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FamiliarCompUiLastRead(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onReachLastReadEvent(C1023760cdf event) {
        List<FamiliarFeed> listH60;
        Intrinsics.checkNotNullParameter(event, "event");
        Fragment fragment = getFragment();
        if (fragment != null && C1044620dBJ.LJJJJJ(fragment) && event.LIZ == 0 && event.LIZIZ == 0) {
            if (FTFeedOptExp.LIZ()) {
                C1023480cdD c1023480cdDLJLIL = LJLIL();
                if (c1023480cdDLJLIL != null) {
                    listH60 = c1023480cdDLJLIL.H60(FTFeedCRUDScene.FAMILIAR_COMP_UI_LAST_READ);
                } else {
                    return;
                }
            } else {
                InterfaceC1023790cdi interfaceC1023790cdiLIZJ = C1025110cfq.LIZJ();
                if (interfaceC1023790cdiLIZJ != null) {
                    listH60 = interfaceC1023790cdiLIZJ.H60(FTFeedCRUDScene.FAMILIAR_COMP_UI_LAST_READ);
                } else {
                    return;
                }
            }
            if (listH60 != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : listH60) {
                    if (((BaseFlowFeed) obj).getFeedType() == 65297) {
                        arrayList.add(obj);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    FamiliarFeed familiarFeed = (FamiliarFeed) it.next();
                    if ((familiarFeed instanceof FamiliarFeed) && familiarFeed != null) {
                        familiarFeed.f9799m = true;
                    }
                }
            }
        }
    }
}
