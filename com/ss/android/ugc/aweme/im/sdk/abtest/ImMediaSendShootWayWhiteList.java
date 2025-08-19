package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@SettingsKey("im_media_save_shoot_way_white_list")
/* loaded from: classes29.dex */
public final class ImMediaSendShootWayWhiteList {

    @Group(isDefault = true, value = "默认")
    public static final Set<String> LIZ;
    public static final Lazy LIZIZ;

    static {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.addAll(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"im_shoot", "sticker_shoot", "detail_page_sticker_shoot", "detail_page_sticker_shoot"}));
        LIZ = linkedHashSet;
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(568));
    }
}
