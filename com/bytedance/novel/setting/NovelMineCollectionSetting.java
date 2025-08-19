package com.bytedance.novel.setting;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;

@SettingsKey("novel_mine_collection_config")
/* loaded from: classes40.dex */
public final class NovelMineCollectionSetting {
    public static final NovelMineCollectionSetting LIZ = new NovelMineCollectionSetting();

    @Group(isDefault = true, value = "default")
    public static final NovelMineCollectionConfig LIZIZ = new NovelMineCollectionConfig(Boolean.FALSE, Boolean.FALSE);
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(83));
}
