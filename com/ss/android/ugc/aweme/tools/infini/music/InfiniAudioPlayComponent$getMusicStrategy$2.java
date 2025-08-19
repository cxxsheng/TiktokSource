package com.ss.android.ugc.aweme.tools.infini.music;

import X.InterfaceC741680SwN;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniAudioPlayComponent$getMusicStrategy$2 extends FunctionReferenceImpl implements Function0<InterfaceC741680SwN> {
    public InfiniAudioPlayComponent$getMusicStrategy$2(Object obj) {
        super(0, obj, InfiniWindowsPreviewApi.class, "getCurPack", "getCurPack()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniPack;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final InterfaceC741680SwN invoke() {
        return ((InfiniWindowsPreviewApi) this.receiver).r5();
    }
}
