package com.ss.android.ugc.aweme.feedliveshare.setting;

import X.C959840ayZ;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.collections.CollectionsKt__CollectionsKt;

@SettingsKey("rtv_play_remote_type_config")
/* loaded from: classes17.dex */
public final class FeedShareDefaultPlaceHolderConfig {
    public static final FeedShareDefaultPlaceHolderConfig INSTANCE = new FeedShareDefaultPlaceHolderConfig();

    @Group(isDefault = true, value = "默认")
    public static final FeedShareDefaultPlaceHolderSettings VALUE = new FeedShareDefaultPlaceHolderSettings(CollectionsKt__CollectionsKt.arrayListOf(new C959840ayZ(0, "当前视频无法查看"), new C959840ayZ(101, "当前直播无法查看")), "当前内容无法查看");

    public final FeedShareDefaultPlaceHolderSettings getVALUE() {
        return VALUE;
    }
}
