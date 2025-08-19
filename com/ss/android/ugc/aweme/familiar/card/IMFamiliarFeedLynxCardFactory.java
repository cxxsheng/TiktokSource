package com.ss.android.ugc.aweme.familiar.card;

import X.AbstractC1674240tYp;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.familiar.card.IMFamiliarFeedLynxCardFactory;
import com.ss.android.ugc.aweme.feed.alien_card.template.BusinessIdModel;
import com.ss.android.ugc.aweme.feed.alien_card.template.type.lynxs.factory.AbsAlienCardFactory;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.service.RelationService;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class IMFamiliarFeedLynxCardFactory extends AbsAlienCardFactory {
    public static IMFamiliarFeedLynxCardFactory LJJ() {
        return new IMFamiliarFeedLynxCardFactory();
    }

    @Override // X.InterfaceC1677240tdf
    public final BusinessIdModel getBusinessId() {
        return BusinessIdModel.IM_GREET_MIX_CARD;
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.type.lynxs.factory.AbsAlienCardFactory
    public final AbstractC1674240tYp LJIILLIIL() {
        return new AbstractC1674240tYp() { // from class: X.0tbi
            @Override // X.AbstractC1674240tYp
            public final void LJIL(InterfaceC1659530tB6 context) {
                final String str;
                HashMap<String, String> mobParams;
                String aid;
                Intrinsics.checkNotNullParameter(context, "context");
                Aweme aweme = this.a;
                if (aweme != null && (aid = aweme.getAid()) != null) {
                    IMProxy.get().getFeedService().LJIIJ();
                    C2247371Cqy.LIZ.LJJIIZI(aid);
                }
                IMFamiliarFeedLynxCardFactory iMFamiliarFeedLynxCardFactory = this.l;
                final String str2 = this.c;
                Aweme aweme2 = this.a;
                iMFamiliarFeedLynxCardFactory.getClass();
                if (aweme2 != null && (mobParams = aweme2.getMobParams()) != null) {
                    str = mobParams.get("im_greet_single_card_unique_key");
                } else {
                    str = null;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("更新展示次数，uuid = ");
                sb.append(str);
                IMLog.i("FamiliarFeedCardInsertManager", StringBuilderCache.release(sb));
                if (Intrinsics.areEqual(str2, "homepage_familiar")) {
                    IMProxy.get().getFeedService().LJIIJ();
                    C2247371Cqy.LIZ.LJJIIJ(str, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.familiar.card.IMFamiliarFeedLynxCardFactory$updateNextInsertTime$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            RelationService.INSTANCE.recommendService().LJIIJ(str2, str);
                            return Unit.INSTANCE;
                        }
                    });
                }
            }
        };
    }
}
