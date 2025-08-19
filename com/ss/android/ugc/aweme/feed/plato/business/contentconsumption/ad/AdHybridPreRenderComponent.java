package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.ad;

import X.C14HE;
import X.C21558619In;
import X.C411150FxW;
import X.C920003bv;
import X.InterfaceC1659530tB6;
import android.content.Context;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.playable.feed.service.IPlayableService;
import com.ss.android.ugc.aweme.playable.feed.service.PlayableServiceImpl;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class AdHybridPreRenderComponent extends AbsFeedComponent {
    public int j;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "AdHybridPreRenderComponent";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdHybridPreRenderComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = -10000;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        String aid;
        Context context;
        String aid2;
        long j;
        boolean z;
        super.onPageSelected(i);
        if (i < this.j) {
            return;
        }
        this.j = i;
        Aweme currentItem = this.a.feedDataContext().getCurrentItem();
        if (currentItem != null && (aid = currentItem.getAid()) != null) {
            Map<String, Aweme> map = C411150FxW.LIZ;
            if (map.containsKey(aid)) {
                Aweme aweme = (Aweme) ((LinkedHashMap) map).get(aid);
                map.remove(aid);
                if (aweme == null || (context = getContext()) == null || (aid2 = aweme.getAid()) == null) {
                    return;
                }
                if (this.a.feedDataContext().getCurrentPosition() == 0 && aweme.getPullType() == 0) {
                    j = 1000;
                } else {
                    j = 0;
                }
                IPlayableService iPlayableServiceLJIIIIZZ = PlayableServiceImpl.LJIIIIZZ();
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                Long lValueOf = Long.valueOf(j);
                int i2 = C14HE.LJIIL;
                boolean z2 = C920003bv.LIZ.LJIIIIZZ;
                if (C14HE.LJIIJJI() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                iPlayableServiceLJIIIIZZ.LJ(aid2, context, new C21558619In(null, null, aid2, aweme, awemeRawAdLIZIZ, lValueOf, null, null, z2, z, null, null, null));
            }
        }
    }
}
