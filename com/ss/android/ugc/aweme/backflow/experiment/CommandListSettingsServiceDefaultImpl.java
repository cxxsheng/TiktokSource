package com.ss.android.ugc.aweme.backflow.experiment;

import com.ss.android.ugc.aweme.backflow.CommandListSettingsService;

/* loaded from: classes12.dex */
public final class CommandListSettingsServiceDefaultImpl implements CommandListSettingsService {
    public static volatile CommandListSettingsServiceDefaultImpl LIZ;

    public static CommandListSettingsServiceDefaultImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (CommandListSettingsServiceDefaultImpl.class) {
                if (LIZ == null) {
                    LIZ = new CommandListSettingsServiceDefaultImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.backflow.CommandListSettingsService
    public final void LIZ() {
    }
}
