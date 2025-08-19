package com.ss.android.ugc.aweme.face2face.shake;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.google.gson.annotations.SerializedName;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

@SettingsKey("familiar_shake_no_guard_black_list")
/* loaded from: classes36.dex */
public final class ShakeNoGuardBlacklistSettings {
    public static final ShakeNoGuardBlacklistSettings LIZ = new ShakeNoGuardBlacklistSettings();

    @SerializedName("config")
    @Group
    public static Set<String> LIZIZ = SetsKt__SetsKt.mutableSetOf("com.ss.android.ugc.aweme.shortvideo.ui.VideoRecordNewActivity", "com.ss.android.ugc.aweme.shortvideo.edit.VEVideoPublishEditActivity", "com.ss.android.ugc.aweme.shortvideo.ui.common.PublishActivity", "com.ss.android.ugc.aweme.live.LivePlayActivity", "com.ss.android.ugc.aweme.live.LivePlayActivityV2", "com.ss.android.ugc.aweme.live.LiveBroadcastActivity", "com.ss.android.ugc.aweme.live.TransparentLiveBroadcastActivity", "com.ss.android.ugc.aweme.live.LiveSubBroadcastActivity", "com.ss.android.ugc.aweme.detail.ui.LiveDetailActivity", "com.ss.android.ugc.aweme.live.LiveShortVideoActivity", "com.ss.android.ugc.aweme.face2face.Face2FaceAddFriendActivity", "com.ss.android.ugc.aweme.face2face.v2.F2FActivityV2", "com.ss.android.ugc.aweme.face2face.group.F2fGroupCreateActivity", "com.bytedance.android.live.liveinteract.voicechat.match.CityMatchActivity");
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) AFLambdaS338S0000000_40.get$arr$(336));
}
