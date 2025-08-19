package com.ss.android.ugc.aweme.jingxuan.core.settings;

import X.C1671930tV6;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;

@SettingsKey("jx_video_holder_diff_black_config")
/* loaded from: classes28.dex */
public final class JXVideoHolderDiffStructSceneSettings {

    @Group(isDefault = true, value = "线上默认场景")
    public static final C1671930tV6 LIZ = new C1671930tV6(SetsKt__SetsKt.setOf((Object[]) new String[]{"recent_delete", "homepage_follow", "single_song", "flash_mob_topboard", "flash_mob_detail", "creative_inspiration", "livesdk_co_play", "trends_page", "inside_flashback", "message", "mention_feed", "duet_page", "", null}), SetsKt__SetsKt.setOf((Object[]) new String[]{"compilation_play", "video_playlist_play", "chat", "playlet", "trending_page"}), MapsKt__MapsJVMKt.mapOf(TuplesKt.to("personal_homepage", new String[]{"output", "privacy_album", "", null})));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(454));
}
