package com.ss.android.ugc.aweme.im.sdk;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@SettingsKey("im_block_magic_card_id_list")
/* loaded from: classes17.dex */
public final class IMBlockMagicCardIDListSettings {
    public static final IMBlockMagicCardIDListSettings INSTANCE = new IMBlockMagicCardIDListSettings();

    @Group(isDefault = true)
    public static final String[] defaultList = {"67f637f9918bdc0719348419"};
    public static final Lazy config$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(684));

    public final String[] getConfig() {
        return (String[]) config$delegate.getValue();
    }
}
