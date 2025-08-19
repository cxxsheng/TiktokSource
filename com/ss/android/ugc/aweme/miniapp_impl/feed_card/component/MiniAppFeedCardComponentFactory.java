package com.ss.android.ugc.aweme.miniapp_impl.feed_card.component;

import X.C791602wJ;
import X.C791702wK;
import X.InterfaceC1659530tB6;
import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.feed.alien_card.template.BusinessIdModel;
import com.ss.android.ugc.aweme.feed.alien_card.template.type.lynxs.factory.AbsAlienCardFactory;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* loaded from: classes12.dex */
public final class MiniAppFeedCardComponentFactory extends AbsAlienCardFactory {
    public static MiniAppFeedCardComponentFactory LJJ() {
        return new MiniAppFeedCardComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.type.lynxs.factory.AbsAlienCardFactory
    public final void LJIIZILJ() {
    }

    @Override // X.InterfaceC1677240tdf
    public final BusinessIdModel getBusinessId() {
        return BusinessIdModel.MICROAPP;
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.type.lynxs.factory.AbsAlienCardFactory
    public final Map LJIJI(Aweme aweme, InterfaceC1659530tB6 interfaceC1659530tB6) {
        Pair[] pairArr = new Pair[4];
        SettingsManager settingsManager = SettingsManager.getInstance();
        C791702wK c791702wK = C791602wJ.LIZ;
        C791702wK c791702wK2 = (C791702wK) settingsManager.getValueSafely("bdp_feed_card_settings_config", C791702wK.class, c791702wK);
        if (c791702wK2 == null) {
            c791702wK2 = c791702wK;
        }
        pairArr[0] = TuplesKt.to("real_feed_count", Integer.valueOf(c791702wK2.LIZIZ()));
        C791702wK c791702wK3 = (C791702wK) SettingsManager.getInstance().getValueSafely("bdp_feed_card_settings_config", C791702wK.class, c791702wK);
        if (c791702wK3 == null) {
            c791702wK3 = c791702wK;
        }
        pairArr[1] = TuplesKt.to("real_drawer_order", Integer.valueOf(c791702wK3.LIZ()));
        C791702wK c791702wK4 = (C791702wK) SettingsManager.getInstance().getValueSafely("bdp_feed_card_settings_config", C791702wK.class, c791702wK);
        if (c791702wK4 == null) {
            c791702wK4 = c791702wK;
        }
        pairArr[2] = TuplesKt.to("request_feed_count", Integer.valueOf(c791702wK4.LIZIZ()));
        C791702wK c791702wK5 = (C791702wK) SettingsManager.getInstance().getValueSafely("bdp_feed_card_settings_config", C791702wK.class, c791702wK);
        if (c791702wK5 != null) {
            c791702wK = c791702wK5;
        }
        pairArr[3] = TuplesKt.to("request_draw_order", Integer.valueOf(c791702wK.LIZ()));
        return MapsKt__MapsKt.mapOf(pairArr);
    }
}
