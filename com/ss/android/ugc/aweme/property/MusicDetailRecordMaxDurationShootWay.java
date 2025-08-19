package com.ss.android.ugc.aweme.property;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("music_detail_record_max_duration_shoot_way_white_list")
/* loaded from: classes.dex */
public final class MusicDetailRecordMaxDurationShootWay {

    @Group(isDefault = true)
    public static final ArrayList<String> LIZ = new ArrayList<>();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((MusicDetailRecordMaxDurationShootWay$value$2) new Function0<ArrayList<String>>() { // from class: com.ss.android.ugc.aweme.property.MusicDetailRecordMaxDurationShootWay$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ ArrayList<String> invoke() {
            try {
                SettingsManager settingsManager = SettingsManager.getInstance();
                ArrayList<String> arrayList = MusicDetailRecordMaxDurationShootWay.LIZ;
                ArrayList<String> arrayList2 = (ArrayList) settingsManager.getValueSafely("music_detail_record_max_duration_shoot_way_white_list", ArrayList.class, arrayList);
                if (arrayList2 == null) {
                    ArrayList<String> arrayList3 = MusicDetailRecordMaxDurationShootWay.LIZ;
                    return arrayList;
                }
                return arrayList2;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pro.MusicDetailRecordMaxDurationShootWay$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                ArrayList<String> arrayList4 = MusicDetailRecordMaxDurationShootWay.LIZ;
                return MusicDetailRecordMaxDurationShootWay.LIZ;
            }
        }
    });
}
