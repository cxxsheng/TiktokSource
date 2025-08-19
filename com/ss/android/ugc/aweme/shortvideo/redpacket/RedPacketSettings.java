package com.ss.android.ugc.aweme.shortvideo.redpacket;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.social.ISocialBrandService;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;

@SettingsKey("tools_red_packet_settings")
/* loaded from: classes11.dex */
public final class RedPacketSettings {

    @Group(isDefault = true, value = "default")
    public static final RedPacketDefaultSettings LIZ = new RedPacketDefaultSettings(false, ISocialBrandService.DefaultImpls.replaceBrand$default(IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).socialBrandService(), "发{social_brand}，邀朋友领红包", (Map) null, 2, (Object) null), "sslocal://polaris/proxy?scene_key=pitaya_send_pop&ug_activity_id=open_microgame", 10, 0, new int[]{36, 46}, new int[0], new String[0], "拍摄并发布视频，邀朋友一起领红包", "给朋友发红包", "红包");
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(579));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(449));

    public static final RedPacketDefaultSettings LIZ() {
        return (RedPacketDefaultSettings) LIZIZ.getValue();
    }
}
