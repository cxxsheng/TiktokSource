package com.bytedance.user.engagement.common.settings;

import com.bytedance.push.settings.ILocalSettings;
import com.bytedance.push.settings.annotation.Settings;

@Settings(storageKey = "user_engagement_local_settings")
/* loaded from: classes3.dex */
public interface LocalSettings extends ILocalSettings {
    void LJ(long j);

    long LJFF();

    void LJI(int i);

    void LJIIL(long j);

    long LJJIJIL();

    long LJJJIL();

    void LJJJJIZL(int i);

    void LJJJLIIL(int i);

    String LJJJLZIJ();

    long LJJL();

    void LJJLI(String str);

    void LJJLIIIJJI(long j);

    void LJJLIIIJJIZ(String str);

    void LJJLIIJ(int i);

    void LJJLJ(long j);

    String LJLIIL();

    void LJLJLLL(long j);

    void LJLL(long j);

    int LLIIIZ();

    int LLJI();

    void LLJILLL(String str);

    long LLJLLIL();

    int LLLIIIIL();

    String LLLIIL();

    void LLLJIL(String str);

    long LLLL();

    String LLLLLILLIL();

    void LLLLLJIL();

    void LLLLLL(long j);

    int LLLLLZ();

    void LLLLZIL(String str);

    String getAppInfo();

    String getDeviceInfo();

    long getSettingsTime();
}
