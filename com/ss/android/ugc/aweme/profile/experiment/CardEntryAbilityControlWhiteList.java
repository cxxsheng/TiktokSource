package com.ss.android.ugc.aweme.profile.experiment;

import X.C01MN;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("card_entry_ability_control_white_list")
/* loaded from: classes33.dex */
public final class CardEntryAbilityControlWhiteList {

    @Group(isDefault = true, value = "默认配置")
    public static final C01MN LIZ = new C01MN(1, MapsKt__MapsKt.mutableMapOf(TuplesKt.to(CardEntryAbility.DYNAMIC_ICON.getValue(), CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{8, 45, 29})), TuplesKt.to(CardEntryAbility.CUSTOM_SUBTITLE.getValue(), CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{1, 10, 7, 41})), TuplesKt.to(CardEntryAbility.TITLE.getValue(), CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{1, 2, 6, 12})), TuplesKt.to(CardEntryAbility.ICON_URL.getValue(), CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{1, 2})), TuplesKt.to(CardEntryAbility.HIDE_CARD.getValue(), CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{2, 42, 124})), TuplesKt.to(CardEntryAbility.SHAKE_ICON.getValue(), CollectionsKt__CollectionsJVMKt.listOf(55)), TuplesKt.to(CardEntryAbility.BIND_ALPHA_GIF_IMAGE.getValue(), CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{1, 7, 8})), TuplesKt.to(CardEntryAbility.SET_IMAGE_DRAWABLE.getValue(), CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{1, 8})), TuplesKt.to(CardEntryAbility.BIND_IMAGE.getValue(), CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{1, 8})), TuplesKt.to(CardEntryAbility.SET_IMAGE_RESOURCE.getValue(), CollectionsKt__CollectionsJVMKt.listOf(5)), TuplesKt.to(CardEntryAbility.SET_ICON_BORDER.getValue(), CollectionsKt__CollectionsJVMKt.listOf(1)), TuplesKt.to(CardEntryAbility.SET_TEXT_COLOR.getValue(), CollectionsKt__CollectionsJVMKt.listOf(6)), TuplesKt.to(CardEntryAbility.SET_SUBTITLE_CLICK.getValue(), CollectionsKt__CollectionsJVMKt.listOf(6)), TuplesKt.to(CardEntryAbility.SET_VISIBILITY.getValue(), CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{5, 9}))));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(517));

    @JvmStatic
    public static final boolean LIZ(CardEntryAbility ability, int i, String str, String str2) {
        C01MN c01mn;
        Map<String, List<Integer>> mapLIZ;
        List<Integer> list;
        Intrinsics.checkNotNullParameter(ability, "ability");
        Lazy lazy = LIZIZ;
        C01MN c01mn2 = (C01MN) lazy.getValue();
        if (c01mn2 == null || c01mn2.LIZIZ() != 1) {
            return false;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("ability", ability.getValue());
        eventMapBuilderNewBuilder.appendParam("function_id", i);
        eventMapBuilderNewBuilder.appendParamIfNotNull("origin_value", str);
        eventMapBuilderNewBuilder.appendParamIfNotNull("new_value", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ability_usage_tracker", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.experiment.CardEntryAbilityControlWhiteList", "com.ss.android.ugc.aweme.profile.experiment.CardEntryAbilityControlWhiteList", "mobAbilityUsageTracker", "(Lcom/ss/android/ugc/aweme/profile/experiment/CardEntryAbility;ILjava/lang/String;Ljava/lang/String;)V", "0");
        C01MN c01mn3 = (C01MN) lazy.getValue();
        if (c01mn3 == null || c01mn3.LIZIZ() != 1 || (c01mn = (C01MN) lazy.getValue()) == null || (mapLIZ = c01mn.LIZ()) == null || (list = mapLIZ.get(ability.getValue())) == null || !list.contains(Integer.valueOf(i))) {
            return true;
        }
        return false;
    }
}
