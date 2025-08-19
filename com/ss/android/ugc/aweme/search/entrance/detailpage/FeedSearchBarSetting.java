package com.ss.android.ugc.aweme.search.entrance.detailpage;

import X.AnonymousClass0333;
import X.C1217830hgg;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("feed_search_bar_setting")
/* loaded from: classes20.dex */
public final class FeedSearchBarSetting {
    public static final List<String> LIZ;

    @Group(isDefault = true, value = "默认")
    public static final AnonymousClass0333 LIZIZ;
    public static final Lazy LIZJ;

    static {
        List<String> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"general_search", "search_result", "personal_homepage", "others_homepage", "challenge", "im_friend_recommend", "single_song", "homepage_fresh", "collection_video", "search_experience", "search_image"});
        LIZ = listListOf;
        String string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f117849);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        LIZIZ = new AnonymousClass0333(listListOf, string);
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(713));
    }

    public static boolean LIZ(String str) {
        List<String> listLIZIZ = ((AnonymousClass0333) LIZJ.getValue()).LIZIZ();
        if ((listLIZIZ == null || !CollectionsKt___CollectionsKt.contains(listLIZIZ, str)) && !C1217830hgg.LIZ(str)) {
            return false;
        }
        return true;
    }
}
