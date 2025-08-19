package com.ss.android.ugc.aweme.video.simcommon;

import X.C338801Db;
import X.C937170aO0;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.playerkit.simapicommon.reporter.IEvent;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public class SimMobEvent implements IEvent {
    @Override // com.ss.android.ugc.playerkit.simapicommon.reporter.IEvent
    public void onEvent(String str, JSONObject jSONObject) {
        int i;
        if (((Boolean) C338801Db.LIZ.getValue()).booleanValue() && jSONObject != null && TextUtils.equals(str, "play_session_events")) {
            try {
                synchronized (C937170aO0.class) {
                    i = C937170aO0.LIZIZ().getInt("video_event_index", 0);
                    C937170aO0.LIZIZ().storeInt("video_event_index", i + 1);
                }
                jSONObject.put("cwz_event_index", i);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.vi.sim24.sim42", "oe", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, jSONObject, "com.ss.android.ugc.aweme.video.simcommon.SimMobEvent", "com.ss.android.ugc.aweme.video.simcommon.SimMobEvent", "onEvent", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
    }

    @Override // com.ss.android.ugc.playerkit.simapicommon.reporter.IEvent
    public void onEvent(String str, String str2, String str3) {
        MobClick mobClickObtain = MobClick.obtain();
        mobClickObtain.setEventName(str);
        mobClickObtain.setLabelName(str2);
        mobClickObtain.setExtValueString(str3);
        MobClickHelper.onEvent(mobClickObtain);
    }

    @Override // com.ss.android.ugc.playerkit.simapicommon.reporter.IEvent
    public void onEvent(String str, String str2, long j) {
        MobClick mobClickObtain = MobClick.obtain();
        mobClickObtain.setEventName(str);
        mobClickObtain.setLabelName(str2);
        mobClickObtain.setExtValueLong(j);
        MobClickHelper.onEvent(mobClickObtain);
    }
}
