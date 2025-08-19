package com.ss.android.ugc.aweme.setting;

import android.content.SharedPreferences;
import com.ss.android.ugc.aweme.setting.model.AwemeSettings;

/* loaded from: classes49.dex */
public interface ISettingManager {
    void setDiffServerSetting(SharedPreferences.Editor editor, AwemeSettings awemeSettings);

    void setServerSetting(AwemeSettings awemeSettings);
}
