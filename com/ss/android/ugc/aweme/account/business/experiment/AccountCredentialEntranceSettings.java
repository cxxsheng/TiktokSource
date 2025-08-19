package com.ss.android.ugc.aweme.account.business.experiment;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@SettingsKey("redirect_to_safety_page_white_list_config")
/* loaded from: classes13.dex */
public final class AccountCredentialEntranceSettings {

    @Group(isDefault = true, value = "默认值")
    public static final Map<String, ArrayList<String>> LIZ = MapsKt__MapsKt.mapOf(TuplesKt.to("homepage_hot", CollectionsKt__CollectionsKt.arrayListOf("click_message", "click_mine", "click_mine_status_show", "comment_login_guide_slide", "click_like", "double_click", "click_follow")), TuplesKt.to("force_login_guide", CollectionsKt__CollectionsKt.arrayListOf("force_login_guide")), TuplesKt.to("coldstart_login_guide", CollectionsKt__CollectionsKt.arrayListOf("coldstart_login_guide")));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(186));
}
