package com.ss.android.ugc.aweme.social.camera.exp;

import X.C2075507xu;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.random.RandomKt;

@SettingsKey("social_text_mode_background")
/* loaded from: classes5.dex */
public final class SocialTextBackgroundSetting {

    @Group(isDefault = true, value = "默认")
    public static final C2075507xu LIZ = new C2075507xu(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"#242327", "#A88B79", "#8896C5", "#91CBAB", "#95A951", "#E6B84C", "#712C39", "#6A2E7D", "#9C3870"}));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(449));

    public static String LIZ() {
        List listListOf;
        List<String> listLIZ = ((C2075507xu) LIZIZ.getValue()).LIZ();
        if (listLIZ == null || (listListOf = CollectionsKt___CollectionsKt.filterNotNull(listLIZ)) == null || !(!listListOf.isEmpty())) {
            listListOf = CollectionsKt__CollectionsJVMKt.listOf("#242327");
        }
        return (String) listListOf.get(RandomKt.Random(System.currentTimeMillis()).nextInt(0, listListOf.size()));
    }
}
