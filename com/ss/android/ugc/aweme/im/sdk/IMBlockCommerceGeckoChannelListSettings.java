package com.ss.android.ugc.aweme.im.sdk;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@SettingsKey("im_block_commerce_gecko_channel_list")
/* loaded from: classes17.dex */
public final class IMBlockCommerceGeckoChannelListSettings {
    public static final IMBlockCommerceGeckoChannelListSettings INSTANCE = new IMBlockCommerceGeckoChannelListSettings();

    @Group(isDefault = true)
    public static final String[] defaultList = {"mix_page", "ecommerce_subsidy_douyin"};
    public static final Lazy config$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(683));

    public final String[] getConfig() {
        return (String[]) config$delegate.getValue();
    }
}
