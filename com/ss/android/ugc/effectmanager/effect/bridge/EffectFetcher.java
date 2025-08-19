package com.ss.android.ugc.effectmanager.effect.bridge;

import X.C2301681EwN;
import X.C2314901Fcb;
import X.C2316131Fea;
import X.InterfaceC2314811FcS;
import com.ss.android.ugc.effectmanager.common.task.SyncTask;
import com.ss.android.ugc.effectmanager.effect.task.result.EffectTaskResult;

/* loaded from: classes47.dex */
public interface EffectFetcher extends InterfaceC2314811FcS {
    @Override // X.InterfaceC2314811FcS
    /* synthetic */ C2314901Fcb<C2316131Fea> fetchEffect(C2301681EwN c2301681EwN);

    SyncTask<EffectTaskResult> fetchEffect(EffectFetcherArguments effectFetcherArguments);
}
