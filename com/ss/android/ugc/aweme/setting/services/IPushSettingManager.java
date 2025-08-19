package com.ss.android.ugc.aweme.setting.services;

import X.C0W5X;
import androidx.fragment.app.FragmentManager;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes13.dex */
public interface IPushSettingManager {
    PushSettings LIZ();

    void LIZJ(FragmentManager fragmentManager, Function1<? super Boolean, Unit> function1);

    void LIZLLL(C0W5X c0w5x, boolean z, boolean z2, String str);

    void LJ(C0W5X c0w5x);

    void LJFF(C0W5X c0w5x);

    void onFailed(Exception exc);

    void onSuccess(PushSettings pushSettings);
}
