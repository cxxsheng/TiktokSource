package com.ss.android.ugc.aweme.setting.services.p034default;

import X.C0W5X;
import androidx.fragment.app.FragmentManager;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import com.ss.android.ugc.aweme.setting.services.IPushSettingManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class DefaultPushSettingManager implements IPushSettingManager {
    @Override // com.ss.android.ugc.aweme.setting.services.IPushSettingManager
    public final PushSettings LIZ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.setting.services.IPushSettingManager
    public final void LIZJ(FragmentManager fragmentManager, Function1<? super Boolean, Unit> function1) {
    }

    @Override // com.ss.android.ugc.aweme.setting.services.IPushSettingManager
    public final void LIZLLL(C0W5X c0w5x, boolean z, boolean z2, String source) {
        Intrinsics.checkNotNullParameter(source, "source");
    }

    @Override // com.ss.android.ugc.aweme.setting.services.IPushSettingManager
    public final void LJ(C0W5X c0w5x) {
    }

    @Override // com.ss.android.ugc.aweme.setting.services.IPushSettingManager
    public final void LJFF(C0W5X callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // com.ss.android.ugc.aweme.setting.services.IPushSettingManager
    public final void onFailed(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
    }

    @Override // com.ss.android.ugc.aweme.setting.services.IPushSettingManager
    public final void onSuccess(PushSettings settings) {
        Intrinsics.checkNotNullParameter(settings, "settings");
    }
}
