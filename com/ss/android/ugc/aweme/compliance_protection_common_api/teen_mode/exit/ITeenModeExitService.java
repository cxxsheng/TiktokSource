package com.ss.android.ugc.aweme.compliance_protection_common_api.teen_mode.exit;

import kotlin.Pair;

/* loaded from: classes.dex */
public interface ITeenModeExitService {
    Pair<String, String> getLastExitInfo();

    void saveLastCheckedPassword(String str);

    void saveLastExitFaceToken(String str);
}
