package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C488701oY;
import X.C488801oZ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("consecutive_chat_frequency_config")
/* loaded from: classes.dex */
public final class SpecialContinueChatSetting {

    @Group(isDefault = true, value = "线上")
    public static final Map<String, C488701oY> LIZ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(LiveAudienceAvatarConfig.DEFAULT, new C488701oY(null, new C488801oZ(null, CollectionsKt__CollectionsJVMKt.listOf(3), false, true))), TuplesKt.to("purple", new C488701oY(null, new C488801oZ(7, null, false, true))), TuplesKt.to("blue", new C488701oY(null, new C488801oZ(7, null, false, true))), TuplesKt.to("green", new C488701oY(null, new C488801oZ(7, null, false, true))));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((SpecialContinueChatSetting$config$2) new Function0<Map<String, ? extends C488701oY>>() { // from class: com.ss.android.ugc.aweme.im.sdk.abtest.SpecialContinueChatSetting$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Map<String, ? extends C488701oY> invoke() {
            try {
                return (Map) GsonProvider.CC.get().getGson().fromJson(GsonProvider.CC.get().getGson().toJson((Map) SettingsManager.getInstance().getValueSafely("consecutive_chat_frequency_config", Map.class, SpecialContinueChatSetting.LIZ)), new TypeToken<Map<String, ? extends C488701oY>>() { // from class: X.01oX
                }.getType());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ab.SpecialContinueChatSetting$config$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                return SpecialContinueChatSetting.LIZ;
            }
        }
    });
}
