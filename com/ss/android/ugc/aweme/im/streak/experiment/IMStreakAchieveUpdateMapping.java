package com.ss.android.ugc.aweme.im.streak.experiment;

import X.AnonymousClass0393;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

@SettingsKey("im_streak_achieve_update_mapping")
/* loaded from: classes12.dex */
public final class IMStreakAchieveUpdateMapping {

    @Group(isDefault = true, value = "默认配置")
    public static final AnonymousClass0393 LIZ = new AnonymousClass0393(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"a:achieve_task", "a:achieve_space"}), MapsKt__MapsKt.mapOf(TuplesKt.to("a:achieve_task", "task"), TuplesKt.to("a:achieve_space", "pet_space")), MapsKt__MapsKt.mapOf(TuplesKt.to("task", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"pet_elf_achieve", "task_collection", "task_list", "data_version"})), TuplesKt.to("pet_space", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"pet_space_info_str", "data_version"}))));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(625));
}
