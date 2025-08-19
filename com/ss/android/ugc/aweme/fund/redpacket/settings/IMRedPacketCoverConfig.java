package com.ss.android.ugc.aweme.fund.redpacket.settings;

import X.C1748690vUu;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.draft.model.DataTransferHelperKt;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketConfig;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketCoverConfig;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

@SettingsKey("im_red_packet_cover_config")
/* loaded from: classes17.dex */
public final class IMRedPacketCoverConfig {

    @Group(isDefault = true)
    public static final RedPacketConfig LIZ = new RedPacketConfig(null, null, null, null, null, null, null, "aweme://lynxview/?hide_nav_bar=1&trans_status_bar=1&block_back_press=1&surl=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F10181%2Fgecko%2Fresource%2Ffe_lynx_redpacket%2Fsend-page%2Ftemplate.js&status_font_mode=light", null, true, null, "aweme://lynxview/?hide_nav_bar=1&trans_status_bar=1&status_font_mode=dark&block_back_press=0&surl=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F10181%2Fgecko%2Fresource%2Ffe_lynx_redpacket%2Fsplit-bill-payment%2Ftemplate.js", "aweme://lynxview/?hide_nav_bar=1&trans_status_bar=1&status_font_mode=dark&block_back_press=0&surl=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F10181%2Fgecko%2Fresource%2Ffe_lynx_redpacket%2Fsplit-bill-create%2Ftemplate.js", "aweme://lynxview_popup/?url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F10181%2Fgecko%2Fresource%2Ffe_lynx_redpacket_prior%2Fspring-send-page-mango%2Ftemplate.js&height_percent=100&width_percent=100&gravity=bottom&block_back_press=0&mask_bg_color=00000033&enable_prefetch=1&im_block_inner_push=1&user_domain_storage_keys=lynx_red_packet_mango_select_cover&ab_params=redpacket_lynx_config&loader_name=forest&hide_status_bar=1&thread_strategy=2&enable_code_cache=1&group=-1");
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(570));

    public static RedPacketConfig LIZ() {
        return (RedPacketConfig) LIZIZ.getValue();
    }

    @JvmStatic
    public static final String LIZLLL() {
        return LIZ().getSendRedPacketLynxSchema();
    }

    @JvmStatic
    public static final String LIZJ() {
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        List<RedPacketCoverConfig> coverConfigList = LIZ().getCoverConfigList();
        if (coverConfigList != null) {
            Iterator<T> it = coverConfigList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                RedPacketCoverConfig redPacketCoverConfig = (RedPacketCoverConfig) it.next();
                if (C1748690vUu.LIZ(redPacketCoverConfig.getAvailableDuration())) {
                    String availableDuration = redPacketCoverConfig.getAvailableDuration();
                    Intrinsics.checkNotNull(availableDuration);
                    List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) availableDuration, new String[]{"_"}, false, 0, 6, (Object) null);
                    if (listSplit$default.size() >= 2 && jCurrentTimeMillis >= DataTransferHelperKt.LJFF((String) listSplit$default.get(0)) && jCurrentTimeMillis < DataTransferHelperKt.LJFF((String) listSplit$default.get(1))) {
                        String configId = redPacketCoverConfig.getConfigId();
                        if (configId == null) {
                            break;
                        }
                        return configId;
                    }
                }
            }
        }
        return "";
    }

    @JvmStatic
    public static final RedPacketCoverConfig LIZIZ(String str) {
        List<RedPacketCoverConfig> coverConfigList;
        Object obj = null;
        if (!C1748690vUu.LIZ(str) || (coverConfigList = LIZ().getCoverConfigList()) == null) {
            return null;
        }
        Iterator<T> it = coverConfigList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(((RedPacketCoverConfig) next).getConfigId(), str)) {
                obj = next;
                break;
            }
        }
        return (RedPacketCoverConfig) obj;
    }
}
