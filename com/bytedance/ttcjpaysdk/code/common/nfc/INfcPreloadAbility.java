package com.bytedance.ttcjpaysdk.code.common.nfc;

import kotlinx.coroutines.flow.SharedFlow;

/* loaded from: classes6.dex */
public interface INfcPreloadAbility {
    SharedFlow<NfcPreloadState> getPreloadState(String str);
}
