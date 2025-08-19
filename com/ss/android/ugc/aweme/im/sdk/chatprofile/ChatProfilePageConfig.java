package com.ss.android.ugc.aweme.im.sdk.chatprofile;

import X.C319300CWv;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("im_group_setting_style_type")
/* loaded from: classes17.dex */
public final class ChatProfilePageConfig {
    public static final List<String> LIZ;
    public static final List<String> LIZIZ;

    @Group(isDefault = true, value = "默认配置")
    public static final C319300CWv LIZJ;
    public static final Lazy LIZLLL;

    static {
        List<String> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{GeckoXAdapter.DEFAULT_BUCKET_ID, "16", "17", "20", "21"});
        LIZ = listListOf;
        List<String> listListOf2 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"2", "5", "4", "8", "10", "11", "12", "13", "14", "15", "18", "22", "25"});
        LIZIZ = listListOf2;
        LIZJ = new C319300CWv(listListOf, listListOf2);
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(701));
    }

    public static boolean LIZ(Conversation conversation) {
        String str;
        Map<String, String> ext;
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        ConversationCoreInfo coreInfo = conversation.getCoreInfo();
        if (coreInfo != null && (ext = coreInfo.getExt()) != null) {
            str = ext.get("a:s_group_create_type");
        } else {
            str = null;
        }
        List<String> listLIZIZ = ((C319300CWv) LIZLLL.getValue()).LIZIZ();
        if (listLIZIZ != null && CollectionsKt___CollectionsKt.contains(listLIZIZ, str)) {
            return true;
        }
        return false;
    }
}
