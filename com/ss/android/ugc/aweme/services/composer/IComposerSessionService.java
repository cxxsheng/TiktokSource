package com.ss.android.ugc.aweme.services.composer;

import com.ss.android.ugc.aweme.familiar.EditUiConfig;

/* loaded from: classes5.dex */
public interface IComposerSessionService {
    EditUiConfig getUiConfigDelegatedBySessionReference(String str);

    void restoreUiConfigAsSessionReference(EditUiConfig editUiConfig);
}
