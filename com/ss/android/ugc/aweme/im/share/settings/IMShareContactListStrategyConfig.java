package com.ss.android.ugc.aweme.im.share.settings;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.ShareListConfig;
import com.ss.android.ugc.aweme.im.share.api.data.source.SharePanelScene;
import com.ss.android.ugc.aweme.im.share.settings.backup.LiveStreamerShareConfigBackUp;
import com.ss.android.ugc.aweme.im.share.settings.backup.PetElfInviteConfigBackUp;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

@SettingsKey("im_share_contact_list_strategy_config")
/* loaded from: classes33.dex */
public final class IMShareContactListStrategyConfig {

    @Group(isDefault = true, value = "线上")
    public static final Map<String, ShareListConfig> LIZ = MapsKt__MapsKt.mapOf(TuplesKt.to(SharePanelScene.LIVE_STREAMER_SHARE.getScene(), new LiveStreamerShareConfigBackUp()), TuplesKt.to(SharePanelScene.PET_ELF_INVITE.getScene(), new PetElfInviteConfigBackUp()));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(396));
}
