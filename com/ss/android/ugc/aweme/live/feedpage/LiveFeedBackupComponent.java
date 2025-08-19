package com.ss.android.ugc.aweme.live.feedpage;

import X.C03AO;
import X.C786802vX;
import X.C786902vY;
import X.C8380039b;
import X.InterfaceC1659530tB6;
import X.InterfaceC8381039c;
import android.os.Bundle;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class LiveFeedBackupComponent extends AbsFeedComponent implements InterfaceC8381039c {
    public int j;
    public boolean k;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "LiveFeedBackupComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        C8380039b.LIZ = null;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onResume() {
        super.onResume();
        if (this.k) {
            this.k = false;
            EventBusWrapper.post(new C03AO("action_feed_backup", null));
        }
    }

    @Override // X.InterfaceC8381039c
    public final Room LJJ() {
        Room room;
        List<Aweme> listV3 = this.a.feedDataContext().v3();
        int size = listV3.size();
        int i = this.j + 2;
        while (i < size) {
            Aweme aweme = (Aweme) CollectionsKt___CollectionsKt.getOrNull(listV3, i);
            if (aweme == null) {
                break;
            }
            if (aweme.isLive() && aweme.getLiveRoom() != null && (aweme.getLiveRoom() instanceof Room)) {
                room = (Room) aweme.getLiveRoom();
                break;
            }
            i++;
        }
        room = null;
        i = -1;
        this.k = false;
        C786902vY c786902vY = C786802vX.LIZ;
        if (c786902vY.LIZJ() != 1) {
            if (c786902vY.LIZJ() == 2) {
                Aweme aweme2 = (Aweme) CollectionsKt___CollectionsKt.getOrNull(listV3, i);
                if (aweme2 != null) {
                    this.a.feedDataContext().LJIIJ(aweme2.getAid(), "none");
                }
            } else if (c786902vY.LIZJ() == 3) {
                this.k = true;
                return room;
            }
        }
        return room;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C8380039b.LIZ = this;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        super.onPageSelected(i);
        this.j = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveFeedBackupComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = -1;
    }
}
