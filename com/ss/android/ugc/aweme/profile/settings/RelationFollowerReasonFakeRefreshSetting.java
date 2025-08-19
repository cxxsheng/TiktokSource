package com.ss.android.ugc.aweme.profile.settings;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

@SettingsKey("other_profile_relation_follower_description_text")
/* loaded from: classes.dex */
public final class RelationFollowerReasonFakeRefreshSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((RelationFollowerReasonFakeRefreshSetting$value$2) new Function0<List<? extends String>>() { // from class: com.ss.android.ugc.aweme.profile.settings.RelationFollowerReasonFakeRefreshSetting$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<? extends String> invoke() {
            String stringValue = SettingsManager.getInstance().getStringValue("other_profile_relation_follower_description_text", "他(她)关注了你_他关注了你_她关注了你");
            Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
            return StringsKt__StringsKt.split$default((CharSequence) stringValue, new String[]{"_"}, false, 0, 6, (Object) null);
        }
    });
}
