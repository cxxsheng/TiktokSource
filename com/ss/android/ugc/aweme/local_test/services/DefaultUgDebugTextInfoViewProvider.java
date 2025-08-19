package com.ss.android.ugc.aweme.local_test.services;

import com.ss.android.ugc.aweme.local_test.services.UgDebugTextInfoViewProvider;

/* loaded from: classes50.dex */
public final class DefaultUgDebugTextInfoViewProvider implements UgDebugTextInfoViewProvider {
    @Override // com.ss.android.ugc.aweme.local_test.services.UgDebugTextInfoViewProvider
    public String debugTitle() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.local_test.services.UgDebugTextInfoViewProvider
    public String infoText() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.local_test.services.UgDebugTextInfoViewProvider
    public String entry() {
        return UgDebugTextInfoViewProvider.DefaultImpls.entry(this);
    }
}
