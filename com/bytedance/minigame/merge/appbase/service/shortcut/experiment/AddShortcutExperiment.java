package com.bytedance.minigame.merge.appbase.service.shortcut.experiment;

import X.C472780IZd;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class AddShortcutExperiment {
    public static final AddShortcutExperiment INSTANCE = new AddShortcutExperiment();

    public final boolean isExp() {
        JSONObject jSONObjectLIZIZ = C472780IZd.LIZIZ(GameSettings.MG_ADD_DESKTOP_OPT.toString());
        if (jSONObjectLIZIZ == null || !jSONObjectLIZIZ.optBoolean("isEnable", false)) {
            return false;
        }
        return true;
    }
}
