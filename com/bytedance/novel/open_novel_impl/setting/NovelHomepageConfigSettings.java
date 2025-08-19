package com.bytedance.novel.open_novel_impl.setting;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.novel.open_novel_impl.feed.xtab.data.XTabConfig;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;

@SettingsKey("homepage_novel_channel_config_new")
/* loaded from: classes46.dex */
public final class NovelHomepageConfigSettings {
    public static final NovelHomepageConfigSettings LIZ = new NovelHomepageConfigSettings();

    @Group(isDefault = true, value = "default")
    public static final NovelChannelTabConfig LIZIZ = new NovelChannelTabConfig("sslocal://novel_business?url=https%3A%2F%2Fapi.fanqiesdk.com%2Ffeoffline%2Fnovel_react_lynx%2Fdouyin_lite%2Fpages%2Fies-channel%2Ftemplate.js%3Fparent_enterfrom%3Dfeed_novel_card_revisit_recommendation%26from_xtab%3D1%26xtab_level%3Dmain_lynx%26ug_origin_entrance%3Dxtab%26is_external_entrance%3D1&hide_nav_bar=1&loading_bgcolor=FFFFFF&status_bar_color=FFFFFF&status_font_mode=dark&novel_page_type=novel_lynx&need_common_params=1&prefix=feoffline", "小说", Long.valueOf(PageSessionHandleDelay.DEFAULT), Boolean.FALSE, new XTabConfig());
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(60));

    public static NovelChannelTabConfig LIZ() {
        return (NovelChannelTabConfig) LIZJ.getValue();
    }
}
