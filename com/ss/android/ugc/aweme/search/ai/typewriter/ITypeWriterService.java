package com.ss.android.ugc.aweme.search.ai.typewriter;

import kotlinx.coroutines.flow.MutableSharedFlow;

/* loaded from: classes20.dex */
public interface ITypeWriterService {
    void LLL(String str);

    void LLLF(int i, String str);

    MutableSharedFlow LLLFF(String str);

    void LLLFFI(String str, String str2, boolean z, boolean z2);

    void LLLFZ(int i, String str);

    Integer getCurrentPosition(String str);

    void pause(String str);

    void resume(String str);

    void stop(String str);
}
