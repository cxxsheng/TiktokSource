package com.ss.android.ugc.aweme.setting.privacy.onekeyguard;

import X.C778950UaI;
import X.C820360Vzz;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@SettingsKey("afd_privacy_one_key_guard_config")
/* loaded from: classes13.dex */
public final class PrivacyOneKeyGuardConfigSettings {
    public static final List<C778950UaI> LIZ;

    @Group(isDefault = true, value = "默认")
    public static final C820360Vzz LIZIZ;
    public static final Lazy LIZJ;

    static {
        List<C778950UaI> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new C778950UaI[]{new C778950UaI("开启 3 天", 3), new C778950UaI("开启 7 天", 7), new C778950UaI("开启 30 天", 30), new C778950UaI("关闭", 0)});
        LIZ = listListOf;
        LIZIZ = new C820360Vzz(listListOf, "仅允许互相关注的人私信你以及评论你的作品，仅你关注的人和你的粉丝可以搜索到你，你的作品仅自己可以发弹幕。", "仅允许互相关注的人私信、评论你，仅自己可发弹幕。到期或手动关闭后，相关设置会恢复到开启前状态。", null, null);
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(890));
    }
}
