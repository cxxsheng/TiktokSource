package com.ss.android.ugc.aweme.playlet.pocket.setting;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("ent_episode_lynx_panel_data_slimming")
/* loaded from: classes54.dex */
public final class LynxPlayletDataSlimmingExp {

    @Group(isDefault = true)
    public static final ArrayList<String> LIZ = CollectionsKt__CollectionsKt.arrayListOf("aweme_id", "aid", "statistics", "desc", "entertainment_product_info", "entertainment_ui_config", "charge_info", "series_play_info", UGCMonitor.TYPE_VIDEO, "series_info", "series_material_info", "ent_vip_charge_info", "ad_charge_config", "lvideo_ad_charge_config", "isSeriesPlayAheadContent", "series_play_info", "entertainment_video_paid_way");
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((LynxPlayletDataSlimmingExp$DATA_PARAM_LIST$2) new Function0<ArrayList<String>>() { // from class: com.ss.android.ugc.aweme.playlet.pocket.setting.LynxPlayletDataSlimmingExp$DATA_PARAM_LIST$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ ArrayList<String> invoke() {
            ArrayList<String> arrayList;
            try {
                arrayList = (ArrayList) SettingsManager.getInstance().getValueSafely("ent_episode_lynx_panel_data_slimming", ArrayList.class, LynxPlayletDataSlimmingExp.LIZ);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.poc.set.LynxPlayletDataSlimmingExp$DATA_PARAM_LIST$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                arrayList = null;
            }
            if (arrayList == null) {
                return LynxPlayletDataSlimmingExp.LIZ;
            }
            return arrayList;
        }
    });
}
