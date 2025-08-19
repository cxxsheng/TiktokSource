package com.ss.android.ugc.aweme.follow.tetris.component.notice.freqctrl;

import X.C0LR2;
import X.C0LR3;
import X.C0LRT;
import X.C0LRU;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("follow_feed_yellow_dot_fc_config")
/* loaded from: classes6.dex */
public final class FollowRedPointFreqCtrlConfig {

    @Group(isDefault = true, value = "默认配置")
    public static final Map<String, C0LRT> LIZ = MapsKt__MapsKt.mapOf(TuplesKt.to("152", new C0LRT(new C0LR2(true, 86400, 2, 0), null, null)), TuplesKt.to("38", new C0LRT(null, null, new C0LR3(true, 3600, 60, 60))), TuplesKt.to("153", new C0LRT(null, new C0LRU(true, 3), null)), TuplesKt.to("40", new C0LRT(null, null, null)), TuplesKt.to("491", new C0LRT(new C0LR2(true, 86400, 2, 86400), null, null)));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((FollowRedPointFreqCtrlConfig$value$2) new Function0<Map<String, ? extends C0LRT>>() { // from class: com.ss.android.ugc.aweme.follow.tetris.component.notice.freqctrl.FollowRedPointFreqCtrlConfig$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Map<String, ? extends C0LRT> invoke() {
            try {
                return (Map) GsonProvider.CC.get().getGson().fromJson(GsonProvider.CC.get().getGson().toJson((Map) SettingsManager.getInstance().getValueSafely("follow_feed_yellow_dot_fc_config", Map.class, FollowRedPointFreqCtrlConfig.LIZ)), new TypeToken<Map<String, ? extends C0LRT>>() { // from class: X.01oh
                }.getType());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fo.tet.com3.not.freqctrl.FollowRedPointFreqCtrlConfig$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                return FollowRedPointFreqCtrlConfig.LIZ;
            }
        }
    });
}
