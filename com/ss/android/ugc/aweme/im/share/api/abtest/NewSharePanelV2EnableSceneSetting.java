package com.ss.android.ugc.aweme.im.share.api.abtest;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.im.share.api.data.source.SharePanelScene;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;

@SettingsKey("share_panel_v2_enable_scene")
/* loaded from: classes18.dex */
public final class NewSharePanelV2EnableSceneSetting {

    @Group(isDefault = true, value = "默认")
    public static final ArrayList<String> LIZ = CollectionsKt__CollectionsKt.arrayListOf(SharePanelScene.FEED_AD_SHARE_PANEL.getScene(), SharePanelScene.FEED_SHARE_PANEL.getScene(), SharePanelScene.USER_CARD_SHARE_PANEL.getScene(), SharePanelScene.MINI_PROGRAM_SHARE_PANEL.getScene(), SharePanelScene.GROUP_SHARE_PANEL.getScene(), SharePanelScene.LANDSCAPE_SHARE_PANEL.getScene(), SharePanelScene.LONG_ARTICLE.getScene());
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(522));
}
