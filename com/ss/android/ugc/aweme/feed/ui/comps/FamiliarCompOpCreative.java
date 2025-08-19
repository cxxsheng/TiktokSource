package com.ss.android.ugc.aweme.feed.ui.comps;

import X.C039Y;
import X.C039Z;
import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.feed.event.DeleteAwemeEvent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes12.dex */
public final class FamiliarCompOpCreative extends FamiliarAbsComp {
    @Override // com.ss.android.ugc.aweme.feed.ui.comps.FamiliarAbsComp
    public final boolean LJLJI() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FamiliarCompOpCreative";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FamiliarCompOpCreative(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onDeleteFamiliarPromotePublishFeedEvent(C039Y event) {
        Object next;
        Intrinsics.checkNotNullParameter(event, "event");
        Iterator<T> it = this.a.feedDataContext().v3().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                String promotePublishType = ((Aweme) next).getPromotePublishType();
                if (promotePublishType != null && promotePublishType.length() != 0) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Aweme aweme = (Aweme) next;
        if (aweme == null) {
            return;
        }
        EventBusWrapper.post(new DeleteAwemeEvent(aweme, "homepage_familiar", "FamiliarFullFeedFragmentPanel.onDeleteFamiliarPromotePublishFeedEvent"));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onDeleteFamiliarStickerCardFeedEvent(C039Z event) {
        Object next;
        Intrinsics.checkNotNullParameter(event, "event");
        Iterator<T> it = this.a.feedDataContext().v3().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((Aweme) next).getAwemeType() == 4008) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Aweme aweme = (Aweme) next;
        if (aweme == null) {
            return;
        }
        EventBusWrapper.post(new DeleteAwemeEvent(aweme, "homepage_familiar", "FamiliarFullFeedFragmentPanel.onDeleteFamiliarStickerCardFeedEvent"));
    }
}
