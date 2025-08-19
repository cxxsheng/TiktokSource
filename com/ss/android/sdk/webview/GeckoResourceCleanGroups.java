package com.ss.android.sdk.webview;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("geckox_resource_clean_group_name")
/* loaded from: classes.dex */
public final class GeckoResourceCleanGroups {

    @Group
    public static Map<String, String> LIZ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("2373bbcf94c1b893dad48961d0a2d086", LiveAudienceAvatarConfig.DEFAULT), TuplesKt.to("5fb33cde3ebff01c8433ddc22aac0816", "aweme"));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((GeckoResourceCleanGroups$groupsLazy$2) new Function0<Map<String, ? extends String>>() { // from class: com.ss.android.sdk.webview.GeckoResourceCleanGroups$groupsLazy$2
        /* JADX WARN: Type inference failed for: r0v4, types: [T, kotlin.Unit] */
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Map<String, ? extends String> invoke() {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Unit.INSTANCE;
            }
            callScope.getCallResult();
            return (Map) SettingsManager.getInstance().getValueSafely("geckox_resource_clean_group_name", Map.class, GeckoResourceCleanGroups.LIZ);
        }
    });
}
