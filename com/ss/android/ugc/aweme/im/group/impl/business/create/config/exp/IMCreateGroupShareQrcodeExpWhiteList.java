package com.ss.android.ugc.aweme.im.group.impl.business.create.config.exp;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

@SettingsKey("im_create_group_share_white_list")
/* loaded from: classes31.dex */
public final class IMCreateGroupShareQrcodeExpWhiteList {
    public static final Map<String, List<String>> LIZ;

    @Group(isDefault = true)
    public static final Map<String, Map<String, List<String>>> LIZIZ;
    public static final Lazy LIZJ;

    static {
        Map<String, List<String>> mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from_white_list", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"personal_homepage", "chat"})), TuplesKt.to("enter_method_white_list", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"click_share_button_group", "click_share_button_friends", "click_share_button", "long_press", "long_press_more", "chat_forward", "click_share_button_more"})));
        LIZ = mapMapOf;
        LIZIZ = MapsKt__MapsKt.mapOf(TuplesKt.to("link", mapMapOf), TuplesKt.to("qrCode", mapMapOf));
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(360));
    }
}
