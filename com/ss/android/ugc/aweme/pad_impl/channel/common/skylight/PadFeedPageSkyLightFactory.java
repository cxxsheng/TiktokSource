package com.ss.android.ugc.aweme.pad_impl.channel.common.skylight;

import X.C1021100cZN;
import X.C19251410Dd;
import X.C19251910Di;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.pad_impl.channel.child.skylight.custom_view.PadChildrenSkyView;
import com.ss.android.ugc.aweme.pad_impl.channel.common.skylight.data.PadSkyLightProviderType;
import com.ss.android.ugc.aweme.pad_impl.channel.game.skylight.custom_view.PadGameSkyViewNew;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class PadFeedPageSkyLightFactory {
    public static final /* synthetic */ int LIZ = 0;

    public static C19251410Dd LIZ(String tabId, C19251910Di skyLightConfig, String enterFrom) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(skyLightConfig, "skyLightConfig");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Integer numLIZJ = skyLightConfig.LIZJ();
        int value = PadSkyLightProviderType.LYNX_SKYLIGHT.getValue();
        if (numLIZJ != null && numLIZJ.intValue() == value) {
            if (skyLightConfig.LIZ() == null) {
                C1021100cZN.LIZ(-2, tabId, "full feed page,hybrid skylight with empty schema");
            }
            String strLIZ = skyLightConfig.LIZ();
            if (strLIZ != null) {
                Integer numLJ = skyLightConfig.LJ();
                int iIntValue2 = -1;
                if (numLJ != null) {
                    iIntValue = numLJ.intValue();
                } else {
                    iIntValue = -1;
                }
                Integer numValueOf = Integer.valueOf(iIntValue);
                Integer numLIZLLL = skyLightConfig.LIZLLL();
                if (numLIZLLL != null) {
                    iIntValue2 = numLIZLLL.intValue();
                }
                return new C19251410Dd(tabId, strLIZ, null, AFLambdaS336S0000000_38.get$arr$(462), null, true, null, new Pair(numValueOf, Integer.valueOf(iIntValue2)), 172);
            }
            return null;
        }
        int value2 = PadSkyLightProviderType.NATIVE_SKYLIGHT.getValue();
        if (numLIZJ != null && numLIZJ.intValue() == value2) {
            String strLIZIZ = skyLightConfig.LIZIZ();
            if (Intrinsics.areEqual(strLIZIZ, "pad_game_skylight")) {
                return new C19251410Dd(tabId, null, "game_channel_skylight_background.png", AFLambdaS336S0000000_38.get$arr$(463), enterFrom, true, PadGameSkyViewNew.class, null, 262);
            }
            if (Intrinsics.areEqual(strLIZIZ, "pad_children_skylight")) {
                return new C19251410Dd(tabId, null, "pad_children_sky_background.webp", AFLambdaS336S0000000_38.get$arr$(464), enterFrom, true, PadChildrenSkyView.class, null, 262);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("full feed page,native skylight with unknown type:");
            sb.append(skyLightConfig.LIZIZ());
            C1021100cZN.LIZ(-2, tabId, StringBuilderCache.release(sb));
            return null;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("full feed page,unknown skylight provider type:");
        sb2.append(skyLightConfig.LIZJ());
        C1021100cZN.LIZ(-2, tabId, StringBuilderCache.release(sb2));
        return null;
    }
}
