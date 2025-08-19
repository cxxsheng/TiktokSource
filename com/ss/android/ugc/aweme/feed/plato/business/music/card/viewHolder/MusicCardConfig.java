package com.ss.android.ugc.aweme.feed.plato.business.music.card.viewHolder;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.ies.safemode.SmartProtected.utils.gson.JsonObjectExtensionKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

@SettingsKey("music_card_config")
/* loaded from: classes36.dex */
public final class MusicCardConfig {

    @Group(isDefault = true, value = "默认值")
    public static final JsonObject LIZ = new JsonObject();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(432));
    public static final List<String> LIZJ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"guide_btn", "common_button", "cooperation_info"});

    @JvmStatic
    public static final int LIZ() {
        Integer numLJII = JsonObjectExtensionKt.LJII((JsonObject) LIZIZ.getValue(), "daily_playlist_diversion_count");
        if (numLJII != null && numLJII.intValue() > 0) {
            return numLJII.intValue();
        }
        return 4;
    }

    public static float LIZIZ(String str) {
        try {
            Float fValueOf = Float.valueOf(Float.parseFloat(str));
            if (fValueOf != null) {
                return fValueOf.floatValue();
            }
            return 1.0f;
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.mu.car.vie6.mus95", "gfl", "java/lang/NumberFormatException", ProfileManager.VERSION);
            return 1.0f;
        }
    }
}
